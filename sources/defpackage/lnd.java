package defpackage;

import java.util.Map;
public final class lnd implements fz7 {
    public static final lnd b = new lnd((byte) 0);
    public static final lnd c = new lnd((byte) 1);
    public static final lnd d = new lnd((byte) 2);
    public static final lnd e = new lnd((byte) 3);
    public static final lnd f = new lnd((byte) 4);
    public static final lnd g = new lnd((byte) 5);
    public static final lnd h = new lnd((byte) 6);
    public static final lnd i = new lnd((byte) 7);
    public final byte a;

    public lnd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                gz7 gz7Var = (gz7) obj2;
                gz7Var.a(rnd.f, entry.getKey());
                gz7Var.a(rnd.g, entry.getValue());
                return;
            case 1:
                gz7 gz7Var2 = (gz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                gz7 gz7Var3 = (gz7) obj2;
                gz7Var3.a(hod.f, entry2.getKey());
                gz7Var3.a(hod.g, entry2.getValue());
                return;
            case 3:
                gz7 gz7Var4 = (gz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                gz7 gz7Var5 = (gz7) obj2;
                gz7Var5.a(hyd.f, entry3.getKey());
                gz7Var5.a(hyd.g, entry3.getValue());
                return;
            case 5:
                gz7 gz7Var6 = (gz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                gz7 gz7Var7 = (gz7) obj2;
                gz7Var7.a(l0e.f, entry4.getKey());
                gz7Var7.a(l0e.g, entry4.getValue());
                return;
            default:
                gz7 gz7Var8 = (gz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
