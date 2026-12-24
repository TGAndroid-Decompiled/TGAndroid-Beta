package defpackage;

import java.util.Map;
public final class t96 implements y68 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                z68 z68Var = (z68) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                z68 z68Var2 = (z68) obj2;
                z68Var2.a(ie9.f, entry.getKey());
                z68Var2.a(ie9.g, entry.getValue());
                return;
            default:
                z68 z68Var3 = (z68) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
