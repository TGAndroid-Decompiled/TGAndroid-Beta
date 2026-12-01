package defpackage;

import org.telegram.tgnet.TLRPC;
public final class g72 implements n52, ed {
    public final byte a;
    public final vhc b;

    public g72(vhc vhcVar, byte b) {
        this.a = b;
        this.b = vhcVar;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new wl8(messageMedia));
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        vhc vhcVar = this.b;
        switch (b) {
            case 1:
                if (vhcVar != null) {
                    vhcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                vhcVar.a(hdVar.g(i, true, true));
                return;
        }
    }
}
