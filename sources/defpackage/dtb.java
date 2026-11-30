package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class dtb implements rp5, ga9, b0d, fd {
    public final byte a;
    public final nub b;

    public dtb(nub nubVar, byte b) {
        this.a = b;
        this.b = nubVar;
    }

    @Override
    public final void d(int i, int i2) {
        nub nubVar = this.b;
        if (!nubVar.G1) {
            return;
        }
        nubVar.z0.getBackground();
        float f = 1.0f;
        if (nubVar.D0 != null) {
            f = (nubVar.z0.getScaleX() - 1.0f) / (nubVar.A1 - 1.0f);
        }
        nubVar.z0.setTranslationX(i * f);
        nubVar.z0.setTranslationY(i2 * f);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        if (view instanceof fc2) {
            fc2 fc2Var = (fc2) view;
            boolean E2 = fc2Var.E2(f);
            nub nubVar = this.b;
            if (E2) {
                if (fc2Var.getMessageObject().O3()) {
                    nubVar.c1(3, true);
                    return;
                } else {
                    nubVar.c1(1, true);
                    return;
                }
            }
            nubVar.c1(2, true);
        }
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
        boolean z;
        byte b = this.a;
        nub nubVar = this.b;
        switch (b) {
            case 3:
                nubVar.u0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                nubVar.O0(false);
                return;
            case 5:
                vrb vrbVar = nubVar.w;
                if (vrbVar.j == 4294967296L) {
                    vrbVar.j = 0L;
                    vrbVar.k = 0L;
                    vrbVar.l = 0L;
                    vrbVar.m = 0L;
                    nubVar.q1(false);
                    xrb.r1(false, false);
                }
                nubVar.x = true;
                xrb.t1(true);
                nubVar.c1(2, false);
                return;
            case 6:
                vrb vrbVar2 = nubVar.w;
                if (xrb.a1() && xrb.I.j0.d != 0) {
                    srb srbVar = vrbVar2.y;
                    vrbVar2.j = srbVar.d;
                    vrbVar2.k = srbVar.e;
                    vrbVar2.l = srbVar.f;
                    vrbVar2.m = srbVar.g;
                    vrbVar2.n = srbVar.h;
                    String str = srbVar.c;
                    vrbVar2.o = str;
                    float f = srbVar.k;
                    vrbVar2.p = f;
                    nubVar.n1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = nubVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) nubVar.W0.get(i2);
                                if (tL_wallPaper.pattern && vrbVar2.o.equals(tL_wallPaper.slug)) {
                                    nubVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        nubVar.Y0 = null;
                    }
                    nubVar.x = true;
                    szc szcVar = nubVar.L0[1];
                    if (nubVar.Y0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    szcVar.a(z, true);
                    nubVar.q1(false);
                    xrb.r1(false, false);
                }
                Drawable background = nubVar.z0.getBackground();
                if (background instanceof sj7) {
                    sj7 sj7Var = (sj7) background;
                    sj7Var.r(100, null);
                    boolean o = xrb.I.o();
                    float f2 = nubVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            nubVar.z0.getImageReceiver().W(sj7Var.k);
                        }
                        cz0 cz0Var = nubVar.V0;
                        if (cz0Var != null) {
                            cz0Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        nubVar.n1 = -f2;
                    }
                }
                cz0 cz0Var2 = nubVar.V0;
                if (cz0Var2 != null) {
                    cz0Var2.setProgress(nubVar.n1);
                }
                xrb.t1(true);
                nubVar.c1(2, false);
                return;
            default:
                vrb vrbVar3 = nubVar.w;
                if (vrbVar3.j == 4294967296L) {
                    vrbVar3.j = 0L;
                    vrbVar3.k = 0L;
                    vrbVar3.l = 0L;
                    vrbVar3.m = 0L;
                    nubVar.q1(false);
                    xrb.r1(false, false);
                }
                nubVar.x = true;
                xrb.t1(true);
                nubVar.c1(2, false);
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        nub nubVar = this.b;
        if (!(nubVar.D1 instanceof l0d)) {
            Drawable t = imageReceiver.t();
            if (z && t != null) {
                otb otbVar = nubVar.a;
                hl.q(t);
                otbVar.k(nubVar.P0(t), t, Float.valueOf(nubVar.n1));
                if (!z2 && nubVar.H1 && nubVar.y1 == null) {
                    nubVar.z0.getImageReceiver().B0 = false;
                    nubVar.m1();
                    nubVar.z0.getImageReceiver().B0 = true;
                }
                nubVar.W0();
            }
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final void m(View view, float f, float f2) {
    }
}
