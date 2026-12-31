package defpackage;
public final class evg {
    public static final evg b;
    public static final evg c;
    public static final evg d;
    public static final evg e;
    public static final evg f;
    public static final evg h;
    public static final evg n;
    public static final evg r;
    public static final evg s;
    public static final evg[] w;
    public static final evg[] x;
    public final byte a;
    evg EF0;

    static {
        uyg uygVar = uyg.DOUBLE;
        evg evgVar = new evg("DOUBLE", 0, 0, 1, uygVar);
        uyg uygVar2 = uyg.FLOAT;
        evg evgVar2 = new evg("FLOAT", 1, 1, 1, uygVar2);
        uyg uygVar3 = uyg.LONG;
        evg evgVar3 = new evg("INT64", 2, 2, 1, uygVar3);
        evg evgVar4 = new evg("UINT64", 3, 3, 1, uygVar3);
        uyg uygVar4 = uyg.INT;
        evg evgVar5 = new evg("INT32", 4, 4, 1, uygVar4);
        evg evgVar6 = new evg("FIXED64", 5, 5, 1, uygVar3);
        evg evgVar7 = new evg("FIXED32", 6, 6, 1, uygVar4);
        uyg uygVar5 = uyg.BOOLEAN;
        evg evgVar8 = new evg("BOOL", 7, 7, 1, uygVar5);
        uyg uygVar6 = uyg.STRING;
        evg evgVar9 = new evg("STRING", 8, 8, 1, uygVar6);
        uyg uygVar7 = uyg.MESSAGE;
        evg evgVar10 = new evg("MESSAGE", 9, 9, 1, uygVar7);
        b = evgVar10;
        uyg uygVar8 = uyg.BYTE_STRING;
        evg evgVar11 = new evg("BYTES", 10, 10, 1, uygVar8);
        evg evgVar12 = new evg("UINT32", 11, 11, 1, uygVar4);
        uyg uygVar9 = uyg.ENUM;
        evg evgVar13 = new evg("ENUM", 12, 12, 1, uygVar9);
        c = evgVar13;
        evg evgVar14 = new evg("SFIXED32", 13, 13, 1, uygVar4);
        evg evgVar15 = new evg("SFIXED64", 14, 14, 1, uygVar3);
        evg evgVar16 = new evg("SINT32", 15, 15, 1, uygVar4);
        evg evgVar17 = new evg("SINT64", 16, 16, 1, uygVar3);
        evg evgVar18 = new evg("GROUP", 17, 17, 1, uygVar7);
        d = evgVar18;
        evg evgVar19 = new evg("DOUBLE_LIST", 18, 18, 2, uygVar);
        e = evgVar19;
        evg evgVar20 = new evg("FLOAT_LIST", 19, 19, 2, uygVar2);
        evg evgVar21 = new evg("INT64_LIST", 20, 20, 2, uygVar3);
        evg evgVar22 = new evg("UINT64_LIST", 21, 21, 2, uygVar3);
        evg evgVar23 = new evg("INT32_LIST", 22, 22, 2, uygVar4);
        evg evgVar24 = new evg("FIXED64_LIST", 23, 23, 2, uygVar3);
        evg evgVar25 = new evg("FIXED32_LIST", 24, 24, 2, uygVar4);
        evg evgVar26 = new evg("BOOL_LIST", 25, 25, 2, uygVar5);
        evg evgVar27 = new evg("STRING_LIST", 26, 26, 2, uygVar6);
        evg evgVar28 = new evg("MESSAGE_LIST", 27, 27, 2, uygVar7);
        f = evgVar28;
        evg evgVar29 = new evg("BYTES_LIST", 28, 28, 2, uygVar8);
        evg evgVar30 = new evg("UINT32_LIST", 29, 29, 2, uygVar4);
        evg evgVar31 = new evg("ENUM_LIST", 30, 30, 2, uygVar9);
        h = evgVar31;
        evg evgVar32 = new evg("SFIXED32_LIST", 31, 31, 2, uygVar4);
        evg evgVar33 = new evg("SFIXED64_LIST", 32, 32, 2, uygVar3);
        evg evgVar34 = new evg("SINT32_LIST", 33, 33, 2, uygVar4);
        evg evgVar35 = new evg("SINT64_LIST", 34, 34, 2, uygVar3);
        evg evgVar36 = new evg("DOUBLE_LIST_PACKED", 35, 35, 3, uygVar);
        evg evgVar37 = new evg("FLOAT_LIST_PACKED", 36, 36, 3, uygVar2);
        evg evgVar38 = new evg("INT64_LIST_PACKED", 37, 37, 3, uygVar3);
        evg evgVar39 = new evg("UINT64_LIST_PACKED", 38, 38, 3, uygVar3);
        evg evgVar40 = new evg("INT32_LIST_PACKED", 39, 39, 3, uygVar4);
        evg evgVar41 = new evg("FIXED64_LIST_PACKED", 40, 40, 3, uygVar3);
        evg evgVar42 = new evg("FIXED32_LIST_PACKED", 41, 41, 3, uygVar4);
        evg evgVar43 = new evg("BOOL_LIST_PACKED", 42, 42, 3, uygVar5);
        evg evgVar44 = new evg("UINT32_LIST_PACKED", 43, 43, 3, uygVar4);
        evg evgVar45 = new evg("ENUM_LIST_PACKED", 44, 44, 3, uygVar9);
        n = evgVar45;
        evg evgVar46 = new evg("SFIXED32_LIST_PACKED", 45, 45, 3, uygVar4);
        evg evgVar47 = new evg("SFIXED64_LIST_PACKED", 46, 46, 3, uygVar3);
        evg evgVar48 = new evg("SINT32_LIST_PACKED", 47, 47, 3, uygVar4);
        evg evgVar49 = new evg("SINT64_LIST_PACKED", 48, 48, 3, uygVar3);
        evg evgVar50 = new evg("GROUP_LIST", 49, 49, 2, uygVar7);
        r = evgVar50;
        evg evgVar51 = new evg("MAP", 50, 50, 4, uyg.VOID);
        s = evgVar51;
        x = new evg[]{evgVar, evgVar2, evgVar3, evgVar4, evgVar5, evgVar6, evgVar7, evgVar8, evgVar9, evgVar10, evgVar11, evgVar12, evgVar13, evgVar14, evgVar15, evgVar16, evgVar17, evgVar18, evgVar19, evgVar20, evgVar21, evgVar22, evgVar23, evgVar24, evgVar25, evgVar26, evgVar27, evgVar28, evgVar29, evgVar30, evgVar31, evgVar32, evgVar33, evgVar34, evgVar35, evgVar36, evgVar37, evgVar38, evgVar39, evgVar40, evgVar41, evgVar42, evgVar43, evgVar44, evgVar45, evgVar46, evgVar47, evgVar48, evgVar49, evgVar50, evgVar51};
        evg[] values = values();
        w = new evg[values.length];
        for (evg evgVar52 : values) {
            w[evgVar52.a] = evgVar52;
        }
    }

    public evg(String str, int i, int i2, int i3, uyg uygVar) {
        this.a = i2;
        int i4 = lvg.a[qp8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = uygVar.a;
        }
        if (i3 == 1) {
            int i5 = lvg.b[uygVar.ordinal()];
        }
    }

    public static evg[] values() {
        return (evg[]) x.clone();
    }
}
