package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class txb implements bt5, we9, v4d, vd {
    public final byte a;
    public final dzb b;

    public txb(dzb dzbVar, byte b) {
        this.a = b;
        this.b = dzbVar;
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        dzb dzbVar = this.b;
        if (!(dzbVar.D1 instanceof g5d)) {
            Drawable t = imageReceiver.t();
            if (z && t != null) {
                eyb eybVar = dzbVar.a;
                bm.q(t);
                eybVar.a(dzbVar.Q0(t), t, Float.valueOf(dzbVar.n1));
                if (!z2 && dzbVar.H1 && dzbVar.y1 == null) {
                    dzbVar.z0.getImageReceiver().B0 = false;
                    dzbVar.n1();
                    dzbVar.z0.getImageReceiver().B0 = true;
                }
                dzbVar.X0();
            }
        }
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        if (view instanceof vd2) {
            vd2 vd2Var = (vd2) view;
            boolean C2 = vd2Var.C2(f);
            dzb dzbVar = this.b;
            if (C2) {
                if (vd2Var.getMessageObject().P3()) {
                    dzbVar.d1(3, true);
                    return;
                } else {
                    dzbVar.d1(1, true);
                    return;
                }
            }
            dzbVar.d1(2, true);
        }
    }

    @Override
    public final void e(int i, int i2) {
        dzb dzbVar = this.b;
        if (!dzbVar.G1) {
            return;
        }
        dzbVar.z0.getBackground();
        float f = 1.0f;
        if (dzbVar.D0 != null) {
            f = (dzbVar.z0.getScaleX() - 1.0f) / (dzbVar.A1 - 1.0f);
        }
        dzbVar.z0.setTranslationX(i * f);
        dzbVar.z0.setTranslationY(i2 * f);
    }

    @Override
    public final void m(de deVar, int i) {
        boolean z;
        byte b = this.a;
        dzb dzbVar = this.b;
        switch (b) {
            case 3:
                dzbVar.u0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                dzbVar.P0(false);
                return;
            case 5:
                lwb lwbVar = dzbVar.w;
                if (lwbVar.j == 4294967296L) {
                    lwbVar.j = 0L;
                    lwbVar.k = 0L;
                    lwbVar.l = 0L;
                    lwbVar.m = 0L;
                    dzbVar.r1(false);
                    nwb.t1(false, false);
                }
                dzbVar.x = true;
                nwb.v1(true);
                dzbVar.d1(2, false);
                return;
            case 6:
                lwb lwbVar2 = dzbVar.w;
                if (nwb.c1() && nwb.I.j0.d != 0) {
                    hwb hwbVar = lwbVar2.y;
                    lwbVar2.j = hwbVar.d;
                    lwbVar2.k = hwbVar.e;
                    lwbVar2.l = hwbVar.f;
                    lwbVar2.m = hwbVar.g;
                    lwbVar2.n = hwbVar.h;
                    String str = hwbVar.c;
                    lwbVar2.o = str;
                    float f = hwbVar.k;
                    lwbVar2.p = f;
                    dzbVar.n1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = dzbVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) dzbVar.W0.get(i2);
                                if (tL_wallPaper.pattern && lwbVar2.o.equals(tL_wallPaper.slug)) {
                                    dzbVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        dzbVar.Y0 = null;
                    }
                    dzbVar.x = true;
                    j4d j4dVar = dzbVar.L0[1];
                    if (dzbVar.Y0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    j4dVar.a(z, true);
                    dzbVar.r1(false);
                    nwb.t1(false, false);
                }
                Drawable background = dzbVar.z0.getBackground();
                if (background instanceof kn7) {
                    kn7 kn7Var = (kn7) background;
                    kn7Var.u(100, null);
                    boolean o = nwb.I.o();
                    float f2 = dzbVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            dzbVar.z0.getImageReceiver().W(kn7Var.h);
                        }
                        k01 k01Var = dzbVar.V0;
                        if (k01Var != null) {
                            k01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        dzbVar.n1 = -f2;
                    }
                }
                k01 k01Var2 = dzbVar.V0;
                if (k01Var2 != null) {
                    k01Var2.setProgress(dzbVar.n1);
                }
                nwb.v1(true);
                dzbVar.d1(2, false);
                return;
            default:
                lwb lwbVar3 = dzbVar.w;
                if (lwbVar3.j == 4294967296L) {
                    lwbVar3.j = 0L;
                    lwbVar3.k = 0L;
                    lwbVar3.l = 0L;
                    lwbVar3.m = 0L;
                    dzbVar.r1(false);
                    nwb.t1(false, false);
                }
                dzbVar.x = true;
                nwb.v1(true);
                dzbVar.d1(2, false);
                return;
        }
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
