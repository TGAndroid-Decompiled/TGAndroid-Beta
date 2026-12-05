package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ad0 implements lv2 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ad0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = null;
        boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                bd0 bd0Var = (bd0) obj3;
                wc0 wc0Var = (wc0) obj2;
                cd0[] cd0VarArr = wc0Var.i;
                yc0 yc0Var = wc0Var.j;
                if (!bd0Var.F) {
                    if (obj instanceof TLRPC.UserFull) {
                        bd0Var.a(wc0.c((TLRPC.User) yc0Var.c, (TLRPC.UserFull) obj, cd0VarArr));
                        return;
                    } else if (obj instanceof TLRPC.ChatFull) {
                        bd0Var.a(wc0.a((TLRPC.Chat) yc0Var.c, (TLRPC.ChatFull) obj, cd0VarArr));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                fkc fkcVar = (fkc) obj2;
                fj0 fj0Var = (fj0) obj;
                if (((fj0) obj3).a == 0) {
                    pl.e3(new ho0(fkcVar, (byte) 0));
                    return;
                }
                return;
            case 2:
                ro0 ro0Var = (ro0) obj2;
                fj0 fj0Var2 = (fj0) obj;
                if (((fj0) obj3).a == 0) {
                    pl.e3(new f00(ro0Var, (byte) 17));
                    return;
                }
                return;
            case 3:
                ((fib) obj3).x0((id8) obj2, (Integer) obj);
                return;
            case 4:
                az4 az4Var = (az4) obj2;
                fj0 fj0Var3 = (fj0) obj;
                int i = ((fj0) obj3).a;
                if (i != 0) {
                    z = false;
                }
                if (!z) {
                    str = bj0.i(i);
                }
                pl.e3(new dw6(az4Var, z, str, (byte) 25));
                return;
            default:
                gg2 gg2Var = (gg2) obj2;
                fj0 fj0Var4 = (fj0) obj;
                int i2 = ((fj0) obj3).a;
                if (i2 != 0) {
                    z = false;
                }
                if (!z) {
                    str = bj0.i(i2);
                }
                pl.e3(new dw6(gg2Var, z, str, (byte) 26));
                return;
        }
    }
}
