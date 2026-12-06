package defpackage;
public class nbd {
    public static final jbd c;
    public static final kbd d;
    public static final lbd e;
    public static final nbd[] f;
    public final obd a;
    public final byte b;
    nbd EF0;
    nbd EF1;
    nbd EF2;

    static {
        nbd nbdVar = new nbd("DOUBLE", 0, obd.d, 1);
        nbd nbdVar2 = new nbd("FLOAT", 1, obd.c, 5);
        obd obdVar = obd.b;
        nbd nbdVar3 = new nbd("INT64", 2, obdVar, 0);
        nbd nbdVar4 = new nbd("UINT64", 3, obdVar, 0);
        obd obdVar2 = obd.a;
        nbd nbdVar5 = new nbd("INT32", 4, obdVar2, 0);
        nbd nbdVar6 = new nbd("FIXED64", 5, obdVar, 1);
        nbd nbdVar7 = new nbd("FIXED32", 6, obdVar2, 5);
        nbd nbdVar8 = new nbd("BOOL", 7, obd.e, 0);
        ?? nbdVar9 = new nbd("STRING", 8, obd.f, 2);
        c = nbdVar9;
        obd obdVar3 = obd.r;
        ?? nbdVar10 = new nbd("GROUP", 9, obdVar3, 3);
        d = nbdVar10;
        ?? nbdVar11 = new nbd("MESSAGE", 10, obdVar3, 2);
        e = nbdVar11;
        f = new nbd[]{nbdVar, nbdVar2, nbdVar3, nbdVar4, nbdVar5, nbdVar6, nbdVar7, nbdVar8, nbdVar9, nbdVar10, nbdVar11, new nbd("BYTES", 11, obd.h, 2), new nbd("UINT32", 12, obdVar2, 0), new nbd("ENUM", 13, obd.n, 0), new nbd("SFIXED32", 14, obdVar2, 5), new nbd("SFIXED64", 15, obdVar, 1), new nbd("SINT32", 16, obdVar2, 0), new nbd("SINT64", 17, obdVar, 0)};
    }

    public nbd(String str, int i, obd obdVar, int i2) {
        this.a = obdVar;
        this.b = i2;
    }

    public static nbd valueOf(String str) {
        return (nbd) Enum.valueOf(nbd.class, str);
    }

    public static nbd[] values() {
        return (nbd[]) f.clone();
    }
}
