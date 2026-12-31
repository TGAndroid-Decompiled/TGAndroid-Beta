package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class oza implements RequestDelegate {
    public final byte a;
    public final l0b b;

    public oza(l0b l0bVar, byte b) {
        this.a = b;
        this.b = l0bVar;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        l0b l0bVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new qza(l0bVar, tLObject, (byte) 0));
                return;
            case 1:
                pm.h3(new qza(l0bVar, tLObject, (byte) 1));
                return;
            case 2:
                pm.h3(new qza(l0bVar, tLObject, (byte) 2));
                return;
            case 3:
                pm.h3(new qza(l0bVar, tLObject, (byte) 3));
                return;
            default:
                pm.h3(new qza(l0bVar, tLObject, (byte) 5));
                return;
        }
    }
}
