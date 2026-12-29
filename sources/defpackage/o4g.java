package defpackage;
public class o4g {
    public static final k4g c;
    public static final l4g d;
    public static final m4g e;
    public static final o4g[] f;
    public final p4g a;
    public final byte b;
    o4g EF0;
    o4g EF1;
    o4g EF2;

    static {
        o4g o4gVar = new o4g("DOUBLE", 0, p4g.d, 1);
        o4g o4gVar2 = new o4g("FLOAT", 1, p4g.c, 5);
        p4g p4gVar = p4g.b;
        o4g o4gVar3 = new o4g("INT64", 2, p4gVar, 0);
        o4g o4gVar4 = new o4g("UINT64", 3, p4gVar, 0);
        p4g p4gVar2 = p4g.a;
        o4g o4gVar5 = new o4g("INT32", 4, p4gVar2, 0);
        o4g o4gVar6 = new o4g("FIXED64", 5, p4gVar, 1);
        o4g o4gVar7 = new o4g("FIXED32", 6, p4gVar2, 5);
        o4g o4gVar8 = new o4g("BOOL", 7, p4g.e, 0);
        ?? o4gVar9 = new o4g("STRING", 8, p4g.f, 2);
        c = o4gVar9;
        p4g p4gVar3 = p4g.r;
        ?? o4gVar10 = new o4g("GROUP", 9, p4gVar3, 3);
        d = o4gVar10;
        ?? o4gVar11 = new o4g("MESSAGE", 10, p4gVar3, 2);
        e = o4gVar11;
        f = new o4g[]{o4gVar, o4gVar2, o4gVar3, o4gVar4, o4gVar5, o4gVar6, o4gVar7, o4gVar8, o4gVar9, o4gVar10, o4gVar11, new o4g("BYTES", 11, p4g.h, 2), new o4g("UINT32", 12, p4gVar2, 0), new o4g("ENUM", 13, p4g.n, 0), new o4g("SFIXED32", 14, p4gVar2, 5), new o4g("SFIXED64", 15, p4gVar, 1), new o4g("SINT32", 16, p4gVar2, 0), new o4g("SINT64", 17, p4gVar, 0)};
    }

    public o4g(String str, int i, p4g p4gVar, int i2) {
        this.a = p4gVar;
        this.b = i2;
    }

    public static o4g valueOf(String str) {
        return (o4g) Enum.valueOf(o4g.class, str);
    }

    public static o4g[] values() {
        return (o4g[]) f.clone();
    }
}
