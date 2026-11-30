package defpackage;

import org.telegram.tgnet.TLRPC;
public final class q67 implements tl {
    public final byte a;
    public final Object b;

    public q67(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hl.d3(new vp6((a77) obj, document, (byte) 18));
                return;
            case 1:
                hl.d3(new h29((r29) obj, document));
                return;
            default:
                hl.d3(new u0b((l7b) obj, document, (byte) 5));
                return;
        }
    }
}
