package defpackage;
public class gcd {
    public static final ccd c;
    public static final dcd d;
    public static final ecd e;
    public static final gcd[] f;
    public final hcd a;
    public final byte b;
    gcd EF0;
    gcd EF1;
    gcd EF2;

    static {
        gcd gcdVar = new gcd("DOUBLE", 0, hcd.d, 1);
        gcd gcdVar2 = new gcd("FLOAT", 1, hcd.c, 5);
        hcd hcdVar = hcd.b;
        gcd gcdVar3 = new gcd("INT64", 2, hcdVar, 0);
        gcd gcdVar4 = new gcd("UINT64", 3, hcdVar, 0);
        hcd hcdVar2 = hcd.a;
        gcd gcdVar5 = new gcd("INT32", 4, hcdVar2, 0);
        gcd gcdVar6 = new gcd("FIXED64", 5, hcdVar, 1);
        gcd gcdVar7 = new gcd("FIXED32", 6, hcdVar2, 5);
        gcd gcdVar8 = new gcd("BOOL", 7, hcd.e, 0);
        ?? gcdVar9 = new gcd("STRING", 8, hcd.f, 2);
        c = gcdVar9;
        hcd hcdVar3 = hcd.r;
        ?? gcdVar10 = new gcd("GROUP", 9, hcdVar3, 3);
        d = gcdVar10;
        ?? gcdVar11 = new gcd("MESSAGE", 10, hcdVar3, 2);
        e = gcdVar11;
        f = new gcd[]{gcdVar, gcdVar2, gcdVar3, gcdVar4, gcdVar5, gcdVar6, gcdVar7, gcdVar8, gcdVar9, gcdVar10, gcdVar11, new gcd("BYTES", 11, hcd.h, 2), new gcd("UINT32", 12, hcdVar2, 0), new gcd("ENUM", 13, hcd.n, 0), new gcd("SFIXED32", 14, hcdVar2, 5), new gcd("SFIXED64", 15, hcdVar, 1), new gcd("SINT32", 16, hcdVar2, 0), new gcd("SINT64", 17, hcdVar, 0)};
    }

    public gcd(String str, int i, hcd hcdVar, int i2) {
        this.a = hcdVar;
        this.b = i2;
    }

    public static gcd valueOf(String str) {
        return (gcd) Enum.valueOf(gcd.class, str);
    }

    public static gcd[] values() {
        return (gcd[]) f.clone();
    }
}
