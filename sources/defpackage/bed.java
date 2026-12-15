package defpackage;
public final class bed {
    public static final bed c;
    public static final bed d;
    public static final bed e;
    public static final bed f;
    public static final bed[] h;
    public static final g74 n;
    public final char a;
    public final char b;

    static {
        bed bedVar = new bed("OBJ", 0, '{', '}');
        c = bedVar;
        bed bedVar2 = new bed("LIST", 1, '[', ']');
        d = bedVar2;
        bed bedVar3 = new bed("MAP", 2, '{', '}');
        e = bedVar3;
        bed bedVar4 = new bed("POLY_OBJ", 3, '[', ']');
        f = bedVar4;
        bed[] bedVarArr = {bedVar, bedVar2, bedVar3, bedVar4};
        h = bedVarArr;
        n = new g74(bedVarArr);
    }

    public bed(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static bed valueOf(String str) {
        return (bed) Enum.valueOf(bed.class, str);
    }

    public static bed[] values() {
        return (bed[]) h.clone();
    }
}
