package defpackage;

import android.os.Bundle;
public final class a27 implements n27 {
    public final byte a;
    public final o27 b;

    public a27(o27 o27Var, c89 c89Var) {
        this.a = (byte) 1;
        this.b = o27Var;
    }

    @Override
    public final void a(u07 u07Var) {
        byte b = this.a;
        o27 o27Var = this.b;
        switch (b) {
            case 0:
                o27Var.j.m(u07Var);
                return;
            case 1:
                w17 w17Var = o27Var.j;
                w17Var.t();
                if (w17Var.t.S0() != null) {
                    jqf jqfVar = w17Var.e;
                    w17Var.q(u07Var);
                    jqfVar.getClass();
                    due.c(new tfa(-6));
                    return;
                }
                return;
            case 2:
                w17 w17Var2 = o27Var.j;
                w17Var2.t();
                w17Var2.t.S();
                return;
            case 3:
                w17 w17Var3 = o27Var.j;
                w17Var3.t();
                w17Var3.t.C();
                return;
            case 4:
                w17 w17Var4 = o27Var.j;
                w17Var4.t();
                w17Var4.t.L0();
                return;
            case 5:
                w17 w17Var5 = o27Var.j;
                w17Var5.t();
                w17Var5.t.K0();
                return;
            case 6:
                w17 w17Var6 = o27Var.j;
                w17Var6.getClass();
                yr5 c = due.c(Boolean.TRUE);
                s17 s17Var = new s17(w17Var6, u07Var, true);
                c.b(new qv4(c, s17Var, (byte) 0), new gg2(w17Var6, (byte) 3));
                return;
            case 7:
                w17 w17Var7 = o27Var.j;
                w17Var7.t();
                w17Var7.t.a();
                return;
            case 8:
                w17 w17Var8 = o27Var.j;
                w17Var8.t();
                w17Var8.t.stop();
                return;
            case 9:
                w17 w17Var9 = o27Var.j;
                w17Var9.t();
                ul8 ul8Var = w17Var9.t;
                if (hic.d0(ul8Var, w17Var9.p)) {
                    hic.L(ul8Var);
                    return;
                } else if (ul8Var != null && ul8Var.m0(1)) {
                    ul8Var.b();
                    return;
                } else {
                    return;
                }
            case 10:
                w17 w17Var10 = o27Var.j;
                w17Var10.t();
                w17Var10.t.J0();
                return;
            case 11:
                w17 w17Var11 = o27Var.j;
                w17Var11.t();
                w17Var11.t.d0();
                return;
            default:
                w17 w17Var12 = o27Var.j;
                w17Var12.t();
                ul8 ul8Var2 = w17Var12.t;
                String str = hic.a;
                if (ul8Var2 != null && ul8Var2.m0(1)) {
                    ul8Var2.b();
                    return;
                }
                return;
        }
    }

    public a27(o27 o27Var, byte b) {
        this.a = b;
        this.b = o27Var;
    }

    public a27(o27 o27Var, uea ueaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = o27Var;
    }
}
