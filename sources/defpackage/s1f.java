package defpackage;
public final class s1f {
    public static final s1f b;
    public static final s1f c;
    public static final s1f[] d;
    public static final s1f[] e;
    public final byte a;
    s1f EF0;

    static {
        j5f j5fVar = j5f.DOUBLE;
        s1f s1fVar = new s1f("DOUBLE", 0, 0, 1, j5fVar);
        j5f j5fVar2 = j5f.FLOAT;
        s1f s1fVar2 = new s1f("FLOAT", 1, 1, 1, j5fVar2);
        j5f j5fVar3 = j5f.LONG;
        s1f s1fVar3 = new s1f("INT64", 2, 2, 1, j5fVar3);
        s1f s1fVar4 = new s1f("UINT64", 3, 3, 1, j5fVar3);
        j5f j5fVar4 = j5f.INT;
        s1f s1fVar5 = new s1f("INT32", 4, 4, 1, j5fVar4);
        s1f s1fVar6 = new s1f("FIXED64", 5, 5, 1, j5fVar3);
        s1f s1fVar7 = new s1f("FIXED32", 6, 6, 1, j5fVar4);
        j5f j5fVar5 = j5f.BOOLEAN;
        s1f s1fVar8 = new s1f("BOOL", 7, 7, 1, j5fVar5);
        j5f j5fVar6 = j5f.STRING;
        s1f s1fVar9 = new s1f("STRING", 8, 8, 1, j5fVar6);
        j5f j5fVar7 = j5f.MESSAGE;
        s1f s1fVar10 = new s1f("MESSAGE", 9, 9, 1, j5fVar7);
        j5f j5fVar8 = j5f.BYTE_STRING;
        s1f s1fVar11 = new s1f("BYTES", 10, 10, 1, j5fVar8);
        s1f s1fVar12 = new s1f("UINT32", 11, 11, 1, j5fVar4);
        j5f j5fVar9 = j5f.ENUM;
        s1f s1fVar13 = new s1f("ENUM", 12, 12, 1, j5fVar9);
        s1f s1fVar14 = new s1f("SFIXED32", 13, 13, 1, j5fVar4);
        s1f s1fVar15 = new s1f("SFIXED64", 14, 14, 1, j5fVar3);
        s1f s1fVar16 = new s1f("SINT32", 15, 15, 1, j5fVar4);
        s1f s1fVar17 = new s1f("SINT64", 16, 16, 1, j5fVar3);
        s1f s1fVar18 = new s1f("GROUP", 17, 17, 1, j5fVar7);
        s1f s1fVar19 = new s1f("DOUBLE_LIST", 18, 18, 2, j5fVar);
        s1f s1fVar20 = new s1f("FLOAT_LIST", 19, 19, 2, j5fVar2);
        s1f s1fVar21 = new s1f("INT64_LIST", 20, 20, 2, j5fVar3);
        s1f s1fVar22 = new s1f("UINT64_LIST", 21, 21, 2, j5fVar3);
        s1f s1fVar23 = new s1f("INT32_LIST", 22, 22, 2, j5fVar4);
        s1f s1fVar24 = new s1f("FIXED64_LIST", 23, 23, 2, j5fVar3);
        s1f s1fVar25 = new s1f("FIXED32_LIST", 24, 24, 2, j5fVar4);
        s1f s1fVar26 = new s1f("BOOL_LIST", 25, 25, 2, j5fVar5);
        s1f s1fVar27 = new s1f("STRING_LIST", 26, 26, 2, j5fVar6);
        s1f s1fVar28 = new s1f("MESSAGE_LIST", 27, 27, 2, j5fVar7);
        s1f s1fVar29 = new s1f("BYTES_LIST", 28, 28, 2, j5fVar8);
        s1f s1fVar30 = new s1f("UINT32_LIST", 29, 29, 2, j5fVar4);
        s1f s1fVar31 = new s1f("ENUM_LIST", 30, 30, 2, j5fVar9);
        s1f s1fVar32 = new s1f("SFIXED32_LIST", 31, 31, 2, j5fVar4);
        s1f s1fVar33 = new s1f("SFIXED64_LIST", 32, 32, 2, j5fVar3);
        s1f s1fVar34 = new s1f("SINT32_LIST", 33, 33, 2, j5fVar4);
        s1f s1fVar35 = new s1f("SINT64_LIST", 34, 34, 2, j5fVar3);
        s1f s1fVar36 = new s1f("DOUBLE_LIST_PACKED", 35, 35, 3, j5fVar);
        b = s1fVar36;
        s1f s1fVar37 = new s1f("FLOAT_LIST_PACKED", 36, 36, 3, j5fVar2);
        s1f s1fVar38 = new s1f("INT64_LIST_PACKED", 37, 37, 3, j5fVar3);
        s1f s1fVar39 = new s1f("UINT64_LIST_PACKED", 38, 38, 3, j5fVar3);
        s1f s1fVar40 = new s1f("INT32_LIST_PACKED", 39, 39, 3, j5fVar4);
        s1f s1fVar41 = new s1f("FIXED64_LIST_PACKED", 40, 40, 3, j5fVar3);
        s1f s1fVar42 = new s1f("FIXED32_LIST_PACKED", 41, 41, 3, j5fVar4);
        s1f s1fVar43 = new s1f("BOOL_LIST_PACKED", 42, 42, 3, j5fVar5);
        s1f s1fVar44 = new s1f("UINT32_LIST_PACKED", 43, 43, 3, j5fVar4);
        s1f s1fVar45 = new s1f("ENUM_LIST_PACKED", 44, 44, 3, j5fVar9);
        s1f s1fVar46 = new s1f("SFIXED32_LIST_PACKED", 45, 45, 3, j5fVar4);
        s1f s1fVar47 = new s1f("SFIXED64_LIST_PACKED", 46, 46, 3, j5fVar3);
        s1f s1fVar48 = new s1f("SINT32_LIST_PACKED", 47, 47, 3, j5fVar4);
        s1f s1fVar49 = new s1f("SINT64_LIST_PACKED", 48, 48, 3, j5fVar3);
        c = s1fVar49;
        e = new s1f[]{s1fVar, s1fVar2, s1fVar3, s1fVar4, s1fVar5, s1fVar6, s1fVar7, s1fVar8, s1fVar9, s1fVar10, s1fVar11, s1fVar12, s1fVar13, s1fVar14, s1fVar15, s1fVar16, s1fVar17, s1fVar18, s1fVar19, s1fVar20, s1fVar21, s1fVar22, s1fVar23, s1fVar24, s1fVar25, s1fVar26, s1fVar27, s1fVar28, s1fVar29, s1fVar30, s1fVar31, s1fVar32, s1fVar33, s1fVar34, s1fVar35, s1fVar36, s1fVar37, s1fVar38, s1fVar39, s1fVar40, s1fVar41, s1fVar42, s1fVar43, s1fVar44, s1fVar45, s1fVar46, s1fVar47, s1fVar48, s1fVar49, new s1f("GROUP_LIST", 49, 49, 2, j5fVar7), new s1f("MAP", 50, 50, 4, j5f.VOID)};
        s1f[] values = values();
        d = new s1f[values.length];
        for (s1f s1fVar50 : values) {
            d[s1fVar50.a] = s1fVar50;
        }
    }

    public s1f(String str, int i, int i2, int i3, j5f j5fVar) {
        this.a = i2;
        int i4 = c2f.a[ft8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = j5fVar.a;
            }
        } else {
            Class cls2 = j5fVar.a;
        }
        if (i3 == 1) {
            int i5 = c2f.b[j5fVar.ordinal()];
        }
    }

    public static s1f[] values() {
        return (s1f[]) e.clone();
    }
}
