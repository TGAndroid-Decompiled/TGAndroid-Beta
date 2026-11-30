package defpackage;
public final class q6e {
    public static final q6e b;
    public static final q6e c;
    public static final q6e[] d;
    public static final q6e[] e;
    public final byte a;
    q6e EF0;

    static {
        mbe mbeVar = mbe.DOUBLE;
        q6e q6eVar = new q6e("DOUBLE", 0, 0, 1, mbeVar);
        mbe mbeVar2 = mbe.FLOAT;
        q6e q6eVar2 = new q6e("FLOAT", 1, 1, 1, mbeVar2);
        mbe mbeVar3 = mbe.LONG;
        q6e q6eVar3 = new q6e("INT64", 2, 2, 1, mbeVar3);
        q6e q6eVar4 = new q6e("UINT64", 3, 3, 1, mbeVar3);
        mbe mbeVar4 = mbe.INT;
        q6e q6eVar5 = new q6e("INT32", 4, 4, 1, mbeVar4);
        q6e q6eVar6 = new q6e("FIXED64", 5, 5, 1, mbeVar3);
        q6e q6eVar7 = new q6e("FIXED32", 6, 6, 1, mbeVar4);
        mbe mbeVar5 = mbe.BOOLEAN;
        q6e q6eVar8 = new q6e("BOOL", 7, 7, 1, mbeVar5);
        mbe mbeVar6 = mbe.STRING;
        q6e q6eVar9 = new q6e("STRING", 8, 8, 1, mbeVar6);
        mbe mbeVar7 = mbe.MESSAGE;
        q6e q6eVar10 = new q6e("MESSAGE", 9, 9, 1, mbeVar7);
        mbe mbeVar8 = mbe.BYTE_STRING;
        q6e q6eVar11 = new q6e("BYTES", 10, 10, 1, mbeVar8);
        q6e q6eVar12 = new q6e("UINT32", 11, 11, 1, mbeVar4);
        mbe mbeVar9 = mbe.ENUM;
        q6e q6eVar13 = new q6e("ENUM", 12, 12, 1, mbeVar9);
        q6e q6eVar14 = new q6e("SFIXED32", 13, 13, 1, mbeVar4);
        q6e q6eVar15 = new q6e("SFIXED64", 14, 14, 1, mbeVar3);
        q6e q6eVar16 = new q6e("SINT32", 15, 15, 1, mbeVar4);
        q6e q6eVar17 = new q6e("SINT64", 16, 16, 1, mbeVar3);
        q6e q6eVar18 = new q6e("GROUP", 17, 17, 1, mbeVar7);
        q6e q6eVar19 = new q6e("DOUBLE_LIST", 18, 18, 2, mbeVar);
        q6e q6eVar20 = new q6e("FLOAT_LIST", 19, 19, 2, mbeVar2);
        q6e q6eVar21 = new q6e("INT64_LIST", 20, 20, 2, mbeVar3);
        q6e q6eVar22 = new q6e("UINT64_LIST", 21, 21, 2, mbeVar3);
        q6e q6eVar23 = new q6e("INT32_LIST", 22, 22, 2, mbeVar4);
        q6e q6eVar24 = new q6e("FIXED64_LIST", 23, 23, 2, mbeVar3);
        q6e q6eVar25 = new q6e("FIXED32_LIST", 24, 24, 2, mbeVar4);
        q6e q6eVar26 = new q6e("BOOL_LIST", 25, 25, 2, mbeVar5);
        q6e q6eVar27 = new q6e("STRING_LIST", 26, 26, 2, mbeVar6);
        q6e q6eVar28 = new q6e("MESSAGE_LIST", 27, 27, 2, mbeVar7);
        q6e q6eVar29 = new q6e("BYTES_LIST", 28, 28, 2, mbeVar8);
        q6e q6eVar30 = new q6e("UINT32_LIST", 29, 29, 2, mbeVar4);
        q6e q6eVar31 = new q6e("ENUM_LIST", 30, 30, 2, mbeVar9);
        q6e q6eVar32 = new q6e("SFIXED32_LIST", 31, 31, 2, mbeVar4);
        q6e q6eVar33 = new q6e("SFIXED64_LIST", 32, 32, 2, mbeVar3);
        q6e q6eVar34 = new q6e("SINT32_LIST", 33, 33, 2, mbeVar4);
        q6e q6eVar35 = new q6e("SINT64_LIST", 34, 34, 2, mbeVar3);
        q6e q6eVar36 = new q6e("DOUBLE_LIST_PACKED", 35, 35, 3, mbeVar);
        b = q6eVar36;
        q6e q6eVar37 = new q6e("FLOAT_LIST_PACKED", 36, 36, 3, mbeVar2);
        q6e q6eVar38 = new q6e("INT64_LIST_PACKED", 37, 37, 3, mbeVar3);
        q6e q6eVar39 = new q6e("UINT64_LIST_PACKED", 38, 38, 3, mbeVar3);
        q6e q6eVar40 = new q6e("INT32_LIST_PACKED", 39, 39, 3, mbeVar4);
        q6e q6eVar41 = new q6e("FIXED64_LIST_PACKED", 40, 40, 3, mbeVar3);
        q6e q6eVar42 = new q6e("FIXED32_LIST_PACKED", 41, 41, 3, mbeVar4);
        q6e q6eVar43 = new q6e("BOOL_LIST_PACKED", 42, 42, 3, mbeVar5);
        q6e q6eVar44 = new q6e("UINT32_LIST_PACKED", 43, 43, 3, mbeVar4);
        q6e q6eVar45 = new q6e("ENUM_LIST_PACKED", 44, 44, 3, mbeVar9);
        q6e q6eVar46 = new q6e("SFIXED32_LIST_PACKED", 45, 45, 3, mbeVar4);
        q6e q6eVar47 = new q6e("SFIXED64_LIST_PACKED", 46, 46, 3, mbeVar3);
        q6e q6eVar48 = new q6e("SINT32_LIST_PACKED", 47, 47, 3, mbeVar4);
        q6e q6eVar49 = new q6e("SINT64_LIST_PACKED", 48, 48, 3, mbeVar3);
        c = q6eVar49;
        e = new q6e[]{q6eVar, q6eVar2, q6eVar3, q6eVar4, q6eVar5, q6eVar6, q6eVar7, q6eVar8, q6eVar9, q6eVar10, q6eVar11, q6eVar12, q6eVar13, q6eVar14, q6eVar15, q6eVar16, q6eVar17, q6eVar18, q6eVar19, q6eVar20, q6eVar21, q6eVar22, q6eVar23, q6eVar24, q6eVar25, q6eVar26, q6eVar27, q6eVar28, q6eVar29, q6eVar30, q6eVar31, q6eVar32, q6eVar33, q6eVar34, q6eVar35, q6eVar36, q6eVar37, q6eVar38, q6eVar39, q6eVar40, q6eVar41, q6eVar42, q6eVar43, q6eVar44, q6eVar45, q6eVar46, q6eVar47, q6eVar48, q6eVar49, new q6e("GROUP_LIST", 49, 49, 2, mbeVar7), new q6e("MAP", 50, 50, 4, mbe.VOID)};
        q6e[] values = values();
        d = new q6e[values.length];
        for (q6e q6eVar50 : values) {
            d[q6eVar50.a] = q6eVar50;
        }
    }

    public q6e(String str, int i, int i2, int i3, mbe mbeVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = mbeVar.a;
            }
        } else {
            Class cls2 = mbeVar.a;
        }
        if (i3 == 1) {
            mbe mbeVar2 = mbe.VOID;
            mbeVar.ordinal();
        }
    }

    public static q6e[] values() {
        return (q6e[]) e.clone();
    }
}
