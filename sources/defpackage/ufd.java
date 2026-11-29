package defpackage;

import java.util.Map;
public final class ufd implements et7 {
    public static final ufd b = new ufd((byte) 0);
    public static final ufd c = new ufd((byte) 1);
    public static final ufd d = new ufd((byte) 2);
    public static final ufd e = new ufd((byte) 3);
    public static final ufd f = new ufd((byte) 4);
    public static final ufd g = new ufd((byte) 5);
    public static final ufd h = new ufd((byte) 6);
    public static final ufd i = new ufd((byte) 7);
    public final byte a;

    public ufd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                ft7 ft7Var = (ft7) obj2;
                ft7Var.a(agd.f, entry.getKey());
                ft7Var.a(agd.g, entry.getValue());
                return;
            case 1:
                ft7 ft7Var2 = (ft7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                ft7 ft7Var3 = (ft7) obj2;
                ft7Var3.a(qgd.f, entry2.getKey());
                ft7Var3.a(qgd.g, entry2.getValue());
                return;
            case 3:
                ft7 ft7Var4 = (ft7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                ft7 ft7Var5 = (ft7) obj2;
                ft7Var5.a(pqd.f, entry3.getKey());
                ft7Var5.a(pqd.g, entry3.getValue());
                return;
            case 5:
                ft7 ft7Var6 = (ft7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                ft7 ft7Var7 = (ft7) obj2;
                ft7Var7.a(tsd.f, entry4.getKey());
                ft7Var7.a(tsd.g, entry4.getValue());
                return;
            default:
                ft7 ft7Var8 = (ft7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
