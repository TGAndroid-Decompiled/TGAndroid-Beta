package defpackage;
public final class a8d {
    public static final a8d c;
    public static final a8d d;
    public static final a8d e;
    public static final a8d f;
    public static final a8d[] h;
    public static final v44 n;
    public final char a;
    public final char b;

    static {
        a8d a8dVar = new a8d("OBJ", 0, '{', '}');
        c = a8dVar;
        a8d a8dVar2 = new a8d("LIST", 1, '[', ']');
        d = a8dVar2;
        a8d a8dVar3 = new a8d("MAP", 2, '{', '}');
        e = a8dVar3;
        a8d a8dVar4 = new a8d("POLY_OBJ", 3, '[', ']');
        f = a8dVar4;
        a8d[] a8dVarArr = {a8dVar, a8dVar2, a8dVar3, a8dVar4};
        h = a8dVarArr;
        n = new v44(a8dVarArr);
    }

    public a8d(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static a8d valueOf(String str) {
        return (a8d) Enum.valueOf(a8d.class, str);
    }

    public static a8d[] values() {
        return (a8d[]) h.clone();
    }
}
