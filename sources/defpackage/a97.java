package defpackage;

import org.telegram.tgnet.TLRPC;
public final class a97 implements gm {
    public final byte a;
    public final Object b;

    public a97(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ul.e3(new qq6((k97) obj, document, (byte) 19));
                return;
            case 1:
                ul.e3(new v59((f69) obj, document));
                return;
            default:
                ul.e3(new yza((gbb) obj, document, (byte) 17));
                return;
        }
    }
}
