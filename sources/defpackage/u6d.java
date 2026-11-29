package defpackage;
public final class u6d {
    public static final u6d c;
    public static final u6d d;
    public static final u6d e;
    public static final u6d f;
    public static final u6d[] h;
    public static final o54 n;
    public final char a;
    public final char b;

    static {
        u6d u6dVar = new u6d("OBJ", 0, '{', '}');
        c = u6dVar;
        u6d u6dVar2 = new u6d("LIST", 1, '[', ']');
        d = u6dVar2;
        u6d u6dVar3 = new u6d("MAP", 2, '{', '}');
        e = u6dVar3;
        u6d u6dVar4 = new u6d("POLY_OBJ", 3, '[', ']');
        f = u6dVar4;
        u6d[] u6dVarArr = {u6dVar, u6dVar2, u6dVar3, u6dVar4};
        h = u6dVarArr;
        n = new o54(u6dVarArr);
    }

    public u6d(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static u6d valueOf(String str) {
        return (u6d) Enum.valueOf(u6d.class, str);
    }

    public static u6d[] values() {
        return (u6d[]) h.clone();
    }
}
