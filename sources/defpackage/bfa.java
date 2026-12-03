package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class bfa implements eea {
    public final lfa a;

    public bfa(lfa lfaVar) {
        lfaVar.getClass();
        this.a = lfaVar;
    }

    @Override
    public final Object e() {
        return new afa(this.a.a(null), null, null);
    }

    @Override
    public final void m(Object obj, oec oecVar) {
        byte[] bytes = l06.d.b(afa.Companion.serializer(), (afa) obj).getBytes(ll1.a);
        bytes.getClass();
        oecVar.a.write(bytes);
    }

    @Override
    public final Object q(FileInputStream fileInputStream) {
        try {
            l06 l06Var = l06.d;
            String str = new String(t1e.b(fileInputStream), ll1.a);
            jqf jqfVar = l06Var.b;
            return (afa) l06Var.a(afa.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
