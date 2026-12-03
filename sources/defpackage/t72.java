package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t72 implements a62, md {
    public final byte a;
    public final pic b;

    public t72(pic picVar, byte b) {
        this.a = b;
        this.b = picVar;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new lm8(messageMedia));
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        pic picVar = this.b;
        switch (b) {
            case 1:
                if (picVar != null) {
                    picVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                picVar.a(pdVar.g(i, true, true));
                return;
        }
    }
}
