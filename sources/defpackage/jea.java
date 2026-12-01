package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class jea implements mda {
    public final tea a;

    public jea(tea teaVar) {
        teaVar.getClass();
        this.a = teaVar;
    }

    @Override
    public final Object e() {
        return new iea(this.a.a(null), null, null);
    }

    @Override
    public final void k(Object obj, pdc pdcVar) {
        byte[] bytes = rz5.d.b(iea.Companion.serializer(), (iea) obj).getBytes(yk1.a);
        bytes.getClass();
        pdcVar.a.write(bytes);
    }

    @Override
    public final Object o(FileInputStream fileInputStream) {
        try {
            rz5 rz5Var = rz5.d;
            String str = new String(q0e.b(fileInputStream), yk1.a);
            gpf gpfVar = rz5Var.b;
            return (iea) rz5Var.a(iea.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
