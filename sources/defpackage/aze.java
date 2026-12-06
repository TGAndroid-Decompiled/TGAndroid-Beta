package defpackage;
public final class aze {
    public static final aze b;
    public static final aze c;
    public static final aze[] d;
    public static final aze[] e;
    public final byte a;
    aze EF0;

    static {
        r2f r2fVar = r2f.DOUBLE;
        aze azeVar = new aze("DOUBLE", 0, 0, 1, r2fVar);
        r2f r2fVar2 = r2f.FLOAT;
        aze azeVar2 = new aze("FLOAT", 1, 1, 1, r2fVar2);
        r2f r2fVar3 = r2f.LONG;
        aze azeVar3 = new aze("INT64", 2, 2, 1, r2fVar3);
        aze azeVar4 = new aze("UINT64", 3, 3, 1, r2fVar3);
        r2f r2fVar4 = r2f.INT;
        aze azeVar5 = new aze("INT32", 4, 4, 1, r2fVar4);
        aze azeVar6 = new aze("FIXED64", 5, 5, 1, r2fVar3);
        aze azeVar7 = new aze("FIXED32", 6, 6, 1, r2fVar4);
        r2f r2fVar5 = r2f.BOOLEAN;
        aze azeVar8 = new aze("BOOL", 7, 7, 1, r2fVar5);
        r2f r2fVar6 = r2f.STRING;
        aze azeVar9 = new aze("STRING", 8, 8, 1, r2fVar6);
        r2f r2fVar7 = r2f.MESSAGE;
        aze azeVar10 = new aze("MESSAGE", 9, 9, 1, r2fVar7);
        r2f r2fVar8 = r2f.BYTE_STRING;
        aze azeVar11 = new aze("BYTES", 10, 10, 1, r2fVar8);
        aze azeVar12 = new aze("UINT32", 11, 11, 1, r2fVar4);
        r2f r2fVar9 = r2f.ENUM;
        aze azeVar13 = new aze("ENUM", 12, 12, 1, r2fVar9);
        aze azeVar14 = new aze("SFIXED32", 13, 13, 1, r2fVar4);
        aze azeVar15 = new aze("SFIXED64", 14, 14, 1, r2fVar3);
        aze azeVar16 = new aze("SINT32", 15, 15, 1, r2fVar4);
        aze azeVar17 = new aze("SINT64", 16, 16, 1, r2fVar3);
        aze azeVar18 = new aze("GROUP", 17, 17, 1, r2fVar7);
        aze azeVar19 = new aze("DOUBLE_LIST", 18, 18, 2, r2fVar);
        aze azeVar20 = new aze("FLOAT_LIST", 19, 19, 2, r2fVar2);
        aze azeVar21 = new aze("INT64_LIST", 20, 20, 2, r2fVar3);
        aze azeVar22 = new aze("UINT64_LIST", 21, 21, 2, r2fVar3);
        aze azeVar23 = new aze("INT32_LIST", 22, 22, 2, r2fVar4);
        aze azeVar24 = new aze("FIXED64_LIST", 23, 23, 2, r2fVar3);
        aze azeVar25 = new aze("FIXED32_LIST", 24, 24, 2, r2fVar4);
        aze azeVar26 = new aze("BOOL_LIST", 25, 25, 2, r2fVar5);
        aze azeVar27 = new aze("STRING_LIST", 26, 26, 2, r2fVar6);
        aze azeVar28 = new aze("MESSAGE_LIST", 27, 27, 2, r2fVar7);
        aze azeVar29 = new aze("BYTES_LIST", 28, 28, 2, r2fVar8);
        aze azeVar30 = new aze("UINT32_LIST", 29, 29, 2, r2fVar4);
        aze azeVar31 = new aze("ENUM_LIST", 30, 30, 2, r2fVar9);
        aze azeVar32 = new aze("SFIXED32_LIST", 31, 31, 2, r2fVar4);
        aze azeVar33 = new aze("SFIXED64_LIST", 32, 32, 2, r2fVar3);
        aze azeVar34 = new aze("SINT32_LIST", 33, 33, 2, r2fVar4);
        aze azeVar35 = new aze("SINT64_LIST", 34, 34, 2, r2fVar3);
        aze azeVar36 = new aze("DOUBLE_LIST_PACKED", 35, 35, 3, r2fVar);
        b = azeVar36;
        aze azeVar37 = new aze("FLOAT_LIST_PACKED", 36, 36, 3, r2fVar2);
        aze azeVar38 = new aze("INT64_LIST_PACKED", 37, 37, 3, r2fVar3);
        aze azeVar39 = new aze("UINT64_LIST_PACKED", 38, 38, 3, r2fVar3);
        aze azeVar40 = new aze("INT32_LIST_PACKED", 39, 39, 3, r2fVar4);
        aze azeVar41 = new aze("FIXED64_LIST_PACKED", 40, 40, 3, r2fVar3);
        aze azeVar42 = new aze("FIXED32_LIST_PACKED", 41, 41, 3, r2fVar4);
        aze azeVar43 = new aze("BOOL_LIST_PACKED", 42, 42, 3, r2fVar5);
        aze azeVar44 = new aze("UINT32_LIST_PACKED", 43, 43, 3, r2fVar4);
        aze azeVar45 = new aze("ENUM_LIST_PACKED", 44, 44, 3, r2fVar9);
        aze azeVar46 = new aze("SFIXED32_LIST_PACKED", 45, 45, 3, r2fVar4);
        aze azeVar47 = new aze("SFIXED64_LIST_PACKED", 46, 46, 3, r2fVar3);
        aze azeVar48 = new aze("SINT32_LIST_PACKED", 47, 47, 3, r2fVar4);
        aze azeVar49 = new aze("SINT64_LIST_PACKED", 48, 48, 3, r2fVar3);
        c = azeVar49;
        e = new aze[]{azeVar, azeVar2, azeVar3, azeVar4, azeVar5, azeVar6, azeVar7, azeVar8, azeVar9, azeVar10, azeVar11, azeVar12, azeVar13, azeVar14, azeVar15, azeVar16, azeVar17, azeVar18, azeVar19, azeVar20, azeVar21, azeVar22, azeVar23, azeVar24, azeVar25, azeVar26, azeVar27, azeVar28, azeVar29, azeVar30, azeVar31, azeVar32, azeVar33, azeVar34, azeVar35, azeVar36, azeVar37, azeVar38, azeVar39, azeVar40, azeVar41, azeVar42, azeVar43, azeVar44, azeVar45, azeVar46, azeVar47, azeVar48, azeVar49, new aze("GROUP_LIST", 49, 49, 2, r2fVar7), new aze("MAP", 50, 50, 4, r2f.VOID)};
        aze[] values = values();
        d = new aze[values.length];
        for (aze azeVar50 : values) {
            d[azeVar50.a] = azeVar50;
        }
    }

    public aze(String str, int i, int i2, int i3, r2f r2fVar) {
        this.a = i2;
        int i4 = kze.a[er8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = r2fVar.a;
            }
        } else {
            Class cls2 = r2fVar.a;
        }
        if (i3 == 1) {
            int i5 = kze.b[r2fVar.ordinal()];
        }
    }

    public static aze[] values() {
        return (aze[]) e.clone();
    }
}
