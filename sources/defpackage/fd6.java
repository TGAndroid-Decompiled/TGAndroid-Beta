package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class fd6 implements RequestDelegate {
    public final byte a;
    public final id6 b;

    public fd6(id6 id6Var, byte b) {
        this.a = b;
        this.b = id6Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        id6 id6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof g8d) {
                    gg7.w1(id6Var.e).d4((g8d) tLObject, false);
                    return;
                }
                return;
            case 1:
                pm.h3(new vv5(id6Var, tLObject, jxbVar, (byte) 20));
                return;
            case 2:
                int i = id6Var.e;
                if (tLObject instanceof g8d) {
                    g8d g8dVar = (g8d) tLObject;
                    gg7.w1(i).o4(g8dVar.users, false);
                    gg7.w1(i).h4(g8dVar.chats, false);
                    gg7.w1(i).d4(g8dVar, false);
                    return;
                } else if (jxbVar != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(jxbVar.text)) {
                    pm.h3(new gd6(id6Var, (byte) 5));
                    return;
                } else {
                    return;
                }
            default:
                if (tLObject instanceof g8d) {
                    gg7.w1(id6Var.e).d4((g8d) tLObject, false);
                    return;
                }
                return;
        }
    }
}
