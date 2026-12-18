package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hm implements om {
    public final byte a;
    public final rm b;

    public hm(rm rmVar, byte b) {
        this.a = b;
        this.b = rmVar;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        rm rmVar = this.b;
        switch (b) {
            case 0:
                rmVar.e = document;
                rmVar.i(false);
                return;
            default:
                rmVar.e = document;
                rmVar.i(false);
                return;
        }
    }
}
