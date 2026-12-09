package defpackage;

import java.util.Map;
public final class qld implements sy7 {
    public static final qld b = new qld((byte) 0);
    public static final qld c = new qld((byte) 1);
    public static final qld d = new qld((byte) 2);
    public static final qld e = new qld((byte) 3);
    public static final qld f = new qld((byte) 4);
    public static final qld g = new qld((byte) 5);
    public static final qld h = new qld((byte) 6);
    public static final qld i = new qld((byte) 7);
    public final byte a;

    public qld(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                ty7 ty7Var = (ty7) obj2;
                ty7Var.a(wld.f, entry.getKey());
                ty7Var.a(wld.g, entry.getValue());
                return;
            case 1:
                ty7 ty7Var2 = (ty7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                ty7 ty7Var3 = (ty7) obj2;
                ty7Var3.a(mmd.f, entry2.getKey());
                ty7Var3.a(mmd.g, entry2.getValue());
                return;
            case 3:
                ty7 ty7Var4 = (ty7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                ty7 ty7Var5 = (ty7) obj2;
                ty7Var5.a(mwd.f, entry3.getKey());
                ty7Var5.a(mwd.g, entry3.getValue());
                return;
            case 5:
                ty7 ty7Var6 = (ty7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                ty7 ty7Var7 = (ty7) obj2;
                ty7Var7.a(qyd.f, entry4.getKey());
                ty7Var7.a(qyd.g, entry4.getValue());
                return;
            default:
                ty7 ty7Var8 = (ty7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
