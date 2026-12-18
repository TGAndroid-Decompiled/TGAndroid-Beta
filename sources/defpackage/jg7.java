package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jg7 implements om {
    public final byte a;
    public final Object b;

    public jg7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cm.f3(new kg7((ug7) obj, document, (byte) 0));
                return;
            case 1:
                cm.f3(new te9((df9) obj, document));
                return;
            default:
                cm.f3(new gab((ilb) obj, document, (byte) 13));
                return;
        }
    }
}
