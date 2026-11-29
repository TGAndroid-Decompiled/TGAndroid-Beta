package defpackage;
public final class ppd {
    public static final ppd b;
    public static final ppd c;
    public static final ppd d;
    public static final ppd e;
    public static final ppd f;
    public static final ppd h;
    public static final ppd n;
    public static final ppd r;
    public static final ppd s;
    public static final ppd[] w;
    public static final ppd[] x;
    public final byte a;
    ppd EF0;

    static {
        gtd gtdVar = gtd.DOUBLE;
        ppd ppdVar = new ppd("DOUBLE", 0, 0, 1, gtdVar);
        gtd gtdVar2 = gtd.FLOAT;
        ppd ppdVar2 = new ppd("FLOAT", 1, 1, 1, gtdVar2);
        gtd gtdVar3 = gtd.LONG;
        ppd ppdVar3 = new ppd("INT64", 2, 2, 1, gtdVar3);
        ppd ppdVar4 = new ppd("UINT64", 3, 3, 1, gtdVar3);
        gtd gtdVar4 = gtd.INT;
        ppd ppdVar5 = new ppd("INT32", 4, 4, 1, gtdVar4);
        ppd ppdVar6 = new ppd("FIXED64", 5, 5, 1, gtdVar3);
        ppd ppdVar7 = new ppd("FIXED32", 6, 6, 1, gtdVar4);
        gtd gtdVar5 = gtd.BOOLEAN;
        ppd ppdVar8 = new ppd("BOOL", 7, 7, 1, gtdVar5);
        gtd gtdVar6 = gtd.STRING;
        ppd ppdVar9 = new ppd("STRING", 8, 8, 1, gtdVar6);
        gtd gtdVar7 = gtd.MESSAGE;
        ppd ppdVar10 = new ppd("MESSAGE", 9, 9, 1, gtdVar7);
        b = ppdVar10;
        gtd gtdVar8 = gtd.BYTE_STRING;
        ppd ppdVar11 = new ppd("BYTES", 10, 10, 1, gtdVar8);
        ppd ppdVar12 = new ppd("UINT32", 11, 11, 1, gtdVar4);
        gtd gtdVar9 = gtd.ENUM;
        ppd ppdVar13 = new ppd("ENUM", 12, 12, 1, gtdVar9);
        c = ppdVar13;
        ppd ppdVar14 = new ppd("SFIXED32", 13, 13, 1, gtdVar4);
        ppd ppdVar15 = new ppd("SFIXED64", 14, 14, 1, gtdVar3);
        ppd ppdVar16 = new ppd("SINT32", 15, 15, 1, gtdVar4);
        ppd ppdVar17 = new ppd("SINT64", 16, 16, 1, gtdVar3);
        ppd ppdVar18 = new ppd("GROUP", 17, 17, 1, gtdVar7);
        d = ppdVar18;
        ppd ppdVar19 = new ppd("DOUBLE_LIST", 18, 18, 2, gtdVar);
        e = ppdVar19;
        ppd ppdVar20 = new ppd("FLOAT_LIST", 19, 19, 2, gtdVar2);
        ppd ppdVar21 = new ppd("INT64_LIST", 20, 20, 2, gtdVar3);
        ppd ppdVar22 = new ppd("UINT64_LIST", 21, 21, 2, gtdVar3);
        ppd ppdVar23 = new ppd("INT32_LIST", 22, 22, 2, gtdVar4);
        ppd ppdVar24 = new ppd("FIXED64_LIST", 23, 23, 2, gtdVar3);
        ppd ppdVar25 = new ppd("FIXED32_LIST", 24, 24, 2, gtdVar4);
        ppd ppdVar26 = new ppd("BOOL_LIST", 25, 25, 2, gtdVar5);
        ppd ppdVar27 = new ppd("STRING_LIST", 26, 26, 2, gtdVar6);
        ppd ppdVar28 = new ppd("MESSAGE_LIST", 27, 27, 2, gtdVar7);
        f = ppdVar28;
        ppd ppdVar29 = new ppd("BYTES_LIST", 28, 28, 2, gtdVar8);
        ppd ppdVar30 = new ppd("UINT32_LIST", 29, 29, 2, gtdVar4);
        ppd ppdVar31 = new ppd("ENUM_LIST", 30, 30, 2, gtdVar9);
        h = ppdVar31;
        ppd ppdVar32 = new ppd("SFIXED32_LIST", 31, 31, 2, gtdVar4);
        ppd ppdVar33 = new ppd("SFIXED64_LIST", 32, 32, 2, gtdVar3);
        ppd ppdVar34 = new ppd("SINT32_LIST", 33, 33, 2, gtdVar4);
        ppd ppdVar35 = new ppd("SINT64_LIST", 34, 34, 2, gtdVar3);
        ppd ppdVar36 = new ppd("DOUBLE_LIST_PACKED", 35, 35, 3, gtdVar);
        ppd ppdVar37 = new ppd("FLOAT_LIST_PACKED", 36, 36, 3, gtdVar2);
        ppd ppdVar38 = new ppd("INT64_LIST_PACKED", 37, 37, 3, gtdVar3);
        ppd ppdVar39 = new ppd("UINT64_LIST_PACKED", 38, 38, 3, gtdVar3);
        ppd ppdVar40 = new ppd("INT32_LIST_PACKED", 39, 39, 3, gtdVar4);
        ppd ppdVar41 = new ppd("FIXED64_LIST_PACKED", 40, 40, 3, gtdVar3);
        ppd ppdVar42 = new ppd("FIXED32_LIST_PACKED", 41, 41, 3, gtdVar4);
        ppd ppdVar43 = new ppd("BOOL_LIST_PACKED", 42, 42, 3, gtdVar5);
        ppd ppdVar44 = new ppd("UINT32_LIST_PACKED", 43, 43, 3, gtdVar4);
        ppd ppdVar45 = new ppd("ENUM_LIST_PACKED", 44, 44, 3, gtdVar9);
        n = ppdVar45;
        ppd ppdVar46 = new ppd("SFIXED32_LIST_PACKED", 45, 45, 3, gtdVar4);
        ppd ppdVar47 = new ppd("SFIXED64_LIST_PACKED", 46, 46, 3, gtdVar3);
        ppd ppdVar48 = new ppd("SINT32_LIST_PACKED", 47, 47, 3, gtdVar4);
        ppd ppdVar49 = new ppd("SINT64_LIST_PACKED", 48, 48, 3, gtdVar3);
        ppd ppdVar50 = new ppd("GROUP_LIST", 49, 49, 2, gtdVar7);
        r = ppdVar50;
        ppd ppdVar51 = new ppd("MAP", 50, 50, 4, gtd.VOID);
        s = ppdVar51;
        x = new ppd[]{ppdVar, ppdVar2, ppdVar3, ppdVar4, ppdVar5, ppdVar6, ppdVar7, ppdVar8, ppdVar9, ppdVar10, ppdVar11, ppdVar12, ppdVar13, ppdVar14, ppdVar15, ppdVar16, ppdVar17, ppdVar18, ppdVar19, ppdVar20, ppdVar21, ppdVar22, ppdVar23, ppdVar24, ppdVar25, ppdVar26, ppdVar27, ppdVar28, ppdVar29, ppdVar30, ppdVar31, ppdVar32, ppdVar33, ppdVar34, ppdVar35, ppdVar36, ppdVar37, ppdVar38, ppdVar39, ppdVar40, ppdVar41, ppdVar42, ppdVar43, ppdVar44, ppdVar45, ppdVar46, ppdVar47, ppdVar48, ppdVar49, ppdVar50, ppdVar51};
        ppd[] values = values();
        w = new ppd[values.length];
        for (ppd ppdVar52 : values) {
            w[ppdVar52.a] = ppdVar52;
        }
    }

    public ppd(String str, int i, int i2, int i3, gtd gtdVar) {
        this.a = i2;
        int i4 = wpd.a[um8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = gtdVar.a;
        }
        if (i3 == 1) {
            int i5 = wpd.b[gtdVar.ordinal()];
        }
    }

    public static ppd[] values() {
        return (ppd[]) x.clone();
    }
}
