package defpackage;
public final class ord {
    public static final ord c;
    public static final ord d;
    public static final ord e;
    public static final ord f;
    public static final ord[] h;
    public static final lb4 n;
    public final char a;
    public final char b;

    static {
        ord ordVar = new ord("OBJ", 0, '{', '}');
        c = ordVar;
        ord ordVar2 = new ord("LIST", 1, '[', ']');
        d = ordVar2;
        ord ordVar3 = new ord("MAP", 2, '{', '}');
        e = ordVar3;
        ord ordVar4 = new ord("POLY_OBJ", 3, '[', ']');
        f = ordVar4;
        ord[] ordVarArr = {ordVar, ordVar2, ordVar3, ordVar4};
        h = ordVarArr;
        n = new lb4(ordVarArr);
    }

    public ord(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static ord valueOf(String str) {
        return (ord) Enum.valueOf(ord.class, str);
    }

    public static ord[] values() {
        return (ord[]) h.clone();
    }
}
