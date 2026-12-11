package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class pxb implements at5, ne9, l4d, ud {
    public final byte a;
    public final zyb b;

    public pxb(zyb zybVar, byte b) {
        this.a = b;
        this.b = zybVar;
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        zyb zybVar = this.b;
        if (!(zybVar.D1 instanceof w4d)) {
            Drawable t = imageReceiver.t();
            if (z && t != null) {
                ayb aybVar = zybVar.a;
                am.q(t);
                aybVar.a(zybVar.R0(t), t, Float.valueOf(zybVar.n1));
                if (!z2 && zybVar.H1 && zybVar.y1 == null) {
                    zybVar.z0.getImageReceiver().B0 = false;
                    zybVar.o1();
                    zybVar.z0.getImageReceiver().B0 = true;
                }
                zybVar.Y0();
            }
        }
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        if (view instanceof td2) {
            td2 td2Var = (td2) view;
            boolean F2 = td2Var.F2(f);
            zyb zybVar = this.b;
            if (F2) {
                if (td2Var.getMessageObject().P3()) {
                    zybVar.e1(3, true);
                    return;
                } else {
                    zybVar.e1(1, true);
                    return;
                }
            }
            zybVar.e1(2, true);
        }
    }

    @Override
    public final void e(int i, int i2) {
        zyb zybVar = this.b;
        if (!zybVar.G1) {
            return;
        }
        zybVar.z0.getBackground();
        float f = 1.0f;
        if (zybVar.D0 != null) {
            f = (zybVar.z0.getScaleX() - 1.0f) / (zybVar.A1 - 1.0f);
        }
        zybVar.z0.setTranslationX(i * f);
        zybVar.z0.setTranslationY(i2 * f);
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void p(ce ceVar, int i) {
        boolean z;
        byte b = this.a;
        zyb zybVar = this.b;
        switch (b) {
            case 3:
                zybVar.u0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                zybVar.Q0(false);
                return;
            case 5:
                hwb hwbVar = zybVar.w;
                if (hwbVar.j == 4294967296L) {
                    hwbVar.j = 0L;
                    hwbVar.k = 0L;
                    hwbVar.l = 0L;
                    hwbVar.m = 0L;
                    zybVar.s1(false);
                    jwb.t1(false, false);
                }
                zybVar.x = true;
                jwb.v1(true);
                zybVar.e1(2, false);
                return;
            case 6:
                hwb hwbVar2 = zybVar.w;
                if (jwb.c1() && jwb.I.j0.d != 0) {
                    dwb dwbVar = hwbVar2.y;
                    hwbVar2.j = dwbVar.d;
                    hwbVar2.k = dwbVar.e;
                    hwbVar2.l = dwbVar.f;
                    hwbVar2.m = dwbVar.g;
                    hwbVar2.n = dwbVar.h;
                    String str = dwbVar.c;
                    hwbVar2.o = str;
                    float f = dwbVar.k;
                    hwbVar2.p = f;
                    zybVar.n1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = zybVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) zybVar.W0.get(i2);
                                if (tL_wallPaper.pattern && hwbVar2.o.equals(tL_wallPaper.slug)) {
                                    zybVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        zybVar.Y0 = null;
                    }
                    zybVar.x = true;
                    z3d z3dVar = zybVar.L0[1];
                    if (zybVar.Y0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z3dVar.a(z, true);
                    zybVar.s1(false);
                    jwb.t1(false, false);
                }
                Drawable background = zybVar.z0.getBackground();
                if (background instanceof xm7) {
                    xm7 xm7Var = (xm7) background;
                    xm7Var.u(100, null);
                    boolean o = jwb.I.o();
                    float f2 = zybVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            zybVar.z0.getImageReceiver().W(xm7Var.h);
                        }
                        k01 k01Var = zybVar.V0;
                        if (k01Var != null) {
                            k01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        zybVar.n1 = -f2;
                    }
                }
                k01 k01Var2 = zybVar.V0;
                if (k01Var2 != null) {
                    k01Var2.setProgress(zybVar.n1);
                }
                jwb.v1(true);
                zybVar.e1(2, false);
                return;
            default:
                hwb hwbVar3 = zybVar.w;
                if (hwbVar3.j == 4294967296L) {
                    hwbVar3.j = 0L;
                    hwbVar3.k = 0L;
                    hwbVar3.l = 0L;
                    hwbVar3.m = 0L;
                    zybVar.s1(false);
                    jwb.t1(false, false);
                }
                zybVar.x = true;
                jwb.v1(true);
                zybVar.e1(2, false);
                return;
        }
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void y0(int i, Drawable drawable) {
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
