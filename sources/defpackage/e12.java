package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e12 implements ud, qi9, oe9, wm0, u35, v35, o7, g62, ak, u82, i32 {
    public final byte a;
    public final b32 b;

    public e12(b32 b32Var, byte b) {
        this.a = b;
        this.b = b32Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 12:
                ((hw1) b32Var.k1).b(messageMedia, i, z, i2, 0L);
                return;
            case 15:
                ((hw1) b32Var.k1).b(messageMedia, i, z, i2, j);
                return;
            default:
                ((hw1) b32Var.k1).b(messageMedia, i, z, i2, j);
                return;
        }
    }

    @Override
    public final void c(org.telegram.tgnet.TLRPC.MessageMedia r87, android.text.Editable r88, defpackage.zo8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e12.c(org.telegram.tgnet.TLRPC$MessageMedia, android.text.Editable, zo8, java.util.ArrayList, boolean, int, long):void");
    }

    @Override
    public final boolean d(int i, View view) {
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
    public final int f() {
        return jwb.w0(jwb.d6, this.b.a);
    }

    @Override
    public final void g(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        Editable editable2;
        b32 b32Var = this.b;
        i32 i32Var = b32Var.Z0;
        if (i32Var != null) {
            i32Var.g(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = b32Var.k1;
        if (eVar != null && (eVar instanceof hw1)) {
            hw1 hw1Var = (hw1) eVar;
            if (hw1Var.s5()) {
                hw1Var.G6(editable, null);
                k5 accountInstance = hw1Var.getAccountInstance();
                if (editable != null) {
                    editable2 = editable;
                } else {
                    editable2 = null;
                }
                long j3 = hw1Var.l6;
                ca7 ca7Var = hw1Var.F5;
                ca7 ca7Var2 = hw1Var.m4;
                ca7 ca7Var3 = hw1Var.H5;
                tca Y6 = hw1Var.Y6();
                cr3 cr3Var = ifa.J;
                new Thread(new fda(null, arrayList, j3, accountInstance, editable2, false, null, ca7Var3, ca7Var, ca7Var2, z, i, i2, null, Y6, j, z2, j2, null)).start();
                hw1Var.F4();
                return;
            }
            return;
        }
        v22 v22Var = b32Var.d3;
        if (v22Var != null) {
            v22Var.y0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final void h(ri9 ri9Var) {
        this.b.B0();
    }

    @Override
    public final void j(int i) {
        this.b.g2.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final int m(ewb ewbVar, boolean z) {
        float f;
        int i;
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 4:
                if (ae6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = jwb.a7;
                } else {
                    i = jwb.i5;
                }
                int w0 = jwb.w0(i, ewbVar);
                int w02 = jwb.w0(jwb.d6, ewbVar);
                if (b32Var.l3) {
                    return vo2.f(0.75f, w02, b32Var.m3);
                }
                return o2e.m(f, w0, w02);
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
                    if (am.B(b32Var.m3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return 536870912;
        }
    }

    @Override
    public final void o(int i) {
        boolean z;
        b32 b32Var = this.b;
        y35 y35Var = b32Var.e;
        m35 m35Var = b32Var.H4;
        if (Build.VERSION.SDK_INT >= 31 && m35Var != null && y35.f().a) {
            if (h2e.a(i, 4) || h2e.a(i, 2)) {
                i45 e = y35Var.e();
                e.b(0.0f, b32Var.d.getWidth(), b32Var.d.getHeight());
                m35Var.g(e);
            }
            m35Var.c = b32Var.L4;
            m35Var.d = b32Var.d;
            if (y35Var.j > 0) {
                z = true;
            } else {
                z = false;
            }
            m35Var.f(!z);
            int i2 = y35Var.k;
            int i3 = y35Var.l;
            m35Var.t = i2;
            m35Var.u = i3;
            m35Var.h();
            b32Var.M4++;
            m35Var.e();
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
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
    public final void s(int i, int i2, boolean z) {
        long j;
        boolean R0;
        switch (this.a) {
            case 13:
                b32 b32Var = this.b;
                p22 p22Var = b32Var.H1;
                if (p22Var != b32Var.p1 && p22Var != b32Var.w1) {
                    if (!p22Var.W(z, i, i2, 0L, b32Var.w0())) {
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
                    if (!p22Var2.W(z, i, i2, j2, b32Var2.w0())) {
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
    public final void a() {
    }
}
