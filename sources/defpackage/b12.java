package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class b12 implements re, dj9, af9, mn0, y55, z55, m7, y52, ok, n82, c32 {
    public final byte a;
    public final v22 b;

    public b12(v22 v22Var, byte b) {
        this.a = b;
        this.b = v22Var;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        long j;
        boolean R0;
        switch (this.a) {
            case 13:
                v22 v22Var = this.b;
                j22 j22Var = v22Var.K1;
                if (j22Var != v22Var.s1 && j22Var != v22Var.z1) {
                    if (!j22Var.W(z, i, i2, 0L, v22Var.w0())) {
                        v22Var.I4 = true;
                        v22Var.dismiss();
                        return;
                    }
                    return;
                }
                v22Var.R0(z, i, 0, v22Var.Z1, v22Var.w0());
                return;
            default:
                v22 v22Var2 = this.b;
                ry1 ry1Var = v22Var2.p1;
                if (ry1Var != null) {
                    j = ry1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                z12 z12Var = v22Var2.U1;
                v22Var2.Z1 = j2;
                z12Var.setEffect(j2);
                j22 j22Var2 = v22Var2.K1;
                if (j22Var2 != v22Var2.s1 && j22Var2 != v22Var2.z1) {
                    if (!j22Var2.W(z, i, i2, j2, v22Var2.w0())) {
                        v22Var2.dismiss();
                    }
                    R0 = false;
                } else {
                    R0 = v22Var2.R0(z, i, i2, j2, v22Var2.w0());
                }
                ry1 ry1Var2 = v22Var2.p1;
                if (ry1Var2 != null) {
                    ry1Var2.f(!R0);
                    v22Var2.p1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void a(org.telegram.tgnet.TLRPC.MessageMedia r87, android.text.Editable r88, defpackage.up8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b12.a(org.telegram.tgnet.TLRPC$MessageMedia, android.text.Editable, up8, java.util.ArrayList, boolean, int, long):void");
    }

    @Override
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        v22 v22Var = this.b;
        switch (b) {
            case 12:
                ((yv1) v22Var.n1).c(messageMedia, i, z, i2, 0L);
                return;
            case 15:
                ((yv1) v22Var.n1).c(messageMedia, i, z, i2, j);
                return;
            default:
                ((yv1) v22Var.n1).c(messageMedia, i, z, i2, j);
                return;
        }
    }

    @Override
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        Editable editable2;
        v22 v22Var = this.b;
        c32 c32Var = v22Var.c1;
        if (c32Var != null) {
            c32Var.d(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = v22Var.n1;
        if (eVar != null && (eVar instanceof yv1)) {
            yv1 yv1Var = (yv1) eVar;
            if (yv1Var.y5()) {
                yv1Var.N6(editable, null);
                j5 accountInstance = yv1Var.getAccountInstance();
                if (editable != null) {
                    editable2 = editable;
                } else {
                    editable2 = null;
                }
                long j3 = yv1Var.q6;
                xa7 xa7Var = yv1Var.K5;
                xa7 xa7Var2 = yv1Var.q4;
                xa7 xa7Var3 = yv1Var.M5;
                fda h7 = yv1Var.h7();
                is3 is3Var = vfa.M;
                new Thread(new sda(null, arrayList, j3, accountInstance, editable2, false, null, xa7Var3, xa7Var, xa7Var2, z, i, i2, null, h7, j, z2, j2, null)).start();
                yv1Var.K4();
                return;
            }
            return;
        }
        p22 p22Var = v22Var.g3;
        if (p22Var != null) {
            p22Var.N0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final int e(wie wieVar, boolean z) {
        float f;
        int i;
        byte b = this.a;
        v22 v22Var = this.b;
        switch (b) {
            case 4:
                if (crh.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = aje.U6;
                } else {
                    i = aje.c5;
                }
                int u0 = aje.u0(i, wieVar);
                int u02 = aje.u0(aje.X5, wieVar);
                if (v22Var.o3) {
                    return ro2.f(0.75f, u02, v22Var.p3);
                }
                return ksg.n(f, u0, u02);
            case 5:
                if (v22Var.o3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 687865855;
            case 6:
                if (v22Var.o3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 352321535;
            default:
                if (v22Var.o3) {
                    if (nm.B(v22Var.p3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return 536870912;
        }
    }

    @Override
    public final boolean f(int i, View view) {
        qzc qzcVar;
        if (view instanceof k22) {
            k22 k22Var = (k22) view;
            v22 v22Var = this.b;
            if (!v22Var.Z0 && (qzcVar = k22Var.b) != null) {
                v22Var.E0(k22Var.c, qzcVar);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void g(ej9 ej9Var) {
        this.b.B0();
    }

    @Override
    public final void h(int i) {
        this.b.j2.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final int k() {
        return aje.u0(aje.X5, this.b.a);
    }

    @Override
    public final void q(int i) {
        boolean z;
        v22 v22Var = this.b;
        c65 c65Var = v22Var.e;
        r55 r55Var = v22Var.K4;
        if (Build.VERSION.SDK_INT >= 31 && r55Var != null && c65.f().a) {
            if (esg.a(i, 4) || esg.a(i, 2)) {
                m65 e = c65Var.e();
                e.b(0.0f, v22Var.d.getWidth(), v22Var.d.getHeight());
                r55Var.g(e);
            }
            r55Var.c = v22Var.O4;
            r55Var.d = v22Var.d;
            if (c65Var.j > 0) {
                z = true;
            } else {
                z = false;
            }
            r55Var.f(!z);
            int i2 = c65Var.k;
            int i3 = c65Var.l;
            r55Var.t = i2;
            r55Var.u = i3;
            r55Var.h();
            v22Var.P4++;
            r55Var.e();
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        v22 v22Var = this.b;
        switch (b) {
            case 0:
                v22Var.I4 = true;
                v22Var.dismiss();
                return;
            default:
                v22Var.D0();
                return;
        }
    }

    @Override
    public final void b() {
    }
}
