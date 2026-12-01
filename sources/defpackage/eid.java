package defpackage;

import java.util.Map;
public final class eid implements hv7 {
    public static final eid b = new eid((byte) 0);
    public static final eid c = new eid((byte) 1);
    public static final eid d = new eid((byte) 2);
    public static final eid e = new eid((byte) 3);
    public static final eid f = new eid((byte) 4);
    public static final eid g = new eid((byte) 5);
    public static final eid h = new eid((byte) 6);
    public static final eid i = new eid((byte) 7);
    public final byte a;

    public eid(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                iv7 iv7Var = (iv7) obj2;
                iv7Var.a(kid.f, entry.getKey());
                iv7Var.a(kid.g, entry.getValue());
                return;
            case 1:
                iv7 iv7Var2 = (iv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                iv7 iv7Var3 = (iv7) obj2;
                iv7Var3.a(ajd.f, entry2.getKey());
                iv7Var3.a(ajd.g, entry2.getValue());
                return;
            case 3:
                iv7 iv7Var4 = (iv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                iv7 iv7Var5 = (iv7) obj2;
                iv7Var5.a(atd.f, entry3.getKey());
                iv7Var5.a(atd.g, entry3.getValue());
                return;
            case 5:
                iv7 iv7Var6 = (iv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                iv7 iv7Var7 = (iv7) obj2;
                iv7Var7.a(evd.f, entry4.getKey());
                iv7Var7.a(evd.g, entry4.getValue());
                return;
            default:
                iv7 iv7Var8 = (iv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
