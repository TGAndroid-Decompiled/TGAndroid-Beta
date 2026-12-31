package defpackage;

import org.telegram.tgnet.TLObject;
public final class kp1 implements Runnable {
    public final byte a;
    public final wu1 b;
    public final int c;
    public final TLObject d;
    public final jxb e;
    public final int f;
    public final z77 h;
    public final x9e n;
    public final iqb r;
    public final int s;
    public final z77 w;

    public kp1(wu1 wu1Var, int i, TLObject tLObject, jxb jxbVar, int i2, z77 z77Var, x9e x9eVar, iqb iqbVar, int i3, z77 z77Var2, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = i;
        this.d = tLObject;
        this.e = jxbVar;
        this.f = i2;
        this.h = z77Var;
        this.n = x9eVar;
        this.r = iqbVar;
        this.s = i3;
        this.w = z77Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                wu1 wu1Var = this.b;
                wu1Var.G6(new kp1(wu1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                return;
            default:
                wu1 wu1Var2 = this.b;
                if (this.c == wu1Var2.vd) {
                    wu1Var2.xd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject != null) {
                        wu1Var2.Cd = (pnd) tLObject;
                    } else if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                        gg7.k5(rf6.M0(2131752381, null), wu1Var2);
                        wu1Var2.yd = 0;
                        wu1Var2.zd = false;
                        wu1Var2.E0.n1();
                        return;
                    }
                    wu1Var2.ab(wu1Var2.Bd, wu1Var2.Cd, this.f, this.h, this.n, this.r, this.s, this.w);
                    return;
                }
                return;
        }
    }
}
