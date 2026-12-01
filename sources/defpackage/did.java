package defpackage;

import java.util.Map;
public final class did implements gv7 {
    public static final did b = new did((byte) 0);
    public static final did c = new did((byte) 1);
    public static final did d = new did((byte) 2);
    public static final did e = new did((byte) 3);
    public static final did f = new did((byte) 4);
    public static final did g = new did((byte) 5);
    public static final did h = new did((byte) 6);
    public static final did i = new did((byte) 7);
    public final byte a;

    public did(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                hv7 hv7Var = (hv7) obj2;
                hv7Var.a(jid.f, entry.getKey());
                hv7Var.a(jid.g, entry.getValue());
                return;
            case 1:
                hv7 hv7Var2 = (hv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                hv7 hv7Var3 = (hv7) obj2;
                hv7Var3.a(zid.f, entry2.getKey());
                hv7Var3.a(zid.g, entry2.getValue());
                return;
            case 3:
                hv7 hv7Var4 = (hv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                hv7 hv7Var5 = (hv7) obj2;
                hv7Var5.a(zsd.f, entry3.getKey());
                hv7Var5.a(zsd.g, entry3.getValue());
                return;
            case 5:
                hv7 hv7Var6 = (hv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                hv7 hv7Var7 = (hv7) obj2;
                hv7Var7.a(dvd.f, entry4.getKey());
                hv7Var7.a(dvd.g, entry4.getValue());
                return;
            default:
                hv7 hv7Var8 = (hv7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
