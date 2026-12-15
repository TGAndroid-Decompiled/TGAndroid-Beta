package defpackage;
public final class gxd {
    public static final gxd b;
    public static final gxd c;
    public static final gxd d;
    public static final gxd e;
    public static final gxd f;
    public static final gxd h;
    public static final gxd n;
    public static final gxd r;
    public static final gxd s;
    public static final gxd[] w;
    public static final gxd[] x;
    public final byte a;
    gxd EF0;

    static {
        y0e y0eVar = y0e.DOUBLE;
        gxd gxdVar = new gxd("DOUBLE", 0, 0, 1, y0eVar);
        y0e y0eVar2 = y0e.FLOAT;
        gxd gxdVar2 = new gxd("FLOAT", 1, 1, 1, y0eVar2);
        y0e y0eVar3 = y0e.LONG;
        gxd gxdVar3 = new gxd("INT64", 2, 2, 1, y0eVar3);
        gxd gxdVar4 = new gxd("UINT64", 3, 3, 1, y0eVar3);
        y0e y0eVar4 = y0e.INT;
        gxd gxdVar5 = new gxd("INT32", 4, 4, 1, y0eVar4);
        gxd gxdVar6 = new gxd("FIXED64", 5, 5, 1, y0eVar3);
        gxd gxdVar7 = new gxd("FIXED32", 6, 6, 1, y0eVar4);
        y0e y0eVar5 = y0e.BOOLEAN;
        gxd gxdVar8 = new gxd("BOOL", 7, 7, 1, y0eVar5);
        y0e y0eVar6 = y0e.STRING;
        gxd gxdVar9 = new gxd("STRING", 8, 8, 1, y0eVar6);
        y0e y0eVar7 = y0e.MESSAGE;
        gxd gxdVar10 = new gxd("MESSAGE", 9, 9, 1, y0eVar7);
        b = gxdVar10;
        y0e y0eVar8 = y0e.BYTE_STRING;
        gxd gxdVar11 = new gxd("BYTES", 10, 10, 1, y0eVar8);
        gxd gxdVar12 = new gxd("UINT32", 11, 11, 1, y0eVar4);
        y0e y0eVar9 = y0e.ENUM;
        gxd gxdVar13 = new gxd("ENUM", 12, 12, 1, y0eVar9);
        c = gxdVar13;
        gxd gxdVar14 = new gxd("SFIXED32", 13, 13, 1, y0eVar4);
        gxd gxdVar15 = new gxd("SFIXED64", 14, 14, 1, y0eVar3);
        gxd gxdVar16 = new gxd("SINT32", 15, 15, 1, y0eVar4);
        gxd gxdVar17 = new gxd("SINT64", 16, 16, 1, y0eVar3);
        gxd gxdVar18 = new gxd("GROUP", 17, 17, 1, y0eVar7);
        d = gxdVar18;
        gxd gxdVar19 = new gxd("DOUBLE_LIST", 18, 18, 2, y0eVar);
        e = gxdVar19;
        gxd gxdVar20 = new gxd("FLOAT_LIST", 19, 19, 2, y0eVar2);
        gxd gxdVar21 = new gxd("INT64_LIST", 20, 20, 2, y0eVar3);
        gxd gxdVar22 = new gxd("UINT64_LIST", 21, 21, 2, y0eVar3);
        gxd gxdVar23 = new gxd("INT32_LIST", 22, 22, 2, y0eVar4);
        gxd gxdVar24 = new gxd("FIXED64_LIST", 23, 23, 2, y0eVar3);
        gxd gxdVar25 = new gxd("FIXED32_LIST", 24, 24, 2, y0eVar4);
        gxd gxdVar26 = new gxd("BOOL_LIST", 25, 25, 2, y0eVar5);
        gxd gxdVar27 = new gxd("STRING_LIST", 26, 26, 2, y0eVar6);
        gxd gxdVar28 = new gxd("MESSAGE_LIST", 27, 27, 2, y0eVar7);
        f = gxdVar28;
        gxd gxdVar29 = new gxd("BYTES_LIST", 28, 28, 2, y0eVar8);
        gxd gxdVar30 = new gxd("UINT32_LIST", 29, 29, 2, y0eVar4);
        gxd gxdVar31 = new gxd("ENUM_LIST", 30, 30, 2, y0eVar9);
        h = gxdVar31;
        gxd gxdVar32 = new gxd("SFIXED32_LIST", 31, 31, 2, y0eVar4);
        gxd gxdVar33 = new gxd("SFIXED64_LIST", 32, 32, 2, y0eVar3);
        gxd gxdVar34 = new gxd("SINT32_LIST", 33, 33, 2, y0eVar4);
        gxd gxdVar35 = new gxd("SINT64_LIST", 34, 34, 2, y0eVar3);
        gxd gxdVar36 = new gxd("DOUBLE_LIST_PACKED", 35, 35, 3, y0eVar);
        gxd gxdVar37 = new gxd("FLOAT_LIST_PACKED", 36, 36, 3, y0eVar2);
        gxd gxdVar38 = new gxd("INT64_LIST_PACKED", 37, 37, 3, y0eVar3);
        gxd gxdVar39 = new gxd("UINT64_LIST_PACKED", 38, 38, 3, y0eVar3);
        gxd gxdVar40 = new gxd("INT32_LIST_PACKED", 39, 39, 3, y0eVar4);
        gxd gxdVar41 = new gxd("FIXED64_LIST_PACKED", 40, 40, 3, y0eVar3);
        gxd gxdVar42 = new gxd("FIXED32_LIST_PACKED", 41, 41, 3, y0eVar4);
        gxd gxdVar43 = new gxd("BOOL_LIST_PACKED", 42, 42, 3, y0eVar5);
        gxd gxdVar44 = new gxd("UINT32_LIST_PACKED", 43, 43, 3, y0eVar4);
        gxd gxdVar45 = new gxd("ENUM_LIST_PACKED", 44, 44, 3, y0eVar9);
        n = gxdVar45;
        gxd gxdVar46 = new gxd("SFIXED32_LIST_PACKED", 45, 45, 3, y0eVar4);
        gxd gxdVar47 = new gxd("SFIXED64_LIST_PACKED", 46, 46, 3, y0eVar3);
        gxd gxdVar48 = new gxd("SINT32_LIST_PACKED", 47, 47, 3, y0eVar4);
        gxd gxdVar49 = new gxd("SINT64_LIST_PACKED", 48, 48, 3, y0eVar3);
        gxd gxdVar50 = new gxd("GROUP_LIST", 49, 49, 2, y0eVar7);
        r = gxdVar50;
        gxd gxdVar51 = new gxd("MAP", 50, 50, 4, y0e.VOID);
        s = gxdVar51;
        x = new gxd[]{gxdVar, gxdVar2, gxdVar3, gxdVar4, gxdVar5, gxdVar6, gxdVar7, gxdVar8, gxdVar9, gxdVar10, gxdVar11, gxdVar12, gxdVar13, gxdVar14, gxdVar15, gxdVar16, gxdVar17, gxdVar18, gxdVar19, gxdVar20, gxdVar21, gxdVar22, gxdVar23, gxdVar24, gxdVar25, gxdVar26, gxdVar27, gxdVar28, gxdVar29, gxdVar30, gxdVar31, gxdVar32, gxdVar33, gxdVar34, gxdVar35, gxdVar36, gxdVar37, gxdVar38, gxdVar39, gxdVar40, gxdVar41, gxdVar42, gxdVar43, gxdVar44, gxdVar45, gxdVar46, gxdVar47, gxdVar48, gxdVar49, gxdVar50, gxdVar51};
        gxd[] values = values();
        w = new gxd[values.length];
        for (gxd gxdVar52 : values) {
            w[gxdVar52.a] = gxdVar52;
        }
    }

    public gxd(String str, int i, int i2, int i3, y0e y0eVar) {
        this.a = i2;
        int i4 = nxd.a[ct8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = y0eVar.a;
        }
        if (i3 == 1) {
            int i5 = nxd.b[y0eVar.ordinal()];
        }
    }

    public static gxd[] values() {
        return (gxd[]) x.clone();
    }
}
