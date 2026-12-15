package defpackage;
public final class juf {
    public static final juf b;
    public static final juf c;
    public static final juf[] d;
    public static final juf[] e;
    public final byte a;
    juf EF0;

    static {
        evf evfVar = evf.DOUBLE;
        juf jufVar = new juf("DOUBLE", 0, 0, 1, evfVar);
        evf evfVar2 = evf.FLOAT;
        juf jufVar2 = new juf("FLOAT", 1, 1, 1, evfVar2);
        evf evfVar3 = evf.LONG;
        juf jufVar3 = new juf("INT64", 2, 2, 1, evfVar3);
        juf jufVar4 = new juf("UINT64", 3, 3, 1, evfVar3);
        evf evfVar4 = evf.INT;
        juf jufVar5 = new juf("INT32", 4, 4, 1, evfVar4);
        juf jufVar6 = new juf("FIXED64", 5, 5, 1, evfVar3);
        juf jufVar7 = new juf("FIXED32", 6, 6, 1, evfVar4);
        evf evfVar5 = evf.BOOLEAN;
        juf jufVar8 = new juf("BOOL", 7, 7, 1, evfVar5);
        evf evfVar6 = evf.STRING;
        juf jufVar9 = new juf("STRING", 8, 8, 1, evfVar6);
        evf evfVar7 = evf.MESSAGE;
        juf jufVar10 = new juf("MESSAGE", 9, 9, 1, evfVar7);
        evf evfVar8 = evf.BYTE_STRING;
        juf jufVar11 = new juf("BYTES", 10, 10, 1, evfVar8);
        juf jufVar12 = new juf("UINT32", 11, 11, 1, evfVar4);
        evf evfVar9 = evf.ENUM;
        juf jufVar13 = new juf("ENUM", 12, 12, 1, evfVar9);
        juf jufVar14 = new juf("SFIXED32", 13, 13, 1, evfVar4);
        juf jufVar15 = new juf("SFIXED64", 14, 14, 1, evfVar3);
        juf jufVar16 = new juf("SINT32", 15, 15, 1, evfVar4);
        juf jufVar17 = new juf("SINT64", 16, 16, 1, evfVar3);
        juf jufVar18 = new juf("GROUP", 17, 17, 1, evfVar7);
        juf jufVar19 = new juf("DOUBLE_LIST", 18, 18, 2, evfVar);
        juf jufVar20 = new juf("FLOAT_LIST", 19, 19, 2, evfVar2);
        juf jufVar21 = new juf("INT64_LIST", 20, 20, 2, evfVar3);
        juf jufVar22 = new juf("UINT64_LIST", 21, 21, 2, evfVar3);
        juf jufVar23 = new juf("INT32_LIST", 22, 22, 2, evfVar4);
        juf jufVar24 = new juf("FIXED64_LIST", 23, 23, 2, evfVar3);
        juf jufVar25 = new juf("FIXED32_LIST", 24, 24, 2, evfVar4);
        juf jufVar26 = new juf("BOOL_LIST", 25, 25, 2, evfVar5);
        juf jufVar27 = new juf("STRING_LIST", 26, 26, 2, evfVar6);
        juf jufVar28 = new juf("MESSAGE_LIST", 27, 27, 2, evfVar7);
        juf jufVar29 = new juf("BYTES_LIST", 28, 28, 2, evfVar8);
        juf jufVar30 = new juf("UINT32_LIST", 29, 29, 2, evfVar4);
        juf jufVar31 = new juf("ENUM_LIST", 30, 30, 2, evfVar9);
        juf jufVar32 = new juf("SFIXED32_LIST", 31, 31, 2, evfVar4);
        juf jufVar33 = new juf("SFIXED64_LIST", 32, 32, 2, evfVar3);
        juf jufVar34 = new juf("SINT32_LIST", 33, 33, 2, evfVar4);
        juf jufVar35 = new juf("SINT64_LIST", 34, 34, 2, evfVar3);
        juf jufVar36 = new juf("DOUBLE_LIST_PACKED", 35, 35, 3, evfVar);
        b = jufVar36;
        juf jufVar37 = new juf("FLOAT_LIST_PACKED", 36, 36, 3, evfVar2);
        juf jufVar38 = new juf("INT64_LIST_PACKED", 37, 37, 3, evfVar3);
        juf jufVar39 = new juf("UINT64_LIST_PACKED", 38, 38, 3, evfVar3);
        juf jufVar40 = new juf("INT32_LIST_PACKED", 39, 39, 3, evfVar4);
        juf jufVar41 = new juf("FIXED64_LIST_PACKED", 40, 40, 3, evfVar3);
        juf jufVar42 = new juf("FIXED32_LIST_PACKED", 41, 41, 3, evfVar4);
        juf jufVar43 = new juf("BOOL_LIST_PACKED", 42, 42, 3, evfVar5);
        juf jufVar44 = new juf("UINT32_LIST_PACKED", 43, 43, 3, evfVar4);
        juf jufVar45 = new juf("ENUM_LIST_PACKED", 44, 44, 3, evfVar9);
        juf jufVar46 = new juf("SFIXED32_LIST_PACKED", 45, 45, 3, evfVar4);
        juf jufVar47 = new juf("SFIXED64_LIST_PACKED", 46, 46, 3, evfVar3);
        juf jufVar48 = new juf("SINT32_LIST_PACKED", 47, 47, 3, evfVar4);
        juf jufVar49 = new juf("SINT64_LIST_PACKED", 48, 48, 3, evfVar3);
        c = jufVar49;
        e = new juf[]{jufVar, jufVar2, jufVar3, jufVar4, jufVar5, jufVar6, jufVar7, jufVar8, jufVar9, jufVar10, jufVar11, jufVar12, jufVar13, jufVar14, jufVar15, jufVar16, jufVar17, jufVar18, jufVar19, jufVar20, jufVar21, jufVar22, jufVar23, jufVar24, jufVar25, jufVar26, jufVar27, jufVar28, jufVar29, jufVar30, jufVar31, jufVar32, jufVar33, jufVar34, jufVar35, jufVar36, jufVar37, jufVar38, jufVar39, jufVar40, jufVar41, jufVar42, jufVar43, jufVar44, jufVar45, jufVar46, jufVar47, jufVar48, jufVar49, new juf("GROUP_LIST", 49, 49, 2, evfVar7), new juf("MAP", 50, 50, 4, evf.VOID)};
        juf[] values = values();
        d = new juf[values.length];
        for (juf jufVar50 : values) {
            d[jufVar50.a] = jufVar50;
        }
    }

    public juf(String str, int i, int i2, int i3, evf evfVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = evfVar.a;
            }
        } else {
            Class cls2 = evfVar.a;
        }
        if (i3 == 1) {
            evf evfVar2 = evf.VOID;
            evfVar.ordinal();
        }
    }

    public static juf[] values() {
        return (juf[]) e.clone();
    }
}
