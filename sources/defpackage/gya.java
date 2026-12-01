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
public final class gya extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final tza d;

    public gya(tza tzaVar, Context context) {
        super(context);
        this.d = tzaVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        tza tzaVar = this.d;
        return (tzaVar.S2.a(3) * tzaVar.u2.getMeasuredHeight()) + (tzaVar.S2.a(2) * tzaVar.s2.getMeasuredHeight()) + (tzaVar.S2.a(1) * tzaVar.j2.getMeasuredHeight()) + (tzaVar.S2.a(0) * tzaVar.X1.getMeasuredHeight()) + tzaVar.W1.getRealHeight() + 0.0f;
    }

    public final float b() {
        vya vyaVar;
        float max = Math.max(0.0f, getHeight() - a());
        tza tzaVar = this.d;
        qb9 qb9Var = tzaVar.j1;
        int childCount = qb9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = qb9Var.getChildAt(childCount);
            qb9Var.getClass();
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                if (S == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (S == 1) {
                    max = childAt.getY();
                    break;
                } else if (S == 0) {
                    max = childAt.getY() - tzaVar.W1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (tzaVar.S2.a(4) * tzaVar.K()) + max;
        Float f = tzaVar.R2;
        if (f != null && (vyaVar = tzaVar.S2) != null && vyaVar.c < 1.0f) {
            return gl.S1(f.floatValue(), a, tzaVar.S2.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        tza tzaVar = this.d;
        eya eyaVar = tzaVar.V1;
        eyaVar.setTranslationY(b - eyaVar.getHeight());
        float l = Utilities.l(gl.y1(b - eyaVar.getHeight(), 0.0f, gl.M(32.0f)));
        eyaVar.setAlpha(tzaVar.S2.a(0) * l);
        eyaVar.setScaleX(gl.S1(0.5f, 1.0f, l));
        eyaVar.setScaleY(gl.S1(0.5f, 1.0f, l));
        pza pzaVar = tzaVar.W1;
        pzaVar.setTranslationY(b);
        tzaVar.X1.setTranslationY(pzaVar.getRealHeight() + b);
        tzaVar.j2.setTranslationY(pzaVar.getRealHeight() + b);
        tzaVar.s2.setTranslationY(pzaVar.getRealHeight() + b);
        tzaVar.u2.setTranslationY(pzaVar.getRealHeight() + b);
        FrameLayout frameLayout = tzaVar.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - gl.n);
        }
        gl.S3(tzaVar.f2, tzaVar.j1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        tza tzaVar = this.d;
        vy0 vy0Var = tzaVar.k1;
        FrameLayout frameLayout = tzaVar.c2;
        tzaVar.M0(canvas, this);
        canvas.save();
        float b = b();
        float M = gl.M(12.0f);
        RectF rectF = this.a;
        rectF.set(tzaVar.s0, b, getWidth() - tzaVar.s0, getHeight() + M);
        int v0 = zsb.v0(zsb.h5, tzaVar.H0);
        Paint paint = this.b;
        paint.setColor(v0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(tzaVar.s0, getHeight() - getPaddingBottom(), getWidth() - tzaVar.s0, getHeight(), paint);
            paint.setAlpha(255);
        }
        c();
        canvas.restore();
        if (vy0Var != null && vy0Var.getVisibility() == 0 && vy0Var.getAlpha() > 0.0f) {
            if (vy0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(vy0Var.getX(), vy0Var.getY(), vy0Var.getMeasuredWidth() + vy0Var.getX(), vy0Var.getMeasuredHeight() + vy0Var.getY(), (int) (vy0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(vy0Var.getX(), vy0Var.getY(), vy0Var.getX() + vy0Var.getMeasuredWidth(), vy0Var.getY() + vy0Var.getMeasuredHeight());
            }
            canvas.translate(vy0Var.getX(), vy0Var.getY());
            vy0Var.draw(canvas);
            canvas.restore();
        }
        tzaVar.L0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            tza tzaVar = this.d;
            if (tzaVar.b.isAttachedToWindow()) {
                tzaVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        tza tzaVar = this.d;
        if (view == tzaVar.k1) {
            return false;
        }
        if (view != tzaVar.V1) {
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
        tza tzaVar = this.d;
        FrameLayout frameLayout = tzaVar.e2;
        zx0 zx0Var = tzaVar.K2;
        if (zx0Var != null) {
            int finalHeight = tzaVar.W1.getFinalHeight();
            int k1 = tzaVar.k1();
            if (tzaVar.S2.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            zx0Var.H(finalHeight, k1 + i5);
        }
        tzaVar.J1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        tza tzaVar = this.d;
        FrameLayout frameLayout = tzaVar.e2;
        int K = tzaVar.K();
        int i4 = 0;
        setPadding(0, 0, 0, K);
        pza pzaVar = tzaVar.W1;
        pzaVar.N.setPadding(0, 0, 0, K);
        int size = View.MeasureSpec.getSize(i2);
        tzaVar.m1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof kj5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(gl.M(100.0f), 1073741824));
            } else if (childAt == tzaVar.j1) {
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
        zx0 zx0Var = tzaVar.K2;
        if (zx0Var != null) {
            int finalHeight = pzaVar.getFinalHeight();
            int k1 = tzaVar.k1();
            if (tzaVar.S2.d(1) && frameLayout.getVisibility() == 0) {
                i4 = frameLayout.getMeasuredHeight();
            }
            zx0Var.H(finalHeight, k1 + i4);
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - gl.n);
        }
    }
}
