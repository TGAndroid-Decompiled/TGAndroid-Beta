package defpackage;
public class erd {
    public static final ard c;
    public static final brd d;
    public static final crd e;
    public static final erd[] f;
    public final frd a;
    public final byte b;
    erd EF0;
    erd EF1;
    erd EF2;

    static {
        erd erdVar = new erd("DOUBLE", 0, frd.d, 1);
        erd erdVar2 = new erd("FLOAT", 1, frd.c, 5);
        frd frdVar = frd.b;
        erd erdVar3 = new erd("INT64", 2, frdVar, 0);
        erd erdVar4 = new erd("UINT64", 3, frdVar, 0);
        frd frdVar2 = frd.a;
        erd erdVar5 = new erd("INT32", 4, frdVar2, 0);
        erd erdVar6 = new erd("FIXED64", 5, frdVar, 1);
        erd erdVar7 = new erd("FIXED32", 6, frdVar2, 5);
        erd erdVar8 = new erd("BOOL", 7, frd.e, 0);
        ?? erdVar9 = new erd("STRING", 8, frd.f, 2);
        c = erdVar9;
        frd frdVar3 = frd.r;
        ?? erdVar10 = new erd("GROUP", 9, frdVar3, 3);
        d = erdVar10;
        ?? erdVar11 = new erd("MESSAGE", 10, frdVar3, 2);
        e = erdVar11;
        f = new erd[]{erdVar, erdVar2, erdVar3, erdVar4, erdVar5, erdVar6, erdVar7, erdVar8, erdVar9, erdVar10, erdVar11, new erd("BYTES", 11, frd.h, 2), new erd("UINT32", 12, frdVar2, 0), new erd("ENUM", 13, frd.n, 0), new erd("SFIXED32", 14, frdVar2, 5), new erd("SFIXED64", 15, frdVar, 1), new erd("SINT32", 16, frdVar2, 0), new erd("SINT64", 17, frdVar, 0)};
    }

    public erd(String str, int i, frd frdVar, int i2) {
        this.a = frdVar;
        this.b = i2;
    }

    public static erd valueOf(String str) {
        return (erd) Enum.valueOf(erd.class, str);
    }

    public static erd[] values() {
        return (erd[]) f.clone();
    }
}
