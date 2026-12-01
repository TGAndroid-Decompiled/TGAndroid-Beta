package defpackage;
public final class d9d {
    public static final d9d c;
    public static final d9d d;
    public static final d9d e;
    public static final d9d f;
    public static final d9d[] h;
    public static final r54 n;
    public final char a;
    public final char b;

    static {
        d9d d9dVar = new d9d("OBJ", 0, '{', '}');
        c = d9dVar;
        d9d d9dVar2 = new d9d("LIST", 1, '[', ']');
        d = d9dVar2;
        d9d d9dVar3 = new d9d("MAP", 2, '{', '}');
        e = d9dVar3;
        d9d d9dVar4 = new d9d("POLY_OBJ", 3, '[', ']');
        f = d9dVar4;
        d9d[] d9dVarArr = {d9dVar, d9dVar2, d9dVar3, d9dVar4};
        h = d9dVarArr;
        n = new r54(d9dVarArr);
    }

    public d9d(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static d9d valueOf(String str) {
        return (d9d) Enum.valueOf(d9d.class, str);
    }

    public static d9d[] values() {
        return (d9d[]) h.clone();
    }
}
