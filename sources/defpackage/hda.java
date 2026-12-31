package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class hda implements lca {
    public final rda a;

    public hda(rda rdaVar) {
        rdaVar.getClass();
        this.a = rdaVar;
    }

    @Override
    public final Object g() {
        return new gda(this.a.a(null), null, null);
    }

    @Override
    public final void h(Object obj, nff nffVar) {
        byte[] bytes = c06.d.b(gda.Companion.serializer(), (gda) obj).getBytes(hl1.a);
        bytes.getClass();
        nffVar.a.write(bytes);
    }

    @Override
    public final Object l0(FileInputStream fileInputStream) {
        try {
            c06 c06Var = c06.d;
            String str = new String(n5h.b(fileInputStream), hl1.a);
            ojh ojhVar = c06Var.b;
            return (gda) c06Var.a(gda.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
