package defpackage;
public final class hwe {
    public static final hwe b;
    public static final hwe c;
    public static final hwe[] d;
    public static final hwe[] e;
    public final byte a;
    hwe EF0;

    static {
        yze yzeVar = yze.DOUBLE;
        hwe hweVar = new hwe("DOUBLE", 0, 0, 1, yzeVar);
        yze yzeVar2 = yze.FLOAT;
        hwe hweVar2 = new hwe("FLOAT", 1, 1, 1, yzeVar2);
        yze yzeVar3 = yze.LONG;
        hwe hweVar3 = new hwe("INT64", 2, 2, 1, yzeVar3);
        hwe hweVar4 = new hwe("UINT64", 3, 3, 1, yzeVar3);
        yze yzeVar4 = yze.INT;
        hwe hweVar5 = new hwe("INT32", 4, 4, 1, yzeVar4);
        hwe hweVar6 = new hwe("FIXED64", 5, 5, 1, yzeVar3);
        hwe hweVar7 = new hwe("FIXED32", 6, 6, 1, yzeVar4);
        yze yzeVar5 = yze.BOOLEAN;
        hwe hweVar8 = new hwe("BOOL", 7, 7, 1, yzeVar5);
        yze yzeVar6 = yze.STRING;
        hwe hweVar9 = new hwe("STRING", 8, 8, 1, yzeVar6);
        yze yzeVar7 = yze.MESSAGE;
        hwe hweVar10 = new hwe("MESSAGE", 9, 9, 1, yzeVar7);
        yze yzeVar8 = yze.BYTE_STRING;
        hwe hweVar11 = new hwe("BYTES", 10, 10, 1, yzeVar8);
        hwe hweVar12 = new hwe("UINT32", 11, 11, 1, yzeVar4);
        yze yzeVar9 = yze.ENUM;
        hwe hweVar13 = new hwe("ENUM", 12, 12, 1, yzeVar9);
        hwe hweVar14 = new hwe("SFIXED32", 13, 13, 1, yzeVar4);
        hwe hweVar15 = new hwe("SFIXED64", 14, 14, 1, yzeVar3);
        hwe hweVar16 = new hwe("SINT32", 15, 15, 1, yzeVar4);
        hwe hweVar17 = new hwe("SINT64", 16, 16, 1, yzeVar3);
        hwe hweVar18 = new hwe("GROUP", 17, 17, 1, yzeVar7);
        hwe hweVar19 = new hwe("DOUBLE_LIST", 18, 18, 2, yzeVar);
        hwe hweVar20 = new hwe("FLOAT_LIST", 19, 19, 2, yzeVar2);
        hwe hweVar21 = new hwe("INT64_LIST", 20, 20, 2, yzeVar3);
        hwe hweVar22 = new hwe("UINT64_LIST", 21, 21, 2, yzeVar3);
        hwe hweVar23 = new hwe("INT32_LIST", 22, 22, 2, yzeVar4);
        hwe hweVar24 = new hwe("FIXED64_LIST", 23, 23, 2, yzeVar3);
        hwe hweVar25 = new hwe("FIXED32_LIST", 24, 24, 2, yzeVar4);
        hwe hweVar26 = new hwe("BOOL_LIST", 25, 25, 2, yzeVar5);
        hwe hweVar27 = new hwe("STRING_LIST", 26, 26, 2, yzeVar6);
        hwe hweVar28 = new hwe("MESSAGE_LIST", 27, 27, 2, yzeVar7);
        hwe hweVar29 = new hwe("BYTES_LIST", 28, 28, 2, yzeVar8);
        hwe hweVar30 = new hwe("UINT32_LIST", 29, 29, 2, yzeVar4);
        hwe hweVar31 = new hwe("ENUM_LIST", 30, 30, 2, yzeVar9);
        hwe hweVar32 = new hwe("SFIXED32_LIST", 31, 31, 2, yzeVar4);
        hwe hweVar33 = new hwe("SFIXED64_LIST", 32, 32, 2, yzeVar3);
        hwe hweVar34 = new hwe("SINT32_LIST", 33, 33, 2, yzeVar4);
        hwe hweVar35 = new hwe("SINT64_LIST", 34, 34, 2, yzeVar3);
        hwe hweVar36 = new hwe("DOUBLE_LIST_PACKED", 35, 35, 3, yzeVar);
        b = hweVar36;
        hwe hweVar37 = new hwe("FLOAT_LIST_PACKED", 36, 36, 3, yzeVar2);
        hwe hweVar38 = new hwe("INT64_LIST_PACKED", 37, 37, 3, yzeVar3);
        hwe hweVar39 = new hwe("UINT64_LIST_PACKED", 38, 38, 3, yzeVar3);
        hwe hweVar40 = new hwe("INT32_LIST_PACKED", 39, 39, 3, yzeVar4);
        hwe hweVar41 = new hwe("FIXED64_LIST_PACKED", 40, 40, 3, yzeVar3);
        hwe hweVar42 = new hwe("FIXED32_LIST_PACKED", 41, 41, 3, yzeVar4);
        hwe hweVar43 = new hwe("BOOL_LIST_PACKED", 42, 42, 3, yzeVar5);
        hwe hweVar44 = new hwe("UINT32_LIST_PACKED", 43, 43, 3, yzeVar4);
        hwe hweVar45 = new hwe("ENUM_LIST_PACKED", 44, 44, 3, yzeVar9);
        hwe hweVar46 = new hwe("SFIXED32_LIST_PACKED", 45, 45, 3, yzeVar4);
        hwe hweVar47 = new hwe("SFIXED64_LIST_PACKED", 46, 46, 3, yzeVar3);
        hwe hweVar48 = new hwe("SINT32_LIST_PACKED", 47, 47, 3, yzeVar4);
        hwe hweVar49 = new hwe("SINT64_LIST_PACKED", 48, 48, 3, yzeVar3);
        c = hweVar49;
        e = new hwe[]{hweVar, hweVar2, hweVar3, hweVar4, hweVar5, hweVar6, hweVar7, hweVar8, hweVar9, hweVar10, hweVar11, hweVar12, hweVar13, hweVar14, hweVar15, hweVar16, hweVar17, hweVar18, hweVar19, hweVar20, hweVar21, hweVar22, hweVar23, hweVar24, hweVar25, hweVar26, hweVar27, hweVar28, hweVar29, hweVar30, hweVar31, hweVar32, hweVar33, hweVar34, hweVar35, hweVar36, hweVar37, hweVar38, hweVar39, hweVar40, hweVar41, hweVar42, hweVar43, hweVar44, hweVar45, hweVar46, hweVar47, hweVar48, hweVar49, new hwe("GROUP_LIST", 49, 49, 2, yzeVar7), new hwe("MAP", 50, 50, 4, yze.VOID)};
        hwe[] values = values();
        d = new hwe[values.length];
        for (hwe hweVar50 : values) {
            d[hweVar50.a] = hweVar50;
        }
    }

    public hwe(String str, int i, int i2, int i3, yze yzeVar) {
        this.a = i2;
        int i4 = rwe.a[yo8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = yzeVar.a;
            }
        } else {
            Class cls2 = yzeVar.a;
        }
        if (i3 == 1) {
            int i5 = rwe.b[yzeVar.ordinal()];
        }
    }

    public static hwe[] values() {
        return (hwe[]) e.clone();
    }
}
