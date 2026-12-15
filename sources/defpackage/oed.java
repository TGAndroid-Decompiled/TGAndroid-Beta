package defpackage;
public final class oed {
    public static final oed c;
    public static final oed d;
    public static final oed e;
    public static final oed f;
    public static final oed[] h;
    public static final j74 n;
    public final char a;
    public final char b;

    static {
        oed oedVar = new oed("OBJ", 0, '{', '}');
        c = oedVar;
        oed oedVar2 = new oed("LIST", 1, '[', ']');
        d = oedVar2;
        oed oedVar3 = new oed("MAP", 2, '{', '}');
        e = oedVar3;
        oed oedVar4 = new oed("POLY_OBJ", 3, '[', ']');
        f = oedVar4;
        oed[] oedVarArr = {oedVar, oedVar2, oedVar3, oedVar4};
        h = oedVarArr;
        n = new j74(oedVarArr);
    }

    public oed(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static oed valueOf(String str) {
        return (oed) Enum.valueOf(oed.class, str);
    }

    public static oed[] values() {
        return (oed[]) h.clone();
    }
}
