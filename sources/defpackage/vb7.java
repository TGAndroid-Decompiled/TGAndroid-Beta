package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vb7 implements nm {
    public final byte a;
    public final Object b;

    public vb7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.g3(new xo6((fc7) obj, document, (byte) 23));
                return;
            case 1:
                bm.g3(new u99((ea9) obj, document));
                return;
            default:
                bm.g3(new c7b((lfb) obj, document, (byte) 8));
                return;
        }
    }
}
