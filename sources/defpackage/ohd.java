package defpackage;
public class ohd {
    public static final khd c;
    public static final lhd d;
    public static final mhd e;
    public static final ohd[] f;
    public final phd a;
    public final byte b;
    ohd EF0;
    ohd EF1;
    ohd EF2;

    static {
        ohd ohdVar = new ohd("DOUBLE", 0, phd.d, 1);
        ohd ohdVar2 = new ohd("FLOAT", 1, phd.c, 5);
        phd phdVar = phd.b;
        ohd ohdVar3 = new ohd("INT64", 2, phdVar, 0);
        ohd ohdVar4 = new ohd("UINT64", 3, phdVar, 0);
        phd phdVar2 = phd.a;
        ohd ohdVar5 = new ohd("INT32", 4, phdVar2, 0);
        ohd ohdVar6 = new ohd("FIXED64", 5, phdVar, 1);
        ohd ohdVar7 = new ohd("FIXED32", 6, phdVar2, 5);
        ohd ohdVar8 = new ohd("BOOL", 7, phd.e, 0);
        ?? ohdVar9 = new ohd("STRING", 8, phd.f, 2);
        c = ohdVar9;
        phd phdVar3 = phd.r;
        ?? ohdVar10 = new ohd("GROUP", 9, phdVar3, 3);
        d = ohdVar10;
        ?? ohdVar11 = new ohd("MESSAGE", 10, phdVar3, 2);
        e = ohdVar11;
        f = new ohd[]{ohdVar, ohdVar2, ohdVar3, ohdVar4, ohdVar5, ohdVar6, ohdVar7, ohdVar8, ohdVar9, ohdVar10, ohdVar11, new ohd("BYTES", 11, phd.h, 2), new ohd("UINT32", 12, phdVar2, 0), new ohd("ENUM", 13, phd.n, 0), new ohd("SFIXED32", 14, phdVar2, 5), new ohd("SFIXED64", 15, phdVar, 1), new ohd("SINT32", 16, phdVar2, 0), new ohd("SINT64", 17, phdVar, 0)};
    }

    public ohd(String str, int i, phd phdVar, int i2) {
        this.a = phdVar;
        this.b = i2;
    }

    public static ohd valueOf(String str) {
        return (ohd) Enum.valueOf(ohd.class, str);
    }

    public static ohd[] values() {
        return (ohd[]) f.clone();
    }
}
