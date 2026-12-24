package defpackage;
public final class b5f {
    public static final b5f b;
    public static final b5f c;
    public static final b5f[] d;
    public static final b5f[] e;
    public final byte a;
    b5f EF0;

    static {
        s8f s8fVar = s8f.DOUBLE;
        b5f b5fVar = new b5f("DOUBLE", 0, 0, 1, s8fVar);
        s8f s8fVar2 = s8f.FLOAT;
        b5f b5fVar2 = new b5f("FLOAT", 1, 1, 1, s8fVar2);
        s8f s8fVar3 = s8f.LONG;
        b5f b5fVar3 = new b5f("INT64", 2, 2, 1, s8fVar3);
        b5f b5fVar4 = new b5f("UINT64", 3, 3, 1, s8fVar3);
        s8f s8fVar4 = s8f.INT;
        b5f b5fVar5 = new b5f("INT32", 4, 4, 1, s8fVar4);
        b5f b5fVar6 = new b5f("FIXED64", 5, 5, 1, s8fVar3);
        b5f b5fVar7 = new b5f("FIXED32", 6, 6, 1, s8fVar4);
        s8f s8fVar5 = s8f.BOOLEAN;
        b5f b5fVar8 = new b5f("BOOL", 7, 7, 1, s8fVar5);
        s8f s8fVar6 = s8f.STRING;
        b5f b5fVar9 = new b5f("STRING", 8, 8, 1, s8fVar6);
        s8f s8fVar7 = s8f.MESSAGE;
        b5f b5fVar10 = new b5f("MESSAGE", 9, 9, 1, s8fVar7);
        s8f s8fVar8 = s8f.BYTE_STRING;
        b5f b5fVar11 = new b5f("BYTES", 10, 10, 1, s8fVar8);
        b5f b5fVar12 = new b5f("UINT32", 11, 11, 1, s8fVar4);
        s8f s8fVar9 = s8f.ENUM;
        b5f b5fVar13 = new b5f("ENUM", 12, 12, 1, s8fVar9);
        b5f b5fVar14 = new b5f("SFIXED32", 13, 13, 1, s8fVar4);
        b5f b5fVar15 = new b5f("SFIXED64", 14, 14, 1, s8fVar3);
        b5f b5fVar16 = new b5f("SINT32", 15, 15, 1, s8fVar4);
        b5f b5fVar17 = new b5f("SINT64", 16, 16, 1, s8fVar3);
        b5f b5fVar18 = new b5f("GROUP", 17, 17, 1, s8fVar7);
        b5f b5fVar19 = new b5f("DOUBLE_LIST", 18, 18, 2, s8fVar);
        b5f b5fVar20 = new b5f("FLOAT_LIST", 19, 19, 2, s8fVar2);
        b5f b5fVar21 = new b5f("INT64_LIST", 20, 20, 2, s8fVar3);
        b5f b5fVar22 = new b5f("UINT64_LIST", 21, 21, 2, s8fVar3);
        b5f b5fVar23 = new b5f("INT32_LIST", 22, 22, 2, s8fVar4);
        b5f b5fVar24 = new b5f("FIXED64_LIST", 23, 23, 2, s8fVar3);
        b5f b5fVar25 = new b5f("FIXED32_LIST", 24, 24, 2, s8fVar4);
        b5f b5fVar26 = new b5f("BOOL_LIST", 25, 25, 2, s8fVar5);
        b5f b5fVar27 = new b5f("STRING_LIST", 26, 26, 2, s8fVar6);
        b5f b5fVar28 = new b5f("MESSAGE_LIST", 27, 27, 2, s8fVar7);
        b5f b5fVar29 = new b5f("BYTES_LIST", 28, 28, 2, s8fVar8);
        b5f b5fVar30 = new b5f("UINT32_LIST", 29, 29, 2, s8fVar4);
        b5f b5fVar31 = new b5f("ENUM_LIST", 30, 30, 2, s8fVar9);
        b5f b5fVar32 = new b5f("SFIXED32_LIST", 31, 31, 2, s8fVar4);
        b5f b5fVar33 = new b5f("SFIXED64_LIST", 32, 32, 2, s8fVar3);
        b5f b5fVar34 = new b5f("SINT32_LIST", 33, 33, 2, s8fVar4);
        b5f b5fVar35 = new b5f("SINT64_LIST", 34, 34, 2, s8fVar3);
        b5f b5fVar36 = new b5f("DOUBLE_LIST_PACKED", 35, 35, 3, s8fVar);
        b = b5fVar36;
        b5f b5fVar37 = new b5f("FLOAT_LIST_PACKED", 36, 36, 3, s8fVar2);
        b5f b5fVar38 = new b5f("INT64_LIST_PACKED", 37, 37, 3, s8fVar3);
        b5f b5fVar39 = new b5f("UINT64_LIST_PACKED", 38, 38, 3, s8fVar3);
        b5f b5fVar40 = new b5f("INT32_LIST_PACKED", 39, 39, 3, s8fVar4);
        b5f b5fVar41 = new b5f("FIXED64_LIST_PACKED", 40, 40, 3, s8fVar3);
        b5f b5fVar42 = new b5f("FIXED32_LIST_PACKED", 41, 41, 3, s8fVar4);
        b5f b5fVar43 = new b5f("BOOL_LIST_PACKED", 42, 42, 3, s8fVar5);
        b5f b5fVar44 = new b5f("UINT32_LIST_PACKED", 43, 43, 3, s8fVar4);
        b5f b5fVar45 = new b5f("ENUM_LIST_PACKED", 44, 44, 3, s8fVar9);
        b5f b5fVar46 = new b5f("SFIXED32_LIST_PACKED", 45, 45, 3, s8fVar4);
        b5f b5fVar47 = new b5f("SFIXED64_LIST_PACKED", 46, 46, 3, s8fVar3);
        b5f b5fVar48 = new b5f("SINT32_LIST_PACKED", 47, 47, 3, s8fVar4);
        b5f b5fVar49 = new b5f("SINT64_LIST_PACKED", 48, 48, 3, s8fVar3);
        c = b5fVar49;
        e = new b5f[]{b5fVar, b5fVar2, b5fVar3, b5fVar4, b5fVar5, b5fVar6, b5fVar7, b5fVar8, b5fVar9, b5fVar10, b5fVar11, b5fVar12, b5fVar13, b5fVar14, b5fVar15, b5fVar16, b5fVar17, b5fVar18, b5fVar19, b5fVar20, b5fVar21, b5fVar22, b5fVar23, b5fVar24, b5fVar25, b5fVar26, b5fVar27, b5fVar28, b5fVar29, b5fVar30, b5fVar31, b5fVar32, b5fVar33, b5fVar34, b5fVar35, b5fVar36, b5fVar37, b5fVar38, b5fVar39, b5fVar40, b5fVar41, b5fVar42, b5fVar43, b5fVar44, b5fVar45, b5fVar46, b5fVar47, b5fVar48, b5fVar49, new b5f("GROUP_LIST", 49, 49, 2, s8fVar7), new b5f("MAP", 50, 50, 4, s8f.VOID)};
        b5f[] values = values();
        d = new b5f[values.length];
        for (b5f b5fVar50 : values) {
            d[b5fVar50.a] = b5fVar50;
        }
    }

    public b5f(String str, int i, int i2, int i3, s8f s8fVar) {
        this.a = i2;
        int i4 = l5f.a[vu8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = s8fVar.a;
            }
        } else {
            Class cls2 = s8fVar.a;
        }
        if (i3 == 1) {
            int i5 = l5f.b[s8fVar.ordinal()];
        }
    }

    public static b5f[] values() {
        return (b5f[]) e.clone();
    }
}
