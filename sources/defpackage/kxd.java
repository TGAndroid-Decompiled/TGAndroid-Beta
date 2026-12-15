package defpackage;
public final class kxd {
    public static final kxd b;
    public static final kxd c;
    public static final kxd d;
    public static final kxd e;
    public static final kxd f;
    public static final kxd h;
    public static final kxd n;
    public static final kxd r;
    public static final kxd s;
    public static final kxd[] w;
    public static final kxd[] x;
    public final byte a;
    kxd EF0;

    static {
        c1e c1eVar = c1e.DOUBLE;
        kxd kxdVar = new kxd("DOUBLE", 0, 0, 1, c1eVar);
        c1e c1eVar2 = c1e.FLOAT;
        kxd kxdVar2 = new kxd("FLOAT", 1, 1, 1, c1eVar2);
        c1e c1eVar3 = c1e.LONG;
        kxd kxdVar3 = new kxd("INT64", 2, 2, 1, c1eVar3);
        kxd kxdVar4 = new kxd("UINT64", 3, 3, 1, c1eVar3);
        c1e c1eVar4 = c1e.INT;
        kxd kxdVar5 = new kxd("INT32", 4, 4, 1, c1eVar4);
        kxd kxdVar6 = new kxd("FIXED64", 5, 5, 1, c1eVar3);
        kxd kxdVar7 = new kxd("FIXED32", 6, 6, 1, c1eVar4);
        c1e c1eVar5 = c1e.BOOLEAN;
        kxd kxdVar8 = new kxd("BOOL", 7, 7, 1, c1eVar5);
        c1e c1eVar6 = c1e.STRING;
        kxd kxdVar9 = new kxd("STRING", 8, 8, 1, c1eVar6);
        c1e c1eVar7 = c1e.MESSAGE;
        kxd kxdVar10 = new kxd("MESSAGE", 9, 9, 1, c1eVar7);
        b = kxdVar10;
        c1e c1eVar8 = c1e.BYTE_STRING;
        kxd kxdVar11 = new kxd("BYTES", 10, 10, 1, c1eVar8);
        kxd kxdVar12 = new kxd("UINT32", 11, 11, 1, c1eVar4);
        c1e c1eVar9 = c1e.ENUM;
        kxd kxdVar13 = new kxd("ENUM", 12, 12, 1, c1eVar9);
        c = kxdVar13;
        kxd kxdVar14 = new kxd("SFIXED32", 13, 13, 1, c1eVar4);
        kxd kxdVar15 = new kxd("SFIXED64", 14, 14, 1, c1eVar3);
        kxd kxdVar16 = new kxd("SINT32", 15, 15, 1, c1eVar4);
        kxd kxdVar17 = new kxd("SINT64", 16, 16, 1, c1eVar3);
        kxd kxdVar18 = new kxd("GROUP", 17, 17, 1, c1eVar7);
        d = kxdVar18;
        kxd kxdVar19 = new kxd("DOUBLE_LIST", 18, 18, 2, c1eVar);
        e = kxdVar19;
        kxd kxdVar20 = new kxd("FLOAT_LIST", 19, 19, 2, c1eVar2);
        kxd kxdVar21 = new kxd("INT64_LIST", 20, 20, 2, c1eVar3);
        kxd kxdVar22 = new kxd("UINT64_LIST", 21, 21, 2, c1eVar3);
        kxd kxdVar23 = new kxd("INT32_LIST", 22, 22, 2, c1eVar4);
        kxd kxdVar24 = new kxd("FIXED64_LIST", 23, 23, 2, c1eVar3);
        kxd kxdVar25 = new kxd("FIXED32_LIST", 24, 24, 2, c1eVar4);
        kxd kxdVar26 = new kxd("BOOL_LIST", 25, 25, 2, c1eVar5);
        kxd kxdVar27 = new kxd("STRING_LIST", 26, 26, 2, c1eVar6);
        kxd kxdVar28 = new kxd("MESSAGE_LIST", 27, 27, 2, c1eVar7);
        f = kxdVar28;
        kxd kxdVar29 = new kxd("BYTES_LIST", 28, 28, 2, c1eVar8);
        kxd kxdVar30 = new kxd("UINT32_LIST", 29, 29, 2, c1eVar4);
        kxd kxdVar31 = new kxd("ENUM_LIST", 30, 30, 2, c1eVar9);
        h = kxdVar31;
        kxd kxdVar32 = new kxd("SFIXED32_LIST", 31, 31, 2, c1eVar4);
        kxd kxdVar33 = new kxd("SFIXED64_LIST", 32, 32, 2, c1eVar3);
        kxd kxdVar34 = new kxd("SINT32_LIST", 33, 33, 2, c1eVar4);
        kxd kxdVar35 = new kxd("SINT64_LIST", 34, 34, 2, c1eVar3);
        kxd kxdVar36 = new kxd("DOUBLE_LIST_PACKED", 35, 35, 3, c1eVar);
        kxd kxdVar37 = new kxd("FLOAT_LIST_PACKED", 36, 36, 3, c1eVar2);
        kxd kxdVar38 = new kxd("INT64_LIST_PACKED", 37, 37, 3, c1eVar3);
        kxd kxdVar39 = new kxd("UINT64_LIST_PACKED", 38, 38, 3, c1eVar3);
        kxd kxdVar40 = new kxd("INT32_LIST_PACKED", 39, 39, 3, c1eVar4);
        kxd kxdVar41 = new kxd("FIXED64_LIST_PACKED", 40, 40, 3, c1eVar3);
        kxd kxdVar42 = new kxd("FIXED32_LIST_PACKED", 41, 41, 3, c1eVar4);
        kxd kxdVar43 = new kxd("BOOL_LIST_PACKED", 42, 42, 3, c1eVar5);
        kxd kxdVar44 = new kxd("UINT32_LIST_PACKED", 43, 43, 3, c1eVar4);
        kxd kxdVar45 = new kxd("ENUM_LIST_PACKED", 44, 44, 3, c1eVar9);
        n = kxdVar45;
        kxd kxdVar46 = new kxd("SFIXED32_LIST_PACKED", 45, 45, 3, c1eVar4);
        kxd kxdVar47 = new kxd("SFIXED64_LIST_PACKED", 46, 46, 3, c1eVar3);
        kxd kxdVar48 = new kxd("SINT32_LIST_PACKED", 47, 47, 3, c1eVar4);
        kxd kxdVar49 = new kxd("SINT64_LIST_PACKED", 48, 48, 3, c1eVar3);
        kxd kxdVar50 = new kxd("GROUP_LIST", 49, 49, 2, c1eVar7);
        r = kxdVar50;
        kxd kxdVar51 = new kxd("MAP", 50, 50, 4, c1e.VOID);
        s = kxdVar51;
        x = new kxd[]{kxdVar, kxdVar2, kxdVar3, kxdVar4, kxdVar5, kxdVar6, kxdVar7, kxdVar8, kxdVar9, kxdVar10, kxdVar11, kxdVar12, kxdVar13, kxdVar14, kxdVar15, kxdVar16, kxdVar17, kxdVar18, kxdVar19, kxdVar20, kxdVar21, kxdVar22, kxdVar23, kxdVar24, kxdVar25, kxdVar26, kxdVar27, kxdVar28, kxdVar29, kxdVar30, kxdVar31, kxdVar32, kxdVar33, kxdVar34, kxdVar35, kxdVar36, kxdVar37, kxdVar38, kxdVar39, kxdVar40, kxdVar41, kxdVar42, kxdVar43, kxdVar44, kxdVar45, kxdVar46, kxdVar47, kxdVar48, kxdVar49, kxdVar50, kxdVar51};
        kxd[] values = values();
        w = new kxd[values.length];
        for (kxd kxdVar52 : values) {
            w[kxdVar52.a] = kxdVar52;
        }
    }

    public kxd(String str, int i, int i2, int i3, c1e c1eVar) {
        this.a = i2;
        int i4 = rxd.a[ft8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = c1eVar.a;
        }
        if (i3 == 1) {
            int i5 = rxd.b[c1eVar.ordinal()];
        }
    }

    public static kxd[] values() {
        return (kxd[]) x.clone();
    }
}
