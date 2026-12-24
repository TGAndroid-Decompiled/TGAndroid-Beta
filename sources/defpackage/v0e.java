package defpackage;
public final class v0e {
    public static final v0e b;
    public static final v0e c;
    public static final v0e d;
    public static final v0e e;
    public static final v0e f;
    public static final v0e h;
    public static final v0e n;
    public static final v0e r;
    public static final v0e s;
    public static final v0e[] w;
    public static final v0e[] x;
    public final byte a;
    v0e EF0;

    static {
        m4e m4eVar = m4e.DOUBLE;
        v0e v0eVar = new v0e("DOUBLE", 0, 0, 1, m4eVar);
        m4e m4eVar2 = m4e.FLOAT;
        v0e v0eVar2 = new v0e("FLOAT", 1, 1, 1, m4eVar2);
        m4e m4eVar3 = m4e.LONG;
        v0e v0eVar3 = new v0e("INT64", 2, 2, 1, m4eVar3);
        v0e v0eVar4 = new v0e("UINT64", 3, 3, 1, m4eVar3);
        m4e m4eVar4 = m4e.INT;
        v0e v0eVar5 = new v0e("INT32", 4, 4, 1, m4eVar4);
        v0e v0eVar6 = new v0e("FIXED64", 5, 5, 1, m4eVar3);
        v0e v0eVar7 = new v0e("FIXED32", 6, 6, 1, m4eVar4);
        m4e m4eVar5 = m4e.BOOLEAN;
        v0e v0eVar8 = new v0e("BOOL", 7, 7, 1, m4eVar5);
        m4e m4eVar6 = m4e.STRING;
        v0e v0eVar9 = new v0e("STRING", 8, 8, 1, m4eVar6);
        m4e m4eVar7 = m4e.MESSAGE;
        v0e v0eVar10 = new v0e("MESSAGE", 9, 9, 1, m4eVar7);
        b = v0eVar10;
        m4e m4eVar8 = m4e.BYTE_STRING;
        v0e v0eVar11 = new v0e("BYTES", 10, 10, 1, m4eVar8);
        v0e v0eVar12 = new v0e("UINT32", 11, 11, 1, m4eVar4);
        m4e m4eVar9 = m4e.ENUM;
        v0e v0eVar13 = new v0e("ENUM", 12, 12, 1, m4eVar9);
        c = v0eVar13;
        v0e v0eVar14 = new v0e("SFIXED32", 13, 13, 1, m4eVar4);
        v0e v0eVar15 = new v0e("SFIXED64", 14, 14, 1, m4eVar3);
        v0e v0eVar16 = new v0e("SINT32", 15, 15, 1, m4eVar4);
        v0e v0eVar17 = new v0e("SINT64", 16, 16, 1, m4eVar3);
        v0e v0eVar18 = new v0e("GROUP", 17, 17, 1, m4eVar7);
        d = v0eVar18;
        v0e v0eVar19 = new v0e("DOUBLE_LIST", 18, 18, 2, m4eVar);
        e = v0eVar19;
        v0e v0eVar20 = new v0e("FLOAT_LIST", 19, 19, 2, m4eVar2);
        v0e v0eVar21 = new v0e("INT64_LIST", 20, 20, 2, m4eVar3);
        v0e v0eVar22 = new v0e("UINT64_LIST", 21, 21, 2, m4eVar3);
        v0e v0eVar23 = new v0e("INT32_LIST", 22, 22, 2, m4eVar4);
        v0e v0eVar24 = new v0e("FIXED64_LIST", 23, 23, 2, m4eVar3);
        v0e v0eVar25 = new v0e("FIXED32_LIST", 24, 24, 2, m4eVar4);
        v0e v0eVar26 = new v0e("BOOL_LIST", 25, 25, 2, m4eVar5);
        v0e v0eVar27 = new v0e("STRING_LIST", 26, 26, 2, m4eVar6);
        v0e v0eVar28 = new v0e("MESSAGE_LIST", 27, 27, 2, m4eVar7);
        f = v0eVar28;
        v0e v0eVar29 = new v0e("BYTES_LIST", 28, 28, 2, m4eVar8);
        v0e v0eVar30 = new v0e("UINT32_LIST", 29, 29, 2, m4eVar4);
        v0e v0eVar31 = new v0e("ENUM_LIST", 30, 30, 2, m4eVar9);
        h = v0eVar31;
        v0e v0eVar32 = new v0e("SFIXED32_LIST", 31, 31, 2, m4eVar4);
        v0e v0eVar33 = new v0e("SFIXED64_LIST", 32, 32, 2, m4eVar3);
        v0e v0eVar34 = new v0e("SINT32_LIST", 33, 33, 2, m4eVar4);
        v0e v0eVar35 = new v0e("SINT64_LIST", 34, 34, 2, m4eVar3);
        v0e v0eVar36 = new v0e("DOUBLE_LIST_PACKED", 35, 35, 3, m4eVar);
        v0e v0eVar37 = new v0e("FLOAT_LIST_PACKED", 36, 36, 3, m4eVar2);
        v0e v0eVar38 = new v0e("INT64_LIST_PACKED", 37, 37, 3, m4eVar3);
        v0e v0eVar39 = new v0e("UINT64_LIST_PACKED", 38, 38, 3, m4eVar3);
        v0e v0eVar40 = new v0e("INT32_LIST_PACKED", 39, 39, 3, m4eVar4);
        v0e v0eVar41 = new v0e("FIXED64_LIST_PACKED", 40, 40, 3, m4eVar3);
        v0e v0eVar42 = new v0e("FIXED32_LIST_PACKED", 41, 41, 3, m4eVar4);
        v0e v0eVar43 = new v0e("BOOL_LIST_PACKED", 42, 42, 3, m4eVar5);
        v0e v0eVar44 = new v0e("UINT32_LIST_PACKED", 43, 43, 3, m4eVar4);
        v0e v0eVar45 = new v0e("ENUM_LIST_PACKED", 44, 44, 3, m4eVar9);
        n = v0eVar45;
        v0e v0eVar46 = new v0e("SFIXED32_LIST_PACKED", 45, 45, 3, m4eVar4);
        v0e v0eVar47 = new v0e("SFIXED64_LIST_PACKED", 46, 46, 3, m4eVar3);
        v0e v0eVar48 = new v0e("SINT32_LIST_PACKED", 47, 47, 3, m4eVar4);
        v0e v0eVar49 = new v0e("SINT64_LIST_PACKED", 48, 48, 3, m4eVar3);
        v0e v0eVar50 = new v0e("GROUP_LIST", 49, 49, 2, m4eVar7);
        r = v0eVar50;
        v0e v0eVar51 = new v0e("MAP", 50, 50, 4, m4e.VOID);
        s = v0eVar51;
        x = new v0e[]{v0eVar, v0eVar2, v0eVar3, v0eVar4, v0eVar5, v0eVar6, v0eVar7, v0eVar8, v0eVar9, v0eVar10, v0eVar11, v0eVar12, v0eVar13, v0eVar14, v0eVar15, v0eVar16, v0eVar17, v0eVar18, v0eVar19, v0eVar20, v0eVar21, v0eVar22, v0eVar23, v0eVar24, v0eVar25, v0eVar26, v0eVar27, v0eVar28, v0eVar29, v0eVar30, v0eVar31, v0eVar32, v0eVar33, v0eVar34, v0eVar35, v0eVar36, v0eVar37, v0eVar38, v0eVar39, v0eVar40, v0eVar41, v0eVar42, v0eVar43, v0eVar44, v0eVar45, v0eVar46, v0eVar47, v0eVar48, v0eVar49, v0eVar50, v0eVar51};
        v0e[] values = values();
        w = new v0e[values.length];
        for (v0e v0eVar52 : values) {
            w[v0eVar52.a] = v0eVar52;
        }
    }

    public v0e(String str, int i, int i2, int i3, m4e m4eVar) {
        this.a = i2;
        int i4 = c1e.a[vu8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = m4eVar.a;
        }
        if (i3 == 1) {
            int i5 = c1e.b[m4eVar.ordinal()];
        }
    }

    public static v0e[] values() {
        return (v0e[]) x.clone();
    }
}
