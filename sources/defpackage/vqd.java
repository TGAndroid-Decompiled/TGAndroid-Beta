package defpackage;
public final class vqd {
    public static final vqd b;
    public static final vqd c;
    public static final vqd d;
    public static final vqd e;
    public static final vqd f;
    public static final vqd h;
    public static final vqd n;
    public static final vqd r;
    public static final vqd s;
    public static final vqd[] w;
    public static final vqd[] x;
    public final byte a;
    vqd EF0;

    static {
        mud mudVar = mud.DOUBLE;
        vqd vqdVar = new vqd("DOUBLE", 0, 0, 1, mudVar);
        mud mudVar2 = mud.FLOAT;
        vqd vqdVar2 = new vqd("FLOAT", 1, 1, 1, mudVar2);
        mud mudVar3 = mud.LONG;
        vqd vqdVar3 = new vqd("INT64", 2, 2, 1, mudVar3);
        vqd vqdVar4 = new vqd("UINT64", 3, 3, 1, mudVar3);
        mud mudVar4 = mud.INT;
        vqd vqdVar5 = new vqd("INT32", 4, 4, 1, mudVar4);
        vqd vqdVar6 = new vqd("FIXED64", 5, 5, 1, mudVar3);
        vqd vqdVar7 = new vqd("FIXED32", 6, 6, 1, mudVar4);
        mud mudVar5 = mud.BOOLEAN;
        vqd vqdVar8 = new vqd("BOOL", 7, 7, 1, mudVar5);
        mud mudVar6 = mud.STRING;
        vqd vqdVar9 = new vqd("STRING", 8, 8, 1, mudVar6);
        mud mudVar7 = mud.MESSAGE;
        vqd vqdVar10 = new vqd("MESSAGE", 9, 9, 1, mudVar7);
        b = vqdVar10;
        mud mudVar8 = mud.BYTE_STRING;
        vqd vqdVar11 = new vqd("BYTES", 10, 10, 1, mudVar8);
        vqd vqdVar12 = new vqd("UINT32", 11, 11, 1, mudVar4);
        mud mudVar9 = mud.ENUM;
        vqd vqdVar13 = new vqd("ENUM", 12, 12, 1, mudVar9);
        c = vqdVar13;
        vqd vqdVar14 = new vqd("SFIXED32", 13, 13, 1, mudVar4);
        vqd vqdVar15 = new vqd("SFIXED64", 14, 14, 1, mudVar3);
        vqd vqdVar16 = new vqd("SINT32", 15, 15, 1, mudVar4);
        vqd vqdVar17 = new vqd("SINT64", 16, 16, 1, mudVar3);
        vqd vqdVar18 = new vqd("GROUP", 17, 17, 1, mudVar7);
        d = vqdVar18;
        vqd vqdVar19 = new vqd("DOUBLE_LIST", 18, 18, 2, mudVar);
        e = vqdVar19;
        vqd vqdVar20 = new vqd("FLOAT_LIST", 19, 19, 2, mudVar2);
        vqd vqdVar21 = new vqd("INT64_LIST", 20, 20, 2, mudVar3);
        vqd vqdVar22 = new vqd("UINT64_LIST", 21, 21, 2, mudVar3);
        vqd vqdVar23 = new vqd("INT32_LIST", 22, 22, 2, mudVar4);
        vqd vqdVar24 = new vqd("FIXED64_LIST", 23, 23, 2, mudVar3);
        vqd vqdVar25 = new vqd("FIXED32_LIST", 24, 24, 2, mudVar4);
        vqd vqdVar26 = new vqd("BOOL_LIST", 25, 25, 2, mudVar5);
        vqd vqdVar27 = new vqd("STRING_LIST", 26, 26, 2, mudVar6);
        vqd vqdVar28 = new vqd("MESSAGE_LIST", 27, 27, 2, mudVar7);
        f = vqdVar28;
        vqd vqdVar29 = new vqd("BYTES_LIST", 28, 28, 2, mudVar8);
        vqd vqdVar30 = new vqd("UINT32_LIST", 29, 29, 2, mudVar4);
        vqd vqdVar31 = new vqd("ENUM_LIST", 30, 30, 2, mudVar9);
        h = vqdVar31;
        vqd vqdVar32 = new vqd("SFIXED32_LIST", 31, 31, 2, mudVar4);
        vqd vqdVar33 = new vqd("SFIXED64_LIST", 32, 32, 2, mudVar3);
        vqd vqdVar34 = new vqd("SINT32_LIST", 33, 33, 2, mudVar4);
        vqd vqdVar35 = new vqd("SINT64_LIST", 34, 34, 2, mudVar3);
        vqd vqdVar36 = new vqd("DOUBLE_LIST_PACKED", 35, 35, 3, mudVar);
        vqd vqdVar37 = new vqd("FLOAT_LIST_PACKED", 36, 36, 3, mudVar2);
        vqd vqdVar38 = new vqd("INT64_LIST_PACKED", 37, 37, 3, mudVar3);
        vqd vqdVar39 = new vqd("UINT64_LIST_PACKED", 38, 38, 3, mudVar3);
        vqd vqdVar40 = new vqd("INT32_LIST_PACKED", 39, 39, 3, mudVar4);
        vqd vqdVar41 = new vqd("FIXED64_LIST_PACKED", 40, 40, 3, mudVar3);
        vqd vqdVar42 = new vqd("FIXED32_LIST_PACKED", 41, 41, 3, mudVar4);
        vqd vqdVar43 = new vqd("BOOL_LIST_PACKED", 42, 42, 3, mudVar5);
        vqd vqdVar44 = new vqd("UINT32_LIST_PACKED", 43, 43, 3, mudVar4);
        vqd vqdVar45 = new vqd("ENUM_LIST_PACKED", 44, 44, 3, mudVar9);
        n = vqdVar45;
        vqd vqdVar46 = new vqd("SFIXED32_LIST_PACKED", 45, 45, 3, mudVar4);
        vqd vqdVar47 = new vqd("SFIXED64_LIST_PACKED", 46, 46, 3, mudVar3);
        vqd vqdVar48 = new vqd("SINT32_LIST_PACKED", 47, 47, 3, mudVar4);
        vqd vqdVar49 = new vqd("SINT64_LIST_PACKED", 48, 48, 3, mudVar3);
        vqd vqdVar50 = new vqd("GROUP_LIST", 49, 49, 2, mudVar7);
        r = vqdVar50;
        vqd vqdVar51 = new vqd("MAP", 50, 50, 4, mud.VOID);
        s = vqdVar51;
        x = new vqd[]{vqdVar, vqdVar2, vqdVar3, vqdVar4, vqdVar5, vqdVar6, vqdVar7, vqdVar8, vqdVar9, vqdVar10, vqdVar11, vqdVar12, vqdVar13, vqdVar14, vqdVar15, vqdVar16, vqdVar17, vqdVar18, vqdVar19, vqdVar20, vqdVar21, vqdVar22, vqdVar23, vqdVar24, vqdVar25, vqdVar26, vqdVar27, vqdVar28, vqdVar29, vqdVar30, vqdVar31, vqdVar32, vqdVar33, vqdVar34, vqdVar35, vqdVar36, vqdVar37, vqdVar38, vqdVar39, vqdVar40, vqdVar41, vqdVar42, vqdVar43, vqdVar44, vqdVar45, vqdVar46, vqdVar47, vqdVar48, vqdVar49, vqdVar50, vqdVar51};
        vqd[] values = values();
        w = new vqd[values.length];
        for (vqd vqdVar52 : values) {
            w[vqdVar52.a] = vqdVar52;
        }
    }

    public vqd(String str, int i, int i2, int i3, mud mudVar) {
        this.a = i2;
        int i4 = crd.a[tn8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = mudVar.a;
        }
        if (i3 == 1) {
            int i5 = crd.b[mudVar.ordinal()];
        }
    }

    public static vqd[] values() {
        return (vqd[]) x.clone();
    }
}
