package defpackage;
public final class trh {
    public static final trh b;
    public static final trh c;
    public static final trh[] d;
    public static final trh[] e;
    public final byte a;
    trh EF0;

    static {
        kvh kvhVar = kvh.DOUBLE;
        trh trhVar = new trh("DOUBLE", 0, 0, 1, kvhVar);
        kvh kvhVar2 = kvh.FLOAT;
        trh trhVar2 = new trh("FLOAT", 1, 1, 1, kvhVar2);
        kvh kvhVar3 = kvh.LONG;
        trh trhVar3 = new trh("INT64", 2, 2, 1, kvhVar3);
        trh trhVar4 = new trh("UINT64", 3, 3, 1, kvhVar3);
        kvh kvhVar4 = kvh.INT;
        trh trhVar5 = new trh("INT32", 4, 4, 1, kvhVar4);
        trh trhVar6 = new trh("FIXED64", 5, 5, 1, kvhVar3);
        trh trhVar7 = new trh("FIXED32", 6, 6, 1, kvhVar4);
        kvh kvhVar5 = kvh.BOOLEAN;
        trh trhVar8 = new trh("BOOL", 7, 7, 1, kvhVar5);
        kvh kvhVar6 = kvh.STRING;
        trh trhVar9 = new trh("STRING", 8, 8, 1, kvhVar6);
        kvh kvhVar7 = kvh.MESSAGE;
        trh trhVar10 = new trh("MESSAGE", 9, 9, 1, kvhVar7);
        kvh kvhVar8 = kvh.BYTE_STRING;
        trh trhVar11 = new trh("BYTES", 10, 10, 1, kvhVar8);
        trh trhVar12 = new trh("UINT32", 11, 11, 1, kvhVar4);
        kvh kvhVar9 = kvh.ENUM;
        trh trhVar13 = new trh("ENUM", 12, 12, 1, kvhVar9);
        trh trhVar14 = new trh("SFIXED32", 13, 13, 1, kvhVar4);
        trh trhVar15 = new trh("SFIXED64", 14, 14, 1, kvhVar3);
        trh trhVar16 = new trh("SINT32", 15, 15, 1, kvhVar4);
        trh trhVar17 = new trh("SINT64", 16, 16, 1, kvhVar3);
        trh trhVar18 = new trh("GROUP", 17, 17, 1, kvhVar7);
        trh trhVar19 = new trh("DOUBLE_LIST", 18, 18, 2, kvhVar);
        trh trhVar20 = new trh("FLOAT_LIST", 19, 19, 2, kvhVar2);
        trh trhVar21 = new trh("INT64_LIST", 20, 20, 2, kvhVar3);
        trh trhVar22 = new trh("UINT64_LIST", 21, 21, 2, kvhVar3);
        trh trhVar23 = new trh("INT32_LIST", 22, 22, 2, kvhVar4);
        trh trhVar24 = new trh("FIXED64_LIST", 23, 23, 2, kvhVar3);
        trh trhVar25 = new trh("FIXED32_LIST", 24, 24, 2, kvhVar4);
        trh trhVar26 = new trh("BOOL_LIST", 25, 25, 2, kvhVar5);
        trh trhVar27 = new trh("STRING_LIST", 26, 26, 2, kvhVar6);
        trh trhVar28 = new trh("MESSAGE_LIST", 27, 27, 2, kvhVar7);
        trh trhVar29 = new trh("BYTES_LIST", 28, 28, 2, kvhVar8);
        trh trhVar30 = new trh("UINT32_LIST", 29, 29, 2, kvhVar4);
        trh trhVar31 = new trh("ENUM_LIST", 30, 30, 2, kvhVar9);
        trh trhVar32 = new trh("SFIXED32_LIST", 31, 31, 2, kvhVar4);
        trh trhVar33 = new trh("SFIXED64_LIST", 32, 32, 2, kvhVar3);
        trh trhVar34 = new trh("SINT32_LIST", 33, 33, 2, kvhVar4);
        trh trhVar35 = new trh("SINT64_LIST", 34, 34, 2, kvhVar3);
        trh trhVar36 = new trh("DOUBLE_LIST_PACKED", 35, 35, 3, kvhVar);
        b = trhVar36;
        trh trhVar37 = new trh("FLOAT_LIST_PACKED", 36, 36, 3, kvhVar2);
        trh trhVar38 = new trh("INT64_LIST_PACKED", 37, 37, 3, kvhVar3);
        trh trhVar39 = new trh("UINT64_LIST_PACKED", 38, 38, 3, kvhVar3);
        trh trhVar40 = new trh("INT32_LIST_PACKED", 39, 39, 3, kvhVar4);
        trh trhVar41 = new trh("FIXED64_LIST_PACKED", 40, 40, 3, kvhVar3);
        trh trhVar42 = new trh("FIXED32_LIST_PACKED", 41, 41, 3, kvhVar4);
        trh trhVar43 = new trh("BOOL_LIST_PACKED", 42, 42, 3, kvhVar5);
        trh trhVar44 = new trh("UINT32_LIST_PACKED", 43, 43, 3, kvhVar4);
        trh trhVar45 = new trh("ENUM_LIST_PACKED", 44, 44, 3, kvhVar9);
        trh trhVar46 = new trh("SFIXED32_LIST_PACKED", 45, 45, 3, kvhVar4);
        trh trhVar47 = new trh("SFIXED64_LIST_PACKED", 46, 46, 3, kvhVar3);
        trh trhVar48 = new trh("SINT32_LIST_PACKED", 47, 47, 3, kvhVar4);
        trh trhVar49 = new trh("SINT64_LIST_PACKED", 48, 48, 3, kvhVar3);
        c = trhVar49;
        e = new trh[]{trhVar, trhVar2, trhVar3, trhVar4, trhVar5, trhVar6, trhVar7, trhVar8, trhVar9, trhVar10, trhVar11, trhVar12, trhVar13, trhVar14, trhVar15, trhVar16, trhVar17, trhVar18, trhVar19, trhVar20, trhVar21, trhVar22, trhVar23, trhVar24, trhVar25, trhVar26, trhVar27, trhVar28, trhVar29, trhVar30, trhVar31, trhVar32, trhVar33, trhVar34, trhVar35, trhVar36, trhVar37, trhVar38, trhVar39, trhVar40, trhVar41, trhVar42, trhVar43, trhVar44, trhVar45, trhVar46, trhVar47, trhVar48, trhVar49, new trh("GROUP_LIST", 49, 49, 2, kvhVar7), new trh("MAP", 50, 50, 4, kvh.VOID)};
        trh[] values = values();
        d = new trh[values.length];
        for (trh trhVar50 : values) {
            d[trhVar50.a] = trhVar50;
        }
    }

    public trh(String str, int i, int i2, int i3, kvh kvhVar) {
        this.a = i2;
        int i4 = dsh.a[nu8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = kvhVar.a;
            }
        } else {
            Class cls2 = kvhVar.a;
        }
        if (i3 == 1) {
            int i5 = dsh.b[kvhVar.ordinal()];
        }
    }

    public static trh[] values() {
        return (trh[]) e.clone();
    }
}
