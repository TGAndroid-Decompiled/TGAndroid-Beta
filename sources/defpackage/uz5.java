package defpackage;

import java.util.Map;
public final class uz5 implements gv7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                hv7 hv7Var = (hv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                hv7 hv7Var2 = (hv7) obj2;
                hv7Var2.a(i19.f, entry.getKey());
                hv7Var2.a(i19.g, entry.getValue());
                return;
            default:
                hv7 hv7Var3 = (hv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
