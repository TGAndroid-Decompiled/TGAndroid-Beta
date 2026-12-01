package defpackage;
public final class m9e {
    public static final m9e b;
    public static final m9e c;
    public static final m9e[] d;
    public static final m9e[] e;
    public final byte a;
    m9e EF0;

    static {
        iee ieeVar = iee.DOUBLE;
        m9e m9eVar = new m9e("DOUBLE", 0, 0, 1, ieeVar);
        iee ieeVar2 = iee.FLOAT;
        m9e m9eVar2 = new m9e("FLOAT", 1, 1, 1, ieeVar2);
        iee ieeVar3 = iee.LONG;
        m9e m9eVar3 = new m9e("INT64", 2, 2, 1, ieeVar3);
        m9e m9eVar4 = new m9e("UINT64", 3, 3, 1, ieeVar3);
        iee ieeVar4 = iee.INT;
        m9e m9eVar5 = new m9e("INT32", 4, 4, 1, ieeVar4);
        m9e m9eVar6 = new m9e("FIXED64", 5, 5, 1, ieeVar3);
        m9e m9eVar7 = new m9e("FIXED32", 6, 6, 1, ieeVar4);
        iee ieeVar5 = iee.BOOLEAN;
        m9e m9eVar8 = new m9e("BOOL", 7, 7, 1, ieeVar5);
        iee ieeVar6 = iee.STRING;
        m9e m9eVar9 = new m9e("STRING", 8, 8, 1, ieeVar6);
        iee ieeVar7 = iee.MESSAGE;
        m9e m9eVar10 = new m9e("MESSAGE", 9, 9, 1, ieeVar7);
        iee ieeVar8 = iee.BYTE_STRING;
        m9e m9eVar11 = new m9e("BYTES", 10, 10, 1, ieeVar8);
        m9e m9eVar12 = new m9e("UINT32", 11, 11, 1, ieeVar4);
        iee ieeVar9 = iee.ENUM;
        m9e m9eVar13 = new m9e("ENUM", 12, 12, 1, ieeVar9);
        m9e m9eVar14 = new m9e("SFIXED32", 13, 13, 1, ieeVar4);
        m9e m9eVar15 = new m9e("SFIXED64", 14, 14, 1, ieeVar3);
        m9e m9eVar16 = new m9e("SINT32", 15, 15, 1, ieeVar4);
        m9e m9eVar17 = new m9e("SINT64", 16, 16, 1, ieeVar3);
        m9e m9eVar18 = new m9e("GROUP", 17, 17, 1, ieeVar7);
        m9e m9eVar19 = new m9e("DOUBLE_LIST", 18, 18, 2, ieeVar);
        m9e m9eVar20 = new m9e("FLOAT_LIST", 19, 19, 2, ieeVar2);
        m9e m9eVar21 = new m9e("INT64_LIST", 20, 20, 2, ieeVar3);
        m9e m9eVar22 = new m9e("UINT64_LIST", 21, 21, 2, ieeVar3);
        m9e m9eVar23 = new m9e("INT32_LIST", 22, 22, 2, ieeVar4);
        m9e m9eVar24 = new m9e("FIXED64_LIST", 23, 23, 2, ieeVar3);
        m9e m9eVar25 = new m9e("FIXED32_LIST", 24, 24, 2, ieeVar4);
        m9e m9eVar26 = new m9e("BOOL_LIST", 25, 25, 2, ieeVar5);
        m9e m9eVar27 = new m9e("STRING_LIST", 26, 26, 2, ieeVar6);
        m9e m9eVar28 = new m9e("MESSAGE_LIST", 27, 27, 2, ieeVar7);
        m9e m9eVar29 = new m9e("BYTES_LIST", 28, 28, 2, ieeVar8);
        m9e m9eVar30 = new m9e("UINT32_LIST", 29, 29, 2, ieeVar4);
        m9e m9eVar31 = new m9e("ENUM_LIST", 30, 30, 2, ieeVar9);
        m9e m9eVar32 = new m9e("SFIXED32_LIST", 31, 31, 2, ieeVar4);
        m9e m9eVar33 = new m9e("SFIXED64_LIST", 32, 32, 2, ieeVar3);
        m9e m9eVar34 = new m9e("SINT32_LIST", 33, 33, 2, ieeVar4);
        m9e m9eVar35 = new m9e("SINT64_LIST", 34, 34, 2, ieeVar3);
        m9e m9eVar36 = new m9e("DOUBLE_LIST_PACKED", 35, 35, 3, ieeVar);
        b = m9eVar36;
        m9e m9eVar37 = new m9e("FLOAT_LIST_PACKED", 36, 36, 3, ieeVar2);
        m9e m9eVar38 = new m9e("INT64_LIST_PACKED", 37, 37, 3, ieeVar3);
        m9e m9eVar39 = new m9e("UINT64_LIST_PACKED", 38, 38, 3, ieeVar3);
        m9e m9eVar40 = new m9e("INT32_LIST_PACKED", 39, 39, 3, ieeVar4);
        m9e m9eVar41 = new m9e("FIXED64_LIST_PACKED", 40, 40, 3, ieeVar3);
        m9e m9eVar42 = new m9e("FIXED32_LIST_PACKED", 41, 41, 3, ieeVar4);
        m9e m9eVar43 = new m9e("BOOL_LIST_PACKED", 42, 42, 3, ieeVar5);
        m9e m9eVar44 = new m9e("UINT32_LIST_PACKED", 43, 43, 3, ieeVar4);
        m9e m9eVar45 = new m9e("ENUM_LIST_PACKED", 44, 44, 3, ieeVar9);
        m9e m9eVar46 = new m9e("SFIXED32_LIST_PACKED", 45, 45, 3, ieeVar4);
        m9e m9eVar47 = new m9e("SFIXED64_LIST_PACKED", 46, 46, 3, ieeVar3);
        m9e m9eVar48 = new m9e("SINT32_LIST_PACKED", 47, 47, 3, ieeVar4);
        m9e m9eVar49 = new m9e("SINT64_LIST_PACKED", 48, 48, 3, ieeVar3);
        c = m9eVar49;
        e = new m9e[]{m9eVar, m9eVar2, m9eVar3, m9eVar4, m9eVar5, m9eVar6, m9eVar7, m9eVar8, m9eVar9, m9eVar10, m9eVar11, m9eVar12, m9eVar13, m9eVar14, m9eVar15, m9eVar16, m9eVar17, m9eVar18, m9eVar19, m9eVar20, m9eVar21, m9eVar22, m9eVar23, m9eVar24, m9eVar25, m9eVar26, m9eVar27, m9eVar28, m9eVar29, m9eVar30, m9eVar31, m9eVar32, m9eVar33, m9eVar34, m9eVar35, m9eVar36, m9eVar37, m9eVar38, m9eVar39, m9eVar40, m9eVar41, m9eVar42, m9eVar43, m9eVar44, m9eVar45, m9eVar46, m9eVar47, m9eVar48, m9eVar49, new m9e("GROUP_LIST", 49, 49, 2, ieeVar7), new m9e("MAP", 50, 50, 4, iee.VOID)};
        m9e[] values = values();
        d = new m9e[values.length];
        for (m9e m9eVar50 : values) {
            d[m9eVar50.a] = m9eVar50;
        }
    }

    public m9e(String str, int i, int i2, int i3, iee ieeVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = ieeVar.a;
            }
        } else {
            Class cls2 = ieeVar.a;
        }
        if (i3 == 1) {
            iee ieeVar2 = iee.VOID;
            ieeVar.ordinal();
        }
    }

    public static m9e[] values() {
        return (m9e[]) e.clone();
    }
}
