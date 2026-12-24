package defpackage;
public final class gae {
    public static final gae b;
    public static final gae c;
    public static final gae d;
    public static final gae e;
    public static final gae f;
    public static final gae h;
    public static final gae n;
    public static final gae r;
    public static final gae s;
    public static final gae[] w;
    public static final gae[] x;
    public final byte a;
    gae EF0;

    static {
        yde ydeVar = yde.DOUBLE;
        gae gaeVar = new gae("DOUBLE", 0, 0, 1, ydeVar);
        yde ydeVar2 = yde.FLOAT;
        gae gaeVar2 = new gae("FLOAT", 1, 1, 1, ydeVar2);
        yde ydeVar3 = yde.LONG;
        gae gaeVar3 = new gae("INT64", 2, 2, 1, ydeVar3);
        gae gaeVar4 = new gae("UINT64", 3, 3, 1, ydeVar3);
        yde ydeVar4 = yde.INT;
        gae gaeVar5 = new gae("INT32", 4, 4, 1, ydeVar4);
        gae gaeVar6 = new gae("FIXED64", 5, 5, 1, ydeVar3);
        gae gaeVar7 = new gae("FIXED32", 6, 6, 1, ydeVar4);
        yde ydeVar5 = yde.BOOLEAN;
        gae gaeVar8 = new gae("BOOL", 7, 7, 1, ydeVar5);
        yde ydeVar6 = yde.STRING;
        gae gaeVar9 = new gae("STRING", 8, 8, 1, ydeVar6);
        yde ydeVar7 = yde.MESSAGE;
        gae gaeVar10 = new gae("MESSAGE", 9, 9, 1, ydeVar7);
        b = gaeVar10;
        yde ydeVar8 = yde.BYTE_STRING;
        gae gaeVar11 = new gae("BYTES", 10, 10, 1, ydeVar8);
        gae gaeVar12 = new gae("UINT32", 11, 11, 1, ydeVar4);
        yde ydeVar9 = yde.ENUM;
        gae gaeVar13 = new gae("ENUM", 12, 12, 1, ydeVar9);
        c = gaeVar13;
        gae gaeVar14 = new gae("SFIXED32", 13, 13, 1, ydeVar4);
        gae gaeVar15 = new gae("SFIXED64", 14, 14, 1, ydeVar3);
        gae gaeVar16 = new gae("SINT32", 15, 15, 1, ydeVar4);
        gae gaeVar17 = new gae("SINT64", 16, 16, 1, ydeVar3);
        gae gaeVar18 = new gae("GROUP", 17, 17, 1, ydeVar7);
        d = gaeVar18;
        gae gaeVar19 = new gae("DOUBLE_LIST", 18, 18, 2, ydeVar);
        e = gaeVar19;
        gae gaeVar20 = new gae("FLOAT_LIST", 19, 19, 2, ydeVar2);
        gae gaeVar21 = new gae("INT64_LIST", 20, 20, 2, ydeVar3);
        gae gaeVar22 = new gae("UINT64_LIST", 21, 21, 2, ydeVar3);
        gae gaeVar23 = new gae("INT32_LIST", 22, 22, 2, ydeVar4);
        gae gaeVar24 = new gae("FIXED64_LIST", 23, 23, 2, ydeVar3);
        gae gaeVar25 = new gae("FIXED32_LIST", 24, 24, 2, ydeVar4);
        gae gaeVar26 = new gae("BOOL_LIST", 25, 25, 2, ydeVar5);
        gae gaeVar27 = new gae("STRING_LIST", 26, 26, 2, ydeVar6);
        gae gaeVar28 = new gae("MESSAGE_LIST", 27, 27, 2, ydeVar7);
        f = gaeVar28;
        gae gaeVar29 = new gae("BYTES_LIST", 28, 28, 2, ydeVar8);
        gae gaeVar30 = new gae("UINT32_LIST", 29, 29, 2, ydeVar4);
        gae gaeVar31 = new gae("ENUM_LIST", 30, 30, 2, ydeVar9);
        h = gaeVar31;
        gae gaeVar32 = new gae("SFIXED32_LIST", 31, 31, 2, ydeVar4);
        gae gaeVar33 = new gae("SFIXED64_LIST", 32, 32, 2, ydeVar3);
        gae gaeVar34 = new gae("SINT32_LIST", 33, 33, 2, ydeVar4);
        gae gaeVar35 = new gae("SINT64_LIST", 34, 34, 2, ydeVar3);
        gae gaeVar36 = new gae("DOUBLE_LIST_PACKED", 35, 35, 3, ydeVar);
        gae gaeVar37 = new gae("FLOAT_LIST_PACKED", 36, 36, 3, ydeVar2);
        gae gaeVar38 = new gae("INT64_LIST_PACKED", 37, 37, 3, ydeVar3);
        gae gaeVar39 = new gae("UINT64_LIST_PACKED", 38, 38, 3, ydeVar3);
        gae gaeVar40 = new gae("INT32_LIST_PACKED", 39, 39, 3, ydeVar4);
        gae gaeVar41 = new gae("FIXED64_LIST_PACKED", 40, 40, 3, ydeVar3);
        gae gaeVar42 = new gae("FIXED32_LIST_PACKED", 41, 41, 3, ydeVar4);
        gae gaeVar43 = new gae("BOOL_LIST_PACKED", 42, 42, 3, ydeVar5);
        gae gaeVar44 = new gae("UINT32_LIST_PACKED", 43, 43, 3, ydeVar4);
        gae gaeVar45 = new gae("ENUM_LIST_PACKED", 44, 44, 3, ydeVar9);
        n = gaeVar45;
        gae gaeVar46 = new gae("SFIXED32_LIST_PACKED", 45, 45, 3, ydeVar4);
        gae gaeVar47 = new gae("SFIXED64_LIST_PACKED", 46, 46, 3, ydeVar3);
        gae gaeVar48 = new gae("SINT32_LIST_PACKED", 47, 47, 3, ydeVar4);
        gae gaeVar49 = new gae("SINT64_LIST_PACKED", 48, 48, 3, ydeVar3);
        gae gaeVar50 = new gae("GROUP_LIST", 49, 49, 2, ydeVar7);
        r = gaeVar50;
        gae gaeVar51 = new gae("MAP", 50, 50, 4, yde.VOID);
        s = gaeVar51;
        x = new gae[]{gaeVar, gaeVar2, gaeVar3, gaeVar4, gaeVar5, gaeVar6, gaeVar7, gaeVar8, gaeVar9, gaeVar10, gaeVar11, gaeVar12, gaeVar13, gaeVar14, gaeVar15, gaeVar16, gaeVar17, gaeVar18, gaeVar19, gaeVar20, gaeVar21, gaeVar22, gaeVar23, gaeVar24, gaeVar25, gaeVar26, gaeVar27, gaeVar28, gaeVar29, gaeVar30, gaeVar31, gaeVar32, gaeVar33, gaeVar34, gaeVar35, gaeVar36, gaeVar37, gaeVar38, gaeVar39, gaeVar40, gaeVar41, gaeVar42, gaeVar43, gaeVar44, gaeVar45, gaeVar46, gaeVar47, gaeVar48, gaeVar49, gaeVar50, gaeVar51};
        gae[] values = values();
        w = new gae[values.length];
        for (gae gaeVar52 : values) {
            w[gaeVar52.a] = gaeVar52;
        }
    }

    public gae(String str, int i, int i2, int i3, yde ydeVar) {
        this.a = i2;
        int i4 = nae.a[j19.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = ydeVar.a;
        }
        if (i3 == 1) {
            int i5 = nae.b[ydeVar.ordinal()];
        }
    }

    public static gae[] values() {
        return (gae[]) x.clone();
    }
}
