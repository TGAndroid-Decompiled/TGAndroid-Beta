package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class dsa implements bra {
    public final nsa a;

    public dsa(nsa nsaVar) {
        nsaVar.getClass();
        this.a = nsaVar;
    }

    @Override
    public final Object c() {
        return new csa(this.a.a(null), null, null);
    }

    @Override
    public final void f(Object obj, yce yceVar) {
        byte[] bytes = j96.d.b(csa.Companion.serializer(), (csa) obj).getBytes(kn1.a);
        bytes.getClass();
        yceVar.a.write(bytes);
    }

    @Override
    public final Object g(FileInputStream fileInputStream) {
        try {
            j96 j96Var = j96.d;
            String str = new String(t2g.b(fileInputStream), kn1.a);
            wph wphVar = j96Var.b;
            return (csa) j96Var.a(csa.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
