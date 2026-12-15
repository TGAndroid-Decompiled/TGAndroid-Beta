package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e12 implements vd, wj9, uf9, wm0, i45, j45, o7, g62, bk, u82, i32 {
    public final byte a;
    public final b32 b;

    public e12(b32 b32Var, byte b) {
        this.a = b;
        this.b = b32Var;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        long j;
        boolean R0;
        switch (this.a) {
            case 13:
                b32 b32Var = this.b;
                p22 p22Var = b32Var.H1;
                if (p22Var != b32Var.p1 && p22Var != b32Var.w1) {
                    if (!p22Var.X(z, i, i2, 0L, b32Var.w0())) {
                        b32Var.F4 = true;
                        b32Var.dismiss();
                        return;
                    }
                    return;
                }
                b32Var.R0(z, i, 0, b32Var.W1, b32Var.w0());
                return;
            default:
                b32 b32Var2 = this.b;
                wy1 wy1Var = b32Var2.m1;
                if (wy1Var != null) {
                    j = wy1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                d22 d22Var = b32Var2.R1;
                b32Var2.W1 = j2;
                d22Var.setEffect(j2);
                p22 p22Var2 = b32Var2.H1;
                if (p22Var2 != b32Var2.p1 && p22Var2 != b32Var2.w1) {
                    if (!p22Var2.X(z, i, i2, j2, b32Var2.w0())) {
                        b32Var2.dismiss();
                    }
                    R0 = false;
                } else {
                    R0 = b32Var2.R0(z, i, i2, j2, b32Var2.w0());
                }
                wy1 wy1Var2 = b32Var2.m1;
                if (wy1Var2 != null) {
                    wy1Var2.f(!R0);
                    b32Var2.m1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void a(org.telegram.tgnet.TLRPC.MessageMedia r87, android.text.Editable r88, defpackage.dq8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e12.a(org.telegram.tgnet.TLRPC$MessageMedia, android.text.Editable, dq8, java.util.ArrayList, boolean, int, long):void");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 12:
                ((gw1) b32Var.k1).b(messageMedia, i, z, i2, 0L);
                return;
            case 15:
                ((gw1) b32Var.k1).b(messageMedia, i, z, i2, j);
                return;
            default:
                ((gw1) b32Var.k1).b(messageMedia, i, z, i2, j);
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        TLRPC.User user;
        if (view instanceof q22) {
            q22 q22Var = (q22) view;
            b32 b32Var = this.b;
            if (!b32Var.W0 && (user = q22Var.b) != null) {
                b32Var.E0(q22Var.c, user);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void d(xj9 xj9Var) {
        this.b.B0();
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        Editable editable2;
        b32 b32Var = this.b;
        i32 i32Var = b32Var.Z0;
        if (i32Var != null) {
            i32Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = b32Var.k1;
        if (eVar != null && (eVar instanceof gw1)) {
            gw1 gw1Var = (gw1) eVar;
            if (gw1Var.q5()) {
                gw1Var.E6(editable, null);
                k5 accountInstance = gw1Var.getAccountInstance();
                if (editable != null) {
                    editable2 = editable;
                } else {
                    editable2 = null;
                }
                long j3 = gw1Var.l6;
                bb7 bb7Var = gw1Var.F5;
                bb7 bb7Var2 = gw1Var.m4;
                bb7 bb7Var3 = gw1Var.H5;
                bea W6 = gw1Var.W6();
                tr3 tr3Var = rga.J;
                new Thread(new nea(null, arrayList, j3, accountInstance, editable2, false, null, bb7Var3, bb7Var, bb7Var2, z, i, i2, null, W6, j, z2, j2, null)).start();
                gw1Var.D4();
                return;
            }
            return;
        }
        v22 v22Var = b32Var.d3;
        if (v22Var != null) {
            v22Var.V0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final int h() {
        return eyb.u0(eyb.X5, this.b.a);
    }

    @Override
    public final void l(int i) {
        this.b.g2.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final int m(ayb aybVar, boolean z) {
        float f;
        int i;
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 4:
                if (ze6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = eyb.U6;
                } else {
                    i = eyb.c5;
                }
                int u0 = eyb.u0(i, aybVar);
                int u02 = eyb.u0(eyb.X5, aybVar);
                if (b32Var.l3) {
                    return hp2.f(0.75f, u02, b32Var.m3);
                }
                return s4e.m(f, u0, u02);
            case 5:
                if (b32Var.l3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 687865855;
            case 6:
                if (b32Var.l3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 352321535;
            default:
                if (b32Var.l3) {
                    if (bm.B(b32Var.m3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return 536870912;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                b32Var.F4 = true;
                b32Var.dismiss();
                return;
            default:
                b32Var.D0();
                return;
        }
    }

    @Override
    public final void q(int i) {
        boolean z;
        b32 b32Var = this.b;
        m45 m45Var = b32Var.e;
        b45 b45Var = b32Var.H4;
        if (Build.VERSION.SDK_INT >= 31 && b45Var != null && m45.f().a) {
            if (l4e.a(i, 4) || l4e.a(i, 2)) {
                w45 e = m45Var.e();
                e.b(0.0f, b32Var.d.getWidth(), b32Var.d.getHeight());
                b45Var.g(e);
            }
            b45Var.c = b32Var.L4;
            b45Var.d = b32Var.d;
            if (m45Var.j > 0) {
                z = true;
            } else {
                z = false;
            }
            b45Var.f(!z);
            int i2 = m45Var.k;
            int i3 = m45Var.l;
            b45Var.t = i2;
            b45Var.u = i3;
            b45Var.h();
            b32Var.M4++;
            b45Var.e();
        }
    }

    @Override
    public final void e() {
    }
}
