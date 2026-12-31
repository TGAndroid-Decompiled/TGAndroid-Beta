package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class pn6 implements RequestDelegate {
    public final byte a;
    public final zn6 b;

    public pn6(zn6 zn6Var, byte b) {
        this.a = b;
        this.b = zn6Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        zn6 zn6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new mj6(zn6Var, jxbVar, (byte) 12));
                return;
            default:
                pm.h3(new on6(zn6Var, jxbVar, tLObject, (byte) 1));
                return;
        }
    }
}
