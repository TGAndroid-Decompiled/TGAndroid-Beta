package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lh7 implements mn {
    public final byte a;
    public final Object b;

    public lh7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                an.h3(new xd7((vh7) obj, document, (byte) 2));
                return;
            case 1:
                an.h3(new hg9((sg9) obj, document));
                return;
            default:
                an.h3(new jbb((zmb) obj, document, (byte) 20));
                return;
        }
    }
}
