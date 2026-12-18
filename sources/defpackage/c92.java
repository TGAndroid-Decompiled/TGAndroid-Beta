package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c92 implements i72, wd, qr7 {
    public final byte a;
    public final yvc b;

    public c92(yvc yvcVar, byte b) {
        this.a = b;
        this.b = yvcVar;
    }

    @Override
    public final void a(String str) {
        this.b.a(str);
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new uw8(messageMedia));
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        yvc yvcVar = this.b;
        switch (b) {
            case 1:
                if (yvcVar != null) {
                    yvcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                yvcVar.a(eeVar.h(i, true, true));
                return;
        }
    }
}
