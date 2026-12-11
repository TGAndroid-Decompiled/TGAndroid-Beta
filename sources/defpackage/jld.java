package defpackage;

import java.util.Map;
public final class jld implements fy7 {
    public static final jld b = new jld((byte) 0);
    public static final jld c = new jld((byte) 1);
    public static final jld d = new jld((byte) 2);
    public static final jld e = new jld((byte) 3);
    public static final jld f = new jld((byte) 4);
    public static final jld g = new jld((byte) 5);
    public static final jld h = new jld((byte) 6);
    public static final jld i = new jld((byte) 7);
    public final byte a;

    public jld(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                gy7 gy7Var = (gy7) obj2;
                gy7Var.a(pld.f, entry.getKey());
                gy7Var.a(pld.g, entry.getValue());
                return;
            case 1:
                gy7 gy7Var2 = (gy7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                gy7 gy7Var3 = (gy7) obj2;
                gy7Var3.a(fmd.f, entry2.getKey());
                gy7Var3.a(fmd.g, entry2.getValue());
                return;
            case 3:
                gy7 gy7Var4 = (gy7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                gy7 gy7Var5 = (gy7) obj2;
                gy7Var5.a(fwd.f, entry3.getKey());
                gy7Var5.a(fwd.g, entry3.getValue());
                return;
            case 5:
                gy7 gy7Var6 = (gy7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                gy7 gy7Var7 = (gy7) obj2;
                gy7Var7.a(jyd.f, entry4.getKey());
                gy7Var7.a(jyd.g, entry4.getValue());
                return;
            default:
                gy7 gy7Var8 = (gy7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
