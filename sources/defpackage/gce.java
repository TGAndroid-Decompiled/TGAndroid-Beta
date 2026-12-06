package defpackage;
public final class gce {
    public static final gce b;
    public static final gce c;
    public static final gce[] d;
    public static final gce[] e;
    public final byte a;
    gce EF0;

    static {
        che cheVar = che.DOUBLE;
        gce gceVar = new gce("DOUBLE", 0, 0, 1, cheVar);
        che cheVar2 = che.FLOAT;
        gce gceVar2 = new gce("FLOAT", 1, 1, 1, cheVar2);
        che cheVar3 = che.LONG;
        gce gceVar3 = new gce("INT64", 2, 2, 1, cheVar3);
        gce gceVar4 = new gce("UINT64", 3, 3, 1, cheVar3);
        che cheVar4 = che.INT;
        gce gceVar5 = new gce("INT32", 4, 4, 1, cheVar4);
        gce gceVar6 = new gce("FIXED64", 5, 5, 1, cheVar3);
        gce gceVar7 = new gce("FIXED32", 6, 6, 1, cheVar4);
        che cheVar5 = che.BOOLEAN;
        gce gceVar8 = new gce("BOOL", 7, 7, 1, cheVar5);
        che cheVar6 = che.STRING;
        gce gceVar9 = new gce("STRING", 8, 8, 1, cheVar6);
        che cheVar7 = che.MESSAGE;
        gce gceVar10 = new gce("MESSAGE", 9, 9, 1, cheVar7);
        che cheVar8 = che.BYTE_STRING;
        gce gceVar11 = new gce("BYTES", 10, 10, 1, cheVar8);
        gce gceVar12 = new gce("UINT32", 11, 11, 1, cheVar4);
        che cheVar9 = che.ENUM;
        gce gceVar13 = new gce("ENUM", 12, 12, 1, cheVar9);
        gce gceVar14 = new gce("SFIXED32", 13, 13, 1, cheVar4);
        gce gceVar15 = new gce("SFIXED64", 14, 14, 1, cheVar3);
        gce gceVar16 = new gce("SINT32", 15, 15, 1, cheVar4);
        gce gceVar17 = new gce("SINT64", 16, 16, 1, cheVar3);
        gce gceVar18 = new gce("GROUP", 17, 17, 1, cheVar7);
        gce gceVar19 = new gce("DOUBLE_LIST", 18, 18, 2, cheVar);
        gce gceVar20 = new gce("FLOAT_LIST", 19, 19, 2, cheVar2);
        gce gceVar21 = new gce("INT64_LIST", 20, 20, 2, cheVar3);
        gce gceVar22 = new gce("UINT64_LIST", 21, 21, 2, cheVar3);
        gce gceVar23 = new gce("INT32_LIST", 22, 22, 2, cheVar4);
        gce gceVar24 = new gce("FIXED64_LIST", 23, 23, 2, cheVar3);
        gce gceVar25 = new gce("FIXED32_LIST", 24, 24, 2, cheVar4);
        gce gceVar26 = new gce("BOOL_LIST", 25, 25, 2, cheVar5);
        gce gceVar27 = new gce("STRING_LIST", 26, 26, 2, cheVar6);
        gce gceVar28 = new gce("MESSAGE_LIST", 27, 27, 2, cheVar7);
        gce gceVar29 = new gce("BYTES_LIST", 28, 28, 2, cheVar8);
        gce gceVar30 = new gce("UINT32_LIST", 29, 29, 2, cheVar4);
        gce gceVar31 = new gce("ENUM_LIST", 30, 30, 2, cheVar9);
        gce gceVar32 = new gce("SFIXED32_LIST", 31, 31, 2, cheVar4);
        gce gceVar33 = new gce("SFIXED64_LIST", 32, 32, 2, cheVar3);
        gce gceVar34 = new gce("SINT32_LIST", 33, 33, 2, cheVar4);
        gce gceVar35 = new gce("SINT64_LIST", 34, 34, 2, cheVar3);
        gce gceVar36 = new gce("DOUBLE_LIST_PACKED", 35, 35, 3, cheVar);
        b = gceVar36;
        gce gceVar37 = new gce("FLOAT_LIST_PACKED", 36, 36, 3, cheVar2);
        gce gceVar38 = new gce("INT64_LIST_PACKED", 37, 37, 3, cheVar3);
        gce gceVar39 = new gce("UINT64_LIST_PACKED", 38, 38, 3, cheVar3);
        gce gceVar40 = new gce("INT32_LIST_PACKED", 39, 39, 3, cheVar4);
        gce gceVar41 = new gce("FIXED64_LIST_PACKED", 40, 40, 3, cheVar3);
        gce gceVar42 = new gce("FIXED32_LIST_PACKED", 41, 41, 3, cheVar4);
        gce gceVar43 = new gce("BOOL_LIST_PACKED", 42, 42, 3, cheVar5);
        gce gceVar44 = new gce("UINT32_LIST_PACKED", 43, 43, 3, cheVar4);
        gce gceVar45 = new gce("ENUM_LIST_PACKED", 44, 44, 3, cheVar9);
        gce gceVar46 = new gce("SFIXED32_LIST_PACKED", 45, 45, 3, cheVar4);
        gce gceVar47 = new gce("SFIXED64_LIST_PACKED", 46, 46, 3, cheVar3);
        gce gceVar48 = new gce("SINT32_LIST_PACKED", 47, 47, 3, cheVar4);
        gce gceVar49 = new gce("SINT64_LIST_PACKED", 48, 48, 3, cheVar3);
        c = gceVar49;
        e = new gce[]{gceVar, gceVar2, gceVar3, gceVar4, gceVar5, gceVar6, gceVar7, gceVar8, gceVar9, gceVar10, gceVar11, gceVar12, gceVar13, gceVar14, gceVar15, gceVar16, gceVar17, gceVar18, gceVar19, gceVar20, gceVar21, gceVar22, gceVar23, gceVar24, gceVar25, gceVar26, gceVar27, gceVar28, gceVar29, gceVar30, gceVar31, gceVar32, gceVar33, gceVar34, gceVar35, gceVar36, gceVar37, gceVar38, gceVar39, gceVar40, gceVar41, gceVar42, gceVar43, gceVar44, gceVar45, gceVar46, gceVar47, gceVar48, gceVar49, new gce("GROUP_LIST", 49, 49, 2, cheVar7), new gce("MAP", 50, 50, 4, che.VOID)};
        gce[] values = values();
        d = new gce[values.length];
        for (gce gceVar50 : values) {
            d[gceVar50.a] = gceVar50;
        }
    }

    public gce(String str, int i, int i2, int i3, che cheVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = cheVar.a;
            }
        } else {
            Class cls2 = cheVar.a;
        }
        if (i3 == 1) {
            che cheVar2 = che.VOID;
            cheVar.ordinal();
        }
    }

    public static gce[] values() {
        return (gce[]) e.clone();
    }
}
