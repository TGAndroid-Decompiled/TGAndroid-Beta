package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class mzb implements xt5, sf9, o6d, vd {
    public final byte a;
    public final w0c b;

    public mzb(w0c w0cVar, byte b) {
        this.a = b;
        this.b = w0cVar;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            boolean E2 = yd2Var.E2(f);
            w0c w0cVar = this.b;
            if (E2) {
                if (yd2Var.getMessageObject().Q3()) {
                    w0cVar.e1(3, true);
                    return;
                } else {
                    w0cVar.e1(1, true);
                    return;
                }
            }
            w0cVar.e1(2, true);
        }
    }

    @Override
    public final void i(int i, int i2) {
        w0c w0cVar = this.b;
        if (!w0cVar.G1) {
            return;
        }
        w0cVar.z0.getBackground();
        float f = 1.0f;
        if (w0cVar.D0 != null) {
            f = (w0cVar.z0.getScaleX() - 1.0f) / (w0cVar.A1 - 1.0f);
        }
        w0cVar.z0.setTranslationX(i * f);
        w0cVar.z0.setTranslationY(i2 * f);
    }

    @Override
    public final void o(de deVar, int i) {
        boolean z;
        byte b = this.a;
        w0c w0cVar = this.b;
        switch (b) {
            case 3:
                w0cVar.u0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                w0cVar.Q0(false);
                return;
            case 5:
                ayb aybVar = w0cVar.w;
                if (aybVar.j == 4294967296L) {
                    aybVar.j = 0L;
                    aybVar.k = 0L;
                    aybVar.l = 0L;
                    aybVar.m = 0L;
                    w0cVar.s1(false);
                    cyb.r1(false, false);
                }
                w0cVar.x = true;
                cyb.t1(true);
                w0cVar.e1(2, false);
                return;
            case 6:
                ayb aybVar2 = w0cVar.w;
                if (cyb.b1() && cyb.I.j0.d != 0) {
                    xxb xxbVar = aybVar2.y;
                    aybVar2.j = xxbVar.d;
                    aybVar2.k = xxbVar.e;
                    aybVar2.l = xxbVar.f;
                    aybVar2.m = xxbVar.g;
                    aybVar2.n = xxbVar.h;
                    String str = xxbVar.c;
                    aybVar2.o = str;
                    float f = xxbVar.k;
                    aybVar2.p = f;
                    w0cVar.n1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = w0cVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) w0cVar.W0.get(i2);
                                if (tL_wallPaper.pattern && aybVar2.o.equals(tL_wallPaper.slug)) {
                                    w0cVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        w0cVar.Y0 = null;
                    }
                    w0cVar.x = true;
                    c6d c6dVar = w0cVar.L0[1];
                    if (w0cVar.Y0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c6dVar.a(z, true);
                    w0cVar.s1(false);
                    cyb.r1(false, false);
                }
                Drawable background = w0cVar.z0.getBackground();
                if (background instanceof xn7) {
                    xn7 xn7Var = (xn7) background;
                    xn7Var.v(100, null);
                    boolean o = cyb.I.o();
                    float f2 = w0cVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            w0cVar.z0.getImageReceiver().W(xn7Var.h);
                        }
                        k01 k01Var = w0cVar.V0;
                        if (k01Var != null) {
                            k01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        w0cVar.n1 = -f2;
                    }
                }
                k01 k01Var2 = w0cVar.V0;
                if (k01Var2 != null) {
                    k01Var2.setProgress(w0cVar.n1);
                }
                cyb.t1(true);
                w0cVar.e1(2, false);
                return;
            default:
                ayb aybVar3 = w0cVar.w;
                if (aybVar3.j == 4294967296L) {
                    aybVar3.j = 0L;
                    aybVar3.k = 0L;
                    aybVar3.l = 0L;
                    aybVar3.m = 0L;
                    w0cVar.s1(false);
                    cyb.r1(false, false);
                }
                w0cVar.x = true;
                cyb.t1(true);
                w0cVar.e1(2, false);
                return;
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        w0c w0cVar = this.b;
        if (!(w0cVar.D1 instanceof z6d)) {
            Drawable t = imageReceiver.t();
            if (z && t != null) {
                yzb yzbVar = w0cVar.a;
                bm.q(t);
                yzbVar.l(w0cVar.R0(t), t, Float.valueOf(w0cVar.n1));
                if (!z2 && w0cVar.H1 && w0cVar.y1 == null) {
                    w0cVar.z0.getImageReceiver().B0 = false;
                    w0cVar.o1();
                    w0cVar.z0.getImageReceiver().B0 = true;
                }
                w0cVar.Y0();
            }
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
