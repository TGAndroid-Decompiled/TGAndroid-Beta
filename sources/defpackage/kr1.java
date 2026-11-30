package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class kr1 extends umc {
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
    public final boolean g(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() != 2) {
                    return true;
                }
                return false;
            case 4:
                return !((ep7) this.a0).B0(false);
            default:
                return super.g(motionEvent);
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
                udb udbVar = (udb) this.a0;
                if (udbVar.d) {
                    udbVar.G0();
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
                    ((hp2) this.a0).u1.d.g3.O(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void w() {
        cf9 cf9Var;
        switch (this.W) {
            case 4:
                ep7 ep7Var = (ep7) this.a0;
                if (ep7Var.M && TextUtils.isEmpty(ep7Var.Q)) {
                    ep7Var.k0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof df9) && (cf9Var = ((df9) getCurrentView()).n) != null) {
                    hl.u1(cf9Var);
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
                ((hp2) obj).b.invalidate();
                return;
            case 2:
                lx3 lx3Var = (lx3) obj;
                kr1 kr1Var2 = lx3Var.p1;
                kx3 kx3Var = lx3Var.q1;
                if (kx3Var != null) {
                    kx3Var.G = kr1Var2.getPositionAnimated();
                    kx3Var.invalidate();
                }
                lx3Var.b.invalidate();
                invalidate();
                lx3.C1 = kr1Var2.getCurrentPosition();
                return;
            case 3:
                ((fn7) obj).b.invalidate();
                return;
            case 4:
                ep7 ep7Var = (ep7) obj;
                uo7 uo7Var = ep7Var.x;
                if (uo7Var != null && (kr1Var = ep7Var.w) != null && !uo7Var.Q) {
                    int currentPosition = kr1Var.getCurrentPosition();
                    float positionAnimated = ep7Var.w.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    uo7 uo7Var2 = ep7Var.x;
                    if (i2 < 0) {
                        uo7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        uo7Var2.j(abs, i);
                    }
                }
                ep7Var.e1();
                ep7Var.O0(getCurrentPosition());
                return;
            case 5:
                n78 n78Var = (n78) obj;
                float positionAnimated2 = n78Var.J.getPositionAnimated();
                n78Var.N.setSelected(positionAnimated2);
                n78Var.e.setProgressToGradient(1.0f - xxe.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                n78Var.J0();
                g78 E0 = n78Var.E0();
                d51 d51Var = n78Var.R;
                if (d51Var != null && E0 != null && E0 != n78Var.S) {
                    n78Var.S = E0;
                    ao4 ao4Var = E0.e;
                    d51Var.i((CharSequence) ao4Var.b, true, true);
                    n78Var.R.g((SpannableStringBuilder) ao4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((ul8) obj).e();
                return;
            case 7:
                ((ef9) obj).b.invalidate();
                return;
            case 8:
                ((udb) obj).b.invalidate();
                return;
            case 9:
                ((ixb) obj).e();
                return;
            default:
                zuc zucVar = (zuc) obj;
                zucVar.i1();
                dxc dxcVar = zucVar.p0;
                if (dxcVar != null && dxcVar.i1) {
                    dxcVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(int i) {
        sxc sxcVar;
        switch (this.W) {
            case 10:
                zuc zucVar = (zuc) this.a0;
                zucVar.k0 = i;
                if (i != 1 && (sxcVar = zucVar.o0) != null) {
                    sxcVar.b(false);
                }
                if (i == 1) {
                    zucVar.x0.post(new gtc(zucVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public kr1(e eVar, Context context, trb trbVar, byte b) {
        super(context, trbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
