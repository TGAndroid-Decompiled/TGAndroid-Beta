package defpackage;

import org.telegram.tgnet.TLRPC;
public final class s72 implements y52, re, vl7 {
    public final byte a;
    public final d8f b;

    public s72(d8f d8fVar, byte b) {
        this.a = b;
        this.b = d8fVar;
    }

    @Override
    public final void a(String str) {
        this.b.a(str);
    }

    @Override
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new sp8(messageMedia));
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        d8f d8fVar = this.b;
        switch (b) {
            case 1:
                if (d8fVar != null) {
                    d8fVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                d8fVar.a(zeVar.h(i, true, true));
                return;
        }
    }
}
