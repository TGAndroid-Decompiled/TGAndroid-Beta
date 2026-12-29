package defpackage;

import java.util.Map;
public final class vdg implements s08 {
    public static final vdg b = new vdg((byte) 0);
    public static final vdg c = new vdg((byte) 1);
    public static final vdg d = new vdg((byte) 2);
    public static final vdg e = new vdg((byte) 3);
    public static final vdg f = new vdg((byte) 4);
    public static final vdg g = new vdg((byte) 5);
    public static final vdg h = new vdg((byte) 6);
    public static final vdg i = new vdg((byte) 7);
    public final byte a;

    public vdg(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                t08 t08Var = (t08) obj2;
                t08Var.a(beg.f, entry.getKey());
                t08Var.a(beg.g, entry.getValue());
                return;
            case 1:
                t08 t08Var2 = (t08) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                t08 t08Var3 = (t08) obj2;
                t08Var3.a(reg.f, entry2.getKey());
                t08Var3.a(reg.g, entry2.getValue());
                return;
            case 3:
                t08 t08Var4 = (t08) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                t08 t08Var5 = (t08) obj2;
                t08Var5.a(pog.f, entry3.getKey());
                t08Var5.a(pog.g, entry3.getValue());
                return;
            case 5:
                t08 t08Var6 = (t08) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                t08 t08Var7 = (t08) obj2;
                t08Var7.a(tqg.f, entry4.getKey());
                t08Var7.a(tqg.g, entry4.getValue());
                return;
            default:
                t08 t08Var8 = (t08) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
