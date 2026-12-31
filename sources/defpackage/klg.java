package defpackage;

import java.util.Map;
public final class klg implements lw7 {
    public static final klg b = new klg((byte) 0);
    public static final klg c = new klg((byte) 1);
    public static final klg d = new klg((byte) 2);
    public static final klg e = new klg((byte) 3);
    public static final klg f = new klg((byte) 4);
    public static final klg g = new klg((byte) 5);
    public static final klg h = new klg((byte) 6);
    public static final klg i = new klg((byte) 7);
    public final byte a;

    public klg(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                mw7 mw7Var = (mw7) obj2;
                mw7Var.a(qlg.f, entry.getKey());
                mw7Var.a(qlg.g, entry.getValue());
                return;
            case 1:
                mw7 mw7Var2 = (mw7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                mw7 mw7Var3 = (mw7) obj2;
                mw7Var3.a(hmg.f, entry2.getKey());
                mw7Var3.a(hmg.g, entry2.getValue());
                return;
            case 3:
                mw7 mw7Var4 = (mw7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                mw7 mw7Var5 = (mw7) obj2;
                mw7Var5.a(ewg.f, entry3.getKey());
                mw7Var5.a(ewg.g, entry3.getValue());
                return;
            case 5:
                mw7 mw7Var6 = (mw7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                mw7 mw7Var7 = (mw7) obj2;
                mw7Var7.a(hyg.f, entry4.getKey());
                mw7Var7.a(hyg.g, entry4.getValue());
                return;
            default:
                mw7 mw7Var8 = (mw7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
