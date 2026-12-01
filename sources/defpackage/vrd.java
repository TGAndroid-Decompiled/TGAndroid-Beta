package defpackage;
public final class vrd {
    public static final vrd b;
    public static final vrd c;
    public static final vrd d;
    public static final vrd e;
    public static final vrd f;
    public static final vrd h;
    public static final vrd n;
    public static final vrd r;
    public static final vrd s;
    public static final vrd[] w;
    public static final vrd[] x;
    public final byte a;
    vrd EF0;

    static {
        nvd nvdVar = nvd.DOUBLE;
        vrd vrdVar = new vrd("DOUBLE", 0, 0, 1, nvdVar);
        nvd nvdVar2 = nvd.FLOAT;
        vrd vrdVar2 = new vrd("FLOAT", 1, 1, 1, nvdVar2);
        nvd nvdVar3 = nvd.LONG;
        vrd vrdVar3 = new vrd("INT64", 2, 2, 1, nvdVar3);
        vrd vrdVar4 = new vrd("UINT64", 3, 3, 1, nvdVar3);
        nvd nvdVar4 = nvd.INT;
        vrd vrdVar5 = new vrd("INT32", 4, 4, 1, nvdVar4);
        vrd vrdVar6 = new vrd("FIXED64", 5, 5, 1, nvdVar3);
        vrd vrdVar7 = new vrd("FIXED32", 6, 6, 1, nvdVar4);
        nvd nvdVar5 = nvd.BOOLEAN;
        vrd vrdVar8 = new vrd("BOOL", 7, 7, 1, nvdVar5);
        nvd nvdVar6 = nvd.STRING;
        vrd vrdVar9 = new vrd("STRING", 8, 8, 1, nvdVar6);
        nvd nvdVar7 = nvd.MESSAGE;
        vrd vrdVar10 = new vrd("MESSAGE", 9, 9, 1, nvdVar7);
        b = vrdVar10;
        nvd nvdVar8 = nvd.BYTE_STRING;
        vrd vrdVar11 = new vrd("BYTES", 10, 10, 1, nvdVar8);
        vrd vrdVar12 = new vrd("UINT32", 11, 11, 1, nvdVar4);
        nvd nvdVar9 = nvd.ENUM;
        vrd vrdVar13 = new vrd("ENUM", 12, 12, 1, nvdVar9);
        c = vrdVar13;
        vrd vrdVar14 = new vrd("SFIXED32", 13, 13, 1, nvdVar4);
        vrd vrdVar15 = new vrd("SFIXED64", 14, 14, 1, nvdVar3);
        vrd vrdVar16 = new vrd("SINT32", 15, 15, 1, nvdVar4);
        vrd vrdVar17 = new vrd("SINT64", 16, 16, 1, nvdVar3);
        vrd vrdVar18 = new vrd("GROUP", 17, 17, 1, nvdVar7);
        d = vrdVar18;
        vrd vrdVar19 = new vrd("DOUBLE_LIST", 18, 18, 2, nvdVar);
        e = vrdVar19;
        vrd vrdVar20 = new vrd("FLOAT_LIST", 19, 19, 2, nvdVar2);
        vrd vrdVar21 = new vrd("INT64_LIST", 20, 20, 2, nvdVar3);
        vrd vrdVar22 = new vrd("UINT64_LIST", 21, 21, 2, nvdVar3);
        vrd vrdVar23 = new vrd("INT32_LIST", 22, 22, 2, nvdVar4);
        vrd vrdVar24 = new vrd("FIXED64_LIST", 23, 23, 2, nvdVar3);
        vrd vrdVar25 = new vrd("FIXED32_LIST", 24, 24, 2, nvdVar4);
        vrd vrdVar26 = new vrd("BOOL_LIST", 25, 25, 2, nvdVar5);
        vrd vrdVar27 = new vrd("STRING_LIST", 26, 26, 2, nvdVar6);
        vrd vrdVar28 = new vrd("MESSAGE_LIST", 27, 27, 2, nvdVar7);
        f = vrdVar28;
        vrd vrdVar29 = new vrd("BYTES_LIST", 28, 28, 2, nvdVar8);
        vrd vrdVar30 = new vrd("UINT32_LIST", 29, 29, 2, nvdVar4);
        vrd vrdVar31 = new vrd("ENUM_LIST", 30, 30, 2, nvdVar9);
        h = vrdVar31;
        vrd vrdVar32 = new vrd("SFIXED32_LIST", 31, 31, 2, nvdVar4);
        vrd vrdVar33 = new vrd("SFIXED64_LIST", 32, 32, 2, nvdVar3);
        vrd vrdVar34 = new vrd("SINT32_LIST", 33, 33, 2, nvdVar4);
        vrd vrdVar35 = new vrd("SINT64_LIST", 34, 34, 2, nvdVar3);
        vrd vrdVar36 = new vrd("DOUBLE_LIST_PACKED", 35, 35, 3, nvdVar);
        vrd vrdVar37 = new vrd("FLOAT_LIST_PACKED", 36, 36, 3, nvdVar2);
        vrd vrdVar38 = new vrd("INT64_LIST_PACKED", 37, 37, 3, nvdVar3);
        vrd vrdVar39 = new vrd("UINT64_LIST_PACKED", 38, 38, 3, nvdVar3);
        vrd vrdVar40 = new vrd("INT32_LIST_PACKED", 39, 39, 3, nvdVar4);
        vrd vrdVar41 = new vrd("FIXED64_LIST_PACKED", 40, 40, 3, nvdVar3);
        vrd vrdVar42 = new vrd("FIXED32_LIST_PACKED", 41, 41, 3, nvdVar4);
        vrd vrdVar43 = new vrd("BOOL_LIST_PACKED", 42, 42, 3, nvdVar5);
        vrd vrdVar44 = new vrd("UINT32_LIST_PACKED", 43, 43, 3, nvdVar4);
        vrd vrdVar45 = new vrd("ENUM_LIST_PACKED", 44, 44, 3, nvdVar9);
        n = vrdVar45;
        vrd vrdVar46 = new vrd("SFIXED32_LIST_PACKED", 45, 45, 3, nvdVar4);
        vrd vrdVar47 = new vrd("SFIXED64_LIST_PACKED", 46, 46, 3, nvdVar3);
        vrd vrdVar48 = new vrd("SINT32_LIST_PACKED", 47, 47, 3, nvdVar4);
        vrd vrdVar49 = new vrd("SINT64_LIST_PACKED", 48, 48, 3, nvdVar3);
        vrd vrdVar50 = new vrd("GROUP_LIST", 49, 49, 2, nvdVar7);
        r = vrdVar50;
        vrd vrdVar51 = new vrd("MAP", 50, 50, 4, nvd.VOID);
        s = vrdVar51;
        x = new vrd[]{vrdVar, vrdVar2, vrdVar3, vrdVar4, vrdVar5, vrdVar6, vrdVar7, vrdVar8, vrdVar9, vrdVar10, vrdVar11, vrdVar12, vrdVar13, vrdVar14, vrdVar15, vrdVar16, vrdVar17, vrdVar18, vrdVar19, vrdVar20, vrdVar21, vrdVar22, vrdVar23, vrdVar24, vrdVar25, vrdVar26, vrdVar27, vrdVar28, vrdVar29, vrdVar30, vrdVar31, vrdVar32, vrdVar33, vrdVar34, vrdVar35, vrdVar36, vrdVar37, vrdVar38, vrdVar39, vrdVar40, vrdVar41, vrdVar42, vrdVar43, vrdVar44, vrdVar45, vrdVar46, vrdVar47, vrdVar48, vrdVar49, vrdVar50, vrdVar51};
        vrd[] values = values();
        w = new vrd[values.length];
        for (vrd vrdVar52 : values) {
            w[vrdVar52.a] = vrdVar52;
        }
    }

    public vrd(String str, int i, int i2, int i3, nvd nvdVar) {
        this.a = i2;
        int i4 = csd.a[vo8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = nvdVar.a;
        }
        if (i3 == 1) {
            int i5 = csd.b[nvdVar.ordinal()];
        }
    }

    public static vrd[] values() {
        return (vrd[]) x.clone();
    }
}
