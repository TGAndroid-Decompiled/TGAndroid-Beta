package defpackage;
public final class k8e {
    public static final k8e b;
    public static final k8e c;
    public static final k8e[] d;
    public static final k8e[] e;
    public final byte a;
    k8e EF0;

    static {
        gde gdeVar = gde.DOUBLE;
        k8e k8eVar = new k8e("DOUBLE", 0, 0, 1, gdeVar);
        gde gdeVar2 = gde.FLOAT;
        k8e k8eVar2 = new k8e("FLOAT", 1, 1, 1, gdeVar2);
        gde gdeVar3 = gde.LONG;
        k8e k8eVar3 = new k8e("INT64", 2, 2, 1, gdeVar3);
        k8e k8eVar4 = new k8e("UINT64", 3, 3, 1, gdeVar3);
        gde gdeVar4 = gde.INT;
        k8e k8eVar5 = new k8e("INT32", 4, 4, 1, gdeVar4);
        k8e k8eVar6 = new k8e("FIXED64", 5, 5, 1, gdeVar3);
        k8e k8eVar7 = new k8e("FIXED32", 6, 6, 1, gdeVar4);
        gde gdeVar5 = gde.BOOLEAN;
        k8e k8eVar8 = new k8e("BOOL", 7, 7, 1, gdeVar5);
        gde gdeVar6 = gde.STRING;
        k8e k8eVar9 = new k8e("STRING", 8, 8, 1, gdeVar6);
        gde gdeVar7 = gde.MESSAGE;
        k8e k8eVar10 = new k8e("MESSAGE", 9, 9, 1, gdeVar7);
        gde gdeVar8 = gde.BYTE_STRING;
        k8e k8eVar11 = new k8e("BYTES", 10, 10, 1, gdeVar8);
        k8e k8eVar12 = new k8e("UINT32", 11, 11, 1, gdeVar4);
        gde gdeVar9 = gde.ENUM;
        k8e k8eVar13 = new k8e("ENUM", 12, 12, 1, gdeVar9);
        k8e k8eVar14 = new k8e("SFIXED32", 13, 13, 1, gdeVar4);
        k8e k8eVar15 = new k8e("SFIXED64", 14, 14, 1, gdeVar3);
        k8e k8eVar16 = new k8e("SINT32", 15, 15, 1, gdeVar4);
        k8e k8eVar17 = new k8e("SINT64", 16, 16, 1, gdeVar3);
        k8e k8eVar18 = new k8e("GROUP", 17, 17, 1, gdeVar7);
        k8e k8eVar19 = new k8e("DOUBLE_LIST", 18, 18, 2, gdeVar);
        k8e k8eVar20 = new k8e("FLOAT_LIST", 19, 19, 2, gdeVar2);
        k8e k8eVar21 = new k8e("INT64_LIST", 20, 20, 2, gdeVar3);
        k8e k8eVar22 = new k8e("UINT64_LIST", 21, 21, 2, gdeVar3);
        k8e k8eVar23 = new k8e("INT32_LIST", 22, 22, 2, gdeVar4);
        k8e k8eVar24 = new k8e("FIXED64_LIST", 23, 23, 2, gdeVar3);
        k8e k8eVar25 = new k8e("FIXED32_LIST", 24, 24, 2, gdeVar4);
        k8e k8eVar26 = new k8e("BOOL_LIST", 25, 25, 2, gdeVar5);
        k8e k8eVar27 = new k8e("STRING_LIST", 26, 26, 2, gdeVar6);
        k8e k8eVar28 = new k8e("MESSAGE_LIST", 27, 27, 2, gdeVar7);
        k8e k8eVar29 = new k8e("BYTES_LIST", 28, 28, 2, gdeVar8);
        k8e k8eVar30 = new k8e("UINT32_LIST", 29, 29, 2, gdeVar4);
        k8e k8eVar31 = new k8e("ENUM_LIST", 30, 30, 2, gdeVar9);
        k8e k8eVar32 = new k8e("SFIXED32_LIST", 31, 31, 2, gdeVar4);
        k8e k8eVar33 = new k8e("SFIXED64_LIST", 32, 32, 2, gdeVar3);
        k8e k8eVar34 = new k8e("SINT32_LIST", 33, 33, 2, gdeVar4);
        k8e k8eVar35 = new k8e("SINT64_LIST", 34, 34, 2, gdeVar3);
        k8e k8eVar36 = new k8e("DOUBLE_LIST_PACKED", 35, 35, 3, gdeVar);
        b = k8eVar36;
        k8e k8eVar37 = new k8e("FLOAT_LIST_PACKED", 36, 36, 3, gdeVar2);
        k8e k8eVar38 = new k8e("INT64_LIST_PACKED", 37, 37, 3, gdeVar3);
        k8e k8eVar39 = new k8e("UINT64_LIST_PACKED", 38, 38, 3, gdeVar3);
        k8e k8eVar40 = new k8e("INT32_LIST_PACKED", 39, 39, 3, gdeVar4);
        k8e k8eVar41 = new k8e("FIXED64_LIST_PACKED", 40, 40, 3, gdeVar3);
        k8e k8eVar42 = new k8e("FIXED32_LIST_PACKED", 41, 41, 3, gdeVar4);
        k8e k8eVar43 = new k8e("BOOL_LIST_PACKED", 42, 42, 3, gdeVar5);
        k8e k8eVar44 = new k8e("UINT32_LIST_PACKED", 43, 43, 3, gdeVar4);
        k8e k8eVar45 = new k8e("ENUM_LIST_PACKED", 44, 44, 3, gdeVar9);
        k8e k8eVar46 = new k8e("SFIXED32_LIST_PACKED", 45, 45, 3, gdeVar4);
        k8e k8eVar47 = new k8e("SFIXED64_LIST_PACKED", 46, 46, 3, gdeVar3);
        k8e k8eVar48 = new k8e("SINT32_LIST_PACKED", 47, 47, 3, gdeVar4);
        k8e k8eVar49 = new k8e("SINT64_LIST_PACKED", 48, 48, 3, gdeVar3);
        c = k8eVar49;
        e = new k8e[]{k8eVar, k8eVar2, k8eVar3, k8eVar4, k8eVar5, k8eVar6, k8eVar7, k8eVar8, k8eVar9, k8eVar10, k8eVar11, k8eVar12, k8eVar13, k8eVar14, k8eVar15, k8eVar16, k8eVar17, k8eVar18, k8eVar19, k8eVar20, k8eVar21, k8eVar22, k8eVar23, k8eVar24, k8eVar25, k8eVar26, k8eVar27, k8eVar28, k8eVar29, k8eVar30, k8eVar31, k8eVar32, k8eVar33, k8eVar34, k8eVar35, k8eVar36, k8eVar37, k8eVar38, k8eVar39, k8eVar40, k8eVar41, k8eVar42, k8eVar43, k8eVar44, k8eVar45, k8eVar46, k8eVar47, k8eVar48, k8eVar49, new k8e("GROUP_LIST", 49, 49, 2, gdeVar7), new k8e("MAP", 50, 50, 4, gde.VOID)};
        k8e[] values = values();
        d = new k8e[values.length];
        for (k8e k8eVar50 : values) {
            d[k8eVar50.a] = k8eVar50;
        }
    }

    public k8e(String str, int i, int i2, int i3, gde gdeVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = gdeVar.a;
            }
        } else {
            Class cls2 = gdeVar.a;
        }
        if (i3 == 1) {
            gde gdeVar2 = gde.VOID;
            gdeVar.ordinal();
        }
    }

    public static k8e[] values() {
        return (k8e[]) e.clone();
    }
}
