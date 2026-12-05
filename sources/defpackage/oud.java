package defpackage;
public final class oud {
    public static final oud b;
    public static final oud c;
    public static final oud d;
    public static final oud e;
    public static final oud f;
    public static final oud h;
    public static final oud n;
    public static final oud r;
    public static final oud s;
    public static final oud[] w;
    public static final oud[] x;
    public final byte a;
    oud EF0;

    static {
        fyd fydVar = fyd.DOUBLE;
        oud oudVar = new oud("DOUBLE", 0, 0, 1, fydVar);
        fyd fydVar2 = fyd.FLOAT;
        oud oudVar2 = new oud("FLOAT", 1, 1, 1, fydVar2);
        fyd fydVar3 = fyd.LONG;
        oud oudVar3 = new oud("INT64", 2, 2, 1, fydVar3);
        oud oudVar4 = new oud("UINT64", 3, 3, 1, fydVar3);
        fyd fydVar4 = fyd.INT;
        oud oudVar5 = new oud("INT32", 4, 4, 1, fydVar4);
        oud oudVar6 = new oud("FIXED64", 5, 5, 1, fydVar3);
        oud oudVar7 = new oud("FIXED32", 6, 6, 1, fydVar4);
        fyd fydVar5 = fyd.BOOLEAN;
        oud oudVar8 = new oud("BOOL", 7, 7, 1, fydVar5);
        fyd fydVar6 = fyd.STRING;
        oud oudVar9 = new oud("STRING", 8, 8, 1, fydVar6);
        fyd fydVar7 = fyd.MESSAGE;
        oud oudVar10 = new oud("MESSAGE", 9, 9, 1, fydVar7);
        b = oudVar10;
        fyd fydVar8 = fyd.BYTE_STRING;
        oud oudVar11 = new oud("BYTES", 10, 10, 1, fydVar8);
        oud oudVar12 = new oud("UINT32", 11, 11, 1, fydVar4);
        fyd fydVar9 = fyd.ENUM;
        oud oudVar13 = new oud("ENUM", 12, 12, 1, fydVar9);
        c = oudVar13;
        oud oudVar14 = new oud("SFIXED32", 13, 13, 1, fydVar4);
        oud oudVar15 = new oud("SFIXED64", 14, 14, 1, fydVar3);
        oud oudVar16 = new oud("SINT32", 15, 15, 1, fydVar4);
        oud oudVar17 = new oud("SINT64", 16, 16, 1, fydVar3);
        oud oudVar18 = new oud("GROUP", 17, 17, 1, fydVar7);
        d = oudVar18;
        oud oudVar19 = new oud("DOUBLE_LIST", 18, 18, 2, fydVar);
        e = oudVar19;
        oud oudVar20 = new oud("FLOAT_LIST", 19, 19, 2, fydVar2);
        oud oudVar21 = new oud("INT64_LIST", 20, 20, 2, fydVar3);
        oud oudVar22 = new oud("UINT64_LIST", 21, 21, 2, fydVar3);
        oud oudVar23 = new oud("INT32_LIST", 22, 22, 2, fydVar4);
        oud oudVar24 = new oud("FIXED64_LIST", 23, 23, 2, fydVar3);
        oud oudVar25 = new oud("FIXED32_LIST", 24, 24, 2, fydVar4);
        oud oudVar26 = new oud("BOOL_LIST", 25, 25, 2, fydVar5);
        oud oudVar27 = new oud("STRING_LIST", 26, 26, 2, fydVar6);
        oud oudVar28 = new oud("MESSAGE_LIST", 27, 27, 2, fydVar7);
        f = oudVar28;
        oud oudVar29 = new oud("BYTES_LIST", 28, 28, 2, fydVar8);
        oud oudVar30 = new oud("UINT32_LIST", 29, 29, 2, fydVar4);
        oud oudVar31 = new oud("ENUM_LIST", 30, 30, 2, fydVar9);
        h = oudVar31;
        oud oudVar32 = new oud("SFIXED32_LIST", 31, 31, 2, fydVar4);
        oud oudVar33 = new oud("SFIXED64_LIST", 32, 32, 2, fydVar3);
        oud oudVar34 = new oud("SINT32_LIST", 33, 33, 2, fydVar4);
        oud oudVar35 = new oud("SINT64_LIST", 34, 34, 2, fydVar3);
        oud oudVar36 = new oud("DOUBLE_LIST_PACKED", 35, 35, 3, fydVar);
        oud oudVar37 = new oud("FLOAT_LIST_PACKED", 36, 36, 3, fydVar2);
        oud oudVar38 = new oud("INT64_LIST_PACKED", 37, 37, 3, fydVar3);
        oud oudVar39 = new oud("UINT64_LIST_PACKED", 38, 38, 3, fydVar3);
        oud oudVar40 = new oud("INT32_LIST_PACKED", 39, 39, 3, fydVar4);
        oud oudVar41 = new oud("FIXED64_LIST_PACKED", 40, 40, 3, fydVar3);
        oud oudVar42 = new oud("FIXED32_LIST_PACKED", 41, 41, 3, fydVar4);
        oud oudVar43 = new oud("BOOL_LIST_PACKED", 42, 42, 3, fydVar5);
        oud oudVar44 = new oud("UINT32_LIST_PACKED", 43, 43, 3, fydVar4);
        oud oudVar45 = new oud("ENUM_LIST_PACKED", 44, 44, 3, fydVar9);
        n = oudVar45;
        oud oudVar46 = new oud("SFIXED32_LIST_PACKED", 45, 45, 3, fydVar4);
        oud oudVar47 = new oud("SFIXED64_LIST_PACKED", 46, 46, 3, fydVar3);
        oud oudVar48 = new oud("SINT32_LIST_PACKED", 47, 47, 3, fydVar4);
        oud oudVar49 = new oud("SINT64_LIST_PACKED", 48, 48, 3, fydVar3);
        oud oudVar50 = new oud("GROUP_LIST", 49, 49, 2, fydVar7);
        r = oudVar50;
        oud oudVar51 = new oud("MAP", 50, 50, 4, fyd.VOID);
        s = oudVar51;
        x = new oud[]{oudVar, oudVar2, oudVar3, oudVar4, oudVar5, oudVar6, oudVar7, oudVar8, oudVar9, oudVar10, oudVar11, oudVar12, oudVar13, oudVar14, oudVar15, oudVar16, oudVar17, oudVar18, oudVar19, oudVar20, oudVar21, oudVar22, oudVar23, oudVar24, oudVar25, oudVar26, oudVar27, oudVar28, oudVar29, oudVar30, oudVar31, oudVar32, oudVar33, oudVar34, oudVar35, oudVar36, oudVar37, oudVar38, oudVar39, oudVar40, oudVar41, oudVar42, oudVar43, oudVar44, oudVar45, oudVar46, oudVar47, oudVar48, oudVar49, oudVar50, oudVar51};
        oud[] values = values();
        w = new oud[values.length];
        for (oud oudVar52 : values) {
            w[oudVar52.a] = oudVar52;
        }
    }

    public oud(String str, int i, int i2, int i3, fyd fydVar) {
        this.a = i2;
        int i4 = vud.a[xq8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = fydVar.a;
        }
        if (i3 == 1) {
            int i5 = vud.b[fydVar.ordinal()];
        }
    }

    public static oud[] values() {
        return (oud[]) x.clone();
    }
}
