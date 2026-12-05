package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t72 implements a62, nd {
    public final byte a;
    public final fkc b;

    public t72(fkc fkcVar, byte b) {
        this.a = b;
        this.b = fkcVar;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new tn8(messageMedia));
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        fkc fkcVar = this.b;
        switch (b) {
            case 1:
                if (fkcVar != null) {
                    fkcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                fkcVar.a(qdVar.g(i, true, true));
                return;
        }
    }
}
