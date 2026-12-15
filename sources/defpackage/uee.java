package defpackage;
public final class uee {
    public static final uee b;
    public static final uee c;
    public static final uee[] d;
    public static final uee[] e;
    public final byte a;
    uee EF0;

    static {
        qje qjeVar = qje.DOUBLE;
        uee ueeVar = new uee("DOUBLE", 0, 0, 1, qjeVar);
        qje qjeVar2 = qje.FLOAT;
        uee ueeVar2 = new uee("FLOAT", 1, 1, 1, qjeVar2);
        qje qjeVar3 = qje.LONG;
        uee ueeVar3 = new uee("INT64", 2, 2, 1, qjeVar3);
        uee ueeVar4 = new uee("UINT64", 3, 3, 1, qjeVar3);
        qje qjeVar4 = qje.INT;
        uee ueeVar5 = new uee("INT32", 4, 4, 1, qjeVar4);
        uee ueeVar6 = new uee("FIXED64", 5, 5, 1, qjeVar3);
        uee ueeVar7 = new uee("FIXED32", 6, 6, 1, qjeVar4);
        qje qjeVar5 = qje.BOOLEAN;
        uee ueeVar8 = new uee("BOOL", 7, 7, 1, qjeVar5);
        qje qjeVar6 = qje.STRING;
        uee ueeVar9 = new uee("STRING", 8, 8, 1, qjeVar6);
        qje qjeVar7 = qje.MESSAGE;
        uee ueeVar10 = new uee("MESSAGE", 9, 9, 1, qjeVar7);
        qje qjeVar8 = qje.BYTE_STRING;
        uee ueeVar11 = new uee("BYTES", 10, 10, 1, qjeVar8);
        uee ueeVar12 = new uee("UINT32", 11, 11, 1, qjeVar4);
        qje qjeVar9 = qje.ENUM;
        uee ueeVar13 = new uee("ENUM", 12, 12, 1, qjeVar9);
        uee ueeVar14 = new uee("SFIXED32", 13, 13, 1, qjeVar4);
        uee ueeVar15 = new uee("SFIXED64", 14, 14, 1, qjeVar3);
        uee ueeVar16 = new uee("SINT32", 15, 15, 1, qjeVar4);
        uee ueeVar17 = new uee("SINT64", 16, 16, 1, qjeVar3);
        uee ueeVar18 = new uee("GROUP", 17, 17, 1, qjeVar7);
        uee ueeVar19 = new uee("DOUBLE_LIST", 18, 18, 2, qjeVar);
        uee ueeVar20 = new uee("FLOAT_LIST", 19, 19, 2, qjeVar2);
        uee ueeVar21 = new uee("INT64_LIST", 20, 20, 2, qjeVar3);
        uee ueeVar22 = new uee("UINT64_LIST", 21, 21, 2, qjeVar3);
        uee ueeVar23 = new uee("INT32_LIST", 22, 22, 2, qjeVar4);
        uee ueeVar24 = new uee("FIXED64_LIST", 23, 23, 2, qjeVar3);
        uee ueeVar25 = new uee("FIXED32_LIST", 24, 24, 2, qjeVar4);
        uee ueeVar26 = new uee("BOOL_LIST", 25, 25, 2, qjeVar5);
        uee ueeVar27 = new uee("STRING_LIST", 26, 26, 2, qjeVar6);
        uee ueeVar28 = new uee("MESSAGE_LIST", 27, 27, 2, qjeVar7);
        uee ueeVar29 = new uee("BYTES_LIST", 28, 28, 2, qjeVar8);
        uee ueeVar30 = new uee("UINT32_LIST", 29, 29, 2, qjeVar4);
        uee ueeVar31 = new uee("ENUM_LIST", 30, 30, 2, qjeVar9);
        uee ueeVar32 = new uee("SFIXED32_LIST", 31, 31, 2, qjeVar4);
        uee ueeVar33 = new uee("SFIXED64_LIST", 32, 32, 2, qjeVar3);
        uee ueeVar34 = new uee("SINT32_LIST", 33, 33, 2, qjeVar4);
        uee ueeVar35 = new uee("SINT64_LIST", 34, 34, 2, qjeVar3);
        uee ueeVar36 = new uee("DOUBLE_LIST_PACKED", 35, 35, 3, qjeVar);
        b = ueeVar36;
        uee ueeVar37 = new uee("FLOAT_LIST_PACKED", 36, 36, 3, qjeVar2);
        uee ueeVar38 = new uee("INT64_LIST_PACKED", 37, 37, 3, qjeVar3);
        uee ueeVar39 = new uee("UINT64_LIST_PACKED", 38, 38, 3, qjeVar3);
        uee ueeVar40 = new uee("INT32_LIST_PACKED", 39, 39, 3, qjeVar4);
        uee ueeVar41 = new uee("FIXED64_LIST_PACKED", 40, 40, 3, qjeVar3);
        uee ueeVar42 = new uee("FIXED32_LIST_PACKED", 41, 41, 3, qjeVar4);
        uee ueeVar43 = new uee("BOOL_LIST_PACKED", 42, 42, 3, qjeVar5);
        uee ueeVar44 = new uee("UINT32_LIST_PACKED", 43, 43, 3, qjeVar4);
        uee ueeVar45 = new uee("ENUM_LIST_PACKED", 44, 44, 3, qjeVar9);
        uee ueeVar46 = new uee("SFIXED32_LIST_PACKED", 45, 45, 3, qjeVar4);
        uee ueeVar47 = new uee("SFIXED64_LIST_PACKED", 46, 46, 3, qjeVar3);
        uee ueeVar48 = new uee("SINT32_LIST_PACKED", 47, 47, 3, qjeVar4);
        uee ueeVar49 = new uee("SINT64_LIST_PACKED", 48, 48, 3, qjeVar3);
        c = ueeVar49;
        e = new uee[]{ueeVar, ueeVar2, ueeVar3, ueeVar4, ueeVar5, ueeVar6, ueeVar7, ueeVar8, ueeVar9, ueeVar10, ueeVar11, ueeVar12, ueeVar13, ueeVar14, ueeVar15, ueeVar16, ueeVar17, ueeVar18, ueeVar19, ueeVar20, ueeVar21, ueeVar22, ueeVar23, ueeVar24, ueeVar25, ueeVar26, ueeVar27, ueeVar28, ueeVar29, ueeVar30, ueeVar31, ueeVar32, ueeVar33, ueeVar34, ueeVar35, ueeVar36, ueeVar37, ueeVar38, ueeVar39, ueeVar40, ueeVar41, ueeVar42, ueeVar43, ueeVar44, ueeVar45, ueeVar46, ueeVar47, ueeVar48, ueeVar49, new uee("GROUP_LIST", 49, 49, 2, qjeVar7), new uee("MAP", 50, 50, 4, qje.VOID)};
        uee[] values = values();
        d = new uee[values.length];
        for (uee ueeVar50 : values) {
            d[ueeVar50.a] = ueeVar50;
        }
    }

    public uee(String str, int i, int i2, int i3, qje qjeVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = qjeVar.a;
            }
        } else {
            Class cls2 = qjeVar.a;
        }
        if (i3 == 1) {
            qje qjeVar2 = qje.VOID;
            qjeVar.ordinal();
        }
    }

    public static uee[] values() {
        return (uee[]) e.clone();
    }
}
