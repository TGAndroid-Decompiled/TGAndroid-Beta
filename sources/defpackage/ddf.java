package defpackage;
public final class ddf {
    public static final ddf b;
    public static final ddf c;
    public static final ddf[] d;
    public static final ddf[] e;
    public final byte a;
    ddf EF0;

    static {
        ugf ugfVar = ugf.DOUBLE;
        ddf ddfVar = new ddf("DOUBLE", 0, 0, 1, ugfVar);
        ugf ugfVar2 = ugf.FLOAT;
        ddf ddfVar2 = new ddf("FLOAT", 1, 1, 1, ugfVar2);
        ugf ugfVar3 = ugf.LONG;
        ddf ddfVar3 = new ddf("INT64", 2, 2, 1, ugfVar3);
        ddf ddfVar4 = new ddf("UINT64", 3, 3, 1, ugfVar3);
        ugf ugfVar4 = ugf.INT;
        ddf ddfVar5 = new ddf("INT32", 4, 4, 1, ugfVar4);
        ddf ddfVar6 = new ddf("FIXED64", 5, 5, 1, ugfVar3);
        ddf ddfVar7 = new ddf("FIXED32", 6, 6, 1, ugfVar4);
        ugf ugfVar5 = ugf.BOOLEAN;
        ddf ddfVar8 = new ddf("BOOL", 7, 7, 1, ugfVar5);
        ugf ugfVar6 = ugf.STRING;
        ddf ddfVar9 = new ddf("STRING", 8, 8, 1, ugfVar6);
        ugf ugfVar7 = ugf.MESSAGE;
        ddf ddfVar10 = new ddf("MESSAGE", 9, 9, 1, ugfVar7);
        ugf ugfVar8 = ugf.BYTE_STRING;
        ddf ddfVar11 = new ddf("BYTES", 10, 10, 1, ugfVar8);
        ddf ddfVar12 = new ddf("UINT32", 11, 11, 1, ugfVar4);
        ugf ugfVar9 = ugf.ENUM;
        ddf ddfVar13 = new ddf("ENUM", 12, 12, 1, ugfVar9);
        ddf ddfVar14 = new ddf("SFIXED32", 13, 13, 1, ugfVar4);
        ddf ddfVar15 = new ddf("SFIXED64", 14, 14, 1, ugfVar3);
        ddf ddfVar16 = new ddf("SINT32", 15, 15, 1, ugfVar4);
        ddf ddfVar17 = new ddf("SINT64", 16, 16, 1, ugfVar3);
        ddf ddfVar18 = new ddf("GROUP", 17, 17, 1, ugfVar7);
        ddf ddfVar19 = new ddf("DOUBLE_LIST", 18, 18, 2, ugfVar);
        ddf ddfVar20 = new ddf("FLOAT_LIST", 19, 19, 2, ugfVar2);
        ddf ddfVar21 = new ddf("INT64_LIST", 20, 20, 2, ugfVar3);
        ddf ddfVar22 = new ddf("UINT64_LIST", 21, 21, 2, ugfVar3);
        ddf ddfVar23 = new ddf("INT32_LIST", 22, 22, 2, ugfVar4);
        ddf ddfVar24 = new ddf("FIXED64_LIST", 23, 23, 2, ugfVar3);
        ddf ddfVar25 = new ddf("FIXED32_LIST", 24, 24, 2, ugfVar4);
        ddf ddfVar26 = new ddf("BOOL_LIST", 25, 25, 2, ugfVar5);
        ddf ddfVar27 = new ddf("STRING_LIST", 26, 26, 2, ugfVar6);
        ddf ddfVar28 = new ddf("MESSAGE_LIST", 27, 27, 2, ugfVar7);
        ddf ddfVar29 = new ddf("BYTES_LIST", 28, 28, 2, ugfVar8);
        ddf ddfVar30 = new ddf("UINT32_LIST", 29, 29, 2, ugfVar4);
        ddf ddfVar31 = new ddf("ENUM_LIST", 30, 30, 2, ugfVar9);
        ddf ddfVar32 = new ddf("SFIXED32_LIST", 31, 31, 2, ugfVar4);
        ddf ddfVar33 = new ddf("SFIXED64_LIST", 32, 32, 2, ugfVar3);
        ddf ddfVar34 = new ddf("SINT32_LIST", 33, 33, 2, ugfVar4);
        ddf ddfVar35 = new ddf("SINT64_LIST", 34, 34, 2, ugfVar3);
        ddf ddfVar36 = new ddf("DOUBLE_LIST_PACKED", 35, 35, 3, ugfVar);
        b = ddfVar36;
        ddf ddfVar37 = new ddf("FLOAT_LIST_PACKED", 36, 36, 3, ugfVar2);
        ddf ddfVar38 = new ddf("INT64_LIST_PACKED", 37, 37, 3, ugfVar3);
        ddf ddfVar39 = new ddf("UINT64_LIST_PACKED", 38, 38, 3, ugfVar3);
        ddf ddfVar40 = new ddf("INT32_LIST_PACKED", 39, 39, 3, ugfVar4);
        ddf ddfVar41 = new ddf("FIXED64_LIST_PACKED", 40, 40, 3, ugfVar3);
        ddf ddfVar42 = new ddf("FIXED32_LIST_PACKED", 41, 41, 3, ugfVar4);
        ddf ddfVar43 = new ddf("BOOL_LIST_PACKED", 42, 42, 3, ugfVar5);
        ddf ddfVar44 = new ddf("UINT32_LIST_PACKED", 43, 43, 3, ugfVar4);
        ddf ddfVar45 = new ddf("ENUM_LIST_PACKED", 44, 44, 3, ugfVar9);
        ddf ddfVar46 = new ddf("SFIXED32_LIST_PACKED", 45, 45, 3, ugfVar4);
        ddf ddfVar47 = new ddf("SFIXED64_LIST_PACKED", 46, 46, 3, ugfVar3);
        ddf ddfVar48 = new ddf("SINT32_LIST_PACKED", 47, 47, 3, ugfVar4);
        ddf ddfVar49 = new ddf("SINT64_LIST_PACKED", 48, 48, 3, ugfVar3);
        c = ddfVar49;
        e = new ddf[]{ddfVar, ddfVar2, ddfVar3, ddfVar4, ddfVar5, ddfVar6, ddfVar7, ddfVar8, ddfVar9, ddfVar10, ddfVar11, ddfVar12, ddfVar13, ddfVar14, ddfVar15, ddfVar16, ddfVar17, ddfVar18, ddfVar19, ddfVar20, ddfVar21, ddfVar22, ddfVar23, ddfVar24, ddfVar25, ddfVar26, ddfVar27, ddfVar28, ddfVar29, ddfVar30, ddfVar31, ddfVar32, ddfVar33, ddfVar34, ddfVar35, ddfVar36, ddfVar37, ddfVar38, ddfVar39, ddfVar40, ddfVar41, ddfVar42, ddfVar43, ddfVar44, ddfVar45, ddfVar46, ddfVar47, ddfVar48, ddfVar49, new ddf("GROUP_LIST", 49, 49, 2, ugfVar7), new ddf("MAP", 50, 50, 4, ugf.VOID)};
        ddf[] values = values();
        d = new ddf[values.length];
        for (ddf ddfVar50 : values) {
            d[ddfVar50.a] = ddfVar50;
        }
    }

    public ddf(String str, int i, int i2, int i3, ugf ugfVar) {
        this.a = i2;
        int i4 = ndf.a[k09.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = ugfVar.a;
            }
        } else {
            Class cls2 = ugfVar.a;
        }
        if (i3 == 1) {
            int i5 = ndf.b[ugfVar.ordinal()];
        }
    }

    public static ddf[] values() {
        return (ddf[]) e.clone();
    }
}
