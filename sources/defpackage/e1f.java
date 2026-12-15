package defpackage;
public final class e1f {
    public static final e1f b;
    public static final e1f c;
    public static final e1f[] d;
    public static final e1f[] e;
    public final byte a;
    e1f EF0;

    static {
        v4f v4fVar = v4f.DOUBLE;
        e1f e1fVar = new e1f("DOUBLE", 0, 0, 1, v4fVar);
        v4f v4fVar2 = v4f.FLOAT;
        e1f e1fVar2 = new e1f("FLOAT", 1, 1, 1, v4fVar2);
        v4f v4fVar3 = v4f.LONG;
        e1f e1fVar3 = new e1f("INT64", 2, 2, 1, v4fVar3);
        e1f e1fVar4 = new e1f("UINT64", 3, 3, 1, v4fVar3);
        v4f v4fVar4 = v4f.INT;
        e1f e1fVar5 = new e1f("INT32", 4, 4, 1, v4fVar4);
        e1f e1fVar6 = new e1f("FIXED64", 5, 5, 1, v4fVar3);
        e1f e1fVar7 = new e1f("FIXED32", 6, 6, 1, v4fVar4);
        v4f v4fVar5 = v4f.BOOLEAN;
        e1f e1fVar8 = new e1f("BOOL", 7, 7, 1, v4fVar5);
        v4f v4fVar6 = v4f.STRING;
        e1f e1fVar9 = new e1f("STRING", 8, 8, 1, v4fVar6);
        v4f v4fVar7 = v4f.MESSAGE;
        e1f e1fVar10 = new e1f("MESSAGE", 9, 9, 1, v4fVar7);
        v4f v4fVar8 = v4f.BYTE_STRING;
        e1f e1fVar11 = new e1f("BYTES", 10, 10, 1, v4fVar8);
        e1f e1fVar12 = new e1f("UINT32", 11, 11, 1, v4fVar4);
        v4f v4fVar9 = v4f.ENUM;
        e1f e1fVar13 = new e1f("ENUM", 12, 12, 1, v4fVar9);
        e1f e1fVar14 = new e1f("SFIXED32", 13, 13, 1, v4fVar4);
        e1f e1fVar15 = new e1f("SFIXED64", 14, 14, 1, v4fVar3);
        e1f e1fVar16 = new e1f("SINT32", 15, 15, 1, v4fVar4);
        e1f e1fVar17 = new e1f("SINT64", 16, 16, 1, v4fVar3);
        e1f e1fVar18 = new e1f("GROUP", 17, 17, 1, v4fVar7);
        e1f e1fVar19 = new e1f("DOUBLE_LIST", 18, 18, 2, v4fVar);
        e1f e1fVar20 = new e1f("FLOAT_LIST", 19, 19, 2, v4fVar2);
        e1f e1fVar21 = new e1f("INT64_LIST", 20, 20, 2, v4fVar3);
        e1f e1fVar22 = new e1f("UINT64_LIST", 21, 21, 2, v4fVar3);
        e1f e1fVar23 = new e1f("INT32_LIST", 22, 22, 2, v4fVar4);
        e1f e1fVar24 = new e1f("FIXED64_LIST", 23, 23, 2, v4fVar3);
        e1f e1fVar25 = new e1f("FIXED32_LIST", 24, 24, 2, v4fVar4);
        e1f e1fVar26 = new e1f("BOOL_LIST", 25, 25, 2, v4fVar5);
        e1f e1fVar27 = new e1f("STRING_LIST", 26, 26, 2, v4fVar6);
        e1f e1fVar28 = new e1f("MESSAGE_LIST", 27, 27, 2, v4fVar7);
        e1f e1fVar29 = new e1f("BYTES_LIST", 28, 28, 2, v4fVar8);
        e1f e1fVar30 = new e1f("UINT32_LIST", 29, 29, 2, v4fVar4);
        e1f e1fVar31 = new e1f("ENUM_LIST", 30, 30, 2, v4fVar9);
        e1f e1fVar32 = new e1f("SFIXED32_LIST", 31, 31, 2, v4fVar4);
        e1f e1fVar33 = new e1f("SFIXED64_LIST", 32, 32, 2, v4fVar3);
        e1f e1fVar34 = new e1f("SINT32_LIST", 33, 33, 2, v4fVar4);
        e1f e1fVar35 = new e1f("SINT64_LIST", 34, 34, 2, v4fVar3);
        e1f e1fVar36 = new e1f("DOUBLE_LIST_PACKED", 35, 35, 3, v4fVar);
        b = e1fVar36;
        e1f e1fVar37 = new e1f("FLOAT_LIST_PACKED", 36, 36, 3, v4fVar2);
        e1f e1fVar38 = new e1f("INT64_LIST_PACKED", 37, 37, 3, v4fVar3);
        e1f e1fVar39 = new e1f("UINT64_LIST_PACKED", 38, 38, 3, v4fVar3);
        e1f e1fVar40 = new e1f("INT32_LIST_PACKED", 39, 39, 3, v4fVar4);
        e1f e1fVar41 = new e1f("FIXED64_LIST_PACKED", 40, 40, 3, v4fVar3);
        e1f e1fVar42 = new e1f("FIXED32_LIST_PACKED", 41, 41, 3, v4fVar4);
        e1f e1fVar43 = new e1f("BOOL_LIST_PACKED", 42, 42, 3, v4fVar5);
        e1f e1fVar44 = new e1f("UINT32_LIST_PACKED", 43, 43, 3, v4fVar4);
        e1f e1fVar45 = new e1f("ENUM_LIST_PACKED", 44, 44, 3, v4fVar9);
        e1f e1fVar46 = new e1f("SFIXED32_LIST_PACKED", 45, 45, 3, v4fVar4);
        e1f e1fVar47 = new e1f("SFIXED64_LIST_PACKED", 46, 46, 3, v4fVar3);
        e1f e1fVar48 = new e1f("SINT32_LIST_PACKED", 47, 47, 3, v4fVar4);
        e1f e1fVar49 = new e1f("SINT64_LIST_PACKED", 48, 48, 3, v4fVar3);
        c = e1fVar49;
        e = new e1f[]{e1fVar, e1fVar2, e1fVar3, e1fVar4, e1fVar5, e1fVar6, e1fVar7, e1fVar8, e1fVar9, e1fVar10, e1fVar11, e1fVar12, e1fVar13, e1fVar14, e1fVar15, e1fVar16, e1fVar17, e1fVar18, e1fVar19, e1fVar20, e1fVar21, e1fVar22, e1fVar23, e1fVar24, e1fVar25, e1fVar26, e1fVar27, e1fVar28, e1fVar29, e1fVar30, e1fVar31, e1fVar32, e1fVar33, e1fVar34, e1fVar35, e1fVar36, e1fVar37, e1fVar38, e1fVar39, e1fVar40, e1fVar41, e1fVar42, e1fVar43, e1fVar44, e1fVar45, e1fVar46, e1fVar47, e1fVar48, e1fVar49, new e1f("GROUP_LIST", 49, 49, 2, v4fVar7), new e1f("MAP", 50, 50, 4, v4f.VOID)};
        e1f[] values = values();
        d = new e1f[values.length];
        for (e1f e1fVar50 : values) {
            d[e1fVar50.a] = e1fVar50;
        }
    }

    public e1f(String str, int i, int i2, int i3, v4f v4fVar) {
        this.a = i2;
        int i4 = o1f.a[zs8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = v4fVar.a;
            }
        } else {
            Class cls2 = v4fVar.a;
        }
        if (i3 == 1) {
            int i5 = o1f.b[v4fVar.ordinal()];
        }
    }

    public static e1f[] values() {
        return (e1f[]) e.clone();
    }
}
