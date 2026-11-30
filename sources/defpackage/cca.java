package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class cca implements fba {
    public final mca a;

    public cca(mca mcaVar) {
        mcaVar.getClass();
        this.a = mcaVar;
    }

    @Override
    public final Object e() {
        return new bca(this.a.a(null), null, null);
    }

    @Override
    public final void n(Object obj, gbc gbcVar) {
        byte[] bytes = rx5.d.b(bca.Companion.serializer(), (bca) obj).getBytes(mk1.a);
        bytes.getClass();
        gbcVar.a.write(bytes);
    }

    @Override
    public final Object q(FileInputStream fileInputStream) {
        try {
            rx5 rx5Var = rx5.d;
            String str = new String(pxd.b(fileInputStream), mk1.a);
            pmf pmfVar = rx5Var.b;
            return (bca) rx5Var.a(bca.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
