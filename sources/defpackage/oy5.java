package defpackage;

import java.util.Map;
public final class oy5 implements et7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ft7 ft7Var = (ft7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                ft7 ft7Var2 = (ft7) obj2;
                ft7Var2.a(fz8.f, entry.getKey());
                ft7Var2.a(fz8.g, entry.getValue());
                return;
            default:
                ft7 ft7Var3 = (ft7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
