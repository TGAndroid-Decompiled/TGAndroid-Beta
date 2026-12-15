package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ozb implements yt5, tf9, q6d, vd {
    public final byte a;
    public final y0c b;

    public ozb(y0c y0cVar, byte b) {
        this.a = b;
        this.b = y0cVar;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            boolean E2 = yd2Var.E2(f);
            y0c y0cVar = this.b;
            if (E2) {
                if (yd2Var.getMessageObject().Q3()) {
                    y0cVar.e1(3, true);
                    return;
                } else {
                    y0cVar.e1(1, true);
                    return;
                }
            }
            y0cVar.e1(2, true);
        }
    }

    @Override
    public final void i(int i, int i2) {
        y0c y0cVar = this.b;
        if (!y0cVar.G1) {
            return;
        }
        y0cVar.z0.getBackground();
        float f = 1.0f;
        if (y0cVar.D0 != null) {
            f = (y0cVar.z0.getScaleX() - 1.0f) / (y0cVar.A1 - 1.0f);
        }
        y0cVar.z0.setTranslationX(i * f);
        y0cVar.z0.setTranslationY(i2 * f);
    }

    @Override
    public final void o(de deVar, int i) {
        boolean z;
        byte b = this.a;
        y0c y0cVar = this.b;
        switch (b) {
            case 3:
                y0cVar.u0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                y0cVar.Q0(false);
                return;
            case 5:
                cyb cybVar = y0cVar.w;
                if (cybVar.j == 4294967296L) {
                    cybVar.j = 0L;
                    cybVar.k = 0L;
                    cybVar.l = 0L;
                    cybVar.m = 0L;
                    y0cVar.s1(false);
                    eyb.r1(false, false);
                }
                y0cVar.x = true;
                eyb.t1(true);
                y0cVar.e1(2, false);
                return;
            case 6:
                cyb cybVar2 = y0cVar.w;
                if (eyb.b1() && eyb.I.j0.d != 0) {
                    zxb zxbVar = cybVar2.y;
                    cybVar2.j = zxbVar.d;
                    cybVar2.k = zxbVar.e;
                    cybVar2.l = zxbVar.f;
                    cybVar2.m = zxbVar.g;
                    cybVar2.n = zxbVar.h;
                    String str = zxbVar.c;
                    cybVar2.o = str;
                    float f = zxbVar.k;
                    cybVar2.p = f;
                    y0cVar.n1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = y0cVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) y0cVar.W0.get(i2);
                                if (tL_wallPaper.pattern && cybVar2.o.equals(tL_wallPaper.slug)) {
                                    y0cVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        y0cVar.Y0 = null;
                    }
                    y0cVar.x = true;
                    e6d e6dVar = y0cVar.L0[1];
                    if (y0cVar.Y0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    e6dVar.a(z, true);
                    y0cVar.s1(false);
                    eyb.r1(false, false);
                }
                Drawable background = y0cVar.z0.getBackground();
                if (background instanceof yn7) {
                    yn7 yn7Var = (yn7) background;
                    yn7Var.v(100, null);
                    boolean o = eyb.I.o();
                    float f2 = y0cVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            y0cVar.z0.getImageReceiver().W(yn7Var.h);
                        }
                        k01 k01Var = y0cVar.V0;
                        if (k01Var != null) {
                            k01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        y0cVar.n1 = -f2;
                    }
                }
                k01 k01Var2 = y0cVar.V0;
                if (k01Var2 != null) {
                    k01Var2.setProgress(y0cVar.n1);
                }
                eyb.t1(true);
                y0cVar.e1(2, false);
                return;
            default:
                cyb cybVar3 = y0cVar.w;
                if (cybVar3.j == 4294967296L) {
                    cybVar3.j = 0L;
                    cybVar3.k = 0L;
                    cybVar3.l = 0L;
                    cybVar3.m = 0L;
                    y0cVar.s1(false);
                    eyb.r1(false, false);
                }
                y0cVar.x = true;
                eyb.t1(true);
                y0cVar.e1(2, false);
                return;
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        y0c y0cVar = this.b;
        if (!(y0cVar.D1 instanceof b7d)) {
            Drawable t = imageReceiver.t();
            if (z && t != null) {
                a0c a0cVar = y0cVar.a;
                bm.q(t);
                a0cVar.l(y0cVar.R0(t), t, Float.valueOf(y0cVar.n1));
                if (!z2 && y0cVar.H1 && y0cVar.y1 == null) {
                    y0cVar.z0.getImageReceiver().B0 = false;
                    y0cVar.o1();
                    y0cVar.z0.getImageReceiver().B0 = true;
                }
                y0cVar.Y0();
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
