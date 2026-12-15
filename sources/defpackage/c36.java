package defpackage;

import java.util.Map;
public final class c36 implements cz7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                dz7 dz7Var = (dz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                dz7 dz7Var2 = (dz7) obj2;
                dz7Var2.a(s59.f, entry.getKey());
                dz7Var2.a(s59.g, entry.getValue());
                return;
            default:
                dz7 dz7Var3 = (dz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
