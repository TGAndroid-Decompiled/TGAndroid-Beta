package defpackage;

import java.util.Map;
public final class f36 implements gz7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                hz7 hz7Var = (hz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                hz7 hz7Var2 = (hz7) obj2;
                hz7Var2.a(w59.f, entry.getKey());
                hz7Var2.a(w59.g, entry.getValue());
                return;
            default:
                hz7 hz7Var3 = (hz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
