package defpackage;

import org.telegram.tgnet.TLRPC;
public final class o57 implements sl {
    public final byte a;
    public final Object b;

    public o57(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gl.d3(new ro6((y57) obj, document, (byte) 17));
                return;
            case 1:
                gl.d3(new a19((k19) obj, document));
                return;
            default:
                gl.d3(new h0b((f6b) obj, document, (byte) 4));
                return;
        }
    }
}
