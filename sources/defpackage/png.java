package defpackage;
public final class png {
    public static final png b;
    public static final png c;
    public static final png d;
    public static final png e;
    public static final png f;
    public static final png h;
    public static final png n;
    public static final png r;
    public static final png s;
    public static final png[] w;
    public static final png[] x;
    public final byte a;
    png EF0;

    static {
        grg grgVar = grg.DOUBLE;
        png pngVar = new png("DOUBLE", 0, 0, 1, grgVar);
        grg grgVar2 = grg.FLOAT;
        png pngVar2 = new png("FLOAT", 1, 1, 1, grgVar2);
        grg grgVar3 = grg.LONG;
        png pngVar3 = new png("INT64", 2, 2, 1, grgVar3);
        png pngVar4 = new png("UINT64", 3, 3, 1, grgVar3);
        grg grgVar4 = grg.INT;
        png pngVar5 = new png("INT32", 4, 4, 1, grgVar4);
        png pngVar6 = new png("FIXED64", 5, 5, 1, grgVar3);
        png pngVar7 = new png("FIXED32", 6, 6, 1, grgVar4);
        grg grgVar5 = grg.BOOLEAN;
        png pngVar8 = new png("BOOL", 7, 7, 1, grgVar5);
        grg grgVar6 = grg.STRING;
        png pngVar9 = new png("STRING", 8, 8, 1, grgVar6);
        grg grgVar7 = grg.MESSAGE;
        png pngVar10 = new png("MESSAGE", 9, 9, 1, grgVar7);
        b = pngVar10;
        grg grgVar8 = grg.BYTE_STRING;
        png pngVar11 = new png("BYTES", 10, 10, 1, grgVar8);
        png pngVar12 = new png("UINT32", 11, 11, 1, grgVar4);
        grg grgVar9 = grg.ENUM;
        png pngVar13 = new png("ENUM", 12, 12, 1, grgVar9);
        c = pngVar13;
        png pngVar14 = new png("SFIXED32", 13, 13, 1, grgVar4);
        png pngVar15 = new png("SFIXED64", 14, 14, 1, grgVar3);
        png pngVar16 = new png("SINT32", 15, 15, 1, grgVar4);
        png pngVar17 = new png("SINT64", 16, 16, 1, grgVar3);
        png pngVar18 = new png("GROUP", 17, 17, 1, grgVar7);
        d = pngVar18;
        png pngVar19 = new png("DOUBLE_LIST", 18, 18, 2, grgVar);
        e = pngVar19;
        png pngVar20 = new png("FLOAT_LIST", 19, 19, 2, grgVar2);
        png pngVar21 = new png("INT64_LIST", 20, 20, 2, grgVar3);
        png pngVar22 = new png("UINT64_LIST", 21, 21, 2, grgVar3);
        png pngVar23 = new png("INT32_LIST", 22, 22, 2, grgVar4);
        png pngVar24 = new png("FIXED64_LIST", 23, 23, 2, grgVar3);
        png pngVar25 = new png("FIXED32_LIST", 24, 24, 2, grgVar4);
        png pngVar26 = new png("BOOL_LIST", 25, 25, 2, grgVar5);
        png pngVar27 = new png("STRING_LIST", 26, 26, 2, grgVar6);
        png pngVar28 = new png("MESSAGE_LIST", 27, 27, 2, grgVar7);
        f = pngVar28;
        png pngVar29 = new png("BYTES_LIST", 28, 28, 2, grgVar8);
        png pngVar30 = new png("UINT32_LIST", 29, 29, 2, grgVar4);
        png pngVar31 = new png("ENUM_LIST", 30, 30, 2, grgVar9);
        h = pngVar31;
        png pngVar32 = new png("SFIXED32_LIST", 31, 31, 2, grgVar4);
        png pngVar33 = new png("SFIXED64_LIST", 32, 32, 2, grgVar3);
        png pngVar34 = new png("SINT32_LIST", 33, 33, 2, grgVar4);
        png pngVar35 = new png("SINT64_LIST", 34, 34, 2, grgVar3);
        png pngVar36 = new png("DOUBLE_LIST_PACKED", 35, 35, 3, grgVar);
        png pngVar37 = new png("FLOAT_LIST_PACKED", 36, 36, 3, grgVar2);
        png pngVar38 = new png("INT64_LIST_PACKED", 37, 37, 3, grgVar3);
        png pngVar39 = new png("UINT64_LIST_PACKED", 38, 38, 3, grgVar3);
        png pngVar40 = new png("INT32_LIST_PACKED", 39, 39, 3, grgVar4);
        png pngVar41 = new png("FIXED64_LIST_PACKED", 40, 40, 3, grgVar3);
        png pngVar42 = new png("FIXED32_LIST_PACKED", 41, 41, 3, grgVar4);
        png pngVar43 = new png("BOOL_LIST_PACKED", 42, 42, 3, grgVar5);
        png pngVar44 = new png("UINT32_LIST_PACKED", 43, 43, 3, grgVar4);
        png pngVar45 = new png("ENUM_LIST_PACKED", 44, 44, 3, grgVar9);
        n = pngVar45;
        png pngVar46 = new png("SFIXED32_LIST_PACKED", 45, 45, 3, grgVar4);
        png pngVar47 = new png("SFIXED64_LIST_PACKED", 46, 46, 3, grgVar3);
        png pngVar48 = new png("SINT32_LIST_PACKED", 47, 47, 3, grgVar4);
        png pngVar49 = new png("SINT64_LIST_PACKED", 48, 48, 3, grgVar3);
        png pngVar50 = new png("GROUP_LIST", 49, 49, 2, grgVar7);
        r = pngVar50;
        png pngVar51 = new png("MAP", 50, 50, 4, grg.VOID);
        s = pngVar51;
        x = new png[]{pngVar, pngVar2, pngVar3, pngVar4, pngVar5, pngVar6, pngVar7, pngVar8, pngVar9, pngVar10, pngVar11, pngVar12, pngVar13, pngVar14, pngVar15, pngVar16, pngVar17, pngVar18, pngVar19, pngVar20, pngVar21, pngVar22, pngVar23, pngVar24, pngVar25, pngVar26, pngVar27, pngVar28, pngVar29, pngVar30, pngVar31, pngVar32, pngVar33, pngVar34, pngVar35, pngVar36, pngVar37, pngVar38, pngVar39, pngVar40, pngVar41, pngVar42, pngVar43, pngVar44, pngVar45, pngVar46, pngVar47, pngVar48, pngVar49, pngVar50, pngVar51};
        png[] values = values();
        w = new png[values.length];
        for (png pngVar52 : values) {
            w[pngVar52.a] = pngVar52;
        }
    }

    public png(String str, int i, int i2, int i3, grg grgVar) {
        this.a = i2;
        int i4 = wng.a[nu8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = grgVar.a;
        }
        if (i3 == 1) {
            int i5 = wng.b[grgVar.ordinal()];
        }
    }

    public static png[] values() {
        return (png[]) x.clone();
    }
}
