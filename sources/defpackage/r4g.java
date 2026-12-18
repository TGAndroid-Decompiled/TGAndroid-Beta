package defpackage;
public final class r4g {
    public static final r4g b;
    public static final r4g c;
    public static final r4g[] d;
    public static final r4g[] e;
    public final byte a;
    r4g EF0;

    static {
        m5g m5gVar = m5g.DOUBLE;
        r4g r4gVar = new r4g("DOUBLE", 0, 0, 1, m5gVar);
        m5g m5gVar2 = m5g.FLOAT;
        r4g r4gVar2 = new r4g("FLOAT", 1, 1, 1, m5gVar2);
        m5g m5gVar3 = m5g.LONG;
        r4g r4gVar3 = new r4g("INT64", 2, 2, 1, m5gVar3);
        r4g r4gVar4 = new r4g("UINT64", 3, 3, 1, m5gVar3);
        m5g m5gVar4 = m5g.INT;
        r4g r4gVar5 = new r4g("INT32", 4, 4, 1, m5gVar4);
        r4g r4gVar6 = new r4g("FIXED64", 5, 5, 1, m5gVar3);
        r4g r4gVar7 = new r4g("FIXED32", 6, 6, 1, m5gVar4);
        m5g m5gVar5 = m5g.BOOLEAN;
        r4g r4gVar8 = new r4g("BOOL", 7, 7, 1, m5gVar5);
        m5g m5gVar6 = m5g.STRING;
        r4g r4gVar9 = new r4g("STRING", 8, 8, 1, m5gVar6);
        m5g m5gVar7 = m5g.MESSAGE;
        r4g r4gVar10 = new r4g("MESSAGE", 9, 9, 1, m5gVar7);
        m5g m5gVar8 = m5g.BYTE_STRING;
        r4g r4gVar11 = new r4g("BYTES", 10, 10, 1, m5gVar8);
        r4g r4gVar12 = new r4g("UINT32", 11, 11, 1, m5gVar4);
        m5g m5gVar9 = m5g.ENUM;
        r4g r4gVar13 = new r4g("ENUM", 12, 12, 1, m5gVar9);
        r4g r4gVar14 = new r4g("SFIXED32", 13, 13, 1, m5gVar4);
        r4g r4gVar15 = new r4g("SFIXED64", 14, 14, 1, m5gVar3);
        r4g r4gVar16 = new r4g("SINT32", 15, 15, 1, m5gVar4);
        r4g r4gVar17 = new r4g("SINT64", 16, 16, 1, m5gVar3);
        r4g r4gVar18 = new r4g("GROUP", 17, 17, 1, m5gVar7);
        r4g r4gVar19 = new r4g("DOUBLE_LIST", 18, 18, 2, m5gVar);
        r4g r4gVar20 = new r4g("FLOAT_LIST", 19, 19, 2, m5gVar2);
        r4g r4gVar21 = new r4g("INT64_LIST", 20, 20, 2, m5gVar3);
        r4g r4gVar22 = new r4g("UINT64_LIST", 21, 21, 2, m5gVar3);
        r4g r4gVar23 = new r4g("INT32_LIST", 22, 22, 2, m5gVar4);
        r4g r4gVar24 = new r4g("FIXED64_LIST", 23, 23, 2, m5gVar3);
        r4g r4gVar25 = new r4g("FIXED32_LIST", 24, 24, 2, m5gVar4);
        r4g r4gVar26 = new r4g("BOOL_LIST", 25, 25, 2, m5gVar5);
        r4g r4gVar27 = new r4g("STRING_LIST", 26, 26, 2, m5gVar6);
        r4g r4gVar28 = new r4g("MESSAGE_LIST", 27, 27, 2, m5gVar7);
        r4g r4gVar29 = new r4g("BYTES_LIST", 28, 28, 2, m5gVar8);
        r4g r4gVar30 = new r4g("UINT32_LIST", 29, 29, 2, m5gVar4);
        r4g r4gVar31 = new r4g("ENUM_LIST", 30, 30, 2, m5gVar9);
        r4g r4gVar32 = new r4g("SFIXED32_LIST", 31, 31, 2, m5gVar4);
        r4g r4gVar33 = new r4g("SFIXED64_LIST", 32, 32, 2, m5gVar3);
        r4g r4gVar34 = new r4g("SINT32_LIST", 33, 33, 2, m5gVar4);
        r4g r4gVar35 = new r4g("SINT64_LIST", 34, 34, 2, m5gVar3);
        r4g r4gVar36 = new r4g("DOUBLE_LIST_PACKED", 35, 35, 3, m5gVar);
        b = r4gVar36;
        r4g r4gVar37 = new r4g("FLOAT_LIST_PACKED", 36, 36, 3, m5gVar2);
        r4g r4gVar38 = new r4g("INT64_LIST_PACKED", 37, 37, 3, m5gVar3);
        r4g r4gVar39 = new r4g("UINT64_LIST_PACKED", 38, 38, 3, m5gVar3);
        r4g r4gVar40 = new r4g("INT32_LIST_PACKED", 39, 39, 3, m5gVar4);
        r4g r4gVar41 = new r4g("FIXED64_LIST_PACKED", 40, 40, 3, m5gVar3);
        r4g r4gVar42 = new r4g("FIXED32_LIST_PACKED", 41, 41, 3, m5gVar4);
        r4g r4gVar43 = new r4g("BOOL_LIST_PACKED", 42, 42, 3, m5gVar5);
        r4g r4gVar44 = new r4g("UINT32_LIST_PACKED", 43, 43, 3, m5gVar4);
        r4g r4gVar45 = new r4g("ENUM_LIST_PACKED", 44, 44, 3, m5gVar9);
        r4g r4gVar46 = new r4g("SFIXED32_LIST_PACKED", 45, 45, 3, m5gVar4);
        r4g r4gVar47 = new r4g("SFIXED64_LIST_PACKED", 46, 46, 3, m5gVar3);
        r4g r4gVar48 = new r4g("SINT32_LIST_PACKED", 47, 47, 3, m5gVar4);
        r4g r4gVar49 = new r4g("SINT64_LIST_PACKED", 48, 48, 3, m5gVar3);
        c = r4gVar49;
        e = new r4g[]{r4gVar, r4gVar2, r4gVar3, r4gVar4, r4gVar5, r4gVar6, r4gVar7, r4gVar8, r4gVar9, r4gVar10, r4gVar11, r4gVar12, r4gVar13, r4gVar14, r4gVar15, r4gVar16, r4gVar17, r4gVar18, r4gVar19, r4gVar20, r4gVar21, r4gVar22, r4gVar23, r4gVar24, r4gVar25, r4gVar26, r4gVar27, r4gVar28, r4gVar29, r4gVar30, r4gVar31, r4gVar32, r4gVar33, r4gVar34, r4gVar35, r4gVar36, r4gVar37, r4gVar38, r4gVar39, r4gVar40, r4gVar41, r4gVar42, r4gVar43, r4gVar44, r4gVar45, r4gVar46, r4gVar47, r4gVar48, r4gVar49, new r4g("GROUP_LIST", 49, 49, 2, m5gVar7), new r4g("MAP", 50, 50, 4, m5g.VOID)};
        r4g[] values = values();
        d = new r4g[values.length];
        for (r4g r4gVar50 : values) {
            d[r4gVar50.a] = r4gVar50;
        }
    }

    public r4g(String str, int i, int i2, int i3, m5g m5gVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = m5gVar.a;
            }
        } else {
            Class cls2 = m5gVar.a;
        }
        if (i3 == 1) {
            m5g m5gVar2 = m5g.VOID;
            m5gVar.ordinal();
        }
    }

    public static r4g[] values() {
        return (r4g[]) e.clone();
    }
}
