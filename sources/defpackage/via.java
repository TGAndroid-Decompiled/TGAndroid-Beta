package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class via implements tha {
    public final fja a;

    public via(fja fjaVar) {
        fjaVar.getClass();
        this.a = fjaVar;
    }

    @Override
    public final Object d() {
        return new uia(this.a.a(null), null, null);
    }

    @Override
    public final void h(Object obj, vic vicVar) {
        byte[] bytes = d36.d.b(uia.Companion.serializer(), (uia) obj).getBytes(wl1.a);
        bytes.getClass();
        vicVar.a.write(bytes);
    }

    @Override
    public final Object l(FileInputStream fileInputStream) {
        try {
            d36 d36Var = d36.d;
            String str = new String(e6e.b(fileInputStream), wl1.a);
            uuf uufVar = d36Var.b;
            return (uia) d36Var.a(uia.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
