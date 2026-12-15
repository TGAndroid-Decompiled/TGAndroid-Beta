package defpackage;
public final class ked {
    public static final ked c;
    public static final ked d;
    public static final ked e;
    public static final ked f;
    public static final ked[] h;
    public static final i74 n;
    public final char a;
    public final char b;

    static {
        ked kedVar = new ked("OBJ", 0, '{', '}');
        c = kedVar;
        ked kedVar2 = new ked("LIST", 1, '[', ']');
        d = kedVar2;
        ked kedVar3 = new ked("MAP", 2, '{', '}');
        e = kedVar3;
        ked kedVar4 = new ked("POLY_OBJ", 3, '[', ']');
        f = kedVar4;
        ked[] kedVarArr = {kedVar, kedVar2, kedVar3, kedVar4};
        h = kedVarArr;
        n = new i74(kedVarArr);
    }

    public ked(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static ked valueOf(String str) {
        return (ked) Enum.valueOf(ked.class, str);
    }

    public static ked[] values() {
        return (ked[]) h.clone();
    }
}
