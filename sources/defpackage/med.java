package defpackage;
public final class med {
    public static final med c;
    public static final med d;
    public static final med e;
    public static final med f;
    public static final med[] h;
    public static final j74 n;
    public final char a;
    public final char b;

    static {
        med medVar = new med("OBJ", 0, '{', '}');
        c = medVar;
        med medVar2 = new med("LIST", 1, '[', ']');
        d = medVar2;
        med medVar3 = new med("MAP", 2, '{', '}');
        e = medVar3;
        med medVar4 = new med("POLY_OBJ", 3, '[', ']');
        f = medVar4;
        med[] medVarArr = {medVar, medVar2, medVar3, medVar4};
        h = medVarArr;
        n = new j74(medVarArr);
    }

    public med(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static med valueOf(String str) {
        return (med) Enum.valueOf(med.class, str);
    }

    public static med[] values() {
        return (med[]) h.clone();
    }
}
