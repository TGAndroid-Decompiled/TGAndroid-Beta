package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i87 implements am {
    public final byte a;
    public final Object b;

    public i87(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ol.d3(new lr6((s87) obj, document, (byte) 17));
                return;
            case 1:
                ol.d3(new b49((l49) obj, document));
                return;
            default:
                ol.d3(new o2b((j9b) obj, document, (byte) 6));
                return;
        }
    }
}
