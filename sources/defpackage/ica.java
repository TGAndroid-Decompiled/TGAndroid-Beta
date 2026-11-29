package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class ica implements lba {
    public final sca a;

    public ica(sca scaVar) {
        scaVar.getClass();
        this.a = scaVar;
    }

    @Override
    public final Object e() {
        return new hca(this.a.a(null), null, null);
    }

    @Override
    public final void n(Object obj, rbc rbcVar) {
        byte[] bytes = my5.d.b(hca.Companion.serializer(), (hca) obj).getBytes(kl1.a);
        bytes.getClass();
        rbcVar.a.write(bytes);
    }

    @Override
    public final Object p(FileInputStream fileInputStream) {
        try {
            my5 my5Var = my5.d;
            String str = new String(hyd.b(fileInputStream), kl1.a);
            bnf bnfVar = my5Var.b;
            return (hca) my5Var.a(hca.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
