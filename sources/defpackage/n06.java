package defpackage;

import java.util.Map;
public final class n06 implements wv7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                xv7 xv7Var = (xv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                xv7 xv7Var2 = (xv7) obj2;
                xv7Var2.a(z19.f, entry.getKey());
                xv7Var2.a(z19.g, entry.getValue());
                return;
            default:
                xv7 xv7Var3 = (xv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
