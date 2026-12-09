package defpackage;
public final class msf {
    public static final msf b;
    public static final msf c;
    public static final msf[] d;
    public static final msf[] e;
    public final byte a;
    msf EF0;

    static {
        htf htfVar = htf.DOUBLE;
        msf msfVar = new msf("DOUBLE", 0, 0, 1, htfVar);
        htf htfVar2 = htf.FLOAT;
        msf msfVar2 = new msf("FLOAT", 1, 1, 1, htfVar2);
        htf htfVar3 = htf.LONG;
        msf msfVar3 = new msf("INT64", 2, 2, 1, htfVar3);
        msf msfVar4 = new msf("UINT64", 3, 3, 1, htfVar3);
        htf htfVar4 = htf.INT;
        msf msfVar5 = new msf("INT32", 4, 4, 1, htfVar4);
        msf msfVar6 = new msf("FIXED64", 5, 5, 1, htfVar3);
        msf msfVar7 = new msf("FIXED32", 6, 6, 1, htfVar4);
        htf htfVar5 = htf.BOOLEAN;
        msf msfVar8 = new msf("BOOL", 7, 7, 1, htfVar5);
        htf htfVar6 = htf.STRING;
        msf msfVar9 = new msf("STRING", 8, 8, 1, htfVar6);
        htf htfVar7 = htf.MESSAGE;
        msf msfVar10 = new msf("MESSAGE", 9, 9, 1, htfVar7);
        htf htfVar8 = htf.BYTE_STRING;
        msf msfVar11 = new msf("BYTES", 10, 10, 1, htfVar8);
        msf msfVar12 = new msf("UINT32", 11, 11, 1, htfVar4);
        htf htfVar9 = htf.ENUM;
        msf msfVar13 = new msf("ENUM", 12, 12, 1, htfVar9);
        msf msfVar14 = new msf("SFIXED32", 13, 13, 1, htfVar4);
        msf msfVar15 = new msf("SFIXED64", 14, 14, 1, htfVar3);
        msf msfVar16 = new msf("SINT32", 15, 15, 1, htfVar4);
        msf msfVar17 = new msf("SINT64", 16, 16, 1, htfVar3);
        msf msfVar18 = new msf("GROUP", 17, 17, 1, htfVar7);
        msf msfVar19 = new msf("DOUBLE_LIST", 18, 18, 2, htfVar);
        msf msfVar20 = new msf("FLOAT_LIST", 19, 19, 2, htfVar2);
        msf msfVar21 = new msf("INT64_LIST", 20, 20, 2, htfVar3);
        msf msfVar22 = new msf("UINT64_LIST", 21, 21, 2, htfVar3);
        msf msfVar23 = new msf("INT32_LIST", 22, 22, 2, htfVar4);
        msf msfVar24 = new msf("FIXED64_LIST", 23, 23, 2, htfVar3);
        msf msfVar25 = new msf("FIXED32_LIST", 24, 24, 2, htfVar4);
        msf msfVar26 = new msf("BOOL_LIST", 25, 25, 2, htfVar5);
        msf msfVar27 = new msf("STRING_LIST", 26, 26, 2, htfVar6);
        msf msfVar28 = new msf("MESSAGE_LIST", 27, 27, 2, htfVar7);
        msf msfVar29 = new msf("BYTES_LIST", 28, 28, 2, htfVar8);
        msf msfVar30 = new msf("UINT32_LIST", 29, 29, 2, htfVar4);
        msf msfVar31 = new msf("ENUM_LIST", 30, 30, 2, htfVar9);
        msf msfVar32 = new msf("SFIXED32_LIST", 31, 31, 2, htfVar4);
        msf msfVar33 = new msf("SFIXED64_LIST", 32, 32, 2, htfVar3);
        msf msfVar34 = new msf("SINT32_LIST", 33, 33, 2, htfVar4);
        msf msfVar35 = new msf("SINT64_LIST", 34, 34, 2, htfVar3);
        msf msfVar36 = new msf("DOUBLE_LIST_PACKED", 35, 35, 3, htfVar);
        b = msfVar36;
        msf msfVar37 = new msf("FLOAT_LIST_PACKED", 36, 36, 3, htfVar2);
        msf msfVar38 = new msf("INT64_LIST_PACKED", 37, 37, 3, htfVar3);
        msf msfVar39 = new msf("UINT64_LIST_PACKED", 38, 38, 3, htfVar3);
        msf msfVar40 = new msf("INT32_LIST_PACKED", 39, 39, 3, htfVar4);
        msf msfVar41 = new msf("FIXED64_LIST_PACKED", 40, 40, 3, htfVar3);
        msf msfVar42 = new msf("FIXED32_LIST_PACKED", 41, 41, 3, htfVar4);
        msf msfVar43 = new msf("BOOL_LIST_PACKED", 42, 42, 3, htfVar5);
        msf msfVar44 = new msf("UINT32_LIST_PACKED", 43, 43, 3, htfVar4);
        msf msfVar45 = new msf("ENUM_LIST_PACKED", 44, 44, 3, htfVar9);
        msf msfVar46 = new msf("SFIXED32_LIST_PACKED", 45, 45, 3, htfVar4);
        msf msfVar47 = new msf("SFIXED64_LIST_PACKED", 46, 46, 3, htfVar3);
        msf msfVar48 = new msf("SINT32_LIST_PACKED", 47, 47, 3, htfVar4);
        msf msfVar49 = new msf("SINT64_LIST_PACKED", 48, 48, 3, htfVar3);
        c = msfVar49;
        e = new msf[]{msfVar, msfVar2, msfVar3, msfVar4, msfVar5, msfVar6, msfVar7, msfVar8, msfVar9, msfVar10, msfVar11, msfVar12, msfVar13, msfVar14, msfVar15, msfVar16, msfVar17, msfVar18, msfVar19, msfVar20, msfVar21, msfVar22, msfVar23, msfVar24, msfVar25, msfVar26, msfVar27, msfVar28, msfVar29, msfVar30, msfVar31, msfVar32, msfVar33, msfVar34, msfVar35, msfVar36, msfVar37, msfVar38, msfVar39, msfVar40, msfVar41, msfVar42, msfVar43, msfVar44, msfVar45, msfVar46, msfVar47, msfVar48, msfVar49, new msf("GROUP_LIST", 49, 49, 2, htfVar7), new msf("MAP", 50, 50, 4, htf.VOID)};
        msf[] values = values();
        d = new msf[values.length];
        for (msf msfVar50 : values) {
            d[msfVar50.a] = msfVar50;
        }
    }

    public msf(String str, int i, int i2, int i3, htf htfVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = htfVar.a;
            }
        } else {
            Class cls2 = htfVar.a;
        }
        if (i3 == 1) {
            htf htfVar2 = htf.VOID;
            htfVar.ordinal();
        }
    }

    public static msf[] values() {
        return (msf[]) e.clone();
    }
}
