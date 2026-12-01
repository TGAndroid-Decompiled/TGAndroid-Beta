package defpackage;

import java.util.Map;
public final class tz5 implements dv7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ev7 ev7Var = (ev7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                ev7 ev7Var2 = (ev7) obj2;
                ev7Var2.a(f19.f, entry.getKey());
                ev7Var2.a(f19.g, entry.getValue());
                return;
            default:
                ev7 ev7Var3 = (ev7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
