package defpackage;
public final class fvd {
    public static final fvd b;
    public static final fvd c;
    public static final fvd d;
    public static final fvd e;
    public static final fvd f;
    public static final fvd h;
    public static final fvd n;
    public static final fvd r;
    public static final fvd s;
    public static final fvd[] w;
    public static final fvd[] x;
    public final byte a;
    fvd EF0;

    static {
        wyd wydVar = wyd.DOUBLE;
        fvd fvdVar = new fvd("DOUBLE", 0, 0, 1, wydVar);
        wyd wydVar2 = wyd.FLOAT;
        fvd fvdVar2 = new fvd("FLOAT", 1, 1, 1, wydVar2);
        wyd wydVar3 = wyd.LONG;
        fvd fvdVar3 = new fvd("INT64", 2, 2, 1, wydVar3);
        fvd fvdVar4 = new fvd("UINT64", 3, 3, 1, wydVar3);
        wyd wydVar4 = wyd.INT;
        fvd fvdVar5 = new fvd("INT32", 4, 4, 1, wydVar4);
        fvd fvdVar6 = new fvd("FIXED64", 5, 5, 1, wydVar3);
        fvd fvdVar7 = new fvd("FIXED32", 6, 6, 1, wydVar4);
        wyd wydVar5 = wyd.BOOLEAN;
        fvd fvdVar8 = new fvd("BOOL", 7, 7, 1, wydVar5);
        wyd wydVar6 = wyd.STRING;
        fvd fvdVar9 = new fvd("STRING", 8, 8, 1, wydVar6);
        wyd wydVar7 = wyd.MESSAGE;
        fvd fvdVar10 = new fvd("MESSAGE", 9, 9, 1, wydVar7);
        b = fvdVar10;
        wyd wydVar8 = wyd.BYTE_STRING;
        fvd fvdVar11 = new fvd("BYTES", 10, 10, 1, wydVar8);
        fvd fvdVar12 = new fvd("UINT32", 11, 11, 1, wydVar4);
        wyd wydVar9 = wyd.ENUM;
        fvd fvdVar13 = new fvd("ENUM", 12, 12, 1, wydVar9);
        c = fvdVar13;
        fvd fvdVar14 = new fvd("SFIXED32", 13, 13, 1, wydVar4);
        fvd fvdVar15 = new fvd("SFIXED64", 14, 14, 1, wydVar3);
        fvd fvdVar16 = new fvd("SINT32", 15, 15, 1, wydVar4);
        fvd fvdVar17 = new fvd("SINT64", 16, 16, 1, wydVar3);
        fvd fvdVar18 = new fvd("GROUP", 17, 17, 1, wydVar7);
        d = fvdVar18;
        fvd fvdVar19 = new fvd("DOUBLE_LIST", 18, 18, 2, wydVar);
        e = fvdVar19;
        fvd fvdVar20 = new fvd("FLOAT_LIST", 19, 19, 2, wydVar2);
        fvd fvdVar21 = new fvd("INT64_LIST", 20, 20, 2, wydVar3);
        fvd fvdVar22 = new fvd("UINT64_LIST", 21, 21, 2, wydVar3);
        fvd fvdVar23 = new fvd("INT32_LIST", 22, 22, 2, wydVar4);
        fvd fvdVar24 = new fvd("FIXED64_LIST", 23, 23, 2, wydVar3);
        fvd fvdVar25 = new fvd("FIXED32_LIST", 24, 24, 2, wydVar4);
        fvd fvdVar26 = new fvd("BOOL_LIST", 25, 25, 2, wydVar5);
        fvd fvdVar27 = new fvd("STRING_LIST", 26, 26, 2, wydVar6);
        fvd fvdVar28 = new fvd("MESSAGE_LIST", 27, 27, 2, wydVar7);
        f = fvdVar28;
        fvd fvdVar29 = new fvd("BYTES_LIST", 28, 28, 2, wydVar8);
        fvd fvdVar30 = new fvd("UINT32_LIST", 29, 29, 2, wydVar4);
        fvd fvdVar31 = new fvd("ENUM_LIST", 30, 30, 2, wydVar9);
        h = fvdVar31;
        fvd fvdVar32 = new fvd("SFIXED32_LIST", 31, 31, 2, wydVar4);
        fvd fvdVar33 = new fvd("SFIXED64_LIST", 32, 32, 2, wydVar3);
        fvd fvdVar34 = new fvd("SINT32_LIST", 33, 33, 2, wydVar4);
        fvd fvdVar35 = new fvd("SINT64_LIST", 34, 34, 2, wydVar3);
        fvd fvdVar36 = new fvd("DOUBLE_LIST_PACKED", 35, 35, 3, wydVar);
        fvd fvdVar37 = new fvd("FLOAT_LIST_PACKED", 36, 36, 3, wydVar2);
        fvd fvdVar38 = new fvd("INT64_LIST_PACKED", 37, 37, 3, wydVar3);
        fvd fvdVar39 = new fvd("UINT64_LIST_PACKED", 38, 38, 3, wydVar3);
        fvd fvdVar40 = new fvd("INT32_LIST_PACKED", 39, 39, 3, wydVar4);
        fvd fvdVar41 = new fvd("FIXED64_LIST_PACKED", 40, 40, 3, wydVar3);
        fvd fvdVar42 = new fvd("FIXED32_LIST_PACKED", 41, 41, 3, wydVar4);
        fvd fvdVar43 = new fvd("BOOL_LIST_PACKED", 42, 42, 3, wydVar5);
        fvd fvdVar44 = new fvd("UINT32_LIST_PACKED", 43, 43, 3, wydVar4);
        fvd fvdVar45 = new fvd("ENUM_LIST_PACKED", 44, 44, 3, wydVar9);
        n = fvdVar45;
        fvd fvdVar46 = new fvd("SFIXED32_LIST_PACKED", 45, 45, 3, wydVar4);
        fvd fvdVar47 = new fvd("SFIXED64_LIST_PACKED", 46, 46, 3, wydVar3);
        fvd fvdVar48 = new fvd("SINT32_LIST_PACKED", 47, 47, 3, wydVar4);
        fvd fvdVar49 = new fvd("SINT64_LIST_PACKED", 48, 48, 3, wydVar3);
        fvd fvdVar50 = new fvd("GROUP_LIST", 49, 49, 2, wydVar7);
        r = fvdVar50;
        fvd fvdVar51 = new fvd("MAP", 50, 50, 4, wyd.VOID);
        s = fvdVar51;
        x = new fvd[]{fvdVar, fvdVar2, fvdVar3, fvdVar4, fvdVar5, fvdVar6, fvdVar7, fvdVar8, fvdVar9, fvdVar10, fvdVar11, fvdVar12, fvdVar13, fvdVar14, fvdVar15, fvdVar16, fvdVar17, fvdVar18, fvdVar19, fvdVar20, fvdVar21, fvdVar22, fvdVar23, fvdVar24, fvdVar25, fvdVar26, fvdVar27, fvdVar28, fvdVar29, fvdVar30, fvdVar31, fvdVar32, fvdVar33, fvdVar34, fvdVar35, fvdVar36, fvdVar37, fvdVar38, fvdVar39, fvdVar40, fvdVar41, fvdVar42, fvdVar43, fvdVar44, fvdVar45, fvdVar46, fvdVar47, fvdVar48, fvdVar49, fvdVar50, fvdVar51};
        fvd[] values = values();
        w = new fvd[values.length];
        for (fvd fvdVar52 : values) {
            w[fvdVar52.a] = fvdVar52;
        }
    }

    public fvd(String str, int i, int i2, int i3, wyd wydVar) {
        this.a = i2;
        int i4 = mvd.a[zr8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = wydVar.a;
        }
        if (i3 == 1) {
            int i5 = mvd.b[wydVar.ordinal()];
        }
    }

    public static fvd[] values() {
        return (fvd[]) x.clone();
    }
}
