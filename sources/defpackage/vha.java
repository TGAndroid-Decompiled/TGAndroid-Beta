package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class vha implements yga {
    public final fia a;

    public vha(fia fiaVar) {
        fiaVar.getClass();
        this.a = fiaVar;
    }

    @Override
    public final Object f() {
        return new uha(this.a.a(null), null, null);
    }

    @Override
    public final void h(Object obj, q3f q3fVar) {
        byte[] bytes = m36.d.b(uha.Companion.serializer(), (uha) obj).getBytes(zl1.a);
        bytes.getClass();
        q3fVar.a.write(bytes);
    }

    @Override
    public final Object o0(FileInputStream fileInputStream) {
        try {
            m36 m36Var = m36.d;
            String str = new String(ntg.b(fileInputStream), zl1.a);
            dm5 dm5Var = m36Var.b;
            return (uha) m36Var.a(uha.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
