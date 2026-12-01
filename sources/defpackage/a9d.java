package defpackage;
public final class a9d {
    public static final a9d c;
    public static final a9d d;
    public static final a9d e;
    public static final a9d f;
    public static final a9d[] h;
    public static final q54 n;
    public final char a;
    public final char b;

    static {
        a9d a9dVar = new a9d("OBJ", 0, '{', '}');
        c = a9dVar;
        a9d a9dVar2 = new a9d("LIST", 1, '[', ']');
        d = a9dVar2;
        a9d a9dVar3 = new a9d("MAP", 2, '{', '}');
        e = a9dVar3;
        a9d a9dVar4 = new a9d("POLY_OBJ", 3, '[', ']');
        f = a9dVar4;
        a9d[] a9dVarArr = {a9dVar, a9dVar2, a9dVar3, a9dVar4};
        h = a9dVarArr;
        n = new q54(a9dVarArr);
    }

    public a9d(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static a9d valueOf(String str) {
        return (a9d) Enum.valueOf(a9d.class, str);
    }

    public static a9d[] values() {
        return (a9d[]) h.clone();
    }
}
