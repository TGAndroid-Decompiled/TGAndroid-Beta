package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class n8c implements xz5, jn9, gid, we {
    public final byte a;
    public final y9c b;

    public n8c(y9c y9cVar, byte b) {
        this.a = b;
        this.b = y9cVar;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void d(int i, int i2) {
        y9c y9cVar = this.b;
        if (!y9cVar.J1) {
            return;
        }
        y9cVar.C0.getBackground();
        float f = 1.0f;
        if (y9cVar.G0 != null) {
            f = (y9cVar.C0.getScaleX() - 1.0f) / (y9cVar.D1 - 1.0f);
        }
        y9cVar.C0.setTranslationX(i * f);
        y9cVar.C0.setTranslationY(i2 * f);
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        if (view instanceof dg2) {
            dg2 dg2Var = (dg2) view;
            boolean N2 = dg2Var.N2(f);
            y9c y9cVar = this.b;
            if (N2) {
                if (dg2Var.getMessageObject().a4()) {
                    y9cVar.l1(3, true);
                    return;
                } else {
                    y9cVar.l1(1, true);
                    return;
                }
            }
            y9cVar.l1(2, true);
        }
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        y9c y9cVar = this.b;
        if (!(y9cVar.G1 instanceof qid)) {
            Drawable s = imageReceiver.s();
            if (z && s != null) {
                z8c z8cVar = y9cVar.a;
                cn.q(s);
                z8cVar.k(y9cVar.Y0(s), s, Float.valueOf(y9cVar.q1));
                if (!z2 && y9cVar.K1 && y9cVar.B1 == null) {
                    y9cVar.C0.getImageReceiver().E0 = false;
                    y9cVar.v1();
                    y9cVar.C0.getImageReceiver().E0 = true;
                }
                y9cVar.f1();
            }
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        boolean z;
        byte b = this.a;
        y9c y9cVar = this.b;
        switch (b) {
            case 3:
                y9cVar.x0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                y9cVar.X0(false);
                return;
            case 5:
                b7c b7cVar = y9cVar.w;
                if (b7cVar.j == 4294967296L) {
                    b7cVar.j = 0L;
                    b7cVar.k = 0L;
                    b7cVar.l = 0L;
                    b7cVar.m = 0L;
                    y9cVar.z1(false);
                    d7c.s1(false, false);
                }
                y9cVar.x = true;
                d7c.u1(true);
                y9cVar.l1(2, false);
                return;
            case 6:
                b7c b7cVar2 = y9cVar.w;
                if (d7c.c1() && d7c.I.m0.d != 0) {
                    y6c y6cVar = b7cVar2.y;
                    b7cVar2.j = y6cVar.d;
                    b7cVar2.k = y6cVar.e;
                    b7cVar2.l = y6cVar.f;
                    b7cVar2.m = y6cVar.g;
                    b7cVar2.n = y6cVar.h;
                    String str = y6cVar.c;
                    b7cVar2.o = str;
                    float f = y6cVar.k;
                    b7cVar2.p = f;
                    y9cVar.q1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = y9cVar.Z0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) y9cVar.Z0.get(i2);
                                if (tL_wallPaper.pattern && b7cVar2.o.equals(tL_wallPaper.slug)) {
                                    y9cVar.b1 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        y9cVar.b1 = null;
                    }
                    y9cVar.x = true;
                    thd thdVar = y9cVar.O0[1];
                    if (y9cVar.b1 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    thdVar.a(z, true);
                    y9cVar.z1(false);
                    d7c.s1(false, false);
                }
                Drawable background = y9cVar.C0.getBackground();
                if (background instanceof pu7) {
                    pu7 pu7Var = (pu7) background;
                    pu7Var.v(100, null);
                    boolean o = d7c.I.o();
                    float f2 = y9cVar.q1;
                    if (o) {
                        if (f2 < 0.0f) {
                            y9cVar.C0.getImageReceiver().V(pu7Var.h);
                        }
                        y11 y11Var = y9cVar.Y0;
                        if (y11Var != null) {
                            y11Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        y9cVar.q1 = -f2;
                    }
                }
                y11 y11Var2 = y9cVar.Y0;
                if (y11Var2 != null) {
                    y11Var2.setProgress(y9cVar.q1);
                }
                d7c.u1(true);
                y9cVar.l1(2, false);
                return;
            default:
                b7c b7cVar3 = y9cVar.w;
                if (b7cVar3.j == 4294967296L) {
                    b7cVar3.j = 0L;
                    b7cVar3.k = 0L;
                    b7cVar3.l = 0L;
                    b7cVar3.m = 0L;
                    y9cVar.z1(false);
                    d7c.s1(false, false);
                }
                y9cVar.x = true;
                d7c.u1(true);
                y9cVar.l1(2, false);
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
