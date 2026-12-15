package defpackage;
public class aed {
    public static final wdd c;
    public static final xdd d;
    public static final ydd e;
    public static final aed[] f;
    public final bed a;
    public final byte b;
    aed EF0;
    aed EF1;
    aed EF2;

    static {
        aed aedVar = new aed("DOUBLE", 0, bed.d, 1);
        aed aedVar2 = new aed("FLOAT", 1, bed.c, 5);
        bed bedVar = bed.b;
        aed aedVar3 = new aed("INT64", 2, bedVar, 0);
        aed aedVar4 = new aed("UINT64", 3, bedVar, 0);
        bed bedVar2 = bed.a;
        aed aedVar5 = new aed("INT32", 4, bedVar2, 0);
        aed aedVar6 = new aed("FIXED64", 5, bedVar, 1);
        aed aedVar7 = new aed("FIXED32", 6, bedVar2, 5);
        aed aedVar8 = new aed("BOOL", 7, bed.e, 0);
        ?? aedVar9 = new aed("STRING", 8, bed.f, 2);
        c = aedVar9;
        bed bedVar3 = bed.r;
        ?? aedVar10 = new aed("GROUP", 9, bedVar3, 3);
        d = aedVar10;
        ?? aedVar11 = new aed("MESSAGE", 10, bedVar3, 2);
        e = aedVar11;
        f = new aed[]{aedVar, aedVar2, aedVar3, aedVar4, aedVar5, aedVar6, aedVar7, aedVar8, aedVar9, aedVar10, aedVar11, new aed("BYTES", 11, bed.h, 2), new aed("UINT32", 12, bedVar2, 0), new aed("ENUM", 13, bed.n, 0), new aed("SFIXED32", 14, bedVar2, 5), new aed("SFIXED64", 15, bedVar, 1), new aed("SINT32", 16, bedVar2, 0), new aed("SINT64", 17, bedVar, 0)};
    }

    public aed(String str, int i, bed bedVar, int i2) {
        this.a = bedVar;
        this.b = i2;
    }

    public static aed valueOf(String str) {
        return (aed) Enum.valueOf(aed.class, str);
    }

    public static aed[] values() {
        return (aed[]) f.clone();
    }
}
