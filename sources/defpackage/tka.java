package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class tka implements rja {
    public final dla a;

    public tka(dla dlaVar) {
        dlaVar.getClass();
        this.a = dlaVar;
    }

    @Override
    public final Object d() {
        return new ska(this.a.a(null), null, null);
    }

    @Override
    public final void h(Object obj, llc llcVar) {
        byte[] bytes = q36.d.b(ska.Companion.serializer(), (ska) obj).getBytes(tl1.a);
        bytes.getClass();
        llcVar.a.write(bytes);
    }

    @Override
    public final Object m(FileInputStream fileInputStream) {
        try {
            q36 q36Var = q36.d;
            String str = new String(k9e.b(fileInputStream), tl1.a);
            eyf eyfVar = q36Var.b;
            return (ska) q36Var.a(ska.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
