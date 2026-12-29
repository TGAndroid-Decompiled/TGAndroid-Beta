package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t72 implements z52, re, an7 {
    public final byte a;
    public final ubf b;

    public t72(ubf ubfVar, byte b) {
        this.a = b;
        this.b = ubfVar;
    }

    @Override
    public final void a(String str) {
        this.b.a(str);
    }

    @Override
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new kr8(messageMedia));
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        ubf ubfVar = this.b;
        switch (b) {
            case 1:
                if (ubfVar != null) {
                    ubfVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                ubfVar.a(zeVar.h(i, true, true));
                return;
        }
    }
}
