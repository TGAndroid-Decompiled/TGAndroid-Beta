package defpackage;
public final class bce {
    public static final bce b;
    public static final bce c;
    public static final bce[] d;
    public static final bce[] e;
    public final byte a;
    bce EF0;

    static {
        xge xgeVar = xge.DOUBLE;
        bce bceVar = new bce("DOUBLE", 0, 0, 1, xgeVar);
        xge xgeVar2 = xge.FLOAT;
        bce bceVar2 = new bce("FLOAT", 1, 1, 1, xgeVar2);
        xge xgeVar3 = xge.LONG;
        bce bceVar3 = new bce("INT64", 2, 2, 1, xgeVar3);
        bce bceVar4 = new bce("UINT64", 3, 3, 1, xgeVar3);
        xge xgeVar4 = xge.INT;
        bce bceVar5 = new bce("INT32", 4, 4, 1, xgeVar4);
        bce bceVar6 = new bce("FIXED64", 5, 5, 1, xgeVar3);
        bce bceVar7 = new bce("FIXED32", 6, 6, 1, xgeVar4);
        xge xgeVar5 = xge.BOOLEAN;
        bce bceVar8 = new bce("BOOL", 7, 7, 1, xgeVar5);
        xge xgeVar6 = xge.STRING;
        bce bceVar9 = new bce("STRING", 8, 8, 1, xgeVar6);
        xge xgeVar7 = xge.MESSAGE;
        bce bceVar10 = new bce("MESSAGE", 9, 9, 1, xgeVar7);
        xge xgeVar8 = xge.BYTE_STRING;
        bce bceVar11 = new bce("BYTES", 10, 10, 1, xgeVar8);
        bce bceVar12 = new bce("UINT32", 11, 11, 1, xgeVar4);
        xge xgeVar9 = xge.ENUM;
        bce bceVar13 = new bce("ENUM", 12, 12, 1, xgeVar9);
        bce bceVar14 = new bce("SFIXED32", 13, 13, 1, xgeVar4);
        bce bceVar15 = new bce("SFIXED64", 14, 14, 1, xgeVar3);
        bce bceVar16 = new bce("SINT32", 15, 15, 1, xgeVar4);
        bce bceVar17 = new bce("SINT64", 16, 16, 1, xgeVar3);
        bce bceVar18 = new bce("GROUP", 17, 17, 1, xgeVar7);
        bce bceVar19 = new bce("DOUBLE_LIST", 18, 18, 2, xgeVar);
        bce bceVar20 = new bce("FLOAT_LIST", 19, 19, 2, xgeVar2);
        bce bceVar21 = new bce("INT64_LIST", 20, 20, 2, xgeVar3);
        bce bceVar22 = new bce("UINT64_LIST", 21, 21, 2, xgeVar3);
        bce bceVar23 = new bce("INT32_LIST", 22, 22, 2, xgeVar4);
        bce bceVar24 = new bce("FIXED64_LIST", 23, 23, 2, xgeVar3);
        bce bceVar25 = new bce("FIXED32_LIST", 24, 24, 2, xgeVar4);
        bce bceVar26 = new bce("BOOL_LIST", 25, 25, 2, xgeVar5);
        bce bceVar27 = new bce("STRING_LIST", 26, 26, 2, xgeVar6);
        bce bceVar28 = new bce("MESSAGE_LIST", 27, 27, 2, xgeVar7);
        bce bceVar29 = new bce("BYTES_LIST", 28, 28, 2, xgeVar8);
        bce bceVar30 = new bce("UINT32_LIST", 29, 29, 2, xgeVar4);
        bce bceVar31 = new bce("ENUM_LIST", 30, 30, 2, xgeVar9);
        bce bceVar32 = new bce("SFIXED32_LIST", 31, 31, 2, xgeVar4);
        bce bceVar33 = new bce("SFIXED64_LIST", 32, 32, 2, xgeVar3);
        bce bceVar34 = new bce("SINT32_LIST", 33, 33, 2, xgeVar4);
        bce bceVar35 = new bce("SINT64_LIST", 34, 34, 2, xgeVar3);
        bce bceVar36 = new bce("DOUBLE_LIST_PACKED", 35, 35, 3, xgeVar);
        b = bceVar36;
        bce bceVar37 = new bce("FLOAT_LIST_PACKED", 36, 36, 3, xgeVar2);
        bce bceVar38 = new bce("INT64_LIST_PACKED", 37, 37, 3, xgeVar3);
        bce bceVar39 = new bce("UINT64_LIST_PACKED", 38, 38, 3, xgeVar3);
        bce bceVar40 = new bce("INT32_LIST_PACKED", 39, 39, 3, xgeVar4);
        bce bceVar41 = new bce("FIXED64_LIST_PACKED", 40, 40, 3, xgeVar3);
        bce bceVar42 = new bce("FIXED32_LIST_PACKED", 41, 41, 3, xgeVar4);
        bce bceVar43 = new bce("BOOL_LIST_PACKED", 42, 42, 3, xgeVar5);
        bce bceVar44 = new bce("UINT32_LIST_PACKED", 43, 43, 3, xgeVar4);
        bce bceVar45 = new bce("ENUM_LIST_PACKED", 44, 44, 3, xgeVar9);
        bce bceVar46 = new bce("SFIXED32_LIST_PACKED", 45, 45, 3, xgeVar4);
        bce bceVar47 = new bce("SFIXED64_LIST_PACKED", 46, 46, 3, xgeVar3);
        bce bceVar48 = new bce("SINT32_LIST_PACKED", 47, 47, 3, xgeVar4);
        bce bceVar49 = new bce("SINT64_LIST_PACKED", 48, 48, 3, xgeVar3);
        c = bceVar49;
        e = new bce[]{bceVar, bceVar2, bceVar3, bceVar4, bceVar5, bceVar6, bceVar7, bceVar8, bceVar9, bceVar10, bceVar11, bceVar12, bceVar13, bceVar14, bceVar15, bceVar16, bceVar17, bceVar18, bceVar19, bceVar20, bceVar21, bceVar22, bceVar23, bceVar24, bceVar25, bceVar26, bceVar27, bceVar28, bceVar29, bceVar30, bceVar31, bceVar32, bceVar33, bceVar34, bceVar35, bceVar36, bceVar37, bceVar38, bceVar39, bceVar40, bceVar41, bceVar42, bceVar43, bceVar44, bceVar45, bceVar46, bceVar47, bceVar48, bceVar49, new bce("GROUP_LIST", 49, 49, 2, xgeVar7), new bce("MAP", 50, 50, 4, xge.VOID)};
        bce[] values = values();
        d = new bce[values.length];
        for (bce bceVar50 : values) {
            d[bceVar50.a] = bceVar50;
        }
    }

    public bce(String str, int i, int i2, int i3, xge xgeVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = xgeVar.a;
            }
        } else {
            Class cls2 = xgeVar.a;
        }
        if (i3 == 1) {
            xge xgeVar2 = xge.VOID;
            xgeVar.ordinal();
        }
    }

    public static bce[] values() {
        return (bce[]) e.clone();
    }
}
