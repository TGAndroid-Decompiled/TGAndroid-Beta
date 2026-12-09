package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kd0 implements vv2 {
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
                glc glcVar = (glc) obj2;
                pj0 pj0Var = (pj0) obj;
                if (((pj0) obj3).a == 0) {
                    bm.f3(new ro0(glcVar, (byte) 0));
                    return;
                }
                return;
            case 2:
                bp0 bp0Var = (bp0) obj2;
                pj0 pj0Var2 = (pj0) obj;
                if (((pj0) obj3).a == 0) {
                    bm.f3(new bz(bp0Var, (byte) 19));
                    return;
                }
                return;
            case 3:
                ((kjb) obj3).p0((ue8) obj2, (Integer) obj);
                return;
            case 4:
                kz4 kz4Var = (kz4) obj2;
                pj0 pj0Var3 = (pj0) obj;
                int i = ((pj0) obj3).a;
                if (i != 0) {
                    z = false;
                }
                if (!z) {
                    str = lj0.i(i);
                }
                bm.f3(new ox6(kz4Var, z, str, (byte) 27));
                return;
            default:
                pg2 pg2Var = (pg2) obj2;
                pj0 pj0Var4 = (pj0) obj;
                int i2 = ((pj0) obj3).a;
                if (i2 != 0) {
                    z = false;
                }
                if (!z) {
                    str = lj0.i(i2);
                }
                bm.f3(new ox6(pg2Var, z, str, (byte) 28));
                return;
        }
    }
}
