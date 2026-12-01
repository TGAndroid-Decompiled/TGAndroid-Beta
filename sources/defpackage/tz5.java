package defpackage;

import java.util.Map;
public final class tz5 implements hv7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                iv7 iv7Var = (iv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                iv7 iv7Var2 = (iv7) obj2;
                iv7Var2.a(j19.f, entry.getKey());
                iv7Var2.a(j19.g, entry.getValue());
                return;
            default:
                iv7 iv7Var3 = (iv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
