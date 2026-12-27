package defpackage;

import org.telegram.tgnet.TLRPC;
public final class s92 implements y72, ve, ys7 {
    public final byte a;
    public final qhe b;

    public s92(qhe qheVar, byte b) {
        this.a = b;
        this.b = qheVar;
    }

    @Override
    public final void a(String str) {
        this.b.a(str);
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new cy8(messageMedia));
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        qhe qheVar = this.b;
        switch (b) {
            case 1:
                if (qheVar != null) {
                    qheVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                qheVar.a(dfVar.h(i, true, true));
                return;
        }
    }
}
