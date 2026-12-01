package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class nea implements qda {
    public final xea a;

    public nea(xea xeaVar) {
        xeaVar.getClass();
        this.a = xeaVar;
    }

    @Override
    public final Object e() {
        return new mea(this.a.a(null), null, null);
    }

    @Override
    public final void k(Object obj, udc udcVar) {
        byte[] bytes = rz5.d.b(mea.Companion.serializer(), (mea) obj).getBytes(yk1.a);
        bytes.getClass();
        udcVar.a.write(bytes);
    }

    @Override
    public final Object o(FileInputStream fileInputStream) {
        try {
            rz5 rz5Var = rz5.d;
            String str = new String(u0e.b(fileInputStream), yk1.a);
            kpf kpfVar = rz5Var.b;
            return (mea) rz5Var.a(mea.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
