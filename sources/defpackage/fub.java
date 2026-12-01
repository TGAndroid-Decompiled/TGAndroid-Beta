package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class fub implements nq5, fb9, b1d, ed {
    public final byte a;
    public final pvb b;

    public fub(pvb pvbVar, byte b) {
        this.a = b;
        this.b = pvbVar;
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        pvb pvbVar = this.b;
        if (!(pvbVar.D1 instanceof l1d)) {
            Drawable t = imageReceiver.t();
            if (z && t != null) {
                qub qubVar = pvbVar.a;
                gl.q(t);
                qubVar.a(pvbVar.P0(t), t, Float.valueOf(pvbVar.n1));
                if (!z2 && pvbVar.H1 && pvbVar.y1 == null) {
                    pvbVar.z0.getImageReceiver().B0 = false;
                    pvbVar.m1();
                    pvbVar.z0.getImageReceiver().B0 = true;
                }
                pvbVar.W0();
            }
        }
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        if (view instanceof yc2) {
            yc2 yc2Var = (yc2) view;
            boolean E2 = yc2Var.E2(f);
            pvb pvbVar = this.b;
            if (E2) {
                if (yc2Var.getMessageObject().O3()) {
                    pvbVar.c1(3, true);
                    return;
                } else {
                    pvbVar.c1(1, true);
                    return;
                }
            }
            pvbVar.c1(2, true);
        }
    }

    @Override
    public final void i(int i, int i2) {
        pvb pvbVar = this.b;
        if (!pvbVar.G1) {
            return;
        }
        pvbVar.z0.getBackground();
        float f = 1.0f;
        if (pvbVar.D0 != null) {
            f = (pvbVar.z0.getScaleX() - 1.0f) / (pvbVar.A1 - 1.0f);
        }
        pvbVar.z0.setTranslationX(i * f);
        pvbVar.z0.setTranslationY(i2 * f);
    }

    @Override
    public final void r(hd hdVar, int i) {
        boolean z;
        byte b = this.a;
        pvb pvbVar = this.b;
        switch (b) {
            case 3:
                pvbVar.u0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                pvbVar.O0(false);
                return;
            case 5:
                xsb xsbVar = pvbVar.w;
                if (xsbVar.j == 4294967296L) {
                    xsbVar.j = 0L;
                    xsbVar.k = 0L;
                    xsbVar.l = 0L;
                    xsbVar.m = 0L;
                    pvbVar.q1(false);
                    zsb.r1(false, false);
                }
                pvbVar.x = true;
                zsb.t1(true);
                pvbVar.c1(2, false);
                return;
            case 6:
                xsb xsbVar2 = pvbVar.w;
                if (zsb.a1() && zsb.I.j0.d != 0) {
                    usb usbVar = xsbVar2.y;
                    xsbVar2.j = usbVar.d;
                    xsbVar2.k = usbVar.e;
                    xsbVar2.l = usbVar.f;
                    xsbVar2.m = usbVar.g;
                    xsbVar2.n = usbVar.h;
                    String str = usbVar.c;
                    xsbVar2.o = str;
                    float f = usbVar.k;
                    xsbVar2.p = f;
                    pvbVar.n1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = pvbVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) pvbVar.W0.get(i2);
                                if (tL_wallPaper.pattern && xsbVar2.o.equals(tL_wallPaper.slug)) {
                                    pvbVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        pvbVar.Y0 = null;
                    }
                    pvbVar.x = true;
                    s0d s0dVar = pvbVar.L0[1];
                    if (pvbVar.Y0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    s0dVar.a(z, true);
                    pvbVar.q1(false);
                    zsb.r1(false, false);
                }
                Drawable background = pvbVar.z0.getBackground();
                if (background instanceof sk7) {
                    sk7 sk7Var = (sk7) background;
                    sk7Var.r(100, null);
                    boolean o = zsb.I.o();
                    float f2 = pvbVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            pvbVar.z0.getImageReceiver().W(sk7Var.k);
                        }
                        nz0 nz0Var = pvbVar.V0;
                        if (nz0Var != null) {
                            nz0Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        pvbVar.n1 = -f2;
                    }
                }
                nz0 nz0Var2 = pvbVar.V0;
                if (nz0Var2 != null) {
                    nz0Var2.setProgress(pvbVar.n1);
                }
                zsb.t1(true);
                pvbVar.c1(2, false);
                return;
            default:
                xsb xsbVar3 = pvbVar.w;
                if (xsbVar3.j == 4294967296L) {
                    xsbVar3.j = 0L;
                    xsbVar3.k = 0L;
                    xsbVar3.l = 0L;
                    xsbVar3.m = 0L;
                    pvbVar.q1(false);
                    zsb.r1(false, false);
                }
                pvbVar.x = true;
                zsb.t1(true);
                pvbVar.c1(2, false);
                return;
        }
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
