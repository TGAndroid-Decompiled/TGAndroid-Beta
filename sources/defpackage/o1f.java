package defpackage;
public final class o1f {
    public static final o1f b;
    public static final o1f c;
    public static final o1f[] d;
    public static final o1f[] e;
    public final byte a;
    o1f EF0;

    static {
        f5f f5fVar = f5f.DOUBLE;
        o1f o1fVar = new o1f("DOUBLE", 0, 0, 1, f5fVar);
        f5f f5fVar2 = f5f.FLOAT;
        o1f o1fVar2 = new o1f("FLOAT", 1, 1, 1, f5fVar2);
        f5f f5fVar3 = f5f.LONG;
        o1f o1fVar3 = new o1f("INT64", 2, 2, 1, f5fVar3);
        o1f o1fVar4 = new o1f("UINT64", 3, 3, 1, f5fVar3);
        f5f f5fVar4 = f5f.INT;
        o1f o1fVar5 = new o1f("INT32", 4, 4, 1, f5fVar4);
        o1f o1fVar6 = new o1f("FIXED64", 5, 5, 1, f5fVar3);
        o1f o1fVar7 = new o1f("FIXED32", 6, 6, 1, f5fVar4);
        f5f f5fVar5 = f5f.BOOLEAN;
        o1f o1fVar8 = new o1f("BOOL", 7, 7, 1, f5fVar5);
        f5f f5fVar6 = f5f.STRING;
        o1f o1fVar9 = new o1f("STRING", 8, 8, 1, f5fVar6);
        f5f f5fVar7 = f5f.MESSAGE;
        o1f o1fVar10 = new o1f("MESSAGE", 9, 9, 1, f5fVar7);
        f5f f5fVar8 = f5f.BYTE_STRING;
        o1f o1fVar11 = new o1f("BYTES", 10, 10, 1, f5fVar8);
        o1f o1fVar12 = new o1f("UINT32", 11, 11, 1, f5fVar4);
        f5f f5fVar9 = f5f.ENUM;
        o1f o1fVar13 = new o1f("ENUM", 12, 12, 1, f5fVar9);
        o1f o1fVar14 = new o1f("SFIXED32", 13, 13, 1, f5fVar4);
        o1f o1fVar15 = new o1f("SFIXED64", 14, 14, 1, f5fVar3);
        o1f o1fVar16 = new o1f("SINT32", 15, 15, 1, f5fVar4);
        o1f o1fVar17 = new o1f("SINT64", 16, 16, 1, f5fVar3);
        o1f o1fVar18 = new o1f("GROUP", 17, 17, 1, f5fVar7);
        o1f o1fVar19 = new o1f("DOUBLE_LIST", 18, 18, 2, f5fVar);
        o1f o1fVar20 = new o1f("FLOAT_LIST", 19, 19, 2, f5fVar2);
        o1f o1fVar21 = new o1f("INT64_LIST", 20, 20, 2, f5fVar3);
        o1f o1fVar22 = new o1f("UINT64_LIST", 21, 21, 2, f5fVar3);
        o1f o1fVar23 = new o1f("INT32_LIST", 22, 22, 2, f5fVar4);
        o1f o1fVar24 = new o1f("FIXED64_LIST", 23, 23, 2, f5fVar3);
        o1f o1fVar25 = new o1f("FIXED32_LIST", 24, 24, 2, f5fVar4);
        o1f o1fVar26 = new o1f("BOOL_LIST", 25, 25, 2, f5fVar5);
        o1f o1fVar27 = new o1f("STRING_LIST", 26, 26, 2, f5fVar6);
        o1f o1fVar28 = new o1f("MESSAGE_LIST", 27, 27, 2, f5fVar7);
        o1f o1fVar29 = new o1f("BYTES_LIST", 28, 28, 2, f5fVar8);
        o1f o1fVar30 = new o1f("UINT32_LIST", 29, 29, 2, f5fVar4);
        o1f o1fVar31 = new o1f("ENUM_LIST", 30, 30, 2, f5fVar9);
        o1f o1fVar32 = new o1f("SFIXED32_LIST", 31, 31, 2, f5fVar4);
        o1f o1fVar33 = new o1f("SFIXED64_LIST", 32, 32, 2, f5fVar3);
        o1f o1fVar34 = new o1f("SINT32_LIST", 33, 33, 2, f5fVar4);
        o1f o1fVar35 = new o1f("SINT64_LIST", 34, 34, 2, f5fVar3);
        o1f o1fVar36 = new o1f("DOUBLE_LIST_PACKED", 35, 35, 3, f5fVar);
        b = o1fVar36;
        o1f o1fVar37 = new o1f("FLOAT_LIST_PACKED", 36, 36, 3, f5fVar2);
        o1f o1fVar38 = new o1f("INT64_LIST_PACKED", 37, 37, 3, f5fVar3);
        o1f o1fVar39 = new o1f("UINT64_LIST_PACKED", 38, 38, 3, f5fVar3);
        o1f o1fVar40 = new o1f("INT32_LIST_PACKED", 39, 39, 3, f5fVar4);
        o1f o1fVar41 = new o1f("FIXED64_LIST_PACKED", 40, 40, 3, f5fVar3);
        o1f o1fVar42 = new o1f("FIXED32_LIST_PACKED", 41, 41, 3, f5fVar4);
        o1f o1fVar43 = new o1f("BOOL_LIST_PACKED", 42, 42, 3, f5fVar5);
        o1f o1fVar44 = new o1f("UINT32_LIST_PACKED", 43, 43, 3, f5fVar4);
        o1f o1fVar45 = new o1f("ENUM_LIST_PACKED", 44, 44, 3, f5fVar9);
        o1f o1fVar46 = new o1f("SFIXED32_LIST_PACKED", 45, 45, 3, f5fVar4);
        o1f o1fVar47 = new o1f("SFIXED64_LIST_PACKED", 46, 46, 3, f5fVar3);
        o1f o1fVar48 = new o1f("SINT32_LIST_PACKED", 47, 47, 3, f5fVar4);
        o1f o1fVar49 = new o1f("SINT64_LIST_PACKED", 48, 48, 3, f5fVar3);
        c = o1fVar49;
        e = new o1f[]{o1fVar, o1fVar2, o1fVar3, o1fVar4, o1fVar5, o1fVar6, o1fVar7, o1fVar8, o1fVar9, o1fVar10, o1fVar11, o1fVar12, o1fVar13, o1fVar14, o1fVar15, o1fVar16, o1fVar17, o1fVar18, o1fVar19, o1fVar20, o1fVar21, o1fVar22, o1fVar23, o1fVar24, o1fVar25, o1fVar26, o1fVar27, o1fVar28, o1fVar29, o1fVar30, o1fVar31, o1fVar32, o1fVar33, o1fVar34, o1fVar35, o1fVar36, o1fVar37, o1fVar38, o1fVar39, o1fVar40, o1fVar41, o1fVar42, o1fVar43, o1fVar44, o1fVar45, o1fVar46, o1fVar47, o1fVar48, o1fVar49, new o1f("GROUP_LIST", 49, 49, 2, f5fVar7), new o1f("MAP", 50, 50, 4, f5f.VOID)};
        o1f[] values = values();
        d = new o1f[values.length];
        for (o1f o1fVar50 : values) {
            d[o1fVar50.a] = o1fVar50;
        }
    }

    public o1f(String str, int i, int i2, int i3, f5f f5fVar) {
        this.a = i2;
        int i4 = y1f.a[ct8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = f5fVar.a;
            }
        } else {
            Class cls2 = f5fVar.a;
        }
        if (i3 == 1) {
            int i5 = y1f.b[f5fVar.ordinal()];
        }
    }

    public static o1f[] values() {
        return (o1f[]) e.clone();
    }
}
