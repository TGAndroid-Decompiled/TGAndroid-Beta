package defpackage;

import org.telegram.tgnet.TLRPC;
public final class u9c implements m8b {
    public final aac a;

    public u9c(aac aacVar) {
        this.a = aacVar;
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
    public final void e(TLRPC.Document document, String str, Object obj, w67 w67Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }
}
