package defpackage;

import org.telegram.tgnet.TLRPC;
public final class na7 implements zm {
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
                nm.h3(new d77((xa7) obj, document, (byte) 1));
                return;
            case 1:
                nm.h3(new h79((s79) obj, document));
                return;
            default:
                nm.h3(new r0b((rbb) obj, document, (byte) 17));
                return;
        }
    }
}
