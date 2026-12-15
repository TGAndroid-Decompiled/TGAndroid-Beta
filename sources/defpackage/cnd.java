package defpackage;

import java.util.Map;
public final class cnd implements cz7 {
    public static final cnd b = new cnd((byte) 0);
    public static final cnd c = new cnd((byte) 1);
    public static final cnd d = new cnd((byte) 2);
    public static final cnd e = new cnd((byte) 3);
    public static final cnd f = new cnd((byte) 4);
    public static final cnd g = new cnd((byte) 5);
    public static final cnd h = new cnd((byte) 6);
    public static final cnd i = new cnd((byte) 7);
    public final byte a;

    public cnd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                dz7 dz7Var = (dz7) obj2;
                dz7Var.a(ind.f, entry.getKey());
                dz7Var.a(ind.g, entry.getValue());
                return;
            case 1:
                dz7 dz7Var2 = (dz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                dz7 dz7Var3 = (dz7) obj2;
                dz7Var3.a(ynd.f, entry2.getKey());
                dz7Var3.a(ynd.g, entry2.getValue());
                return;
            case 3:
                dz7 dz7Var4 = (dz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                dz7 dz7Var5 = (dz7) obj2;
                dz7Var5.a(xxd.f, entry3.getKey());
                dz7Var5.a(xxd.g, entry3.getValue());
                return;
            case 5:
                dz7 dz7Var6 = (dz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                dz7 dz7Var7 = (dz7) obj2;
                dz7Var7.a(b0e.f, entry4.getKey());
                dz7Var7.a(b0e.g, entry4.getValue());
                return;
            default:
                dz7 dz7Var8 = (dz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
