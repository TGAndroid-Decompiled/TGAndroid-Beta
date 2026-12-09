package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class pha implements sga {
    public final zha a;

    public pha(zha zhaVar) {
        zhaVar.getClass();
        this.a = zhaVar;
    }

    @Override
    public final Object d() {
        return new oha(this.a.a(null), null, null);
    }

    @Override
    public final void n(Object obj, fhc fhcVar) {
        byte[] bytes = g26.d.b(oha.Companion.serializer(), (oha) obj).getBytes(wl1.a);
        bytes.getClass();
        fhcVar.a.write(bytes);
    }

    @Override
    public final Object p(FileInputStream fileInputStream) {
        try {
            g26 g26Var = g26.d;
            String str = new String(h4e.b(fileInputStream), wl1.a);
            xsf xsfVar = g26Var.b;
            return (oha) g26Var.a(oha.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
