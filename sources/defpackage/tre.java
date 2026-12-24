package defpackage;
public final class tre {
    public static final tre b;
    public static final tre c;
    public static final tre[] d;
    public static final tre[] e;
    public final byte a;
    tre EF0;

    static {
        pwe pweVar = pwe.DOUBLE;
        tre treVar = new tre("DOUBLE", 0, 0, 1, pweVar);
        pwe pweVar2 = pwe.FLOAT;
        tre treVar2 = new tre("FLOAT", 1, 1, 1, pweVar2);
        pwe pweVar3 = pwe.LONG;
        tre treVar3 = new tre("INT64", 2, 2, 1, pweVar3);
        tre treVar4 = new tre("UINT64", 3, 3, 1, pweVar3);
        pwe pweVar4 = pwe.INT;
        tre treVar5 = new tre("INT32", 4, 4, 1, pweVar4);
        tre treVar6 = new tre("FIXED64", 5, 5, 1, pweVar3);
        tre treVar7 = new tre("FIXED32", 6, 6, 1, pweVar4);
        pwe pweVar5 = pwe.BOOLEAN;
        tre treVar8 = new tre("BOOL", 7, 7, 1, pweVar5);
        pwe pweVar6 = pwe.STRING;
        tre treVar9 = new tre("STRING", 8, 8, 1, pweVar6);
        pwe pweVar7 = pwe.MESSAGE;
        tre treVar10 = new tre("MESSAGE", 9, 9, 1, pweVar7);
        pwe pweVar8 = pwe.BYTE_STRING;
        tre treVar11 = new tre("BYTES", 10, 10, 1, pweVar8);
        tre treVar12 = new tre("UINT32", 11, 11, 1, pweVar4);
        pwe pweVar9 = pwe.ENUM;
        tre treVar13 = new tre("ENUM", 12, 12, 1, pweVar9);
        tre treVar14 = new tre("SFIXED32", 13, 13, 1, pweVar4);
        tre treVar15 = new tre("SFIXED64", 14, 14, 1, pweVar3);
        tre treVar16 = new tre("SINT32", 15, 15, 1, pweVar4);
        tre treVar17 = new tre("SINT64", 16, 16, 1, pweVar3);
        tre treVar18 = new tre("GROUP", 17, 17, 1, pweVar7);
        tre treVar19 = new tre("DOUBLE_LIST", 18, 18, 2, pweVar);
        tre treVar20 = new tre("FLOAT_LIST", 19, 19, 2, pweVar2);
        tre treVar21 = new tre("INT64_LIST", 20, 20, 2, pweVar3);
        tre treVar22 = new tre("UINT64_LIST", 21, 21, 2, pweVar3);
        tre treVar23 = new tre("INT32_LIST", 22, 22, 2, pweVar4);
        tre treVar24 = new tre("FIXED64_LIST", 23, 23, 2, pweVar3);
        tre treVar25 = new tre("FIXED32_LIST", 24, 24, 2, pweVar4);
        tre treVar26 = new tre("BOOL_LIST", 25, 25, 2, pweVar5);
        tre treVar27 = new tre("STRING_LIST", 26, 26, 2, pweVar6);
        tre treVar28 = new tre("MESSAGE_LIST", 27, 27, 2, pweVar7);
        tre treVar29 = new tre("BYTES_LIST", 28, 28, 2, pweVar8);
        tre treVar30 = new tre("UINT32_LIST", 29, 29, 2, pweVar4);
        tre treVar31 = new tre("ENUM_LIST", 30, 30, 2, pweVar9);
        tre treVar32 = new tre("SFIXED32_LIST", 31, 31, 2, pweVar4);
        tre treVar33 = new tre("SFIXED64_LIST", 32, 32, 2, pweVar3);
        tre treVar34 = new tre("SINT32_LIST", 33, 33, 2, pweVar4);
        tre treVar35 = new tre("SINT64_LIST", 34, 34, 2, pweVar3);
        tre treVar36 = new tre("DOUBLE_LIST_PACKED", 35, 35, 3, pweVar);
        b = treVar36;
        tre treVar37 = new tre("FLOAT_LIST_PACKED", 36, 36, 3, pweVar2);
        tre treVar38 = new tre("INT64_LIST_PACKED", 37, 37, 3, pweVar3);
        tre treVar39 = new tre("UINT64_LIST_PACKED", 38, 38, 3, pweVar3);
        tre treVar40 = new tre("INT32_LIST_PACKED", 39, 39, 3, pweVar4);
        tre treVar41 = new tre("FIXED64_LIST_PACKED", 40, 40, 3, pweVar3);
        tre treVar42 = new tre("FIXED32_LIST_PACKED", 41, 41, 3, pweVar4);
        tre treVar43 = new tre("BOOL_LIST_PACKED", 42, 42, 3, pweVar5);
        tre treVar44 = new tre("UINT32_LIST_PACKED", 43, 43, 3, pweVar4);
        tre treVar45 = new tre("ENUM_LIST_PACKED", 44, 44, 3, pweVar9);
        tre treVar46 = new tre("SFIXED32_LIST_PACKED", 45, 45, 3, pweVar4);
        tre treVar47 = new tre("SFIXED64_LIST_PACKED", 46, 46, 3, pweVar3);
        tre treVar48 = new tre("SINT32_LIST_PACKED", 47, 47, 3, pweVar4);
        tre treVar49 = new tre("SINT64_LIST_PACKED", 48, 48, 3, pweVar3);
        c = treVar49;
        e = new tre[]{treVar, treVar2, treVar3, treVar4, treVar5, treVar6, treVar7, treVar8, treVar9, treVar10, treVar11, treVar12, treVar13, treVar14, treVar15, treVar16, treVar17, treVar18, treVar19, treVar20, treVar21, treVar22, treVar23, treVar24, treVar25, treVar26, treVar27, treVar28, treVar29, treVar30, treVar31, treVar32, treVar33, treVar34, treVar35, treVar36, treVar37, treVar38, treVar39, treVar40, treVar41, treVar42, treVar43, treVar44, treVar45, treVar46, treVar47, treVar48, treVar49, new tre("GROUP_LIST", 49, 49, 2, pweVar7), new tre("MAP", 50, 50, 4, pwe.VOID)};
        tre[] values = values();
        d = new tre[values.length];
        for (tre treVar50 : values) {
            d[treVar50.a] = treVar50;
        }
    }

    public tre(String str, int i, int i2, int i3, pwe pweVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = pweVar.a;
            }
        } else {
            Class cls2 = pweVar.a;
        }
        if (i3 == 1) {
            pwe pweVar2 = pwe.VOID;
            pweVar.ordinal();
        }
    }

    public static tre[] values() {
        return (tre[]) e.clone();
    }
}
