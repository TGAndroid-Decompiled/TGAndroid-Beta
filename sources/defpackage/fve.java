package defpackage;
public final class fve {
    public static final fve b;
    public static final fve c;
    public static final fve[] d;
    public static final fve[] e;
    public final byte a;
    fve EF0;

    static {
        wye wyeVar = wye.DOUBLE;
        fve fveVar = new fve("DOUBLE", 0, 0, 1, wyeVar);
        wye wyeVar2 = wye.FLOAT;
        fve fveVar2 = new fve("FLOAT", 1, 1, 1, wyeVar2);
        wye wyeVar3 = wye.LONG;
        fve fveVar3 = new fve("INT64", 2, 2, 1, wyeVar3);
        fve fveVar4 = new fve("UINT64", 3, 3, 1, wyeVar3);
        wye wyeVar4 = wye.INT;
        fve fveVar5 = new fve("INT32", 4, 4, 1, wyeVar4);
        fve fveVar6 = new fve("FIXED64", 5, 5, 1, wyeVar3);
        fve fveVar7 = new fve("FIXED32", 6, 6, 1, wyeVar4);
        wye wyeVar5 = wye.BOOLEAN;
        fve fveVar8 = new fve("BOOL", 7, 7, 1, wyeVar5);
        wye wyeVar6 = wye.STRING;
        fve fveVar9 = new fve("STRING", 8, 8, 1, wyeVar6);
        wye wyeVar7 = wye.MESSAGE;
        fve fveVar10 = new fve("MESSAGE", 9, 9, 1, wyeVar7);
        wye wyeVar8 = wye.BYTE_STRING;
        fve fveVar11 = new fve("BYTES", 10, 10, 1, wyeVar8);
        fve fveVar12 = new fve("UINT32", 11, 11, 1, wyeVar4);
        wye wyeVar9 = wye.ENUM;
        fve fveVar13 = new fve("ENUM", 12, 12, 1, wyeVar9);
        fve fveVar14 = new fve("SFIXED32", 13, 13, 1, wyeVar4);
        fve fveVar15 = new fve("SFIXED64", 14, 14, 1, wyeVar3);
        fve fveVar16 = new fve("SINT32", 15, 15, 1, wyeVar4);
        fve fveVar17 = new fve("SINT64", 16, 16, 1, wyeVar3);
        fve fveVar18 = new fve("GROUP", 17, 17, 1, wyeVar7);
        fve fveVar19 = new fve("DOUBLE_LIST", 18, 18, 2, wyeVar);
        fve fveVar20 = new fve("FLOAT_LIST", 19, 19, 2, wyeVar2);
        fve fveVar21 = new fve("INT64_LIST", 20, 20, 2, wyeVar3);
        fve fveVar22 = new fve("UINT64_LIST", 21, 21, 2, wyeVar3);
        fve fveVar23 = new fve("INT32_LIST", 22, 22, 2, wyeVar4);
        fve fveVar24 = new fve("FIXED64_LIST", 23, 23, 2, wyeVar3);
        fve fveVar25 = new fve("FIXED32_LIST", 24, 24, 2, wyeVar4);
        fve fveVar26 = new fve("BOOL_LIST", 25, 25, 2, wyeVar5);
        fve fveVar27 = new fve("STRING_LIST", 26, 26, 2, wyeVar6);
        fve fveVar28 = new fve("MESSAGE_LIST", 27, 27, 2, wyeVar7);
        fve fveVar29 = new fve("BYTES_LIST", 28, 28, 2, wyeVar8);
        fve fveVar30 = new fve("UINT32_LIST", 29, 29, 2, wyeVar4);
        fve fveVar31 = new fve("ENUM_LIST", 30, 30, 2, wyeVar9);
        fve fveVar32 = new fve("SFIXED32_LIST", 31, 31, 2, wyeVar4);
        fve fveVar33 = new fve("SFIXED64_LIST", 32, 32, 2, wyeVar3);
        fve fveVar34 = new fve("SINT32_LIST", 33, 33, 2, wyeVar4);
        fve fveVar35 = new fve("SINT64_LIST", 34, 34, 2, wyeVar3);
        fve fveVar36 = new fve("DOUBLE_LIST_PACKED", 35, 35, 3, wyeVar);
        b = fveVar36;
        fve fveVar37 = new fve("FLOAT_LIST_PACKED", 36, 36, 3, wyeVar2);
        fve fveVar38 = new fve("INT64_LIST_PACKED", 37, 37, 3, wyeVar3);
        fve fveVar39 = new fve("UINT64_LIST_PACKED", 38, 38, 3, wyeVar3);
        fve fveVar40 = new fve("INT32_LIST_PACKED", 39, 39, 3, wyeVar4);
        fve fveVar41 = new fve("FIXED64_LIST_PACKED", 40, 40, 3, wyeVar3);
        fve fveVar42 = new fve("FIXED32_LIST_PACKED", 41, 41, 3, wyeVar4);
        fve fveVar43 = new fve("BOOL_LIST_PACKED", 42, 42, 3, wyeVar5);
        fve fveVar44 = new fve("UINT32_LIST_PACKED", 43, 43, 3, wyeVar4);
        fve fveVar45 = new fve("ENUM_LIST_PACKED", 44, 44, 3, wyeVar9);
        fve fveVar46 = new fve("SFIXED32_LIST_PACKED", 45, 45, 3, wyeVar4);
        fve fveVar47 = new fve("SFIXED64_LIST_PACKED", 46, 46, 3, wyeVar3);
        fve fveVar48 = new fve("SINT32_LIST_PACKED", 47, 47, 3, wyeVar4);
        fve fveVar49 = new fve("SINT64_LIST_PACKED", 48, 48, 3, wyeVar3);
        c = fveVar49;
        e = new fve[]{fveVar, fveVar2, fveVar3, fveVar4, fveVar5, fveVar6, fveVar7, fveVar8, fveVar9, fveVar10, fveVar11, fveVar12, fveVar13, fveVar14, fveVar15, fveVar16, fveVar17, fveVar18, fveVar19, fveVar20, fveVar21, fveVar22, fveVar23, fveVar24, fveVar25, fveVar26, fveVar27, fveVar28, fveVar29, fveVar30, fveVar31, fveVar32, fveVar33, fveVar34, fveVar35, fveVar36, fveVar37, fveVar38, fveVar39, fveVar40, fveVar41, fveVar42, fveVar43, fveVar44, fveVar45, fveVar46, fveVar47, fveVar48, fveVar49, new fve("GROUP_LIST", 49, 49, 2, wyeVar7), new fve("MAP", 50, 50, 4, wye.VOID)};
        fve[] values = values();
        d = new fve[values.length];
        for (fve fveVar50 : values) {
            d[fveVar50.a] = fveVar50;
        }
    }

    public fve(String str, int i, int i2, int i3, wye wyeVar) {
        this.a = i2;
        int i4 = pve.a[tn8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = wyeVar.a;
            }
        } else {
            Class cls2 = wyeVar.a;
        }
        if (i3 == 1) {
            int i5 = pve.b[wyeVar.ordinal()];
        }
    }

    public static fve[] values() {
        return (fve[]) e.clone();
    }
}
