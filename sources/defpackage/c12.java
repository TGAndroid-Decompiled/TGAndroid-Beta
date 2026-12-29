package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class c12 implements re, vk9, sg9, mn0, z55, a65, m7, z52, ok, o82, d32 {
    public final byte a;
    public final w22 b;

    public c12(w22 w22Var, byte b) {
        this.a = b;
        this.b = w22Var;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        long j;
        boolean R0;
        switch (this.a) {
            case 13:
                w22 w22Var = this.b;
                k22 k22Var = w22Var.K1;
                if (k22Var != w22Var.s1 && k22Var != w22Var.z1) {
                    if (!k22Var.X(z, i, i2, 0L, w22Var.w0())) {
                        w22Var.I4 = true;
                        w22Var.dismiss();
                        return;
                    }
                    return;
                }
                w22Var.R0(z, i, 0, w22Var.Z1, w22Var.w0());
                return;
            default:
                w22 w22Var2 = this.b;
                sy1 sy1Var = w22Var2.p1;
                if (sy1Var != null) {
                    j = sy1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                a22 a22Var = w22Var2.U1;
                w22Var2.Z1 = j2;
                a22Var.setEffect(j2);
                k22 k22Var2 = w22Var2.K1;
                if (k22Var2 != w22Var2.s1 && k22Var2 != w22Var2.z1) {
                    if (!k22Var2.X(z, i, i2, j2, w22Var2.w0())) {
                        w22Var2.dismiss();
                    }
                    R0 = false;
                } else {
                    R0 = w22Var2.R0(z, i, i2, j2, w22Var2.w0());
                }
                sy1 sy1Var2 = w22Var2.p1;
                if (sy1Var2 != null) {
                    sy1Var2.f(!R0);
                    w22Var2.p1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void a(org.telegram.tgnet.TLRPC.MessageMedia r87, android.text.Editable r88, defpackage.mr8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c12.a(org.telegram.tgnet.TLRPC$MessageMedia, android.text.Editable, mr8, java.util.ArrayList, boolean, int, long):void");
    }

    @Override
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 12:
                ((yv1) w22Var.n1).c(messageMedia, i, z, i2, 0L);
                return;
            case 15:
                ((yv1) w22Var.n1).c(messageMedia, i, z, i2, j);
                return;
            default:
                ((yv1) w22Var.n1).c(messageMedia, i, z, i2, j);
                return;
        }
    }

    @Override
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        Editable editable2;
        w22 w22Var = this.b;
        d32 d32Var = w22Var.c1;
        if (d32Var != null) {
            d32Var.d(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = w22Var.n1;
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
                dc7 dc7Var = yv1Var.K5;
                dc7 dc7Var2 = yv1Var.q4;
                dc7 dc7Var3 = yv1Var.M5;
                zea h7 = yv1Var.h7();
                js3 js3Var = oha.M;
                new Thread(new lfa(null, arrayList, j3, accountInstance, editable2, false, null, dc7Var3, dc7Var, dc7Var2, z, i, i2, null, h7, j, z2, j2, null)).start();
                yv1Var.K4();
                return;
            }
            return;
        }
        q22 q22Var = w22Var.g3;
        if (q22Var != null) {
            q22Var.N0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final int e(ule uleVar, boolean z) {
        float f;
        int i;
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 4:
                if (tuh.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = yle.U6;
                } else {
                    i = yle.c5;
                }
                int u0 = yle.u0(i, uleVar);
                int u02 = yle.u0(yle.X5, uleVar);
                if (w22Var.o3) {
                    return so2.f(0.75f, u02, w22Var.p3);
                }
                return awg.n(f, u0, u02);
            case 5:
                if (w22Var.o3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 687865855;
            case 6:
                if (w22Var.o3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 352321535;
            default:
                if (w22Var.o3) {
                    if (nm.B(w22Var.p3) <= 0.72f) {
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
        k2d k2dVar;
        if (view instanceof l22) {
            l22 l22Var = (l22) view;
            w22 w22Var = this.b;
            if (!w22Var.Z0 && (k2dVar = l22Var.b) != null) {
                w22Var.E0(l22Var.c, k2dVar);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void g(wk9 wk9Var) {
        this.b.B0();
    }

    @Override
    public final void h(int i) {
        this.b.j2.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final int k() {
        return yle.u0(yle.X5, this.b.a);
    }

    @Override
    public final void l(int i) {
        boolean z;
        w22 w22Var = this.b;
        d65 d65Var = w22Var.e;
        s55 s55Var = w22Var.K4;
        if (Build.VERSION.SDK_INT >= 31 && s55Var != null && d65.f().a) {
            if (uvg.a(i, 4) || uvg.a(i, 2)) {
                n65 e = d65Var.e();
                e.b(0.0f, w22Var.d.getWidth(), w22Var.d.getHeight());
                s55Var.g(e);
            }
            s55Var.c = w22Var.O4;
            s55Var.d = w22Var.d;
            if (d65Var.j > 0) {
                z = true;
            } else {
                z = false;
            }
            s55Var.f(!z);
            int i2 = d65Var.k;
            int i3 = d65Var.l;
            s55Var.t = i2;
            s55Var.u = i3;
            s55Var.h();
            w22Var.P4++;
            s55Var.e();
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                w22Var.I4 = true;
                w22Var.dismiss();
                return;
            default:
                w22Var.D0();
                return;
        }
    }

    @Override
    public final void b() {
    }
}
