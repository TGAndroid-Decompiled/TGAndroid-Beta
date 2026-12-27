package defpackage;
public final class taf {
    public static final taf c;
    public static final taf d;
    public static final taf e;
    public static final taf f;
    public static final taf[] h;
    public static final fb4 n;
    public final char a;
    public final char b;

    static {
        taf tafVar = new taf("OBJ", 0, '{', '}');
        c = tafVar;
        taf tafVar2 = new taf("LIST", 1, '[', ']');
        d = tafVar2;
        taf tafVar3 = new taf("MAP", 2, '{', '}');
        e = tafVar3;
        taf tafVar4 = new taf("POLY_OBJ", 3, '[', ']');
        f = tafVar4;
        taf[] tafVarArr = {tafVar, tafVar2, tafVar3, tafVar4};
        h = tafVarArr;
        n = new fb4(tafVarArr);
    }

    public taf(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static taf valueOf(String str) {
        return (taf) Enum.valueOf(taf.class, str);
    }

    public static taf[] values() {
        return (taf[]) h.clone();
    }
}
