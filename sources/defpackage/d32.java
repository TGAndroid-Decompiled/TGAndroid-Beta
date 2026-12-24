package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class d32 implements we, ns9, ko9, mo0, ga5, ha5, o7, f82, cl, ua2, h52 {
    public final byte a;
    public final a52 b;

    public d32(a52 a52Var, byte b) {
        this.a = b;
        this.b = a52Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        long j;
        boolean R0;
        switch (this.a) {
            case 13:
                a52 a52Var = this.b;
                o42 o42Var = a52Var.K1;
                if (o42Var != a52Var.s1 && o42Var != a52Var.z1) {
                    if (!o42Var.W(z, i, i2, 0L, a52Var.w0())) {
                        a52Var.I4 = true;
                        a52Var.dismiss();
                        return;
                    }
                    return;
                }
                a52Var.R0(z, i, 0, a52Var.Z1, a52Var.w0());
                return;
            default:
                a52 a52Var2 = this.b;
                t02 t02Var = a52Var2.p1;
                if (t02Var != null) {
                    j = t02Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                c42 c42Var = a52Var2.U1;
                a52Var2.Z1 = j2;
                c42Var.setEffect(j2);
                o42 o42Var2 = a52Var2.K1;
                if (o42Var2 != a52Var2.s1 && o42Var2 != a52Var2.z1) {
                    if (!o42Var2.W(z, i, i2, j2, a52Var2.w0())) {
                        a52Var2.dismiss();
                    }
                    R0 = false;
                } else {
                    R0 = a52Var2.R0(z, i, i2, j2, a52Var2.w0());
                }
                t02 t02Var2 = a52Var2.p1;
                if (t02Var2 != null) {
                    t02Var2.f(!R0);
                    a52Var2.p1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void a(org.telegram.tgnet.TLRPC.MessageMedia r87, android.text.Editable r88, defpackage.jy8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d32.a(org.telegram.tgnet.TLRPC$MessageMedia, android.text.Editable, jy8, java.util.ArrayList, boolean, int, long):void");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 12:
                ((yx1) a52Var.n1).b(messageMedia, i, z, i2, 0L);
                return;
            case 15:
                ((yx1) a52Var.n1).b(messageMedia, i, z, i2, j);
                return;
            default:
                ((yx1) a52Var.n1).b(messageMedia, i, z, i2, j);
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        TLRPC.User user;
        if (view instanceof p42) {
            p42 p42Var = (p42) view;
            a52 a52Var = this.b;
            if (!a52Var.Z0 && (user = p42Var.b) != null) {
                a52Var.E0(p42Var.c, user);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(os9 os9Var) {
        this.b.B0();
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        Editable editable2;
        a52 a52Var = this.b;
        h52 h52Var = a52Var.c1;
        if (h52Var != null) {
            h52Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = a52Var.n1;
        if (eVar != null && (eVar instanceof yx1)) {
            yx1 yx1Var = (yx1) eVar;
            if (yx1Var.x5()) {
                yx1Var.M6(editable, null);
                k5 accountInstance = yx1Var.getAccountInstance();
                if (editable != null) {
                    editable2 = editable;
                } else {
                    editable2 = null;
                }
                long j3 = yx1Var.p6;
                fi7 fi7Var = yx1Var.J5;
                fi7 fi7Var2 = yx1Var.q4;
                fi7 fi7Var3 = yx1Var.L5;
                pna e7 = yx1Var.e7();
                pv3 pv3Var = eqa.M;
                new Thread(new boa(null, arrayList, j3, accountInstance, editable2, false, null, fi7Var3, fi7Var, fi7Var2, z, i, i2, null, e7, j, z2, j2, null)).start();
                yx1Var.K4();
                return;
            }
            return;
        }
        u42 u42Var = a52Var.g3;
        if (u42Var != null) {
            u42Var.z0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final void h(int i) {
        this.b.j2.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final int i() {
        return l8c.u0(l8c.X5, this.b.a);
    }

    @Override
    public final void l(int i) {
        boolean z;
        a52 a52Var = this.b;
        ka5 ka5Var = a52Var.e;
        z95 z95Var = a52Var.K4;
        if (Build.VERSION.SDK_INT >= 31 && z95Var != null && ka5.f().a) {
            if (the.a(i, 4) || the.a(i, 2)) {
                ua5 e = ka5Var.e();
                e.b(0.0f, a52Var.d.getWidth(), a52Var.d.getHeight());
                z95Var.g(e);
            }
            z95Var.c = a52Var.O4;
            z95Var.d = a52Var.d;
            if (ka5Var.j > 0) {
                z = true;
            } else {
                z = false;
            }
            z95Var.f(!z);
            int i2 = ka5Var.k;
            int i3 = ka5Var.l;
            z95Var.t = i2;
            z95Var.u = i3;
            z95Var.h();
            a52Var.P4++;
            z95Var.e();
        }
    }

    @Override
    public final int n(h8c h8cVar, boolean z) {
        float f;
        int i;
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 4:
                if (ol6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = l8c.U6;
                } else {
                    i = l8c.c5;
                }
                int u0 = l8c.u0(i, h8cVar);
                int u02 = l8c.u0(l8c.X5, h8cVar);
                if (a52Var.o3) {
                    return or2.f(0.75f, u02, a52Var.p3);
                }
                return fie.n(f, u0, u02);
            case 5:
                if (a52Var.o3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 687865855;
            case 6:
                if (a52Var.o3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 352321535;
            default:
                if (a52Var.o3) {
                    if (cn.B(a52Var.p3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return 536870912;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                a52Var.I4 = true;
                a52Var.dismiss();
                return;
            default:
                a52Var.D0();
                return;
        }
    }

    @Override
    public final void c() {
    }
}
