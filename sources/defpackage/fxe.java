package defpackage;
public final class fxe {
    public static final fxe b;
    public static final fxe c;
    public static final fxe[] d;
    public static final fxe[] e;
    public final byte a;
    fxe EF0;

    static {
        w0f w0fVar = w0f.DOUBLE;
        fxe fxeVar = new fxe("DOUBLE", 0, 0, 1, w0fVar);
        w0f w0fVar2 = w0f.FLOAT;
        fxe fxeVar2 = new fxe("FLOAT", 1, 1, 1, w0fVar2);
        w0f w0fVar3 = w0f.LONG;
        fxe fxeVar3 = new fxe("INT64", 2, 2, 1, w0fVar3);
        fxe fxeVar4 = new fxe("UINT64", 3, 3, 1, w0fVar3);
        w0f w0fVar4 = w0f.INT;
        fxe fxeVar5 = new fxe("INT32", 4, 4, 1, w0fVar4);
        fxe fxeVar6 = new fxe("FIXED64", 5, 5, 1, w0fVar3);
        fxe fxeVar7 = new fxe("FIXED32", 6, 6, 1, w0fVar4);
        w0f w0fVar5 = w0f.BOOLEAN;
        fxe fxeVar8 = new fxe("BOOL", 7, 7, 1, w0fVar5);
        w0f w0fVar6 = w0f.STRING;
        fxe fxeVar9 = new fxe("STRING", 8, 8, 1, w0fVar6);
        w0f w0fVar7 = w0f.MESSAGE;
        fxe fxeVar10 = new fxe("MESSAGE", 9, 9, 1, w0fVar7);
        w0f w0fVar8 = w0f.BYTE_STRING;
        fxe fxeVar11 = new fxe("BYTES", 10, 10, 1, w0fVar8);
        fxe fxeVar12 = new fxe("UINT32", 11, 11, 1, w0fVar4);
        w0f w0fVar9 = w0f.ENUM;
        fxe fxeVar13 = new fxe("ENUM", 12, 12, 1, w0fVar9);
        fxe fxeVar14 = new fxe("SFIXED32", 13, 13, 1, w0fVar4);
        fxe fxeVar15 = new fxe("SFIXED64", 14, 14, 1, w0fVar3);
        fxe fxeVar16 = new fxe("SINT32", 15, 15, 1, w0fVar4);
        fxe fxeVar17 = new fxe("SINT64", 16, 16, 1, w0fVar3);
        fxe fxeVar18 = new fxe("GROUP", 17, 17, 1, w0fVar7);
        fxe fxeVar19 = new fxe("DOUBLE_LIST", 18, 18, 2, w0fVar);
        fxe fxeVar20 = new fxe("FLOAT_LIST", 19, 19, 2, w0fVar2);
        fxe fxeVar21 = new fxe("INT64_LIST", 20, 20, 2, w0fVar3);
        fxe fxeVar22 = new fxe("UINT64_LIST", 21, 21, 2, w0fVar3);
        fxe fxeVar23 = new fxe("INT32_LIST", 22, 22, 2, w0fVar4);
        fxe fxeVar24 = new fxe("FIXED64_LIST", 23, 23, 2, w0fVar3);
        fxe fxeVar25 = new fxe("FIXED32_LIST", 24, 24, 2, w0fVar4);
        fxe fxeVar26 = new fxe("BOOL_LIST", 25, 25, 2, w0fVar5);
        fxe fxeVar27 = new fxe("STRING_LIST", 26, 26, 2, w0fVar6);
        fxe fxeVar28 = new fxe("MESSAGE_LIST", 27, 27, 2, w0fVar7);
        fxe fxeVar29 = new fxe("BYTES_LIST", 28, 28, 2, w0fVar8);
        fxe fxeVar30 = new fxe("UINT32_LIST", 29, 29, 2, w0fVar4);
        fxe fxeVar31 = new fxe("ENUM_LIST", 30, 30, 2, w0fVar9);
        fxe fxeVar32 = new fxe("SFIXED32_LIST", 31, 31, 2, w0fVar4);
        fxe fxeVar33 = new fxe("SFIXED64_LIST", 32, 32, 2, w0fVar3);
        fxe fxeVar34 = new fxe("SINT32_LIST", 33, 33, 2, w0fVar4);
        fxe fxeVar35 = new fxe("SINT64_LIST", 34, 34, 2, w0fVar3);
        fxe fxeVar36 = new fxe("DOUBLE_LIST_PACKED", 35, 35, 3, w0fVar);
        b = fxeVar36;
        fxe fxeVar37 = new fxe("FLOAT_LIST_PACKED", 36, 36, 3, w0fVar2);
        fxe fxeVar38 = new fxe("INT64_LIST_PACKED", 37, 37, 3, w0fVar3);
        fxe fxeVar39 = new fxe("UINT64_LIST_PACKED", 38, 38, 3, w0fVar3);
        fxe fxeVar40 = new fxe("INT32_LIST_PACKED", 39, 39, 3, w0fVar4);
        fxe fxeVar41 = new fxe("FIXED64_LIST_PACKED", 40, 40, 3, w0fVar3);
        fxe fxeVar42 = new fxe("FIXED32_LIST_PACKED", 41, 41, 3, w0fVar4);
        fxe fxeVar43 = new fxe("BOOL_LIST_PACKED", 42, 42, 3, w0fVar5);
        fxe fxeVar44 = new fxe("UINT32_LIST_PACKED", 43, 43, 3, w0fVar4);
        fxe fxeVar45 = new fxe("ENUM_LIST_PACKED", 44, 44, 3, w0fVar9);
        fxe fxeVar46 = new fxe("SFIXED32_LIST_PACKED", 45, 45, 3, w0fVar4);
        fxe fxeVar47 = new fxe("SFIXED64_LIST_PACKED", 46, 46, 3, w0fVar3);
        fxe fxeVar48 = new fxe("SINT32_LIST_PACKED", 47, 47, 3, w0fVar4);
        fxe fxeVar49 = new fxe("SINT64_LIST_PACKED", 48, 48, 3, w0fVar3);
        c = fxeVar49;
        e = new fxe[]{fxeVar, fxeVar2, fxeVar3, fxeVar4, fxeVar5, fxeVar6, fxeVar7, fxeVar8, fxeVar9, fxeVar10, fxeVar11, fxeVar12, fxeVar13, fxeVar14, fxeVar15, fxeVar16, fxeVar17, fxeVar18, fxeVar19, fxeVar20, fxeVar21, fxeVar22, fxeVar23, fxeVar24, fxeVar25, fxeVar26, fxeVar27, fxeVar28, fxeVar29, fxeVar30, fxeVar31, fxeVar32, fxeVar33, fxeVar34, fxeVar35, fxeVar36, fxeVar37, fxeVar38, fxeVar39, fxeVar40, fxeVar41, fxeVar42, fxeVar43, fxeVar44, fxeVar45, fxeVar46, fxeVar47, fxeVar48, fxeVar49, new fxe("GROUP_LIST", 49, 49, 2, w0fVar7), new fxe("MAP", 50, 50, 4, w0f.VOID)};
        fxe[] values = values();
        d = new fxe[values.length];
        for (fxe fxeVar50 : values) {
            d[fxeVar50.a] = fxeVar50;
        }
    }

    public fxe(String str, int i, int i2, int i3, w0f w0fVar) {
        this.a = i2;
        int i4 = pxe.a[op8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = w0fVar.a;
            }
        } else {
            Class cls2 = w0fVar.a;
        }
        if (i3 == 1) {
            int i5 = pxe.b[w0fVar.ordinal()];
        }
    }

    public static fxe[] values() {
        return (fxe[]) e.clone();
    }
}
