package defpackage;
public final class q1f {
    public static final q1f b;
    public static final q1f c;
    public static final q1f[] d;
    public static final q1f[] e;
    public final byte a;
    q1f EF0;

    static {
        h5f h5fVar = h5f.DOUBLE;
        q1f q1fVar = new q1f("DOUBLE", 0, 0, 1, h5fVar);
        h5f h5fVar2 = h5f.FLOAT;
        q1f q1fVar2 = new q1f("FLOAT", 1, 1, 1, h5fVar2);
        h5f h5fVar3 = h5f.LONG;
        q1f q1fVar3 = new q1f("INT64", 2, 2, 1, h5fVar3);
        q1f q1fVar4 = new q1f("UINT64", 3, 3, 1, h5fVar3);
        h5f h5fVar4 = h5f.INT;
        q1f q1fVar5 = new q1f("INT32", 4, 4, 1, h5fVar4);
        q1f q1fVar6 = new q1f("FIXED64", 5, 5, 1, h5fVar3);
        q1f q1fVar7 = new q1f("FIXED32", 6, 6, 1, h5fVar4);
        h5f h5fVar5 = h5f.BOOLEAN;
        q1f q1fVar8 = new q1f("BOOL", 7, 7, 1, h5fVar5);
        h5f h5fVar6 = h5f.STRING;
        q1f q1fVar9 = new q1f("STRING", 8, 8, 1, h5fVar6);
        h5f h5fVar7 = h5f.MESSAGE;
        q1f q1fVar10 = new q1f("MESSAGE", 9, 9, 1, h5fVar7);
        h5f h5fVar8 = h5f.BYTE_STRING;
        q1f q1fVar11 = new q1f("BYTES", 10, 10, 1, h5fVar8);
        q1f q1fVar12 = new q1f("UINT32", 11, 11, 1, h5fVar4);
        h5f h5fVar9 = h5f.ENUM;
        q1f q1fVar13 = new q1f("ENUM", 12, 12, 1, h5fVar9);
        q1f q1fVar14 = new q1f("SFIXED32", 13, 13, 1, h5fVar4);
        q1f q1fVar15 = new q1f("SFIXED64", 14, 14, 1, h5fVar3);
        q1f q1fVar16 = new q1f("SINT32", 15, 15, 1, h5fVar4);
        q1f q1fVar17 = new q1f("SINT64", 16, 16, 1, h5fVar3);
        q1f q1fVar18 = new q1f("GROUP", 17, 17, 1, h5fVar7);
        q1f q1fVar19 = new q1f("DOUBLE_LIST", 18, 18, 2, h5fVar);
        q1f q1fVar20 = new q1f("FLOAT_LIST", 19, 19, 2, h5fVar2);
        q1f q1fVar21 = new q1f("INT64_LIST", 20, 20, 2, h5fVar3);
        q1f q1fVar22 = new q1f("UINT64_LIST", 21, 21, 2, h5fVar3);
        q1f q1fVar23 = new q1f("INT32_LIST", 22, 22, 2, h5fVar4);
        q1f q1fVar24 = new q1f("FIXED64_LIST", 23, 23, 2, h5fVar3);
        q1f q1fVar25 = new q1f("FIXED32_LIST", 24, 24, 2, h5fVar4);
        q1f q1fVar26 = new q1f("BOOL_LIST", 25, 25, 2, h5fVar5);
        q1f q1fVar27 = new q1f("STRING_LIST", 26, 26, 2, h5fVar6);
        q1f q1fVar28 = new q1f("MESSAGE_LIST", 27, 27, 2, h5fVar7);
        q1f q1fVar29 = new q1f("BYTES_LIST", 28, 28, 2, h5fVar8);
        q1f q1fVar30 = new q1f("UINT32_LIST", 29, 29, 2, h5fVar4);
        q1f q1fVar31 = new q1f("ENUM_LIST", 30, 30, 2, h5fVar9);
        q1f q1fVar32 = new q1f("SFIXED32_LIST", 31, 31, 2, h5fVar4);
        q1f q1fVar33 = new q1f("SFIXED64_LIST", 32, 32, 2, h5fVar3);
        q1f q1fVar34 = new q1f("SINT32_LIST", 33, 33, 2, h5fVar4);
        q1f q1fVar35 = new q1f("SINT64_LIST", 34, 34, 2, h5fVar3);
        q1f q1fVar36 = new q1f("DOUBLE_LIST_PACKED", 35, 35, 3, h5fVar);
        b = q1fVar36;
        q1f q1fVar37 = new q1f("FLOAT_LIST_PACKED", 36, 36, 3, h5fVar2);
        q1f q1fVar38 = new q1f("INT64_LIST_PACKED", 37, 37, 3, h5fVar3);
        q1f q1fVar39 = new q1f("UINT64_LIST_PACKED", 38, 38, 3, h5fVar3);
        q1f q1fVar40 = new q1f("INT32_LIST_PACKED", 39, 39, 3, h5fVar4);
        q1f q1fVar41 = new q1f("FIXED64_LIST_PACKED", 40, 40, 3, h5fVar3);
        q1f q1fVar42 = new q1f("FIXED32_LIST_PACKED", 41, 41, 3, h5fVar4);
        q1f q1fVar43 = new q1f("BOOL_LIST_PACKED", 42, 42, 3, h5fVar5);
        q1f q1fVar44 = new q1f("UINT32_LIST_PACKED", 43, 43, 3, h5fVar4);
        q1f q1fVar45 = new q1f("ENUM_LIST_PACKED", 44, 44, 3, h5fVar9);
        q1f q1fVar46 = new q1f("SFIXED32_LIST_PACKED", 45, 45, 3, h5fVar4);
        q1f q1fVar47 = new q1f("SFIXED64_LIST_PACKED", 46, 46, 3, h5fVar3);
        q1f q1fVar48 = new q1f("SINT32_LIST_PACKED", 47, 47, 3, h5fVar4);
        q1f q1fVar49 = new q1f("SINT64_LIST_PACKED", 48, 48, 3, h5fVar3);
        c = q1fVar49;
        e = new q1f[]{q1fVar, q1fVar2, q1fVar3, q1fVar4, q1fVar5, q1fVar6, q1fVar7, q1fVar8, q1fVar9, q1fVar10, q1fVar11, q1fVar12, q1fVar13, q1fVar14, q1fVar15, q1fVar16, q1fVar17, q1fVar18, q1fVar19, q1fVar20, q1fVar21, q1fVar22, q1fVar23, q1fVar24, q1fVar25, q1fVar26, q1fVar27, q1fVar28, q1fVar29, q1fVar30, q1fVar31, q1fVar32, q1fVar33, q1fVar34, q1fVar35, q1fVar36, q1fVar37, q1fVar38, q1fVar39, q1fVar40, q1fVar41, q1fVar42, q1fVar43, q1fVar44, q1fVar45, q1fVar46, q1fVar47, q1fVar48, q1fVar49, new q1f("GROUP_LIST", 49, 49, 2, h5fVar7), new q1f("MAP", 50, 50, 4, h5f.VOID)};
        q1f[] values = values();
        d = new q1f[values.length];
        for (q1f q1fVar50 : values) {
            d[q1fVar50.a] = q1fVar50;
        }
    }

    public q1f(String str, int i, int i2, int i3, h5f h5fVar) {
        this.a = i2;
        int i4 = a2f.a[dt8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = h5fVar.a;
            }
        } else {
            Class cls2 = h5fVar.a;
        }
        if (i3 == 1) {
            int i5 = a2f.b[h5fVar.ordinal()];
        }
    }

    public static q1f[] values() {
        return (q1f[]) e.clone();
    }
}
