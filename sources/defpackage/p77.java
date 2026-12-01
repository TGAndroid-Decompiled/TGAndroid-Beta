package defpackage;

import org.telegram.tgnet.TLRPC;
public final class p77 implements sl {
    public final byte a;
    public final Object b;

    public p77(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gl.d3(new sq6((z77) obj, document, (byte) 17));
                return;
            case 1:
                gl.d3(new h39((r39) obj, document));
                return;
            default:
                gl.d3(new v1b((n8b) obj, document, (byte) 5));
                return;
        }
    }
}
