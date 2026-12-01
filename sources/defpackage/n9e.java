package defpackage;
public final class n9e {
    public static final n9e b;
    public static final n9e c;
    public static final n9e[] d;
    public static final n9e[] e;
    public final byte a;
    n9e EF0;

    static {
        jee jeeVar = jee.DOUBLE;
        n9e n9eVar = new n9e("DOUBLE", 0, 0, 1, jeeVar);
        jee jeeVar2 = jee.FLOAT;
        n9e n9eVar2 = new n9e("FLOAT", 1, 1, 1, jeeVar2);
        jee jeeVar3 = jee.LONG;
        n9e n9eVar3 = new n9e("INT64", 2, 2, 1, jeeVar3);
        n9e n9eVar4 = new n9e("UINT64", 3, 3, 1, jeeVar3);
        jee jeeVar4 = jee.INT;
        n9e n9eVar5 = new n9e("INT32", 4, 4, 1, jeeVar4);
        n9e n9eVar6 = new n9e("FIXED64", 5, 5, 1, jeeVar3);
        n9e n9eVar7 = new n9e("FIXED32", 6, 6, 1, jeeVar4);
        jee jeeVar5 = jee.BOOLEAN;
        n9e n9eVar8 = new n9e("BOOL", 7, 7, 1, jeeVar5);
        jee jeeVar6 = jee.STRING;
        n9e n9eVar9 = new n9e("STRING", 8, 8, 1, jeeVar6);
        jee jeeVar7 = jee.MESSAGE;
        n9e n9eVar10 = new n9e("MESSAGE", 9, 9, 1, jeeVar7);
        jee jeeVar8 = jee.BYTE_STRING;
        n9e n9eVar11 = new n9e("BYTES", 10, 10, 1, jeeVar8);
        n9e n9eVar12 = new n9e("UINT32", 11, 11, 1, jeeVar4);
        jee jeeVar9 = jee.ENUM;
        n9e n9eVar13 = new n9e("ENUM", 12, 12, 1, jeeVar9);
        n9e n9eVar14 = new n9e("SFIXED32", 13, 13, 1, jeeVar4);
        n9e n9eVar15 = new n9e("SFIXED64", 14, 14, 1, jeeVar3);
        n9e n9eVar16 = new n9e("SINT32", 15, 15, 1, jeeVar4);
        n9e n9eVar17 = new n9e("SINT64", 16, 16, 1, jeeVar3);
        n9e n9eVar18 = new n9e("GROUP", 17, 17, 1, jeeVar7);
        n9e n9eVar19 = new n9e("DOUBLE_LIST", 18, 18, 2, jeeVar);
        n9e n9eVar20 = new n9e("FLOAT_LIST", 19, 19, 2, jeeVar2);
        n9e n9eVar21 = new n9e("INT64_LIST", 20, 20, 2, jeeVar3);
        n9e n9eVar22 = new n9e("UINT64_LIST", 21, 21, 2, jeeVar3);
        n9e n9eVar23 = new n9e("INT32_LIST", 22, 22, 2, jeeVar4);
        n9e n9eVar24 = new n9e("FIXED64_LIST", 23, 23, 2, jeeVar3);
        n9e n9eVar25 = new n9e("FIXED32_LIST", 24, 24, 2, jeeVar4);
        n9e n9eVar26 = new n9e("BOOL_LIST", 25, 25, 2, jeeVar5);
        n9e n9eVar27 = new n9e("STRING_LIST", 26, 26, 2, jeeVar6);
        n9e n9eVar28 = new n9e("MESSAGE_LIST", 27, 27, 2, jeeVar7);
        n9e n9eVar29 = new n9e("BYTES_LIST", 28, 28, 2, jeeVar8);
        n9e n9eVar30 = new n9e("UINT32_LIST", 29, 29, 2, jeeVar4);
        n9e n9eVar31 = new n9e("ENUM_LIST", 30, 30, 2, jeeVar9);
        n9e n9eVar32 = new n9e("SFIXED32_LIST", 31, 31, 2, jeeVar4);
        n9e n9eVar33 = new n9e("SFIXED64_LIST", 32, 32, 2, jeeVar3);
        n9e n9eVar34 = new n9e("SINT32_LIST", 33, 33, 2, jeeVar4);
        n9e n9eVar35 = new n9e("SINT64_LIST", 34, 34, 2, jeeVar3);
        n9e n9eVar36 = new n9e("DOUBLE_LIST_PACKED", 35, 35, 3, jeeVar);
        b = n9eVar36;
        n9e n9eVar37 = new n9e("FLOAT_LIST_PACKED", 36, 36, 3, jeeVar2);
        n9e n9eVar38 = new n9e("INT64_LIST_PACKED", 37, 37, 3, jeeVar3);
        n9e n9eVar39 = new n9e("UINT64_LIST_PACKED", 38, 38, 3, jeeVar3);
        n9e n9eVar40 = new n9e("INT32_LIST_PACKED", 39, 39, 3, jeeVar4);
        n9e n9eVar41 = new n9e("FIXED64_LIST_PACKED", 40, 40, 3, jeeVar3);
        n9e n9eVar42 = new n9e("FIXED32_LIST_PACKED", 41, 41, 3, jeeVar4);
        n9e n9eVar43 = new n9e("BOOL_LIST_PACKED", 42, 42, 3, jeeVar5);
        n9e n9eVar44 = new n9e("UINT32_LIST_PACKED", 43, 43, 3, jeeVar4);
        n9e n9eVar45 = new n9e("ENUM_LIST_PACKED", 44, 44, 3, jeeVar9);
        n9e n9eVar46 = new n9e("SFIXED32_LIST_PACKED", 45, 45, 3, jeeVar4);
        n9e n9eVar47 = new n9e("SFIXED64_LIST_PACKED", 46, 46, 3, jeeVar3);
        n9e n9eVar48 = new n9e("SINT32_LIST_PACKED", 47, 47, 3, jeeVar4);
        n9e n9eVar49 = new n9e("SINT64_LIST_PACKED", 48, 48, 3, jeeVar3);
        c = n9eVar49;
        e = new n9e[]{n9eVar, n9eVar2, n9eVar3, n9eVar4, n9eVar5, n9eVar6, n9eVar7, n9eVar8, n9eVar9, n9eVar10, n9eVar11, n9eVar12, n9eVar13, n9eVar14, n9eVar15, n9eVar16, n9eVar17, n9eVar18, n9eVar19, n9eVar20, n9eVar21, n9eVar22, n9eVar23, n9eVar24, n9eVar25, n9eVar26, n9eVar27, n9eVar28, n9eVar29, n9eVar30, n9eVar31, n9eVar32, n9eVar33, n9eVar34, n9eVar35, n9eVar36, n9eVar37, n9eVar38, n9eVar39, n9eVar40, n9eVar41, n9eVar42, n9eVar43, n9eVar44, n9eVar45, n9eVar46, n9eVar47, n9eVar48, n9eVar49, new n9e("GROUP_LIST", 49, 49, 2, jeeVar7), new n9e("MAP", 50, 50, 4, jee.VOID)};
        n9e[] values = values();
        d = new n9e[values.length];
        for (n9e n9eVar50 : values) {
            d[n9eVar50.a] = n9eVar50;
        }
    }

    public n9e(String str, int i, int i2, int i3, jee jeeVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = jeeVar.a;
            }
        } else {
            Class cls2 = jeeVar.a;
        }
        if (i3 == 1) {
            jee jeeVar2 = jee.VOID;
            jeeVar.ordinal();
        }
    }

    public static n9e[] values() {
        return (n9e[]) e.clone();
    }
}
