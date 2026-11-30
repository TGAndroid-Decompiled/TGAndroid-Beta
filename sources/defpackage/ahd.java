package defpackage;

import java.util.Map;
public final class ahd implements cu7 {
    public static final ahd b = new ahd((byte) 0);
    public static final ahd c = new ahd((byte) 1);
    public static final ahd d = new ahd((byte) 2);
    public static final ahd e = new ahd((byte) 3);
    public static final ahd f = new ahd((byte) 4);
    public static final ahd g = new ahd((byte) 5);
    public static final ahd h = new ahd((byte) 6);
    public static final ahd i = new ahd((byte) 7);
    public final byte a;

    public ahd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                du7 du7Var = (du7) obj2;
                du7Var.a(ghd.f, entry.getKey());
                du7Var.a(ghd.g, entry.getValue());
                return;
            case 1:
                du7 du7Var2 = (du7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                du7 du7Var3 = (du7) obj2;
                du7Var3.a(whd.f, entry2.getKey());
                du7Var3.a(whd.g, entry2.getValue());
                return;
            case 3:
                du7 du7Var4 = (du7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                du7 du7Var5 = (du7) obj2;
                du7Var5.a(vrd.f, entry3.getKey());
                du7Var5.a(vrd.g, entry3.getValue());
                return;
            case 5:
                du7 du7Var6 = (du7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                du7 du7Var7 = (du7) obj2;
                du7Var7.a(ztd.f, entry4.getKey());
                du7Var7.a(ztd.g, entry4.getValue());
                return;
            default:
                du7 du7Var8 = (du7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
