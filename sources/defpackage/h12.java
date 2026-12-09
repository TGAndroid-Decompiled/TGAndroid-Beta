package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class h12 implements vd, zi9, xe9, vm0, u35, v35, o7, j62, bk, w82, m32 {
    public final byte a;
    public final f32 b;

    public h12(f32 f32Var, byte b) {
        this.a = b;
        this.b = f32Var;
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        long j;
        boolean R0;
        switch (this.a) {
            case 13:
                f32 f32Var = this.b;
                t22 t22Var = f32Var.H1;
                if (t22Var != f32Var.p1 && t22Var != f32Var.w1) {
                    if (!t22Var.W(z, i, i2, 0L, f32Var.w0())) {
                        f32Var.F4 = true;
                        f32Var.dismiss();
                        return;
                    }
                    return;
                }
                f32Var.R0(z, i, 0, f32Var.W1, f32Var.w0());
                return;
            default:
                f32 f32Var2 = this.b;
                az1 az1Var = f32Var2.m1;
                if (az1Var != null) {
                    j = az1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                h22 h22Var = f32Var2.R1;
                f32Var2.W1 = j2;
                h22Var.setEffect(j2);
                t22 t22Var2 = f32Var2.H1;
                if (t22Var2 != f32Var2.p1 && t22Var2 != f32Var2.w1) {
                    if (!t22Var2.W(z, i, i2, j2, f32Var2.w0())) {
                        f32Var2.dismiss();
                    }
                    R0 = false;
                } else {
                    R0 = f32Var2.R0(z, i, i2, j2, f32Var2.w0());
                }
                az1 az1Var2 = f32Var2.m1;
                if (az1Var2 != null) {
                    az1Var2.f(!R0);
                    f32Var2.m1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 12:
                ((kw1) f32Var.k1).b(messageMedia, i, z, i2, 0L);
                return;
            case 15:
                ((kw1) f32Var.k1).b(messageMedia, i, z, i2, j);
                return;
            default:
                ((kw1) f32Var.k1).b(messageMedia, i, z, i2, j);
                return;
        }
    }

    @Override
    public final void c(org.telegram.tgnet.TLRPC.MessageMedia r87, android.text.Editable r88, defpackage.jp8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h12.c(org.telegram.tgnet.TLRPC$MessageMedia, android.text.Editable, jp8, java.util.ArrayList, boolean, int, long):void");
    }

    @Override
    public final boolean d(int i, View view) {
        TLRPC.User user;
        if (view instanceof u22) {
            u22 u22Var = (u22) view;
            f32 f32Var = this.b;
            if (!f32Var.W0 && (user = u22Var.b) != null) {
                f32Var.E0(u22Var.c, user);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        Editable editable2;
        f32 f32Var = this.b;
        m32 m32Var = f32Var.Z0;
        if (m32Var != null) {
            m32Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = f32Var.k1;
        if (eVar != null && (eVar instanceof kw1)) {
            kw1 kw1Var = (kw1) eVar;
            if (kw1Var.r5()) {
                kw1Var.F6(editable, null);
                k5 accountInstance = kw1Var.getAccountInstance();
                if (editable != null) {
                    editable2 = editable;
                } else {
                    editable2 = null;
                }
                long j3 = kw1Var.l6;
                pa7 pa7Var = kw1Var.F5;
                pa7 pa7Var2 = kw1Var.m4;
                pa7 pa7Var3 = kw1Var.H5;
                ada X6 = kw1Var.X6();
                dr3 dr3Var = qfa.J;
                new Thread(new mda(null, arrayList, j3, accountInstance, editable2, false, null, pa7Var3, pa7Var, pa7Var2, z, i, i2, null, X6, j, z2, j2, null)).start();
                kw1Var.E4();
                return;
            }
            return;
        }
        z22 z22Var = f32Var.d3;
        if (z22Var != null) {
            z22Var.a0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final int g() {
        return nwb.w0(nwb.d6, this.b.a);
    }

    @Override
    public final void h(aj9 aj9Var) {
        this.b.B0();
    }

    @Override
    public final void k(int i) {
        this.b.g2.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final int l(iwb iwbVar, boolean z) {
        float f;
        int i;
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 4:
                if (be6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = nwb.a7;
                } else {
                    i = nwb.i5;
                }
                int w0 = nwb.w0(i, iwbVar);
                int w02 = nwb.w0(nwb.d6, iwbVar);
                if (f32Var.l3) {
                    return vo2.f(0.75f, w02, f32Var.m3);
                }
                return v2e.m(f, w0, w02);
            case 5:
                if (f32Var.l3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 687865855;
            case 6:
                if (f32Var.l3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 352321535;
            default:
                if (f32Var.l3) {
                    if (bm.B(f32Var.m3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return 536870912;
        }
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                f32Var.F4 = true;
                f32Var.dismiss();
                return;
            default:
                f32Var.D0();
                return;
        }
    }

    @Override
    public final void p(int i) {
        boolean z;
        f32 f32Var = this.b;
        y35 y35Var = f32Var.e;
        m35 m35Var = f32Var.H4;
        if (Build.VERSION.SDK_INT >= 31 && m35Var != null && y35.f().a) {
            if (o2e.a(i, 4) || o2e.a(i, 2)) {
                i45 e = y35Var.e();
                e.b(0.0f, f32Var.d.getWidth(), f32Var.d.getHeight());
                m35Var.g(e);
            }
            m35Var.c = f32Var.L4;
            m35Var.d = f32Var.d;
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
            f32Var.M4++;
            m35Var.e();
        }
    }

    @Override
    public final void a() {
    }
}
