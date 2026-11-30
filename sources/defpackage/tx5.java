package defpackage;

import java.util.Map;
public final class tx5 implements us7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                vs7 vs7Var = (vs7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                vs7 vs7Var2 = (vs7) obj2;
                vs7Var2.a(wy8.f, entry.getKey());
                vs7Var2.a(wy8.g, entry.getValue());
                return;
            default:
                vs7 vs7Var3 = (vs7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
