package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ld0 implements fw2 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ld0(Object obj, Object obj2, byte b) {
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
                md0 md0Var = (md0) obj3;
                hd0 hd0Var = (hd0) obj2;
                nd0[] nd0VarArr = hd0Var.i;
                jd0 jd0Var = hd0Var.j;
                if (!md0Var.F) {
                    if (obj instanceof TLRPC.UserFull) {
                        md0Var.a(hd0.c((TLRPC.User) jd0Var.c, (TLRPC.UserFull) obj, nd0VarArr));
                        return;
                    } else if (obj instanceof TLRPC.ChatFull) {
                        md0Var.a(hd0.a((TLRPC.Chat) jd0Var.c, (TLRPC.ChatFull) obj, nd0VarArr));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                cnc cncVar = (cnc) obj2;
                qj0 qj0Var = (qj0) obj;
                if (((qj0) obj3).a == 0) {
                    bm.f3(new so0(cncVar, (byte) 0));
                    return;
                }
                return;
            case 2:
                cp0 cp0Var = (cp0) obj2;
                qj0 qj0Var2 = (qj0) obj;
                if (((qj0) obj3).a == 0) {
                    bm.f3(new uz(cp0Var, (byte) 18));
                    return;
                }
                return;
            case 3:
                ((dlb) obj3).p0((tf8) obj2, (Integer) obj);
                return;
            case 4:
                b05 b05Var = (b05) obj2;
                qj0 qj0Var3 = (qj0) obj;
                int i = ((qj0) obj3).a;
                if (i != 0) {
                    z = false;
                }
                if (!z) {
                    str = mj0.i(i);
                }
                bm.f3(new ky6(b05Var, z, str, (byte) 26));
                return;
            default:
                xg2 xg2Var = (xg2) obj2;
                qj0 qj0Var4 = (qj0) obj;
                int i2 = ((qj0) obj3).a;
                if (i2 != 0) {
                    z = false;
                }
                if (!z) {
                    str = mj0.i(i2);
                }
                bm.f3(new ky6(xg2Var, z, str, (byte) 27));
                return;
        }
    }
}
