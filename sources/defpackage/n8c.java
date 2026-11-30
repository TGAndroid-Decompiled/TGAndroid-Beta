package defpackage;

import org.telegram.tgnet.TLRPC;
public final class n8c implements f7b {
    public final t8c a;

    public n8c(t8c t8cVar) {
        this.a = t8cVar;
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
    public final void e(TLRPC.Document document, String str, Object obj, u57 u57Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }
}
