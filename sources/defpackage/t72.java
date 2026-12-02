package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t72 implements a62, md {
    public final byte a;
    public final qic b;

    public t72(qic qicVar, byte b) {
        this.a = b;
        this.b = qicVar;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new mm8(messageMedia));
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        qic qicVar = this.b;
        switch (b) {
            case 1:
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                qicVar.a(pdVar.g(i, true, true));
                return;
        }
    }
}
