package defpackage;

import org.telegram.tgnet.TLRPC;
public final class a1f implements qcb {
    public final g1f a;

    public a1f(g1f g1fVar) {
        this.a = g1fVar;
    }

    @Override
    public final boolean b() {
        return this.a.b.a();
    }

    @Override
    public final void d(TLRPC.Document document, String str, Object obj, sa7 sa7Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }

    @Override
    public final boolean e() {
        return this.a.b.c();
    }
}
