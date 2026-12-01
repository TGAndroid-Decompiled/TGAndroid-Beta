package defpackage;

import java.util.Map;
public final class aid implements dv7 {
    public static final aid b = new aid((byte) 0);
    public static final aid c = new aid((byte) 1);
    public static final aid d = new aid((byte) 2);
    public static final aid e = new aid((byte) 3);
    public static final aid f = new aid((byte) 4);
    public static final aid g = new aid((byte) 5);
    public static final aid h = new aid((byte) 6);
    public static final aid i = new aid((byte) 7);
    public final byte a;

    public aid(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                ev7 ev7Var = (ev7) obj2;
                ev7Var.a(gid.f, entry.getKey());
                ev7Var.a(gid.g, entry.getValue());
                return;
            case 1:
                ev7 ev7Var2 = (ev7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                ev7 ev7Var3 = (ev7) obj2;
                ev7Var3.a(wid.f, entry2.getKey());
                ev7Var3.a(wid.g, entry2.getValue());
                return;
            case 3:
                ev7 ev7Var4 = (ev7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                ev7 ev7Var5 = (ev7) obj2;
                ev7Var5.a(wsd.f, entry3.getKey());
                ev7Var5.a(wsd.g, entry3.getValue());
                return;
            case 5:
                ev7 ev7Var6 = (ev7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                ev7 ev7Var7 = (ev7) obj2;
                ev7Var7.a(avd.f, entry4.getKey());
                ev7Var7.a(avd.g, entry4.getValue());
                return;
            default:
                ev7 ev7Var8 = (ev7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
