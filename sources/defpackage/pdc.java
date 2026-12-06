package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pdc implements fcb {
    public final vdc a;

    public pdc(vdc vdcVar) {
        this.a = vdcVar;
    }

    @Override
    public final boolean b() {
        return this.a.b.a();
    }

    @Override
    public final boolean c() {
        return this.a.b.c();
    }

    @Override
    public final void e(TLRPC.Document document, String str, Object obj, g97 g97Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }
}
