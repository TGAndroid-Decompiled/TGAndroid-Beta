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
        byte[] bytes = m06.d.b(bfa.Companion.serializer(), (bfa) obj).getBytes(ll1.a);
        bytes.getClass();
        pecVar.a.write(bytes);
    }

    @Override
    public final Object q(FileInputStream fileInputStream) {
        try {
            m06 m06Var = m06.d;
            String str = new String(u1e.b(fileInputStream), ll1.a);
            kqf kqfVar = m06Var.b;
            return (bfa) m06Var.a(bfa.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
