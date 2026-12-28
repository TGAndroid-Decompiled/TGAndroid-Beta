package defpackage;
public final class rgi {
    public static final rgi b;
    public static final rgi c;
    public static final rgi[] d;
    public static final rgi[] e;
    public final byte a;
    rgi EF0;

    static {
        mhi mhiVar = mhi.DOUBLE;
        rgi rgiVar = new rgi("DOUBLE", 0, 0, 1, mhiVar);
        mhi mhiVar2 = mhi.FLOAT;
        rgi rgiVar2 = new rgi("FLOAT", 1, 1, 1, mhiVar2);
        mhi mhiVar3 = mhi.LONG;
        rgi rgiVar3 = new rgi("INT64", 2, 2, 1, mhiVar3);
        rgi rgiVar4 = new rgi("UINT64", 3, 3, 1, mhiVar3);
        mhi mhiVar4 = mhi.INT;
        rgi rgiVar5 = new rgi("INT32", 4, 4, 1, mhiVar4);
        rgi rgiVar6 = new rgi("FIXED64", 5, 5, 1, mhiVar3);
        rgi rgiVar7 = new rgi("FIXED32", 6, 6, 1, mhiVar4);
        mhi mhiVar5 = mhi.BOOLEAN;
        rgi rgiVar8 = new rgi("BOOL", 7, 7, 1, mhiVar5);
        mhi mhiVar6 = mhi.STRING;
        rgi rgiVar9 = new rgi("STRING", 8, 8, 1, mhiVar6);
        mhi mhiVar7 = mhi.MESSAGE;
        rgi rgiVar10 = new rgi("MESSAGE", 9, 9, 1, mhiVar7);
        mhi mhiVar8 = mhi.BYTE_STRING;
        rgi rgiVar11 = new rgi("BYTES", 10, 10, 1, mhiVar8);
        rgi rgiVar12 = new rgi("UINT32", 11, 11, 1, mhiVar4);
        mhi mhiVar9 = mhi.ENUM;
        rgi rgiVar13 = new rgi("ENUM", 12, 12, 1, mhiVar9);
        rgi rgiVar14 = new rgi("SFIXED32", 13, 13, 1, mhiVar4);
        rgi rgiVar15 = new rgi("SFIXED64", 14, 14, 1, mhiVar3);
        rgi rgiVar16 = new rgi("SINT32", 15, 15, 1, mhiVar4);
        rgi rgiVar17 = new rgi("SINT64", 16, 16, 1, mhiVar3);
        rgi rgiVar18 = new rgi("GROUP", 17, 17, 1, mhiVar7);
        rgi rgiVar19 = new rgi("DOUBLE_LIST", 18, 18, 2, mhiVar);
        rgi rgiVar20 = new rgi("FLOAT_LIST", 19, 19, 2, mhiVar2);
        rgi rgiVar21 = new rgi("INT64_LIST", 20, 20, 2, mhiVar3);
        rgi rgiVar22 = new rgi("UINT64_LIST", 21, 21, 2, mhiVar3);
        rgi rgiVar23 = new rgi("INT32_LIST", 22, 22, 2, mhiVar4);
        rgi rgiVar24 = new rgi("FIXED64_LIST", 23, 23, 2, mhiVar3);
        rgi rgiVar25 = new rgi("FIXED32_LIST", 24, 24, 2, mhiVar4);
        rgi rgiVar26 = new rgi("BOOL_LIST", 25, 25, 2, mhiVar5);
        rgi rgiVar27 = new rgi("STRING_LIST", 26, 26, 2, mhiVar6);
        rgi rgiVar28 = new rgi("MESSAGE_LIST", 27, 27, 2, mhiVar7);
        rgi rgiVar29 = new rgi("BYTES_LIST", 28, 28, 2, mhiVar8);
        rgi rgiVar30 = new rgi("UINT32_LIST", 29, 29, 2, mhiVar4);
        rgi rgiVar31 = new rgi("ENUM_LIST", 30, 30, 2, mhiVar9);
        rgi rgiVar32 = new rgi("SFIXED32_LIST", 31, 31, 2, mhiVar4);
        rgi rgiVar33 = new rgi("SFIXED64_LIST", 32, 32, 2, mhiVar3);
        rgi rgiVar34 = new rgi("SINT32_LIST", 33, 33, 2, mhiVar4);
        rgi rgiVar35 = new rgi("SINT64_LIST", 34, 34, 2, mhiVar3);
        rgi rgiVar36 = new rgi("DOUBLE_LIST_PACKED", 35, 35, 3, mhiVar);
        b = rgiVar36;
        rgi rgiVar37 = new rgi("FLOAT_LIST_PACKED", 36, 36, 3, mhiVar2);
        rgi rgiVar38 = new rgi("INT64_LIST_PACKED", 37, 37, 3, mhiVar3);
        rgi rgiVar39 = new rgi("UINT64_LIST_PACKED", 38, 38, 3, mhiVar3);
        rgi rgiVar40 = new rgi("INT32_LIST_PACKED", 39, 39, 3, mhiVar4);
        rgi rgiVar41 = new rgi("FIXED64_LIST_PACKED", 40, 40, 3, mhiVar3);
        rgi rgiVar42 = new rgi("FIXED32_LIST_PACKED", 41, 41, 3, mhiVar4);
        rgi rgiVar43 = new rgi("BOOL_LIST_PACKED", 42, 42, 3, mhiVar5);
        rgi rgiVar44 = new rgi("UINT32_LIST_PACKED", 43, 43, 3, mhiVar4);
        rgi rgiVar45 = new rgi("ENUM_LIST_PACKED", 44, 44, 3, mhiVar9);
        rgi rgiVar46 = new rgi("SFIXED32_LIST_PACKED", 45, 45, 3, mhiVar4);
        rgi rgiVar47 = new rgi("SFIXED64_LIST_PACKED", 46, 46, 3, mhiVar3);
        rgi rgiVar48 = new rgi("SINT32_LIST_PACKED", 47, 47, 3, mhiVar4);
        rgi rgiVar49 = new rgi("SINT64_LIST_PACKED", 48, 48, 3, mhiVar3);
        c = rgiVar49;
        e = new rgi[]{rgiVar, rgiVar2, rgiVar3, rgiVar4, rgiVar5, rgiVar6, rgiVar7, rgiVar8, rgiVar9, rgiVar10, rgiVar11, rgiVar12, rgiVar13, rgiVar14, rgiVar15, rgiVar16, rgiVar17, rgiVar18, rgiVar19, rgiVar20, rgiVar21, rgiVar22, rgiVar23, rgiVar24, rgiVar25, rgiVar26, rgiVar27, rgiVar28, rgiVar29, rgiVar30, rgiVar31, rgiVar32, rgiVar33, rgiVar34, rgiVar35, rgiVar36, rgiVar37, rgiVar38, rgiVar39, rgiVar40, rgiVar41, rgiVar42, rgiVar43, rgiVar44, rgiVar45, rgiVar46, rgiVar47, rgiVar48, rgiVar49, new rgi("GROUP_LIST", 49, 49, 2, mhiVar7), new rgi("MAP", 50, 50, 4, mhi.VOID)};
        rgi[] values = values();
        d = new rgi[values.length];
        for (rgi rgiVar50 : values) {
            d[rgiVar50.a] = rgiVar50;
        }
    }

    public rgi(String str, int i, int i2, int i3, mhi mhiVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = mhiVar.a;
            }
        } else {
            Class cls2 = mhiVar.a;
        }
        if (i3 == 1) {
            mhi mhiVar2 = mhi.VOID;
            mhiVar.ordinal();
        }
    }

    public static rgi[] values() {
        return (rgi[]) e.clone();
    }
}
