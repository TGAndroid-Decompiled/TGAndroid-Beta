package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class a02 implements ed, ed9, b99, pz4, nl0, oz4, m7, w42, f72, gj, z12 {
    public final byte a;
    public final s12 b;

    public a02(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    @Override
    public final void a(org.telegram.tgnet.TLRPC.MessageMedia r87, android.text.Editable r88, defpackage.kj8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a02.a(org.telegram.tgnet.TLRPC$MessageMedia, android.text.Editable, kj8, java.util.ArrayList, boolean, int, long):void");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 11:
                ((cv1) s12Var.Z1).b(messageMedia, i, z, i2, 0L);
                return;
            case 12:
                ((cv1) s12Var.Z1).b(messageMedia, i, z, i2, j);
                return;
            default:
                ((cv1) s12Var.Z1).b(messageMedia, i, z, i2, j);
                return;
        }
    }

    @Override
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        Editable editable2;
        s12 s12Var = this.b;
        z12 z12Var = s12Var.S1;
        if (z12Var != null) {
            z12Var.d(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = s12Var.Z1;
        if (eVar != null && (eVar instanceof cv1)) {
            cv1 cv1Var = (cv1) eVar;
            if (cv1Var.q5()) {
                cv1Var.E6(editable, null);
                k5 accountInstance = cv1Var.getAccountInstance();
                if (editable != null) {
                    editable2 = editable;
                } else {
                    editable2 = null;
                }
                long j3 = cv1Var.l6;
                y57 y57Var = cv1Var.F5;
                y57 y57Var2 = cv1Var.m4;
                y57 y57Var3 = cv1Var.H5;
                n7a W6 = cv1Var.W6();
                dp3 dp3Var = eaa.J;
                new Thread(new z7a(null, arrayList, j3, accountInstance, editable2, false, null, y57Var3, y57Var, y57Var2, z, i, i2, null, W6, j, z2, j2, null)).start();
                cv1Var.D4();
                return;
            }
            return;
        }
        q12 q12Var = s12Var.W3;
        if (q12Var != null) {
            q12Var.f0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final boolean e(int i, View view) {
        TLRPC.User user;
        if (view instanceof l12) {
            l12 l12Var = (l12) view;
            s12 s12Var = this.b;
            if (!s12Var.P1 && (user = l12Var.b) != null) {
                s12Var.g1(l12Var.c, user);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void f(fd9 fd9Var) {
        this.b.e1();
    }

    @Override
    public final void g(int i) {
        this.b.U2.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final int h() {
        return pqb.v0(pqb.d6, this.b.J0);
    }

    @Override
    public final int k(kqb kqbVar, boolean z) {
        float f;
        int i;
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 4:
                if (l96.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = pqb.a7;
                } else {
                    i = pqb.i5;
                }
                int v0 = pqb.v0(i, kqbVar);
                int v02 = pqb.v0(pqb.d6, kqbVar);
                if (s12Var.j4) {
                    return en2.f(0.75f, v02, s12Var.k4);
                }
                return awd.m(f, v0, v02);
            case 5:
                if (s12Var.j4) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 687865855;
            case 6:
                if (s12Var.j4) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 352321535;
            default:
                if (s12Var.j4) {
                    if (gl.B(s12Var.k4) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return 536870912;
        }
    }

    @Override
    public final void q(int i) {
        s12 s12Var = this.b;
        dr3 dr3Var = s12Var.C4;
        if (Build.VERSION.SDK_INT >= 31 && dr3Var != null) {
            if (svd.a(i, 4)) {
                c05 e = s12Var.X0.e();
                e.b(s12Var.b.getY(), s12Var.b.getWidth(), s12Var.b.getY() + s12Var.b.getHeight());
                dr3Var.h(e);
            }
            dr3Var.e(s12Var.F4, s12Var.b.getWidth(), s12Var.b.getHeight());
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        s12 s12Var = this.b;
        s12Var.A4 = true;
        s12Var.dismiss();
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        long j;
        boolean q1;
        switch (this.a) {
            case 14:
                s12 s12Var = this.b;
                k12 k12Var = s12Var.v2;
                if (k12Var != s12Var.d2 && k12Var != s12Var.k2) {
                    if (!k12Var.L(z, i, i2, 0L, s12Var.b1())) {
                        s12Var.A4 = true;
                        s12Var.dismiss();
                        return;
                    }
                    return;
                }
                s12Var.q1(z, i, 0, s12Var.K2, s12Var.b1());
                return;
            default:
                s12 s12Var2 = this.b;
                rx1 rx1Var = s12Var2.b2;
                if (rx1Var != null) {
                    j = rx1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                z02 z02Var = s12Var2.F2;
                s12Var2.K2 = j2;
                z02Var.setEffect(j2);
                k12 k12Var2 = s12Var2.v2;
                if (k12Var2 != s12Var2.d2 && k12Var2 != s12Var2.k2) {
                    if (!k12Var2.L(z, i, i2, j2, s12Var2.b1())) {
                        s12Var2.dismiss();
                    }
                    q1 = false;
                } else {
                    q1 = s12Var2.q1(z, i, i2, j2, s12Var2.b1());
                }
                rx1 rx1Var2 = s12Var2.b2;
                if (rx1Var2 != null) {
                    rx1Var2.f(!q1);
                    s12Var2.b2 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void c() {
    }
}
