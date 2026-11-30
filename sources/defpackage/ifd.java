package defpackage;

import java.util.Map;
public final class ifd implements us7 {
    public static final ifd b = new ifd((byte) 0);
    public static final ifd c = new ifd((byte) 1);
    public static final ifd d = new ifd((byte) 2);
    public static final ifd e = new ifd((byte) 3);
    public static final ifd f = new ifd((byte) 4);
    public static final ifd g = new ifd((byte) 5);
    public static final ifd h = new ifd((byte) 6);
    public static final ifd i = new ifd((byte) 7);
    public final byte a;

    public ifd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                vs7 vs7Var = (vs7) obj2;
                vs7Var.a(ofd.f, entry.getKey());
                vs7Var.a(ofd.g, entry.getValue());
                return;
            case 1:
                vs7 vs7Var2 = (vs7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                vs7 vs7Var3 = (vs7) obj2;
                vs7Var3.a(egd.f, entry2.getKey());
                vs7Var3.a(egd.g, entry2.getValue());
                return;
            case 3:
                vs7 vs7Var4 = (vs7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                vs7 vs7Var5 = (vs7) obj2;
                vs7Var5.a(dqd.f, entry3.getKey());
                vs7Var5.a(dqd.g, entry3.getValue());
                return;
            case 5:
                vs7 vs7Var6 = (vs7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                vs7 vs7Var7 = (vs7) obj2;
                vs7Var7.a(hsd.f, entry4.getKey());
                vs7Var7.a(hsd.g, entry4.getValue());
                return;
            default:
                vs7 vs7Var8 = (vs7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
