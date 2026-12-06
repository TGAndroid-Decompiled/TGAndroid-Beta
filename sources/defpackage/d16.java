package defpackage;

import java.util.Map;
public final class d16 implements nx7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ox7 ox7Var = (ox7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                ox7 ox7Var2 = (ox7) obj2;
                ox7Var2.a(q39.f, entry.getKey());
                ox7Var2.a(q39.g, entry.getValue());
                return;
            default:
                ox7 ox7Var3 = (ox7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
