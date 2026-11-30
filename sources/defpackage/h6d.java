package defpackage;
public final class h6d {
    public static final h6d c;
    public static final h6d d;
    public static final h6d e;
    public static final h6d f;
    public static final h6d[] h;
    public static final s44 n;
    public final char a;
    public final char b;

    static {
        h6d h6dVar = new h6d("OBJ", 0, '{', '}');
        c = h6dVar;
        h6d h6dVar2 = new h6d("LIST", 1, '[', ']');
        d = h6dVar2;
        h6d h6dVar3 = new h6d("MAP", 2, '{', '}');
        e = h6dVar3;
        h6d h6dVar4 = new h6d("POLY_OBJ", 3, '[', ']');
        f = h6dVar4;
        h6d[] h6dVarArr = {h6dVar, h6dVar2, h6dVar3, h6dVar4};
        h = h6dVarArr;
        n = new s44(h6dVarArr);
    }

    public h6d(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static h6d valueOf(String str) {
        return (h6d) Enum.valueOf(h6d.class, str);
    }

    public static h6d[] values() {
        return (h6d[]) h.clone();
    }
}
