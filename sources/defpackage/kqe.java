package defpackage;
public final class kqe {
    public static final kqe b;
    public static final kqe c;
    public static final kqe[] d;
    public static final kqe[] e;
    public final byte a;
    kqe EF0;

    static {
        gve gveVar = gve.DOUBLE;
        kqe kqeVar = new kqe("DOUBLE", 0, 0, 1, gveVar);
        gve gveVar2 = gve.FLOAT;
        kqe kqeVar2 = new kqe("FLOAT", 1, 1, 1, gveVar2);
        gve gveVar3 = gve.LONG;
        kqe kqeVar3 = new kqe("INT64", 2, 2, 1, gveVar3);
        kqe kqeVar4 = new kqe("UINT64", 3, 3, 1, gveVar3);
        gve gveVar4 = gve.INT;
        kqe kqeVar5 = new kqe("INT32", 4, 4, 1, gveVar4);
        kqe kqeVar6 = new kqe("FIXED64", 5, 5, 1, gveVar3);
        kqe kqeVar7 = new kqe("FIXED32", 6, 6, 1, gveVar4);
        gve gveVar5 = gve.BOOLEAN;
        kqe kqeVar8 = new kqe("BOOL", 7, 7, 1, gveVar5);
        gve gveVar6 = gve.STRING;
        kqe kqeVar9 = new kqe("STRING", 8, 8, 1, gveVar6);
        gve gveVar7 = gve.MESSAGE;
        kqe kqeVar10 = new kqe("MESSAGE", 9, 9, 1, gveVar7);
        gve gveVar8 = gve.BYTE_STRING;
        kqe kqeVar11 = new kqe("BYTES", 10, 10, 1, gveVar8);
        kqe kqeVar12 = new kqe("UINT32", 11, 11, 1, gveVar4);
        gve gveVar9 = gve.ENUM;
        kqe kqeVar13 = new kqe("ENUM", 12, 12, 1, gveVar9);
        kqe kqeVar14 = new kqe("SFIXED32", 13, 13, 1, gveVar4);
        kqe kqeVar15 = new kqe("SFIXED64", 14, 14, 1, gveVar3);
        kqe kqeVar16 = new kqe("SINT32", 15, 15, 1, gveVar4);
        kqe kqeVar17 = new kqe("SINT64", 16, 16, 1, gveVar3);
        kqe kqeVar18 = new kqe("GROUP", 17, 17, 1, gveVar7);
        kqe kqeVar19 = new kqe("DOUBLE_LIST", 18, 18, 2, gveVar);
        kqe kqeVar20 = new kqe("FLOAT_LIST", 19, 19, 2, gveVar2);
        kqe kqeVar21 = new kqe("INT64_LIST", 20, 20, 2, gveVar3);
        kqe kqeVar22 = new kqe("UINT64_LIST", 21, 21, 2, gveVar3);
        kqe kqeVar23 = new kqe("INT32_LIST", 22, 22, 2, gveVar4);
        kqe kqeVar24 = new kqe("FIXED64_LIST", 23, 23, 2, gveVar3);
        kqe kqeVar25 = new kqe("FIXED32_LIST", 24, 24, 2, gveVar4);
        kqe kqeVar26 = new kqe("BOOL_LIST", 25, 25, 2, gveVar5);
        kqe kqeVar27 = new kqe("STRING_LIST", 26, 26, 2, gveVar6);
        kqe kqeVar28 = new kqe("MESSAGE_LIST", 27, 27, 2, gveVar7);
        kqe kqeVar29 = new kqe("BYTES_LIST", 28, 28, 2, gveVar8);
        kqe kqeVar30 = new kqe("UINT32_LIST", 29, 29, 2, gveVar4);
        kqe kqeVar31 = new kqe("ENUM_LIST", 30, 30, 2, gveVar9);
        kqe kqeVar32 = new kqe("SFIXED32_LIST", 31, 31, 2, gveVar4);
        kqe kqeVar33 = new kqe("SFIXED64_LIST", 32, 32, 2, gveVar3);
        kqe kqeVar34 = new kqe("SINT32_LIST", 33, 33, 2, gveVar4);
        kqe kqeVar35 = new kqe("SINT64_LIST", 34, 34, 2, gveVar3);
        kqe kqeVar36 = new kqe("DOUBLE_LIST_PACKED", 35, 35, 3, gveVar);
        b = kqeVar36;
        kqe kqeVar37 = new kqe("FLOAT_LIST_PACKED", 36, 36, 3, gveVar2);
        kqe kqeVar38 = new kqe("INT64_LIST_PACKED", 37, 37, 3, gveVar3);
        kqe kqeVar39 = new kqe("UINT64_LIST_PACKED", 38, 38, 3, gveVar3);
        kqe kqeVar40 = new kqe("INT32_LIST_PACKED", 39, 39, 3, gveVar4);
        kqe kqeVar41 = new kqe("FIXED64_LIST_PACKED", 40, 40, 3, gveVar3);
        kqe kqeVar42 = new kqe("FIXED32_LIST_PACKED", 41, 41, 3, gveVar4);
        kqe kqeVar43 = new kqe("BOOL_LIST_PACKED", 42, 42, 3, gveVar5);
        kqe kqeVar44 = new kqe("UINT32_LIST_PACKED", 43, 43, 3, gveVar4);
        kqe kqeVar45 = new kqe("ENUM_LIST_PACKED", 44, 44, 3, gveVar9);
        kqe kqeVar46 = new kqe("SFIXED32_LIST_PACKED", 45, 45, 3, gveVar4);
        kqe kqeVar47 = new kqe("SFIXED64_LIST_PACKED", 46, 46, 3, gveVar3);
        kqe kqeVar48 = new kqe("SINT32_LIST_PACKED", 47, 47, 3, gveVar4);
        kqe kqeVar49 = new kqe("SINT64_LIST_PACKED", 48, 48, 3, gveVar3);
        c = kqeVar49;
        e = new kqe[]{kqeVar, kqeVar2, kqeVar3, kqeVar4, kqeVar5, kqeVar6, kqeVar7, kqeVar8, kqeVar9, kqeVar10, kqeVar11, kqeVar12, kqeVar13, kqeVar14, kqeVar15, kqeVar16, kqeVar17, kqeVar18, kqeVar19, kqeVar20, kqeVar21, kqeVar22, kqeVar23, kqeVar24, kqeVar25, kqeVar26, kqeVar27, kqeVar28, kqeVar29, kqeVar30, kqeVar31, kqeVar32, kqeVar33, kqeVar34, kqeVar35, kqeVar36, kqeVar37, kqeVar38, kqeVar39, kqeVar40, kqeVar41, kqeVar42, kqeVar43, kqeVar44, kqeVar45, kqeVar46, kqeVar47, kqeVar48, kqeVar49, new kqe("GROUP_LIST", 49, 49, 2, gveVar7), new kqe("MAP", 50, 50, 4, gve.VOID)};
        kqe[] values = values();
        d = new kqe[values.length];
        for (kqe kqeVar50 : values) {
            d[kqeVar50.a] = kqeVar50;
        }
    }

    public kqe(String str, int i, int i2, int i3, gve gveVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = gveVar.a;
            }
        } else {
            Class cls2 = gveVar.a;
        }
        if (i3 == 1) {
            gve gveVar2 = gve.VOID;
            gveVar.ordinal();
        }
    }

    public static kqe[] values() {
        return (kqe[]) e.clone();
    }
}
