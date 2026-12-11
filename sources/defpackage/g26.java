package defpackage;

import java.util.Map;
public final class g26 implements fy7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                gy7 gy7Var = (gy7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                gy7 gy7Var2 = (gy7) obj2;
                gy7Var2.a(q49.f, entry.getKey());
                gy7Var2.a(q49.g, entry.getValue());
                return;
            default:
                gy7 gy7Var3 = (gy7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
