package defpackage;

import java.util.Map;
public final class q96 implements k68 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                l68 l68Var = (l68) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                l68 l68Var2 = (l68) obj2;
                l68Var2.a(jd9.f, entry.getKey());
                l68Var2.a(jd9.g, entry.getValue());
                return;
            default:
                l68 l68Var3 = (l68) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
