package defpackage;

import java.util.Map;
public final class o06 implements xv7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                yv7 yv7Var = (yv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                yv7 yv7Var2 = (yv7) obj2;
                yv7Var2.a(a29.f, entry.getKey());
                yv7Var2.a(a29.g, entry.getValue());
                return;
            default:
                yv7 yv7Var3 = (yv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
