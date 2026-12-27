package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
public final class t19 implements noe {
    public final byte a;
    public final Object b;
    public final KeyEvent.Callback c;

    public t19(KeyEvent.Callback callback, Object obj, byte b) {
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
                w19 w19Var = (w19) callback;
                ArrayList arrayList = w19Var.m1;
                if (((s29) arrayList.get(i)).a == 0) {
                    w19Var.G1.setTitle(qo6.M0(2131751272, null));
                    w19Var.G1.requestLayout();
                } else if (((s29) arrayList.get(i)).a == 14) {
                    w19Var.G1.setTitle(qo6.M0(2131743254, null));
                    w19Var.G1.requestLayout();
                } else if (((s29) arrayList.get(i)).a == 40) {
                    w19Var.G1.setTitle(qo6.M0(2131750760, null));
                    w19Var.G1.requestLayout();
                } else if (((s29) arrayList.get(i)).a == 28) {
                    w19Var.G1.setTitle(qo6.M0(2131743701, null));
                    w19Var.G1.requestLayout();
                }
                d();
                return;
            default:
                ewb ewbVar = (ewb) this.b;
                uvb uvbVar = (uvb) callback;
                fn8 currentPeerView = uvbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    bn8 bn8Var = uvbVar.F0;
                    vvb vvbVar = (vvb) bn8Var;
                    vvbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    uvbVar.F();
                    awb awbVar = ewbVar.x0;
                    if (awbVar != null) {
                        if (i < 3) {
                            awbVar.g(false);
                            return;
                        } else if (i > uvbVar.D0.b() - 4) {
                            ewbVar.x0.g(true);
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
                pz0 pz0Var = (pz0) this.b;
                pz0Var.b = f;
                pz0Var.c = i;
                pz0Var.invalidate();
                w19 w19Var = (w19) callback;
                w19Var.z1 = i;
                if (i2 > 0) {
                    i3 = i + 1;
                } else {
                    i3 = i - 1;
                }
                w19Var.A1 = i3;
                w19Var.B1 = f;
                d();
                return;
            default:
                uvb uvbVar = (uvb) callback;
                uvbVar.M0 = i;
                if (i2 > 0) {
                    i4 = i + 1;
                } else {
                    i4 = i - 1;
                }
                uvbVar.N0 = i4;
                uvbVar.O0 = f;
                long j = mfe.h(uvbVar.C0).n;
                int i5 = uvbVar.M0;
                if (i5 >= 0 && (uvbVar.B0 != null ? uvbVar.A0 == j : !(i5 >= uvbVar.E0.size() || ((Long) uvbVar.E0.get(uvbVar.M0)).longValue() != j))) {
                    ((vvb) uvbVar.F0).d(1.0f - uvbVar.O0);
                    return;
                }
                int i6 = uvbVar.N0;
                if (i6 >= 0 && (uvbVar.B0 != null ? uvbVar.A0 == j : !(i6 >= uvbVar.E0.size() || ((Long) uvbVar.E0.get(uvbVar.N0)).longValue() != j))) {
                    ((vvb) uvbVar.F0).d(uvbVar.O0);
                    return;
                }
                ((vvb) uvbVar.F0).d(0.0f);
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                uvb uvbVar = (uvb) this.c;
                ((vvb) uvbVar.F0).d.U();
                Runnable runnable = uvbVar.K0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    uvbVar.K0 = null;
                }
                uvbVar.J0 = i;
                ewb ewbVar = uvbVar.V0;
                if (ewbVar.r0.J0 == 1) {
                    an.r(ewbVar.e1);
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
        w19 w19Var = (w19) this.c;
        s19 s19Var = w19Var.q1;
        ArrayList arrayList = w19Var.m1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= s19Var.getChildCount()) {
                break;
            }
            v19 v19Var = (v19) s19Var.getChildAt(i);
            if (!w19Var.u1 || !(v19Var.f instanceof j19)) {
                int i2 = v19Var.a;
                jb8 jb8Var = v19Var.e;
                if (i2 == w19Var.z1) {
                    f = (-v19Var.getMeasuredWidth()) * w19Var.B1;
                    jb8Var.setOffset(f);
                } else if (i2 == w19Var.A1) {
                    f = ((-v19Var.getMeasuredWidth()) * w19Var.B1) + v19Var.getMeasuredWidth();
                    jb8Var.setOffset(f);
                } else {
                    jb8Var.setOffset(v19Var.getMeasuredWidth());
                }
            }
            if (v19Var.f instanceof j19) {
                v19Var.setTranslationX(-f);
                v19Var.b.setTranslationX(f);
                v19Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = w19Var.z1;
        if (i3 >= 0 && i3 < arrayList.size() && ((b2 = ((s29) arrayList.get(w19Var.z1)).a) == 0 || b2 == 14 || b2 == 28)) {
            z = true;
        } else {
            z = false;
        }
        int i4 = w19Var.A1;
        if (i4 >= 0 && i4 < arrayList.size() && ((b = ((s29) arrayList.get(w19Var.A1)).a) == 0 || b == 14 || b == 28)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                w19Var.o1 = 1.0f;
                float f2 = w19Var.B1;
                if (f2 == 0.0f) {
                    f = 1.0f;
                } else {
                    f = f2;
                }
                w19Var.n1 = f;
                w19Var.p1 = true;
            } else {
                f = 1.0f - w19Var.B1;
                w19Var.n1 = f;
                w19Var.o1 = f;
                w19Var.p1 = true;
            }
        } else if (z2) {
            f = w19Var.B1;
            w19Var.n1 = f;
            w19Var.o1 = f;
            w19Var.p1 = false;
        } else {
            w19Var.n1 = 0.0f;
            w19Var.o1 = 0.0f;
            w19Var.p1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != w19Var.D1) {
            w19Var.D1 = i5;
            w19Var.r1.invalidate();
            an.h3(new vp8(this, (byte) 21));
        }
    }

    private final void e(int i) {
    }
}
