package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class b32 implements we, nr9, kn9, lo0, ea5, fa5, o7, d82, cl, sa2, f52 {
    public final byte a;
    public final y42 b;

    public b32(y42 y42Var, byte b) {
        this.a = b;
        this.b = y42Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        long j;
        boolean R0;
        switch (this.a) {
            case 13:
                y42 y42Var = this.b;
                m42 m42Var = y42Var.K1;
                if (m42Var != y42Var.s1 && m42Var != y42Var.z1) {
                    if (!m42Var.W(z, i, i2, 0L, y42Var.w0())) {
                        y42Var.I4 = true;
                        y42Var.dismiss();
                        return;
                    }
                    return;
                }
                y42Var.R0(z, i, 0, y42Var.Z1, y42Var.w0());
                return;
            default:
                y42 y42Var2 = this.b;
                r02 r02Var = y42Var2.p1;
                if (r02Var != null) {
                    j = r02Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                a42 a42Var = y42Var2.U1;
                y42Var2.Z1 = j2;
                a42Var.setEffect(j2);
                m42 m42Var2 = y42Var2.K1;
                if (m42Var2 != y42Var2.s1 && m42Var2 != y42Var2.z1) {
                    if (!m42Var2.W(z, i, i2, j2, y42Var2.w0())) {
                        y42Var2.dismiss();
                    }
                    R0 = false;
                } else {
                    R0 = y42Var2.R0(z, i, i2, j2, y42Var2.w0());
                }
                r02 r02Var2 = y42Var2.p1;
                if (r02Var2 != null) {
                    r02Var2.f(!R0);
                    y42Var2.p1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void a(org.telegram.tgnet.TLRPC.MessageMedia r87, android.text.Editable r88, defpackage.jx8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b32.a(org.telegram.tgnet.TLRPC$MessageMedia, android.text.Editable, jx8, java.util.ArrayList, boolean, int, long):void");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 12:
                ((wx1) y42Var.n1).b(messageMedia, i, z, i2, 0L);
                return;
            case 15:
                ((wx1) y42Var.n1).b(messageMedia, i, z, i2, j);
                return;
            default:
                ((wx1) y42Var.n1).b(messageMedia, i, z, i2, j);
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        TLRPC.User user;
        if (view instanceof n42) {
            n42 n42Var = (n42) view;
            y42 y42Var = this.b;
            if (!y42Var.Z0 && (user = n42Var.b) != null) {
                y42Var.E0(n42Var.c, user);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(or9 or9Var) {
        this.b.B0();
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        Editable editable2;
        y42 y42Var = this.b;
        f52 f52Var = y42Var.c1;
        if (f52Var != null) {
            f52Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = y42Var.n1;
        if (eVar != null && (eVar instanceof wx1)) {
            wx1 wx1Var = (wx1) eVar;
            if (wx1Var.x5()) {
                wx1Var.M6(editable, null);
                k5 accountInstance = wx1Var.getAccountInstance();
                if (editable != null) {
                    editable2 = editable;
                } else {
                    editable2 = null;
                }
                long j3 = wx1Var.p6;
                qh7 qh7Var = wx1Var.J5;
                qh7 qh7Var2 = wx1Var.q4;
                qh7 qh7Var3 = wx1Var.L5;
                pma e7 = wx1Var.e7();
                nv3 nv3Var = epa.M;
                new Thread(new bna(null, arrayList, j3, accountInstance, editable2, false, null, qh7Var3, qh7Var, qh7Var2, z, i, i2, null, e7, j, z2, j2, null)).start();
                wx1Var.K4();
                return;
            }
            return;
        }
        s42 s42Var = y42Var.g3;
        if (s42Var != null) {
            s42Var.y0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final void h(int i) {
        this.b.j2.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final int i() {
        return d7c.u0(d7c.X5, this.b.a);
    }

    @Override
    public final void l(int i) {
        boolean z;
        y42 y42Var = this.b;
        ia5 ia5Var = y42Var.e;
        x95 x95Var = y42Var.K4;
        if (Build.VERSION.SDK_INT >= 31 && x95Var != null && ia5.f().a) {
            if (pge.a(i, 4) || pge.a(i, 2)) {
                sa5 e = ia5Var.e();
                e.b(0.0f, y42Var.d.getWidth(), y42Var.d.getHeight());
                x95Var.g(e);
            }
            x95Var.c = y42Var.O4;
            x95Var.d = y42Var.d;
            if (ia5Var.j > 0) {
                z = true;
            } else {
                z = false;
            }
            x95Var.f(!z);
            int i2 = ia5Var.k;
            int i3 = ia5Var.l;
            x95Var.t = i2;
            x95Var.u = i3;
            x95Var.h();
            y42Var.P4++;
            x95Var.e();
        }
    }

    @Override
    public final int n(z6c z6cVar, boolean z) {
        float f;
        int i;
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 4:
                if (ml6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = d7c.U6;
                } else {
                    i = d7c.c5;
                }
                int u0 = d7c.u0(i, z6cVar);
                int u02 = d7c.u0(d7c.X5, z6cVar);
                if (y42Var.o3) {
                    return mr2.f(0.75f, u02, y42Var.p3);
                }
                return che.n(f, u0, u02);
            case 5:
                if (y42Var.o3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 687865855;
            case 6:
                if (y42Var.o3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 352321535;
            default:
                if (y42Var.o3) {
                    if (cn.B(y42Var.p3) <= 0.72f) {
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
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                y42Var.I4 = true;
                y42Var.dismiss();
                return;
            default:
                y42Var.D0();
                return;
        }
    }

    @Override
    public final void c() {
    }
}
