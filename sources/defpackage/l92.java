package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class l92 implements RequestDelegate {
    public final byte a;
    public final u92 b;

    public l92(u92 u92Var, byte b) {
        this.a = b;
        this.b = u92Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        u92 u92Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new qo1(u92Var, jxbVar, tLObject, (byte) 15));
                return;
            case 1:
                pm.h3(new n92(u92Var, (byte) 1));
                return;
            default:
                u92Var.getClass();
                pm.h3(new n92(u92Var, (byte) 3));
                return;
        }
    }
}
