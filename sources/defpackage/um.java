package defpackage;

import org.telegram.tgnet.TLRPC;
public final class um implements bn {
    public final byte a;
    public final en b;

    public um(en enVar, byte b) {
        this.a = b;
        this.b = enVar;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        en enVar = this.b;
        switch (b) {
            case 0:
                enVar.e = document;
                enVar.i(false);
                return;
            default:
                enVar.e = document;
                enVar.i(false);
                return;
        }
    }
}
