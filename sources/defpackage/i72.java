package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i72 implements s52, fe {
    public final byte a;
    public final rfc b;

    public i72(rfc rfcVar, byte b) {
        this.a = b;
        this.b = rfcVar;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new sj8(messageMedia));
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        rfc rfcVar = this.b;
        switch (b) {
            case 1:
                if (rfcVar != null) {
                    rfcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                rfcVar.a(ieVar.g(i, true, true));
                return;
        }
    }
}
