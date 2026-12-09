package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fa7 implements nm {
    public final byte a;
    public final Object b;

    public fa7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.f3(new qn6((pa7) obj, document, (byte) 22));
                return;
            case 1:
                bm.f3(new c79((m79) obj, document));
                return;
            default:
                bm.f3(new fqa((bcb) obj, document, (byte) 27));
                return;
        }
    }
}
