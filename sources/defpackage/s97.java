package defpackage;

import org.telegram.tgnet.TLRPC;
public final class s97 implements mm {
    public final byte a;
    public final Object b;

    public s97(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                am.f3(new jn6((ca7) obj, document, (byte) 22));
                return;
            case 1:
                am.f3(new s69((c79) obj, document));
                return;
            default:
                am.f3(new zpa((xbb) obj, document, (byte) 27));
                return;
        }
    }
}
