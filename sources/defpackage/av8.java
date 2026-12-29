package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
public final class av8 implements yif {
    public final byte a;
    public final Object b;
    public final KeyEvent.Callback c;

    public av8(KeyEvent.Callback callback, Object obj, byte b) {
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
                dv8 dv8Var = (dv8) callback;
                ArrayList arrayList = dv8Var.m1;
                if (((zv8) arrayList.get(i)).a == 0) {
                    dv8Var.G1.setTitle(fj6.M0(2131751272, null));
                    dv8Var.G1.requestLayout();
                } else if (((zv8) arrayList.get(i)).a == 14) {
                    dv8Var.G1.setTitle(fj6.M0(2131743220, null));
                    dv8Var.G1.requestLayout();
                } else if (((zv8) arrayList.get(i)).a == 40) {
                    dv8Var.G1.setTitle(fj6.M0(2131750760, null));
                    dv8Var.G1.requestLayout();
                } else if (((zv8) arrayList.get(i)).a == 28) {
                    dv8Var.G1.setTitle(fj6.M0(2131743667, null));
                    dv8Var.G1.requestLayout();
                }
                d();
                return;
            default:
                lmb lmbVar = (lmb) this.b;
                bmb bmbVar = (bmb) callback;
                tg8 currentPeerView = bmbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    pg8 pg8Var = bmbVar.F0;
                    cmb cmbVar = (cmb) pg8Var;
                    cmbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    bmbVar.F();
                    hmb hmbVar = lmbVar.x0;
                    if (hmbVar != null) {
                        if (i < 3) {
                            hmbVar.c(false);
                            return;
                        } else if (i > bmbVar.D0.b() - 4) {
                            lmbVar.x0.c(true);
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
                py0 py0Var = (py0) this.b;
                py0Var.b = f;
                py0Var.c = i;
                py0Var.invalidate();
                dv8 dv8Var = (dv8) callback;
                dv8Var.z1 = i;
                if (i2 > 0) {
                    i3 = i + 1;
                } else {
                    i3 = i - 1;
                }
                dv8Var.A1 = i3;
                dv8Var.B1 = f;
                d();
                return;
            default:
                bmb bmbVar = (bmb) callback;
                bmbVar.M0 = i;
                if (i2 > 0) {
                    i4 = i + 1;
                } else {
                    i4 = i - 1;
                }
                bmbVar.N0 = i4;
                bmbVar.O0 = f;
                long j = t9f.h(bmbVar.C0).n;
                int i5 = bmbVar.M0;
                if (i5 >= 0 && (bmbVar.B0 != null ? bmbVar.A0 == j : !(i5 >= bmbVar.E0.size() || ((Long) bmbVar.E0.get(bmbVar.M0)).longValue() != j))) {
                    ((cmb) bmbVar.F0).d(1.0f - bmbVar.O0);
                    return;
                }
                int i6 = bmbVar.N0;
                if (i6 >= 0 && (bmbVar.B0 != null ? bmbVar.A0 == j : !(i6 >= bmbVar.E0.size() || ((Long) bmbVar.E0.get(bmbVar.N0)).longValue() != j))) {
                    ((cmb) bmbVar.F0).d(bmbVar.O0);
                    return;
                }
                ((cmb) bmbVar.F0).d(0.0f);
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                bmb bmbVar = (bmb) this.c;
                ((cmb) bmbVar.F0).d.U();
                Runnable runnable = bmbVar.K0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    bmbVar.K0 = null;
                }
                bmbVar.J0 = i;
                lmb lmbVar = bmbVar.V0;
                if (lmbVar.r0.J0 == 1) {
                    nm.r(lmbVar.e1);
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
        dv8 dv8Var = (dv8) this.c;
        zu8 zu8Var = dv8Var.q1;
        ArrayList arrayList = dv8Var.m1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= zu8Var.getChildCount()) {
                break;
            }
            cv8 cv8Var = (cv8) zu8Var.getChildAt(i);
            if (!dv8Var.u1 || !(cv8Var.f instanceof qu8)) {
                int i2 = cv8Var.a;
                j58 j58Var = cv8Var.e;
                if (i2 == dv8Var.z1) {
                    f = (-cv8Var.getMeasuredWidth()) * dv8Var.B1;
                    j58Var.setOffset(f);
                } else if (i2 == dv8Var.A1) {
                    f = ((-cv8Var.getMeasuredWidth()) * dv8Var.B1) + cv8Var.getMeasuredWidth();
                    j58Var.setOffset(f);
                } else {
                    j58Var.setOffset(cv8Var.getMeasuredWidth());
                }
            }
            if (cv8Var.f instanceof qu8) {
                cv8Var.setTranslationX(-f);
                cv8Var.b.setTranslationX(f);
                cv8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = dv8Var.z1;
        if (i3 >= 0 && i3 < arrayList.size() && ((b2 = ((zv8) arrayList.get(dv8Var.z1)).a) == 0 || b2 == 14 || b2 == 28)) {
            z = true;
        } else {
            z = false;
        }
        int i4 = dv8Var.A1;
        if (i4 >= 0 && i4 < arrayList.size() && ((b = ((zv8) arrayList.get(dv8Var.A1)).a) == 0 || b == 14 || b == 28)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                dv8Var.o1 = 1.0f;
                float f2 = dv8Var.B1;
                if (f2 == 0.0f) {
                    f = 1.0f;
                } else {
                    f = f2;
                }
                dv8Var.n1 = f;
                dv8Var.p1 = true;
            } else {
                f = 1.0f - dv8Var.B1;
                dv8Var.n1 = f;
                dv8Var.o1 = f;
                dv8Var.p1 = true;
            }
        } else if (z2) {
            f = dv8Var.B1;
            dv8Var.n1 = f;
            dv8Var.o1 = f;
            dv8Var.p1 = false;
        } else {
            dv8Var.n1 = 0.0f;
            dv8Var.o1 = 0.0f;
            dv8Var.p1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != dv8Var.D1) {
            dv8Var.D1 = i5;
            dv8Var.r1.invalidate();
            nm.h3(new zh8(this, (byte) 25));
        }
    }

    private final void e(int i) {
    }
}
