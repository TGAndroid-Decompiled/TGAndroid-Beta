package defpackage;
public final class lae {
    public static final lae b;
    public static final lae c;
    public static final lae[] d;
    public static final lae[] e;
    public final byte a;
    lae EF0;

    static {
        hfe hfeVar = hfe.DOUBLE;
        lae laeVar = new lae("DOUBLE", 0, 0, 1, hfeVar);
        hfe hfeVar2 = hfe.FLOAT;
        lae laeVar2 = new lae("FLOAT", 1, 1, 1, hfeVar2);
        hfe hfeVar3 = hfe.LONG;
        lae laeVar3 = new lae("INT64", 2, 2, 1, hfeVar3);
        lae laeVar4 = new lae("UINT64", 3, 3, 1, hfeVar3);
        hfe hfeVar4 = hfe.INT;
        lae laeVar5 = new lae("INT32", 4, 4, 1, hfeVar4);
        lae laeVar6 = new lae("FIXED64", 5, 5, 1, hfeVar3);
        lae laeVar7 = new lae("FIXED32", 6, 6, 1, hfeVar4);
        hfe hfeVar5 = hfe.BOOLEAN;
        lae laeVar8 = new lae("BOOL", 7, 7, 1, hfeVar5);
        hfe hfeVar6 = hfe.STRING;
        lae laeVar9 = new lae("STRING", 8, 8, 1, hfeVar6);
        hfe hfeVar7 = hfe.MESSAGE;
        lae laeVar10 = new lae("MESSAGE", 9, 9, 1, hfeVar7);
        hfe hfeVar8 = hfe.BYTE_STRING;
        lae laeVar11 = new lae("BYTES", 10, 10, 1, hfeVar8);
        lae laeVar12 = new lae("UINT32", 11, 11, 1, hfeVar4);
        hfe hfeVar9 = hfe.ENUM;
        lae laeVar13 = new lae("ENUM", 12, 12, 1, hfeVar9);
        lae laeVar14 = new lae("SFIXED32", 13, 13, 1, hfeVar4);
        lae laeVar15 = new lae("SFIXED64", 14, 14, 1, hfeVar3);
        lae laeVar16 = new lae("SINT32", 15, 15, 1, hfeVar4);
        lae laeVar17 = new lae("SINT64", 16, 16, 1, hfeVar3);
        lae laeVar18 = new lae("GROUP", 17, 17, 1, hfeVar7);
        lae laeVar19 = new lae("DOUBLE_LIST", 18, 18, 2, hfeVar);
        lae laeVar20 = new lae("FLOAT_LIST", 19, 19, 2, hfeVar2);
        lae laeVar21 = new lae("INT64_LIST", 20, 20, 2, hfeVar3);
        lae laeVar22 = new lae("UINT64_LIST", 21, 21, 2, hfeVar3);
        lae laeVar23 = new lae("INT32_LIST", 22, 22, 2, hfeVar4);
        lae laeVar24 = new lae("FIXED64_LIST", 23, 23, 2, hfeVar3);
        lae laeVar25 = new lae("FIXED32_LIST", 24, 24, 2, hfeVar4);
        lae laeVar26 = new lae("BOOL_LIST", 25, 25, 2, hfeVar5);
        lae laeVar27 = new lae("STRING_LIST", 26, 26, 2, hfeVar6);
        lae laeVar28 = new lae("MESSAGE_LIST", 27, 27, 2, hfeVar7);
        lae laeVar29 = new lae("BYTES_LIST", 28, 28, 2, hfeVar8);
        lae laeVar30 = new lae("UINT32_LIST", 29, 29, 2, hfeVar4);
        lae laeVar31 = new lae("ENUM_LIST", 30, 30, 2, hfeVar9);
        lae laeVar32 = new lae("SFIXED32_LIST", 31, 31, 2, hfeVar4);
        lae laeVar33 = new lae("SFIXED64_LIST", 32, 32, 2, hfeVar3);
        lae laeVar34 = new lae("SINT32_LIST", 33, 33, 2, hfeVar4);
        lae laeVar35 = new lae("SINT64_LIST", 34, 34, 2, hfeVar3);
        lae laeVar36 = new lae("DOUBLE_LIST_PACKED", 35, 35, 3, hfeVar);
        b = laeVar36;
        lae laeVar37 = new lae("FLOAT_LIST_PACKED", 36, 36, 3, hfeVar2);
        lae laeVar38 = new lae("INT64_LIST_PACKED", 37, 37, 3, hfeVar3);
        lae laeVar39 = new lae("UINT64_LIST_PACKED", 38, 38, 3, hfeVar3);
        lae laeVar40 = new lae("INT32_LIST_PACKED", 39, 39, 3, hfeVar4);
        lae laeVar41 = new lae("FIXED64_LIST_PACKED", 40, 40, 3, hfeVar3);
        lae laeVar42 = new lae("FIXED32_LIST_PACKED", 41, 41, 3, hfeVar4);
        lae laeVar43 = new lae("BOOL_LIST_PACKED", 42, 42, 3, hfeVar5);
        lae laeVar44 = new lae("UINT32_LIST_PACKED", 43, 43, 3, hfeVar4);
        lae laeVar45 = new lae("ENUM_LIST_PACKED", 44, 44, 3, hfeVar9);
        lae laeVar46 = new lae("SFIXED32_LIST_PACKED", 45, 45, 3, hfeVar4);
        lae laeVar47 = new lae("SFIXED64_LIST_PACKED", 46, 46, 3, hfeVar3);
        lae laeVar48 = new lae("SINT32_LIST_PACKED", 47, 47, 3, hfeVar4);
        lae laeVar49 = new lae("SINT64_LIST_PACKED", 48, 48, 3, hfeVar3);
        c = laeVar49;
        e = new lae[]{laeVar, laeVar2, laeVar3, laeVar4, laeVar5, laeVar6, laeVar7, laeVar8, laeVar9, laeVar10, laeVar11, laeVar12, laeVar13, laeVar14, laeVar15, laeVar16, laeVar17, laeVar18, laeVar19, laeVar20, laeVar21, laeVar22, laeVar23, laeVar24, laeVar25, laeVar26, laeVar27, laeVar28, laeVar29, laeVar30, laeVar31, laeVar32, laeVar33, laeVar34, laeVar35, laeVar36, laeVar37, laeVar38, laeVar39, laeVar40, laeVar41, laeVar42, laeVar43, laeVar44, laeVar45, laeVar46, laeVar47, laeVar48, laeVar49, new lae("GROUP_LIST", 49, 49, 2, hfeVar7), new lae("MAP", 50, 50, 4, hfe.VOID)};
        lae[] values = values();
        d = new lae[values.length];
        for (lae laeVar50 : values) {
            d[laeVar50.a] = laeVar50;
        }
    }

    public lae(String str, int i, int i2, int i3, hfe hfeVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = hfeVar.a;
            }
        } else {
            Class cls2 = hfeVar.a;
        }
        if (i3 == 1) {
            hfe hfeVar2 = hfe.VOID;
            hfeVar.ordinal();
        }
    }

    public static lae[] values() {
        return (lae[]) e.clone();
    }
}
