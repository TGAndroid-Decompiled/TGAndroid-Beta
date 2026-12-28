package defpackage;

import java.util.Map;
public final class o36 implements mz7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                nz7 nz7Var = (nz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                nz7 nz7Var2 = (nz7) obj2;
                nz7Var2.a(i59.f, entry.getKey());
                nz7Var2.a(i59.g, entry.getValue());
                return;
            default:
                nz7 nz7Var3 = (nz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
