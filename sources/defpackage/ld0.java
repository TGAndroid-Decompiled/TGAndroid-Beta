package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ld0 implements dw2 {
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
                cqc cqcVar = (cqc) obj2;
                pj0 pj0Var = (pj0) obj;
                if (((pj0) obj3).a == 0) {
                    bm.g3(new qo0(cqcVar, (byte) 0));
                    return;
                }
                return;
            case 2:
                ap0 ap0Var = (ap0) obj2;
                pj0 pj0Var2 = (pj0) obj;
                if (((pj0) obj3).a == 0) {
                    bm.g3(new vz(ap0Var, (byte) 18));
                    return;
                }
                return;
            case 3:
                ((bnb) obj3).p0((hh8) obj2, (Integer) obj);
                return;
            case 4:
                f05 f05Var = (f05) obj2;
                pj0 pj0Var3 = (pj0) obj;
                int i = ((pj0) obj3).a;
                if (i != 0) {
                    z = false;
                }
                if (!z) {
                    str = mj0.i(i);
                }
                bm.g3(new kz6(f05Var, z, str, (byte) 27));
                return;
            default:
                xg2 xg2Var = (xg2) obj2;
                pj0 pj0Var4 = (pj0) obj;
                int i2 = ((pj0) obj3).a;
                if (i2 != 0) {
                    z = false;
                }
                if (!z) {
                    str = mj0.i(i2);
                }
                bm.g3(new kz6(xg2Var, z, str, (byte) 28));
                return;
        }
    }
}
