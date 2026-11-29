package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class isb implements jp5, j99, tyc, fe {
    public final byte a;
    public final stb b;

    public isb(stb stbVar, byte b) {
        this.a = b;
        this.b = stbVar;
    }

    @Override
    public final void d(int i, int i2) {
        stb stbVar = this.b;
        if (!stbVar.G1) {
            return;
        }
        stbVar.z0.getBackground();
        float f = 1.0f;
        if (stbVar.D0 != null) {
            f = (stbVar.z0.getScaleX() - 1.0f) / (stbVar.A1 - 1.0f);
        }
        stbVar.z0.setTranslationX(i * f);
        stbVar.z0.setTranslationY(i2 * f);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        if (view instanceof bd2) {
            bd2 bd2Var = (bd2) view;
            boolean E2 = bd2Var.E2(f);
            stb stbVar = this.b;
            if (E2) {
                if (bd2Var.getMessageObject().O3()) {
                    stbVar.d1(3, true);
                    return;
                } else {
                    stbVar.d1(1, true);
                    return;
                }
            }
            stbVar.d1(2, true);
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        boolean z;
        byte b = this.a;
        stb stbVar = this.b;
        switch (b) {
            case 3:
                stbVar.u0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                stbVar.P0(false);
                return;
            case 5:
                zqb zqbVar = stbVar.w;
                if (zqbVar.j == 4294967296L) {
                    zqbVar.j = 0L;
                    zqbVar.k = 0L;
                    zqbVar.l = 0L;
                    zqbVar.m = 0L;
                    stbVar.r1(false);
                    brb.r1(false, false);
                }
                stbVar.x = true;
                brb.t1(true);
                stbVar.d1(2, false);
                return;
            case 6:
                zqb zqbVar2 = stbVar.w;
                if (brb.a1() && brb.I.j0.d != 0) {
                    vqb vqbVar = zqbVar2.y;
                    zqbVar2.j = vqbVar.d;
                    zqbVar2.k = vqbVar.e;
                    zqbVar2.l = vqbVar.f;
                    zqbVar2.m = vqbVar.g;
                    zqbVar2.n = vqbVar.h;
                    String str = vqbVar.c;
                    zqbVar2.o = str;
                    float f = vqbVar.k;
                    zqbVar2.p = f;
                    stbVar.n1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = stbVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) stbVar.W0.get(i2);
                                if (tL_wallPaper.pattern && zqbVar2.o.equals(tL_wallPaper.slug)) {
                                    stbVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        stbVar.Y0 = null;
                    }
                    stbVar.x = true;
                    kyc kycVar = stbVar.L0[1];
                    if (stbVar.Y0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    kycVar.a(z, true);
                    stbVar.r1(false);
                    brb.r1(false, false);
                }
                Drawable background = stbVar.z0.getBackground();
                if (background instanceof lj7) {
                    lj7 lj7Var = (lj7) background;
                    lj7Var.r(100, null);
                    boolean o = brb.I.o();
                    float f2 = stbVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            stbVar.z0.getImageReceiver().W(lj7Var.k);
                        }
                        b01 b01Var = stbVar.V0;
                        if (b01Var != null) {
                            b01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        stbVar.n1 = -f2;
                    }
                }
                b01 b01Var2 = stbVar.V0;
                if (b01Var2 != null) {
                    b01Var2.setProgress(stbVar.n1);
                }
                brb.t1(true);
                stbVar.d1(2, false);
                return;
            default:
                zqb zqbVar3 = stbVar.w;
                if (zqbVar3.j == 4294967296L) {
                    zqbVar3.j = 0L;
                    zqbVar3.k = 0L;
                    zqbVar3.l = 0L;
                    zqbVar3.m = 0L;
                    stbVar.r1(false);
                    brb.r1(false, false);
                }
                stbVar.x = true;
                brb.t1(true);
                stbVar.d1(2, false);
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        stb stbVar = this.b;
        if (!(stbVar.D1 instanceof ezc)) {
            Drawable t = imageReceiver.t();
            if (z && t != null) {
                tsb tsbVar = stbVar.a;
                hm.q(t);
                tsbVar.k(stbVar.Q0(t), t, Float.valueOf(stbVar.n1));
                if (!z2 && stbVar.H1 && stbVar.y1 == null) {
                    stbVar.z0.getImageReceiver().B0 = false;
                    stbVar.n1();
                    stbVar.z0.getImageReceiver().B0 = true;
                }
                stbVar.X0();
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
    public final void r(View view, float f, float f2) {
    }
}
