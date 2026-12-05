package defpackage;
public final class rbd {
    public static final rbd c;
    public static final rbd d;
    public static final rbd e;
    public static final rbd f;
    public static final rbd[] h;
    public static final l64 n;
    public final char a;
    public final char b;

    static {
        rbd rbdVar = new rbd("OBJ", 0, '{', '}');
        c = rbdVar;
        rbd rbdVar2 = new rbd("LIST", 1, '[', ']');
        d = rbdVar2;
        rbd rbdVar3 = new rbd("MAP", 2, '{', '}');
        e = rbdVar3;
        rbd rbdVar4 = new rbd("POLY_OBJ", 3, '[', ']');
        f = rbdVar4;
        rbd[] rbdVarArr = {rbdVar, rbdVar2, rbdVar3, rbdVar4};
        h = rbdVarArr;
        n = new l64(rbdVarArr);
    }

    public rbd(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static rbd valueOf(String str) {
        return (rbd) Enum.valueOf(rbd.class, str);
    }

    public static rbd[] values() {
        return (rbd[]) h.clone();
    }
}
