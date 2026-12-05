package defpackage;
public class hbd {
    public static final dbd c;
    public static final ebd d;
    public static final fbd e;
    public static final hbd[] f;
    public final ibd a;
    public final byte b;
    hbd EF0;
    hbd EF1;
    hbd EF2;

    static {
        hbd hbdVar = new hbd("DOUBLE", 0, ibd.d, 1);
        hbd hbdVar2 = new hbd("FLOAT", 1, ibd.c, 5);
        ibd ibdVar = ibd.b;
        hbd hbdVar3 = new hbd("INT64", 2, ibdVar, 0);
        hbd hbdVar4 = new hbd("UINT64", 3, ibdVar, 0);
        ibd ibdVar2 = ibd.a;
        hbd hbdVar5 = new hbd("INT32", 4, ibdVar2, 0);
        hbd hbdVar6 = new hbd("FIXED64", 5, ibdVar, 1);
        hbd hbdVar7 = new hbd("FIXED32", 6, ibdVar2, 5);
        hbd hbdVar8 = new hbd("BOOL", 7, ibd.e, 0);
        ?? hbdVar9 = new hbd("STRING", 8, ibd.f, 2);
        c = hbdVar9;
        ibd ibdVar3 = ibd.r;
        ?? hbdVar10 = new hbd("GROUP", 9, ibdVar3, 3);
        d = hbdVar10;
        ?? hbdVar11 = new hbd("MESSAGE", 10, ibdVar3, 2);
        e = hbdVar11;
        f = new hbd[]{hbdVar, hbdVar2, hbdVar3, hbdVar4, hbdVar5, hbdVar6, hbdVar7, hbdVar8, hbdVar9, hbdVar10, hbdVar11, new hbd("BYTES", 11, ibd.h, 2), new hbd("UINT32", 12, ibdVar2, 0), new hbd("ENUM", 13, ibd.n, 0), new hbd("SFIXED32", 14, ibdVar2, 5), new hbd("SFIXED64", 15, ibdVar, 1), new hbd("SINT32", 16, ibdVar2, 0), new hbd("SINT64", 17, ibdVar, 0)};
    }

    public hbd(String str, int i, ibd ibdVar, int i2) {
        this.a = ibdVar;
        this.b = i2;
    }

    public static hbd valueOf(String str) {
        return (hbd) Enum.valueOf(hbd.class, str);
    }

    public static hbd[] values() {
        return (hbd[]) f.clone();
    }
}
