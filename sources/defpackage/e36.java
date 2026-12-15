package defpackage;

import java.util.Map;
public final class e36 implements fz7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                gz7 gz7Var = (gz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                gz7 gz7Var2 = (gz7) obj2;
                gz7Var2.a(v59.f, entry.getKey());
                gz7Var2.a(v59.g, entry.getValue());
                return;
            default:
                gz7 gz7Var3 = (gz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
