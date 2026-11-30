package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m62 implements w42, fd {
    public final byte a;
    public final ngc b;

    public m62(ngc ngcVar, byte b) {
        this.a = b;
        this.b = ngcVar;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new rk8(messageMedia));
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        ngc ngcVar = this.b;
        switch (b) {
            case 1:
                if (ngcVar != null) {
                    ngcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                ngcVar.a(idVar.g(i, true, true));
                return;
        }
    }
}
