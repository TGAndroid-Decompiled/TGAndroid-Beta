package defpackage;
public final class iwe {
    public static final iwe b;
    public static final iwe c;
    public static final iwe[] d;
    public static final iwe[] e;
    public final byte a;
    iwe EF0;

    static {
        zze zzeVar = zze.DOUBLE;
        iwe iweVar = new iwe("DOUBLE", 0, 0, 1, zzeVar);
        zze zzeVar2 = zze.FLOAT;
        iwe iweVar2 = new iwe("FLOAT", 1, 1, 1, zzeVar2);
        zze zzeVar3 = zze.LONG;
        iwe iweVar3 = new iwe("INT64", 2, 2, 1, zzeVar3);
        iwe iweVar4 = new iwe("UINT64", 3, 3, 1, zzeVar3);
        zze zzeVar4 = zze.INT;
        iwe iweVar5 = new iwe("INT32", 4, 4, 1, zzeVar4);
        iwe iweVar6 = new iwe("FIXED64", 5, 5, 1, zzeVar3);
        iwe iweVar7 = new iwe("FIXED32", 6, 6, 1, zzeVar4);
        zze zzeVar5 = zze.BOOLEAN;
        iwe iweVar8 = new iwe("BOOL", 7, 7, 1, zzeVar5);
        zze zzeVar6 = zze.STRING;
        iwe iweVar9 = new iwe("STRING", 8, 8, 1, zzeVar6);
        zze zzeVar7 = zze.MESSAGE;
        iwe iweVar10 = new iwe("MESSAGE", 9, 9, 1, zzeVar7);
        zze zzeVar8 = zze.BYTE_STRING;
        iwe iweVar11 = new iwe("BYTES", 10, 10, 1, zzeVar8);
        iwe iweVar12 = new iwe("UINT32", 11, 11, 1, zzeVar4);
        zze zzeVar9 = zze.ENUM;
        iwe iweVar13 = new iwe("ENUM", 12, 12, 1, zzeVar9);
        iwe iweVar14 = new iwe("SFIXED32", 13, 13, 1, zzeVar4);
        iwe iweVar15 = new iwe("SFIXED64", 14, 14, 1, zzeVar3);
        iwe iweVar16 = new iwe("SINT32", 15, 15, 1, zzeVar4);
        iwe iweVar17 = new iwe("SINT64", 16, 16, 1, zzeVar3);
        iwe iweVar18 = new iwe("GROUP", 17, 17, 1, zzeVar7);
        iwe iweVar19 = new iwe("DOUBLE_LIST", 18, 18, 2, zzeVar);
        iwe iweVar20 = new iwe("FLOAT_LIST", 19, 19, 2, zzeVar2);
        iwe iweVar21 = new iwe("INT64_LIST", 20, 20, 2, zzeVar3);
        iwe iweVar22 = new iwe("UINT64_LIST", 21, 21, 2, zzeVar3);
        iwe iweVar23 = new iwe("INT32_LIST", 22, 22, 2, zzeVar4);
        iwe iweVar24 = new iwe("FIXED64_LIST", 23, 23, 2, zzeVar3);
        iwe iweVar25 = new iwe("FIXED32_LIST", 24, 24, 2, zzeVar4);
        iwe iweVar26 = new iwe("BOOL_LIST", 25, 25, 2, zzeVar5);
        iwe iweVar27 = new iwe("STRING_LIST", 26, 26, 2, zzeVar6);
        iwe iweVar28 = new iwe("MESSAGE_LIST", 27, 27, 2, zzeVar7);
        iwe iweVar29 = new iwe("BYTES_LIST", 28, 28, 2, zzeVar8);
        iwe iweVar30 = new iwe("UINT32_LIST", 29, 29, 2, zzeVar4);
        iwe iweVar31 = new iwe("ENUM_LIST", 30, 30, 2, zzeVar9);
        iwe iweVar32 = new iwe("SFIXED32_LIST", 31, 31, 2, zzeVar4);
        iwe iweVar33 = new iwe("SFIXED64_LIST", 32, 32, 2, zzeVar3);
        iwe iweVar34 = new iwe("SINT32_LIST", 33, 33, 2, zzeVar4);
        iwe iweVar35 = new iwe("SINT64_LIST", 34, 34, 2, zzeVar3);
        iwe iweVar36 = new iwe("DOUBLE_LIST_PACKED", 35, 35, 3, zzeVar);
        b = iweVar36;
        iwe iweVar37 = new iwe("FLOAT_LIST_PACKED", 36, 36, 3, zzeVar2);
        iwe iweVar38 = new iwe("INT64_LIST_PACKED", 37, 37, 3, zzeVar3);
        iwe iweVar39 = new iwe("UINT64_LIST_PACKED", 38, 38, 3, zzeVar3);
        iwe iweVar40 = new iwe("INT32_LIST_PACKED", 39, 39, 3, zzeVar4);
        iwe iweVar41 = new iwe("FIXED64_LIST_PACKED", 40, 40, 3, zzeVar3);
        iwe iweVar42 = new iwe("FIXED32_LIST_PACKED", 41, 41, 3, zzeVar4);
        iwe iweVar43 = new iwe("BOOL_LIST_PACKED", 42, 42, 3, zzeVar5);
        iwe iweVar44 = new iwe("UINT32_LIST_PACKED", 43, 43, 3, zzeVar4);
        iwe iweVar45 = new iwe("ENUM_LIST_PACKED", 44, 44, 3, zzeVar9);
        iwe iweVar46 = new iwe("SFIXED32_LIST_PACKED", 45, 45, 3, zzeVar4);
        iwe iweVar47 = new iwe("SFIXED64_LIST_PACKED", 46, 46, 3, zzeVar3);
        iwe iweVar48 = new iwe("SINT32_LIST_PACKED", 47, 47, 3, zzeVar4);
        iwe iweVar49 = new iwe("SINT64_LIST_PACKED", 48, 48, 3, zzeVar3);
        c = iweVar49;
        e = new iwe[]{iweVar, iweVar2, iweVar3, iweVar4, iweVar5, iweVar6, iweVar7, iweVar8, iweVar9, iweVar10, iweVar11, iweVar12, iweVar13, iweVar14, iweVar15, iweVar16, iweVar17, iweVar18, iweVar19, iweVar20, iweVar21, iweVar22, iweVar23, iweVar24, iweVar25, iweVar26, iweVar27, iweVar28, iweVar29, iweVar30, iweVar31, iweVar32, iweVar33, iweVar34, iweVar35, iweVar36, iweVar37, iweVar38, iweVar39, iweVar40, iweVar41, iweVar42, iweVar43, iweVar44, iweVar45, iweVar46, iweVar47, iweVar48, iweVar49, new iwe("GROUP_LIST", 49, 49, 2, zzeVar7), new iwe("MAP", 50, 50, 4, zze.VOID)};
        iwe[] values = values();
        d = new iwe[values.length];
        for (iwe iweVar50 : values) {
            d[iweVar50.a] = iweVar50;
        }
    }

    public iwe(String str, int i, int i2, int i3, zze zzeVar) {
        this.a = i2;
        int i4 = swe.a[zo8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = zzeVar.a;
            }
        } else {
            Class cls2 = zzeVar.a;
        }
        if (i3 == 1) {
            int i5 = swe.b[zzeVar.ordinal()];
        }
    }

    public static iwe[] values() {
        return (iwe[]) e.clone();
    }
}
