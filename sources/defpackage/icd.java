package defpackage;
public final class icd {
    public static final icd c;
    public static final icd d;
    public static final icd e;
    public static final icd f;
    public static final icd[] h;
    public static final r64 n;
    public final char a;
    public final char b;

    static {
        icd icdVar = new icd("OBJ", 0, '{', '}');
        c = icdVar;
        icd icdVar2 = new icd("LIST", 1, '[', ']');
        d = icdVar2;
        icd icdVar3 = new icd("MAP", 2, '{', '}');
        e = icdVar3;
        icd icdVar4 = new icd("POLY_OBJ", 3, '[', ']');
        f = icdVar4;
        icd[] icdVarArr = {icdVar, icdVar2, icdVar3, icdVar4};
        h = icdVarArr;
        n = new r64(icdVarArr);
    }

    public icd(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static icd valueOf(String str) {
        return (icd) Enum.valueOf(icd.class, str);
    }

    public static icd[] values() {
        return (icd[]) h.clone();
    }
}
