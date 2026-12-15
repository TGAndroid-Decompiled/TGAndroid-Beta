package defpackage;
public final class ixd {
    public static final ixd b;
    public static final ixd c;
    public static final ixd d;
    public static final ixd e;
    public static final ixd f;
    public static final ixd h;
    public static final ixd n;
    public static final ixd r;
    public static final ixd s;
    public static final ixd[] w;
    public static final ixd[] x;
    public final byte a;
    ixd EF0;

    static {
        a1e a1eVar = a1e.DOUBLE;
        ixd ixdVar = new ixd("DOUBLE", 0, 0, 1, a1eVar);
        a1e a1eVar2 = a1e.FLOAT;
        ixd ixdVar2 = new ixd("FLOAT", 1, 1, 1, a1eVar2);
        a1e a1eVar3 = a1e.LONG;
        ixd ixdVar3 = new ixd("INT64", 2, 2, 1, a1eVar3);
        ixd ixdVar4 = new ixd("UINT64", 3, 3, 1, a1eVar3);
        a1e a1eVar4 = a1e.INT;
        ixd ixdVar5 = new ixd("INT32", 4, 4, 1, a1eVar4);
        ixd ixdVar6 = new ixd("FIXED64", 5, 5, 1, a1eVar3);
        ixd ixdVar7 = new ixd("FIXED32", 6, 6, 1, a1eVar4);
        a1e a1eVar5 = a1e.BOOLEAN;
        ixd ixdVar8 = new ixd("BOOL", 7, 7, 1, a1eVar5);
        a1e a1eVar6 = a1e.STRING;
        ixd ixdVar9 = new ixd("STRING", 8, 8, 1, a1eVar6);
        a1e a1eVar7 = a1e.MESSAGE;
        ixd ixdVar10 = new ixd("MESSAGE", 9, 9, 1, a1eVar7);
        b = ixdVar10;
        a1e a1eVar8 = a1e.BYTE_STRING;
        ixd ixdVar11 = new ixd("BYTES", 10, 10, 1, a1eVar8);
        ixd ixdVar12 = new ixd("UINT32", 11, 11, 1, a1eVar4);
        a1e a1eVar9 = a1e.ENUM;
        ixd ixdVar13 = new ixd("ENUM", 12, 12, 1, a1eVar9);
        c = ixdVar13;
        ixd ixdVar14 = new ixd("SFIXED32", 13, 13, 1, a1eVar4);
        ixd ixdVar15 = new ixd("SFIXED64", 14, 14, 1, a1eVar3);
        ixd ixdVar16 = new ixd("SINT32", 15, 15, 1, a1eVar4);
        ixd ixdVar17 = new ixd("SINT64", 16, 16, 1, a1eVar3);
        ixd ixdVar18 = new ixd("GROUP", 17, 17, 1, a1eVar7);
        d = ixdVar18;
        ixd ixdVar19 = new ixd("DOUBLE_LIST", 18, 18, 2, a1eVar);
        e = ixdVar19;
        ixd ixdVar20 = new ixd("FLOAT_LIST", 19, 19, 2, a1eVar2);
        ixd ixdVar21 = new ixd("INT64_LIST", 20, 20, 2, a1eVar3);
        ixd ixdVar22 = new ixd("UINT64_LIST", 21, 21, 2, a1eVar3);
        ixd ixdVar23 = new ixd("INT32_LIST", 22, 22, 2, a1eVar4);
        ixd ixdVar24 = new ixd("FIXED64_LIST", 23, 23, 2, a1eVar3);
        ixd ixdVar25 = new ixd("FIXED32_LIST", 24, 24, 2, a1eVar4);
        ixd ixdVar26 = new ixd("BOOL_LIST", 25, 25, 2, a1eVar5);
        ixd ixdVar27 = new ixd("STRING_LIST", 26, 26, 2, a1eVar6);
        ixd ixdVar28 = new ixd("MESSAGE_LIST", 27, 27, 2, a1eVar7);
        f = ixdVar28;
        ixd ixdVar29 = new ixd("BYTES_LIST", 28, 28, 2, a1eVar8);
        ixd ixdVar30 = new ixd("UINT32_LIST", 29, 29, 2, a1eVar4);
        ixd ixdVar31 = new ixd("ENUM_LIST", 30, 30, 2, a1eVar9);
        h = ixdVar31;
        ixd ixdVar32 = new ixd("SFIXED32_LIST", 31, 31, 2, a1eVar4);
        ixd ixdVar33 = new ixd("SFIXED64_LIST", 32, 32, 2, a1eVar3);
        ixd ixdVar34 = new ixd("SINT32_LIST", 33, 33, 2, a1eVar4);
        ixd ixdVar35 = new ixd("SINT64_LIST", 34, 34, 2, a1eVar3);
        ixd ixdVar36 = new ixd("DOUBLE_LIST_PACKED", 35, 35, 3, a1eVar);
        ixd ixdVar37 = new ixd("FLOAT_LIST_PACKED", 36, 36, 3, a1eVar2);
        ixd ixdVar38 = new ixd("INT64_LIST_PACKED", 37, 37, 3, a1eVar3);
        ixd ixdVar39 = new ixd("UINT64_LIST_PACKED", 38, 38, 3, a1eVar3);
        ixd ixdVar40 = new ixd("INT32_LIST_PACKED", 39, 39, 3, a1eVar4);
        ixd ixdVar41 = new ixd("FIXED64_LIST_PACKED", 40, 40, 3, a1eVar3);
        ixd ixdVar42 = new ixd("FIXED32_LIST_PACKED", 41, 41, 3, a1eVar4);
        ixd ixdVar43 = new ixd("BOOL_LIST_PACKED", 42, 42, 3, a1eVar5);
        ixd ixdVar44 = new ixd("UINT32_LIST_PACKED", 43, 43, 3, a1eVar4);
        ixd ixdVar45 = new ixd("ENUM_LIST_PACKED", 44, 44, 3, a1eVar9);
        n = ixdVar45;
        ixd ixdVar46 = new ixd("SFIXED32_LIST_PACKED", 45, 45, 3, a1eVar4);
        ixd ixdVar47 = new ixd("SFIXED64_LIST_PACKED", 46, 46, 3, a1eVar3);
        ixd ixdVar48 = new ixd("SINT32_LIST_PACKED", 47, 47, 3, a1eVar4);
        ixd ixdVar49 = new ixd("SINT64_LIST_PACKED", 48, 48, 3, a1eVar3);
        ixd ixdVar50 = new ixd("GROUP_LIST", 49, 49, 2, a1eVar7);
        r = ixdVar50;
        ixd ixdVar51 = new ixd("MAP", 50, 50, 4, a1e.VOID);
        s = ixdVar51;
        x = new ixd[]{ixdVar, ixdVar2, ixdVar3, ixdVar4, ixdVar5, ixdVar6, ixdVar7, ixdVar8, ixdVar9, ixdVar10, ixdVar11, ixdVar12, ixdVar13, ixdVar14, ixdVar15, ixdVar16, ixdVar17, ixdVar18, ixdVar19, ixdVar20, ixdVar21, ixdVar22, ixdVar23, ixdVar24, ixdVar25, ixdVar26, ixdVar27, ixdVar28, ixdVar29, ixdVar30, ixdVar31, ixdVar32, ixdVar33, ixdVar34, ixdVar35, ixdVar36, ixdVar37, ixdVar38, ixdVar39, ixdVar40, ixdVar41, ixdVar42, ixdVar43, ixdVar44, ixdVar45, ixdVar46, ixdVar47, ixdVar48, ixdVar49, ixdVar50, ixdVar51};
        ixd[] values = values();
        w = new ixd[values.length];
        for (ixd ixdVar52 : values) {
            w[ixdVar52.a] = ixdVar52;
        }
    }

    public ixd(String str, int i, int i2, int i3, a1e a1eVar) {
        this.a = i2;
        int i4 = pxd.a[dt8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = a1eVar.a;
        }
        if (i3 == 1) {
            int i5 = pxd.b[a1eVar.ordinal()];
        }
    }

    public static ixd[] values() {
        return (ixd[]) x.clone();
    }
}
