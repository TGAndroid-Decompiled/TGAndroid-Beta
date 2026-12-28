package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class kke implements du5, ze9, htf, re {
    public final byte a;
    public final ple b;

    public kke(ple pleVar, byte b) {
        this.a = b;
        this.b = pleVar;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ple pleVar = this.b;
        if (!(pleVar.G1 instanceof qtf)) {
            Drawable s = imageReceiver.s();
            if (z && s != null) {
                wke wkeVar = pleVar.a;
                nm.q(s);
                wkeVar.k(pleVar.Y0(s), s, Float.valueOf(pleVar.q1));
                if (!z2 && pleVar.K1 && pleVar.B1 == null) {
                    pleVar.C0.getImageReceiver().E0 = false;
                    pleVar.v1();
                    pleVar.C0.getImageReceiver().E0 = true;
                }
                pleVar.f1();
            }
        }
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        if (view instanceof od2) {
            od2 od2Var = (od2) view;
            boolean O2 = od2Var.O2(f);
            ple pleVar = this.b;
            if (O2) {
                if (od2Var.getMessageObject().b4()) {
                    pleVar.l1(3, true);
                    return;
                } else {
                    pleVar.l1(1, true);
                    return;
                }
            }
            pleVar.l1(2, true);
        }
    }

    @Override
    public final void f(int i, int i2) {
        ple pleVar = this.b;
        if (!pleVar.J1) {
            return;
        }
        pleVar.C0.getBackground();
        float f = 1.0f;
        if (pleVar.G0 != null) {
            f = (pleVar.C0.getScaleX() - 1.0f) / (pleVar.D1 - 1.0f);
        }
        pleVar.C0.setTranslationX(i * f);
        pleVar.C0.setTranslationY(i2 * f);
    }

    @Override
    public final void u(ze zeVar, int i) {
        boolean z;
        byte b = this.a;
        ple pleVar = this.b;
        switch (b) {
            case 3:
                pleVar.x0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                pleVar.X0(false);
                return;
            case 5:
                yie yieVar = pleVar.w;
                if (yieVar.j == 4294967296L) {
                    yieVar.j = 0L;
                    yieVar.k = 0L;
                    yieVar.l = 0L;
                    yieVar.m = 0L;
                    pleVar.z1(false);
                    aje.s1(false, false);
                }
                pleVar.x = true;
                aje.u1(true);
                pleVar.l1(2, false);
                return;
            case 6:
                yie yieVar2 = pleVar.w;
                if (aje.c1() && aje.I.m0.d != 0) {
                    vie vieVar = yieVar2.y;
                    yieVar2.j = vieVar.d;
                    yieVar2.k = vieVar.e;
                    yieVar2.l = vieVar.f;
                    yieVar2.m = vieVar.g;
                    yieVar2.n = vieVar.h;
                    String str = vieVar.c;
                    yieVar2.o = str;
                    float f = vieVar.k;
                    yieVar2.p = f;
                    pleVar.q1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = pleVar.Z0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                w1d w1dVar = (w1d) pleVar.Z0.get(i2);
                                if (w1dVar.pattern && yieVar2.o.equals(w1dVar.slug)) {
                                    pleVar.b1 = w1dVar;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        pleVar.b1 = null;
                    }
                    pleVar.x = true;
                    vsf vsfVar = pleVar.O0[1];
                    if (pleVar.b1 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    vsfVar.a(z, true);
                    pleVar.z1(false);
                    aje.s1(false, false);
                }
                Drawable background = pleVar.C0.getBackground();
                if (background instanceof wn7) {
                    wn7 wn7Var = (wn7) background;
                    wn7Var.v(100, null);
                    boolean o = aje.I.o();
                    float f2 = pleVar.q1;
                    if (o) {
                        if (f2 < 0.0f) {
                            pleVar.C0.getImageReceiver().U(wn7Var.h);
                        }
                        s01 s01Var = pleVar.Y0;
                        if (s01Var != null) {
                            s01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        pleVar.q1 = -f2;
                    }
                }
                s01 s01Var2 = pleVar.Y0;
                if (s01Var2 != null) {
                    s01Var2.setProgress(pleVar.q1);
                }
                aje.u1(true);
                pleVar.l1(2, false);
                return;
            default:
                yie yieVar3 = pleVar.w;
                if (yieVar3.j == 4294967296L) {
                    yieVar3.j = 0L;
                    yieVar3.k = 0L;
                    yieVar3.l = 0L;
                    yieVar3.m = 0L;
                    pleVar.z1(false);
                    aje.s1(false, false);
                }
                pleVar.x = true;
                aje.u1(true);
                pleVar.l1(2, false);
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
