package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class r4b implements RequestDelegate {
    public final byte a;
    public final o5b b;

    public r4b(o5b o5bVar, byte b) {
        this.a = b;
        this.b = o5bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        o5b o5bVar = this.b;
        switch (b) {
            case 0:
                am.f3(new u3b(o5bVar, tLObject, (byte) 1));
                return;
            case 1:
                am.f3(new u3b(o5bVar, tLObject, (byte) 2));
                return;
            case 2:
                am.f3(new u3b(o5bVar, tLObject, (byte) 3));
                return;
            case 3:
                am.f3(new u3b(o5bVar, tLObject, (byte) 4));
                return;
            default:
                am.f3(new u3b(o5bVar, tLObject, (byte) 0));
                return;
        }
    }
}
