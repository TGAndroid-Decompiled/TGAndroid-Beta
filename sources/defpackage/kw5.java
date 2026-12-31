package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class kw5 implements RequestDelegate {
    public final byte a;
    public final bn3 b;

    public kw5(bn3 bn3Var, byte b) {
        this.a = b;
        this.b = bn3Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        bn3 bn3Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new vv5(bn3Var, jxbVar, tLObject, (byte) 2));
                return;
            default:
                pm.h3(new b85(bn3Var, jxbVar, (byte) 24));
                return;
        }
    }
}
