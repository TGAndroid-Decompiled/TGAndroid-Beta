package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gh7 implements on {
    public final byte a;
    public final Object b;

    public gh7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cn.g3(new td7((qh7) obj, document, (byte) 1));
                return;
            case 1:
                cn.g3(new mf9((xf9) obj, document));
                return;
            default:
                cn.g3(new xab((hmb) obj, document, (byte) 18));
                return;
        }
    }
}
