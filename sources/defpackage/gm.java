package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gm implements nm {
    public final byte a;
    public final qm b;

    public gm(qm qmVar, byte b) {
        this.a = b;
        this.b = qmVar;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        qm qmVar = this.b;
        switch (b) {
            case 0:
                qmVar.e = document;
                qmVar.i(false);
                return;
            default:
                qmVar.e = document;
                qmVar.i(false);
                return;
        }
    }
}
