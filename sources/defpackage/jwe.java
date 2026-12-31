package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class jwe implements xq5, gb9, v4g, te {
    public final byte a;
    public final kxe b;

    public jwe(kxe kxeVar, byte b) {
        this.a = b;
        this.b = kxeVar;
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        kxe kxeVar = this.b;
        if (!(kxeVar.G1 instanceof g5g)) {
            Drawable s = imageReceiver.s();
            if (z && s != null) {
                wwe wweVar = kxeVar.a;
                pm.q(s);
                wweVar.k(kxeVar.Y0(s), s, Float.valueOf(kxeVar.q1));
                if (!z2 && kxeVar.K1 && kxeVar.B1 == null) {
                    kxeVar.C0.getImageReceiver().E0 = false;
                    kxeVar.w1();
                    kxeVar.C0.getImageReceiver().E0 = true;
                }
                kxeVar.f1();
            }
        }
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        if (view instanceof hc2) {
            hc2 hc2Var = (hc2) view;
            boolean Q2 = hc2Var.Q2(f);
            kxe kxeVar = this.b;
            if (Q2) {
                if (hc2Var.getMessageObject().c4()) {
                    kxeVar.l1(3, true);
                    return;
                } else {
                    kxeVar.l1(1, true);
                    return;
                }
            }
            kxeVar.l1(2, true);
        }
    }

    @Override
    public final void i(int i, int i2) {
        kxe kxeVar = this.b;
        if (!kxeVar.J1) {
            return;
        }
        kxeVar.C0.getBackground();
        float f = 1.0f;
        if (kxeVar.G0 != null) {
            f = (kxeVar.C0.getScaleX() - 1.0f) / (kxeVar.D1 - 1.0f);
        }
        kxeVar.C0.setTranslationX(i * f);
        kxeVar.C0.setTranslationY(i2 * f);
    }

    @Override
    public final void q(bf bfVar, int i) {
        boolean z;
        byte b = this.a;
        kxe kxeVar = this.b;
        switch (b) {
            case 3:
                kxeVar.x0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                kxeVar.X0(false);
                return;
            case 5:
                yue yueVar = kxeVar.w;
                if (yueVar.j == 4294967296L) {
                    yueVar.j = 0L;
                    yueVar.k = 0L;
                    yueVar.l = 0L;
                    yueVar.m = 0L;
                    kxeVar.A1(false);
                    ave.s1(false, false);
                }
                kxeVar.x = true;
                ave.u1(true);
                kxeVar.l1(2, false);
                return;
            case 6:
                yue yueVar2 = kxeVar.w;
                if (ave.c1() && ave.I.m0.d != 0) {
                    vue vueVar = yueVar2.y;
                    yueVar2.j = vueVar.d;
                    yueVar2.k = vueVar.e;
                    yueVar2.l = vueVar.f;
                    yueVar2.m = vueVar.g;
                    yueVar2.n = vueVar.h;
                    String str = vueVar.c;
                    yueVar2.o = str;
                    float f = vueVar.k;
                    yueVar2.p = f;
                    kxeVar.q1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = kxeVar.Z0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                mbd mbdVar = (mbd) kxeVar.Z0.get(i2);
                                if (mbdVar.pattern && yueVar2.o.equals(mbdVar.slug)) {
                                    kxeVar.b1 = mbdVar;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        kxeVar.b1 = null;
                    }
                    kxeVar.x = true;
                    j4g j4gVar = kxeVar.O0[1];
                    if (kxeVar.b1 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    j4gVar.a(z, true);
                    kxeVar.A1(false);
                    ave.s1(false, false);
                }
                Drawable background = kxeVar.C0.getBackground();
                if (background instanceof vk7) {
                    vk7 vk7Var = (vk7) background;
                    vk7Var.v(100, null);
                    boolean o = ave.I.o();
                    float f2 = kxeVar.q1;
                    if (o) {
                        if (f2 < 0.0f) {
                            kxeVar.C0.getImageReceiver().U(vk7Var.h);
                        }
                        i01 i01Var = kxeVar.Y0;
                        if (i01Var != null) {
                            i01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        kxeVar.q1 = -f2;
                    }
                }
                i01 i01Var2 = kxeVar.Y0;
                if (i01Var2 != null) {
                    i01Var2.setProgress(kxeVar.q1);
                }
                ave.u1(true);
                kxeVar.l1(2, false);
                return;
            default:
                yue yueVar3 = kxeVar.w;
                if (yueVar3.j == 4294967296L) {
                    yueVar3.j = 0L;
                    yueVar3.k = 0L;
                    yueVar3.l = 0L;
                    yueVar3.m = 0L;
                    kxeVar.A1(false);
                    ave.s1(false, false);
                }
                kxeVar.x = true;
                ave.u1(true);
                kxeVar.l1(2, false);
                return;
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}
