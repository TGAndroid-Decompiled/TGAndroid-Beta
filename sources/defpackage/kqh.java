package defpackage;
public final class kqh {
    public static final kqh b;
    public static final kqh c;
    public static final kqh[] d;
    public static final kqh[] e;
    public final byte a;
    kqh EF0;

    static {
        frh frhVar = frh.DOUBLE;
        kqh kqhVar = new kqh("DOUBLE", 0, 0, 1, frhVar);
        frh frhVar2 = frh.FLOAT;
        kqh kqhVar2 = new kqh("FLOAT", 1, 1, 1, frhVar2);
        frh frhVar3 = frh.LONG;
        kqh kqhVar3 = new kqh("INT64", 2, 2, 1, frhVar3);
        kqh kqhVar4 = new kqh("UINT64", 3, 3, 1, frhVar3);
        frh frhVar4 = frh.INT;
        kqh kqhVar5 = new kqh("INT32", 4, 4, 1, frhVar4);
        kqh kqhVar6 = new kqh("FIXED64", 5, 5, 1, frhVar3);
        kqh kqhVar7 = new kqh("FIXED32", 6, 6, 1, frhVar4);
        frh frhVar5 = frh.BOOLEAN;
        kqh kqhVar8 = new kqh("BOOL", 7, 7, 1, frhVar5);
        frh frhVar6 = frh.STRING;
        kqh kqhVar9 = new kqh("STRING", 8, 8, 1, frhVar6);
        frh frhVar7 = frh.MESSAGE;
        kqh kqhVar10 = new kqh("MESSAGE", 9, 9, 1, frhVar7);
        frh frhVar8 = frh.BYTE_STRING;
        kqh kqhVar11 = new kqh("BYTES", 10, 10, 1, frhVar8);
        kqh kqhVar12 = new kqh("UINT32", 11, 11, 1, frhVar4);
        frh frhVar9 = frh.ENUM;
        kqh kqhVar13 = new kqh("ENUM", 12, 12, 1, frhVar9);
        kqh kqhVar14 = new kqh("SFIXED32", 13, 13, 1, frhVar4);
        kqh kqhVar15 = new kqh("SFIXED64", 14, 14, 1, frhVar3);
        kqh kqhVar16 = new kqh("SINT32", 15, 15, 1, frhVar4);
        kqh kqhVar17 = new kqh("SINT64", 16, 16, 1, frhVar3);
        kqh kqhVar18 = new kqh("GROUP", 17, 17, 1, frhVar7);
        kqh kqhVar19 = new kqh("DOUBLE_LIST", 18, 18, 2, frhVar);
        kqh kqhVar20 = new kqh("FLOAT_LIST", 19, 19, 2, frhVar2);
        kqh kqhVar21 = new kqh("INT64_LIST", 20, 20, 2, frhVar3);
        kqh kqhVar22 = new kqh("UINT64_LIST", 21, 21, 2, frhVar3);
        kqh kqhVar23 = new kqh("INT32_LIST", 22, 22, 2, frhVar4);
        kqh kqhVar24 = new kqh("FIXED64_LIST", 23, 23, 2, frhVar3);
        kqh kqhVar25 = new kqh("FIXED32_LIST", 24, 24, 2, frhVar4);
        kqh kqhVar26 = new kqh("BOOL_LIST", 25, 25, 2, frhVar5);
        kqh kqhVar27 = new kqh("STRING_LIST", 26, 26, 2, frhVar6);
        kqh kqhVar28 = new kqh("MESSAGE_LIST", 27, 27, 2, frhVar7);
        kqh kqhVar29 = new kqh("BYTES_LIST", 28, 28, 2, frhVar8);
        kqh kqhVar30 = new kqh("UINT32_LIST", 29, 29, 2, frhVar4);
        kqh kqhVar31 = new kqh("ENUM_LIST", 30, 30, 2, frhVar9);
        kqh kqhVar32 = new kqh("SFIXED32_LIST", 31, 31, 2, frhVar4);
        kqh kqhVar33 = new kqh("SFIXED64_LIST", 32, 32, 2, frhVar3);
        kqh kqhVar34 = new kqh("SINT32_LIST", 33, 33, 2, frhVar4);
        kqh kqhVar35 = new kqh("SINT64_LIST", 34, 34, 2, frhVar3);
        kqh kqhVar36 = new kqh("DOUBLE_LIST_PACKED", 35, 35, 3, frhVar);
        b = kqhVar36;
        kqh kqhVar37 = new kqh("FLOAT_LIST_PACKED", 36, 36, 3, frhVar2);
        kqh kqhVar38 = new kqh("INT64_LIST_PACKED", 37, 37, 3, frhVar3);
        kqh kqhVar39 = new kqh("UINT64_LIST_PACKED", 38, 38, 3, frhVar3);
        kqh kqhVar40 = new kqh("INT32_LIST_PACKED", 39, 39, 3, frhVar4);
        kqh kqhVar41 = new kqh("FIXED64_LIST_PACKED", 40, 40, 3, frhVar3);
        kqh kqhVar42 = new kqh("FIXED32_LIST_PACKED", 41, 41, 3, frhVar4);
        kqh kqhVar43 = new kqh("BOOL_LIST_PACKED", 42, 42, 3, frhVar5);
        kqh kqhVar44 = new kqh("UINT32_LIST_PACKED", 43, 43, 3, frhVar4);
        kqh kqhVar45 = new kqh("ENUM_LIST_PACKED", 44, 44, 3, frhVar9);
        kqh kqhVar46 = new kqh("SFIXED32_LIST_PACKED", 45, 45, 3, frhVar4);
        kqh kqhVar47 = new kqh("SFIXED64_LIST_PACKED", 46, 46, 3, frhVar3);
        kqh kqhVar48 = new kqh("SINT32_LIST_PACKED", 47, 47, 3, frhVar4);
        kqh kqhVar49 = new kqh("SINT64_LIST_PACKED", 48, 48, 3, frhVar3);
        c = kqhVar49;
        e = new kqh[]{kqhVar, kqhVar2, kqhVar3, kqhVar4, kqhVar5, kqhVar6, kqhVar7, kqhVar8, kqhVar9, kqhVar10, kqhVar11, kqhVar12, kqhVar13, kqhVar14, kqhVar15, kqhVar16, kqhVar17, kqhVar18, kqhVar19, kqhVar20, kqhVar21, kqhVar22, kqhVar23, kqhVar24, kqhVar25, kqhVar26, kqhVar27, kqhVar28, kqhVar29, kqhVar30, kqhVar31, kqhVar32, kqhVar33, kqhVar34, kqhVar35, kqhVar36, kqhVar37, kqhVar38, kqhVar39, kqhVar40, kqhVar41, kqhVar42, kqhVar43, kqhVar44, kqhVar45, kqhVar46, kqhVar47, kqhVar48, kqhVar49, new kqh("GROUP_LIST", 49, 49, 2, frhVar7), new kqh("MAP", 50, 50, 4, frh.VOID)};
        kqh[] values = values();
        d = new kqh[values.length];
        for (kqh kqhVar50 : values) {
            d[kqhVar50.a] = kqhVar50;
        }
    }

    public kqh(String str, int i, int i2, int i3, frh frhVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = frhVar.a;
            }
        } else {
            Class cls2 = frhVar.a;
        }
        if (i3 == 1) {
            frh frhVar2 = frh.VOID;
            frhVar.ordinal();
        }
    }

    public static kqh[] values() {
        return (kqh[]) e.clone();
    }
}
