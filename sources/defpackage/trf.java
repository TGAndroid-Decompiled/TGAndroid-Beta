package defpackage;
public final class trf {
    public static final trf b;
    public static final trf c;
    public static final trf[] d;
    public static final trf[] e;
    public final byte a;
    trf EF0;

    static {
        osf osfVar = osf.DOUBLE;
        trf trfVar = new trf("DOUBLE", 0, 0, 1, osfVar);
        osf osfVar2 = osf.FLOAT;
        trf trfVar2 = new trf("FLOAT", 1, 1, 1, osfVar2);
        osf osfVar3 = osf.LONG;
        trf trfVar3 = new trf("INT64", 2, 2, 1, osfVar3);
        trf trfVar4 = new trf("UINT64", 3, 3, 1, osfVar3);
        osf osfVar4 = osf.INT;
        trf trfVar5 = new trf("INT32", 4, 4, 1, osfVar4);
        trf trfVar6 = new trf("FIXED64", 5, 5, 1, osfVar3);
        trf trfVar7 = new trf("FIXED32", 6, 6, 1, osfVar4);
        osf osfVar5 = osf.BOOLEAN;
        trf trfVar8 = new trf("BOOL", 7, 7, 1, osfVar5);
        osf osfVar6 = osf.STRING;
        trf trfVar9 = new trf("STRING", 8, 8, 1, osfVar6);
        osf osfVar7 = osf.MESSAGE;
        trf trfVar10 = new trf("MESSAGE", 9, 9, 1, osfVar7);
        osf osfVar8 = osf.BYTE_STRING;
        trf trfVar11 = new trf("BYTES", 10, 10, 1, osfVar8);
        trf trfVar12 = new trf("UINT32", 11, 11, 1, osfVar4);
        osf osfVar9 = osf.ENUM;
        trf trfVar13 = new trf("ENUM", 12, 12, 1, osfVar9);
        trf trfVar14 = new trf("SFIXED32", 13, 13, 1, osfVar4);
        trf trfVar15 = new trf("SFIXED64", 14, 14, 1, osfVar3);
        trf trfVar16 = new trf("SINT32", 15, 15, 1, osfVar4);
        trf trfVar17 = new trf("SINT64", 16, 16, 1, osfVar3);
        trf trfVar18 = new trf("GROUP", 17, 17, 1, osfVar7);
        trf trfVar19 = new trf("DOUBLE_LIST", 18, 18, 2, osfVar);
        trf trfVar20 = new trf("FLOAT_LIST", 19, 19, 2, osfVar2);
        trf trfVar21 = new trf("INT64_LIST", 20, 20, 2, osfVar3);
        trf trfVar22 = new trf("UINT64_LIST", 21, 21, 2, osfVar3);
        trf trfVar23 = new trf("INT32_LIST", 22, 22, 2, osfVar4);
        trf trfVar24 = new trf("FIXED64_LIST", 23, 23, 2, osfVar3);
        trf trfVar25 = new trf("FIXED32_LIST", 24, 24, 2, osfVar4);
        trf trfVar26 = new trf("BOOL_LIST", 25, 25, 2, osfVar5);
        trf trfVar27 = new trf("STRING_LIST", 26, 26, 2, osfVar6);
        trf trfVar28 = new trf("MESSAGE_LIST", 27, 27, 2, osfVar7);
        trf trfVar29 = new trf("BYTES_LIST", 28, 28, 2, osfVar8);
        trf trfVar30 = new trf("UINT32_LIST", 29, 29, 2, osfVar4);
        trf trfVar31 = new trf("ENUM_LIST", 30, 30, 2, osfVar9);
        trf trfVar32 = new trf("SFIXED32_LIST", 31, 31, 2, osfVar4);
        trf trfVar33 = new trf("SFIXED64_LIST", 32, 32, 2, osfVar3);
        trf trfVar34 = new trf("SINT32_LIST", 33, 33, 2, osfVar4);
        trf trfVar35 = new trf("SINT64_LIST", 34, 34, 2, osfVar3);
        trf trfVar36 = new trf("DOUBLE_LIST_PACKED", 35, 35, 3, osfVar);
        b = trfVar36;
        trf trfVar37 = new trf("FLOAT_LIST_PACKED", 36, 36, 3, osfVar2);
        trf trfVar38 = new trf("INT64_LIST_PACKED", 37, 37, 3, osfVar3);
        trf trfVar39 = new trf("UINT64_LIST_PACKED", 38, 38, 3, osfVar3);
        trf trfVar40 = new trf("INT32_LIST_PACKED", 39, 39, 3, osfVar4);
        trf trfVar41 = new trf("FIXED64_LIST_PACKED", 40, 40, 3, osfVar3);
        trf trfVar42 = new trf("FIXED32_LIST_PACKED", 41, 41, 3, osfVar4);
        trf trfVar43 = new trf("BOOL_LIST_PACKED", 42, 42, 3, osfVar5);
        trf trfVar44 = new trf("UINT32_LIST_PACKED", 43, 43, 3, osfVar4);
        trf trfVar45 = new trf("ENUM_LIST_PACKED", 44, 44, 3, osfVar9);
        trf trfVar46 = new trf("SFIXED32_LIST_PACKED", 45, 45, 3, osfVar4);
        trf trfVar47 = new trf("SFIXED64_LIST_PACKED", 46, 46, 3, osfVar3);
        trf trfVar48 = new trf("SINT32_LIST_PACKED", 47, 47, 3, osfVar4);
        trf trfVar49 = new trf("SINT64_LIST_PACKED", 48, 48, 3, osfVar3);
        c = trfVar49;
        e = new trf[]{trfVar, trfVar2, trfVar3, trfVar4, trfVar5, trfVar6, trfVar7, trfVar8, trfVar9, trfVar10, trfVar11, trfVar12, trfVar13, trfVar14, trfVar15, trfVar16, trfVar17, trfVar18, trfVar19, trfVar20, trfVar21, trfVar22, trfVar23, trfVar24, trfVar25, trfVar26, trfVar27, trfVar28, trfVar29, trfVar30, trfVar31, trfVar32, trfVar33, trfVar34, trfVar35, trfVar36, trfVar37, trfVar38, trfVar39, trfVar40, trfVar41, trfVar42, trfVar43, trfVar44, trfVar45, trfVar46, trfVar47, trfVar48, trfVar49, new trf("GROUP_LIST", 49, 49, 2, osfVar7), new trf("MAP", 50, 50, 4, osf.VOID)};
        trf[] values = values();
        d = new trf[values.length];
        for (trf trfVar50 : values) {
            d[trfVar50.a] = trfVar50;
        }
    }

    public trf(String str, int i, int i2, int i3, osf osfVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = osfVar.a;
            }
        } else {
            Class cls2 = osfVar.a;
        }
        if (i3 == 1) {
            osf osfVar2 = osf.VOID;
            osfVar.ordinal();
        }
    }

    public static trf[] values() {
        return (trf[]) e.clone();
    }
}
