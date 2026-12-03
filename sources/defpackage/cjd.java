package defpackage;

import java.util.Map;
public final class cjd implements wv7 {
    public static final cjd b = new cjd((byte) 0);
    public static final cjd c = new cjd((byte) 1);
    public static final cjd d = new cjd((byte) 2);
    public static final cjd e = new cjd((byte) 3);
    public static final cjd f = new cjd((byte) 4);
    public static final cjd g = new cjd((byte) 5);
    public static final cjd h = new cjd((byte) 6);
    public static final cjd i = new cjd((byte) 7);
    public final byte a;

    public cjd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                xv7 xv7Var = (xv7) obj2;
                xv7Var.a(ijd.f, entry.getKey());
                xv7Var.a(ijd.g, entry.getValue());
                return;
            case 1:
                xv7 xv7Var2 = (xv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                xv7 xv7Var3 = (xv7) obj2;
                xv7Var3.a(yjd.f, entry2.getKey());
                xv7Var3.a(yjd.g, entry2.getValue());
                return;
            case 3:
                xv7 xv7Var4 = (xv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                xv7 xv7Var5 = (xv7) obj2;
                xv7Var5.a(ytd.f, entry3.getKey());
                xv7Var5.a(ytd.g, entry3.getValue());
                return;
            case 5:
                xv7 xv7Var6 = (xv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                xv7 xv7Var7 = (xv7) obj2;
                xv7Var7.a(cwd.f, entry4.getKey());
                xv7Var7.a(cwd.g, entry4.getValue());
                return;
            default:
                xv7 xv7Var8 = (xv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
