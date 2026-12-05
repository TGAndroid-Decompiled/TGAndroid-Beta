package defpackage;
public final class nrf {
    public static final nrf b;
    public static final nrf c;
    public static final nrf[] d;
    public static final nrf[] e;
    public final byte a;
    nrf EF0;

    static {
        isf isfVar = isf.DOUBLE;
        nrf nrfVar = new nrf("DOUBLE", 0, 0, 1, isfVar);
        isf isfVar2 = isf.FLOAT;
        nrf nrfVar2 = new nrf("FLOAT", 1, 1, 1, isfVar2);
        isf isfVar3 = isf.LONG;
        nrf nrfVar3 = new nrf("INT64", 2, 2, 1, isfVar3);
        nrf nrfVar4 = new nrf("UINT64", 3, 3, 1, isfVar3);
        isf isfVar4 = isf.INT;
        nrf nrfVar5 = new nrf("INT32", 4, 4, 1, isfVar4);
        nrf nrfVar6 = new nrf("FIXED64", 5, 5, 1, isfVar3);
        nrf nrfVar7 = new nrf("FIXED32", 6, 6, 1, isfVar4);
        isf isfVar5 = isf.BOOLEAN;
        nrf nrfVar8 = new nrf("BOOL", 7, 7, 1, isfVar5);
        isf isfVar6 = isf.STRING;
        nrf nrfVar9 = new nrf("STRING", 8, 8, 1, isfVar6);
        isf isfVar7 = isf.MESSAGE;
        nrf nrfVar10 = new nrf("MESSAGE", 9, 9, 1, isfVar7);
        isf isfVar8 = isf.BYTE_STRING;
        nrf nrfVar11 = new nrf("BYTES", 10, 10, 1, isfVar8);
        nrf nrfVar12 = new nrf("UINT32", 11, 11, 1, isfVar4);
        isf isfVar9 = isf.ENUM;
        nrf nrfVar13 = new nrf("ENUM", 12, 12, 1, isfVar9);
        nrf nrfVar14 = new nrf("SFIXED32", 13, 13, 1, isfVar4);
        nrf nrfVar15 = new nrf("SFIXED64", 14, 14, 1, isfVar3);
        nrf nrfVar16 = new nrf("SINT32", 15, 15, 1, isfVar4);
        nrf nrfVar17 = new nrf("SINT64", 16, 16, 1, isfVar3);
        nrf nrfVar18 = new nrf("GROUP", 17, 17, 1, isfVar7);
        nrf nrfVar19 = new nrf("DOUBLE_LIST", 18, 18, 2, isfVar);
        nrf nrfVar20 = new nrf("FLOAT_LIST", 19, 19, 2, isfVar2);
        nrf nrfVar21 = new nrf("INT64_LIST", 20, 20, 2, isfVar3);
        nrf nrfVar22 = new nrf("UINT64_LIST", 21, 21, 2, isfVar3);
        nrf nrfVar23 = new nrf("INT32_LIST", 22, 22, 2, isfVar4);
        nrf nrfVar24 = new nrf("FIXED64_LIST", 23, 23, 2, isfVar3);
        nrf nrfVar25 = new nrf("FIXED32_LIST", 24, 24, 2, isfVar4);
        nrf nrfVar26 = new nrf("BOOL_LIST", 25, 25, 2, isfVar5);
        nrf nrfVar27 = new nrf("STRING_LIST", 26, 26, 2, isfVar6);
        nrf nrfVar28 = new nrf("MESSAGE_LIST", 27, 27, 2, isfVar7);
        nrf nrfVar29 = new nrf("BYTES_LIST", 28, 28, 2, isfVar8);
        nrf nrfVar30 = new nrf("UINT32_LIST", 29, 29, 2, isfVar4);
        nrf nrfVar31 = new nrf("ENUM_LIST", 30, 30, 2, isfVar9);
        nrf nrfVar32 = new nrf("SFIXED32_LIST", 31, 31, 2, isfVar4);
        nrf nrfVar33 = new nrf("SFIXED64_LIST", 32, 32, 2, isfVar3);
        nrf nrfVar34 = new nrf("SINT32_LIST", 33, 33, 2, isfVar4);
        nrf nrfVar35 = new nrf("SINT64_LIST", 34, 34, 2, isfVar3);
        nrf nrfVar36 = new nrf("DOUBLE_LIST_PACKED", 35, 35, 3, isfVar);
        b = nrfVar36;
        nrf nrfVar37 = new nrf("FLOAT_LIST_PACKED", 36, 36, 3, isfVar2);
        nrf nrfVar38 = new nrf("INT64_LIST_PACKED", 37, 37, 3, isfVar3);
        nrf nrfVar39 = new nrf("UINT64_LIST_PACKED", 38, 38, 3, isfVar3);
        nrf nrfVar40 = new nrf("INT32_LIST_PACKED", 39, 39, 3, isfVar4);
        nrf nrfVar41 = new nrf("FIXED64_LIST_PACKED", 40, 40, 3, isfVar3);
        nrf nrfVar42 = new nrf("FIXED32_LIST_PACKED", 41, 41, 3, isfVar4);
        nrf nrfVar43 = new nrf("BOOL_LIST_PACKED", 42, 42, 3, isfVar5);
        nrf nrfVar44 = new nrf("UINT32_LIST_PACKED", 43, 43, 3, isfVar4);
        nrf nrfVar45 = new nrf("ENUM_LIST_PACKED", 44, 44, 3, isfVar9);
        nrf nrfVar46 = new nrf("SFIXED32_LIST_PACKED", 45, 45, 3, isfVar4);
        nrf nrfVar47 = new nrf("SFIXED64_LIST_PACKED", 46, 46, 3, isfVar3);
        nrf nrfVar48 = new nrf("SINT32_LIST_PACKED", 47, 47, 3, isfVar4);
        nrf nrfVar49 = new nrf("SINT64_LIST_PACKED", 48, 48, 3, isfVar3);
        c = nrfVar49;
        e = new nrf[]{nrfVar, nrfVar2, nrfVar3, nrfVar4, nrfVar5, nrfVar6, nrfVar7, nrfVar8, nrfVar9, nrfVar10, nrfVar11, nrfVar12, nrfVar13, nrfVar14, nrfVar15, nrfVar16, nrfVar17, nrfVar18, nrfVar19, nrfVar20, nrfVar21, nrfVar22, nrfVar23, nrfVar24, nrfVar25, nrfVar26, nrfVar27, nrfVar28, nrfVar29, nrfVar30, nrfVar31, nrfVar32, nrfVar33, nrfVar34, nrfVar35, nrfVar36, nrfVar37, nrfVar38, nrfVar39, nrfVar40, nrfVar41, nrfVar42, nrfVar43, nrfVar44, nrfVar45, nrfVar46, nrfVar47, nrfVar48, nrfVar49, new nrf("GROUP_LIST", 49, 49, 2, isfVar7), new nrf("MAP", 50, 50, 4, isf.VOID)};
        nrf[] values = values();
        d = new nrf[values.length];
        for (nrf nrfVar50 : values) {
            d[nrfVar50.a] = nrfVar50;
        }
    }

    public nrf(String str, int i, int i2, int i3, isf isfVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = isfVar.a;
            }
        } else {
            Class cls2 = isfVar.a;
        }
        if (i3 == 1) {
            isf isfVar2 = isf.VOID;
            isfVar.ordinal();
        }
    }

    public static nrf[] values() {
        return (nrf[]) e.clone();
    }
}
