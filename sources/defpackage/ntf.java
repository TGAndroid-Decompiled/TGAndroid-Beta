package defpackage;
public final class ntf {
    public static final ntf b;
    public static final ntf c;
    public static final ntf d;
    public static final ntf e;
    public static final ntf f;
    public static final ntf h;
    public static final ntf n;
    public static final ntf r;
    public static final ntf s;
    public static final ntf[] w;
    public static final ntf[] x;
    public final byte a;
    ntf EF0;

    static {
        fxf fxfVar = fxf.DOUBLE;
        ntf ntfVar = new ntf("DOUBLE", 0, 0, 1, fxfVar);
        fxf fxfVar2 = fxf.FLOAT;
        ntf ntfVar2 = new ntf("FLOAT", 1, 1, 1, fxfVar2);
        fxf fxfVar3 = fxf.LONG;
        ntf ntfVar3 = new ntf("INT64", 2, 2, 1, fxfVar3);
        ntf ntfVar4 = new ntf("UINT64", 3, 3, 1, fxfVar3);
        fxf fxfVar4 = fxf.INT;
        ntf ntfVar5 = new ntf("INT32", 4, 4, 1, fxfVar4);
        ntf ntfVar6 = new ntf("FIXED64", 5, 5, 1, fxfVar3);
        ntf ntfVar7 = new ntf("FIXED32", 6, 6, 1, fxfVar4);
        fxf fxfVar5 = fxf.BOOLEAN;
        ntf ntfVar8 = new ntf("BOOL", 7, 7, 1, fxfVar5);
        fxf fxfVar6 = fxf.STRING;
        ntf ntfVar9 = new ntf("STRING", 8, 8, 1, fxfVar6);
        fxf fxfVar7 = fxf.MESSAGE;
        ntf ntfVar10 = new ntf("MESSAGE", 9, 9, 1, fxfVar7);
        b = ntfVar10;
        fxf fxfVar8 = fxf.BYTE_STRING;
        ntf ntfVar11 = new ntf("BYTES", 10, 10, 1, fxfVar8);
        ntf ntfVar12 = new ntf("UINT32", 11, 11, 1, fxfVar4);
        fxf fxfVar9 = fxf.ENUM;
        ntf ntfVar13 = new ntf("ENUM", 12, 12, 1, fxfVar9);
        c = ntfVar13;
        ntf ntfVar14 = new ntf("SFIXED32", 13, 13, 1, fxfVar4);
        ntf ntfVar15 = new ntf("SFIXED64", 14, 14, 1, fxfVar3);
        ntf ntfVar16 = new ntf("SINT32", 15, 15, 1, fxfVar4);
        ntf ntfVar17 = new ntf("SINT64", 16, 16, 1, fxfVar3);
        ntf ntfVar18 = new ntf("GROUP", 17, 17, 1, fxfVar7);
        d = ntfVar18;
        ntf ntfVar19 = new ntf("DOUBLE_LIST", 18, 18, 2, fxfVar);
        e = ntfVar19;
        ntf ntfVar20 = new ntf("FLOAT_LIST", 19, 19, 2, fxfVar2);
        ntf ntfVar21 = new ntf("INT64_LIST", 20, 20, 2, fxfVar3);
        ntf ntfVar22 = new ntf("UINT64_LIST", 21, 21, 2, fxfVar3);
        ntf ntfVar23 = new ntf("INT32_LIST", 22, 22, 2, fxfVar4);
        ntf ntfVar24 = new ntf("FIXED64_LIST", 23, 23, 2, fxfVar3);
        ntf ntfVar25 = new ntf("FIXED32_LIST", 24, 24, 2, fxfVar4);
        ntf ntfVar26 = new ntf("BOOL_LIST", 25, 25, 2, fxfVar5);
        ntf ntfVar27 = new ntf("STRING_LIST", 26, 26, 2, fxfVar6);
        ntf ntfVar28 = new ntf("MESSAGE_LIST", 27, 27, 2, fxfVar7);
        f = ntfVar28;
        ntf ntfVar29 = new ntf("BYTES_LIST", 28, 28, 2, fxfVar8);
        ntf ntfVar30 = new ntf("UINT32_LIST", 29, 29, 2, fxfVar4);
        ntf ntfVar31 = new ntf("ENUM_LIST", 30, 30, 2, fxfVar9);
        h = ntfVar31;
        ntf ntfVar32 = new ntf("SFIXED32_LIST", 31, 31, 2, fxfVar4);
        ntf ntfVar33 = new ntf("SFIXED64_LIST", 32, 32, 2, fxfVar3);
        ntf ntfVar34 = new ntf("SINT32_LIST", 33, 33, 2, fxfVar4);
        ntf ntfVar35 = new ntf("SINT64_LIST", 34, 34, 2, fxfVar3);
        ntf ntfVar36 = new ntf("DOUBLE_LIST_PACKED", 35, 35, 3, fxfVar);
        ntf ntfVar37 = new ntf("FLOAT_LIST_PACKED", 36, 36, 3, fxfVar2);
        ntf ntfVar38 = new ntf("INT64_LIST_PACKED", 37, 37, 3, fxfVar3);
        ntf ntfVar39 = new ntf("UINT64_LIST_PACKED", 38, 38, 3, fxfVar3);
        ntf ntfVar40 = new ntf("INT32_LIST_PACKED", 39, 39, 3, fxfVar4);
        ntf ntfVar41 = new ntf("FIXED64_LIST_PACKED", 40, 40, 3, fxfVar3);
        ntf ntfVar42 = new ntf("FIXED32_LIST_PACKED", 41, 41, 3, fxfVar4);
        ntf ntfVar43 = new ntf("BOOL_LIST_PACKED", 42, 42, 3, fxfVar5);
        ntf ntfVar44 = new ntf("UINT32_LIST_PACKED", 43, 43, 3, fxfVar4);
        ntf ntfVar45 = new ntf("ENUM_LIST_PACKED", 44, 44, 3, fxfVar9);
        n = ntfVar45;
        ntf ntfVar46 = new ntf("SFIXED32_LIST_PACKED", 45, 45, 3, fxfVar4);
        ntf ntfVar47 = new ntf("SFIXED64_LIST_PACKED", 46, 46, 3, fxfVar3);
        ntf ntfVar48 = new ntf("SINT32_LIST_PACKED", 47, 47, 3, fxfVar4);
        ntf ntfVar49 = new ntf("SINT64_LIST_PACKED", 48, 48, 3, fxfVar3);
        ntf ntfVar50 = new ntf("GROUP_LIST", 49, 49, 2, fxfVar7);
        r = ntfVar50;
        ntf ntfVar51 = new ntf("MAP", 50, 50, 4, fxf.VOID);
        s = ntfVar51;
        x = new ntf[]{ntfVar, ntfVar2, ntfVar3, ntfVar4, ntfVar5, ntfVar6, ntfVar7, ntfVar8, ntfVar9, ntfVar10, ntfVar11, ntfVar12, ntfVar13, ntfVar14, ntfVar15, ntfVar16, ntfVar17, ntfVar18, ntfVar19, ntfVar20, ntfVar21, ntfVar22, ntfVar23, ntfVar24, ntfVar25, ntfVar26, ntfVar27, ntfVar28, ntfVar29, ntfVar30, ntfVar31, ntfVar32, ntfVar33, ntfVar34, ntfVar35, ntfVar36, ntfVar37, ntfVar38, ntfVar39, ntfVar40, ntfVar41, ntfVar42, ntfVar43, ntfVar44, ntfVar45, ntfVar46, ntfVar47, ntfVar48, ntfVar49, ntfVar50, ntfVar51};
        ntf[] values = values();
        w = new ntf[values.length];
        for (ntf ntfVar52 : values) {
            w[ntfVar52.a] = ntfVar52;
        }
    }

    public ntf(String str, int i, int i2, int i3, fxf fxfVar) {
        this.a = i2;
        int i4 = utf.a[g19.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = fxfVar.a;
        }
        if (i3 == 1) {
            int i5 = utf.b[fxfVar.ordinal()];
        }
    }

    public static ntf[] values() {
        return (ntf[]) x.clone();
    }
}
