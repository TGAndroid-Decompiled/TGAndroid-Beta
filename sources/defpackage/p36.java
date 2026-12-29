package defpackage;

import java.util.Map;
public final class p36 implements s08 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                t08 t08Var = (t08) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                t08 t08Var2 = (t08) obj2;
                t08Var2.a(a79.f, entry.getKey());
                t08Var2.a(a79.g, entry.getValue());
                return;
            default:
                t08 t08Var3 = (t08) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
