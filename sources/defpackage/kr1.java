package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class kr1 extends mlc {
    public final byte W;
    public final Object a0;

    public kr1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override
    public final void B(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    cv1 cv1Var = (cv1) this.a0;
                    if (cv1Var.H1) {
                        cv1Var.H1 = false;
                        cv1Var.F1.h.clear();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final int I() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.I();
        }
    }

    @Override
    public final boolean c(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kr1.c(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        switch (this.W) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override
    public final boolean f(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() != 2) {
                    return true;
                }
                return false;
            case 4:
                return !((zn7) this.a0).x0(false);
            default:
                return super.f(motionEvent);
        }
    }

    @Override
    public final boolean i(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
            case 4:
            case 7:
                return false;
            default:
                return super.i(motionEvent);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void t(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                ocb ocbVar = (ocb) this.a0;
                if (ocbVar.d) {
                    ocbVar.G0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void v() {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((gp2) this.a0).u1.d.g3.O(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void w() {
        vd9 vd9Var;
        switch (this.W) {
            case 4:
                zn7 zn7Var = (zn7) this.a0;
                if (zn7Var.M && TextUtils.isEmpty(zn7Var.Q)) {
                    zn7Var.i0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof wd9) && (vd9Var = ((wd9) getCurrentView()).n) != null) {
                    gl.u1(vd9Var);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void x(boolean z) {
        kr1 kr1Var;
        int i;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj;
                cv1Var.m1.getClass();
                cv1Var.m1.getClass();
                cv1Var.w5();
                return;
            case 1:
                ((gp2) obj).b.invalidate();
                return;
            case 2:
                ix3 ix3Var = (ix3) obj;
                kr1 kr1Var2 = ix3Var.p1;
                hx3 hx3Var = ix3Var.q1;
                if (hx3Var != null) {
                    hx3Var.G = kr1Var2.getPositionAnimated();
                    hx3Var.invalidate();
                }
                ix3Var.b.invalidate();
                invalidate();
                ix3.C1 = kr1Var2.getCurrentPosition();
                return;
            case 3:
                ((dm7) obj).b.invalidate();
                return;
            case 4:
                zn7 zn7Var = (zn7) obj;
                pn7 pn7Var = zn7Var.x;
                if (pn7Var != null && (kr1Var = zn7Var.w) != null && !pn7Var.Q) {
                    int currentPosition = kr1Var.getCurrentPosition();
                    float positionAnimated = zn7Var.w.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    pn7 pn7Var2 = zn7Var.x;
                    if (i2 < 0) {
                        pn7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        pn7Var2.j(abs, i);
                    }
                }
                zn7Var.T0();
                zn7Var.F0(getCurrentPosition());
                return;
            case 5:
                g68 g68Var = (g68) obj;
                float positionAnimated2 = g68Var.J.getPositionAnimated();
                g68Var.N.setSelected(positionAnimated2);
                g68Var.e.setProgressToGradient(1.0f - bwe.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                g68Var.J0();
                z58 E0 = g68Var.E0();
                d51 d51Var = g68Var.R;
                if (d51Var != null && E0 != null && E0 != g68Var.S) {
                    g68Var.S = E0;
                    vn4 vn4Var = E0.e;
                    d51Var.i((CharSequence) vn4Var.b, true, true);
                    g68Var.R.g((SpannableStringBuilder) vn4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((lk8) obj).e();
                return;
            case 7:
                ((xd9) obj).b.invalidate();
                return;
            case 8:
                ((ocb) obj).b.invalidate();
                return;
            case 9:
                ((bwb) obj).e();
                return;
            default:
                otc otcVar = (otc) obj;
                otcVar.e1();
                tvc tvcVar = otcVar.k0;
                if (tvcVar != null && tvcVar.i1) {
                    tvcVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(int i) {
        hwc hwcVar;
        switch (this.W) {
            case 10:
                otc otcVar = (otc) this.a0;
                otcVar.f0 = i;
                if (i != 1 && (hwcVar = otcVar.j0) != null) {
                    hwcVar.b(false);
                }
                if (i == 1) {
                    otcVar.s0.post(new wrc(otcVar, (byte) 3));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public kr1(e eVar, Context context, kqb kqbVar, byte b) {
        super(context, kqbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
