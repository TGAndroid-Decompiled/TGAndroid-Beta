package defpackage;
public class dcg {
    public static final zbg c;
    public static final acg d;
    public static final bcg e;
    public static final dcg[] f;
    public final ecg a;
    public final byte b;
    dcg EF0;
    dcg EF1;
    dcg EF2;

    static {
        dcg dcgVar = new dcg("DOUBLE", 0, ecg.d, 1);
        dcg dcgVar2 = new dcg("FLOAT", 1, ecg.c, 5);
        ecg ecgVar = ecg.b;
        dcg dcgVar3 = new dcg("INT64", 2, ecgVar, 0);
        dcg dcgVar4 = new dcg("UINT64", 3, ecgVar, 0);
        ecg ecgVar2 = ecg.a;
        dcg dcgVar5 = new dcg("INT32", 4, ecgVar2, 0);
        dcg dcgVar6 = new dcg("FIXED64", 5, ecgVar, 1);
        dcg dcgVar7 = new dcg("FIXED32", 6, ecgVar2, 5);
        dcg dcgVar8 = new dcg("BOOL", 7, ecg.e, 0);
        ?? dcgVar9 = new dcg("STRING", 8, ecg.f, 2);
        c = dcgVar9;
        ecg ecgVar3 = ecg.r;
        ?? dcgVar10 = new dcg("GROUP", 9, ecgVar3, 3);
        d = dcgVar10;
        ?? dcgVar11 = new dcg("MESSAGE", 10, ecgVar3, 2);
        e = dcgVar11;
        f = new dcg[]{dcgVar, dcgVar2, dcgVar3, dcgVar4, dcgVar5, dcgVar6, dcgVar7, dcgVar8, dcgVar9, dcgVar10, dcgVar11, new dcg("BYTES", 11, ecg.h, 2), new dcg("UINT32", 12, ecgVar2, 0), new dcg("ENUM", 13, ecg.n, 0), new dcg("SFIXED32", 14, ecgVar2, 5), new dcg("SFIXED64", 15, ecgVar, 1), new dcg("SINT32", 16, ecgVar2, 0), new dcg("SINT64", 17, ecgVar, 0)};
    }

    public dcg(String str, int i, ecg ecgVar, int i2) {
        this.a = ecgVar;
        this.b = i2;
    }

    public static dcg valueOf(String str) {
        return (dcg) Enum.valueOf(dcg.class, str);
    }

    public static dcg[] values() {
        return (dcg[]) f.clone();
    }
}
