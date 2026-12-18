package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class u7c implements uy5, qm9, ahd, wd {
    public final byte a;
    public final f9c b;

    public u7c(f9c f9cVar, byte b) {
        this.a = b;
        this.b = f9cVar;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final void d(int i, int i2) {
        f9c f9cVar = this.b;
        if (!f9cVar.J1) {
            return;
        }
        f9cVar.C0.getBackground();
        float f = 1.0f;
        if (f9cVar.G0 != null) {
            f = (f9cVar.C0.getScaleX() - 1.0f) / (f9cVar.D1 - 1.0f);
        }
        f9cVar.C0.setTranslationX(i * f);
        f9cVar.C0.setTranslationY(i2 * f);
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        if (view instanceof bf2) {
            bf2 bf2Var = (bf2) view;
            boolean F2 = bf2Var.F2(f);
            f9c f9cVar = this.b;
            if (F2) {
                if (bf2Var.getMessageObject().T3()) {
                    f9cVar.l1(3, true);
                    return;
                } else {
                    f9cVar.l1(1, true);
                    return;
                }
            }
            f9cVar.l1(2, true);
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        boolean z;
        byte b = this.a;
        f9c f9cVar = this.b;
        switch (b) {
            case 3:
                f9cVar.x0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                f9cVar.X0(false);
                return;
            case 5:
                h6c h6cVar = f9cVar.w;
                if (h6cVar.j == 4294967296L) {
                    h6cVar.j = 0L;
                    h6cVar.k = 0L;
                    h6cVar.l = 0L;
                    h6cVar.m = 0L;
                    f9cVar.z1(false);
                    j6c.r1(false, false);
                }
                f9cVar.x = true;
                j6c.t1(true);
                f9cVar.l1(2, false);
                return;
            case 6:
                h6c h6cVar2 = f9cVar.w;
                if (j6c.b1() && j6c.I.m0.d != 0) {
                    e6c e6cVar = h6cVar2.y;
                    h6cVar2.j = e6cVar.d;
                    h6cVar2.k = e6cVar.e;
                    h6cVar2.l = e6cVar.f;
                    h6cVar2.m = e6cVar.g;
                    h6cVar2.n = e6cVar.h;
                    String str = e6cVar.c;
                    h6cVar2.o = str;
                    float f = e6cVar.k;
                    h6cVar2.p = f;
                    f9cVar.q1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = f9cVar.Z0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) f9cVar.Z0.get(i2);
                                if (tL_wallPaper.pattern && h6cVar2.o.equals(tL_wallPaper.slug)) {
                                    f9cVar.b1 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        f9cVar.b1 = null;
                    }
                    f9cVar.x = true;
                    ogd ogdVar = f9cVar.O0[1];
                    if (f9cVar.b1 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ogdVar.a(z, true);
                    f9cVar.z1(false);
                    j6c.r1(false, false);
                }
                Drawable background = f9cVar.C0.getBackground();
                if (background instanceof rt7) {
                    rt7 rt7Var = (rt7) background;
                    rt7Var.v(100, null);
                    boolean o = j6c.I.o();
                    float f2 = f9cVar.q1;
                    if (o) {
                        if (f2 < 0.0f) {
                            f9cVar.C0.getImageReceiver().V(rt7Var.h);
                        }
                        a11 a11Var = f9cVar.Y0;
                        if (a11Var != null) {
                            a11Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        f9cVar.q1 = -f2;
                    }
                }
                a11 a11Var2 = f9cVar.Y0;
                if (a11Var2 != null) {
                    a11Var2.setProgress(f9cVar.q1);
                }
                j6c.t1(true);
                f9cVar.l1(2, false);
                return;
            default:
                h6c h6cVar3 = f9cVar.w;
                if (h6cVar3.j == 4294967296L) {
                    h6cVar3.j = 0L;
                    h6cVar3.k = 0L;
                    h6cVar3.l = 0L;
                    h6cVar3.m = 0L;
                    f9cVar.z1(false);
                    j6c.r1(false, false);
                }
                f9cVar.x = true;
                j6c.t1(true);
                f9cVar.l1(2, false);
                return;
        }
    }

    @Override
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        f9c f9cVar = this.b;
        if (!(f9cVar.G1 instanceof lhd)) {
            Drawable s = imageReceiver.s();
            if (z && s != null) {
                g8c g8cVar = f9cVar.a;
                cm.q(s);
                g8cVar.l(f9cVar.Y0(s), s, Float.valueOf(f9cVar.q1));
                if (!z2 && f9cVar.K1 && f9cVar.B1 == null) {
                    f9cVar.C0.getImageReceiver().E0 = false;
                    f9cVar.v1();
                    f9cVar.C0.getImageReceiver().E0 = true;
                }
                f9cVar.f1();
            }
        }
    }

    @Override
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override
    public final void E(int i, Drawable drawable) {
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
