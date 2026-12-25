package defpackage;

import java.util.Map;
public final class ezd implements k68 {
    public static final ezd b = new ezd((byte) 0);
    public static final ezd c = new ezd((byte) 1);
    public static final ezd d = new ezd((byte) 2);
    public static final ezd e = new ezd((byte) 3);
    public static final ezd f = new ezd((byte) 4);
    public static final ezd g = new ezd((byte) 5);
    public static final ezd h = new ezd((byte) 6);
    public static final ezd i = new ezd((byte) 7);
    public final byte a;

    public ezd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                l68 l68Var = (l68) obj2;
                l68Var.a(kzd.f, entry.getKey());
                l68Var.a(kzd.g, entry.getValue());
                return;
            case 1:
                l68 l68Var2 = (l68) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                l68 l68Var3 = (l68) obj2;
                l68Var3.a(a0e.f, entry2.getKey());
                l68Var3.a(a0e.g, entry2.getValue());
                return;
            case 3:
                l68 l68Var4 = (l68) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                l68 l68Var5 = (l68) obj2;
                l68Var5.a(y9e.f, entry3.getKey());
                l68Var5.a(y9e.g, entry3.getValue());
                return;
            case 5:
                l68 l68Var6 = (l68) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                l68 l68Var7 = (l68) obj2;
                l68Var7.a(cce.f, entry4.getKey());
                l68Var7.a(cce.g, entry4.getValue());
                return;
            default:
                l68 l68Var8 = (l68) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
