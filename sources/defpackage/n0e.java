package defpackage;

import java.util.Map;
public final class n0e implements y68 {
    public static final n0e b = new n0e((byte) 0);
    public static final n0e c = new n0e((byte) 1);
    public static final n0e d = new n0e((byte) 2);
    public static final n0e e = new n0e((byte) 3);
    public static final n0e f = new n0e((byte) 4);
    public static final n0e g = new n0e((byte) 5);
    public static final n0e h = new n0e((byte) 6);
    public static final n0e i = new n0e((byte) 7);
    public final byte a;

    public n0e(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                z68 z68Var = (z68) obj2;
                z68Var.a(t0e.f, entry.getKey());
                z68Var.a(t0e.g, entry.getValue());
                return;
            case 1:
                z68 z68Var2 = (z68) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                z68 z68Var3 = (z68) obj2;
                z68Var3.a(j1e.f, entry2.getKey());
                z68Var3.a(j1e.g, entry2.getValue());
                return;
            case 3:
                z68 z68Var4 = (z68) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                z68 z68Var5 = (z68) obj2;
                z68Var5.a(gbe.f, entry3.getKey());
                z68Var5.a(gbe.g, entry3.getValue());
                return;
            case 5:
                z68 z68Var6 = (z68) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                z68 z68Var7 = (z68) obj2;
                z68Var7.a(lde.f, entry4.getKey());
                z68Var7.a(lde.g, entry4.getValue());
                return;
            default:
                z68 z68Var8 = (z68) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
