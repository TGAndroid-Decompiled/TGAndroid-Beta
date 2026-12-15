package defpackage;

import org.telegram.tgnet.TLRPC;
public final class na7 implements nm {
    public final byte a;
    public final Object b;

    public na7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.f3(new lo6((xa7) obj, document, (byte) 21));
                return;
            case 1:
                bm.f3(new t79((d89) obj, document));
                return;
            default:
                bm.f3(new hra((kdb) obj, document, (byte) 27));
                return;
        }
    }
}
