package defpackage;
public final class vjg {
    public static final vjg b;
    public static final vjg c;
    public static final vjg d;
    public static final vjg e;
    public static final vjg f;
    public static final vjg h;
    public static final vjg n;
    public static final vjg r;
    public static final vjg s;
    public static final vjg[] w;
    public static final vjg[] x;
    public final byte a;
    vjg EF0;

    static {
        mng mngVar = mng.DOUBLE;
        vjg vjgVar = new vjg("DOUBLE", 0, 0, 1, mngVar);
        mng mngVar2 = mng.FLOAT;
        vjg vjgVar2 = new vjg("FLOAT", 1, 1, 1, mngVar2);
        mng mngVar3 = mng.LONG;
        vjg vjgVar3 = new vjg("INT64", 2, 2, 1, mngVar3);
        vjg vjgVar4 = new vjg("UINT64", 3, 3, 1, mngVar3);
        mng mngVar4 = mng.INT;
        vjg vjgVar5 = new vjg("INT32", 4, 4, 1, mngVar4);
        vjg vjgVar6 = new vjg("FIXED64", 5, 5, 1, mngVar3);
        vjg vjgVar7 = new vjg("FIXED32", 6, 6, 1, mngVar4);
        mng mngVar5 = mng.BOOLEAN;
        vjg vjgVar8 = new vjg("BOOL", 7, 7, 1, mngVar5);
        mng mngVar6 = mng.STRING;
        vjg vjgVar9 = new vjg("STRING", 8, 8, 1, mngVar6);
        mng mngVar7 = mng.MESSAGE;
        vjg vjgVar10 = new vjg("MESSAGE", 9, 9, 1, mngVar7);
        b = vjgVar10;
        mng mngVar8 = mng.BYTE_STRING;
        vjg vjgVar11 = new vjg("BYTES", 10, 10, 1, mngVar8);
        vjg vjgVar12 = new vjg("UINT32", 11, 11, 1, mngVar4);
        mng mngVar9 = mng.ENUM;
        vjg vjgVar13 = new vjg("ENUM", 12, 12, 1, mngVar9);
        c = vjgVar13;
        vjg vjgVar14 = new vjg("SFIXED32", 13, 13, 1, mngVar4);
        vjg vjgVar15 = new vjg("SFIXED64", 14, 14, 1, mngVar3);
        vjg vjgVar16 = new vjg("SINT32", 15, 15, 1, mngVar4);
        vjg vjgVar17 = new vjg("SINT64", 16, 16, 1, mngVar3);
        vjg vjgVar18 = new vjg("GROUP", 17, 17, 1, mngVar7);
        d = vjgVar18;
        vjg vjgVar19 = new vjg("DOUBLE_LIST", 18, 18, 2, mngVar);
        e = vjgVar19;
        vjg vjgVar20 = new vjg("FLOAT_LIST", 19, 19, 2, mngVar2);
        vjg vjgVar21 = new vjg("INT64_LIST", 20, 20, 2, mngVar3);
        vjg vjgVar22 = new vjg("UINT64_LIST", 21, 21, 2, mngVar3);
        vjg vjgVar23 = new vjg("INT32_LIST", 22, 22, 2, mngVar4);
        vjg vjgVar24 = new vjg("FIXED64_LIST", 23, 23, 2, mngVar3);
        vjg vjgVar25 = new vjg("FIXED32_LIST", 24, 24, 2, mngVar4);
        vjg vjgVar26 = new vjg("BOOL_LIST", 25, 25, 2, mngVar5);
        vjg vjgVar27 = new vjg("STRING_LIST", 26, 26, 2, mngVar6);
        vjg vjgVar28 = new vjg("MESSAGE_LIST", 27, 27, 2, mngVar7);
        f = vjgVar28;
        vjg vjgVar29 = new vjg("BYTES_LIST", 28, 28, 2, mngVar8);
        vjg vjgVar30 = new vjg("UINT32_LIST", 29, 29, 2, mngVar4);
        vjg vjgVar31 = new vjg("ENUM_LIST", 30, 30, 2, mngVar9);
        h = vjgVar31;
        vjg vjgVar32 = new vjg("SFIXED32_LIST", 31, 31, 2, mngVar4);
        vjg vjgVar33 = new vjg("SFIXED64_LIST", 32, 32, 2, mngVar3);
        vjg vjgVar34 = new vjg("SINT32_LIST", 33, 33, 2, mngVar4);
        vjg vjgVar35 = new vjg("SINT64_LIST", 34, 34, 2, mngVar3);
        vjg vjgVar36 = new vjg("DOUBLE_LIST_PACKED", 35, 35, 3, mngVar);
        vjg vjgVar37 = new vjg("FLOAT_LIST_PACKED", 36, 36, 3, mngVar2);
        vjg vjgVar38 = new vjg("INT64_LIST_PACKED", 37, 37, 3, mngVar3);
        vjg vjgVar39 = new vjg("UINT64_LIST_PACKED", 38, 38, 3, mngVar3);
        vjg vjgVar40 = new vjg("INT32_LIST_PACKED", 39, 39, 3, mngVar4);
        vjg vjgVar41 = new vjg("FIXED64_LIST_PACKED", 40, 40, 3, mngVar3);
        vjg vjgVar42 = new vjg("FIXED32_LIST_PACKED", 41, 41, 3, mngVar4);
        vjg vjgVar43 = new vjg("BOOL_LIST_PACKED", 42, 42, 3, mngVar5);
        vjg vjgVar44 = new vjg("UINT32_LIST_PACKED", 43, 43, 3, mngVar4);
        vjg vjgVar45 = new vjg("ENUM_LIST_PACKED", 44, 44, 3, mngVar9);
        n = vjgVar45;
        vjg vjgVar46 = new vjg("SFIXED32_LIST_PACKED", 45, 45, 3, mngVar4);
        vjg vjgVar47 = new vjg("SFIXED64_LIST_PACKED", 46, 46, 3, mngVar3);
        vjg vjgVar48 = new vjg("SINT32_LIST_PACKED", 47, 47, 3, mngVar4);
        vjg vjgVar49 = new vjg("SINT64_LIST_PACKED", 48, 48, 3, mngVar3);
        vjg vjgVar50 = new vjg("GROUP_LIST", 49, 49, 2, mngVar7);
        r = vjgVar50;
        vjg vjgVar51 = new vjg("MAP", 50, 50, 4, mng.VOID);
        s = vjgVar51;
        x = new vjg[]{vjgVar, vjgVar2, vjgVar3, vjgVar4, vjgVar5, vjgVar6, vjgVar7, vjgVar8, vjgVar9, vjgVar10, vjgVar11, vjgVar12, vjgVar13, vjgVar14, vjgVar15, vjgVar16, vjgVar17, vjgVar18, vjgVar19, vjgVar20, vjgVar21, vjgVar22, vjgVar23, vjgVar24, vjgVar25, vjgVar26, vjgVar27, vjgVar28, vjgVar29, vjgVar30, vjgVar31, vjgVar32, vjgVar33, vjgVar34, vjgVar35, vjgVar36, vjgVar37, vjgVar38, vjgVar39, vjgVar40, vjgVar41, vjgVar42, vjgVar43, vjgVar44, vjgVar45, vjgVar46, vjgVar47, vjgVar48, vjgVar49, vjgVar50, vjgVar51};
        vjg[] values = values();
        w = new vjg[values.length];
        for (vjg vjgVar52 : values) {
            w[vjgVar52.a] = vjgVar52;
        }
    }

    public vjg(String str, int i, int i2, int i3, mng mngVar) {
        this.a = i2;
        int i4 = ckg.a[vs8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = mngVar.a;
        }
        if (i3 == 1) {
            int i5 = ckg.b[mngVar.ordinal()];
        }
    }

    public static vjg[] values() {
        return (vjg[]) x.clone();
    }
}
