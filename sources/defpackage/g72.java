package defpackage;

import org.telegram.tgnet.TLRPC;
public final class g72 implements n52, ed {
    public final byte a;
    public final phc b;

    public g72(phc phcVar, byte b) {
        this.a = b;
        this.b = phcVar;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new sl8(messageMedia));
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        phc phcVar = this.b;
        switch (b) {
            case 1:
                if (phcVar != null) {
                    phcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                phcVar.a(hdVar.g(i, true, true));
                return;
        }
    }
}
