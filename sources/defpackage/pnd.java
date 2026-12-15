package defpackage;

import java.util.Map;
public final class pnd implements iz7 {
    public static final pnd b = new pnd((byte) 0);
    public static final pnd c = new pnd((byte) 1);
    public static final pnd d = new pnd((byte) 2);
    public static final pnd e = new pnd((byte) 3);
    public static final pnd f = new pnd((byte) 4);
    public static final pnd g = new pnd((byte) 5);
    public static final pnd h = new pnd((byte) 6);
    public static final pnd i = new pnd((byte) 7);
    public final byte a;

    public pnd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                jz7 jz7Var = (jz7) obj2;
                jz7Var.a(vnd.f, entry.getKey());
                jz7Var.a(vnd.g, entry.getValue());
                return;
            case 1:
                jz7 jz7Var2 = (jz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                jz7 jz7Var3 = (jz7) obj2;
                jz7Var3.a(lod.f, entry2.getKey());
                jz7Var3.a(lod.g, entry2.getValue());
                return;
            case 3:
                jz7 jz7Var4 = (jz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                jz7 jz7Var5 = (jz7) obj2;
                jz7Var5.a(lyd.f, entry3.getKey());
                jz7Var5.a(lyd.g, entry3.getValue());
                return;
            case 5:
                jz7 jz7Var6 = (jz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                jz7 jz7Var7 = (jz7) obj2;
                jz7Var7.a(p0e.f, entry4.getKey());
                jz7Var7.a(p0e.g, entry4.getValue());
                return;
            default:
                jz7 jz7Var8 = (jz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
