package defpackage;
public class rdd {
    public static final ndd c;
    public static final odd d;
    public static final pdd e;
    public static final rdd[] f;
    public final sdd a;
    public final byte b;
    rdd EF0;
    rdd EF1;
    rdd EF2;

    static {
        rdd rddVar = new rdd("DOUBLE", 0, sdd.d, 1);
        rdd rddVar2 = new rdd("FLOAT", 1, sdd.c, 5);
        sdd sddVar = sdd.b;
        rdd rddVar3 = new rdd("INT64", 2, sddVar, 0);
        rdd rddVar4 = new rdd("UINT64", 3, sddVar, 0);
        sdd sddVar2 = sdd.a;
        rdd rddVar5 = new rdd("INT32", 4, sddVar2, 0);
        rdd rddVar6 = new rdd("FIXED64", 5, sddVar, 1);
        rdd rddVar7 = new rdd("FIXED32", 6, sddVar2, 5);
        rdd rddVar8 = new rdd("BOOL", 7, sdd.e, 0);
        ?? rddVar9 = new rdd("STRING", 8, sdd.f, 2);
        c = rddVar9;
        sdd sddVar3 = sdd.r;
        ?? rddVar10 = new rdd("GROUP", 9, sddVar3, 3);
        d = rddVar10;
        ?? rddVar11 = new rdd("MESSAGE", 10, sddVar3, 2);
        e = rddVar11;
        f = new rdd[]{rddVar, rddVar2, rddVar3, rddVar4, rddVar5, rddVar6, rddVar7, rddVar8, rddVar9, rddVar10, rddVar11, new rdd("BYTES", 11, sdd.h, 2), new rdd("UINT32", 12, sddVar2, 0), new rdd("ENUM", 13, sdd.n, 0), new rdd("SFIXED32", 14, sddVar2, 5), new rdd("SFIXED64", 15, sddVar, 1), new rdd("SINT32", 16, sddVar2, 0), new rdd("SINT64", 17, sddVar, 0)};
    }

    public rdd(String str, int i, sdd sddVar, int i2) {
        this.a = sddVar;
        this.b = i2;
    }

    public static rdd valueOf(String str) {
        return (rdd) Enum.valueOf(rdd.class, str);
    }

    public static rdd[] values() {
        return (rdd[]) f.clone();
    }
}
