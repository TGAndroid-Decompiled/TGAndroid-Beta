package defpackage;
public final class tud {
    public static final tud b;
    public static final tud c;
    public static final tud d;
    public static final tud e;
    public static final tud f;
    public static final tud h;
    public static final tud n;
    public static final tud r;
    public static final tud s;
    public static final tud[] w;
    public static final tud[] x;
    public final byte a;
    tud EF0;

    static {
        kyd kydVar = kyd.DOUBLE;
        tud tudVar = new tud("DOUBLE", 0, 0, 1, kydVar);
        kyd kydVar2 = kyd.FLOAT;
        tud tudVar2 = new tud("FLOAT", 1, 1, 1, kydVar2);
        kyd kydVar3 = kyd.LONG;
        tud tudVar3 = new tud("INT64", 2, 2, 1, kydVar3);
        tud tudVar4 = new tud("UINT64", 3, 3, 1, kydVar3);
        kyd kydVar4 = kyd.INT;
        tud tudVar5 = new tud("INT32", 4, 4, 1, kydVar4);
        tud tudVar6 = new tud("FIXED64", 5, 5, 1, kydVar3);
        tud tudVar7 = new tud("FIXED32", 6, 6, 1, kydVar4);
        kyd kydVar5 = kyd.BOOLEAN;
        tud tudVar8 = new tud("BOOL", 7, 7, 1, kydVar5);
        kyd kydVar6 = kyd.STRING;
        tud tudVar9 = new tud("STRING", 8, 8, 1, kydVar6);
        kyd kydVar7 = kyd.MESSAGE;
        tud tudVar10 = new tud("MESSAGE", 9, 9, 1, kydVar7);
        b = tudVar10;
        kyd kydVar8 = kyd.BYTE_STRING;
        tud tudVar11 = new tud("BYTES", 10, 10, 1, kydVar8);
        tud tudVar12 = new tud("UINT32", 11, 11, 1, kydVar4);
        kyd kydVar9 = kyd.ENUM;
        tud tudVar13 = new tud("ENUM", 12, 12, 1, kydVar9);
        c = tudVar13;
        tud tudVar14 = new tud("SFIXED32", 13, 13, 1, kydVar4);
        tud tudVar15 = new tud("SFIXED64", 14, 14, 1, kydVar3);
        tud tudVar16 = new tud("SINT32", 15, 15, 1, kydVar4);
        tud tudVar17 = new tud("SINT64", 16, 16, 1, kydVar3);
        tud tudVar18 = new tud("GROUP", 17, 17, 1, kydVar7);
        d = tudVar18;
        tud tudVar19 = new tud("DOUBLE_LIST", 18, 18, 2, kydVar);
        e = tudVar19;
        tud tudVar20 = new tud("FLOAT_LIST", 19, 19, 2, kydVar2);
        tud tudVar21 = new tud("INT64_LIST", 20, 20, 2, kydVar3);
        tud tudVar22 = new tud("UINT64_LIST", 21, 21, 2, kydVar3);
        tud tudVar23 = new tud("INT32_LIST", 22, 22, 2, kydVar4);
        tud tudVar24 = new tud("FIXED64_LIST", 23, 23, 2, kydVar3);
        tud tudVar25 = new tud("FIXED32_LIST", 24, 24, 2, kydVar4);
        tud tudVar26 = new tud("BOOL_LIST", 25, 25, 2, kydVar5);
        tud tudVar27 = new tud("STRING_LIST", 26, 26, 2, kydVar6);
        tud tudVar28 = new tud("MESSAGE_LIST", 27, 27, 2, kydVar7);
        f = tudVar28;
        tud tudVar29 = new tud("BYTES_LIST", 28, 28, 2, kydVar8);
        tud tudVar30 = new tud("UINT32_LIST", 29, 29, 2, kydVar4);
        tud tudVar31 = new tud("ENUM_LIST", 30, 30, 2, kydVar9);
        h = tudVar31;
        tud tudVar32 = new tud("SFIXED32_LIST", 31, 31, 2, kydVar4);
        tud tudVar33 = new tud("SFIXED64_LIST", 32, 32, 2, kydVar3);
        tud tudVar34 = new tud("SINT32_LIST", 33, 33, 2, kydVar4);
        tud tudVar35 = new tud("SINT64_LIST", 34, 34, 2, kydVar3);
        tud tudVar36 = new tud("DOUBLE_LIST_PACKED", 35, 35, 3, kydVar);
        tud tudVar37 = new tud("FLOAT_LIST_PACKED", 36, 36, 3, kydVar2);
        tud tudVar38 = new tud("INT64_LIST_PACKED", 37, 37, 3, kydVar3);
        tud tudVar39 = new tud("UINT64_LIST_PACKED", 38, 38, 3, kydVar3);
        tud tudVar40 = new tud("INT32_LIST_PACKED", 39, 39, 3, kydVar4);
        tud tudVar41 = new tud("FIXED64_LIST_PACKED", 40, 40, 3, kydVar3);
        tud tudVar42 = new tud("FIXED32_LIST_PACKED", 41, 41, 3, kydVar4);
        tud tudVar43 = new tud("BOOL_LIST_PACKED", 42, 42, 3, kydVar5);
        tud tudVar44 = new tud("UINT32_LIST_PACKED", 43, 43, 3, kydVar4);
        tud tudVar45 = new tud("ENUM_LIST_PACKED", 44, 44, 3, kydVar9);
        n = tudVar45;
        tud tudVar46 = new tud("SFIXED32_LIST_PACKED", 45, 45, 3, kydVar4);
        tud tudVar47 = new tud("SFIXED64_LIST_PACKED", 46, 46, 3, kydVar3);
        tud tudVar48 = new tud("SINT32_LIST_PACKED", 47, 47, 3, kydVar4);
        tud tudVar49 = new tud("SINT64_LIST_PACKED", 48, 48, 3, kydVar3);
        tud tudVar50 = new tud("GROUP_LIST", 49, 49, 2, kydVar7);
        r = tudVar50;
        tud tudVar51 = new tud("MAP", 50, 50, 4, kyd.VOID);
        s = tudVar51;
        x = new tud[]{tudVar, tudVar2, tudVar3, tudVar4, tudVar5, tudVar6, tudVar7, tudVar8, tudVar9, tudVar10, tudVar11, tudVar12, tudVar13, tudVar14, tudVar15, tudVar16, tudVar17, tudVar18, tudVar19, tudVar20, tudVar21, tudVar22, tudVar23, tudVar24, tudVar25, tudVar26, tudVar27, tudVar28, tudVar29, tudVar30, tudVar31, tudVar32, tudVar33, tudVar34, tudVar35, tudVar36, tudVar37, tudVar38, tudVar39, tudVar40, tudVar41, tudVar42, tudVar43, tudVar44, tudVar45, tudVar46, tudVar47, tudVar48, tudVar49, tudVar50, tudVar51};
        tud[] values = values();
        w = new tud[values.length];
        for (tud tudVar52 : values) {
            w[tudVar52.a] = tudVar52;
        }
    }

    public tud(String str, int i, int i2, int i3, kyd kydVar) {
        this.a = i2;
        int i4 = avd.a[er8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = kydVar.a;
        }
        if (i3 == 1) {
            int i5 = avd.b[kydVar.ordinal()];
        }
    }

    public static tud[] values() {
        return (tud[]) x.clone();
    }
}
