package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ra7 implements nm {
    public final byte a;
    public final Object b;

    public ra7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.f3(new oo6((bb7) obj, document, (byte) 21));
                return;
            case 1:
                bm.f3(new x79((h89) obj, document));
                return;
            default:
                bm.f3(new bra((odb) obj, document, (byte) 28));
                return;
        }
    }
}
