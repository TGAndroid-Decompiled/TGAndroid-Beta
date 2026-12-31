package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class h65 implements RequestDelegate {
    public final byte a;
    public final rjf b;

    public h65(rjf rjfVar, byte b) {
        this.a = b;
        this.b = rjfVar;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        rjf rjfVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new rt2(rjfVar, tLObject, jxbVar, (byte) 1));
                return;
            case 1:
                pm.h3(new rt2(rjfVar, tLObject, jxbVar, (byte) 3));
                return;
            default:
                pm.h3(new rt2(rjfVar, tLObject, jxbVar, (byte) 2));
                return;
        }
    }
}
