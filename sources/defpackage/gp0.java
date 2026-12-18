package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gp0 implements RequestDelegate {
    public final byte a;
    public final yvc b;
    public final yvc c;

    public gp0(yvc yvcVar, yvc yvcVar2, byte b) {
        this.a = b;
        this.b = yvcVar;
        this.c = yvcVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cm.f3(new e47(tL_error, this.b, this.c));
                return;
            default:
                cm.f3(new tl7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
