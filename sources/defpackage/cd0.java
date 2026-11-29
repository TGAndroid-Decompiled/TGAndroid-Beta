package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cd0 implements uu2 {
    public final byte a;
    public final Object b;
    public final Object c;

    public cd0(Object obj, Object obj2, byte b) {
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
                dd0 dd0Var = (dd0) obj3;
                yc0 yc0Var = (yc0) obj2;
                ed0[] ed0VarArr = yc0Var.i;
                ad0 ad0Var = yc0Var.j;
                if (!dd0Var.F) {
                    if (obj instanceof TLRPC.UserFull) {
                        dd0Var.a(yc0.c((TLRPC.User) ad0Var.c, (TLRPC.UserFull) obj, ed0VarArr));
                        return;
                    } else if (obj instanceof TLRPC.ChatFull) {
                        dd0Var.a(yc0.a((TLRPC.Chat) ad0Var.c, (TLRPC.ChatFull) obj, ed0VarArr));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                rfc rfcVar = (rfc) obj2;
                gj0 gj0Var = (gj0) obj;
                if (((gj0) obj3).a == 0) {
                    hm.c3(new jo0(rfcVar, (byte) 0));
                    return;
                }
                return;
            case 2:
                to0 to0Var = (to0) obj2;
                gj0 gj0Var2 = (gj0) obj;
                if (((gj0) obj3).a == 0) {
                    hm.c3(new f00(to0Var, (byte) 17));
                    return;
                }
                return;
            case 3:
                ((wdb) obj3).v0((j98) obj2, (Integer) obj);
                return;
            case 4:
                ax4 ax4Var = (ax4) obj2;
                gj0 gj0Var3 = (gj0) obj;
                int i = ((gj0) obj3).a;
                if (i != 0) {
                    z = false;
                }
                if (!z) {
                    str = dj0.i(i);
                }
                hm.c3(new tt6(ax4Var, z, str, (byte) 24));
                return;
            default:
                wf2 wf2Var = (wf2) obj2;
                gj0 gj0Var4 = (gj0) obj;
                int i2 = ((gj0) obj3).a;
                if (i2 != 0) {
                    z = false;
                }
                if (!z) {
                    str = dj0.i(i2);
                }
                hm.c3(new tt6(wf2Var, z, str, (byte) 25));
                return;
        }
    }
}
