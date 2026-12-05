package defpackage;

import org.telegram.tgnet.TLRPC;
public final class u87 implements bm {
    public final byte a;
    public final Object b;

    public u87(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pl.e3(new kq6((e97) obj, document, (byte) 19));
                return;
            case 1:
                pl.e3(new m59((w59) obj, document));
                return;
            default:
                pl.e3(new pza((xab) obj, document, (byte) 17));
                return;
        }
    }
}
