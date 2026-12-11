package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kd0 implements tv2 {
    public final byte a;
    public final Object b;
    public final Object c;

    public kd0(Object obj, Object obj2, byte b) {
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
                ld0 ld0Var = (ld0) obj3;
                gd0 gd0Var = (gd0) obj2;
                md0[] md0VarArr = gd0Var.i;
                id0 id0Var = gd0Var.j;
                if (!ld0Var.F) {
                    if (obj instanceof TLRPC.UserFull) {
                        ld0Var.a(gd0.c((TLRPC.User) id0Var.c, (TLRPC.UserFull) obj, md0VarArr));
                        return;
                    } else if (obj instanceof TLRPC.ChatFull) {
                        ld0Var.a(gd0.a((TLRPC.Chat) id0Var.c, (TLRPC.ChatFull) obj, md0VarArr));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                xkc xkcVar = (xkc) obj2;
                qj0 qj0Var = (qj0) obj;
                if (((qj0) obj3).a == 0) {
                    am.f3(new so0(xkcVar, (byte) 0));
                    return;
                }
                return;
            case 2:
                cp0 cp0Var = (cp0) obj2;
                qj0 qj0Var2 = (qj0) obj;
                if (((qj0) obj3).a == 0) {
                    am.f3(new tz(cp0Var, (byte) 18));
                    return;
                }
                return;
            case 3:
                ((fjb) obj3).p0((le8) obj2, (Integer) obj);
                return;
            case 4:
                iz4 iz4Var = (iz4) obj2;
                qj0 qj0Var3 = (qj0) obj;
                int i = ((qj0) obj3).a;
                if (i != 0) {
                    z = false;
                }
                if (!z) {
                    str = mj0.i(i);
                }
                am.f3(new jx6(iz4Var, z, str, (byte) 26));
                return;
            default:
                og2 og2Var = (og2) obj2;
                qj0 qj0Var4 = (qj0) obj;
                int i2 = ((qj0) obj3).a;
                if (i2 != 0) {
                    z = false;
                }
                if (!z) {
                    str = mj0.i(i2);
                }
                am.f3(new jx6(og2Var, z, str, (byte) 27));
                return;
        }
    }
}
