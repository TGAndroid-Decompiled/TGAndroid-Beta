package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class uia implements sha {
    public final eja a;

    public uia(eja ejaVar) {
        ejaVar.getClass();
        this.a = ejaVar;
    }

    @Override
    public final Object d() {
        return new tia(this.a.a(null), null, null);
    }

    @Override
    public final void h(Object obj, tic ticVar) {
        byte[] bytes = c36.d.b(tia.Companion.serializer(), (tia) obj).getBytes(wl1.a);
        bytes.getClass();
        ticVar.a.write(bytes);
    }

    @Override
    public final Object l(FileInputStream fileInputStream) {
        try {
            c36 c36Var = c36.d;
            String str = new String(c6e.b(fileInputStream), wl1.a);
            suf sufVar = c36Var.b;
            return (tia) c36Var.a(tia.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
