package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i67 implements tm {
    public final byte a;
    public final Object b;

    public i67(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hm.c3(new mp6((s67) obj, document, (byte) 18));
                return;
            case 1:
                hm.c3(new i19((s19) obj, document));
                return;
            default:
                hm.c3(new e5b((m6b) obj, document, (byte) 2));
                return;
        }
    }
}
