package defpackage;
public final class j9e {
    public static final j9e b;
    public static final j9e c;
    public static final j9e[] d;
    public static final j9e[] e;
    public final byte a;
    j9e EF0;

    static {
        fee feeVar = fee.DOUBLE;
        j9e j9eVar = new j9e("DOUBLE", 0, 0, 1, feeVar);
        fee feeVar2 = fee.FLOAT;
        j9e j9eVar2 = new j9e("FLOAT", 1, 1, 1, feeVar2);
        fee feeVar3 = fee.LONG;
        j9e j9eVar3 = new j9e("INT64", 2, 2, 1, feeVar3);
        j9e j9eVar4 = new j9e("UINT64", 3, 3, 1, feeVar3);
        fee feeVar4 = fee.INT;
        j9e j9eVar5 = new j9e("INT32", 4, 4, 1, feeVar4);
        j9e j9eVar6 = new j9e("FIXED64", 5, 5, 1, feeVar3);
        j9e j9eVar7 = new j9e("FIXED32", 6, 6, 1, feeVar4);
        fee feeVar5 = fee.BOOLEAN;
        j9e j9eVar8 = new j9e("BOOL", 7, 7, 1, feeVar5);
        fee feeVar6 = fee.STRING;
        j9e j9eVar9 = new j9e("STRING", 8, 8, 1, feeVar6);
        fee feeVar7 = fee.MESSAGE;
        j9e j9eVar10 = new j9e("MESSAGE", 9, 9, 1, feeVar7);
        fee feeVar8 = fee.BYTE_STRING;
        j9e j9eVar11 = new j9e("BYTES", 10, 10, 1, feeVar8);
        j9e j9eVar12 = new j9e("UINT32", 11, 11, 1, feeVar4);
        fee feeVar9 = fee.ENUM;
        j9e j9eVar13 = new j9e("ENUM", 12, 12, 1, feeVar9);
        j9e j9eVar14 = new j9e("SFIXED32", 13, 13, 1, feeVar4);
        j9e j9eVar15 = new j9e("SFIXED64", 14, 14, 1, feeVar3);
        j9e j9eVar16 = new j9e("SINT32", 15, 15, 1, feeVar4);
        j9e j9eVar17 = new j9e("SINT64", 16, 16, 1, feeVar3);
        j9e j9eVar18 = new j9e("GROUP", 17, 17, 1, feeVar7);
        j9e j9eVar19 = new j9e("DOUBLE_LIST", 18, 18, 2, feeVar);
        j9e j9eVar20 = new j9e("FLOAT_LIST", 19, 19, 2, feeVar2);
        j9e j9eVar21 = new j9e("INT64_LIST", 20, 20, 2, feeVar3);
        j9e j9eVar22 = new j9e("UINT64_LIST", 21, 21, 2, feeVar3);
        j9e j9eVar23 = new j9e("INT32_LIST", 22, 22, 2, feeVar4);
        j9e j9eVar24 = new j9e("FIXED64_LIST", 23, 23, 2, feeVar3);
        j9e j9eVar25 = new j9e("FIXED32_LIST", 24, 24, 2, feeVar4);
        j9e j9eVar26 = new j9e("BOOL_LIST", 25, 25, 2, feeVar5);
        j9e j9eVar27 = new j9e("STRING_LIST", 26, 26, 2, feeVar6);
        j9e j9eVar28 = new j9e("MESSAGE_LIST", 27, 27, 2, feeVar7);
        j9e j9eVar29 = new j9e("BYTES_LIST", 28, 28, 2, feeVar8);
        j9e j9eVar30 = new j9e("UINT32_LIST", 29, 29, 2, feeVar4);
        j9e j9eVar31 = new j9e("ENUM_LIST", 30, 30, 2, feeVar9);
        j9e j9eVar32 = new j9e("SFIXED32_LIST", 31, 31, 2, feeVar4);
        j9e j9eVar33 = new j9e("SFIXED64_LIST", 32, 32, 2, feeVar3);
        j9e j9eVar34 = new j9e("SINT32_LIST", 33, 33, 2, feeVar4);
        j9e j9eVar35 = new j9e("SINT64_LIST", 34, 34, 2, feeVar3);
        j9e j9eVar36 = new j9e("DOUBLE_LIST_PACKED", 35, 35, 3, feeVar);
        b = j9eVar36;
        j9e j9eVar37 = new j9e("FLOAT_LIST_PACKED", 36, 36, 3, feeVar2);
        j9e j9eVar38 = new j9e("INT64_LIST_PACKED", 37, 37, 3, feeVar3);
        j9e j9eVar39 = new j9e("UINT64_LIST_PACKED", 38, 38, 3, feeVar3);
        j9e j9eVar40 = new j9e("INT32_LIST_PACKED", 39, 39, 3, feeVar4);
        j9e j9eVar41 = new j9e("FIXED64_LIST_PACKED", 40, 40, 3, feeVar3);
        j9e j9eVar42 = new j9e("FIXED32_LIST_PACKED", 41, 41, 3, feeVar4);
        j9e j9eVar43 = new j9e("BOOL_LIST_PACKED", 42, 42, 3, feeVar5);
        j9e j9eVar44 = new j9e("UINT32_LIST_PACKED", 43, 43, 3, feeVar4);
        j9e j9eVar45 = new j9e("ENUM_LIST_PACKED", 44, 44, 3, feeVar9);
        j9e j9eVar46 = new j9e("SFIXED32_LIST_PACKED", 45, 45, 3, feeVar4);
        j9e j9eVar47 = new j9e("SFIXED64_LIST_PACKED", 46, 46, 3, feeVar3);
        j9e j9eVar48 = new j9e("SINT32_LIST_PACKED", 47, 47, 3, feeVar4);
        j9e j9eVar49 = new j9e("SINT64_LIST_PACKED", 48, 48, 3, feeVar3);
        c = j9eVar49;
        e = new j9e[]{j9eVar, j9eVar2, j9eVar3, j9eVar4, j9eVar5, j9eVar6, j9eVar7, j9eVar8, j9eVar9, j9eVar10, j9eVar11, j9eVar12, j9eVar13, j9eVar14, j9eVar15, j9eVar16, j9eVar17, j9eVar18, j9eVar19, j9eVar20, j9eVar21, j9eVar22, j9eVar23, j9eVar24, j9eVar25, j9eVar26, j9eVar27, j9eVar28, j9eVar29, j9eVar30, j9eVar31, j9eVar32, j9eVar33, j9eVar34, j9eVar35, j9eVar36, j9eVar37, j9eVar38, j9eVar39, j9eVar40, j9eVar41, j9eVar42, j9eVar43, j9eVar44, j9eVar45, j9eVar46, j9eVar47, j9eVar48, j9eVar49, new j9e("GROUP_LIST", 49, 49, 2, feeVar7), new j9e("MAP", 50, 50, 4, fee.VOID)};
        j9e[] values = values();
        d = new j9e[values.length];
        for (j9e j9eVar50 : values) {
            d[j9eVar50.a] = j9eVar50;
        }
    }

    public j9e(String str, int i, int i2, int i3, fee feeVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = feeVar.a;
            }
        } else {
            Class cls2 = feeVar.a;
        }
        if (i3 == 1) {
            fee feeVar2 = fee.VOID;
            feeVar.ordinal();
        }
    }

    public static j9e[] values() {
        return (j9e[]) e.clone();
    }
}
