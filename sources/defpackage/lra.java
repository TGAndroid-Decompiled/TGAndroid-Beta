package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class lra implements jqa {
    public final vra a;

    public lra(vra vraVar) {
        vraVar.getClass();
        this.a = vraVar;
    }

    @Override
    public final Object c() {
        return new kra(this.a.a(null), null, null);
    }

    @Override
    public final void e(Object obj, lsc lscVar) {
        byte[] bytes = o96.d.b(kra.Companion.serializer(), (kra) obj).getBytes(on1.a);
        bytes.getClass();
        lscVar.a.write(bytes);
    }

    @Override
    public final Object l(FileInputStream fileInputStream) {
        try {
            o96 o96Var = o96.d;
            String str = new String(eie.b(fileInputStream), on1.a);
            h5g h5gVar = o96Var.b;
            return (kra) o96Var.a(kra.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
