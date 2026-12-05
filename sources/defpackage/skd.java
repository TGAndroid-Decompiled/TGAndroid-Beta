package defpackage;

import java.util.Map;
public final class skd implements gx7 {
    public static final skd b = new skd((byte) 0);
    public static final skd c = new skd((byte) 1);
    public static final skd d = new skd((byte) 2);
    public static final skd e = new skd((byte) 3);
    public static final skd f = new skd((byte) 4);
    public static final skd g = new skd((byte) 5);
    public static final skd h = new skd((byte) 6);
    public static final skd i = new skd((byte) 7);
    public final byte a;

    public skd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                hx7 hx7Var = (hx7) obj2;
                hx7Var.a(ykd.f, entry.getKey());
                hx7Var.a(ykd.g, entry.getValue());
                return;
            case 1:
                hx7 hx7Var2 = (hx7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                hx7 hx7Var3 = (hx7) obj2;
                hx7Var3.a(old.f, entry2.getKey());
                hx7Var3.a(old.g, entry2.getValue());
                return;
            case 3:
                hx7 hx7Var4 = (hx7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                hx7 hx7Var5 = (hx7) obj2;
                hx7Var5.a(ovd.f, entry3.getKey());
                hx7Var5.a(ovd.g, entry3.getValue());
                return;
            case 5:
                hx7 hx7Var6 = (hx7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                hx7 hx7Var7 = (hx7) obj2;
                hx7Var7.a(sxd.f, entry4.getKey());
                hx7Var7.a(sxd.g, entry4.getValue());
                return;
            default:
                hx7 hx7Var8 = (hx7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
