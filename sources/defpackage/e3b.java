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
public final class e3b extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final t4b d;

    public e3b(t4b t4bVar, Context context) {
        super(context);
        this.d = t4bVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        t4b t4bVar = this.d;
        return (t4bVar.W2.a(3) * t4bVar.x2.getMeasuredHeight()) + (t4bVar.W2.a(2) * t4bVar.v2.getMeasuredHeight()) + (t4bVar.W2.a(1) * t4bVar.m2.getMeasuredHeight()) + (t4bVar.W2.a(0) * t4bVar.X1.getMeasuredHeight()) + t4bVar.W1.getRealHeight() + 0.0f;
    }

    public final float b() {
        u3b u3bVar;
        float max = Math.max(0.0f, getHeight() - a());
        t4b t4bVar = this.d;
        eg9 eg9Var = t4bVar.j1;
        int childCount = eg9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = eg9Var.getChildAt(childCount);
            eg9Var.getClass();
            int T = RecyclerView.T(childAt);
            if (T >= 0) {
                if (T == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (T == 1) {
                    max = childAt.getY();
                    break;
                } else if (T == 0) {
                    max = childAt.getY() - t4bVar.W1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (t4bVar.W2.a(4) * t4bVar.K()) + max;
        Float f = t4bVar.V2;
        if (f != null && (u3bVar = t4bVar.W2) != null && u3bVar.c < 1.0f) {
            return bm.U1(f.floatValue(), a, t4bVar.W2.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        t4b t4bVar = this.d;
        c3b c3bVar = t4bVar.V1;
        c3bVar.setTranslationY(b - c3bVar.getHeight());
        float l = Utilities.l(bm.A1(b - c3bVar.getHeight(), 0.0f, bm.M(32.0f)));
        c3bVar.setAlpha(t4bVar.W2.a(0) * l);
        c3bVar.setScaleX(bm.U1(0.5f, 1.0f, l));
        c3bVar.setScaleY(bm.U1(0.5f, 1.0f, l));
        p4b p4bVar = t4bVar.W1;
        p4bVar.setTranslationY(b);
        t4bVar.X1.setTranslationY(p4bVar.getRealHeight() + b);
        t4bVar.m2.setTranslationY(p4bVar.getRealHeight() + b);
        t4bVar.v2.setTranslationY(p4bVar.getRealHeight() + b);
        t4bVar.x2.setTranslationY(p4bVar.getRealHeight() + b);
        FrameLayout frameLayout = t4bVar.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - bm.n);
        }
        bm.U3(t4bVar.i2, t4bVar.j1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        t4b t4bVar = this.d;
        sz0 sz0Var = t4bVar.k1;
        FrameLayout frameLayout = t4bVar.f2;
        t4bVar.M0(canvas, this);
        canvas.save();
        float b = b();
        p4b p4bVar = t4bVar.W1;
        if (p4bVar != null && p4bVar.P) {
            f = 20.0f;
        } else {
            f = 12.0f;
        }
        float M = bm.M(f);
        RectF rectF = this.a;
        rectF.set(t4bVar.s0, b, getWidth() - t4bVar.s0, getHeight() + M);
        int u0 = eyb.u0(eyb.b5, t4bVar.H0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(t4bVar.s0, getHeight() - getPaddingBottom(), getWidth() - t4bVar.s0, getHeight(), paint);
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
        t4bVar.L0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            t4b t4bVar = this.d;
            if (t4bVar.b.isAttachedToWindow()) {
                t4bVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        t4b t4bVar = this.d;
        if (view == t4bVar.k1) {
            return false;
        }
        if (view != t4bVar.V1) {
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
        t4b t4bVar = this.d;
        FrameLayout frameLayout = t4bVar.h2;
        wy0 wy0Var = t4bVar.O2;
        if (wy0Var != null) {
            int finalHeight = t4bVar.W1.getFinalHeight();
            int l1 = t4bVar.l1();
            if (t4bVar.W2.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            wy0Var.H(finalHeight, l1 + i5);
        }
        t4bVar.L1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        t4b t4bVar = this.d;
        FrameLayout frameLayout = t4bVar.h2;
        int K = t4bVar.K();
        int i4 = 0;
        setPadding(0, 0, 0, K);
        p4b p4bVar = t4bVar.W1;
        p4bVar.N.setPadding(0, 0, 0, K);
        int size = View.MeasureSpec.getSize(i2);
        t4bVar.m1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof vm5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(bm.M(100.0f), 1073741824));
            } else if (childAt == t4bVar.j1) {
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
        wy0 wy0Var = t4bVar.O2;
        if (wy0Var != null) {
            int finalHeight = p4bVar.getFinalHeight();
            int l1 = t4bVar.l1();
            if (t4bVar.W2.d(1) && frameLayout.getVisibility() == 0) {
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
