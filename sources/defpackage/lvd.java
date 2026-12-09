package defpackage;
public final class lvd {
    public static final lvd b;
    public static final lvd c;
    public static final lvd d;
    public static final lvd e;
    public static final lvd f;
    public static final lvd h;
    public static final lvd n;
    public static final lvd r;
    public static final lvd s;
    public static final lvd[] w;
    public static final lvd[] x;
    public final byte a;
    lvd EF0;

    static {
        dzd dzdVar = dzd.DOUBLE;
        lvd lvdVar = new lvd("DOUBLE", 0, 0, 1, dzdVar);
        dzd dzdVar2 = dzd.FLOAT;
        lvd lvdVar2 = new lvd("FLOAT", 1, 1, 1, dzdVar2);
        dzd dzdVar3 = dzd.LONG;
        lvd lvdVar3 = new lvd("INT64", 2, 2, 1, dzdVar3);
        lvd lvdVar4 = new lvd("UINT64", 3, 3, 1, dzdVar3);
        dzd dzdVar4 = dzd.INT;
        lvd lvdVar5 = new lvd("INT32", 4, 4, 1, dzdVar4);
        lvd lvdVar6 = new lvd("FIXED64", 5, 5, 1, dzdVar3);
        lvd lvdVar7 = new lvd("FIXED32", 6, 6, 1, dzdVar4);
        dzd dzdVar5 = dzd.BOOLEAN;
        lvd lvdVar8 = new lvd("BOOL", 7, 7, 1, dzdVar5);
        dzd dzdVar6 = dzd.STRING;
        lvd lvdVar9 = new lvd("STRING", 8, 8, 1, dzdVar6);
        dzd dzdVar7 = dzd.MESSAGE;
        lvd lvdVar10 = new lvd("MESSAGE", 9, 9, 1, dzdVar7);
        b = lvdVar10;
        dzd dzdVar8 = dzd.BYTE_STRING;
        lvd lvdVar11 = new lvd("BYTES", 10, 10, 1, dzdVar8);
        lvd lvdVar12 = new lvd("UINT32", 11, 11, 1, dzdVar4);
        dzd dzdVar9 = dzd.ENUM;
        lvd lvdVar13 = new lvd("ENUM", 12, 12, 1, dzdVar9);
        c = lvdVar13;
        lvd lvdVar14 = new lvd("SFIXED32", 13, 13, 1, dzdVar4);
        lvd lvdVar15 = new lvd("SFIXED64", 14, 14, 1, dzdVar3);
        lvd lvdVar16 = new lvd("SINT32", 15, 15, 1, dzdVar4);
        lvd lvdVar17 = new lvd("SINT64", 16, 16, 1, dzdVar3);
        lvd lvdVar18 = new lvd("GROUP", 17, 17, 1, dzdVar7);
        d = lvdVar18;
        lvd lvdVar19 = new lvd("DOUBLE_LIST", 18, 18, 2, dzdVar);
        e = lvdVar19;
        lvd lvdVar20 = new lvd("FLOAT_LIST", 19, 19, 2, dzdVar2);
        lvd lvdVar21 = new lvd("INT64_LIST", 20, 20, 2, dzdVar3);
        lvd lvdVar22 = new lvd("UINT64_LIST", 21, 21, 2, dzdVar3);
        lvd lvdVar23 = new lvd("INT32_LIST", 22, 22, 2, dzdVar4);
        lvd lvdVar24 = new lvd("FIXED64_LIST", 23, 23, 2, dzdVar3);
        lvd lvdVar25 = new lvd("FIXED32_LIST", 24, 24, 2, dzdVar4);
        lvd lvdVar26 = new lvd("BOOL_LIST", 25, 25, 2, dzdVar5);
        lvd lvdVar27 = new lvd("STRING_LIST", 26, 26, 2, dzdVar6);
        lvd lvdVar28 = new lvd("MESSAGE_LIST", 27, 27, 2, dzdVar7);
        f = lvdVar28;
        lvd lvdVar29 = new lvd("BYTES_LIST", 28, 28, 2, dzdVar8);
        lvd lvdVar30 = new lvd("UINT32_LIST", 29, 29, 2, dzdVar4);
        lvd lvdVar31 = new lvd("ENUM_LIST", 30, 30, 2, dzdVar9);
        h = lvdVar31;
        lvd lvdVar32 = new lvd("SFIXED32_LIST", 31, 31, 2, dzdVar4);
        lvd lvdVar33 = new lvd("SFIXED64_LIST", 32, 32, 2, dzdVar3);
        lvd lvdVar34 = new lvd("SINT32_LIST", 33, 33, 2, dzdVar4);
        lvd lvdVar35 = new lvd("SINT64_LIST", 34, 34, 2, dzdVar3);
        lvd lvdVar36 = new lvd("DOUBLE_LIST_PACKED", 35, 35, 3, dzdVar);
        lvd lvdVar37 = new lvd("FLOAT_LIST_PACKED", 36, 36, 3, dzdVar2);
        lvd lvdVar38 = new lvd("INT64_LIST_PACKED", 37, 37, 3, dzdVar3);
        lvd lvdVar39 = new lvd("UINT64_LIST_PACKED", 38, 38, 3, dzdVar3);
        lvd lvdVar40 = new lvd("INT32_LIST_PACKED", 39, 39, 3, dzdVar4);
        lvd lvdVar41 = new lvd("FIXED64_LIST_PACKED", 40, 40, 3, dzdVar3);
        lvd lvdVar42 = new lvd("FIXED32_LIST_PACKED", 41, 41, 3, dzdVar4);
        lvd lvdVar43 = new lvd("BOOL_LIST_PACKED", 42, 42, 3, dzdVar5);
        lvd lvdVar44 = new lvd("UINT32_LIST_PACKED", 43, 43, 3, dzdVar4);
        lvd lvdVar45 = new lvd("ENUM_LIST_PACKED", 44, 44, 3, dzdVar9);
        n = lvdVar45;
        lvd lvdVar46 = new lvd("SFIXED32_LIST_PACKED", 45, 45, 3, dzdVar4);
        lvd lvdVar47 = new lvd("SFIXED64_LIST_PACKED", 46, 46, 3, dzdVar3);
        lvd lvdVar48 = new lvd("SINT32_LIST_PACKED", 47, 47, 3, dzdVar4);
        lvd lvdVar49 = new lvd("SINT64_LIST_PACKED", 48, 48, 3, dzdVar3);
        lvd lvdVar50 = new lvd("GROUP_LIST", 49, 49, 2, dzdVar7);
        r = lvdVar50;
        lvd lvdVar51 = new lvd("MAP", 50, 50, 4, dzd.VOID);
        s = lvdVar51;
        x = new lvd[]{lvdVar, lvdVar2, lvdVar3, lvdVar4, lvdVar5, lvdVar6, lvdVar7, lvdVar8, lvdVar9, lvdVar10, lvdVar11, lvdVar12, lvdVar13, lvdVar14, lvdVar15, lvdVar16, lvdVar17, lvdVar18, lvdVar19, lvdVar20, lvdVar21, lvdVar22, lvdVar23, lvdVar24, lvdVar25, lvdVar26, lvdVar27, lvdVar28, lvdVar29, lvdVar30, lvdVar31, lvdVar32, lvdVar33, lvdVar34, lvdVar35, lvdVar36, lvdVar37, lvdVar38, lvdVar39, lvdVar40, lvdVar41, lvdVar42, lvdVar43, lvdVar44, lvdVar45, lvdVar46, lvdVar47, lvdVar48, lvdVar49, lvdVar50, lvdVar51};
        lvd[] values = values();
        w = new lvd[values.length];
        for (lvd lvdVar52 : values) {
            w[lvdVar52.a] = lvdVar52;
        }
    }

    public lvd(String str, int i, int i2, int i3, dzd dzdVar) {
        this.a = i2;
        int i4 = svd.a[js8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = dzdVar.a;
        }
        if (i3 == 1) {
            int i5 = svd.b[dzdVar.ordinal()];
        }
    }

    public static lvd[] values() {
        return (lvd[]) x.clone();
    }
}
