package defpackage;
public final class u5g {
    public static final u5g b;
    public static final u5g c;
    public static final u5g[] d;
    public static final u5g[] e;
    public final byte a;
    u5g EF0;

    static {
        p6g p6gVar = p6g.DOUBLE;
        u5g u5gVar = new u5g("DOUBLE", 0, 0, 1, p6gVar);
        p6g p6gVar2 = p6g.FLOAT;
        u5g u5gVar2 = new u5g("FLOAT", 1, 1, 1, p6gVar2);
        p6g p6gVar3 = p6g.LONG;
        u5g u5gVar3 = new u5g("INT64", 2, 2, 1, p6gVar3);
        u5g u5gVar4 = new u5g("UINT64", 3, 3, 1, p6gVar3);
        p6g p6gVar4 = p6g.INT;
        u5g u5gVar5 = new u5g("INT32", 4, 4, 1, p6gVar4);
        u5g u5gVar6 = new u5g("FIXED64", 5, 5, 1, p6gVar3);
        u5g u5gVar7 = new u5g("FIXED32", 6, 6, 1, p6gVar4);
        p6g p6gVar5 = p6g.BOOLEAN;
        u5g u5gVar8 = new u5g("BOOL", 7, 7, 1, p6gVar5);
        p6g p6gVar6 = p6g.STRING;
        u5g u5gVar9 = new u5g("STRING", 8, 8, 1, p6gVar6);
        p6g p6gVar7 = p6g.MESSAGE;
        u5g u5gVar10 = new u5g("MESSAGE", 9, 9, 1, p6gVar7);
        p6g p6gVar8 = p6g.BYTE_STRING;
        u5g u5gVar11 = new u5g("BYTES", 10, 10, 1, p6gVar8);
        u5g u5gVar12 = new u5g("UINT32", 11, 11, 1, p6gVar4);
        p6g p6gVar9 = p6g.ENUM;
        u5g u5gVar13 = new u5g("ENUM", 12, 12, 1, p6gVar9);
        u5g u5gVar14 = new u5g("SFIXED32", 13, 13, 1, p6gVar4);
        u5g u5gVar15 = new u5g("SFIXED64", 14, 14, 1, p6gVar3);
        u5g u5gVar16 = new u5g("SINT32", 15, 15, 1, p6gVar4);
        u5g u5gVar17 = new u5g("SINT64", 16, 16, 1, p6gVar3);
        u5g u5gVar18 = new u5g("GROUP", 17, 17, 1, p6gVar7);
        u5g u5gVar19 = new u5g("DOUBLE_LIST", 18, 18, 2, p6gVar);
        u5g u5gVar20 = new u5g("FLOAT_LIST", 19, 19, 2, p6gVar2);
        u5g u5gVar21 = new u5g("INT64_LIST", 20, 20, 2, p6gVar3);
        u5g u5gVar22 = new u5g("UINT64_LIST", 21, 21, 2, p6gVar3);
        u5g u5gVar23 = new u5g("INT32_LIST", 22, 22, 2, p6gVar4);
        u5g u5gVar24 = new u5g("FIXED64_LIST", 23, 23, 2, p6gVar3);
        u5g u5gVar25 = new u5g("FIXED32_LIST", 24, 24, 2, p6gVar4);
        u5g u5gVar26 = new u5g("BOOL_LIST", 25, 25, 2, p6gVar5);
        u5g u5gVar27 = new u5g("STRING_LIST", 26, 26, 2, p6gVar6);
        u5g u5gVar28 = new u5g("MESSAGE_LIST", 27, 27, 2, p6gVar7);
        u5g u5gVar29 = new u5g("BYTES_LIST", 28, 28, 2, p6gVar8);
        u5g u5gVar30 = new u5g("UINT32_LIST", 29, 29, 2, p6gVar4);
        u5g u5gVar31 = new u5g("ENUM_LIST", 30, 30, 2, p6gVar9);
        u5g u5gVar32 = new u5g("SFIXED32_LIST", 31, 31, 2, p6gVar4);
        u5g u5gVar33 = new u5g("SFIXED64_LIST", 32, 32, 2, p6gVar3);
        u5g u5gVar34 = new u5g("SINT32_LIST", 33, 33, 2, p6gVar4);
        u5g u5gVar35 = new u5g("SINT64_LIST", 34, 34, 2, p6gVar3);
        u5g u5gVar36 = new u5g("DOUBLE_LIST_PACKED", 35, 35, 3, p6gVar);
        b = u5gVar36;
        u5g u5gVar37 = new u5g("FLOAT_LIST_PACKED", 36, 36, 3, p6gVar2);
        u5g u5gVar38 = new u5g("INT64_LIST_PACKED", 37, 37, 3, p6gVar3);
        u5g u5gVar39 = new u5g("UINT64_LIST_PACKED", 38, 38, 3, p6gVar3);
        u5g u5gVar40 = new u5g("INT32_LIST_PACKED", 39, 39, 3, p6gVar4);
        u5g u5gVar41 = new u5g("FIXED64_LIST_PACKED", 40, 40, 3, p6gVar3);
        u5g u5gVar42 = new u5g("FIXED32_LIST_PACKED", 41, 41, 3, p6gVar4);
        u5g u5gVar43 = new u5g("BOOL_LIST_PACKED", 42, 42, 3, p6gVar5);
        u5g u5gVar44 = new u5g("UINT32_LIST_PACKED", 43, 43, 3, p6gVar4);
        u5g u5gVar45 = new u5g("ENUM_LIST_PACKED", 44, 44, 3, p6gVar9);
        u5g u5gVar46 = new u5g("SFIXED32_LIST_PACKED", 45, 45, 3, p6gVar4);
        u5g u5gVar47 = new u5g("SFIXED64_LIST_PACKED", 46, 46, 3, p6gVar3);
        u5g u5gVar48 = new u5g("SINT32_LIST_PACKED", 47, 47, 3, p6gVar4);
        u5g u5gVar49 = new u5g("SINT64_LIST_PACKED", 48, 48, 3, p6gVar3);
        c = u5gVar49;
        e = new u5g[]{u5gVar, u5gVar2, u5gVar3, u5gVar4, u5gVar5, u5gVar6, u5gVar7, u5gVar8, u5gVar9, u5gVar10, u5gVar11, u5gVar12, u5gVar13, u5gVar14, u5gVar15, u5gVar16, u5gVar17, u5gVar18, u5gVar19, u5gVar20, u5gVar21, u5gVar22, u5gVar23, u5gVar24, u5gVar25, u5gVar26, u5gVar27, u5gVar28, u5gVar29, u5gVar30, u5gVar31, u5gVar32, u5gVar33, u5gVar34, u5gVar35, u5gVar36, u5gVar37, u5gVar38, u5gVar39, u5gVar40, u5gVar41, u5gVar42, u5gVar43, u5gVar44, u5gVar45, u5gVar46, u5gVar47, u5gVar48, u5gVar49, new u5g("GROUP_LIST", 49, 49, 2, p6gVar7), new u5g("MAP", 50, 50, 4, p6g.VOID)};
        u5g[] values = values();
        d = new u5g[values.length];
        for (u5g u5gVar50 : values) {
            d[u5gVar50.a] = u5gVar50;
        }
    }

    public u5g(String str, int i, int i2, int i3, p6g p6gVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = p6gVar.a;
            }
        } else {
            Class cls2 = p6gVar.a;
        }
        if (i3 == 1) {
            p6g p6gVar2 = p6g.VOID;
            p6gVar.ordinal();
        }
    }

    public static u5g[] values() {
        return (u5g[]) e.clone();
    }
}
