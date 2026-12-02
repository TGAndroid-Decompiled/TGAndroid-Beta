package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tl implements am {
    public final byte a;
    public final dm b;

    public tl(dm dmVar, byte b) {
        this.a = b;
        this.b = dmVar;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        dm dmVar = this.b;
        switch (b) {
            case 0:
                dmVar.e = document;
                dmVar.i(false);
                return;
            default:
                dmVar.e = document;
                dmVar.i(false);
                return;
        }
    }
}
