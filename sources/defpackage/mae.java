package defpackage;
public final class mae {
    public static final mae b;
    public static final mae c;
    public static final mae[] d;
    public static final mae[] e;
    public final byte a;
    mae EF0;

    static {
        ife ifeVar = ife.DOUBLE;
        mae maeVar = new mae("DOUBLE", 0, 0, 1, ifeVar);
        ife ifeVar2 = ife.FLOAT;
        mae maeVar2 = new mae("FLOAT", 1, 1, 1, ifeVar2);
        ife ifeVar3 = ife.LONG;
        mae maeVar3 = new mae("INT64", 2, 2, 1, ifeVar3);
        mae maeVar4 = new mae("UINT64", 3, 3, 1, ifeVar3);
        ife ifeVar4 = ife.INT;
        mae maeVar5 = new mae("INT32", 4, 4, 1, ifeVar4);
        mae maeVar6 = new mae("FIXED64", 5, 5, 1, ifeVar3);
        mae maeVar7 = new mae("FIXED32", 6, 6, 1, ifeVar4);
        ife ifeVar5 = ife.BOOLEAN;
        mae maeVar8 = new mae("BOOL", 7, 7, 1, ifeVar5);
        ife ifeVar6 = ife.STRING;
        mae maeVar9 = new mae("STRING", 8, 8, 1, ifeVar6);
        ife ifeVar7 = ife.MESSAGE;
        mae maeVar10 = new mae("MESSAGE", 9, 9, 1, ifeVar7);
        ife ifeVar8 = ife.BYTE_STRING;
        mae maeVar11 = new mae("BYTES", 10, 10, 1, ifeVar8);
        mae maeVar12 = new mae("UINT32", 11, 11, 1, ifeVar4);
        ife ifeVar9 = ife.ENUM;
        mae maeVar13 = new mae("ENUM", 12, 12, 1, ifeVar9);
        mae maeVar14 = new mae("SFIXED32", 13, 13, 1, ifeVar4);
        mae maeVar15 = new mae("SFIXED64", 14, 14, 1, ifeVar3);
        mae maeVar16 = new mae("SINT32", 15, 15, 1, ifeVar4);
        mae maeVar17 = new mae("SINT64", 16, 16, 1, ifeVar3);
        mae maeVar18 = new mae("GROUP", 17, 17, 1, ifeVar7);
        mae maeVar19 = new mae("DOUBLE_LIST", 18, 18, 2, ifeVar);
        mae maeVar20 = new mae("FLOAT_LIST", 19, 19, 2, ifeVar2);
        mae maeVar21 = new mae("INT64_LIST", 20, 20, 2, ifeVar3);
        mae maeVar22 = new mae("UINT64_LIST", 21, 21, 2, ifeVar3);
        mae maeVar23 = new mae("INT32_LIST", 22, 22, 2, ifeVar4);
        mae maeVar24 = new mae("FIXED64_LIST", 23, 23, 2, ifeVar3);
        mae maeVar25 = new mae("FIXED32_LIST", 24, 24, 2, ifeVar4);
        mae maeVar26 = new mae("BOOL_LIST", 25, 25, 2, ifeVar5);
        mae maeVar27 = new mae("STRING_LIST", 26, 26, 2, ifeVar6);
        mae maeVar28 = new mae("MESSAGE_LIST", 27, 27, 2, ifeVar7);
        mae maeVar29 = new mae("BYTES_LIST", 28, 28, 2, ifeVar8);
        mae maeVar30 = new mae("UINT32_LIST", 29, 29, 2, ifeVar4);
        mae maeVar31 = new mae("ENUM_LIST", 30, 30, 2, ifeVar9);
        mae maeVar32 = new mae("SFIXED32_LIST", 31, 31, 2, ifeVar4);
        mae maeVar33 = new mae("SFIXED64_LIST", 32, 32, 2, ifeVar3);
        mae maeVar34 = new mae("SINT32_LIST", 33, 33, 2, ifeVar4);
        mae maeVar35 = new mae("SINT64_LIST", 34, 34, 2, ifeVar3);
        mae maeVar36 = new mae("DOUBLE_LIST_PACKED", 35, 35, 3, ifeVar);
        b = maeVar36;
        mae maeVar37 = new mae("FLOAT_LIST_PACKED", 36, 36, 3, ifeVar2);
        mae maeVar38 = new mae("INT64_LIST_PACKED", 37, 37, 3, ifeVar3);
        mae maeVar39 = new mae("UINT64_LIST_PACKED", 38, 38, 3, ifeVar3);
        mae maeVar40 = new mae("INT32_LIST_PACKED", 39, 39, 3, ifeVar4);
        mae maeVar41 = new mae("FIXED64_LIST_PACKED", 40, 40, 3, ifeVar3);
        mae maeVar42 = new mae("FIXED32_LIST_PACKED", 41, 41, 3, ifeVar4);
        mae maeVar43 = new mae("BOOL_LIST_PACKED", 42, 42, 3, ifeVar5);
        mae maeVar44 = new mae("UINT32_LIST_PACKED", 43, 43, 3, ifeVar4);
        mae maeVar45 = new mae("ENUM_LIST_PACKED", 44, 44, 3, ifeVar9);
        mae maeVar46 = new mae("SFIXED32_LIST_PACKED", 45, 45, 3, ifeVar4);
        mae maeVar47 = new mae("SFIXED64_LIST_PACKED", 46, 46, 3, ifeVar3);
        mae maeVar48 = new mae("SINT32_LIST_PACKED", 47, 47, 3, ifeVar4);
        mae maeVar49 = new mae("SINT64_LIST_PACKED", 48, 48, 3, ifeVar3);
        c = maeVar49;
        e = new mae[]{maeVar, maeVar2, maeVar3, maeVar4, maeVar5, maeVar6, maeVar7, maeVar8, maeVar9, maeVar10, maeVar11, maeVar12, maeVar13, maeVar14, maeVar15, maeVar16, maeVar17, maeVar18, maeVar19, maeVar20, maeVar21, maeVar22, maeVar23, maeVar24, maeVar25, maeVar26, maeVar27, maeVar28, maeVar29, maeVar30, maeVar31, maeVar32, maeVar33, maeVar34, maeVar35, maeVar36, maeVar37, maeVar38, maeVar39, maeVar40, maeVar41, maeVar42, maeVar43, maeVar44, maeVar45, maeVar46, maeVar47, maeVar48, maeVar49, new mae("GROUP_LIST", 49, 49, 2, ifeVar7), new mae("MAP", 50, 50, 4, ife.VOID)};
        mae[] values = values();
        d = new mae[values.length];
        for (mae maeVar50 : values) {
            d[maeVar50.a] = maeVar50;
        }
    }

    public mae(String str, int i, int i2, int i3, ife ifeVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = ifeVar.a;
            }
        } else {
            Class cls2 = ifeVar.a;
        }
        if (i3 == 1) {
            ife ifeVar2 = ife.VOID;
            ifeVar.ordinal();
        }
    }

    public static mae[] values() {
        return (mae[]) e.clone();
    }
}
