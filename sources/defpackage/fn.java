package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fn implements mn {
    public final byte a;
    public final pn b;

    public fn(pn pnVar, byte b) {
        this.a = b;
        this.b = pnVar;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        pn pnVar = this.b;
        switch (b) {
            case 0:
                pnVar.e = document;
                pnVar.i(false);
                return;
            default:
                pnVar.e = document;
                pnVar.i(false);
                return;
        }
    }
}
