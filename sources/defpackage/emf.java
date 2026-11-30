package defpackage;
public final class emf {
    public static final emf b;
    public static final emf c;
    public static final emf[] d;
    public static final emf[] e;
    public final byte a;
    emf EF0;

    static {
        zmf zmfVar = zmf.DOUBLE;
        emf emfVar = new emf("DOUBLE", 0, 0, 1, zmfVar);
        zmf zmfVar2 = zmf.FLOAT;
        emf emfVar2 = new emf("FLOAT", 1, 1, 1, zmfVar2);
        zmf zmfVar3 = zmf.LONG;
        emf emfVar3 = new emf("INT64", 2, 2, 1, zmfVar3);
        emf emfVar4 = new emf("UINT64", 3, 3, 1, zmfVar3);
        zmf zmfVar4 = zmf.INT;
        emf emfVar5 = new emf("INT32", 4, 4, 1, zmfVar4);
        emf emfVar6 = new emf("FIXED64", 5, 5, 1, zmfVar3);
        emf emfVar7 = new emf("FIXED32", 6, 6, 1, zmfVar4);
        zmf zmfVar5 = zmf.BOOLEAN;
        emf emfVar8 = new emf("BOOL", 7, 7, 1, zmfVar5);
        zmf zmfVar6 = zmf.STRING;
        emf emfVar9 = new emf("STRING", 8, 8, 1, zmfVar6);
        zmf zmfVar7 = zmf.MESSAGE;
        emf emfVar10 = new emf("MESSAGE", 9, 9, 1, zmfVar7);
        zmf zmfVar8 = zmf.BYTE_STRING;
        emf emfVar11 = new emf("BYTES", 10, 10, 1, zmfVar8);
        emf emfVar12 = new emf("UINT32", 11, 11, 1, zmfVar4);
        zmf zmfVar9 = zmf.ENUM;
        emf emfVar13 = new emf("ENUM", 12, 12, 1, zmfVar9);
        emf emfVar14 = new emf("SFIXED32", 13, 13, 1, zmfVar4);
        emf emfVar15 = new emf("SFIXED64", 14, 14, 1, zmfVar3);
        emf emfVar16 = new emf("SINT32", 15, 15, 1, zmfVar4);
        emf emfVar17 = new emf("SINT64", 16, 16, 1, zmfVar3);
        emf emfVar18 = new emf("GROUP", 17, 17, 1, zmfVar7);
        emf emfVar19 = new emf("DOUBLE_LIST", 18, 18, 2, zmfVar);
        emf emfVar20 = new emf("FLOAT_LIST", 19, 19, 2, zmfVar2);
        emf emfVar21 = new emf("INT64_LIST", 20, 20, 2, zmfVar3);
        emf emfVar22 = new emf("UINT64_LIST", 21, 21, 2, zmfVar3);
        emf emfVar23 = new emf("INT32_LIST", 22, 22, 2, zmfVar4);
        emf emfVar24 = new emf("FIXED64_LIST", 23, 23, 2, zmfVar3);
        emf emfVar25 = new emf("FIXED32_LIST", 24, 24, 2, zmfVar4);
        emf emfVar26 = new emf("BOOL_LIST", 25, 25, 2, zmfVar5);
        emf emfVar27 = new emf("STRING_LIST", 26, 26, 2, zmfVar6);
        emf emfVar28 = new emf("MESSAGE_LIST", 27, 27, 2, zmfVar7);
        emf emfVar29 = new emf("BYTES_LIST", 28, 28, 2, zmfVar8);
        emf emfVar30 = new emf("UINT32_LIST", 29, 29, 2, zmfVar4);
        emf emfVar31 = new emf("ENUM_LIST", 30, 30, 2, zmfVar9);
        emf emfVar32 = new emf("SFIXED32_LIST", 31, 31, 2, zmfVar4);
        emf emfVar33 = new emf("SFIXED64_LIST", 32, 32, 2, zmfVar3);
        emf emfVar34 = new emf("SINT32_LIST", 33, 33, 2, zmfVar4);
        emf emfVar35 = new emf("SINT64_LIST", 34, 34, 2, zmfVar3);
        emf emfVar36 = new emf("DOUBLE_LIST_PACKED", 35, 35, 3, zmfVar);
        b = emfVar36;
        emf emfVar37 = new emf("FLOAT_LIST_PACKED", 36, 36, 3, zmfVar2);
        emf emfVar38 = new emf("INT64_LIST_PACKED", 37, 37, 3, zmfVar3);
        emf emfVar39 = new emf("UINT64_LIST_PACKED", 38, 38, 3, zmfVar3);
        emf emfVar40 = new emf("INT32_LIST_PACKED", 39, 39, 3, zmfVar4);
        emf emfVar41 = new emf("FIXED64_LIST_PACKED", 40, 40, 3, zmfVar3);
        emf emfVar42 = new emf("FIXED32_LIST_PACKED", 41, 41, 3, zmfVar4);
        emf emfVar43 = new emf("BOOL_LIST_PACKED", 42, 42, 3, zmfVar5);
        emf emfVar44 = new emf("UINT32_LIST_PACKED", 43, 43, 3, zmfVar4);
        emf emfVar45 = new emf("ENUM_LIST_PACKED", 44, 44, 3, zmfVar9);
        emf emfVar46 = new emf("SFIXED32_LIST_PACKED", 45, 45, 3, zmfVar4);
        emf emfVar47 = new emf("SFIXED64_LIST_PACKED", 46, 46, 3, zmfVar3);
        emf emfVar48 = new emf("SINT32_LIST_PACKED", 47, 47, 3, zmfVar4);
        emf emfVar49 = new emf("SINT64_LIST_PACKED", 48, 48, 3, zmfVar3);
        c = emfVar49;
        e = new emf[]{emfVar, emfVar2, emfVar3, emfVar4, emfVar5, emfVar6, emfVar7, emfVar8, emfVar9, emfVar10, emfVar11, emfVar12, emfVar13, emfVar14, emfVar15, emfVar16, emfVar17, emfVar18, emfVar19, emfVar20, emfVar21, emfVar22, emfVar23, emfVar24, emfVar25, emfVar26, emfVar27, emfVar28, emfVar29, emfVar30, emfVar31, emfVar32, emfVar33, emfVar34, emfVar35, emfVar36, emfVar37, emfVar38, emfVar39, emfVar40, emfVar41, emfVar42, emfVar43, emfVar44, emfVar45, emfVar46, emfVar47, emfVar48, emfVar49, new emf("GROUP_LIST", 49, 49, 2, zmfVar7), new emf("MAP", 50, 50, 4, zmf.VOID)};
        emf[] values = values();
        d = new emf[values.length];
        for (emf emfVar50 : values) {
            d[emfVar50.a] = emfVar50;
        }
    }

    public emf(String str, int i, int i2, int i3, zmf zmfVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = zmfVar.a;
            }
        } else {
            Class cls2 = zmfVar.a;
        }
        if (i3 == 1) {
            zmf zmfVar2 = zmf.VOID;
            zmfVar.ordinal();
        }
    }

    public static emf[] values() {
        return (emf[]) e.clone();
    }
}
