package defpackage;

import org.telegram.tgnet.TLRPC;
public final class q77 implements bn {
    public final byte a;
    public final Object b;

    public q77(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pm.h3(new a27((z77) obj, document, (byte) 4));
                return;
            case 1:
                pm.h3(new s39((d49) obj, document));
                return;
            default:
                pm.h3(new jua((j6b) obj, document, (byte) 22));
                return;
        }
    }
}
