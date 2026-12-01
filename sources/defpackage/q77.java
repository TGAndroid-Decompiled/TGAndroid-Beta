package defpackage;

import org.telegram.tgnet.TLRPC;
public final class q77 implements sl {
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
                gl.d3(new tq6((a87) obj, document, (byte) 17));
                return;
            case 1:
                gl.d3(new k39((u39) obj, document));
                return;
            default:
                gl.d3(new y1b((q8b) obj, document, (byte) 5));
                return;
        }
    }
}
