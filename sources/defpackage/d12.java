package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class d12 implements td, wh9, sd9, qm0, p25, q25, o7, f62, vj, s82, i32 {
    public final byte a;
    public final b32 b;

    public d12(b32 b32Var, byte b) {
        this.a = b;
        this.b = b32Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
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
                vy1 vy1Var = b32Var2.m1;
                if (vy1Var != null) {
                    j = vy1Var.i();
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
                vy1 vy1Var2 = b32Var2.m1;
                if (vy1Var2 != null) {
                    vy1Var2.f(!R0);
                    b32Var2.m1 = null;
                    return;
                }
                return;
        }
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
    public final void c(org.telegram.tgnet.TLRPC.MessageMedia r87, android.text.Editable r88, defpackage.co8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d12.c(org.telegram.tgnet.TLRPC$MessageMedia, android.text.Editable, co8, java.util.ArrayList, boolean, int, long):void");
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
            if (gw1Var.r5()) {
                gw1Var.F6(editable, null);
                k5 accountInstance = gw1Var.getAccountInstance();
                if (editable != null) {
                    editable2 = editable;
                } else {
                    editable2 = null;
                }
                long j3 = gw1Var.l6;
                k97 k97Var = gw1Var.F5;
                k97 k97Var2 = gw1Var.m4;
                k97 k97Var3 = gw1Var.H5;
                gca X6 = gw1Var.X6();
                ar3 ar3Var = vea.J;
                new Thread(new sca(null, arrayList, j3, accountInstance, editable2, false, null, k97Var3, k97Var, k97Var2, z, i, i2, null, X6, j, z2, j2, null)).start();
                gw1Var.E4();
                return;
            }
            return;
        }
        v22 v22Var = b32Var.d3;
        if (v22Var != null) {
            v22Var.o0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final void g(int i) {
        this.b.g2.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void h(xh9 xh9Var) {
        this.b.B0();
    }

    @Override
    public final int i() {
        return svb.w0(svb.d6, this.b.a);
    }

    @Override
    public final void j(int i) {
        boolean z;
        b32 b32Var = this.b;
        t25 t25Var = b32Var.e;
        h25 h25Var = b32Var.H4;
        if (Build.VERSION.SDK_INT >= 31 && h25Var != null && t25.f().a) {
            if (v1e.a(i, 4) || v1e.a(i, 2)) {
                d35 e = t25Var.e();
                e.b(0.0f, b32Var.d.getWidth(), b32Var.d.getHeight());
                h25Var.g(e);
            }
            h25Var.c = b32Var.L4;
            h25Var.d = b32Var.d;
            if (t25Var.j > 0) {
                z = true;
            } else {
                z = false;
            }
            h25Var.f(!z);
            int i2 = t25Var.k;
            int i3 = t25Var.l;
            h25Var.t = i2;
            h25Var.u = i3;
            h25Var.h();
            b32Var.M4++;
            h25Var.e();
        }
    }

    @Override
    public final int l(nvb nvbVar, boolean z) {
        float f;
        int i;
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 4:
                if (wc6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = svb.a7;
                } else {
                    i = svb.i5;
                }
                int w0 = svb.w0(i, nvbVar);
                int w02 = svb.w0(svb.d6, nvbVar);
                if (b32Var.l3) {
                    return qo2.f(0.75f, w02, b32Var.m3);
                }
                return c2e.m(f, w0, w02);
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
                    if (ul.B(b32Var.m3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return 536870912;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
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
    public final void a() {
    }
}
