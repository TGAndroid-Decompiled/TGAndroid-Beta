package defpackage;
public final class hzh {
    public static final hzh b;
    public static final hzh c;
    public static final hzh[] d;
    public static final hzh[] e;
    public final byte a;
    hzh EF0;

    static {
        z2i z2iVar = z2i.DOUBLE;
        hzh hzhVar = new hzh("DOUBLE", 0, 0, 1, z2iVar);
        z2i z2iVar2 = z2i.FLOAT;
        hzh hzhVar2 = new hzh("FLOAT", 1, 1, 1, z2iVar2);
        z2i z2iVar3 = z2i.LONG;
        hzh hzhVar3 = new hzh("INT64", 2, 2, 1, z2iVar3);
        hzh hzhVar4 = new hzh("UINT64", 3, 3, 1, z2iVar3);
        z2i z2iVar4 = z2i.INT;
        hzh hzhVar5 = new hzh("INT32", 4, 4, 1, z2iVar4);
        hzh hzhVar6 = new hzh("FIXED64", 5, 5, 1, z2iVar3);
        hzh hzhVar7 = new hzh("FIXED32", 6, 6, 1, z2iVar4);
        z2i z2iVar5 = z2i.BOOLEAN;
        hzh hzhVar8 = new hzh("BOOL", 7, 7, 1, z2iVar5);
        z2i z2iVar6 = z2i.STRING;
        hzh hzhVar9 = new hzh("STRING", 8, 8, 1, z2iVar6);
        z2i z2iVar7 = z2i.MESSAGE;
        hzh hzhVar10 = new hzh("MESSAGE", 9, 9, 1, z2iVar7);
        z2i z2iVar8 = z2i.BYTE_STRING;
        hzh hzhVar11 = new hzh("BYTES", 10, 10, 1, z2iVar8);
        hzh hzhVar12 = new hzh("UINT32", 11, 11, 1, z2iVar4);
        z2i z2iVar9 = z2i.ENUM;
        hzh hzhVar13 = new hzh("ENUM", 12, 12, 1, z2iVar9);
        hzh hzhVar14 = new hzh("SFIXED32", 13, 13, 1, z2iVar4);
        hzh hzhVar15 = new hzh("SFIXED64", 14, 14, 1, z2iVar3);
        hzh hzhVar16 = new hzh("SINT32", 15, 15, 1, z2iVar4);
        hzh hzhVar17 = new hzh("SINT64", 16, 16, 1, z2iVar3);
        hzh hzhVar18 = new hzh("GROUP", 17, 17, 1, z2iVar7);
        hzh hzhVar19 = new hzh("DOUBLE_LIST", 18, 18, 2, z2iVar);
        hzh hzhVar20 = new hzh("FLOAT_LIST", 19, 19, 2, z2iVar2);
        hzh hzhVar21 = new hzh("INT64_LIST", 20, 20, 2, z2iVar3);
        hzh hzhVar22 = new hzh("UINT64_LIST", 21, 21, 2, z2iVar3);
        hzh hzhVar23 = new hzh("INT32_LIST", 22, 22, 2, z2iVar4);
        hzh hzhVar24 = new hzh("FIXED64_LIST", 23, 23, 2, z2iVar3);
        hzh hzhVar25 = new hzh("FIXED32_LIST", 24, 24, 2, z2iVar4);
        hzh hzhVar26 = new hzh("BOOL_LIST", 25, 25, 2, z2iVar5);
        hzh hzhVar27 = new hzh("STRING_LIST", 26, 26, 2, z2iVar6);
        hzh hzhVar28 = new hzh("MESSAGE_LIST", 27, 27, 2, z2iVar7);
        hzh hzhVar29 = new hzh("BYTES_LIST", 28, 28, 2, z2iVar8);
        hzh hzhVar30 = new hzh("UINT32_LIST", 29, 29, 2, z2iVar4);
        hzh hzhVar31 = new hzh("ENUM_LIST", 30, 30, 2, z2iVar9);
        hzh hzhVar32 = new hzh("SFIXED32_LIST", 31, 31, 2, z2iVar4);
        hzh hzhVar33 = new hzh("SFIXED64_LIST", 32, 32, 2, z2iVar3);
        hzh hzhVar34 = new hzh("SINT32_LIST", 33, 33, 2, z2iVar4);
        hzh hzhVar35 = new hzh("SINT64_LIST", 34, 34, 2, z2iVar3);
        hzh hzhVar36 = new hzh("DOUBLE_LIST_PACKED", 35, 35, 3, z2iVar);
        b = hzhVar36;
        hzh hzhVar37 = new hzh("FLOAT_LIST_PACKED", 36, 36, 3, z2iVar2);
        hzh hzhVar38 = new hzh("INT64_LIST_PACKED", 37, 37, 3, z2iVar3);
        hzh hzhVar39 = new hzh("UINT64_LIST_PACKED", 38, 38, 3, z2iVar3);
        hzh hzhVar40 = new hzh("INT32_LIST_PACKED", 39, 39, 3, z2iVar4);
        hzh hzhVar41 = new hzh("FIXED64_LIST_PACKED", 40, 40, 3, z2iVar3);
        hzh hzhVar42 = new hzh("FIXED32_LIST_PACKED", 41, 41, 3, z2iVar4);
        hzh hzhVar43 = new hzh("BOOL_LIST_PACKED", 42, 42, 3, z2iVar5);
        hzh hzhVar44 = new hzh("UINT32_LIST_PACKED", 43, 43, 3, z2iVar4);
        hzh hzhVar45 = new hzh("ENUM_LIST_PACKED", 44, 44, 3, z2iVar9);
        hzh hzhVar46 = new hzh("SFIXED32_LIST_PACKED", 45, 45, 3, z2iVar4);
        hzh hzhVar47 = new hzh("SFIXED64_LIST_PACKED", 46, 46, 3, z2iVar3);
        hzh hzhVar48 = new hzh("SINT32_LIST_PACKED", 47, 47, 3, z2iVar4);
        hzh hzhVar49 = new hzh("SINT64_LIST_PACKED", 48, 48, 3, z2iVar3);
        c = hzhVar49;
        e = new hzh[]{hzhVar, hzhVar2, hzhVar3, hzhVar4, hzhVar5, hzhVar6, hzhVar7, hzhVar8, hzhVar9, hzhVar10, hzhVar11, hzhVar12, hzhVar13, hzhVar14, hzhVar15, hzhVar16, hzhVar17, hzhVar18, hzhVar19, hzhVar20, hzhVar21, hzhVar22, hzhVar23, hzhVar24, hzhVar25, hzhVar26, hzhVar27, hzhVar28, hzhVar29, hzhVar30, hzhVar31, hzhVar32, hzhVar33, hzhVar34, hzhVar35, hzhVar36, hzhVar37, hzhVar38, hzhVar39, hzhVar40, hzhVar41, hzhVar42, hzhVar43, hzhVar44, hzhVar45, hzhVar46, hzhVar47, hzhVar48, hzhVar49, new hzh("GROUP_LIST", 49, 49, 2, z2iVar7), new hzh("MAP", 50, 50, 4, z2i.VOID)};
        hzh[] values = values();
        d = new hzh[values.length];
        for (hzh hzhVar50 : values) {
            d[hzhVar50.a] = hzhVar50;
        }
    }

    public hzh(String str, int i, int i2, int i3, z2i z2iVar) {
        this.a = i2;
        int i4 = rzh.a[qp8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = z2iVar.a;
            }
        } else {
            Class cls2 = z2iVar.a;
        }
        if (i3 == 1) {
            int i5 = rzh.b[z2iVar.ordinal()];
        }
    }

    public static hzh[] values() {
        return (hzh[]) e.clone();
    }
}
