package defpackage;
public final class epe {
    public static final epe b;
    public static final epe c;
    public static final epe[] d;
    public static final epe[] e;
    public final byte a;
    epe EF0;

    static {
        aue aueVar = aue.DOUBLE;
        epe epeVar = new epe("DOUBLE", 0, 0, 1, aueVar);
        aue aueVar2 = aue.FLOAT;
        epe epeVar2 = new epe("FLOAT", 1, 1, 1, aueVar2);
        aue aueVar3 = aue.LONG;
        epe epeVar3 = new epe("INT64", 2, 2, 1, aueVar3);
        epe epeVar4 = new epe("UINT64", 3, 3, 1, aueVar3);
        aue aueVar4 = aue.INT;
        epe epeVar5 = new epe("INT32", 4, 4, 1, aueVar4);
        epe epeVar6 = new epe("FIXED64", 5, 5, 1, aueVar3);
        epe epeVar7 = new epe("FIXED32", 6, 6, 1, aueVar4);
        aue aueVar5 = aue.BOOLEAN;
        epe epeVar8 = new epe("BOOL", 7, 7, 1, aueVar5);
        aue aueVar6 = aue.STRING;
        epe epeVar9 = new epe("STRING", 8, 8, 1, aueVar6);
        aue aueVar7 = aue.MESSAGE;
        epe epeVar10 = new epe("MESSAGE", 9, 9, 1, aueVar7);
        aue aueVar8 = aue.BYTE_STRING;
        epe epeVar11 = new epe("BYTES", 10, 10, 1, aueVar8);
        epe epeVar12 = new epe("UINT32", 11, 11, 1, aueVar4);
        aue aueVar9 = aue.ENUM;
        epe epeVar13 = new epe("ENUM", 12, 12, 1, aueVar9);
        epe epeVar14 = new epe("SFIXED32", 13, 13, 1, aueVar4);
        epe epeVar15 = new epe("SFIXED64", 14, 14, 1, aueVar3);
        epe epeVar16 = new epe("SINT32", 15, 15, 1, aueVar4);
        epe epeVar17 = new epe("SINT64", 16, 16, 1, aueVar3);
        epe epeVar18 = new epe("GROUP", 17, 17, 1, aueVar7);
        epe epeVar19 = new epe("DOUBLE_LIST", 18, 18, 2, aueVar);
        epe epeVar20 = new epe("FLOAT_LIST", 19, 19, 2, aueVar2);
        epe epeVar21 = new epe("INT64_LIST", 20, 20, 2, aueVar3);
        epe epeVar22 = new epe("UINT64_LIST", 21, 21, 2, aueVar3);
        epe epeVar23 = new epe("INT32_LIST", 22, 22, 2, aueVar4);
        epe epeVar24 = new epe("FIXED64_LIST", 23, 23, 2, aueVar3);
        epe epeVar25 = new epe("FIXED32_LIST", 24, 24, 2, aueVar4);
        epe epeVar26 = new epe("BOOL_LIST", 25, 25, 2, aueVar5);
        epe epeVar27 = new epe("STRING_LIST", 26, 26, 2, aueVar6);
        epe epeVar28 = new epe("MESSAGE_LIST", 27, 27, 2, aueVar7);
        epe epeVar29 = new epe("BYTES_LIST", 28, 28, 2, aueVar8);
        epe epeVar30 = new epe("UINT32_LIST", 29, 29, 2, aueVar4);
        epe epeVar31 = new epe("ENUM_LIST", 30, 30, 2, aueVar9);
        epe epeVar32 = new epe("SFIXED32_LIST", 31, 31, 2, aueVar4);
        epe epeVar33 = new epe("SFIXED64_LIST", 32, 32, 2, aueVar3);
        epe epeVar34 = new epe("SINT32_LIST", 33, 33, 2, aueVar4);
        epe epeVar35 = new epe("SINT64_LIST", 34, 34, 2, aueVar3);
        epe epeVar36 = new epe("DOUBLE_LIST_PACKED", 35, 35, 3, aueVar);
        b = epeVar36;
        epe epeVar37 = new epe("FLOAT_LIST_PACKED", 36, 36, 3, aueVar2);
        epe epeVar38 = new epe("INT64_LIST_PACKED", 37, 37, 3, aueVar3);
        epe epeVar39 = new epe("UINT64_LIST_PACKED", 38, 38, 3, aueVar3);
        epe epeVar40 = new epe("INT32_LIST_PACKED", 39, 39, 3, aueVar4);
        epe epeVar41 = new epe("FIXED64_LIST_PACKED", 40, 40, 3, aueVar3);
        epe epeVar42 = new epe("FIXED32_LIST_PACKED", 41, 41, 3, aueVar4);
        epe epeVar43 = new epe("BOOL_LIST_PACKED", 42, 42, 3, aueVar5);
        epe epeVar44 = new epe("UINT32_LIST_PACKED", 43, 43, 3, aueVar4);
        epe epeVar45 = new epe("ENUM_LIST_PACKED", 44, 44, 3, aueVar9);
        epe epeVar46 = new epe("SFIXED32_LIST_PACKED", 45, 45, 3, aueVar4);
        epe epeVar47 = new epe("SFIXED64_LIST_PACKED", 46, 46, 3, aueVar3);
        epe epeVar48 = new epe("SINT32_LIST_PACKED", 47, 47, 3, aueVar4);
        epe epeVar49 = new epe("SINT64_LIST_PACKED", 48, 48, 3, aueVar3);
        c = epeVar49;
        e = new epe[]{epeVar, epeVar2, epeVar3, epeVar4, epeVar5, epeVar6, epeVar7, epeVar8, epeVar9, epeVar10, epeVar11, epeVar12, epeVar13, epeVar14, epeVar15, epeVar16, epeVar17, epeVar18, epeVar19, epeVar20, epeVar21, epeVar22, epeVar23, epeVar24, epeVar25, epeVar26, epeVar27, epeVar28, epeVar29, epeVar30, epeVar31, epeVar32, epeVar33, epeVar34, epeVar35, epeVar36, epeVar37, epeVar38, epeVar39, epeVar40, epeVar41, epeVar42, epeVar43, epeVar44, epeVar45, epeVar46, epeVar47, epeVar48, epeVar49, new epe("GROUP_LIST", 49, 49, 2, aueVar7), new epe("MAP", 50, 50, 4, aue.VOID)};
        epe[] values = values();
        d = new epe[values.length];
        for (epe epeVar50 : values) {
            d[epeVar50.a] = epeVar50;
        }
    }

    public epe(String str, int i, int i2, int i3, aue aueVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = aueVar.a;
            }
        } else {
            Class cls2 = aueVar.a;
        }
        if (i3 == 1) {
            aue aueVar2 = aue.VOID;
            aueVar.ordinal();
        }
    }

    public static epe[] values() {
        return (epe[]) e.clone();
    }
}
