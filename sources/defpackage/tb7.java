package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tb7 implements zm {
    public final byte a;
    public final Object b;

    public tb7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nm.h3(new y57((dc7) obj, document, (byte) 4));
                return;
            case 1:
                nm.h3(new b99((m99) obj, document));
                return;
            default:
                nm.h3(new o1b((kdb) obj, document, (byte) 22));
                return;
        }
    }
}
