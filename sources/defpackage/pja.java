package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class pja implements sia {
    public final zja a;

    public pja(zja zjaVar) {
        zjaVar.getClass();
        this.a = zjaVar;
    }

    @Override
    public final Object f() {
        return new oja(this.a.a(null), null, null);
    }

    @Override
    public final void h(Object obj, i7f i7fVar) {
        byte[] bytes = n36.d.b(oja.Companion.serializer(), (oja) obj).getBytes(am1.a);
        bytes.getClass();
        i7fVar.a.write(bytes);
    }

    @Override
    public final Object n0(FileInputStream fileInputStream) {
        try {
            n36 n36Var = n36.d;
            String str = new String(hxg.b(fileInputStream), am1.a);
            fm5 fm5Var = n36Var.b;
            return (oja) n36Var.a(oja.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
