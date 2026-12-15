package defpackage;
public final class kee {
    public static final kee b;
    public static final kee c;
    public static final kee[] d;
    public static final kee[] e;
    public final byte a;
    kee EF0;

    static {
        gje gjeVar = gje.DOUBLE;
        kee keeVar = new kee("DOUBLE", 0, 0, 1, gjeVar);
        gje gjeVar2 = gje.FLOAT;
        kee keeVar2 = new kee("FLOAT", 1, 1, 1, gjeVar2);
        gje gjeVar3 = gje.LONG;
        kee keeVar3 = new kee("INT64", 2, 2, 1, gjeVar3);
        kee keeVar4 = new kee("UINT64", 3, 3, 1, gjeVar3);
        gje gjeVar4 = gje.INT;
        kee keeVar5 = new kee("INT32", 4, 4, 1, gjeVar4);
        kee keeVar6 = new kee("FIXED64", 5, 5, 1, gjeVar3);
        kee keeVar7 = new kee("FIXED32", 6, 6, 1, gjeVar4);
        gje gjeVar5 = gje.BOOLEAN;
        kee keeVar8 = new kee("BOOL", 7, 7, 1, gjeVar5);
        gje gjeVar6 = gje.STRING;
        kee keeVar9 = new kee("STRING", 8, 8, 1, gjeVar6);
        gje gjeVar7 = gje.MESSAGE;
        kee keeVar10 = new kee("MESSAGE", 9, 9, 1, gjeVar7);
        gje gjeVar8 = gje.BYTE_STRING;
        kee keeVar11 = new kee("BYTES", 10, 10, 1, gjeVar8);
        kee keeVar12 = new kee("UINT32", 11, 11, 1, gjeVar4);
        gje gjeVar9 = gje.ENUM;
        kee keeVar13 = new kee("ENUM", 12, 12, 1, gjeVar9);
        kee keeVar14 = new kee("SFIXED32", 13, 13, 1, gjeVar4);
        kee keeVar15 = new kee("SFIXED64", 14, 14, 1, gjeVar3);
        kee keeVar16 = new kee("SINT32", 15, 15, 1, gjeVar4);
        kee keeVar17 = new kee("SINT64", 16, 16, 1, gjeVar3);
        kee keeVar18 = new kee("GROUP", 17, 17, 1, gjeVar7);
        kee keeVar19 = new kee("DOUBLE_LIST", 18, 18, 2, gjeVar);
        kee keeVar20 = new kee("FLOAT_LIST", 19, 19, 2, gjeVar2);
        kee keeVar21 = new kee("INT64_LIST", 20, 20, 2, gjeVar3);
        kee keeVar22 = new kee("UINT64_LIST", 21, 21, 2, gjeVar3);
        kee keeVar23 = new kee("INT32_LIST", 22, 22, 2, gjeVar4);
        kee keeVar24 = new kee("FIXED64_LIST", 23, 23, 2, gjeVar3);
        kee keeVar25 = new kee("FIXED32_LIST", 24, 24, 2, gjeVar4);
        kee keeVar26 = new kee("BOOL_LIST", 25, 25, 2, gjeVar5);
        kee keeVar27 = new kee("STRING_LIST", 26, 26, 2, gjeVar6);
        kee keeVar28 = new kee("MESSAGE_LIST", 27, 27, 2, gjeVar7);
        kee keeVar29 = new kee("BYTES_LIST", 28, 28, 2, gjeVar8);
        kee keeVar30 = new kee("UINT32_LIST", 29, 29, 2, gjeVar4);
        kee keeVar31 = new kee("ENUM_LIST", 30, 30, 2, gjeVar9);
        kee keeVar32 = new kee("SFIXED32_LIST", 31, 31, 2, gjeVar4);
        kee keeVar33 = new kee("SFIXED64_LIST", 32, 32, 2, gjeVar3);
        kee keeVar34 = new kee("SINT32_LIST", 33, 33, 2, gjeVar4);
        kee keeVar35 = new kee("SINT64_LIST", 34, 34, 2, gjeVar3);
        kee keeVar36 = new kee("DOUBLE_LIST_PACKED", 35, 35, 3, gjeVar);
        b = keeVar36;
        kee keeVar37 = new kee("FLOAT_LIST_PACKED", 36, 36, 3, gjeVar2);
        kee keeVar38 = new kee("INT64_LIST_PACKED", 37, 37, 3, gjeVar3);
        kee keeVar39 = new kee("UINT64_LIST_PACKED", 38, 38, 3, gjeVar3);
        kee keeVar40 = new kee("INT32_LIST_PACKED", 39, 39, 3, gjeVar4);
        kee keeVar41 = new kee("FIXED64_LIST_PACKED", 40, 40, 3, gjeVar3);
        kee keeVar42 = new kee("FIXED32_LIST_PACKED", 41, 41, 3, gjeVar4);
        kee keeVar43 = new kee("BOOL_LIST_PACKED", 42, 42, 3, gjeVar5);
        kee keeVar44 = new kee("UINT32_LIST_PACKED", 43, 43, 3, gjeVar4);
        kee keeVar45 = new kee("ENUM_LIST_PACKED", 44, 44, 3, gjeVar9);
        kee keeVar46 = new kee("SFIXED32_LIST_PACKED", 45, 45, 3, gjeVar4);
        kee keeVar47 = new kee("SFIXED64_LIST_PACKED", 46, 46, 3, gjeVar3);
        kee keeVar48 = new kee("SINT32_LIST_PACKED", 47, 47, 3, gjeVar4);
        kee keeVar49 = new kee("SINT64_LIST_PACKED", 48, 48, 3, gjeVar3);
        c = keeVar49;
        e = new kee[]{keeVar, keeVar2, keeVar3, keeVar4, keeVar5, keeVar6, keeVar7, keeVar8, keeVar9, keeVar10, keeVar11, keeVar12, keeVar13, keeVar14, keeVar15, keeVar16, keeVar17, keeVar18, keeVar19, keeVar20, keeVar21, keeVar22, keeVar23, keeVar24, keeVar25, keeVar26, keeVar27, keeVar28, keeVar29, keeVar30, keeVar31, keeVar32, keeVar33, keeVar34, keeVar35, keeVar36, keeVar37, keeVar38, keeVar39, keeVar40, keeVar41, keeVar42, keeVar43, keeVar44, keeVar45, keeVar46, keeVar47, keeVar48, keeVar49, new kee("GROUP_LIST", 49, 49, 2, gjeVar7), new kee("MAP", 50, 50, 4, gje.VOID)};
        kee[] values = values();
        d = new kee[values.length];
        for (kee keeVar50 : values) {
            d[keeVar50.a] = keeVar50;
        }
    }

    public kee(String str, int i, int i2, int i3, gje gjeVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = gjeVar.a;
            }
        } else {
            Class cls2 = gjeVar.a;
        }
        if (i3 == 1) {
            gje gjeVar2 = gje.VOID;
            gjeVar.ordinal();
        }
    }

    public static kee[] values() {
        return (kee[]) e.clone();
    }
}
