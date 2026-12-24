package defpackage;
public final class txf {
    public static final txf b;
    public static final txf c;
    public static final txf[] d;
    public static final txf[] e;
    public final byte a;
    txf EF0;

    static {
        oyf oyfVar = oyf.DOUBLE;
        txf txfVar = new txf("DOUBLE", 0, 0, 1, oyfVar);
        oyf oyfVar2 = oyf.FLOAT;
        txf txfVar2 = new txf("FLOAT", 1, 1, 1, oyfVar2);
        oyf oyfVar3 = oyf.LONG;
        txf txfVar3 = new txf("INT64", 2, 2, 1, oyfVar3);
        txf txfVar4 = new txf("UINT64", 3, 3, 1, oyfVar3);
        oyf oyfVar4 = oyf.INT;
        txf txfVar5 = new txf("INT32", 4, 4, 1, oyfVar4);
        txf txfVar6 = new txf("FIXED64", 5, 5, 1, oyfVar3);
        txf txfVar7 = new txf("FIXED32", 6, 6, 1, oyfVar4);
        oyf oyfVar5 = oyf.BOOLEAN;
        txf txfVar8 = new txf("BOOL", 7, 7, 1, oyfVar5);
        oyf oyfVar6 = oyf.STRING;
        txf txfVar9 = new txf("STRING", 8, 8, 1, oyfVar6);
        oyf oyfVar7 = oyf.MESSAGE;
        txf txfVar10 = new txf("MESSAGE", 9, 9, 1, oyfVar7);
        oyf oyfVar8 = oyf.BYTE_STRING;
        txf txfVar11 = new txf("BYTES", 10, 10, 1, oyfVar8);
        txf txfVar12 = new txf("UINT32", 11, 11, 1, oyfVar4);
        oyf oyfVar9 = oyf.ENUM;
        txf txfVar13 = new txf("ENUM", 12, 12, 1, oyfVar9);
        txf txfVar14 = new txf("SFIXED32", 13, 13, 1, oyfVar4);
        txf txfVar15 = new txf("SFIXED64", 14, 14, 1, oyfVar3);
        txf txfVar16 = new txf("SINT32", 15, 15, 1, oyfVar4);
        txf txfVar17 = new txf("SINT64", 16, 16, 1, oyfVar3);
        txf txfVar18 = new txf("GROUP", 17, 17, 1, oyfVar7);
        txf txfVar19 = new txf("DOUBLE_LIST", 18, 18, 2, oyfVar);
        txf txfVar20 = new txf("FLOAT_LIST", 19, 19, 2, oyfVar2);
        txf txfVar21 = new txf("INT64_LIST", 20, 20, 2, oyfVar3);
        txf txfVar22 = new txf("UINT64_LIST", 21, 21, 2, oyfVar3);
        txf txfVar23 = new txf("INT32_LIST", 22, 22, 2, oyfVar4);
        txf txfVar24 = new txf("FIXED64_LIST", 23, 23, 2, oyfVar3);
        txf txfVar25 = new txf("FIXED32_LIST", 24, 24, 2, oyfVar4);
        txf txfVar26 = new txf("BOOL_LIST", 25, 25, 2, oyfVar5);
        txf txfVar27 = new txf("STRING_LIST", 26, 26, 2, oyfVar6);
        txf txfVar28 = new txf("MESSAGE_LIST", 27, 27, 2, oyfVar7);
        txf txfVar29 = new txf("BYTES_LIST", 28, 28, 2, oyfVar8);
        txf txfVar30 = new txf("UINT32_LIST", 29, 29, 2, oyfVar4);
        txf txfVar31 = new txf("ENUM_LIST", 30, 30, 2, oyfVar9);
        txf txfVar32 = new txf("SFIXED32_LIST", 31, 31, 2, oyfVar4);
        txf txfVar33 = new txf("SFIXED64_LIST", 32, 32, 2, oyfVar3);
        txf txfVar34 = new txf("SINT32_LIST", 33, 33, 2, oyfVar4);
        txf txfVar35 = new txf("SINT64_LIST", 34, 34, 2, oyfVar3);
        txf txfVar36 = new txf("DOUBLE_LIST_PACKED", 35, 35, 3, oyfVar);
        b = txfVar36;
        txf txfVar37 = new txf("FLOAT_LIST_PACKED", 36, 36, 3, oyfVar2);
        txf txfVar38 = new txf("INT64_LIST_PACKED", 37, 37, 3, oyfVar3);
        txf txfVar39 = new txf("UINT64_LIST_PACKED", 38, 38, 3, oyfVar3);
        txf txfVar40 = new txf("INT32_LIST_PACKED", 39, 39, 3, oyfVar4);
        txf txfVar41 = new txf("FIXED64_LIST_PACKED", 40, 40, 3, oyfVar3);
        txf txfVar42 = new txf("FIXED32_LIST_PACKED", 41, 41, 3, oyfVar4);
        txf txfVar43 = new txf("BOOL_LIST_PACKED", 42, 42, 3, oyfVar5);
        txf txfVar44 = new txf("UINT32_LIST_PACKED", 43, 43, 3, oyfVar4);
        txf txfVar45 = new txf("ENUM_LIST_PACKED", 44, 44, 3, oyfVar9);
        txf txfVar46 = new txf("SFIXED32_LIST_PACKED", 45, 45, 3, oyfVar4);
        txf txfVar47 = new txf("SFIXED64_LIST_PACKED", 46, 46, 3, oyfVar3);
        txf txfVar48 = new txf("SINT32_LIST_PACKED", 47, 47, 3, oyfVar4);
        txf txfVar49 = new txf("SINT64_LIST_PACKED", 48, 48, 3, oyfVar3);
        c = txfVar49;
        e = new txf[]{txfVar, txfVar2, txfVar3, txfVar4, txfVar5, txfVar6, txfVar7, txfVar8, txfVar9, txfVar10, txfVar11, txfVar12, txfVar13, txfVar14, txfVar15, txfVar16, txfVar17, txfVar18, txfVar19, txfVar20, txfVar21, txfVar22, txfVar23, txfVar24, txfVar25, txfVar26, txfVar27, txfVar28, txfVar29, txfVar30, txfVar31, txfVar32, txfVar33, txfVar34, txfVar35, txfVar36, txfVar37, txfVar38, txfVar39, txfVar40, txfVar41, txfVar42, txfVar43, txfVar44, txfVar45, txfVar46, txfVar47, txfVar48, txfVar49, new txf("GROUP_LIST", 49, 49, 2, oyfVar7), new txf("MAP", 50, 50, 4, oyf.VOID)};
        txf[] values = values();
        d = new txf[values.length];
        for (txf txfVar50 : values) {
            d[txfVar50.a] = txfVar50;
        }
    }

    public txf(String str, int i, int i2, int i3, oyf oyfVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = oyfVar.a;
            }
        } else {
            Class cls2 = oyfVar.a;
        }
        if (i3 == 1) {
            oyf oyfVar2 = oyf.VOID;
            oyfVar.ordinal();
        }
    }

    public static txf[] values() {
        return (txf[]) e.clone();
    }
}
