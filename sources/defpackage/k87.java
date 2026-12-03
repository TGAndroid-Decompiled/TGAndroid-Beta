package defpackage;

import org.telegram.tgnet.TLRPC;
public final class k87 implements bm {
    public final byte a;
    public final Object b;

    public k87(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pl.e3(new nr6((u87) obj, document, (byte) 17));
                return;
            case 1:
                pl.e3(new c49((m49) obj, document));
                return;
            default:
                pl.e3(new p2b((k9b) obj, document, (byte) 6));
                return;
        }
    }
}
