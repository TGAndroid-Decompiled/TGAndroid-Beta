package defpackage;
public final class fqd {
    public static final fqd c;
    public static final fqd d;
    public static final fqd e;
    public static final fqd f;
    public static final fqd[] h;
    public static final jb4 n;
    public final char a;
    public final char b;

    static {
        fqd fqdVar = new fqd("OBJ", 0, '{', '}');
        c = fqdVar;
        fqd fqdVar2 = new fqd("LIST", 1, '[', ']');
        d = fqdVar2;
        fqd fqdVar3 = new fqd("MAP", 2, '{', '}');
        e = fqdVar3;
        fqd fqdVar4 = new fqd("POLY_OBJ", 3, '[', ']');
        f = fqdVar4;
        fqd[] fqdVarArr = {fqdVar, fqdVar2, fqdVar3, fqdVar4};
        h = fqdVarArr;
        n = new jb4(fqdVarArr);
    }

    public fqd(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static fqd valueOf(String str) {
        return (fqd) Enum.valueOf(fqd.class, str);
    }

    public static fqd[] values() {
        return (fqd[]) h.clone();
    }
}
