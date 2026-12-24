package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class v9c implements b06, jo9, pjd, we {
    public final byte a;
    public final hbc b;

    public v9c(hbc hbcVar, byte b) {
        this.a = b;
        this.b = hbcVar;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        if (view instanceof eg2) {
            eg2 eg2Var = (eg2) view;
            boolean N2 = eg2Var.N2(f);
            hbc hbcVar = this.b;
            if (N2) {
                if (eg2Var.getMessageObject().a4()) {
                    hbcVar.l1(3, true);
                    return;
                } else {
                    hbcVar.l1(1, true);
                    return;
                }
            }
            hbcVar.l1(2, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        hbc hbcVar = this.b;
        if (!hbcVar.J1) {
            return;
        }
        hbcVar.C0.getBackground();
        float f = 1.0f;
        if (hbcVar.G0 != null) {
            f = (hbcVar.C0.getScaleX() - 1.0f) / (hbcVar.D1 - 1.0f);
        }
        hbcVar.C0.setTranslationX(i * f);
        hbcVar.C0.setTranslationY(i2 * f);
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        hbc hbcVar = this.b;
        if (!(hbcVar.G1 instanceof zjd)) {
            Drawable s = imageReceiver.s();
            if (z && s != null) {
                iac iacVar = hbcVar.a;
                cn.q(s);
                iacVar.k(hbcVar.Y0(s), s, Float.valueOf(hbcVar.q1));
                if (!z2 && hbcVar.K1 && hbcVar.B1 == null) {
                    hbcVar.C0.getImageReceiver().E0 = false;
                    hbcVar.v1();
                    hbcVar.C0.getImageReceiver().E0 = true;
                }
                hbcVar.f1();
            }
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        boolean z;
        byte b = this.a;
        hbc hbcVar = this.b;
        switch (b) {
            case 3:
                hbcVar.x0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                hbcVar.X0(false);
                return;
            case 5:
                j8c j8cVar = hbcVar.w;
                if (j8cVar.j == 4294967296L) {
                    j8cVar.j = 0L;
                    j8cVar.k = 0L;
                    j8cVar.l = 0L;
                    j8cVar.m = 0L;
                    hbcVar.z1(false);
                    l8c.s1(false, false);
                }
                hbcVar.x = true;
                l8c.u1(true);
                hbcVar.l1(2, false);
                return;
            case 6:
                j8c j8cVar2 = hbcVar.w;
                if (l8c.c1() && l8c.I.m0.d != 0) {
                    g8c g8cVar = j8cVar2.y;
                    j8cVar2.j = g8cVar.d;
                    j8cVar2.k = g8cVar.e;
                    j8cVar2.l = g8cVar.f;
                    j8cVar2.m = g8cVar.g;
                    j8cVar2.n = g8cVar.h;
                    String str = g8cVar.c;
                    j8cVar2.o = str;
                    float f = g8cVar.k;
                    j8cVar2.p = f;
                    hbcVar.q1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = hbcVar.Z0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) hbcVar.Z0.get(i2);
                                if (tL_wallPaper.pattern && j8cVar2.o.equals(tL_wallPaper.slug)) {
                                    hbcVar.b1 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        hbcVar.b1 = null;
                    }
                    hbcVar.x = true;
                    djd djdVar = hbcVar.O0[1];
                    if (hbcVar.b1 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    djdVar.a(z, true);
                    hbcVar.z1(false);
                    l8c.s1(false, false);
                }
                Drawable background = hbcVar.C0.getBackground();
                if (background instanceof dv7) {
                    dv7 dv7Var = (dv7) background;
                    dv7Var.v(100, null);
                    boolean o = l8c.I.o();
                    float f2 = hbcVar.q1;
                    if (o) {
                        if (f2 < 0.0f) {
                            hbcVar.C0.getImageReceiver().V(dv7Var.h);
                        }
                        a21 a21Var = hbcVar.Y0;
                        if (a21Var != null) {
                            a21Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        hbcVar.q1 = -f2;
                    }
                }
                a21 a21Var2 = hbcVar.Y0;
                if (a21Var2 != null) {
                    a21Var2.setProgress(hbcVar.q1);
                }
                l8c.u1(true);
                hbcVar.l1(2, false);
                return;
            default:
                j8c j8cVar3 = hbcVar.w;
                if (j8cVar3.j == 4294967296L) {
                    j8cVar3.j = 0L;
                    j8cVar3.k = 0L;
                    j8cVar3.l = 0L;
                    j8cVar3.m = 0L;
                    hbcVar.z1(false);
                    l8c.s1(false, false);
                }
                hbcVar.x = true;
                l8c.u1(true);
                hbcVar.l1(2, false);
                return;
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
