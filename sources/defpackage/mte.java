package defpackage;
public final class mte {
    public static final mte b;
    public static final mte c;
    public static final mte[] d;
    public static final mte[] e;
    public final byte a;
    mte EF0;

    static {
        dxe dxeVar = dxe.DOUBLE;
        mte mteVar = new mte("DOUBLE", 0, 0, 1, dxeVar);
        dxe dxeVar2 = dxe.FLOAT;
        mte mteVar2 = new mte("FLOAT", 1, 1, 1, dxeVar2);
        dxe dxeVar3 = dxe.LONG;
        mte mteVar3 = new mte("INT64", 2, 2, 1, dxeVar3);
        mte mteVar4 = new mte("UINT64", 3, 3, 1, dxeVar3);
        dxe dxeVar4 = dxe.INT;
        mte mteVar5 = new mte("INT32", 4, 4, 1, dxeVar4);
        mte mteVar6 = new mte("FIXED64", 5, 5, 1, dxeVar3);
        mte mteVar7 = new mte("FIXED32", 6, 6, 1, dxeVar4);
        dxe dxeVar5 = dxe.BOOLEAN;
        mte mteVar8 = new mte("BOOL", 7, 7, 1, dxeVar5);
        dxe dxeVar6 = dxe.STRING;
        mte mteVar9 = new mte("STRING", 8, 8, 1, dxeVar6);
        dxe dxeVar7 = dxe.MESSAGE;
        mte mteVar10 = new mte("MESSAGE", 9, 9, 1, dxeVar7);
        dxe dxeVar8 = dxe.BYTE_STRING;
        mte mteVar11 = new mte("BYTES", 10, 10, 1, dxeVar8);
        mte mteVar12 = new mte("UINT32", 11, 11, 1, dxeVar4);
        dxe dxeVar9 = dxe.ENUM;
        mte mteVar13 = new mte("ENUM", 12, 12, 1, dxeVar9);
        mte mteVar14 = new mte("SFIXED32", 13, 13, 1, dxeVar4);
        mte mteVar15 = new mte("SFIXED64", 14, 14, 1, dxeVar3);
        mte mteVar16 = new mte("SINT32", 15, 15, 1, dxeVar4);
        mte mteVar17 = new mte("SINT64", 16, 16, 1, dxeVar3);
        mte mteVar18 = new mte("GROUP", 17, 17, 1, dxeVar7);
        mte mteVar19 = new mte("DOUBLE_LIST", 18, 18, 2, dxeVar);
        mte mteVar20 = new mte("FLOAT_LIST", 19, 19, 2, dxeVar2);
        mte mteVar21 = new mte("INT64_LIST", 20, 20, 2, dxeVar3);
        mte mteVar22 = new mte("UINT64_LIST", 21, 21, 2, dxeVar3);
        mte mteVar23 = new mte("INT32_LIST", 22, 22, 2, dxeVar4);
        mte mteVar24 = new mte("FIXED64_LIST", 23, 23, 2, dxeVar3);
        mte mteVar25 = new mte("FIXED32_LIST", 24, 24, 2, dxeVar4);
        mte mteVar26 = new mte("BOOL_LIST", 25, 25, 2, dxeVar5);
        mte mteVar27 = new mte("STRING_LIST", 26, 26, 2, dxeVar6);
        mte mteVar28 = new mte("MESSAGE_LIST", 27, 27, 2, dxeVar7);
        mte mteVar29 = new mte("BYTES_LIST", 28, 28, 2, dxeVar8);
        mte mteVar30 = new mte("UINT32_LIST", 29, 29, 2, dxeVar4);
        mte mteVar31 = new mte("ENUM_LIST", 30, 30, 2, dxeVar9);
        mte mteVar32 = new mte("SFIXED32_LIST", 31, 31, 2, dxeVar4);
        mte mteVar33 = new mte("SFIXED64_LIST", 32, 32, 2, dxeVar3);
        mte mteVar34 = new mte("SINT32_LIST", 33, 33, 2, dxeVar4);
        mte mteVar35 = new mte("SINT64_LIST", 34, 34, 2, dxeVar3);
        mte mteVar36 = new mte("DOUBLE_LIST_PACKED", 35, 35, 3, dxeVar);
        b = mteVar36;
        mte mteVar37 = new mte("FLOAT_LIST_PACKED", 36, 36, 3, dxeVar2);
        mte mteVar38 = new mte("INT64_LIST_PACKED", 37, 37, 3, dxeVar3);
        mte mteVar39 = new mte("UINT64_LIST_PACKED", 38, 38, 3, dxeVar3);
        mte mteVar40 = new mte("INT32_LIST_PACKED", 39, 39, 3, dxeVar4);
        mte mteVar41 = new mte("FIXED64_LIST_PACKED", 40, 40, 3, dxeVar3);
        mte mteVar42 = new mte("FIXED32_LIST_PACKED", 41, 41, 3, dxeVar4);
        mte mteVar43 = new mte("BOOL_LIST_PACKED", 42, 42, 3, dxeVar5);
        mte mteVar44 = new mte("UINT32_LIST_PACKED", 43, 43, 3, dxeVar4);
        mte mteVar45 = new mte("ENUM_LIST_PACKED", 44, 44, 3, dxeVar9);
        mte mteVar46 = new mte("SFIXED32_LIST_PACKED", 45, 45, 3, dxeVar4);
        mte mteVar47 = new mte("SFIXED64_LIST_PACKED", 46, 46, 3, dxeVar3);
        mte mteVar48 = new mte("SINT32_LIST_PACKED", 47, 47, 3, dxeVar4);
        mte mteVar49 = new mte("SINT64_LIST_PACKED", 48, 48, 3, dxeVar3);
        c = mteVar49;
        e = new mte[]{mteVar, mteVar2, mteVar3, mteVar4, mteVar5, mteVar6, mteVar7, mteVar8, mteVar9, mteVar10, mteVar11, mteVar12, mteVar13, mteVar14, mteVar15, mteVar16, mteVar17, mteVar18, mteVar19, mteVar20, mteVar21, mteVar22, mteVar23, mteVar24, mteVar25, mteVar26, mteVar27, mteVar28, mteVar29, mteVar30, mteVar31, mteVar32, mteVar33, mteVar34, mteVar35, mteVar36, mteVar37, mteVar38, mteVar39, mteVar40, mteVar41, mteVar42, mteVar43, mteVar44, mteVar45, mteVar46, mteVar47, mteVar48, mteVar49, new mte("GROUP_LIST", 49, 49, 2, dxeVar7), new mte("MAP", 50, 50, 4, dxe.VOID)};
        mte[] values = values();
        d = new mte[values.length];
        for (mte mteVar50 : values) {
            d[mteVar50.a] = mteVar50;
        }
    }

    public mte(String str, int i, int i2, int i3, dxe dxeVar) {
        this.a = i2;
        int i4 = wte.a[km8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = dxeVar.a;
            }
        } else {
            Class cls2 = dxeVar.a;
        }
        if (i3 == 1) {
            int i5 = wte.b[dxeVar.ordinal()];
        }
    }

    public static mte[] values() {
        return (mte[]) e.clone();
    }
}
