package defpackage;

import java.util.Map;
public final class nnd implements gz7 {
    public static final nnd b = new nnd((byte) 0);
    public static final nnd c = new nnd((byte) 1);
    public static final nnd d = new nnd((byte) 2);
    public static final nnd e = new nnd((byte) 3);
    public static final nnd f = new nnd((byte) 4);
    public static final nnd g = new nnd((byte) 5);
    public static final nnd h = new nnd((byte) 6);
    public static final nnd i = new nnd((byte) 7);
    public final byte a;

    public nnd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                hz7 hz7Var = (hz7) obj2;
                hz7Var.a(tnd.f, entry.getKey());
                hz7Var.a(tnd.g, entry.getValue());
                return;
            case 1:
                hz7 hz7Var2 = (hz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                hz7 hz7Var3 = (hz7) obj2;
                hz7Var3.a(jod.f, entry2.getKey());
                hz7Var3.a(jod.g, entry2.getValue());
                return;
            case 3:
                hz7 hz7Var4 = (hz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                hz7 hz7Var5 = (hz7) obj2;
                hz7Var5.a(jyd.f, entry3.getKey());
                hz7Var5.a(jyd.g, entry3.getValue());
                return;
            case 5:
                hz7 hz7Var6 = (hz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                hz7 hz7Var7 = (hz7) obj2;
                hz7Var7.a(n0e.f, entry4.getKey());
                hz7Var7.a(n0e.g, entry4.getValue());
                return;
            default:
                hz7 hz7Var8 = (hz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
