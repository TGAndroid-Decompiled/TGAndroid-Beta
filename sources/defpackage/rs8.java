package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.telegram.ui.ActionBar.a;
public abstract class rs8 extends NestedScrollView {
    public final Paint c0;
    public final h8b d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final Method i0;
    public final OverScroller j0;
    public boolean k0;
    public int l0;
    public int m0;
    public float n0;
    public boolean o0;
    public int p0;
    public final us8 q0;
    public final FrameLayout r0;

    public rs8(Context context, us8 us8Var, FrameLayout frameLayout) {
        super(context);
        Paint paint = new Paint(1);
        this.c0 = paint;
        this.n0 = 1.0f;
        this.p0 = -1;
        this.q0 = us8Var;
        this.r0 = frameLayout;
        setClipChildren(false);
        setOverScrollMode(2);
        paint.setColor(-16777216);
        setFadingEdgeLength(cn.M(12.0f));
        setVerticalFadingEdgeEnabled(true);
        setWillNotDraw(false);
        h8b h8bVar = new h8b((Object) us8Var, (pt4) h8b.p, 0.0f);
        this.d0 = h8bVar;
        h8bVar.m.b(100.0f);
        h8bVar.f(1.0f);
        h8bVar.b(new a40(this, (byte) 11));
        h8bVar.a(new cz0(this, (byte) 8));
        h8bVar.m.a(1.0f);
        try {
            Method declaredMethod = NestedScrollView.class.getDeclaredMethod("a", null);
            this.i0 = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (Exception e) {
            this.i0 = null;
            rk4.g(e, true);
        }
        try {
            Field declaredField = NestedScrollView.class.getDeclaredField("d");
            declaredField.setAccessible(true);
            this.j0 = (OverScroller) declaredField.get(this);
        } catch (Exception e2) {
            this.j0 = null;
            rk4.g(e2, true);
        }
    }

    @Override
    public final boolean A(int i, int i2) {
        if (i2 == 0) {
            this.d0.d();
            this.e0 = true;
            this.f0 = this.q0.getTranslationY();
            F();
        }
        return true;
    }

    @Override
    public final void C(int i) {
        OverScroller overScroller;
        if (this.e0 && i == 0) {
            this.e0 = false;
            if (this.f0 != 0.0f && (overScroller = this.j0) != null && overScroller.isFinished()) {
                float f = this.h0;
                h8b h8bVar = this.d0;
                if (!h8bVar.f) {
                    h8bVar.a = f;
                    h8bVar.h();
                }
            }
            E();
        }
    }

    public boolean D() {
        return true;
    }

    public final void H(int r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rs8.H(int, int):void");
    }

    @Override
    public final void computeScroll() {
        OverScroller overScroller;
        super.computeScroll();
        if (!this.e0 && this.f0 != 0.0f && (overScroller = this.j0) != null && overScroller.isFinished()) {
            h8b h8bVar = this.d0;
            if (!h8bVar.f) {
                h8bVar.a = 0.0f;
                h8bVar.h();
            }
        }
        G();
    }

    @Override
    public final void draw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        int scrollY = getScrollY();
        int save = canvas.save();
        int i = height + scrollY;
        canvas.clipRect(0, scrollY, width, i);
        Paint paint = this.c0;
        paint.setAlpha((int) (this.n0 * 127.0f));
        canvas.drawRect(0.0f, this.q0.getTranslationY() + this.r0.getTop(), width, i, paint);
        super.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override
    public final boolean f(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        float f;
        int i4;
        iArr[1] = 0;
        if (!this.e0 || (((this.f0) <= 0.0f || i2 <= 0) && (f >= 0.0f || i2 >= 0))) {
            return false;
        }
        float f2 = i2;
        float f3 = f - f2;
        if (i4 > 0) {
            if (f3 < 0.0f) {
                this.f0 = 0.0f;
                iArr[1] = (int) (f2 + f3 + 0.0f);
            } else {
                this.f0 = f3;
                iArr[1] = i2;
            }
        } else if (f3 > 0.0f) {
            this.f0 = 0.0f;
            iArr[1] = (int) (f2 + f3 + 0.0f);
        } else {
            this.f0 = f3;
            iArr[1] = i2;
        }
        G();
        this.q0.setTranslationY(this.f0);
        return true;
    }

    @Override
    public final void g(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        int i6;
        float f;
        float f2;
        float f3;
        if (i4 != 0) {
            if (D()) {
                i6 = cn.m;
            } else {
                i6 = 0;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i6;
            int round = Math.round((1.0f - Math.abs((-this.f0) / (this.r0.getTop() - currentActionBarHeight))) * i4);
            if (round != 0) {
                boolean z = this.e0;
                us8 us8Var = this.q0;
                if (!z) {
                    h8b h8bVar = this.d0;
                    if (!h8bVar.f) {
                        OverScroller overScroller = this.j0;
                        if (overScroller != null) {
                            f = overScroller.getCurrVelocity();
                        } else {
                            f = Float.NaN;
                        }
                        if (!Float.isNaN(f)) {
                            Point point = cn.q;
                            if (point.x > point.y) {
                                f3 = 3000.0f;
                            } else {
                                f3 = 5000.0f;
                            }
                            float min = Math.min(f3, f);
                            round = (int) ((round * min) / f);
                            f2 = min * (-this.g0);
                        } else {
                            f2 = 0.0f;
                        }
                        if (round != 0) {
                            float f4 = this.f0 - round;
                            this.f0 = f4;
                            us8Var.setTranslationY(f4);
                        }
                        if (!h8bVar.f) {
                            h8bVar.a = f2;
                            h8bVar.h();
                        }
                    }
                } else {
                    float f5 = this.f0 - round;
                    this.f0 = f5;
                    us8Var.setTranslationY(f5);
                }
            }
            G();
        }
    }

    @Override
    public float getBottomFadingEdgeStrength() {
        return 1.0f;
    }

    public int getPendingMarginTopDiff() {
        int i = this.p0;
        if (i >= 0) {
            return i - ((ViewGroup.MarginLayoutParams) this.r0.getLayoutParams()).topMargin;
        }
        return 0;
    }

    @Override
    public float getTopFadingEdgeStrength() {
        return 1.0f;
    }

    @Override
    public final void i(int i) {
        super.i(i);
        this.g0 = Math.signum(i);
        this.h0 = 0.0f;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        H(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (motionEvent.getY() < this.q0.getTranslationY() + (this.r0.getTop() - getScrollY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void E() {
    }

    public void F() {
    }

    public void G() {
    }
}
