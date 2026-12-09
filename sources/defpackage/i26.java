package defpackage;

import java.util.Map;
public final class i26 implements sy7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ty7 ty7Var = (ty7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                ty7 ty7Var2 = (ty7) obj2;
                ty7Var2.a(b59.f, entry.getKey());
                ty7Var2.a(b59.g, entry.getValue());
                return;
            default:
                ty7 ty7Var3 = (ty7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
