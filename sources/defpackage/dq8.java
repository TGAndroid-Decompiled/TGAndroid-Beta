package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
public final class dq8 implements crf {
    public final byte a;
    public final Object b;
    public final KeyEvent.Callback c;

    public dq8(KeyEvent.Callback callback, Object obj, byte b) {
        this.a = b;
        this.c = callback;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                gq8 gq8Var = (gq8) callback;
                ArrayList arrayList = gq8Var.m1;
                if (((ar8) arrayList.get(i)).a == 0) {
                    gq8Var.G1.setTitle(rf6.M0(2131751272, null));
                    gq8Var.G1.requestLayout();
                } else if (((ar8) arrayList.get(i)).a == 14) {
                    gq8Var.G1.setTitle(rf6.M0(2131743218, null));
                    gq8Var.G1.requestLayout();
                } else if (((ar8) arrayList.get(i)).a == 40) {
                    gq8Var.G1.setTitle(rf6.M0(2131750760, null));
                    gq8Var.G1.requestLayout();
                } else if (((ar8) arrayList.get(i)).a == 28) {
                    gq8Var.G1.setTitle(rf6.M0(2131743665, null));
                    gq8Var.G1.requestLayout();
                }
                d();
                return;
            default:
                efb efbVar = (efb) this.b;
                veb vebVar = (veb) callback;
                xb8 currentPeerView = vebVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    tb8 tb8Var = vebVar.F0;
                    web webVar = (web) tb8Var;
                    webVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    vebVar.F();
                    afb afbVar = efbVar.x0;
                    if (afbVar != null) {
                        if (i < 3) {
                            afbVar.c(false);
                            return;
                        } else if (i > vebVar.D0.b() - 4) {
                            efbVar.x0.c(true);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        int i3;
        int i4;
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                ey0 ey0Var = (ey0) this.b;
                ey0Var.b = f;
                ey0Var.c = i;
                ey0Var.invalidate();
                gq8 gq8Var = (gq8) callback;
                gq8Var.z1 = i;
                if (i2 > 0) {
                    i3 = i + 1;
                } else {
                    i3 = i - 1;
                }
                gq8Var.A1 = i3;
                gq8Var.B1 = f;
                d();
                return;
            default:
                veb vebVar = (veb) callback;
                vebVar.M0 = i;
                if (i2 > 0) {
                    i4 = i + 1;
                } else {
                    i4 = i - 1;
                }
                vebVar.N0 = i4;
                vebVar.O0 = f;
                long j = zhf.h(vebVar.C0).n;
                int i5 = vebVar.M0;
                if (i5 >= 0 && (vebVar.B0 != null ? vebVar.A0 == j : !(i5 >= vebVar.E0.size() || ((Long) vebVar.E0.get(vebVar.M0)).longValue() != j))) {
                    ((web) vebVar.F0).d(1.0f - vebVar.O0);
                    return;
                }
                int i6 = vebVar.N0;
                if (i6 >= 0 && (vebVar.B0 != null ? vebVar.A0 == j : !(i6 >= vebVar.E0.size() || ((Long) vebVar.E0.get(vebVar.N0)).longValue() != j))) {
                    ((web) vebVar.F0).d(vebVar.O0);
                    return;
                }
                ((web) vebVar.F0).d(0.0f);
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                veb vebVar = (veb) this.c;
                ((web) vebVar.F0).d.U();
                Runnable runnable = vebVar.K0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    vebVar.K0 = null;
                }
                vebVar.J0 = i;
                efb efbVar = vebVar.V0;
                if (efbVar.r0.J0 == 1) {
                    pm.r(efbVar.e1);
                    return;
                }
                return;
        }
    }

    public final void d() {
        float f;
        boolean z;
        boolean z2;
        byte b;
        byte b2;
        gq8 gq8Var = (gq8) this.c;
        cq8 cq8Var = gq8Var.q1;
        ArrayList arrayList = gq8Var.m1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= cq8Var.getChildCount()) {
                break;
            }
            fq8 fq8Var = (fq8) cq8Var.getChildAt(i);
            if (!gq8Var.u1 || !(fq8Var.f instanceof tp8)) {
                int i2 = fq8Var.a;
                z08 z08Var = fq8Var.e;
                if (i2 == gq8Var.z1) {
                    f = (-fq8Var.getMeasuredWidth()) * gq8Var.B1;
                    z08Var.setOffset(f);
                } else if (i2 == gq8Var.A1) {
                    f = ((-fq8Var.getMeasuredWidth()) * gq8Var.B1) + fq8Var.getMeasuredWidth();
                    z08Var.setOffset(f);
                } else {
                    z08Var.setOffset(fq8Var.getMeasuredWidth());
                }
            }
            if (fq8Var.f instanceof tp8) {
                fq8Var.setTranslationX(-f);
                fq8Var.b.setTranslationX(f);
                fq8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = gq8Var.z1;
        if (i3 >= 0 && i3 < arrayList.size() && ((b2 = ((ar8) arrayList.get(gq8Var.z1)).a) == 0 || b2 == 14 || b2 == 28)) {
            z = true;
        } else {
            z = false;
        }
        int i4 = gq8Var.A1;
        if (i4 >= 0 && i4 < arrayList.size() && ((b = ((ar8) arrayList.get(gq8Var.A1)).a) == 0 || b == 14 || b == 28)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                gq8Var.o1 = 1.0f;
                float f2 = gq8Var.B1;
                if (f2 == 0.0f) {
                    f = 1.0f;
                } else {
                    f = f2;
                }
                gq8Var.n1 = f;
                gq8Var.p1 = true;
            } else {
                f = 1.0f - gq8Var.B1;
                gq8Var.n1 = f;
                gq8Var.o1 = f;
                gq8Var.p1 = true;
            }
        } else if (z2) {
            f = gq8Var.B1;
            gq8Var.n1 = f;
            gq8Var.o1 = f;
            gq8Var.p1 = false;
        } else {
            gq8Var.n1 = 0.0f;
            gq8Var.o1 = 0.0f;
            gq8Var.p1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != gq8Var.D1) {
            gq8Var.D1 = i5;
            gq8Var.r1.invalidate();
            pm.h3(new ke8(this, (byte) 22));
        }
    }

    private final void e(int i) {
    }
}
