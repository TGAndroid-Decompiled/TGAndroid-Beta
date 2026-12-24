package defpackage;
public final class d7g {
    public static final d7g b;
    public static final d7g c;
    public static final d7g[] d;
    public static final d7g[] e;
    public final byte a;
    d7g EF0;

    static {
        y7g y7gVar = y7g.DOUBLE;
        d7g d7gVar = new d7g("DOUBLE", 0, 0, 1, y7gVar);
        y7g y7gVar2 = y7g.FLOAT;
        d7g d7gVar2 = new d7g("FLOAT", 1, 1, 1, y7gVar2);
        y7g y7gVar3 = y7g.LONG;
        d7g d7gVar3 = new d7g("INT64", 2, 2, 1, y7gVar3);
        d7g d7gVar4 = new d7g("UINT64", 3, 3, 1, y7gVar3);
        y7g y7gVar4 = y7g.INT;
        d7g d7gVar5 = new d7g("INT32", 4, 4, 1, y7gVar4);
        d7g d7gVar6 = new d7g("FIXED64", 5, 5, 1, y7gVar3);
        d7g d7gVar7 = new d7g("FIXED32", 6, 6, 1, y7gVar4);
        y7g y7gVar5 = y7g.BOOLEAN;
        d7g d7gVar8 = new d7g("BOOL", 7, 7, 1, y7gVar5);
        y7g y7gVar6 = y7g.STRING;
        d7g d7gVar9 = new d7g("STRING", 8, 8, 1, y7gVar6);
        y7g y7gVar7 = y7g.MESSAGE;
        d7g d7gVar10 = new d7g("MESSAGE", 9, 9, 1, y7gVar7);
        y7g y7gVar8 = y7g.BYTE_STRING;
        d7g d7gVar11 = new d7g("BYTES", 10, 10, 1, y7gVar8);
        d7g d7gVar12 = new d7g("UINT32", 11, 11, 1, y7gVar4);
        y7g y7gVar9 = y7g.ENUM;
        d7g d7gVar13 = new d7g("ENUM", 12, 12, 1, y7gVar9);
        d7g d7gVar14 = new d7g("SFIXED32", 13, 13, 1, y7gVar4);
        d7g d7gVar15 = new d7g("SFIXED64", 14, 14, 1, y7gVar3);
        d7g d7gVar16 = new d7g("SINT32", 15, 15, 1, y7gVar4);
        d7g d7gVar17 = new d7g("SINT64", 16, 16, 1, y7gVar3);
        d7g d7gVar18 = new d7g("GROUP", 17, 17, 1, y7gVar7);
        d7g d7gVar19 = new d7g("DOUBLE_LIST", 18, 18, 2, y7gVar);
        d7g d7gVar20 = new d7g("FLOAT_LIST", 19, 19, 2, y7gVar2);
        d7g d7gVar21 = new d7g("INT64_LIST", 20, 20, 2, y7gVar3);
        d7g d7gVar22 = new d7g("UINT64_LIST", 21, 21, 2, y7gVar3);
        d7g d7gVar23 = new d7g("INT32_LIST", 22, 22, 2, y7gVar4);
        d7g d7gVar24 = new d7g("FIXED64_LIST", 23, 23, 2, y7gVar3);
        d7g d7gVar25 = new d7g("FIXED32_LIST", 24, 24, 2, y7gVar4);
        d7g d7gVar26 = new d7g("BOOL_LIST", 25, 25, 2, y7gVar5);
        d7g d7gVar27 = new d7g("STRING_LIST", 26, 26, 2, y7gVar6);
        d7g d7gVar28 = new d7g("MESSAGE_LIST", 27, 27, 2, y7gVar7);
        d7g d7gVar29 = new d7g("BYTES_LIST", 28, 28, 2, y7gVar8);
        d7g d7gVar30 = new d7g("UINT32_LIST", 29, 29, 2, y7gVar4);
        d7g d7gVar31 = new d7g("ENUM_LIST", 30, 30, 2, y7gVar9);
        d7g d7gVar32 = new d7g("SFIXED32_LIST", 31, 31, 2, y7gVar4);
        d7g d7gVar33 = new d7g("SFIXED64_LIST", 32, 32, 2, y7gVar3);
        d7g d7gVar34 = new d7g("SINT32_LIST", 33, 33, 2, y7gVar4);
        d7g d7gVar35 = new d7g("SINT64_LIST", 34, 34, 2, y7gVar3);
        d7g d7gVar36 = new d7g("DOUBLE_LIST_PACKED", 35, 35, 3, y7gVar);
        b = d7gVar36;
        d7g d7gVar37 = new d7g("FLOAT_LIST_PACKED", 36, 36, 3, y7gVar2);
        d7g d7gVar38 = new d7g("INT64_LIST_PACKED", 37, 37, 3, y7gVar3);
        d7g d7gVar39 = new d7g("UINT64_LIST_PACKED", 38, 38, 3, y7gVar3);
        d7g d7gVar40 = new d7g("INT32_LIST_PACKED", 39, 39, 3, y7gVar4);
        d7g d7gVar41 = new d7g("FIXED64_LIST_PACKED", 40, 40, 3, y7gVar3);
        d7g d7gVar42 = new d7g("FIXED32_LIST_PACKED", 41, 41, 3, y7gVar4);
        d7g d7gVar43 = new d7g("BOOL_LIST_PACKED", 42, 42, 3, y7gVar5);
        d7g d7gVar44 = new d7g("UINT32_LIST_PACKED", 43, 43, 3, y7gVar4);
        d7g d7gVar45 = new d7g("ENUM_LIST_PACKED", 44, 44, 3, y7gVar9);
        d7g d7gVar46 = new d7g("SFIXED32_LIST_PACKED", 45, 45, 3, y7gVar4);
        d7g d7gVar47 = new d7g("SFIXED64_LIST_PACKED", 46, 46, 3, y7gVar3);
        d7g d7gVar48 = new d7g("SINT32_LIST_PACKED", 47, 47, 3, y7gVar4);
        d7g d7gVar49 = new d7g("SINT64_LIST_PACKED", 48, 48, 3, y7gVar3);
        c = d7gVar49;
        e = new d7g[]{d7gVar, d7gVar2, d7gVar3, d7gVar4, d7gVar5, d7gVar6, d7gVar7, d7gVar8, d7gVar9, d7gVar10, d7gVar11, d7gVar12, d7gVar13, d7gVar14, d7gVar15, d7gVar16, d7gVar17, d7gVar18, d7gVar19, d7gVar20, d7gVar21, d7gVar22, d7gVar23, d7gVar24, d7gVar25, d7gVar26, d7gVar27, d7gVar28, d7gVar29, d7gVar30, d7gVar31, d7gVar32, d7gVar33, d7gVar34, d7gVar35, d7gVar36, d7gVar37, d7gVar38, d7gVar39, d7gVar40, d7gVar41, d7gVar42, d7gVar43, d7gVar44, d7gVar45, d7gVar46, d7gVar47, d7gVar48, d7gVar49, new d7g("GROUP_LIST", 49, 49, 2, y7gVar7), new d7g("MAP", 50, 50, 4, y7g.VOID)};
        d7g[] values = values();
        d = new d7g[values.length];
        for (d7g d7gVar50 : values) {
            d[d7gVar50.a] = d7gVar50;
        }
    }

    public d7g(String str, int i, int i2, int i3, y7g y7gVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = y7gVar.a;
            }
        } else {
            Class cls2 = y7gVar.a;
        }
        if (i3 == 1) {
            y7g y7gVar2 = y7g.VOID;
            y7gVar.ordinal();
        }
    }

    public static d7g[] values() {
        return (d7g[]) e.clone();
    }
}
