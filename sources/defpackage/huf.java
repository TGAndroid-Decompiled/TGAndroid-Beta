package defpackage;
public final class huf {
    public static final huf b;
    public static final huf c;
    public static final huf[] d;
    public static final huf[] e;
    public final byte a;
    huf EF0;

    static {
        cvf cvfVar = cvf.DOUBLE;
        huf hufVar = new huf("DOUBLE", 0, 0, 1, cvfVar);
        cvf cvfVar2 = cvf.FLOAT;
        huf hufVar2 = new huf("FLOAT", 1, 1, 1, cvfVar2);
        cvf cvfVar3 = cvf.LONG;
        huf hufVar3 = new huf("INT64", 2, 2, 1, cvfVar3);
        huf hufVar4 = new huf("UINT64", 3, 3, 1, cvfVar3);
        cvf cvfVar4 = cvf.INT;
        huf hufVar5 = new huf("INT32", 4, 4, 1, cvfVar4);
        huf hufVar6 = new huf("FIXED64", 5, 5, 1, cvfVar3);
        huf hufVar7 = new huf("FIXED32", 6, 6, 1, cvfVar4);
        cvf cvfVar5 = cvf.BOOLEAN;
        huf hufVar8 = new huf("BOOL", 7, 7, 1, cvfVar5);
        cvf cvfVar6 = cvf.STRING;
        huf hufVar9 = new huf("STRING", 8, 8, 1, cvfVar6);
        cvf cvfVar7 = cvf.MESSAGE;
        huf hufVar10 = new huf("MESSAGE", 9, 9, 1, cvfVar7);
        cvf cvfVar8 = cvf.BYTE_STRING;
        huf hufVar11 = new huf("BYTES", 10, 10, 1, cvfVar8);
        huf hufVar12 = new huf("UINT32", 11, 11, 1, cvfVar4);
        cvf cvfVar9 = cvf.ENUM;
        huf hufVar13 = new huf("ENUM", 12, 12, 1, cvfVar9);
        huf hufVar14 = new huf("SFIXED32", 13, 13, 1, cvfVar4);
        huf hufVar15 = new huf("SFIXED64", 14, 14, 1, cvfVar3);
        huf hufVar16 = new huf("SINT32", 15, 15, 1, cvfVar4);
        huf hufVar17 = new huf("SINT64", 16, 16, 1, cvfVar3);
        huf hufVar18 = new huf("GROUP", 17, 17, 1, cvfVar7);
        huf hufVar19 = new huf("DOUBLE_LIST", 18, 18, 2, cvfVar);
        huf hufVar20 = new huf("FLOAT_LIST", 19, 19, 2, cvfVar2);
        huf hufVar21 = new huf("INT64_LIST", 20, 20, 2, cvfVar3);
        huf hufVar22 = new huf("UINT64_LIST", 21, 21, 2, cvfVar3);
        huf hufVar23 = new huf("INT32_LIST", 22, 22, 2, cvfVar4);
        huf hufVar24 = new huf("FIXED64_LIST", 23, 23, 2, cvfVar3);
        huf hufVar25 = new huf("FIXED32_LIST", 24, 24, 2, cvfVar4);
        huf hufVar26 = new huf("BOOL_LIST", 25, 25, 2, cvfVar5);
        huf hufVar27 = new huf("STRING_LIST", 26, 26, 2, cvfVar6);
        huf hufVar28 = new huf("MESSAGE_LIST", 27, 27, 2, cvfVar7);
        huf hufVar29 = new huf("BYTES_LIST", 28, 28, 2, cvfVar8);
        huf hufVar30 = new huf("UINT32_LIST", 29, 29, 2, cvfVar4);
        huf hufVar31 = new huf("ENUM_LIST", 30, 30, 2, cvfVar9);
        huf hufVar32 = new huf("SFIXED32_LIST", 31, 31, 2, cvfVar4);
        huf hufVar33 = new huf("SFIXED64_LIST", 32, 32, 2, cvfVar3);
        huf hufVar34 = new huf("SINT32_LIST", 33, 33, 2, cvfVar4);
        huf hufVar35 = new huf("SINT64_LIST", 34, 34, 2, cvfVar3);
        huf hufVar36 = new huf("DOUBLE_LIST_PACKED", 35, 35, 3, cvfVar);
        b = hufVar36;
        huf hufVar37 = new huf("FLOAT_LIST_PACKED", 36, 36, 3, cvfVar2);
        huf hufVar38 = new huf("INT64_LIST_PACKED", 37, 37, 3, cvfVar3);
        huf hufVar39 = new huf("UINT64_LIST_PACKED", 38, 38, 3, cvfVar3);
        huf hufVar40 = new huf("INT32_LIST_PACKED", 39, 39, 3, cvfVar4);
        huf hufVar41 = new huf("FIXED64_LIST_PACKED", 40, 40, 3, cvfVar3);
        huf hufVar42 = new huf("FIXED32_LIST_PACKED", 41, 41, 3, cvfVar4);
        huf hufVar43 = new huf("BOOL_LIST_PACKED", 42, 42, 3, cvfVar5);
        huf hufVar44 = new huf("UINT32_LIST_PACKED", 43, 43, 3, cvfVar4);
        huf hufVar45 = new huf("ENUM_LIST_PACKED", 44, 44, 3, cvfVar9);
        huf hufVar46 = new huf("SFIXED32_LIST_PACKED", 45, 45, 3, cvfVar4);
        huf hufVar47 = new huf("SFIXED64_LIST_PACKED", 46, 46, 3, cvfVar3);
        huf hufVar48 = new huf("SINT32_LIST_PACKED", 47, 47, 3, cvfVar4);
        huf hufVar49 = new huf("SINT64_LIST_PACKED", 48, 48, 3, cvfVar3);
        c = hufVar49;
        e = new huf[]{hufVar, hufVar2, hufVar3, hufVar4, hufVar5, hufVar6, hufVar7, hufVar8, hufVar9, hufVar10, hufVar11, hufVar12, hufVar13, hufVar14, hufVar15, hufVar16, hufVar17, hufVar18, hufVar19, hufVar20, hufVar21, hufVar22, hufVar23, hufVar24, hufVar25, hufVar26, hufVar27, hufVar28, hufVar29, hufVar30, hufVar31, hufVar32, hufVar33, hufVar34, hufVar35, hufVar36, hufVar37, hufVar38, hufVar39, hufVar40, hufVar41, hufVar42, hufVar43, hufVar44, hufVar45, hufVar46, hufVar47, hufVar48, hufVar49, new huf("GROUP_LIST", 49, 49, 2, cvfVar7), new huf("MAP", 50, 50, 4, cvf.VOID)};
        huf[] values = values();
        d = new huf[values.length];
        for (huf hufVar50 : values) {
            d[hufVar50.a] = hufVar50;
        }
    }

    public huf(String str, int i, int i2, int i3, cvf cvfVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = cvfVar.a;
            }
        } else {
            Class cls2 = cvfVar.a;
        }
        if (i3 == 1) {
            cvf cvfVar2 = cvf.VOID;
            cvfVar.ordinal();
        }
    }

    public static huf[] values() {
        return (huf[]) e.clone();
    }
}
