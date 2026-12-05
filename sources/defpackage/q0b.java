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
public final class q0b extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final d2b d;

    public q0b(d2b d2bVar, Context context) {
        super(context);
        this.d = d2bVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        d2b d2bVar = this.d;
        return (d2bVar.S2.a(3) * d2bVar.u2.getMeasuredHeight()) + (d2bVar.S2.a(2) * d2bVar.s2.getMeasuredHeight()) + (d2bVar.S2.a(1) * d2bVar.j2.getMeasuredHeight()) + (d2bVar.S2.a(0) * d2bVar.X1.getMeasuredHeight()) + d2bVar.W1.getRealHeight() + 0.0f;
    }

    public final float b() {
        f1b f1bVar;
        float max = Math.max(0.0f, getHeight() - a());
        d2b d2bVar = this.d;
        td9 td9Var = d2bVar.j1;
        int childCount = td9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = td9Var.getChildAt(childCount);
            td9Var.getClass();
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                if (S == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (S == 1) {
                    max = childAt.getY();
                    break;
                } else if (S == 0) {
                    max = childAt.getY() - d2bVar.W1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (d2bVar.S2.a(4) * d2bVar.K()) + max;
        Float f = d2bVar.R2;
        if (f != null && (f1bVar = d2bVar.S2) != null && f1bVar.c < 1.0f) {
            return pl.T1(f.floatValue(), a, d2bVar.S2.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        d2b d2bVar = this.d;
        o0b o0bVar = d2bVar.V1;
        o0bVar.setTranslationY(b - o0bVar.getHeight());
        float l = Utilities.l(pl.z1(b - o0bVar.getHeight(), 0.0f, pl.M(32.0f)));
        o0bVar.setAlpha(d2bVar.S2.a(0) * l);
        o0bVar.setScaleX(pl.T1(0.5f, 1.0f, l));
        o0bVar.setScaleY(pl.T1(0.5f, 1.0f, l));
        z1b z1bVar = d2bVar.W1;
        z1bVar.setTranslationY(b);
        d2bVar.X1.setTranslationY(z1bVar.getRealHeight() + b);
        d2bVar.j2.setTranslationY(z1bVar.getRealHeight() + b);
        d2bVar.s2.setTranslationY(z1bVar.getRealHeight() + b);
        d2bVar.u2.setTranslationY(z1bVar.getRealHeight() + b);
        FrameLayout frameLayout = d2bVar.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - pl.n);
        }
        pl.T3(d2bVar.f2, d2bVar.j1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        d2b d2bVar = this.d;
        iz0 iz0Var = d2bVar.k1;
        FrameLayout frameLayout = d2bVar.c2;
        d2bVar.M0(canvas, this);
        canvas.save();
        float b = b();
        float M = pl.M(12.0f);
        RectF rectF = this.a;
        rectF.set(d2bVar.s0, b, getWidth() - d2bVar.s0, getHeight() + M);
        int v0 = lvb.v0(lvb.h5, d2bVar.H0);
        Paint paint = this.b;
        paint.setColor(v0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(d2bVar.s0, getHeight() - getPaddingBottom(), getWidth() - d2bVar.s0, getHeight(), paint);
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
        d2bVar.L0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            d2b d2bVar = this.d;
            if (d2bVar.b.isAttachedToWindow()) {
                d2bVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d2b d2bVar = this.d;
        if (view == d2bVar.k1) {
            return false;
        }
        if (view != d2bVar.V1) {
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
        d2b d2bVar = this.d;
        FrameLayout frameLayout = d2bVar.e2;
        my0 my0Var = d2bVar.K2;
        if (my0Var != null) {
            int finalHeight = d2bVar.W1.getFinalHeight();
            int k1 = d2bVar.k1();
            if (d2bVar.S2.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            my0Var.H(finalHeight, k1 + i5);
        }
        d2bVar.J1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        d2b d2bVar = this.d;
        FrameLayout frameLayout = d2bVar.e2;
        int K = d2bVar.K();
        int i4 = 0;
        setPadding(0, 0, 0, K);
        z1b z1bVar = d2bVar.W1;
        z1bVar.N.setPadding(0, 0, 0, K);
        int size = View.MeasureSpec.getSize(i2);
        d2bVar.m1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof ok5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(pl.M(100.0f), 1073741824));
            } else if (childAt == d2bVar.j1) {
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
        my0 my0Var = d2bVar.K2;
        if (my0Var != null) {
            int finalHeight = z1bVar.getFinalHeight();
            int k1 = d2bVar.k1();
            if (d2bVar.S2.d(1) && frameLayout.getVisibility() == 0) {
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
