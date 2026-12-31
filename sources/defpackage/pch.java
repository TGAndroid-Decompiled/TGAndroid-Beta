package defpackage;
public final class pch {
    public static final pch b;
    public static final pch c;
    public static final pch[] d;
    public static final pch[] e;
    public final byte a;
    pch EF0;

    static {
        lhh lhhVar = lhh.DOUBLE;
        pch pchVar = new pch("DOUBLE", 0, 0, 1, lhhVar);
        lhh lhhVar2 = lhh.FLOAT;
        pch pchVar2 = new pch("FLOAT", 1, 1, 1, lhhVar2);
        lhh lhhVar3 = lhh.LONG;
        pch pchVar3 = new pch("INT64", 2, 2, 1, lhhVar3);
        pch pchVar4 = new pch("UINT64", 3, 3, 1, lhhVar3);
        lhh lhhVar4 = lhh.INT;
        pch pchVar5 = new pch("INT32", 4, 4, 1, lhhVar4);
        pch pchVar6 = new pch("FIXED64", 5, 5, 1, lhhVar3);
        pch pchVar7 = new pch("FIXED32", 6, 6, 1, lhhVar4);
        lhh lhhVar5 = lhh.BOOLEAN;
        pch pchVar8 = new pch("BOOL", 7, 7, 1, lhhVar5);
        lhh lhhVar6 = lhh.STRING;
        pch pchVar9 = new pch("STRING", 8, 8, 1, lhhVar6);
        lhh lhhVar7 = lhh.MESSAGE;
        pch pchVar10 = new pch("MESSAGE", 9, 9, 1, lhhVar7);
        lhh lhhVar8 = lhh.BYTE_STRING;
        pch pchVar11 = new pch("BYTES", 10, 10, 1, lhhVar8);
        pch pchVar12 = new pch("UINT32", 11, 11, 1, lhhVar4);
        lhh lhhVar9 = lhh.ENUM;
        pch pchVar13 = new pch("ENUM", 12, 12, 1, lhhVar9);
        pch pchVar14 = new pch("SFIXED32", 13, 13, 1, lhhVar4);
        pch pchVar15 = new pch("SFIXED64", 14, 14, 1, lhhVar3);
        pch pchVar16 = new pch("SINT32", 15, 15, 1, lhhVar4);
        pch pchVar17 = new pch("SINT64", 16, 16, 1, lhhVar3);
        pch pchVar18 = new pch("GROUP", 17, 17, 1, lhhVar7);
        pch pchVar19 = new pch("DOUBLE_LIST", 18, 18, 2, lhhVar);
        pch pchVar20 = new pch("FLOAT_LIST", 19, 19, 2, lhhVar2);
        pch pchVar21 = new pch("INT64_LIST", 20, 20, 2, lhhVar3);
        pch pchVar22 = new pch("UINT64_LIST", 21, 21, 2, lhhVar3);
        pch pchVar23 = new pch("INT32_LIST", 22, 22, 2, lhhVar4);
        pch pchVar24 = new pch("FIXED64_LIST", 23, 23, 2, lhhVar3);
        pch pchVar25 = new pch("FIXED32_LIST", 24, 24, 2, lhhVar4);
        pch pchVar26 = new pch("BOOL_LIST", 25, 25, 2, lhhVar5);
        pch pchVar27 = new pch("STRING_LIST", 26, 26, 2, lhhVar6);
        pch pchVar28 = new pch("MESSAGE_LIST", 27, 27, 2, lhhVar7);
        pch pchVar29 = new pch("BYTES_LIST", 28, 28, 2, lhhVar8);
        pch pchVar30 = new pch("UINT32_LIST", 29, 29, 2, lhhVar4);
        pch pchVar31 = new pch("ENUM_LIST", 30, 30, 2, lhhVar9);
        pch pchVar32 = new pch("SFIXED32_LIST", 31, 31, 2, lhhVar4);
        pch pchVar33 = new pch("SFIXED64_LIST", 32, 32, 2, lhhVar3);
        pch pchVar34 = new pch("SINT32_LIST", 33, 33, 2, lhhVar4);
        pch pchVar35 = new pch("SINT64_LIST", 34, 34, 2, lhhVar3);
        pch pchVar36 = new pch("DOUBLE_LIST_PACKED", 35, 35, 3, lhhVar);
        b = pchVar36;
        pch pchVar37 = new pch("FLOAT_LIST_PACKED", 36, 36, 3, lhhVar2);
        pch pchVar38 = new pch("INT64_LIST_PACKED", 37, 37, 3, lhhVar3);
        pch pchVar39 = new pch("UINT64_LIST_PACKED", 38, 38, 3, lhhVar3);
        pch pchVar40 = new pch("INT32_LIST_PACKED", 39, 39, 3, lhhVar4);
        pch pchVar41 = new pch("FIXED64_LIST_PACKED", 40, 40, 3, lhhVar3);
        pch pchVar42 = new pch("FIXED32_LIST_PACKED", 41, 41, 3, lhhVar4);
        pch pchVar43 = new pch("BOOL_LIST_PACKED", 42, 42, 3, lhhVar5);
        pch pchVar44 = new pch("UINT32_LIST_PACKED", 43, 43, 3, lhhVar4);
        pch pchVar45 = new pch("ENUM_LIST_PACKED", 44, 44, 3, lhhVar9);
        pch pchVar46 = new pch("SFIXED32_LIST_PACKED", 45, 45, 3, lhhVar4);
        pch pchVar47 = new pch("SFIXED64_LIST_PACKED", 46, 46, 3, lhhVar3);
        pch pchVar48 = new pch("SINT32_LIST_PACKED", 47, 47, 3, lhhVar4);
        pch pchVar49 = new pch("SINT64_LIST_PACKED", 48, 48, 3, lhhVar3);
        c = pchVar49;
        e = new pch[]{pchVar, pchVar2, pchVar3, pchVar4, pchVar5, pchVar6, pchVar7, pchVar8, pchVar9, pchVar10, pchVar11, pchVar12, pchVar13, pchVar14, pchVar15, pchVar16, pchVar17, pchVar18, pchVar19, pchVar20, pchVar21, pchVar22, pchVar23, pchVar24, pchVar25, pchVar26, pchVar27, pchVar28, pchVar29, pchVar30, pchVar31, pchVar32, pchVar33, pchVar34, pchVar35, pchVar36, pchVar37, pchVar38, pchVar39, pchVar40, pchVar41, pchVar42, pchVar43, pchVar44, pchVar45, pchVar46, pchVar47, pchVar48, pchVar49, new pch("GROUP_LIST", 49, 49, 2, lhhVar7), new pch("MAP", 50, 50, 4, lhh.VOID)};
        pch[] values = values();
        d = new pch[values.length];
        for (pch pchVar50 : values) {
            d[pchVar50.a] = pchVar50;
        }
    }

    public pch(String str, int i, int i2, int i3, lhh lhhVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = lhhVar.a;
            }
        } else {
            Class cls2 = lhhVar.a;
        }
        if (i3 == 1) {
            lhh lhhVar2 = lhh.VOID;
            lhhVar.ordinal();
        }
    }

    public static pch[] values() {
        return (pch[]) e.clone();
    }
}
