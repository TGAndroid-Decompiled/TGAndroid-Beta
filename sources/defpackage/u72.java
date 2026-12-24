package defpackage;

import org.telegram.tgnet.TLRPC;
public final class u72 implements a62, vd, cn7 {
    public final byte a;
    public final cqc b;

    public u72(cqc cqcVar, byte b) {
        this.a = b;
        this.b = cqcVar;
    }

    @Override
    public final void a(String str) {
        this.b.a(str);
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new tr8(messageMedia));
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        cqc cqcVar = this.b;
        switch (b) {
            case 1:
                if (cqcVar != null) {
                    cqcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                cqcVar.a(deVar.h(i, true, true));
                return;
        }
    }
}
