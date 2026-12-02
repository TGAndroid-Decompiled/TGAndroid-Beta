package defpackage;

import org.telegram.tgnet.TLRPC;
public final class j87 implements am {
    public final byte a;
    public final Object b;

    public j87(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ol.d3(new mr6((t87) obj, document, (byte) 17));
                return;
            case 1:
                ol.d3(new c49((m49) obj, document));
                return;
            default:
                ol.d3(new p2b((k9b) obj, document, (byte) 6));
                return;
        }
    }
}
