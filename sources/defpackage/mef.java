package defpackage;
public final class mef {
    public static final mef b;
    public static final mef c;
    public static final mef[] d;
    public static final mef[] e;
    public final byte a;
    mef EF0;

    static {
        dif difVar = dif.DOUBLE;
        mef mefVar = new mef("DOUBLE", 0, 0, 1, difVar);
        dif difVar2 = dif.FLOAT;
        mef mefVar2 = new mef("FLOAT", 1, 1, 1, difVar2);
        dif difVar3 = dif.LONG;
        mef mefVar3 = new mef("INT64", 2, 2, 1, difVar3);
        mef mefVar4 = new mef("UINT64", 3, 3, 1, difVar3);
        dif difVar4 = dif.INT;
        mef mefVar5 = new mef("INT32", 4, 4, 1, difVar4);
        mef mefVar6 = new mef("FIXED64", 5, 5, 1, difVar3);
        mef mefVar7 = new mef("FIXED32", 6, 6, 1, difVar4);
        dif difVar5 = dif.BOOLEAN;
        mef mefVar8 = new mef("BOOL", 7, 7, 1, difVar5);
        dif difVar6 = dif.STRING;
        mef mefVar9 = new mef("STRING", 8, 8, 1, difVar6);
        dif difVar7 = dif.MESSAGE;
        mef mefVar10 = new mef("MESSAGE", 9, 9, 1, difVar7);
        dif difVar8 = dif.BYTE_STRING;
        mef mefVar11 = new mef("BYTES", 10, 10, 1, difVar8);
        mef mefVar12 = new mef("UINT32", 11, 11, 1, difVar4);
        dif difVar9 = dif.ENUM;
        mef mefVar13 = new mef("ENUM", 12, 12, 1, difVar9);
        mef mefVar14 = new mef("SFIXED32", 13, 13, 1, difVar4);
        mef mefVar15 = new mef("SFIXED64", 14, 14, 1, difVar3);
        mef mefVar16 = new mef("SINT32", 15, 15, 1, difVar4);
        mef mefVar17 = new mef("SINT64", 16, 16, 1, difVar3);
        mef mefVar18 = new mef("GROUP", 17, 17, 1, difVar7);
        mef mefVar19 = new mef("DOUBLE_LIST", 18, 18, 2, difVar);
        mef mefVar20 = new mef("FLOAT_LIST", 19, 19, 2, difVar2);
        mef mefVar21 = new mef("INT64_LIST", 20, 20, 2, difVar3);
        mef mefVar22 = new mef("UINT64_LIST", 21, 21, 2, difVar3);
        mef mefVar23 = new mef("INT32_LIST", 22, 22, 2, difVar4);
        mef mefVar24 = new mef("FIXED64_LIST", 23, 23, 2, difVar3);
        mef mefVar25 = new mef("FIXED32_LIST", 24, 24, 2, difVar4);
        mef mefVar26 = new mef("BOOL_LIST", 25, 25, 2, difVar5);
        mef mefVar27 = new mef("STRING_LIST", 26, 26, 2, difVar6);
        mef mefVar28 = new mef("MESSAGE_LIST", 27, 27, 2, difVar7);
        mef mefVar29 = new mef("BYTES_LIST", 28, 28, 2, difVar8);
        mef mefVar30 = new mef("UINT32_LIST", 29, 29, 2, difVar4);
        mef mefVar31 = new mef("ENUM_LIST", 30, 30, 2, difVar9);
        mef mefVar32 = new mef("SFIXED32_LIST", 31, 31, 2, difVar4);
        mef mefVar33 = new mef("SFIXED64_LIST", 32, 32, 2, difVar3);
        mef mefVar34 = new mef("SINT32_LIST", 33, 33, 2, difVar4);
        mef mefVar35 = new mef("SINT64_LIST", 34, 34, 2, difVar3);
        mef mefVar36 = new mef("DOUBLE_LIST_PACKED", 35, 35, 3, difVar);
        b = mefVar36;
        mef mefVar37 = new mef("FLOAT_LIST_PACKED", 36, 36, 3, difVar2);
        mef mefVar38 = new mef("INT64_LIST_PACKED", 37, 37, 3, difVar3);
        mef mefVar39 = new mef("UINT64_LIST_PACKED", 38, 38, 3, difVar3);
        mef mefVar40 = new mef("INT32_LIST_PACKED", 39, 39, 3, difVar4);
        mef mefVar41 = new mef("FIXED64_LIST_PACKED", 40, 40, 3, difVar3);
        mef mefVar42 = new mef("FIXED32_LIST_PACKED", 41, 41, 3, difVar4);
        mef mefVar43 = new mef("BOOL_LIST_PACKED", 42, 42, 3, difVar5);
        mef mefVar44 = new mef("UINT32_LIST_PACKED", 43, 43, 3, difVar4);
        mef mefVar45 = new mef("ENUM_LIST_PACKED", 44, 44, 3, difVar9);
        mef mefVar46 = new mef("SFIXED32_LIST_PACKED", 45, 45, 3, difVar4);
        mef mefVar47 = new mef("SFIXED64_LIST_PACKED", 46, 46, 3, difVar3);
        mef mefVar48 = new mef("SINT32_LIST_PACKED", 47, 47, 3, difVar4);
        mef mefVar49 = new mef("SINT64_LIST_PACKED", 48, 48, 3, difVar3);
        c = mefVar49;
        e = new mef[]{mefVar, mefVar2, mefVar3, mefVar4, mefVar5, mefVar6, mefVar7, mefVar8, mefVar9, mefVar10, mefVar11, mefVar12, mefVar13, mefVar14, mefVar15, mefVar16, mefVar17, mefVar18, mefVar19, mefVar20, mefVar21, mefVar22, mefVar23, mefVar24, mefVar25, mefVar26, mefVar27, mefVar28, mefVar29, mefVar30, mefVar31, mefVar32, mefVar33, mefVar34, mefVar35, mefVar36, mefVar37, mefVar38, mefVar39, mefVar40, mefVar41, mefVar42, mefVar43, mefVar44, mefVar45, mefVar46, mefVar47, mefVar48, mefVar49, new mef("GROUP_LIST", 49, 49, 2, difVar7), new mef("MAP", 50, 50, 4, dif.VOID)};
        mef[] values = values();
        d = new mef[values.length];
        for (mef mefVar50 : values) {
            d[mefVar50.a] = mefVar50;
        }
    }

    public mef(String str, int i, int i2, int i3, dif difVar) {
        this.a = i2;
        int i4 = wef.a[j19.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = difVar.a;
            }
        } else {
            Class cls2 = difVar.a;
        }
        if (i3 == 1) {
            int i5 = wef.b[difVar.ordinal()];
        }
    }

    public static mef[] values() {
        return (mef[]) e.clone();
    }
}
