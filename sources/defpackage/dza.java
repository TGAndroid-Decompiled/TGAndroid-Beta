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
public final class dza extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final q0b d;

    public dza(q0b q0bVar, Context context) {
        super(context);
        this.d = q0bVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        q0b q0bVar = this.d;
        return (q0bVar.S2.a(3) * q0bVar.u2.getMeasuredHeight()) + (q0bVar.S2.a(2) * q0bVar.s2.getMeasuredHeight()) + (q0bVar.S2.a(1) * q0bVar.j2.getMeasuredHeight()) + (q0bVar.S2.a(0) * q0bVar.X1.getMeasuredHeight()) + q0bVar.W1.getRealHeight() + 0.0f;
    }

    public final float b() {
        sza szaVar;
        float max = Math.max(0.0f, getHeight() - a());
        q0b q0bVar = this.d;
        mc9 mc9Var = q0bVar.j1;
        int childCount = mc9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = mc9Var.getChildAt(childCount);
            mc9Var.getClass();
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                if (S == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (S == 1) {
                    max = childAt.getY();
                    break;
                } else if (S == 0) {
                    max = childAt.getY() - q0bVar.W1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (q0bVar.S2.a(4) * q0bVar.K()) + max;
        Float f = q0bVar.R2;
        if (f != null && (szaVar = q0bVar.S2) != null && szaVar.c < 1.0f) {
            return pl.T1(f.floatValue(), a, q0bVar.S2.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        q0b q0bVar = this.d;
        bza bzaVar = q0bVar.V1;
        bzaVar.setTranslationY(b - bzaVar.getHeight());
        float l = Utilities.l(pl.z1(b - bzaVar.getHeight(), 0.0f, pl.M(32.0f)));
        bzaVar.setAlpha(q0bVar.S2.a(0) * l);
        bzaVar.setScaleX(pl.T1(0.5f, 1.0f, l));
        bzaVar.setScaleY(pl.T1(0.5f, 1.0f, l));
        m0b m0bVar = q0bVar.W1;
        m0bVar.setTranslationY(b);
        q0bVar.X1.setTranslationY(m0bVar.getRealHeight() + b);
        q0bVar.j2.setTranslationY(m0bVar.getRealHeight() + b);
        q0bVar.s2.setTranslationY(m0bVar.getRealHeight() + b);
        q0bVar.u2.setTranslationY(m0bVar.getRealHeight() + b);
        FrameLayout frameLayout = q0bVar.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - pl.n);
        }
        pl.T3(q0bVar.f2, q0bVar.j1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        q0b q0bVar = this.d;
        iz0 iz0Var = q0bVar.k1;
        FrameLayout frameLayout = q0bVar.c2;
        q0bVar.M0(canvas, this);
        canvas.save();
        float b = b();
        float M = pl.M(12.0f);
        RectF rectF = this.a;
        rectF.set(q0bVar.s0, b, getWidth() - q0bVar.s0, getHeight() + M);
        int v0 = wtb.v0(wtb.h5, q0bVar.H0);
        Paint paint = this.b;
        paint.setColor(v0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(q0bVar.s0, getHeight() - getPaddingBottom(), getWidth() - q0bVar.s0, getHeight(), paint);
            paint.setAlpha(255);
        }
        c();
        canvas.restore();
        if (iz0Var != null && iz0Var.getVisibility() == 0 && iz0Var.getAlpha() > 0.0f) {
            if (iz0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(iz0Var.getX(), iz0Var.getY(), iz0Var.getMeasuredWidth() + iz0Var.getX(), iz0Var.getMeasuredHeight() + iz0Var.getY(), (int) (iz0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(iz0Var.getX(), iz0Var.getY(), iz0Var.getX() + iz0Var.getMeasuredWidth(), iz0Var.getY() + iz0Var.getMeasuredHeight());
            }
            canvas.translate(iz0Var.getX(), iz0Var.getY());
            iz0Var.draw(canvas);
            canvas.restore();
        }
        q0bVar.L0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            q0b q0bVar = this.d;
            if (q0bVar.b.isAttachedToWindow()) {
                q0bVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        q0b q0bVar = this.d;
        if (view == q0bVar.k1) {
            return false;
        }
        if (view != q0bVar.V1) {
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
        q0b q0bVar = this.d;
        FrameLayout frameLayout = q0bVar.e2;
        my0 my0Var = q0bVar.K2;
        if (my0Var != null) {
            int finalHeight = q0bVar.W1.getFinalHeight();
            int k1 = q0bVar.k1();
            if (q0bVar.S2.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            my0Var.H(finalHeight, k1 + i5);
        }
        q0bVar.J1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        q0b q0bVar = this.d;
        FrameLayout frameLayout = q0bVar.e2;
        int K = q0bVar.K();
        int i4 = 0;
        setPadding(0, 0, 0, K);
        m0b m0bVar = q0bVar.W1;
        m0bVar.N.setPadding(0, 0, 0, K);
        int size = View.MeasureSpec.getSize(i2);
        q0bVar.m1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof gk5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(pl.M(100.0f), 1073741824));
            } else if (childAt == q0bVar.j1) {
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
        my0 my0Var = q0bVar.K2;
        if (my0Var != null) {
            int finalHeight = m0bVar.getFinalHeight();
            int k1 = q0bVar.k1();
            if (q0bVar.S2.d(1) && frameLayout.getVisibility() == 0) {
                i4 = frameLayout.getMeasuredHeight();
            }
            my0Var.H(finalHeight, k1 + i4);
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - pl.n);
        }
    }
}
