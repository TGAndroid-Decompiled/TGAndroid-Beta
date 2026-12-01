package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class l02 implements ed, qf9, kb9, yl0, f15, g15, m7, n52, gj, a82, q22 {
    public final byte a;
    public final j22 b;

    public l02(j22 j22Var, byte b) {
        this.a = b;
        this.b = j22Var;
    }

    @Override
    public final void a(org.telegram.tgnet.TLRPC.MessageMedia r87, android.text.Editable r88, defpackage.yl8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l02.a(org.telegram.tgnet.TLRPC$MessageMedia, android.text.Editable, yl8, java.util.ArrayList, boolean, int, long):void");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        j22 j22Var = this.b;
        switch (b) {
            case 12:
                ((ov1) j22Var.k1).b(messageMedia, i, z, i2, 0L);
                return;
            case 15:
                ((ov1) j22Var.k1).b(messageMedia, i, z, i2, j);
                return;
            default:
                ((ov1) j22Var.k1).b(messageMedia, i, z, i2, j);
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        TLRPC.User user;
        if (view instanceof y12) {
            y12 y12Var = (y12) view;
            j22 j22Var = this.b;
            if (!j22Var.W0 && (user = y12Var.b) != null) {
                j22Var.E0(y12Var.c, user);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(rf9 rf9Var) {
        this.b.B0();
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        Editable editable2;
        j22 j22Var = this.b;
        q22 q22Var = j22Var.Z0;
        if (q22Var != null) {
            q22Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = j22Var.k1;
        if (eVar != null && (eVar instanceof ov1)) {
            ov1 ov1Var = (ov1) eVar;
            if (ov1Var.r5()) {
                ov1Var.F6(editable, null);
                k5 accountInstance = ov1Var.getAccountInstance();
                if (editable != null) {
                    editable2 = editable;
                } else {
                    editable2 = null;
                }
                long j3 = ov1Var.l6;
                z77 z77Var = ov1Var.F5;
                z77 z77Var2 = ov1Var.m4;
                z77 z77Var3 = ov1Var.H5;
                y9a X6 = ov1Var.X6();
                zp3 zp3Var = oca.J;
                new Thread(new kaa(null, arrayList, j3, accountInstance, editable2, false, null, z77Var3, z77Var, z77Var2, z, i, i2, null, X6, j, z2, j2, null)).start();
                ov1Var.E4();
                return;
            }
            return;
        }
        d22 d22Var = j22Var.d3;
        if (d22Var != null) {
            d22Var.n0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final int g() {
        return etb.v0(etb.d6, this.b.a);
    }

    @Override
    public final void k(int i) {
        this.b.g2.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final int m(atb atbVar, boolean z) {
        float f;
        int i;
        byte b = this.a;
        j22 j22Var = this.b;
        switch (b) {
            case 4:
                if (mb6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = etb.a7;
                } else {
                    i = etb.i5;
                }
                int v0 = etb.v0(i, atbVar);
                int v02 = etb.v0(etb.d6, atbVar);
                if (j22Var.l3) {
                    return yn2.f(0.75f, v02, j22Var.m3);
                }
                return izd.m(f, v0, v02);
            case 5:
                if (j22Var.l3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 687865855;
            case 6:
                if (j22Var.l3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 352321535;
            default:
                if (j22Var.l3) {
                    if (gl.B(j22Var.m3) <= 0.72f) {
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
        j22 j22Var = this.b;
        j15 j15Var = j22Var.e;
        x05 x05Var = j22Var.H4;
        if (Build.VERSION.SDK_INT >= 31 && x05Var != null && j15.f().a) {
            if (bzd.a(i, 4) || bzd.a(i, 2)) {
                t15 e = j15Var.e();
                e.b(0.0f, j22Var.d.getWidth(), j22Var.d.getHeight());
                x05Var.g(e);
            }
            x05Var.c = j22Var.L4;
            x05Var.d = j22Var.d;
            if (j15Var.j > 0) {
                z = true;
            } else {
                z = false;
            }
            x05Var.f(!z);
            int i2 = j15Var.k;
            int i3 = j15Var.l;
            x05Var.t = i2;
            x05Var.u = i3;
            x05Var.h();
            j22Var.M4++;
            x05Var.e();
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                j22Var.F4 = true;
                j22Var.dismiss();
                return;
            default:
                j22Var.D0();
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        long j;
        boolean R0;
        switch (this.a) {
            case 13:
                j22 j22Var = this.b;
                x12 x12Var = j22Var.H1;
                if (x12Var != j22Var.p1 && x12Var != j22Var.w1) {
                    if (!x12Var.W(z, i, i2, 0L, j22Var.w0())) {
                        j22Var.F4 = true;
                        j22Var.dismiss();
                        return;
                    }
                    return;
                }
                j22Var.R0(z, i, 0, j22Var.W1, j22Var.w0());
                return;
            default:
                j22 j22Var2 = this.b;
                dy1 dy1Var = j22Var2.m1;
                if (dy1Var != null) {
                    j = dy1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                l12 l12Var = j22Var2.R1;
                j22Var2.W1 = j2;
                l12Var.setEffect(j2);
                x12 x12Var2 = j22Var2.H1;
                if (x12Var2 != j22Var2.p1 && x12Var2 != j22Var2.w1) {
                    if (!x12Var2.W(z, i, i2, j2, j22Var2.w0())) {
                        j22Var2.dismiss();
                    }
                    R0 = false;
                } else {
                    R0 = j22Var2.R0(z, i, i2, j2, j22Var2.w0());
                }
                dy1 dy1Var2 = j22Var2.m1;
                if (dy1Var2 != null) {
                    dy1Var2.f(!R0);
                    j22Var2.m1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
    }
}
