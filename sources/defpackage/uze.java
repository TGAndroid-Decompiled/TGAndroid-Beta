package defpackage;
public final class uze {
    public static final uze b;
    public static final uze c;
    public static final uze[] d;
    public static final uze[] e;
    public final byte a;
    uze EF0;

    static {
        l3f l3fVar = l3f.DOUBLE;
        uze uzeVar = new uze("DOUBLE", 0, 0, 1, l3fVar);
        l3f l3fVar2 = l3f.FLOAT;
        uze uzeVar2 = new uze("FLOAT", 1, 1, 1, l3fVar2);
        l3f l3fVar3 = l3f.LONG;
        uze uzeVar3 = new uze("INT64", 2, 2, 1, l3fVar3);
        uze uzeVar4 = new uze("UINT64", 3, 3, 1, l3fVar3);
        l3f l3fVar4 = l3f.INT;
        uze uzeVar5 = new uze("INT32", 4, 4, 1, l3fVar4);
        uze uzeVar6 = new uze("FIXED64", 5, 5, 1, l3fVar3);
        uze uzeVar7 = new uze("FIXED32", 6, 6, 1, l3fVar4);
        l3f l3fVar5 = l3f.BOOLEAN;
        uze uzeVar8 = new uze("BOOL", 7, 7, 1, l3fVar5);
        l3f l3fVar6 = l3f.STRING;
        uze uzeVar9 = new uze("STRING", 8, 8, 1, l3fVar6);
        l3f l3fVar7 = l3f.MESSAGE;
        uze uzeVar10 = new uze("MESSAGE", 9, 9, 1, l3fVar7);
        l3f l3fVar8 = l3f.BYTE_STRING;
        uze uzeVar11 = new uze("BYTES", 10, 10, 1, l3fVar8);
        uze uzeVar12 = new uze("UINT32", 11, 11, 1, l3fVar4);
        l3f l3fVar9 = l3f.ENUM;
        uze uzeVar13 = new uze("ENUM", 12, 12, 1, l3fVar9);
        uze uzeVar14 = new uze("SFIXED32", 13, 13, 1, l3fVar4);
        uze uzeVar15 = new uze("SFIXED64", 14, 14, 1, l3fVar3);
        uze uzeVar16 = new uze("SINT32", 15, 15, 1, l3fVar4);
        uze uzeVar17 = new uze("SINT64", 16, 16, 1, l3fVar3);
        uze uzeVar18 = new uze("GROUP", 17, 17, 1, l3fVar7);
        uze uzeVar19 = new uze("DOUBLE_LIST", 18, 18, 2, l3fVar);
        uze uzeVar20 = new uze("FLOAT_LIST", 19, 19, 2, l3fVar2);
        uze uzeVar21 = new uze("INT64_LIST", 20, 20, 2, l3fVar3);
        uze uzeVar22 = new uze("UINT64_LIST", 21, 21, 2, l3fVar3);
        uze uzeVar23 = new uze("INT32_LIST", 22, 22, 2, l3fVar4);
        uze uzeVar24 = new uze("FIXED64_LIST", 23, 23, 2, l3fVar3);
        uze uzeVar25 = new uze("FIXED32_LIST", 24, 24, 2, l3fVar4);
        uze uzeVar26 = new uze("BOOL_LIST", 25, 25, 2, l3fVar5);
        uze uzeVar27 = new uze("STRING_LIST", 26, 26, 2, l3fVar6);
        uze uzeVar28 = new uze("MESSAGE_LIST", 27, 27, 2, l3fVar7);
        uze uzeVar29 = new uze("BYTES_LIST", 28, 28, 2, l3fVar8);
        uze uzeVar30 = new uze("UINT32_LIST", 29, 29, 2, l3fVar4);
        uze uzeVar31 = new uze("ENUM_LIST", 30, 30, 2, l3fVar9);
        uze uzeVar32 = new uze("SFIXED32_LIST", 31, 31, 2, l3fVar4);
        uze uzeVar33 = new uze("SFIXED64_LIST", 32, 32, 2, l3fVar3);
        uze uzeVar34 = new uze("SINT32_LIST", 33, 33, 2, l3fVar4);
        uze uzeVar35 = new uze("SINT64_LIST", 34, 34, 2, l3fVar3);
        uze uzeVar36 = new uze("DOUBLE_LIST_PACKED", 35, 35, 3, l3fVar);
        b = uzeVar36;
        uze uzeVar37 = new uze("FLOAT_LIST_PACKED", 36, 36, 3, l3fVar2);
        uze uzeVar38 = new uze("INT64_LIST_PACKED", 37, 37, 3, l3fVar3);
        uze uzeVar39 = new uze("UINT64_LIST_PACKED", 38, 38, 3, l3fVar3);
        uze uzeVar40 = new uze("INT32_LIST_PACKED", 39, 39, 3, l3fVar4);
        uze uzeVar41 = new uze("FIXED64_LIST_PACKED", 40, 40, 3, l3fVar3);
        uze uzeVar42 = new uze("FIXED32_LIST_PACKED", 41, 41, 3, l3fVar4);
        uze uzeVar43 = new uze("BOOL_LIST_PACKED", 42, 42, 3, l3fVar5);
        uze uzeVar44 = new uze("UINT32_LIST_PACKED", 43, 43, 3, l3fVar4);
        uze uzeVar45 = new uze("ENUM_LIST_PACKED", 44, 44, 3, l3fVar9);
        uze uzeVar46 = new uze("SFIXED32_LIST_PACKED", 45, 45, 3, l3fVar4);
        uze uzeVar47 = new uze("SFIXED64_LIST_PACKED", 46, 46, 3, l3fVar3);
        uze uzeVar48 = new uze("SINT32_LIST_PACKED", 47, 47, 3, l3fVar4);
        uze uzeVar49 = new uze("SINT64_LIST_PACKED", 48, 48, 3, l3fVar3);
        c = uzeVar49;
        e = new uze[]{uzeVar, uzeVar2, uzeVar3, uzeVar4, uzeVar5, uzeVar6, uzeVar7, uzeVar8, uzeVar9, uzeVar10, uzeVar11, uzeVar12, uzeVar13, uzeVar14, uzeVar15, uzeVar16, uzeVar17, uzeVar18, uzeVar19, uzeVar20, uzeVar21, uzeVar22, uzeVar23, uzeVar24, uzeVar25, uzeVar26, uzeVar27, uzeVar28, uzeVar29, uzeVar30, uzeVar31, uzeVar32, uzeVar33, uzeVar34, uzeVar35, uzeVar36, uzeVar37, uzeVar38, uzeVar39, uzeVar40, uzeVar41, uzeVar42, uzeVar43, uzeVar44, uzeVar45, uzeVar46, uzeVar47, uzeVar48, uzeVar49, new uze("GROUP_LIST", 49, 49, 2, l3fVar7), new uze("MAP", 50, 50, 4, l3f.VOID)};
        uze[] values = values();
        d = new uze[values.length];
        for (uze uzeVar50 : values) {
            d[uzeVar50.a] = uzeVar50;
        }
    }

    public uze(String str, int i, int i2, int i3, l3f l3fVar) {
        this.a = i2;
        int i4 = e0f.a[js8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = l3fVar.a;
            }
        } else {
            Class cls2 = l3fVar.a;
        }
        if (i3 == 1) {
            int i5 = e0f.b[l3fVar.ordinal()];
        }
    }

    public static uze[] values() {
        return (uze[]) e.clone();
    }
}
