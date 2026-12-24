package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class lsa implements jra {
    public final vsa a;

    public lsa(vsa vsaVar) {
        vsaVar.getClass();
        this.a = vsaVar;
    }

    @Override
    public final Object c() {
        return new ksa(this.a.a(null), null, null);
    }

    @Override
    public final void e(Object obj, utc utcVar) {
        byte[] bytes = r96.d.b(ksa.Companion.serializer(), (ksa) obj).getBytes(qn1.a);
        bytes.getClass();
        utcVar.a.write(bytes);
    }

    @Override
    public final Object l(FileInputStream fileInputStream) {
        try {
            r96 r96Var = r96.d;
            String str = new String(mje.b(fileInputStream), qn1.a);
            q6g q6gVar = r96Var.b;
            return (ksa) r96Var.a(ksa.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
