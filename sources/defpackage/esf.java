package defpackage;
public final class esf {
    public static final esf b;
    public static final esf c;
    public static final esf[] d;
    public static final esf[] e;
    public final byte a;
    esf EF0;

    static {
        zsf zsfVar = zsf.DOUBLE;
        esf esfVar = new esf("DOUBLE", 0, 0, 1, zsfVar);
        zsf zsfVar2 = zsf.FLOAT;
        esf esfVar2 = new esf("FLOAT", 1, 1, 1, zsfVar2);
        zsf zsfVar3 = zsf.LONG;
        esf esfVar3 = new esf("INT64", 2, 2, 1, zsfVar3);
        esf esfVar4 = new esf("UINT64", 3, 3, 1, zsfVar3);
        zsf zsfVar4 = zsf.INT;
        esf esfVar5 = new esf("INT32", 4, 4, 1, zsfVar4);
        esf esfVar6 = new esf("FIXED64", 5, 5, 1, zsfVar3);
        esf esfVar7 = new esf("FIXED32", 6, 6, 1, zsfVar4);
        zsf zsfVar5 = zsf.BOOLEAN;
        esf esfVar8 = new esf("BOOL", 7, 7, 1, zsfVar5);
        zsf zsfVar6 = zsf.STRING;
        esf esfVar9 = new esf("STRING", 8, 8, 1, zsfVar6);
        zsf zsfVar7 = zsf.MESSAGE;
        esf esfVar10 = new esf("MESSAGE", 9, 9, 1, zsfVar7);
        zsf zsfVar8 = zsf.BYTE_STRING;
        esf esfVar11 = new esf("BYTES", 10, 10, 1, zsfVar8);
        esf esfVar12 = new esf("UINT32", 11, 11, 1, zsfVar4);
        zsf zsfVar9 = zsf.ENUM;
        esf esfVar13 = new esf("ENUM", 12, 12, 1, zsfVar9);
        esf esfVar14 = new esf("SFIXED32", 13, 13, 1, zsfVar4);
        esf esfVar15 = new esf("SFIXED64", 14, 14, 1, zsfVar3);
        esf esfVar16 = new esf("SINT32", 15, 15, 1, zsfVar4);
        esf esfVar17 = new esf("SINT64", 16, 16, 1, zsfVar3);
        esf esfVar18 = new esf("GROUP", 17, 17, 1, zsfVar7);
        esf esfVar19 = new esf("DOUBLE_LIST", 18, 18, 2, zsfVar);
        esf esfVar20 = new esf("FLOAT_LIST", 19, 19, 2, zsfVar2);
        esf esfVar21 = new esf("INT64_LIST", 20, 20, 2, zsfVar3);
        esf esfVar22 = new esf("UINT64_LIST", 21, 21, 2, zsfVar3);
        esf esfVar23 = new esf("INT32_LIST", 22, 22, 2, zsfVar4);
        esf esfVar24 = new esf("FIXED64_LIST", 23, 23, 2, zsfVar3);
        esf esfVar25 = new esf("FIXED32_LIST", 24, 24, 2, zsfVar4);
        esf esfVar26 = new esf("BOOL_LIST", 25, 25, 2, zsfVar5);
        esf esfVar27 = new esf("STRING_LIST", 26, 26, 2, zsfVar6);
        esf esfVar28 = new esf("MESSAGE_LIST", 27, 27, 2, zsfVar7);
        esf esfVar29 = new esf("BYTES_LIST", 28, 28, 2, zsfVar8);
        esf esfVar30 = new esf("UINT32_LIST", 29, 29, 2, zsfVar4);
        esf esfVar31 = new esf("ENUM_LIST", 30, 30, 2, zsfVar9);
        esf esfVar32 = new esf("SFIXED32_LIST", 31, 31, 2, zsfVar4);
        esf esfVar33 = new esf("SFIXED64_LIST", 32, 32, 2, zsfVar3);
        esf esfVar34 = new esf("SINT32_LIST", 33, 33, 2, zsfVar4);
        esf esfVar35 = new esf("SINT64_LIST", 34, 34, 2, zsfVar3);
        esf esfVar36 = new esf("DOUBLE_LIST_PACKED", 35, 35, 3, zsfVar);
        b = esfVar36;
        esf esfVar37 = new esf("FLOAT_LIST_PACKED", 36, 36, 3, zsfVar2);
        esf esfVar38 = new esf("INT64_LIST_PACKED", 37, 37, 3, zsfVar3);
        esf esfVar39 = new esf("UINT64_LIST_PACKED", 38, 38, 3, zsfVar3);
        esf esfVar40 = new esf("INT32_LIST_PACKED", 39, 39, 3, zsfVar4);
        esf esfVar41 = new esf("FIXED64_LIST_PACKED", 40, 40, 3, zsfVar3);
        esf esfVar42 = new esf("FIXED32_LIST_PACKED", 41, 41, 3, zsfVar4);
        esf esfVar43 = new esf("BOOL_LIST_PACKED", 42, 42, 3, zsfVar5);
        esf esfVar44 = new esf("UINT32_LIST_PACKED", 43, 43, 3, zsfVar4);
        esf esfVar45 = new esf("ENUM_LIST_PACKED", 44, 44, 3, zsfVar9);
        esf esfVar46 = new esf("SFIXED32_LIST_PACKED", 45, 45, 3, zsfVar4);
        esf esfVar47 = new esf("SFIXED64_LIST_PACKED", 46, 46, 3, zsfVar3);
        esf esfVar48 = new esf("SINT32_LIST_PACKED", 47, 47, 3, zsfVar4);
        esf esfVar49 = new esf("SINT64_LIST_PACKED", 48, 48, 3, zsfVar3);
        c = esfVar49;
        e = new esf[]{esfVar, esfVar2, esfVar3, esfVar4, esfVar5, esfVar6, esfVar7, esfVar8, esfVar9, esfVar10, esfVar11, esfVar12, esfVar13, esfVar14, esfVar15, esfVar16, esfVar17, esfVar18, esfVar19, esfVar20, esfVar21, esfVar22, esfVar23, esfVar24, esfVar25, esfVar26, esfVar27, esfVar28, esfVar29, esfVar30, esfVar31, esfVar32, esfVar33, esfVar34, esfVar35, esfVar36, esfVar37, esfVar38, esfVar39, esfVar40, esfVar41, esfVar42, esfVar43, esfVar44, esfVar45, esfVar46, esfVar47, esfVar48, esfVar49, new esf("GROUP_LIST", 49, 49, 2, zsfVar7), new esf("MAP", 50, 50, 4, zsf.VOID)};
        esf[] values = values();
        d = new esf[values.length];
        for (esf esfVar50 : values) {
            d[esfVar50.a] = esfVar50;
        }
    }

    public esf(String str, int i, int i2, int i3, zsf zsfVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = zsfVar.a;
            }
        } else {
            Class cls2 = zsfVar.a;
        }
        if (i3 == 1) {
            zsf zsfVar2 = zsf.VOID;
            zsfVar.ordinal();
        }
    }

    public static esf[] values() {
        return (esf[]) e.clone();
    }
}
