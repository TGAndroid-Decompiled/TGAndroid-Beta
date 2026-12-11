package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class hha implements kga {
    public final rha a;

    public hha(rha rhaVar) {
        rhaVar.getClass();
        this.a = rhaVar;
    }

    @Override
    public final Object d() {
        return new gha(this.a.a(null), null, null);
    }

    @Override
    public final void o(Object obj, tgc tgcVar) {
        byte[] bytes = e26.d.b(gha.Companion.serializer(), (gha) obj).getBytes(tl1.a);
        bytes.getClass();
        tgcVar.a.write(bytes);
    }

    @Override
    public final Object s(FileInputStream fileInputStream) {
        try {
            e26 e26Var = e26.d;
            String str = new String(a4e.b(fileInputStream), tl1.a);
            psf psfVar = e26Var.b;
            return (gha) e26Var.a(gha.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
