package defpackage;
public final class sxg {
    public static final sxg b;
    public static final sxg c;
    public static final sxg[] d;
    public static final sxg[] e;
    public final byte a;
    sxg EF0;

    static {
        j1h j1hVar = j1h.DOUBLE;
        sxg sxgVar = new sxg("DOUBLE", 0, 0, 1, j1hVar);
        j1h j1hVar2 = j1h.FLOAT;
        sxg sxgVar2 = new sxg("FLOAT", 1, 1, 1, j1hVar2);
        j1h j1hVar3 = j1h.LONG;
        sxg sxgVar3 = new sxg("INT64", 2, 2, 1, j1hVar3);
        sxg sxgVar4 = new sxg("UINT64", 3, 3, 1, j1hVar3);
        j1h j1hVar4 = j1h.INT;
        sxg sxgVar5 = new sxg("INT32", 4, 4, 1, j1hVar4);
        sxg sxgVar6 = new sxg("FIXED64", 5, 5, 1, j1hVar3);
        sxg sxgVar7 = new sxg("FIXED32", 6, 6, 1, j1hVar4);
        j1h j1hVar5 = j1h.BOOLEAN;
        sxg sxgVar8 = new sxg("BOOL", 7, 7, 1, j1hVar5);
        j1h j1hVar6 = j1h.STRING;
        sxg sxgVar9 = new sxg("STRING", 8, 8, 1, j1hVar6);
        j1h j1hVar7 = j1h.MESSAGE;
        sxg sxgVar10 = new sxg("MESSAGE", 9, 9, 1, j1hVar7);
        j1h j1hVar8 = j1h.BYTE_STRING;
        sxg sxgVar11 = new sxg("BYTES", 10, 10, 1, j1hVar8);
        sxg sxgVar12 = new sxg("UINT32", 11, 11, 1, j1hVar4);
        j1h j1hVar9 = j1h.ENUM;
        sxg sxgVar13 = new sxg("ENUM", 12, 12, 1, j1hVar9);
        sxg sxgVar14 = new sxg("SFIXED32", 13, 13, 1, j1hVar4);
        sxg sxgVar15 = new sxg("SFIXED64", 14, 14, 1, j1hVar3);
        sxg sxgVar16 = new sxg("SINT32", 15, 15, 1, j1hVar4);
        sxg sxgVar17 = new sxg("SINT64", 16, 16, 1, j1hVar3);
        sxg sxgVar18 = new sxg("GROUP", 17, 17, 1, j1hVar7);
        sxg sxgVar19 = new sxg("DOUBLE_LIST", 18, 18, 2, j1hVar);
        sxg sxgVar20 = new sxg("FLOAT_LIST", 19, 19, 2, j1hVar2);
        sxg sxgVar21 = new sxg("INT64_LIST", 20, 20, 2, j1hVar3);
        sxg sxgVar22 = new sxg("UINT64_LIST", 21, 21, 2, j1hVar3);
        sxg sxgVar23 = new sxg("INT32_LIST", 22, 22, 2, j1hVar4);
        sxg sxgVar24 = new sxg("FIXED64_LIST", 23, 23, 2, j1hVar3);
        sxg sxgVar25 = new sxg("FIXED32_LIST", 24, 24, 2, j1hVar4);
        sxg sxgVar26 = new sxg("BOOL_LIST", 25, 25, 2, j1hVar5);
        sxg sxgVar27 = new sxg("STRING_LIST", 26, 26, 2, j1hVar6);
        sxg sxgVar28 = new sxg("MESSAGE_LIST", 27, 27, 2, j1hVar7);
        sxg sxgVar29 = new sxg("BYTES_LIST", 28, 28, 2, j1hVar8);
        sxg sxgVar30 = new sxg("UINT32_LIST", 29, 29, 2, j1hVar4);
        sxg sxgVar31 = new sxg("ENUM_LIST", 30, 30, 2, j1hVar9);
        sxg sxgVar32 = new sxg("SFIXED32_LIST", 31, 31, 2, j1hVar4);
        sxg sxgVar33 = new sxg("SFIXED64_LIST", 32, 32, 2, j1hVar3);
        sxg sxgVar34 = new sxg("SINT32_LIST", 33, 33, 2, j1hVar4);
        sxg sxgVar35 = new sxg("SINT64_LIST", 34, 34, 2, j1hVar3);
        sxg sxgVar36 = new sxg("DOUBLE_LIST_PACKED", 35, 35, 3, j1hVar);
        b = sxgVar36;
        sxg sxgVar37 = new sxg("FLOAT_LIST_PACKED", 36, 36, 3, j1hVar2);
        sxg sxgVar38 = new sxg("INT64_LIST_PACKED", 37, 37, 3, j1hVar3);
        sxg sxgVar39 = new sxg("UINT64_LIST_PACKED", 38, 38, 3, j1hVar3);
        sxg sxgVar40 = new sxg("INT32_LIST_PACKED", 39, 39, 3, j1hVar4);
        sxg sxgVar41 = new sxg("FIXED64_LIST_PACKED", 40, 40, 3, j1hVar3);
        sxg sxgVar42 = new sxg("FIXED32_LIST_PACKED", 41, 41, 3, j1hVar4);
        sxg sxgVar43 = new sxg("BOOL_LIST_PACKED", 42, 42, 3, j1hVar5);
        sxg sxgVar44 = new sxg("UINT32_LIST_PACKED", 43, 43, 3, j1hVar4);
        sxg sxgVar45 = new sxg("ENUM_LIST_PACKED", 44, 44, 3, j1hVar9);
        sxg sxgVar46 = new sxg("SFIXED32_LIST_PACKED", 45, 45, 3, j1hVar4);
        sxg sxgVar47 = new sxg("SFIXED64_LIST_PACKED", 46, 46, 3, j1hVar3);
        sxg sxgVar48 = new sxg("SINT32_LIST_PACKED", 47, 47, 3, j1hVar4);
        sxg sxgVar49 = new sxg("SINT64_LIST_PACKED", 48, 48, 3, j1hVar3);
        c = sxgVar49;
        e = new sxg[]{sxgVar, sxgVar2, sxgVar3, sxgVar4, sxgVar5, sxgVar6, sxgVar7, sxgVar8, sxgVar9, sxgVar10, sxgVar11, sxgVar12, sxgVar13, sxgVar14, sxgVar15, sxgVar16, sxgVar17, sxgVar18, sxgVar19, sxgVar20, sxgVar21, sxgVar22, sxgVar23, sxgVar24, sxgVar25, sxgVar26, sxgVar27, sxgVar28, sxgVar29, sxgVar30, sxgVar31, sxgVar32, sxgVar33, sxgVar34, sxgVar35, sxgVar36, sxgVar37, sxgVar38, sxgVar39, sxgVar40, sxgVar41, sxgVar42, sxgVar43, sxgVar44, sxgVar45, sxgVar46, sxgVar47, sxgVar48, sxgVar49, new sxg("GROUP_LIST", 49, 49, 2, j1hVar7), new sxg("MAP", 50, 50, 4, j1h.VOID)};
        sxg[] values = values();
        d = new sxg[values.length];
        for (sxg sxgVar50 : values) {
            d[sxgVar50.a] = sxgVar50;
        }
    }

    public sxg(String str, int i, int i2, int i3, j1h j1hVar) {
        this.a = i2;
        int i4 = cyg.a[g19.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = j1hVar.a;
            }
        } else {
            Class cls2 = j1hVar.a;
        }
        if (i3 == 1) {
            int i5 = cyg.b[j1hVar.ordinal()];
        }
    }

    public static sxg[] values() {
        return (sxg[]) e.clone();
    }
}
