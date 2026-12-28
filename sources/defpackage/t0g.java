package defpackage;
public class t0g {
    public static final p0g c;
    public static final q0g d;
    public static final r0g e;
    public static final t0g[] f;
    public final u0g a;
    public final byte b;
    t0g EF0;
    t0g EF1;
    t0g EF2;

    static {
        t0g t0gVar = new t0g("DOUBLE", 0, u0g.d, 1);
        t0g t0gVar2 = new t0g("FLOAT", 1, u0g.c, 5);
        u0g u0gVar = u0g.b;
        t0g t0gVar3 = new t0g("INT64", 2, u0gVar, 0);
        t0g t0gVar4 = new t0g("UINT64", 3, u0gVar, 0);
        u0g u0gVar2 = u0g.a;
        t0g t0gVar5 = new t0g("INT32", 4, u0gVar2, 0);
        t0g t0gVar6 = new t0g("FIXED64", 5, u0gVar, 1);
        t0g t0gVar7 = new t0g("FIXED32", 6, u0gVar2, 5);
        t0g t0gVar8 = new t0g("BOOL", 7, u0g.e, 0);
        ?? t0gVar9 = new t0g("STRING", 8, u0g.f, 2);
        c = t0gVar9;
        u0g u0gVar3 = u0g.r;
        ?? t0gVar10 = new t0g("GROUP", 9, u0gVar3, 3);
        d = t0gVar10;
        ?? t0gVar11 = new t0g("MESSAGE", 10, u0gVar3, 2);
        e = t0gVar11;
        f = new t0g[]{t0gVar, t0gVar2, t0gVar3, t0gVar4, t0gVar5, t0gVar6, t0gVar7, t0gVar8, t0gVar9, t0gVar10, t0gVar11, new t0g("BYTES", 11, u0g.h, 2), new t0g("UINT32", 12, u0gVar2, 0), new t0g("ENUM", 13, u0g.n, 0), new t0g("SFIXED32", 14, u0gVar2, 5), new t0g("SFIXED64", 15, u0gVar, 1), new t0g("SINT32", 16, u0gVar2, 0), new t0g("SINT64", 17, u0gVar, 0)};
    }

    public t0g(String str, int i, u0g u0gVar, int i2) {
        this.a = u0gVar;
        this.b = i2;
    }

    public static t0g valueOf(String str) {
        return (t0g) Enum.valueOf(t0g.class, str);
    }

    public static t0g[] values() {
        return (t0g[]) f.clone();
    }
}
