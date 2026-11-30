package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l62 implements w42, ed {
    public final byte a;
    public final gfc b;

    public l62(gfc gfcVar, byte b) {
        this.a = b;
        this.b = gfcVar;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new ij8(messageMedia));
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        gfc gfcVar = this.b;
        switch (b) {
            case 1:
                if (gfcVar != null) {
                    gfcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                gfcVar.a(hdVar.g(i, true, true));
                return;
        }
    }
}
