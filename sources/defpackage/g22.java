package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g22 implements wd, vq9, rm9, mn0, x85, y85, o7, i72, ck, x92, k42 {
    public final byte a;
    public final d42 b;

    public g22(d42 d42Var, byte b) {
        this.a = b;
        this.b = d42Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        long j;
        boolean R0;
        switch (this.a) {
            case 13:
                d42 d42Var = this.b;
                r32 r32Var = d42Var.K1;
                if (r32Var != d42Var.s1 && r32Var != d42Var.z1) {
                    if (!r32Var.W(z, i, i2, 0L, d42Var.v0())) {
                        d42Var.I4 = true;
                        d42Var.dismiss();
                        return;
                    }
                    return;
                }
                d42Var.R0(z, i, 0, d42Var.Z1, d42Var.v0());
                return;
            default:
                d42 d42Var2 = this.b;
                vz1 vz1Var = d42Var2.p1;
                if (vz1Var != null) {
                    j = vz1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                f32 f32Var = d42Var2.U1;
                d42Var2.Z1 = j2;
                f32Var.setEffect(j2);
                r32 r32Var2 = d42Var2.K1;
                if (r32Var2 != d42Var2.s1 && r32Var2 != d42Var2.z1) {
                    if (!r32Var2.W(z, i, i2, j2, d42Var2.v0())) {
                        d42Var2.dismiss();
                    }
                    R0 = false;
                } else {
                    R0 = d42Var2.R0(z, i, i2, j2, d42Var2.v0());
                }
                vz1 vz1Var2 = d42Var2.p1;
                if (vz1Var2 != null) {
                    vz1Var2.f(!R0);
                    d42Var2.p1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void a(org.telegram.tgnet.TLRPC.MessageMedia r87, android.text.Editable r88, defpackage.ww8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g22.a(org.telegram.tgnet.TLRPC$MessageMedia, android.text.Editable, ww8, java.util.ArrayList, boolean, int, long):void");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        d42 d42Var = this.b;
        switch (b) {
            case 12:
                ((zw1) d42Var.n1).b(messageMedia, i, z, i2, 0L);
                return;
            case 15:
                ((zw1) d42Var.n1).b(messageMedia, i, z, i2, j);
                return;
            default:
                ((zw1) d42Var.n1).b(messageMedia, i, z, i2, j);
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        TLRPC.User user;
        if (view instanceof s32) {
            s32 s32Var = (s32) view;
            d42 d42Var = this.b;
            if (!d42Var.Z0 && (user = s32Var.b) != null) {
                d42Var.E0(s32Var.c, user);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(wq9 wq9Var) {
        this.b.B0();
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        Editable editable2;
        d42 d42Var = this.b;
        k42 k42Var = d42Var.c1;
        if (k42Var != null) {
            k42Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = d42Var.n1;
        if (eVar != null && (eVar instanceof zw1)) {
            zw1 zw1Var = (zw1) eVar;
            if (zw1Var.x5()) {
                zw1Var.L6(editable, null);
                k5 accountInstance = zw1Var.getAccountInstance();
                if (editable != null) {
                    editable2 = editable;
                } else {
                    editable2 = null;
                }
                long j3 = zw1Var.o6;
                ug7 ug7Var = zw1Var.I5;
                ug7 ug7Var2 = zw1Var.p4;
                ug7 ug7Var3 = zw1Var.K5;
                yla d7 = zw1Var.d7();
                iu3 iu3Var = noa.M;
                new Thread(new kma(null, arrayList, j3, accountInstance, editable2, false, null, ug7Var3, ug7Var, ug7Var2, z, i, i2, null, d7, j, z2, j2, null)).start();
                zw1Var.K4();
                return;
            }
            return;
        }
        x32 x32Var = d42Var.g3;
        if (x32Var != null) {
            x32Var.x0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final void g(int i) {
        this.b.j2.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final int h() {
        return j6c.u0(j6c.X5, this.b.a);
    }

    @Override
    public final int o(f6c f6cVar, boolean z) {
        float f;
        int i;
        byte b = this.a;
        d42 d42Var = this.b;
        switch (b) {
            case 4:
                if (fk6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = j6c.U6;
                } else {
                    i = j6c.c5;
                }
                int u0 = j6c.u0(i, f6cVar);
                int u02 = j6c.u0(j6c.X5, f6cVar);
                if (d42Var.o3) {
                    return lq2.f(0.75f, u02, d42Var.p3);
                }
                return pfe.m(f, u0, u02);
            case 5:
                if (d42Var.o3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 687865855;
            case 6:
                if (d42Var.o3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 352321535;
            default:
                if (d42Var.o3) {
                    if (cm.B(d42Var.p3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return 536870912;
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        d42 d42Var = this.b;
        switch (b) {
            case 0:
                d42Var.I4 = true;
                d42Var.dismiss();
                return;
            default:
                d42Var.D0();
                return;
        }
    }

    @Override
    public final void r(int i) {
        boolean z;
        d42 d42Var = this.b;
        b95 b95Var = d42Var.e;
        q85 q85Var = d42Var.K4;
        if (Build.VERSION.SDK_INT >= 31 && q85Var != null && b95.f().a) {
            if (dfe.a(i, 4) || dfe.a(i, 2)) {
                l95 e = b95Var.e();
                e.b(0.0f, d42Var.d.getWidth(), d42Var.d.getHeight());
                q85Var.g(e);
            }
            q85Var.c = d42Var.O4;
            q85Var.d = d42Var.d;
            if (b95Var.j > 0) {
                z = true;
            } else {
                z = false;
            }
            q85Var.f(!z);
            int i2 = b95Var.k;
            int i3 = b95Var.l;
            q85Var.t = i2;
            q85Var.u = i3;
            q85Var.h();
            d42Var.P4++;
            q85Var.e();
        }
    }

    @Override
    public final void c() {
    }
}
