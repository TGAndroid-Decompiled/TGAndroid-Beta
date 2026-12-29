package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
public final class k34 extends ch9 {
    public final byte i3;
    public boolean j3;
    public boolean k3;
    public final FrameLayout l3;

    public k34(FrameLayout frameLayout, Context context, byte b) {
        super(context, null);
        this.i3 = b;
        this.l3 = frameLayout;
    }

    public final void I1(Canvas canvas) {
        this.j3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof dh9) {
                dh9 dh9Var = (dh9) getChildAt(i);
                canvas.save();
                canvas.translate(dh9Var.getX(), dh9Var.getY());
                qcb qcbVar = (qcb) dh9Var;
                if (qcbVar.P) {
                    qcbVar.b(canvas, this);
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
                    if (childAt instanceof dh9) {
                        float x = childAt.getX();
                        float y = childAt.getY();
                        if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                            canvas.save();
                            canvas.translate(x, y);
                            qcb qcbVar = (qcb) ((dh9) childAt);
                            if (qcbVar.P) {
                                qcbVar.b(canvas, this);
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
                ((u54) this.l3).p2.g();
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
        ule uleVar = this.r2;
        FrameLayout frameLayout = this.l3;
        switch (b) {
            case 0:
                u54 u54Var = (u54) frameLayout;
                boolean h = oy2.e().h(motionEvent, u54Var.l0, u54Var.j2, uleVar);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 1:
                u54 u54Var2 = (u54) frameLayout;
                if (!u54Var2.f) {
                    oy2 e = oy2.e();
                    k34 k34Var = u54Var2.H0;
                    u54Var2.getMeasuredHeight();
                    boolean h2 = e.h(motionEvent, k34Var, u54Var2.j2, uleVar);
                    if (super.onInterceptTouchEvent(motionEvent) || h2) {
                        return true;
                    }
                }
                return false;
            default:
                mpb mpbVar = (mpb) frameLayout;
                boolean h3 = oy2.e().h(motionEvent, mpbVar.e, mpb.a(mpbVar), uleVar);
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
                u54 u54Var = (u54) frameLayout;
                if (u54Var.u0 && u54Var.r0.K > 1) {
                    this.j3 = true;
                    u54Var.m0.g1(0, 0);
                    u54Var.s0.setVisibility(0);
                    u54Var.t0.k(0, 0);
                    u54Var.u0 = false;
                    this.j3 = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                u54Var.k(true);
                return;
            case 1:
                u54 u54Var2 = (u54) frameLayout;
                if (u54Var2.M0 && u54Var2.C0.b() > 0) {
                    this.k3 = true;
                    u54Var2.I0.g1(0, 0);
                    u54Var2.M0 = false;
                    this.k3 = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                u54Var2.n(true);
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
                    ((u54) this.l3).r0.f();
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
                u54 u54Var = (u54) frameLayout;
                p54 p54Var = u54Var.D0;
                if (u54Var.G0 != null) {
                    p34 p34Var = u54Var.F0;
                    if (u54Var.H0.canScrollVertically(-1)) {
                        i2 = nm.i1();
                    } else {
                        i2 = 0;
                    }
                    p34Var.setUnderlineHeight(i2);
                }
                if (p54Var != null && getAdapter() == p54Var && p54Var.d == 0) {
                    p54 p54Var2 = p54Var.S.x;
                    if (!p54Var2.U.K0.J && !p54Var2.H) {
                        if (u54Var.I0.M0() + 50 > p54Var.b()) {
                            o54 o54Var = p54Var.S;
                            Objects.requireNonNull(o54Var);
                            nm.h3(new m34(o54Var, (byte) 0));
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
                    c3b c3bVar = ((mpb) frameLayout).d;
                    if (c3bVar != null) {
                        c3bVar.invalidate();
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
