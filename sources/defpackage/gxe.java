package defpackage;
public final class gxe {
    public static final gxe b;
    public static final gxe c;
    public static final gxe[] d;
    public static final gxe[] e;
    public final byte a;
    gxe EF0;

    static {
        x0f x0fVar = x0f.DOUBLE;
        gxe gxeVar = new gxe("DOUBLE", 0, 0, 1, x0fVar);
        x0f x0fVar2 = x0f.FLOAT;
        gxe gxeVar2 = new gxe("FLOAT", 1, 1, 1, x0fVar2);
        x0f x0fVar3 = x0f.LONG;
        gxe gxeVar3 = new gxe("INT64", 2, 2, 1, x0fVar3);
        gxe gxeVar4 = new gxe("UINT64", 3, 3, 1, x0fVar3);
        x0f x0fVar4 = x0f.INT;
        gxe gxeVar5 = new gxe("INT32", 4, 4, 1, x0fVar4);
        gxe gxeVar6 = new gxe("FIXED64", 5, 5, 1, x0fVar3);
        gxe gxeVar7 = new gxe("FIXED32", 6, 6, 1, x0fVar4);
        x0f x0fVar5 = x0f.BOOLEAN;
        gxe gxeVar8 = new gxe("BOOL", 7, 7, 1, x0fVar5);
        x0f x0fVar6 = x0f.STRING;
        gxe gxeVar9 = new gxe("STRING", 8, 8, 1, x0fVar6);
        x0f x0fVar7 = x0f.MESSAGE;
        gxe gxeVar10 = new gxe("MESSAGE", 9, 9, 1, x0fVar7);
        x0f x0fVar8 = x0f.BYTE_STRING;
        gxe gxeVar11 = new gxe("BYTES", 10, 10, 1, x0fVar8);
        gxe gxeVar12 = new gxe("UINT32", 11, 11, 1, x0fVar4);
        x0f x0fVar9 = x0f.ENUM;
        gxe gxeVar13 = new gxe("ENUM", 12, 12, 1, x0fVar9);
        gxe gxeVar14 = new gxe("SFIXED32", 13, 13, 1, x0fVar4);
        gxe gxeVar15 = new gxe("SFIXED64", 14, 14, 1, x0fVar3);
        gxe gxeVar16 = new gxe("SINT32", 15, 15, 1, x0fVar4);
        gxe gxeVar17 = new gxe("SINT64", 16, 16, 1, x0fVar3);
        gxe gxeVar18 = new gxe("GROUP", 17, 17, 1, x0fVar7);
        gxe gxeVar19 = new gxe("DOUBLE_LIST", 18, 18, 2, x0fVar);
        gxe gxeVar20 = new gxe("FLOAT_LIST", 19, 19, 2, x0fVar2);
        gxe gxeVar21 = new gxe("INT64_LIST", 20, 20, 2, x0fVar3);
        gxe gxeVar22 = new gxe("UINT64_LIST", 21, 21, 2, x0fVar3);
        gxe gxeVar23 = new gxe("INT32_LIST", 22, 22, 2, x0fVar4);
        gxe gxeVar24 = new gxe("FIXED64_LIST", 23, 23, 2, x0fVar3);
        gxe gxeVar25 = new gxe("FIXED32_LIST", 24, 24, 2, x0fVar4);
        gxe gxeVar26 = new gxe("BOOL_LIST", 25, 25, 2, x0fVar5);
        gxe gxeVar27 = new gxe("STRING_LIST", 26, 26, 2, x0fVar6);
        gxe gxeVar28 = new gxe("MESSAGE_LIST", 27, 27, 2, x0fVar7);
        gxe gxeVar29 = new gxe("BYTES_LIST", 28, 28, 2, x0fVar8);
        gxe gxeVar30 = new gxe("UINT32_LIST", 29, 29, 2, x0fVar4);
        gxe gxeVar31 = new gxe("ENUM_LIST", 30, 30, 2, x0fVar9);
        gxe gxeVar32 = new gxe("SFIXED32_LIST", 31, 31, 2, x0fVar4);
        gxe gxeVar33 = new gxe("SFIXED64_LIST", 32, 32, 2, x0fVar3);
        gxe gxeVar34 = new gxe("SINT32_LIST", 33, 33, 2, x0fVar4);
        gxe gxeVar35 = new gxe("SINT64_LIST", 34, 34, 2, x0fVar3);
        gxe gxeVar36 = new gxe("DOUBLE_LIST_PACKED", 35, 35, 3, x0fVar);
        b = gxeVar36;
        gxe gxeVar37 = new gxe("FLOAT_LIST_PACKED", 36, 36, 3, x0fVar2);
        gxe gxeVar38 = new gxe("INT64_LIST_PACKED", 37, 37, 3, x0fVar3);
        gxe gxeVar39 = new gxe("UINT64_LIST_PACKED", 38, 38, 3, x0fVar3);
        gxe gxeVar40 = new gxe("INT32_LIST_PACKED", 39, 39, 3, x0fVar4);
        gxe gxeVar41 = new gxe("FIXED64_LIST_PACKED", 40, 40, 3, x0fVar3);
        gxe gxeVar42 = new gxe("FIXED32_LIST_PACKED", 41, 41, 3, x0fVar4);
        gxe gxeVar43 = new gxe("BOOL_LIST_PACKED", 42, 42, 3, x0fVar5);
        gxe gxeVar44 = new gxe("UINT32_LIST_PACKED", 43, 43, 3, x0fVar4);
        gxe gxeVar45 = new gxe("ENUM_LIST_PACKED", 44, 44, 3, x0fVar9);
        gxe gxeVar46 = new gxe("SFIXED32_LIST_PACKED", 45, 45, 3, x0fVar4);
        gxe gxeVar47 = new gxe("SFIXED64_LIST_PACKED", 46, 46, 3, x0fVar3);
        gxe gxeVar48 = new gxe("SINT32_LIST_PACKED", 47, 47, 3, x0fVar4);
        gxe gxeVar49 = new gxe("SINT64_LIST_PACKED", 48, 48, 3, x0fVar3);
        c = gxeVar49;
        e = new gxe[]{gxeVar, gxeVar2, gxeVar3, gxeVar4, gxeVar5, gxeVar6, gxeVar7, gxeVar8, gxeVar9, gxeVar10, gxeVar11, gxeVar12, gxeVar13, gxeVar14, gxeVar15, gxeVar16, gxeVar17, gxeVar18, gxeVar19, gxeVar20, gxeVar21, gxeVar22, gxeVar23, gxeVar24, gxeVar25, gxeVar26, gxeVar27, gxeVar28, gxeVar29, gxeVar30, gxeVar31, gxeVar32, gxeVar33, gxeVar34, gxeVar35, gxeVar36, gxeVar37, gxeVar38, gxeVar39, gxeVar40, gxeVar41, gxeVar42, gxeVar43, gxeVar44, gxeVar45, gxeVar46, gxeVar47, gxeVar48, gxeVar49, new gxe("GROUP_LIST", 49, 49, 2, x0fVar7), new gxe("MAP", 50, 50, 4, x0f.VOID)};
        gxe[] values = values();
        d = new gxe[values.length];
        for (gxe gxeVar50 : values) {
            d[gxeVar50.a] = gxeVar50;
        }
    }

    public gxe(String str, int i, int i2, int i3, x0f x0fVar) {
        this.a = i2;
        int i4 = qxe.a[op8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = x0fVar.a;
            }
        } else {
            Class cls2 = x0fVar.a;
        }
        if (i3 == 1) {
            int i5 = qxe.b[x0fVar.ordinal()];
        }
    }

    public static gxe[] values() {
        return (gxe[]) e.clone();
    }
}
