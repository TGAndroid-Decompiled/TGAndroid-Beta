package defpackage;
public final class b5h {
    public static final b5h b;
    public static final b5h c;
    public static final b5h[] d;
    public static final b5h[] e;
    public final byte a;
    b5h EF0;

    static {
        x9h x9hVar = x9h.DOUBLE;
        b5h b5hVar = new b5h("DOUBLE", 0, 0, 1, x9hVar);
        x9h x9hVar2 = x9h.FLOAT;
        b5h b5hVar2 = new b5h("FLOAT", 1, 1, 1, x9hVar2);
        x9h x9hVar3 = x9h.LONG;
        b5h b5hVar3 = new b5h("INT64", 2, 2, 1, x9hVar3);
        b5h b5hVar4 = new b5h("UINT64", 3, 3, 1, x9hVar3);
        x9h x9hVar4 = x9h.INT;
        b5h b5hVar5 = new b5h("INT32", 4, 4, 1, x9hVar4);
        b5h b5hVar6 = new b5h("FIXED64", 5, 5, 1, x9hVar3);
        b5h b5hVar7 = new b5h("FIXED32", 6, 6, 1, x9hVar4);
        x9h x9hVar5 = x9h.BOOLEAN;
        b5h b5hVar8 = new b5h("BOOL", 7, 7, 1, x9hVar5);
        x9h x9hVar6 = x9h.STRING;
        b5h b5hVar9 = new b5h("STRING", 8, 8, 1, x9hVar6);
        x9h x9hVar7 = x9h.MESSAGE;
        b5h b5hVar10 = new b5h("MESSAGE", 9, 9, 1, x9hVar7);
        x9h x9hVar8 = x9h.BYTE_STRING;
        b5h b5hVar11 = new b5h("BYTES", 10, 10, 1, x9hVar8);
        b5h b5hVar12 = new b5h("UINT32", 11, 11, 1, x9hVar4);
        x9h x9hVar9 = x9h.ENUM;
        b5h b5hVar13 = new b5h("ENUM", 12, 12, 1, x9hVar9);
        b5h b5hVar14 = new b5h("SFIXED32", 13, 13, 1, x9hVar4);
        b5h b5hVar15 = new b5h("SFIXED64", 14, 14, 1, x9hVar3);
        b5h b5hVar16 = new b5h("SINT32", 15, 15, 1, x9hVar4);
        b5h b5hVar17 = new b5h("SINT64", 16, 16, 1, x9hVar3);
        b5h b5hVar18 = new b5h("GROUP", 17, 17, 1, x9hVar7);
        b5h b5hVar19 = new b5h("DOUBLE_LIST", 18, 18, 2, x9hVar);
        b5h b5hVar20 = new b5h("FLOAT_LIST", 19, 19, 2, x9hVar2);
        b5h b5hVar21 = new b5h("INT64_LIST", 20, 20, 2, x9hVar3);
        b5h b5hVar22 = new b5h("UINT64_LIST", 21, 21, 2, x9hVar3);
        b5h b5hVar23 = new b5h("INT32_LIST", 22, 22, 2, x9hVar4);
        b5h b5hVar24 = new b5h("FIXED64_LIST", 23, 23, 2, x9hVar3);
        b5h b5hVar25 = new b5h("FIXED32_LIST", 24, 24, 2, x9hVar4);
        b5h b5hVar26 = new b5h("BOOL_LIST", 25, 25, 2, x9hVar5);
        b5h b5hVar27 = new b5h("STRING_LIST", 26, 26, 2, x9hVar6);
        b5h b5hVar28 = new b5h("MESSAGE_LIST", 27, 27, 2, x9hVar7);
        b5h b5hVar29 = new b5h("BYTES_LIST", 28, 28, 2, x9hVar8);
        b5h b5hVar30 = new b5h("UINT32_LIST", 29, 29, 2, x9hVar4);
        b5h b5hVar31 = new b5h("ENUM_LIST", 30, 30, 2, x9hVar9);
        b5h b5hVar32 = new b5h("SFIXED32_LIST", 31, 31, 2, x9hVar4);
        b5h b5hVar33 = new b5h("SFIXED64_LIST", 32, 32, 2, x9hVar3);
        b5h b5hVar34 = new b5h("SINT32_LIST", 33, 33, 2, x9hVar4);
        b5h b5hVar35 = new b5h("SINT64_LIST", 34, 34, 2, x9hVar3);
        b5h b5hVar36 = new b5h("DOUBLE_LIST_PACKED", 35, 35, 3, x9hVar);
        b = b5hVar36;
        b5h b5hVar37 = new b5h("FLOAT_LIST_PACKED", 36, 36, 3, x9hVar2);
        b5h b5hVar38 = new b5h("INT64_LIST_PACKED", 37, 37, 3, x9hVar3);
        b5h b5hVar39 = new b5h("UINT64_LIST_PACKED", 38, 38, 3, x9hVar3);
        b5h b5hVar40 = new b5h("INT32_LIST_PACKED", 39, 39, 3, x9hVar4);
        b5h b5hVar41 = new b5h("FIXED64_LIST_PACKED", 40, 40, 3, x9hVar3);
        b5h b5hVar42 = new b5h("FIXED32_LIST_PACKED", 41, 41, 3, x9hVar4);
        b5h b5hVar43 = new b5h("BOOL_LIST_PACKED", 42, 42, 3, x9hVar5);
        b5h b5hVar44 = new b5h("UINT32_LIST_PACKED", 43, 43, 3, x9hVar4);
        b5h b5hVar45 = new b5h("ENUM_LIST_PACKED", 44, 44, 3, x9hVar9);
        b5h b5hVar46 = new b5h("SFIXED32_LIST_PACKED", 45, 45, 3, x9hVar4);
        b5h b5hVar47 = new b5h("SFIXED64_LIST_PACKED", 46, 46, 3, x9hVar3);
        b5h b5hVar48 = new b5h("SINT32_LIST_PACKED", 47, 47, 3, x9hVar4);
        b5h b5hVar49 = new b5h("SINT64_LIST_PACKED", 48, 48, 3, x9hVar3);
        c = b5hVar49;
        e = new b5h[]{b5hVar, b5hVar2, b5hVar3, b5hVar4, b5hVar5, b5hVar6, b5hVar7, b5hVar8, b5hVar9, b5hVar10, b5hVar11, b5hVar12, b5hVar13, b5hVar14, b5hVar15, b5hVar16, b5hVar17, b5hVar18, b5hVar19, b5hVar20, b5hVar21, b5hVar22, b5hVar23, b5hVar24, b5hVar25, b5hVar26, b5hVar27, b5hVar28, b5hVar29, b5hVar30, b5hVar31, b5hVar32, b5hVar33, b5hVar34, b5hVar35, b5hVar36, b5hVar37, b5hVar38, b5hVar39, b5hVar40, b5hVar41, b5hVar42, b5hVar43, b5hVar44, b5hVar45, b5hVar46, b5hVar47, b5hVar48, b5hVar49, new b5h("GROUP_LIST", 49, 49, 2, x9hVar7), new b5h("MAP", 50, 50, 4, x9h.VOID)};
        b5h[] values = values();
        d = new b5h[values.length];
        for (b5h b5hVar50 : values) {
            d[b5hVar50.a] = b5hVar50;
        }
    }

    public b5h(String str, int i, int i2, int i3, x9h x9hVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = x9hVar.a;
            }
        } else {
            Class cls2 = x9hVar.a;
        }
        if (i3 == 1) {
            x9h x9hVar2 = x9h.VOID;
            x9hVar.ordinal();
        }
    }

    public static b5h[] values() {
        return (b5h[]) e.clone();
    }
}
