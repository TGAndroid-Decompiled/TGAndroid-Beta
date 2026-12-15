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
public final class d3b extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final s4b d;

    public d3b(s4b s4bVar, Context context) {
        super(context);
        this.d = s4bVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        s4b s4bVar = this.d;
        return (s4bVar.W2.a(3) * s4bVar.x2.getMeasuredHeight()) + (s4bVar.W2.a(2) * s4bVar.v2.getMeasuredHeight()) + (s4bVar.W2.a(1) * s4bVar.m2.getMeasuredHeight()) + (s4bVar.W2.a(0) * s4bVar.X1.getMeasuredHeight()) + s4bVar.W1.getRealHeight() + 0.0f;
    }

    public final float b() {
        t3b t3bVar;
        float max = Math.max(0.0f, getHeight() - a());
        s4b s4bVar = this.d;
        dg9 dg9Var = s4bVar.j1;
        int childCount = dg9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = dg9Var.getChildAt(childCount);
            dg9Var.getClass();
            int T = RecyclerView.T(childAt);
            if (T >= 0) {
                if (T == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (T == 1) {
                    max = childAt.getY();
                    break;
                } else if (T == 0) {
                    max = childAt.getY() - s4bVar.W1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (s4bVar.W2.a(4) * s4bVar.K()) + max;
        Float f = s4bVar.V2;
        if (f != null && (t3bVar = s4bVar.W2) != null && t3bVar.c < 1.0f) {
            return bm.U1(f.floatValue(), a, s4bVar.W2.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        s4b s4bVar = this.d;
        b3b b3bVar = s4bVar.V1;
        b3bVar.setTranslationY(b - b3bVar.getHeight());
        float l = Utilities.l(bm.A1(b - b3bVar.getHeight(), 0.0f, bm.M(32.0f)));
        b3bVar.setAlpha(s4bVar.W2.a(0) * l);
        b3bVar.setScaleX(bm.U1(0.5f, 1.0f, l));
        b3bVar.setScaleY(bm.U1(0.5f, 1.0f, l));
        o4b o4bVar = s4bVar.W1;
        o4bVar.setTranslationY(b);
        s4bVar.X1.setTranslationY(o4bVar.getRealHeight() + b);
        s4bVar.m2.setTranslationY(o4bVar.getRealHeight() + b);
        s4bVar.v2.setTranslationY(o4bVar.getRealHeight() + b);
        s4bVar.x2.setTranslationY(o4bVar.getRealHeight() + b);
        FrameLayout frameLayout = s4bVar.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - bm.n);
        }
        bm.U3(s4bVar.i2, s4bVar.j1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        s4b s4bVar = this.d;
        sz0 sz0Var = s4bVar.k1;
        FrameLayout frameLayout = s4bVar.f2;
        s4bVar.M0(canvas, this);
        canvas.save();
        float b = b();
        o4b o4bVar = s4bVar.W1;
        if (o4bVar != null && o4bVar.P) {
            f = 20.0f;
        } else {
            f = 12.0f;
        }
        float M = bm.M(f);
        RectF rectF = this.a;
        rectF.set(s4bVar.s0, b, getWidth() - s4bVar.s0, getHeight() + M);
        int u0 = cyb.u0(cyb.b5, s4bVar.H0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(s4bVar.s0, getHeight() - getPaddingBottom(), getWidth() - s4bVar.s0, getHeight(), paint);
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
        s4bVar.L0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            s4b s4bVar = this.d;
            if (s4bVar.b.isAttachedToWindow()) {
                s4bVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        s4b s4bVar = this.d;
        if (view == s4bVar.k1) {
            return false;
        }
        if (view != s4bVar.V1) {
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
        s4b s4bVar = this.d;
        FrameLayout frameLayout = s4bVar.h2;
        wy0 wy0Var = s4bVar.O2;
        if (wy0Var != null) {
            int finalHeight = s4bVar.W1.getFinalHeight();
            int l1 = s4bVar.l1();
            if (s4bVar.W2.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            wy0Var.H(finalHeight, l1 + i5);
        }
        s4bVar.L1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        s4b s4bVar = this.d;
        FrameLayout frameLayout = s4bVar.h2;
        int K = s4bVar.K();
        int i4 = 0;
        setPadding(0, 0, 0, K);
        o4b o4bVar = s4bVar.W1;
        o4bVar.N.setPadding(0, 0, 0, K);
        int size = View.MeasureSpec.getSize(i2);
        s4bVar.m1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof um5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(bm.M(100.0f), 1073741824));
            } else if (childAt == s4bVar.j1) {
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
        wy0 wy0Var = s4bVar.O2;
        if (wy0Var != null) {
            int finalHeight = o4bVar.getFinalHeight();
            int l1 = s4bVar.l1();
            if (s4bVar.W2.d(1) && frameLayout.getVisibility() == 0) {
                i4 = frameLayout.getMeasuredHeight();
            }
            wy0Var.H(finalHeight, l1 + i4);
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
