package defpackage;
public final class r7e {
    public static final r7e b;
    public static final r7e c;
    public static final r7e d;
    public static final r7e e;
    public static final r7e f;
    public static final r7e h;
    public static final r7e n;
    public static final r7e r;
    public static final r7e s;
    public static final r7e[] w;
    public static final r7e[] x;
    public final byte a;
    r7e EF0;

    static {
        ibe ibeVar = ibe.DOUBLE;
        r7e r7eVar = new r7e("DOUBLE", 0, 0, 1, ibeVar);
        ibe ibeVar2 = ibe.FLOAT;
        r7e r7eVar2 = new r7e("FLOAT", 1, 1, 1, ibeVar2);
        ibe ibeVar3 = ibe.LONG;
        r7e r7eVar3 = new r7e("INT64", 2, 2, 1, ibeVar3);
        r7e r7eVar4 = new r7e("UINT64", 3, 3, 1, ibeVar3);
        ibe ibeVar4 = ibe.INT;
        r7e r7eVar5 = new r7e("INT32", 4, 4, 1, ibeVar4);
        r7e r7eVar6 = new r7e("FIXED64", 5, 5, 1, ibeVar3);
        r7e r7eVar7 = new r7e("FIXED32", 6, 6, 1, ibeVar4);
        ibe ibeVar5 = ibe.BOOLEAN;
        r7e r7eVar8 = new r7e("BOOL", 7, 7, 1, ibeVar5);
        ibe ibeVar6 = ibe.STRING;
        r7e r7eVar9 = new r7e("STRING", 8, 8, 1, ibeVar6);
        ibe ibeVar7 = ibe.MESSAGE;
        r7e r7eVar10 = new r7e("MESSAGE", 9, 9, 1, ibeVar7);
        b = r7eVar10;
        ibe ibeVar8 = ibe.BYTE_STRING;
        r7e r7eVar11 = new r7e("BYTES", 10, 10, 1, ibeVar8);
        r7e r7eVar12 = new r7e("UINT32", 11, 11, 1, ibeVar4);
        ibe ibeVar9 = ibe.ENUM;
        r7e r7eVar13 = new r7e("ENUM", 12, 12, 1, ibeVar9);
        c = r7eVar13;
        r7e r7eVar14 = new r7e("SFIXED32", 13, 13, 1, ibeVar4);
        r7e r7eVar15 = new r7e("SFIXED64", 14, 14, 1, ibeVar3);
        r7e r7eVar16 = new r7e("SINT32", 15, 15, 1, ibeVar4);
        r7e r7eVar17 = new r7e("SINT64", 16, 16, 1, ibeVar3);
        r7e r7eVar18 = new r7e("GROUP", 17, 17, 1, ibeVar7);
        d = r7eVar18;
        r7e r7eVar19 = new r7e("DOUBLE_LIST", 18, 18, 2, ibeVar);
        e = r7eVar19;
        r7e r7eVar20 = new r7e("FLOAT_LIST", 19, 19, 2, ibeVar2);
        r7e r7eVar21 = new r7e("INT64_LIST", 20, 20, 2, ibeVar3);
        r7e r7eVar22 = new r7e("UINT64_LIST", 21, 21, 2, ibeVar3);
        r7e r7eVar23 = new r7e("INT32_LIST", 22, 22, 2, ibeVar4);
        r7e r7eVar24 = new r7e("FIXED64_LIST", 23, 23, 2, ibeVar3);
        r7e r7eVar25 = new r7e("FIXED32_LIST", 24, 24, 2, ibeVar4);
        r7e r7eVar26 = new r7e("BOOL_LIST", 25, 25, 2, ibeVar5);
        r7e r7eVar27 = new r7e("STRING_LIST", 26, 26, 2, ibeVar6);
        r7e r7eVar28 = new r7e("MESSAGE_LIST", 27, 27, 2, ibeVar7);
        f = r7eVar28;
        r7e r7eVar29 = new r7e("BYTES_LIST", 28, 28, 2, ibeVar8);
        r7e r7eVar30 = new r7e("UINT32_LIST", 29, 29, 2, ibeVar4);
        r7e r7eVar31 = new r7e("ENUM_LIST", 30, 30, 2, ibeVar9);
        h = r7eVar31;
        r7e r7eVar32 = new r7e("SFIXED32_LIST", 31, 31, 2, ibeVar4);
        r7e r7eVar33 = new r7e("SFIXED64_LIST", 32, 32, 2, ibeVar3);
        r7e r7eVar34 = new r7e("SINT32_LIST", 33, 33, 2, ibeVar4);
        r7e r7eVar35 = new r7e("SINT64_LIST", 34, 34, 2, ibeVar3);
        r7e r7eVar36 = new r7e("DOUBLE_LIST_PACKED", 35, 35, 3, ibeVar);
        r7e r7eVar37 = new r7e("FLOAT_LIST_PACKED", 36, 36, 3, ibeVar2);
        r7e r7eVar38 = new r7e("INT64_LIST_PACKED", 37, 37, 3, ibeVar3);
        r7e r7eVar39 = new r7e("UINT64_LIST_PACKED", 38, 38, 3, ibeVar3);
        r7e r7eVar40 = new r7e("INT32_LIST_PACKED", 39, 39, 3, ibeVar4);
        r7e r7eVar41 = new r7e("FIXED64_LIST_PACKED", 40, 40, 3, ibeVar3);
        r7e r7eVar42 = new r7e("FIXED32_LIST_PACKED", 41, 41, 3, ibeVar4);
        r7e r7eVar43 = new r7e("BOOL_LIST_PACKED", 42, 42, 3, ibeVar5);
        r7e r7eVar44 = new r7e("UINT32_LIST_PACKED", 43, 43, 3, ibeVar4);
        r7e r7eVar45 = new r7e("ENUM_LIST_PACKED", 44, 44, 3, ibeVar9);
        n = r7eVar45;
        r7e r7eVar46 = new r7e("SFIXED32_LIST_PACKED", 45, 45, 3, ibeVar4);
        r7e r7eVar47 = new r7e("SFIXED64_LIST_PACKED", 46, 46, 3, ibeVar3);
        r7e r7eVar48 = new r7e("SINT32_LIST_PACKED", 47, 47, 3, ibeVar4);
        r7e r7eVar49 = new r7e("SINT64_LIST_PACKED", 48, 48, 3, ibeVar3);
        r7e r7eVar50 = new r7e("GROUP_LIST", 49, 49, 2, ibeVar7);
        r = r7eVar50;
        r7e r7eVar51 = new r7e("MAP", 50, 50, 4, ibe.VOID);
        s = r7eVar51;
        x = new r7e[]{r7eVar, r7eVar2, r7eVar3, r7eVar4, r7eVar5, r7eVar6, r7eVar7, r7eVar8, r7eVar9, r7eVar10, r7eVar11, r7eVar12, r7eVar13, r7eVar14, r7eVar15, r7eVar16, r7eVar17, r7eVar18, r7eVar19, r7eVar20, r7eVar21, r7eVar22, r7eVar23, r7eVar24, r7eVar25, r7eVar26, r7eVar27, r7eVar28, r7eVar29, r7eVar30, r7eVar31, r7eVar32, r7eVar33, r7eVar34, r7eVar35, r7eVar36, r7eVar37, r7eVar38, r7eVar39, r7eVar40, r7eVar41, r7eVar42, r7eVar43, r7eVar44, r7eVar45, r7eVar46, r7eVar47, r7eVar48, r7eVar49, r7eVar50, r7eVar51};
        r7e[] values = values();
        w = new r7e[values.length];
        for (r7e r7eVar52 : values) {
            w[r7eVar52.a] = r7eVar52;
        }
    }

    public r7e(String str, int i, int i2, int i3, ibe ibeVar) {
        this.a = i2;
        int i4 = y7e.a[wz8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = ibeVar.a;
        }
        if (i3 == 1) {
            int i5 = y7e.b[ibeVar.ordinal()];
        }
    }

    public static r7e[] values() {
        return (r7e[]) x.clone();
    }
}
