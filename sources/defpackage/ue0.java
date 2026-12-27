package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ue0 implements gy2 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ue0(Object obj, Object obj2, byte b) {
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
                ve0 ve0Var = (ve0) obj3;
                qe0 qe0Var = (qe0) obj2;
                we0[] we0VarArr = qe0Var.i;
                se0 se0Var = qe0Var.j;
                if (!ve0Var.I) {
                    if (obj instanceof TLRPC.UserFull) {
                        ve0Var.a(qe0.c((TLRPC.User) se0Var.c, (TLRPC.UserFull) obj, we0VarArr));
                        return;
                    } else if (obj instanceof TLRPC.ChatFull) {
                        ve0Var.a(qe0.a((TLRPC.Chat) se0Var.c, (TLRPC.ChatFull) obj, we0VarArr));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                qhe qheVar = (qhe) obj2;
                yk0 yk0Var = (yk0) obj;
                if (((yk0) obj3).a == 0) {
                    an.h3(new eq0(qheVar, (byte) 0));
                    return;
                }
                return;
            case 2:
                oq0 oq0Var = (oq0) obj2;
                yk0 yk0Var2 = (yk0) obj;
                if (((yk0) obj3).a == 0) {
                    an.h3(new f00(oq0Var, (byte) 19));
                    return;
                }
                return;
            case 3:
                ((qub) obj3).p0((rn8) obj2, (Integer) obj);
                return;
            case 4:
                b55 b55Var = (b55) obj2;
                yk0 yk0Var3 = (yk0) obj;
                int i = ((yk0) obj3).a;
                if (i != 0) {
                    z = false;
                }
                if (!z) {
                    str = vk0.i(i);
                }
                an.h3(new y47(b55Var, z, str, (byte) 28));
                return;
            default:
                vi2 vi2Var = (vi2) obj2;
                yk0 yk0Var4 = (yk0) obj;
                int i2 = ((yk0) obj3).a;
                if (i2 != 0) {
                    z = false;
                }
                if (!z) {
                    str = vk0.i(i2);
                }
                an.h3(new y47(vi2Var, z, str, (byte) 29));
                return;
        }
    }
}
