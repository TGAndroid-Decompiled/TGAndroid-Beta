package defpackage;

import java.util.Map;
public final class ujf implements t68 {
    public static final ujf b = new ujf((byte) 0);
    public static final ujf c = new ujf((byte) 1);
    public static final ujf d = new ujf((byte) 2);
    public static final ujf e = new ujf((byte) 3);
    public static final ujf f = new ujf((byte) 4);
    public static final ujf g = new ujf((byte) 5);
    public static final ujf h = new ujf((byte) 6);
    public static final ujf i = new ujf((byte) 7);
    public final byte a;

    public ujf(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                u68 u68Var = (u68) obj2;
                u68Var.a(akf.f, entry.getKey());
                u68Var.a(akf.g, entry.getValue());
                return;
            case 1:
                u68 u68Var2 = (u68) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                u68 u68Var3 = (u68) obj2;
                u68Var3.a(qkf.f, entry2.getKey());
                u68Var3.a(qkf.g, entry2.getValue());
                return;
            case 3:
                u68 u68Var4 = (u68) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                u68 u68Var5 = (u68) obj2;
                u68Var5.a(ouf.f, entry3.getKey());
                u68Var5.a(ouf.g, entry3.getValue());
                return;
            case 5:
                u68 u68Var6 = (u68) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                u68 u68Var7 = (u68) obj2;
                u68Var7.a(swf.f, entry4.getKey());
                u68Var7.a(swf.g, entry4.getValue());
                return;
            default:
                u68 u68Var8 = (u68) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
