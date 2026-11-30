package defpackage;
public final class dpd {
    public static final dpd b;
    public static final dpd c;
    public static final dpd d;
    public static final dpd e;
    public static final dpd f;
    public static final dpd h;
    public static final dpd n;
    public static final dpd r;
    public static final dpd s;
    public static final dpd[] w;
    public static final dpd[] x;
    public final byte a;
    dpd EF0;

    static {
        usd usdVar = usd.DOUBLE;
        dpd dpdVar = new dpd("DOUBLE", 0, 0, 1, usdVar);
        usd usdVar2 = usd.FLOAT;
        dpd dpdVar2 = new dpd("FLOAT", 1, 1, 1, usdVar2);
        usd usdVar3 = usd.LONG;
        dpd dpdVar3 = new dpd("INT64", 2, 2, 1, usdVar3);
        dpd dpdVar4 = new dpd("UINT64", 3, 3, 1, usdVar3);
        usd usdVar4 = usd.INT;
        dpd dpdVar5 = new dpd("INT32", 4, 4, 1, usdVar4);
        dpd dpdVar6 = new dpd("FIXED64", 5, 5, 1, usdVar3);
        dpd dpdVar7 = new dpd("FIXED32", 6, 6, 1, usdVar4);
        usd usdVar5 = usd.BOOLEAN;
        dpd dpdVar8 = new dpd("BOOL", 7, 7, 1, usdVar5);
        usd usdVar6 = usd.STRING;
        dpd dpdVar9 = new dpd("STRING", 8, 8, 1, usdVar6);
        usd usdVar7 = usd.MESSAGE;
        dpd dpdVar10 = new dpd("MESSAGE", 9, 9, 1, usdVar7);
        b = dpdVar10;
        usd usdVar8 = usd.BYTE_STRING;
        dpd dpdVar11 = new dpd("BYTES", 10, 10, 1, usdVar8);
        dpd dpdVar12 = new dpd("UINT32", 11, 11, 1, usdVar4);
        usd usdVar9 = usd.ENUM;
        dpd dpdVar13 = new dpd("ENUM", 12, 12, 1, usdVar9);
        c = dpdVar13;
        dpd dpdVar14 = new dpd("SFIXED32", 13, 13, 1, usdVar4);
        dpd dpdVar15 = new dpd("SFIXED64", 14, 14, 1, usdVar3);
        dpd dpdVar16 = new dpd("SINT32", 15, 15, 1, usdVar4);
        dpd dpdVar17 = new dpd("SINT64", 16, 16, 1, usdVar3);
        dpd dpdVar18 = new dpd("GROUP", 17, 17, 1, usdVar7);
        d = dpdVar18;
        dpd dpdVar19 = new dpd("DOUBLE_LIST", 18, 18, 2, usdVar);
        e = dpdVar19;
        dpd dpdVar20 = new dpd("FLOAT_LIST", 19, 19, 2, usdVar2);
        dpd dpdVar21 = new dpd("INT64_LIST", 20, 20, 2, usdVar3);
        dpd dpdVar22 = new dpd("UINT64_LIST", 21, 21, 2, usdVar3);
        dpd dpdVar23 = new dpd("INT32_LIST", 22, 22, 2, usdVar4);
        dpd dpdVar24 = new dpd("FIXED64_LIST", 23, 23, 2, usdVar3);
        dpd dpdVar25 = new dpd("FIXED32_LIST", 24, 24, 2, usdVar4);
        dpd dpdVar26 = new dpd("BOOL_LIST", 25, 25, 2, usdVar5);
        dpd dpdVar27 = new dpd("STRING_LIST", 26, 26, 2, usdVar6);
        dpd dpdVar28 = new dpd("MESSAGE_LIST", 27, 27, 2, usdVar7);
        f = dpdVar28;
        dpd dpdVar29 = new dpd("BYTES_LIST", 28, 28, 2, usdVar8);
        dpd dpdVar30 = new dpd("UINT32_LIST", 29, 29, 2, usdVar4);
        dpd dpdVar31 = new dpd("ENUM_LIST", 30, 30, 2, usdVar9);
        h = dpdVar31;
        dpd dpdVar32 = new dpd("SFIXED32_LIST", 31, 31, 2, usdVar4);
        dpd dpdVar33 = new dpd("SFIXED64_LIST", 32, 32, 2, usdVar3);
        dpd dpdVar34 = new dpd("SINT32_LIST", 33, 33, 2, usdVar4);
        dpd dpdVar35 = new dpd("SINT64_LIST", 34, 34, 2, usdVar3);
        dpd dpdVar36 = new dpd("DOUBLE_LIST_PACKED", 35, 35, 3, usdVar);
        dpd dpdVar37 = new dpd("FLOAT_LIST_PACKED", 36, 36, 3, usdVar2);
        dpd dpdVar38 = new dpd("INT64_LIST_PACKED", 37, 37, 3, usdVar3);
        dpd dpdVar39 = new dpd("UINT64_LIST_PACKED", 38, 38, 3, usdVar3);
        dpd dpdVar40 = new dpd("INT32_LIST_PACKED", 39, 39, 3, usdVar4);
        dpd dpdVar41 = new dpd("FIXED64_LIST_PACKED", 40, 40, 3, usdVar3);
        dpd dpdVar42 = new dpd("FIXED32_LIST_PACKED", 41, 41, 3, usdVar4);
        dpd dpdVar43 = new dpd("BOOL_LIST_PACKED", 42, 42, 3, usdVar5);
        dpd dpdVar44 = new dpd("UINT32_LIST_PACKED", 43, 43, 3, usdVar4);
        dpd dpdVar45 = new dpd("ENUM_LIST_PACKED", 44, 44, 3, usdVar9);
        n = dpdVar45;
        dpd dpdVar46 = new dpd("SFIXED32_LIST_PACKED", 45, 45, 3, usdVar4);
        dpd dpdVar47 = new dpd("SFIXED64_LIST_PACKED", 46, 46, 3, usdVar3);
        dpd dpdVar48 = new dpd("SINT32_LIST_PACKED", 47, 47, 3, usdVar4);
        dpd dpdVar49 = new dpd("SINT64_LIST_PACKED", 48, 48, 3, usdVar3);
        dpd dpdVar50 = new dpd("GROUP_LIST", 49, 49, 2, usdVar7);
        r = dpdVar50;
        dpd dpdVar51 = new dpd("MAP", 50, 50, 4, usd.VOID);
        s = dpdVar51;
        x = new dpd[]{dpdVar, dpdVar2, dpdVar3, dpdVar4, dpdVar5, dpdVar6, dpdVar7, dpdVar8, dpdVar9, dpdVar10, dpdVar11, dpdVar12, dpdVar13, dpdVar14, dpdVar15, dpdVar16, dpdVar17, dpdVar18, dpdVar19, dpdVar20, dpdVar21, dpdVar22, dpdVar23, dpdVar24, dpdVar25, dpdVar26, dpdVar27, dpdVar28, dpdVar29, dpdVar30, dpdVar31, dpdVar32, dpdVar33, dpdVar34, dpdVar35, dpdVar36, dpdVar37, dpdVar38, dpdVar39, dpdVar40, dpdVar41, dpdVar42, dpdVar43, dpdVar44, dpdVar45, dpdVar46, dpdVar47, dpdVar48, dpdVar49, dpdVar50, dpdVar51};
        dpd[] values = values();
        w = new dpd[values.length];
        for (dpd dpdVar52 : values) {
            w[dpdVar52.a] = dpdVar52;
        }
    }

    public dpd(String str, int i, int i2, int i3, usd usdVar) {
        this.a = i2;
        int i4 = kpd.a[km8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = usdVar.a;
        }
        if (i3 == 1) {
            int i5 = kpd.b[usdVar.ordinal()];
        }
    }

    public static dpd[] values() {
        return (dpd[]) x.clone();
    }
}
