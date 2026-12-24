package defpackage;

import java.util.Map;
public final class s36 implements m08 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                n08 n08Var = (n08) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                n08 n08Var2 = (n08) obj2;
                n08Var2.a(s79.f, entry.getKey());
                n08Var2.a(s79.g, entry.getValue());
                return;
            default:
                n08 n08Var3 = (n08) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
