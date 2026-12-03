package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class cfa implements fea {
    public final mfa a;

    public cfa(mfa mfaVar) {
        mfaVar.getClass();
        this.a = mfaVar;
    }

    @Override
    public final Object e() {
        return new bfa(this.a.a(null), null, null);
    }

    @Override
    public final void m(Object obj, pec pecVar) {
        byte[] bytes = n06.d.b(bfa.Companion.serializer(), (bfa) obj).getBytes(ml1.a);
        bytes.getClass();
        pecVar.a.write(bytes);
    }

    @Override
    public final Object q(FileInputStream fileInputStream) {
        try {
            n06 n06Var = n06.d;
            String str = new String(t1e.b(fileInputStream), ml1.a);
            jqf jqfVar = n06Var.b;
            return (bfa) n06Var.a(bfa.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
