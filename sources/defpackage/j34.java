package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
public final class j34 extends kf9 {
    public final byte i3;
    public boolean j3;
    public boolean k3;
    public final FrameLayout l3;

    public j34(FrameLayout frameLayout, Context context, byte b) {
        super(context, null);
        this.i3 = b;
        this.l3 = frameLayout;
    }

    public final void I1(Canvas canvas) {
        this.j3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof lf9) {
                lf9 lf9Var = (lf9) getChildAt(i);
                canvas.save();
                canvas.translate(lf9Var.getX(), lf9Var.getY());
                xab xabVar = (xab) lf9Var;
                if (xabVar.P) {
                    xabVar.b(canvas, this);
                }
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        switch (this.i3) {
            case 1:
                super.Q0(canvas, rectF, j);
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof lf9) {
                        float x = childAt.getX();
                        float y = childAt.getY();
                        if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                            canvas.save();
                            canvas.translate(x, y);
                            xab xabVar = (xab) ((lf9) childAt);
                            if (xabVar.P) {
                                xabVar.b(canvas, this);
                            }
                            canvas.restore();
                        }
                    }
                }
                return;
            default:
                super.Q0(canvas, rectF, j);
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.i3) {
            case 1:
                I1(canvas);
                ((t54) this.l3).p2.g();
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void invalidate() {
        switch (this.i3) {
            case 1:
                if (!this.j3) {
                    super.invalidate();
                    this.j3 = true;
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        wie wieVar = this.r2;
        FrameLayout frameLayout = this.l3;
        switch (b) {
            case 0:
                t54 t54Var = (t54) frameLayout;
                boolean h = my2.e().h(motionEvent, t54Var.l0, t54Var.j2, wieVar);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 1:
                t54 t54Var2 = (t54) frameLayout;
                if (!t54Var2.f) {
                    my2 e = my2.e();
                    j34 j34Var = t54Var2.H0;
                    t54Var2.getMeasuredHeight();
                    boolean h2 = e.h(motionEvent, j34Var, t54Var2.j2, wieVar);
                    if (super.onInterceptTouchEvent(motionEvent) || h2) {
                        return true;
                    }
                }
                return false;
            default:
                enb enbVar = (enb) frameLayout;
                boolean h3 = my2.e().h(motionEvent, enbVar.e, enb.a(enbVar), wieVar);
                if (super.onInterceptTouchEvent(motionEvent) || h3) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.i3;
        FrameLayout frameLayout = this.l3;
        switch (b) {
            case 0:
                t54 t54Var = (t54) frameLayout;
                if (t54Var.u0 && t54Var.r0.K > 1) {
                    this.j3 = true;
                    t54Var.m0.g1(0, 0);
                    t54Var.s0.setVisibility(0);
                    t54Var.t0.k(0, 0);
                    t54Var.u0 = false;
                    this.j3 = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                t54Var.k(true);
                return;
            case 1:
                t54 t54Var2 = (t54) frameLayout;
                if (t54Var2.M0 && t54Var2.C0.b() > 0) {
                    this.k3 = true;
                    t54Var2.I0.g1(0, 0);
                    t54Var2.M0 = false;
                    this.k3 = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                t54Var2.n(true);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.i3) {
            case 0:
                super.onMeasure(i, i2);
                if (!this.k3) {
                    ((t54) this.l3).r0.f();
                    this.k3 = true;
                    return;
                }
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void q0(int i) {
        int i2;
        byte b = this.i3;
        FrameLayout frameLayout = this.l3;
        switch (b) {
            case 1:
                t54 t54Var = (t54) frameLayout;
                o54 o54Var = t54Var.D0;
                if (t54Var.G0 != null) {
                    o34 o34Var = t54Var.F0;
                    if (t54Var.H0.canScrollVertically(-1)) {
                        i2 = nm.i1();
                    } else {
                        i2 = 0;
                    }
                    o34Var.setUnderlineHeight(i2);
                }
                if (o54Var != null && getAdapter() == o54Var && o54Var.d == 0) {
                    o54 o54Var2 = o54Var.S.x;
                    if (!o54Var2.U.K0.J && !o54Var2.H) {
                        if (t54Var.I0.M0() + 50 > o54Var.b()) {
                            n54 n54Var = o54Var.S;
                            Objects.requireNonNull(n54Var);
                            nm.h3(new l34(n54Var, (byte) 0));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                boolean canScrollHorizontally = canScrollHorizontally(-1);
                boolean canScrollHorizontally2 = canScrollHorizontally(1);
                if (this.j3 != canScrollHorizontally || this.k3 != canScrollHorizontally2) {
                    j1b j1bVar = ((enb) frameLayout).d;
                    if (j1bVar != null) {
                        j1bVar.invalidate();
                    }
                    this.j3 = canScrollHorizontally;
                    this.k3 = canScrollHorizontally2;
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.i3) {
            case 0:
                if (!this.j3) {
                    super.requestLayout();
                    return;
                }
                return;
            case 1:
                if (!this.k3) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }
}
