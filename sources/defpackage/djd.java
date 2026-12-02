package defpackage;

import java.util.Map;
public final class djd implements xv7 {
    public static final djd b = new djd((byte) 0);
    public static final djd c = new djd((byte) 1);
    public static final djd d = new djd((byte) 2);
    public static final djd e = new djd((byte) 3);
    public static final djd f = new djd((byte) 4);
    public static final djd g = new djd((byte) 5);
    public static final djd h = new djd((byte) 6);
    public static final djd i = new djd((byte) 7);
    public final byte a;

    public djd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                yv7 yv7Var = (yv7) obj2;
                yv7Var.a(jjd.f, entry.getKey());
                yv7Var.a(jjd.g, entry.getValue());
                return;
            case 1:
                yv7 yv7Var2 = (yv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                yv7 yv7Var3 = (yv7) obj2;
                yv7Var3.a(zjd.f, entry2.getKey());
                yv7Var3.a(zjd.g, entry2.getValue());
                return;
            case 3:
                yv7 yv7Var4 = (yv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                yv7 yv7Var5 = (yv7) obj2;
                yv7Var5.a(ztd.f, entry3.getKey());
                yv7Var5.a(ztd.g, entry3.getValue());
                return;
            case 5:
                yv7 yv7Var6 = (yv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                yv7 yv7Var7 = (yv7) obj2;
                yv7Var7.a(dwd.f, entry4.getKey());
                yv7Var7.a(dwd.g, entry4.getValue());
                return;
            default:
                yv7 yv7Var8 = (yv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
