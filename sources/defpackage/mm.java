package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mm implements tm {
    public final byte a;
    public final wm b;

    public mm(wm wmVar, byte b) {
        this.a = b;
        this.b = wmVar;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        wm wmVar = this.b;
        switch (b) {
            case 0:
                wmVar.e = document;
                wmVar.i(false);
                return;
            default:
                wmVar.e = document;
                wmVar.i(false);
                return;
        }
    }
}
