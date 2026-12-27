package defpackage;

import java.util.Map;
public final class l96 implements t68 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                u68 u68Var = (u68) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                u68 u68Var2 = (u68) obj2;
                u68Var2.a(fe9.f, entry.getKey());
                u68Var2.a(fe9.g, entry.getValue());
                return;
            default:
                u68 u68Var3 = (u68) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
