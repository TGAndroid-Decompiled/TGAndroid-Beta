package defpackage;
public final class a5f {
    public static final a5f b;
    public static final a5f c;
    public static final a5f[] d;
    public static final a5f[] e;
    public final byte a;
    a5f EF0;

    static {
        r8f r8fVar = r8f.DOUBLE;
        a5f a5fVar = new a5f("DOUBLE", 0, 0, 1, r8fVar);
        r8f r8fVar2 = r8f.FLOAT;
        a5f a5fVar2 = new a5f("FLOAT", 1, 1, 1, r8fVar2);
        r8f r8fVar3 = r8f.LONG;
        a5f a5fVar3 = new a5f("INT64", 2, 2, 1, r8fVar3);
        a5f a5fVar4 = new a5f("UINT64", 3, 3, 1, r8fVar3);
        r8f r8fVar4 = r8f.INT;
        a5f a5fVar5 = new a5f("INT32", 4, 4, 1, r8fVar4);
        a5f a5fVar6 = new a5f("FIXED64", 5, 5, 1, r8fVar3);
        a5f a5fVar7 = new a5f("FIXED32", 6, 6, 1, r8fVar4);
        r8f r8fVar5 = r8f.BOOLEAN;
        a5f a5fVar8 = new a5f("BOOL", 7, 7, 1, r8fVar5);
        r8f r8fVar6 = r8f.STRING;
        a5f a5fVar9 = new a5f("STRING", 8, 8, 1, r8fVar6);
        r8f r8fVar7 = r8f.MESSAGE;
        a5f a5fVar10 = new a5f("MESSAGE", 9, 9, 1, r8fVar7);
        r8f r8fVar8 = r8f.BYTE_STRING;
        a5f a5fVar11 = new a5f("BYTES", 10, 10, 1, r8fVar8);
        a5f a5fVar12 = new a5f("UINT32", 11, 11, 1, r8fVar4);
        r8f r8fVar9 = r8f.ENUM;
        a5f a5fVar13 = new a5f("ENUM", 12, 12, 1, r8fVar9);
        a5f a5fVar14 = new a5f("SFIXED32", 13, 13, 1, r8fVar4);
        a5f a5fVar15 = new a5f("SFIXED64", 14, 14, 1, r8fVar3);
        a5f a5fVar16 = new a5f("SINT32", 15, 15, 1, r8fVar4);
        a5f a5fVar17 = new a5f("SINT64", 16, 16, 1, r8fVar3);
        a5f a5fVar18 = new a5f("GROUP", 17, 17, 1, r8fVar7);
        a5f a5fVar19 = new a5f("DOUBLE_LIST", 18, 18, 2, r8fVar);
        a5f a5fVar20 = new a5f("FLOAT_LIST", 19, 19, 2, r8fVar2);
        a5f a5fVar21 = new a5f("INT64_LIST", 20, 20, 2, r8fVar3);
        a5f a5fVar22 = new a5f("UINT64_LIST", 21, 21, 2, r8fVar3);
        a5f a5fVar23 = new a5f("INT32_LIST", 22, 22, 2, r8fVar4);
        a5f a5fVar24 = new a5f("FIXED64_LIST", 23, 23, 2, r8fVar3);
        a5f a5fVar25 = new a5f("FIXED32_LIST", 24, 24, 2, r8fVar4);
        a5f a5fVar26 = new a5f("BOOL_LIST", 25, 25, 2, r8fVar5);
        a5f a5fVar27 = new a5f("STRING_LIST", 26, 26, 2, r8fVar6);
        a5f a5fVar28 = new a5f("MESSAGE_LIST", 27, 27, 2, r8fVar7);
        a5f a5fVar29 = new a5f("BYTES_LIST", 28, 28, 2, r8fVar8);
        a5f a5fVar30 = new a5f("UINT32_LIST", 29, 29, 2, r8fVar4);
        a5f a5fVar31 = new a5f("ENUM_LIST", 30, 30, 2, r8fVar9);
        a5f a5fVar32 = new a5f("SFIXED32_LIST", 31, 31, 2, r8fVar4);
        a5f a5fVar33 = new a5f("SFIXED64_LIST", 32, 32, 2, r8fVar3);
        a5f a5fVar34 = new a5f("SINT32_LIST", 33, 33, 2, r8fVar4);
        a5f a5fVar35 = new a5f("SINT64_LIST", 34, 34, 2, r8fVar3);
        a5f a5fVar36 = new a5f("DOUBLE_LIST_PACKED", 35, 35, 3, r8fVar);
        b = a5fVar36;
        a5f a5fVar37 = new a5f("FLOAT_LIST_PACKED", 36, 36, 3, r8fVar2);
        a5f a5fVar38 = new a5f("INT64_LIST_PACKED", 37, 37, 3, r8fVar3);
        a5f a5fVar39 = new a5f("UINT64_LIST_PACKED", 38, 38, 3, r8fVar3);
        a5f a5fVar40 = new a5f("INT32_LIST_PACKED", 39, 39, 3, r8fVar4);
        a5f a5fVar41 = new a5f("FIXED64_LIST_PACKED", 40, 40, 3, r8fVar3);
        a5f a5fVar42 = new a5f("FIXED32_LIST_PACKED", 41, 41, 3, r8fVar4);
        a5f a5fVar43 = new a5f("BOOL_LIST_PACKED", 42, 42, 3, r8fVar5);
        a5f a5fVar44 = new a5f("UINT32_LIST_PACKED", 43, 43, 3, r8fVar4);
        a5f a5fVar45 = new a5f("ENUM_LIST_PACKED", 44, 44, 3, r8fVar9);
        a5f a5fVar46 = new a5f("SFIXED32_LIST_PACKED", 45, 45, 3, r8fVar4);
        a5f a5fVar47 = new a5f("SFIXED64_LIST_PACKED", 46, 46, 3, r8fVar3);
        a5f a5fVar48 = new a5f("SINT32_LIST_PACKED", 47, 47, 3, r8fVar4);
        a5f a5fVar49 = new a5f("SINT64_LIST_PACKED", 48, 48, 3, r8fVar3);
        c = a5fVar49;
        e = new a5f[]{a5fVar, a5fVar2, a5fVar3, a5fVar4, a5fVar5, a5fVar6, a5fVar7, a5fVar8, a5fVar9, a5fVar10, a5fVar11, a5fVar12, a5fVar13, a5fVar14, a5fVar15, a5fVar16, a5fVar17, a5fVar18, a5fVar19, a5fVar20, a5fVar21, a5fVar22, a5fVar23, a5fVar24, a5fVar25, a5fVar26, a5fVar27, a5fVar28, a5fVar29, a5fVar30, a5fVar31, a5fVar32, a5fVar33, a5fVar34, a5fVar35, a5fVar36, a5fVar37, a5fVar38, a5fVar39, a5fVar40, a5fVar41, a5fVar42, a5fVar43, a5fVar44, a5fVar45, a5fVar46, a5fVar47, a5fVar48, a5fVar49, new a5f("GROUP_LIST", 49, 49, 2, r8fVar7), new a5f("MAP", 50, 50, 4, r8f.VOID)};
        a5f[] values = values();
        d = new a5f[values.length];
        for (a5f a5fVar50 : values) {
            d[a5fVar50.a] = a5fVar50;
        }
    }

    public a5f(String str, int i, int i2, int i3, r8f r8fVar) {
        this.a = i2;
        int i4 = k5f.a[vu8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = r8fVar.a;
            }
        } else {
            Class cls2 = r8fVar.a;
        }
        if (i3 == 1) {
            int i5 = k5f.b[r8fVar.ordinal()];
        }
    }

    public static a5f[] values() {
        return (a5f[]) e.clone();
    }
}
