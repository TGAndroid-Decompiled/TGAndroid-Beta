package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class u1b extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final h3b d;

    public u1b(h3b h3bVar, Context context) {
        super(context);
        this.d = h3bVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        h3b h3bVar = this.d;
        return (h3bVar.T2.a(3) * h3bVar.u2.getMeasuredHeight()) + (h3bVar.T2.a(2) * h3bVar.s2.getMeasuredHeight()) + (h3bVar.T2.a(1) * h3bVar.j2.getMeasuredHeight()) + (h3bVar.T2.a(0) * h3bVar.X1.getMeasuredHeight()) + h3bVar.W1.getRealHeight() + 0.0f;
    }

    public final float b() {
        j2b j2bVar;
        float max = Math.max(0.0f, getHeight() - a());
        h3b h3bVar = this.d;
        hf9 hf9Var = h3bVar.j1;
        int childCount = hf9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = hf9Var.getChildAt(childCount);
            hf9Var.getClass();
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                if (S == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (S == 1) {
                    max = childAt.getY();
                    break;
                } else if (S == 0) {
                    max = childAt.getY() - h3bVar.W1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (h3bVar.T2.a(4) * h3bVar.K()) + max;
        Float f = h3bVar.S2;
        if (f != null && (j2bVar = h3bVar.T2) != null && j2bVar.c < 1.0f) {
            return bm.U1(f.floatValue(), a, h3bVar.T2.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        h3b h3bVar = this.d;
        s1b s1bVar = h3bVar.V1;
        s1bVar.setTranslationY(b - s1bVar.getHeight());
        float l = Utilities.l(bm.A1(b - s1bVar.getHeight(), 0.0f, bm.M(32.0f)));
        s1bVar.setAlpha(h3bVar.T2.a(0) * l);
        s1bVar.setScaleX(bm.U1(0.5f, 1.0f, l));
        s1bVar.setScaleY(bm.U1(0.5f, 1.0f, l));
        d3b d3bVar = h3bVar.W1;
        d3bVar.setTranslationY(b);
        h3bVar.X1.setTranslationY(d3bVar.getRealHeight() + b);
        h3bVar.j2.setTranslationY(d3bVar.getRealHeight() + b);
        h3bVar.s2.setTranslationY(d3bVar.getRealHeight() + b);
        h3bVar.u2.setTranslationY(d3bVar.getRealHeight() + b);
        FrameLayout frameLayout = h3bVar.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - bm.n);
        }
        bm.U3(h3bVar.f2, h3bVar.j1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        h3b h3bVar = this.d;
        sz0 sz0Var = h3bVar.k1;
        FrameLayout frameLayout = h3bVar.c2;
        h3bVar.M0(canvas, this);
        canvas.save();
        float b = b();
        d3b d3bVar = h3bVar.W1;
        if (d3bVar != null && d3bVar.P) {
            f = 20.0f;
        } else {
            f = 12.0f;
        }
        float M = bm.M(f);
        RectF rectF = this.a;
        rectF.set(h3bVar.s0, b, getWidth() - h3bVar.s0, getHeight() + M);
        int w0 = nwb.w0(nwb.h5, h3bVar.H0);
        Paint paint = this.b;
        paint.setColor(w0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(h3bVar.s0, getHeight() - getPaddingBottom(), getWidth() - h3bVar.s0, getHeight(), paint);
            paint.setAlpha(255);
        }
        c();
        canvas.restore();
        if (sz0Var != null && sz0Var.getVisibility() == 0 && sz0Var.getAlpha() > 0.0f) {
            if (sz0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(sz0Var.getX(), sz0Var.getY(), sz0Var.getMeasuredWidth() + sz0Var.getX(), sz0Var.getMeasuredHeight() + sz0Var.getY(), (int) (sz0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(sz0Var.getX(), sz0Var.getY(), sz0Var.getX() + sz0Var.getMeasuredWidth(), sz0Var.getY() + sz0Var.getMeasuredHeight());
            }
            canvas.translate(sz0Var.getX(), sz0Var.getY());
            sz0Var.draw(canvas);
            canvas.restore();
        }
        h3bVar.L0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            h3b h3bVar = this.d;
            if (h3bVar.b.isAttachedToWindow()) {
                h3bVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        h3b h3bVar = this.d;
        if (view == h3bVar.k1) {
            return false;
        }
        if (view != h3bVar.V1) {
            canvas.save();
            canvas.clipPath(this.c);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        h3b h3bVar = this.d;
        FrameLayout frameLayout = h3bVar.e2;
        wy0 wy0Var = h3bVar.L2;
        if (wy0Var != null) {
            int finalHeight = h3bVar.W1.getFinalHeight();
            int k1 = h3bVar.k1();
            if (h3bVar.T2.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            wy0Var.H(finalHeight, k1 + i5);
        }
        h3bVar.J1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        h3b h3bVar = this.d;
        FrameLayout frameLayout = h3bVar.e2;
        int K = h3bVar.K();
        int i4 = 0;
        setPadding(0, 0, 0, K);
        d3b d3bVar = h3bVar.W1;
        d3bVar.N.setPadding(0, 0, 0, K);
        int size = View.MeasureSpec.getSize(i2);
        h3bVar.m1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof yl5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(bm.M(100.0f), 1073741824));
            } else if (childAt == h3bVar.j1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - K, 1073741824));
            } else {
                if (childAt.getLayoutParams() != null && childAt.getLayoutParams().height == -1) {
                    i3 = size;
                } else {
                    i3 = 9999;
                }
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE));
            }
        }
        setMeasuredDimension(size2, size);
        wy0 wy0Var = h3bVar.L2;
        if (wy0Var != null) {
            int finalHeight = d3bVar.getFinalHeight();
            int k1 = h3bVar.k1();
            if (h3bVar.T2.d(1) && frameLayout.getVisibility() == 0) {
                i4 = frameLayout.getMeasuredHeight();
            }
            wy0Var.H(finalHeight, k1 + i4);
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - bm.n);
        }
    }
}
