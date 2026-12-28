package defpackage;

import java.util.Map;
public final class bag implements mz7 {
    public static final bag b = new bag((byte) 0);
    public static final bag c = new bag((byte) 1);
    public static final bag d = new bag((byte) 2);
    public static final bag e = new bag((byte) 3);
    public static final bag f = new bag((byte) 4);
    public static final bag g = new bag((byte) 5);
    public static final bag h = new bag((byte) 6);
    public static final bag i = new bag((byte) 7);
    public final byte a;

    public bag(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                nz7 nz7Var = (nz7) obj2;
                nz7Var.a(hag.f, entry.getKey());
                nz7Var.a(hag.g, entry.getValue());
                return;
            case 1:
                nz7 nz7Var2 = (nz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                nz7 nz7Var3 = (nz7) obj2;
                nz7Var3.a(xag.f, entry2.getKey());
                nz7Var3.a(xag.g, entry2.getValue());
                return;
            case 3:
                nz7 nz7Var4 = (nz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                nz7 nz7Var5 = (nz7) obj2;
                nz7Var5.a(vkg.f, entry3.getKey());
                nz7Var5.a(vkg.g, entry3.getValue());
                return;
            case 5:
                nz7 nz7Var6 = (nz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                nz7 nz7Var7 = (nz7) obj2;
                nz7Var7.a(zmg.f, entry4.getKey());
                nz7Var7.a(zmg.g, entry4.getValue());
                return;
            default:
                nz7 nz7Var8 = (nz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
