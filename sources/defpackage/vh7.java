package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vh7 implements on {
    public final byte a;
    public final Object b;

    public vh7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cn.g3(new fe7((fi7) obj, document, (byte) 2));
                return;
            case 1:
                cn.g3(new mg9((xg9) obj, document));
                return;
            default:
                cn.g3(new abb((gnb) obj, document, (byte) 22));
                return;
        }
    }
}
