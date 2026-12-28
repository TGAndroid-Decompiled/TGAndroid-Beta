package defpackage;
public final class h1h {
    public static final h1h b;
    public static final h1h c;
    public static final h1h[] d;
    public static final h1h[] e;
    public final byte a;
    h1h EF0;

    static {
        d6h d6hVar = d6h.DOUBLE;
        h1h h1hVar = new h1h("DOUBLE", 0, 0, 1, d6hVar);
        d6h d6hVar2 = d6h.FLOAT;
        h1h h1hVar2 = new h1h("FLOAT", 1, 1, 1, d6hVar2);
        d6h d6hVar3 = d6h.LONG;
        h1h h1hVar3 = new h1h("INT64", 2, 2, 1, d6hVar3);
        h1h h1hVar4 = new h1h("UINT64", 3, 3, 1, d6hVar3);
        d6h d6hVar4 = d6h.INT;
        h1h h1hVar5 = new h1h("INT32", 4, 4, 1, d6hVar4);
        h1h h1hVar6 = new h1h("FIXED64", 5, 5, 1, d6hVar3);
        h1h h1hVar7 = new h1h("FIXED32", 6, 6, 1, d6hVar4);
        d6h d6hVar5 = d6h.BOOLEAN;
        h1h h1hVar8 = new h1h("BOOL", 7, 7, 1, d6hVar5);
        d6h d6hVar6 = d6h.STRING;
        h1h h1hVar9 = new h1h("STRING", 8, 8, 1, d6hVar6);
        d6h d6hVar7 = d6h.MESSAGE;
        h1h h1hVar10 = new h1h("MESSAGE", 9, 9, 1, d6hVar7);
        d6h d6hVar8 = d6h.BYTE_STRING;
        h1h h1hVar11 = new h1h("BYTES", 10, 10, 1, d6hVar8);
        h1h h1hVar12 = new h1h("UINT32", 11, 11, 1, d6hVar4);
        d6h d6hVar9 = d6h.ENUM;
        h1h h1hVar13 = new h1h("ENUM", 12, 12, 1, d6hVar9);
        h1h h1hVar14 = new h1h("SFIXED32", 13, 13, 1, d6hVar4);
        h1h h1hVar15 = new h1h("SFIXED64", 14, 14, 1, d6hVar3);
        h1h h1hVar16 = new h1h("SINT32", 15, 15, 1, d6hVar4);
        h1h h1hVar17 = new h1h("SINT64", 16, 16, 1, d6hVar3);
        h1h h1hVar18 = new h1h("GROUP", 17, 17, 1, d6hVar7);
        h1h h1hVar19 = new h1h("DOUBLE_LIST", 18, 18, 2, d6hVar);
        h1h h1hVar20 = new h1h("FLOAT_LIST", 19, 19, 2, d6hVar2);
        h1h h1hVar21 = new h1h("INT64_LIST", 20, 20, 2, d6hVar3);
        h1h h1hVar22 = new h1h("UINT64_LIST", 21, 21, 2, d6hVar3);
        h1h h1hVar23 = new h1h("INT32_LIST", 22, 22, 2, d6hVar4);
        h1h h1hVar24 = new h1h("FIXED64_LIST", 23, 23, 2, d6hVar3);
        h1h h1hVar25 = new h1h("FIXED32_LIST", 24, 24, 2, d6hVar4);
        h1h h1hVar26 = new h1h("BOOL_LIST", 25, 25, 2, d6hVar5);
        h1h h1hVar27 = new h1h("STRING_LIST", 26, 26, 2, d6hVar6);
        h1h h1hVar28 = new h1h("MESSAGE_LIST", 27, 27, 2, d6hVar7);
        h1h h1hVar29 = new h1h("BYTES_LIST", 28, 28, 2, d6hVar8);
        h1h h1hVar30 = new h1h("UINT32_LIST", 29, 29, 2, d6hVar4);
        h1h h1hVar31 = new h1h("ENUM_LIST", 30, 30, 2, d6hVar9);
        h1h h1hVar32 = new h1h("SFIXED32_LIST", 31, 31, 2, d6hVar4);
        h1h h1hVar33 = new h1h("SFIXED64_LIST", 32, 32, 2, d6hVar3);
        h1h h1hVar34 = new h1h("SINT32_LIST", 33, 33, 2, d6hVar4);
        h1h h1hVar35 = new h1h("SINT64_LIST", 34, 34, 2, d6hVar3);
        h1h h1hVar36 = new h1h("DOUBLE_LIST_PACKED", 35, 35, 3, d6hVar);
        b = h1hVar36;
        h1h h1hVar37 = new h1h("FLOAT_LIST_PACKED", 36, 36, 3, d6hVar2);
        h1h h1hVar38 = new h1h("INT64_LIST_PACKED", 37, 37, 3, d6hVar3);
        h1h h1hVar39 = new h1h("UINT64_LIST_PACKED", 38, 38, 3, d6hVar3);
        h1h h1hVar40 = new h1h("INT32_LIST_PACKED", 39, 39, 3, d6hVar4);
        h1h h1hVar41 = new h1h("FIXED64_LIST_PACKED", 40, 40, 3, d6hVar3);
        h1h h1hVar42 = new h1h("FIXED32_LIST_PACKED", 41, 41, 3, d6hVar4);
        h1h h1hVar43 = new h1h("BOOL_LIST_PACKED", 42, 42, 3, d6hVar5);
        h1h h1hVar44 = new h1h("UINT32_LIST_PACKED", 43, 43, 3, d6hVar4);
        h1h h1hVar45 = new h1h("ENUM_LIST_PACKED", 44, 44, 3, d6hVar9);
        h1h h1hVar46 = new h1h("SFIXED32_LIST_PACKED", 45, 45, 3, d6hVar4);
        h1h h1hVar47 = new h1h("SFIXED64_LIST_PACKED", 46, 46, 3, d6hVar3);
        h1h h1hVar48 = new h1h("SINT32_LIST_PACKED", 47, 47, 3, d6hVar4);
        h1h h1hVar49 = new h1h("SINT64_LIST_PACKED", 48, 48, 3, d6hVar3);
        c = h1hVar49;
        e = new h1h[]{h1hVar, h1hVar2, h1hVar3, h1hVar4, h1hVar5, h1hVar6, h1hVar7, h1hVar8, h1hVar9, h1hVar10, h1hVar11, h1hVar12, h1hVar13, h1hVar14, h1hVar15, h1hVar16, h1hVar17, h1hVar18, h1hVar19, h1hVar20, h1hVar21, h1hVar22, h1hVar23, h1hVar24, h1hVar25, h1hVar26, h1hVar27, h1hVar28, h1hVar29, h1hVar30, h1hVar31, h1hVar32, h1hVar33, h1hVar34, h1hVar35, h1hVar36, h1hVar37, h1hVar38, h1hVar39, h1hVar40, h1hVar41, h1hVar42, h1hVar43, h1hVar44, h1hVar45, h1hVar46, h1hVar47, h1hVar48, h1hVar49, new h1h("GROUP_LIST", 49, 49, 2, d6hVar7), new h1h("MAP", 50, 50, 4, d6h.VOID)};
        h1h[] values = values();
        d = new h1h[values.length];
        for (h1h h1hVar50 : values) {
            d[h1hVar50.a] = h1hVar50;
        }
    }

    public h1h(String str, int i, int i2, int i3, d6h d6hVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = d6hVar.a;
            }
        } else {
            Class cls2 = d6hVar.a;
        }
        if (i3 == 1) {
            d6h d6hVar2 = d6h.VOID;
            d6hVar.ordinal();
        }
    }

    public static h1h[] values() {
        return (h1h[]) e.clone();
    }
}
