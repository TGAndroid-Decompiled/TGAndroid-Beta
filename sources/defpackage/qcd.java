package defpackage;
public final class qcd {
    public static final qcd c;
    public static final qcd d;
    public static final qcd e;
    public static final qcd f;
    public static final qcd[] h;
    public static final t64 n;
    public final char a;
    public final char b;

    static {
        qcd qcdVar = new qcd("OBJ", 0, '{', '}');
        c = qcdVar;
        qcd qcdVar2 = new qcd("LIST", 1, '[', ']');
        d = qcdVar2;
        qcd qcdVar3 = new qcd("MAP", 2, '{', '}');
        e = qcdVar3;
        qcd qcdVar4 = new qcd("POLY_OBJ", 3, '[', ']');
        f = qcdVar4;
        qcd[] qcdVarArr = {qcdVar, qcdVar2, qcdVar3, qcdVar4};
        h = qcdVarArr;
        n = new t64(qcdVarArr);
    }

    public qcd(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static qcd valueOf(String str) {
        return (qcd) Enum.valueOf(qcd.class, str);
    }

    public static qcd[] values() {
        return (qcd[]) h.clone();
    }
}
