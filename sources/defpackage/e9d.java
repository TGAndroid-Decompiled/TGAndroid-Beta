package defpackage;
public final class e9d {
    public static final e9d c;
    public static final e9d d;
    public static final e9d e;
    public static final e9d f;
    public static final e9d[] h;
    public static final q54 n;
    public final char a;
    public final char b;

    static {
        e9d e9dVar = new e9d("OBJ", 0, '{', '}');
        c = e9dVar;
        e9d e9dVar2 = new e9d("LIST", 1, '[', ']');
        d = e9dVar2;
        e9d e9dVar3 = new e9d("MAP", 2, '{', '}');
        e = e9dVar3;
        e9d e9dVar4 = new e9d("POLY_OBJ", 3, '[', ']');
        f = e9dVar4;
        e9d[] e9dVarArr = {e9dVar, e9dVar2, e9dVar3, e9dVar4};
        h = e9dVarArr;
        n = new q54(e9dVarArr);
    }

    public e9d(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static e9d valueOf(String str) {
        return (e9d) Enum.valueOf(e9d.class, str);
    }

    public static e9d[] values() {
        return (e9d[]) h.clone();
    }
}
