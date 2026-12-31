package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
public final class q14 extends rb9 {
    public final byte i3;
    public boolean j3;
    public boolean k3;
    public final FrameLayout l3;

    public q14(FrameLayout frameLayout, Context context, byte b) {
        super(context, null);
        this.i3 = b;
        this.l3 = frameLayout;
    }

    public final void I1(Canvas canvas) {
        this.j3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof sb9) {
                sb9 sb9Var = (sb9) getChildAt(i);
                canvas.save();
                canvas.translate(sb9Var.getX(), sb9Var.getY());
                p5b p5bVar = (p5b) sb9Var;
                if (p5bVar.P) {
                    p5bVar.b(canvas, this);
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
                    if (childAt instanceof sb9) {
                        float x = childAt.getX();
                        float y = childAt.getY();
                        if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                            canvas.save();
                            canvas.translate(x, y);
                            p5b p5bVar = (p5b) ((sb9) childAt);
                            if (p5bVar.P) {
                                p5bVar.b(canvas, this);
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
                ((w34) this.l3).p2.g();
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
        wue wueVar = this.r2;
        FrameLayout frameLayout = this.l3;
        switch (b) {
            case 0:
                w34 w34Var = (w34) frameLayout;
                boolean h = zw2.e().h(motionEvent, w34Var.l0, w34Var.j2, wueVar);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 1:
                w34 w34Var2 = (w34) frameLayout;
                if (!w34Var2.f) {
                    zw2 e = zw2.e();
                    q14 q14Var = w34Var2.H0;
                    w34Var2.getMeasuredHeight();
                    boolean h2 = e.h(motionEvent, q14Var, w34Var2.j2, wueVar);
                    if (super.onInterceptTouchEvent(motionEvent) || h2) {
                        return true;
                    }
                }
                return false;
            default:
                bib bibVar = (bib) frameLayout;
                boolean h3 = zw2.e().h(motionEvent, bibVar.e, bib.a(bibVar), wueVar);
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
                w34 w34Var = (w34) frameLayout;
                if (w34Var.u0 && w34Var.r0.K > 1) {
                    this.j3 = true;
                    w34Var.m0.g1(0, 0);
                    w34Var.s0.setVisibility(0);
                    w34Var.t0.k(0, 0);
                    w34Var.u0 = false;
                    this.j3 = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                w34Var.k(true);
                return;
            case 1:
                w34 w34Var2 = (w34) frameLayout;
                if (w34Var2.M0 && w34Var2.C0.b() > 0) {
                    this.k3 = true;
                    w34Var2.I0.g1(0, 0);
                    w34Var2.M0 = false;
                    this.k3 = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                w34Var2.n(true);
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
                    ((w34) this.l3).r0.f();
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
                w34 w34Var = (w34) frameLayout;
                s34 s34Var = w34Var.D0;
                if (w34Var.G0 != null) {
                    v14 v14Var = w34Var.F0;
                    if (w34Var.H0.canScrollVertically(-1)) {
                        i2 = pm.i1();
                    } else {
                        i2 = 0;
                    }
                    v14Var.setUnderlineHeight(i2);
                }
                if (s34Var != null && getAdapter() == s34Var && s34Var.d == 0) {
                    s34 s34Var2 = s34Var.S.x;
                    if (!s34Var2.U.K0.J && !s34Var2.H) {
                        if (w34Var.I0.M0() + 50 > s34Var.b()) {
                            r34 r34Var = s34Var.S;
                            Objects.requireNonNull(r34Var);
                            pm.h3(new s14(r34Var, (byte) 0));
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
                    kna knaVar = ((bib) frameLayout).d;
                    if (knaVar != null) {
                        knaVar.invalidate();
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
