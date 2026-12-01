package defpackage;
public final class ewe {
    public static final ewe b;
    public static final ewe c;
    public static final ewe[] d;
    public static final ewe[] e;
    public final byte a;
    ewe EF0;

    static {
        vze vzeVar = vze.DOUBLE;
        ewe eweVar = new ewe("DOUBLE", 0, 0, 1, vzeVar);
        vze vzeVar2 = vze.FLOAT;
        ewe eweVar2 = new ewe("FLOAT", 1, 1, 1, vzeVar2);
        vze vzeVar3 = vze.LONG;
        ewe eweVar3 = new ewe("INT64", 2, 2, 1, vzeVar3);
        ewe eweVar4 = new ewe("UINT64", 3, 3, 1, vzeVar3);
        vze vzeVar4 = vze.INT;
        ewe eweVar5 = new ewe("INT32", 4, 4, 1, vzeVar4);
        ewe eweVar6 = new ewe("FIXED64", 5, 5, 1, vzeVar3);
        ewe eweVar7 = new ewe("FIXED32", 6, 6, 1, vzeVar4);
        vze vzeVar5 = vze.BOOLEAN;
        ewe eweVar8 = new ewe("BOOL", 7, 7, 1, vzeVar5);
        vze vzeVar6 = vze.STRING;
        ewe eweVar9 = new ewe("STRING", 8, 8, 1, vzeVar6);
        vze vzeVar7 = vze.MESSAGE;
        ewe eweVar10 = new ewe("MESSAGE", 9, 9, 1, vzeVar7);
        vze vzeVar8 = vze.BYTE_STRING;
        ewe eweVar11 = new ewe("BYTES", 10, 10, 1, vzeVar8);
        ewe eweVar12 = new ewe("UINT32", 11, 11, 1, vzeVar4);
        vze vzeVar9 = vze.ENUM;
        ewe eweVar13 = new ewe("ENUM", 12, 12, 1, vzeVar9);
        ewe eweVar14 = new ewe("SFIXED32", 13, 13, 1, vzeVar4);
        ewe eweVar15 = new ewe("SFIXED64", 14, 14, 1, vzeVar3);
        ewe eweVar16 = new ewe("SINT32", 15, 15, 1, vzeVar4);
        ewe eweVar17 = new ewe("SINT64", 16, 16, 1, vzeVar3);
        ewe eweVar18 = new ewe("GROUP", 17, 17, 1, vzeVar7);
        ewe eweVar19 = new ewe("DOUBLE_LIST", 18, 18, 2, vzeVar);
        ewe eweVar20 = new ewe("FLOAT_LIST", 19, 19, 2, vzeVar2);
        ewe eweVar21 = new ewe("INT64_LIST", 20, 20, 2, vzeVar3);
        ewe eweVar22 = new ewe("UINT64_LIST", 21, 21, 2, vzeVar3);
        ewe eweVar23 = new ewe("INT32_LIST", 22, 22, 2, vzeVar4);
        ewe eweVar24 = new ewe("FIXED64_LIST", 23, 23, 2, vzeVar3);
        ewe eweVar25 = new ewe("FIXED32_LIST", 24, 24, 2, vzeVar4);
        ewe eweVar26 = new ewe("BOOL_LIST", 25, 25, 2, vzeVar5);
        ewe eweVar27 = new ewe("STRING_LIST", 26, 26, 2, vzeVar6);
        ewe eweVar28 = new ewe("MESSAGE_LIST", 27, 27, 2, vzeVar7);
        ewe eweVar29 = new ewe("BYTES_LIST", 28, 28, 2, vzeVar8);
        ewe eweVar30 = new ewe("UINT32_LIST", 29, 29, 2, vzeVar4);
        ewe eweVar31 = new ewe("ENUM_LIST", 30, 30, 2, vzeVar9);
        ewe eweVar32 = new ewe("SFIXED32_LIST", 31, 31, 2, vzeVar4);
        ewe eweVar33 = new ewe("SFIXED64_LIST", 32, 32, 2, vzeVar3);
        ewe eweVar34 = new ewe("SINT32_LIST", 33, 33, 2, vzeVar4);
        ewe eweVar35 = new ewe("SINT64_LIST", 34, 34, 2, vzeVar3);
        ewe eweVar36 = new ewe("DOUBLE_LIST_PACKED", 35, 35, 3, vzeVar);
        b = eweVar36;
        ewe eweVar37 = new ewe("FLOAT_LIST_PACKED", 36, 36, 3, vzeVar2);
        ewe eweVar38 = new ewe("INT64_LIST_PACKED", 37, 37, 3, vzeVar3);
        ewe eweVar39 = new ewe("UINT64_LIST_PACKED", 38, 38, 3, vzeVar3);
        ewe eweVar40 = new ewe("INT32_LIST_PACKED", 39, 39, 3, vzeVar4);
        ewe eweVar41 = new ewe("FIXED64_LIST_PACKED", 40, 40, 3, vzeVar3);
        ewe eweVar42 = new ewe("FIXED32_LIST_PACKED", 41, 41, 3, vzeVar4);
        ewe eweVar43 = new ewe("BOOL_LIST_PACKED", 42, 42, 3, vzeVar5);
        ewe eweVar44 = new ewe("UINT32_LIST_PACKED", 43, 43, 3, vzeVar4);
        ewe eweVar45 = new ewe("ENUM_LIST_PACKED", 44, 44, 3, vzeVar9);
        ewe eweVar46 = new ewe("SFIXED32_LIST_PACKED", 45, 45, 3, vzeVar4);
        ewe eweVar47 = new ewe("SFIXED64_LIST_PACKED", 46, 46, 3, vzeVar3);
        ewe eweVar48 = new ewe("SINT32_LIST_PACKED", 47, 47, 3, vzeVar4);
        ewe eweVar49 = new ewe("SINT64_LIST_PACKED", 48, 48, 3, vzeVar3);
        c = eweVar49;
        e = new ewe[]{eweVar, eweVar2, eweVar3, eweVar4, eweVar5, eweVar6, eweVar7, eweVar8, eweVar9, eweVar10, eweVar11, eweVar12, eweVar13, eweVar14, eweVar15, eweVar16, eweVar17, eweVar18, eweVar19, eweVar20, eweVar21, eweVar22, eweVar23, eweVar24, eweVar25, eweVar26, eweVar27, eweVar28, eweVar29, eweVar30, eweVar31, eweVar32, eweVar33, eweVar34, eweVar35, eweVar36, eweVar37, eweVar38, eweVar39, eweVar40, eweVar41, eweVar42, eweVar43, eweVar44, eweVar45, eweVar46, eweVar47, eweVar48, eweVar49, new ewe("GROUP_LIST", 49, 49, 2, vzeVar7), new ewe("MAP", 50, 50, 4, vze.VOID)};
        ewe[] values = values();
        d = new ewe[values.length];
        for (ewe eweVar50 : values) {
            d[eweVar50.a] = eweVar50;
        }
    }

    public ewe(String str, int i, int i2, int i3, vze vzeVar) {
        this.a = i2;
        int i4 = owe.a[vo8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = vzeVar.a;
            }
        } else {
            Class cls2 = vzeVar.a;
        }
        if (i3 == 1) {
            int i5 = owe.b[vzeVar.ordinal()];
        }
    }

    public static ewe[] values() {
        return (ewe[]) e.clone();
    }
}
