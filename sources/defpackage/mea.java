package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class mea implements pda {
    public final wea a;

    public mea(wea weaVar) {
        weaVar.getClass();
        this.a = weaVar;
    }

    @Override
    public final Object e() {
        return new lea(this.a.a(null), null, null);
    }

    @Override
    public final void k(Object obj, sdc sdcVar) {
        byte[] bytes = sz5.d.b(lea.Companion.serializer(), (lea) obj).getBytes(yk1.a);
        bytes.getClass();
        sdcVar.a.write(bytes);
    }

    @Override
    public final Object o(FileInputStream fileInputStream) {
        try {
            sz5 sz5Var = sz5.d;
            String str = new String(t0e.b(fileInputStream), yk1.a);
            jpf jpfVar = sz5Var.b;
            return (lea) sz5Var.a(lea.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
