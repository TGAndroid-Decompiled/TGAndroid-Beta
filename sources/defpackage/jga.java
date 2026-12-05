package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class jga implements mfa {
    public final tga a;

    public jga(tga tgaVar) {
        tgaVar.getClass();
        this.a = tgaVar;
    }

    @Override
    public final Object e() {
        return new iga(this.a.a(null), null, null);
    }

    @Override
    public final void m(Object obj, egc egcVar) {
        byte[] bytes = w06.d.b(iga.Companion.serializer(), (iga) obj).getBytes(ll1.a);
        bytes.getClass();
        egcVar.a.write(bytes);
    }

    @Override
    public final Object q(FileInputStream fileInputStream) {
        try {
            w06 w06Var = w06.d;
            String str = new String(j3e.b(fileInputStream), ll1.a);
            yrf yrfVar = w06Var.b;
            return (iga) w06Var.a(iga.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
