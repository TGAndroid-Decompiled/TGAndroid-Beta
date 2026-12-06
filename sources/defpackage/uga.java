package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class uga implements xfa {
    public final eha a;

    public uga(eha ehaVar) {
        ehaVar.getClass();
        this.a = ehaVar;
    }

    @Override
    public final Object d() {
        return new tga(this.a.a(null), null, null);
    }

    @Override
    public final void l(Object obj, lgc lgcVar) {
        byte[] bytes = b16.d.b(tga.Companion.serializer(), (tga) obj).getBytes(rl1.a);
        bytes.getClass();
        lgcVar.a.write(bytes);
    }

    @Override
    public final Object p(FileInputStream fileInputStream) {
        try {
            b16 b16Var = b16.d;
            String str = new String(o3e.b(fileInputStream), rl1.a);
            esf esfVar = b16Var.b;
            return (tga) b16Var.a(tga.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
