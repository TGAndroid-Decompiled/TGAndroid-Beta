package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class ine implements fu5, rg9, cxf, re {
    public final byte a;
    public final ooe b;

    public ine(ooe ooeVar, byte b) {
        this.a = b;
        this.b = ooeVar;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ooe ooeVar = this.b;
        if (!(ooeVar.G1 instanceof mxf)) {
            Drawable s = imageReceiver.s();
            if (z && s != null) {
                vne vneVar = ooeVar.a;
                nm.q(s);
                vneVar.k(ooeVar.Y0(s), s, Float.valueOf(ooeVar.q1));
                if (!z2 && ooeVar.K1 && ooeVar.B1 == null) {
                    ooeVar.C0.getImageReceiver().E0 = false;
                    ooeVar.w1();
                    ooeVar.C0.getImageReceiver().E0 = true;
                }
                ooeVar.f1();
            }
        }
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        if (view instanceof pd2) {
            pd2 pd2Var = (pd2) view;
            boolean Q2 = pd2Var.Q2(f);
            ooe ooeVar = this.b;
            if (Q2) {
                if (pd2Var.getMessageObject().c4()) {
                    ooeVar.l1(3, true);
                    return;
                } else {
                    ooeVar.l1(1, true);
                    return;
                }
            }
            ooeVar.l1(2, true);
        }
    }

    @Override
    public final void k(int i, int i2) {
        ooe ooeVar = this.b;
        if (!ooeVar.J1) {
            return;
        }
        ooeVar.C0.getBackground();
        float f = 1.0f;
        if (ooeVar.G0 != null) {
            f = (ooeVar.C0.getScaleX() - 1.0f) / (ooeVar.D1 - 1.0f);
        }
        ooeVar.C0.setTranslationX(i * f);
        ooeVar.C0.setTranslationY(i2 * f);
    }

    @Override
    public final void u(ze zeVar, int i) {
        boolean z;
        byte b = this.a;
        ooe ooeVar = this.b;
        switch (b) {
            case 3:
                ooeVar.x0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                ooeVar.X0(false);
                return;
            case 5:
                wle wleVar = ooeVar.w;
                if (wleVar.j == 4294967296L) {
                    wleVar.j = 0L;
                    wleVar.k = 0L;
                    wleVar.l = 0L;
                    wleVar.m = 0L;
                    ooeVar.A1(false);
                    yle.s1(false, false);
                }
                ooeVar.x = true;
                yle.u1(true);
                ooeVar.l1(2, false);
                return;
            case 6:
                wle wleVar2 = ooeVar.w;
                if (yle.c1() && yle.I.m0.d != 0) {
                    tle tleVar = wleVar2.y;
                    wleVar2.j = tleVar.d;
                    wleVar2.k = tleVar.e;
                    wleVar2.l = tleVar.f;
                    wleVar2.m = tleVar.g;
                    wleVar2.n = tleVar.h;
                    String str = tleVar.c;
                    wleVar2.o = str;
                    float f = tleVar.k;
                    wleVar2.p = f;
                    ooeVar.q1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = ooeVar.Z0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                q4d q4dVar = (q4d) ooeVar.Z0.get(i2);
                                if (q4dVar.pattern && wleVar2.o.equals(q4dVar.slug)) {
                                    ooeVar.b1 = q4dVar;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        ooeVar.b1 = null;
                    }
                    ooeVar.x = true;
                    pwf pwfVar = ooeVar.O0[1];
                    if (ooeVar.b1 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pwfVar.a(z, true);
                    ooeVar.A1(false);
                    yle.s1(false, false);
                }
                Drawable background = ooeVar.C0.getBackground();
                if (background instanceof bp7) {
                    bp7 bp7Var = (bp7) background;
                    bp7Var.v(100, null);
                    boolean o = yle.I.o();
                    float f2 = ooeVar.q1;
                    if (o) {
                        if (f2 < 0.0f) {
                            ooeVar.C0.getImageReceiver().U(bp7Var.h);
                        }
                        t01 t01Var = ooeVar.Y0;
                        if (t01Var != null) {
                            t01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        ooeVar.q1 = -f2;
                    }
                }
                t01 t01Var2 = ooeVar.Y0;
                if (t01Var2 != null) {
                    t01Var2.setProgress(ooeVar.q1);
                }
                yle.u1(true);
                ooeVar.l1(2, false);
                return;
            default:
                wle wleVar3 = ooeVar.w;
                if (wleVar3.j == 4294967296L) {
                    wleVar3.j = 0L;
                    wleVar3.k = 0L;
                    wleVar3.l = 0L;
                    wleVar3.m = 0L;
                    ooeVar.A1(false);
                    yle.s1(false, false);
                }
                ooeVar.x = true;
                yle.u1(true);
                ooeVar.l1(2, false);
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
