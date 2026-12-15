package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class ria implements pha {
    public final bja a;

    public ria(bja bjaVar) {
        bjaVar.getClass();
        this.a = bjaVar;
    }

    @Override
    public final Object d() {
        return new qia(this.a.a(null), null, null);
    }

    @Override
    public final void h(Object obj, mic micVar) {
        byte[] bytes = a36.d.b(qia.Companion.serializer(), (qia) obj).getBytes(wl1.a);
        bytes.getClass();
        micVar.a.write(bytes);
    }

    @Override
    public final Object l(FileInputStream fileInputStream) {
        try {
            a36 a36Var = a36.d;
            String str = new String(s5e.b(fileInputStream), wl1.a);
            iuf iufVar = a36Var.b;
            return (qia) a36Var.a(qia.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
