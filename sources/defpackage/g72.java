package defpackage;

import org.telegram.tgnet.TLRPC;
public final class g72 implements n52, ed {
    public final byte a;
    public final shc b;

    public g72(shc shcVar, byte b) {
        this.a = b;
        this.b = shcVar;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new vl8(messageMedia));
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        shc shcVar = this.b;
        switch (b) {
            case 1:
                if (shcVar != null) {
                    shcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                shcVar.a(hdVar.g(i, true, true));
                return;
        }
    }
}
