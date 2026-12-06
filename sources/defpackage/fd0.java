package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fd0 implements pv2 {
    public final byte a;
    public final Object b;
    public final Object c;

    public fd0(Object obj, Object obj2, byte b) {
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
                gd0 gd0Var = (gd0) obj3;
                bd0 bd0Var = (bd0) obj2;
                hd0[] hd0VarArr = bd0Var.i;
                dd0 dd0Var = bd0Var.j;
                if (!gd0Var.F) {
                    if (obj instanceof TLRPC.UserFull) {
                        gd0Var.a(bd0.c((TLRPC.User) dd0Var.c, (TLRPC.UserFull) obj, hd0VarArr));
                        return;
                    } else if (obj instanceof TLRPC.ChatFull) {
                        gd0Var.a(bd0.a((TLRPC.Chat) dd0Var.c, (TLRPC.ChatFull) obj, hd0VarArr));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                mkc mkcVar = (mkc) obj2;
                kj0 kj0Var = (kj0) obj;
                if (((kj0) obj3).a == 0) {
                    ul.e3(new mo0(mkcVar, (byte) 0));
                    return;
                }
                return;
            case 2:
                wo0 wo0Var = (wo0) obj2;
                kj0 kj0Var2 = (kj0) obj;
                if (((kj0) obj3).a == 0) {
                    ul.e3(new k00(wo0Var, (byte) 17));
                    return;
                }
                return;
            case 3:
                ((oib) obj3).p0((pd8) obj2, (Integer) obj);
                return;
            case 4:
                gz4 gz4Var = (gz4) obj2;
                kj0 kj0Var3 = (kj0) obj;
                int i = ((kj0) obj3).a;
                if (i != 0) {
                    z = false;
                }
                if (!z) {
                    str = gj0.i(i);
                }
                ul.e3(new jw6(gz4Var, z, str, (byte) 26));
                return;
            default:
                lg2 lg2Var = (lg2) obj2;
                kj0 kj0Var4 = (kj0) obj;
                int i2 = ((kj0) obj3).a;
                if (i2 != 0) {
                    z = false;
                }
                if (!z) {
                    str = gj0.i(i2);
                }
                ul.e3(new jw6(lg2Var, z, str, (byte) 27));
                return;
        }
    }
}
