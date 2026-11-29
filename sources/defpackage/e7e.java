package defpackage;
public final class e7e {
    public static final e7e b;
    public static final e7e c;
    public static final e7e[] d;
    public static final e7e[] e;
    public final byte a;
    e7e EF0;

    static {
        ace aceVar = ace.DOUBLE;
        e7e e7eVar = new e7e("DOUBLE", 0, 0, 1, aceVar);
        ace aceVar2 = ace.FLOAT;
        e7e e7eVar2 = new e7e("FLOAT", 1, 1, 1, aceVar2);
        ace aceVar3 = ace.LONG;
        e7e e7eVar3 = new e7e("INT64", 2, 2, 1, aceVar3);
        e7e e7eVar4 = new e7e("UINT64", 3, 3, 1, aceVar3);
        ace aceVar4 = ace.INT;
        e7e e7eVar5 = new e7e("INT32", 4, 4, 1, aceVar4);
        e7e e7eVar6 = new e7e("FIXED64", 5, 5, 1, aceVar3);
        e7e e7eVar7 = new e7e("FIXED32", 6, 6, 1, aceVar4);
        ace aceVar5 = ace.BOOLEAN;
        e7e e7eVar8 = new e7e("BOOL", 7, 7, 1, aceVar5);
        ace aceVar6 = ace.STRING;
        e7e e7eVar9 = new e7e("STRING", 8, 8, 1, aceVar6);
        ace aceVar7 = ace.MESSAGE;
        e7e e7eVar10 = new e7e("MESSAGE", 9, 9, 1, aceVar7);
        ace aceVar8 = ace.BYTE_STRING;
        e7e e7eVar11 = new e7e("BYTES", 10, 10, 1, aceVar8);
        e7e e7eVar12 = new e7e("UINT32", 11, 11, 1, aceVar4);
        ace aceVar9 = ace.ENUM;
        e7e e7eVar13 = new e7e("ENUM", 12, 12, 1, aceVar9);
        e7e e7eVar14 = new e7e("SFIXED32", 13, 13, 1, aceVar4);
        e7e e7eVar15 = new e7e("SFIXED64", 14, 14, 1, aceVar3);
        e7e e7eVar16 = new e7e("SINT32", 15, 15, 1, aceVar4);
        e7e e7eVar17 = new e7e("SINT64", 16, 16, 1, aceVar3);
        e7e e7eVar18 = new e7e("GROUP", 17, 17, 1, aceVar7);
        e7e e7eVar19 = new e7e("DOUBLE_LIST", 18, 18, 2, aceVar);
        e7e e7eVar20 = new e7e("FLOAT_LIST", 19, 19, 2, aceVar2);
        e7e e7eVar21 = new e7e("INT64_LIST", 20, 20, 2, aceVar3);
        e7e e7eVar22 = new e7e("UINT64_LIST", 21, 21, 2, aceVar3);
        e7e e7eVar23 = new e7e("INT32_LIST", 22, 22, 2, aceVar4);
        e7e e7eVar24 = new e7e("FIXED64_LIST", 23, 23, 2, aceVar3);
        e7e e7eVar25 = new e7e("FIXED32_LIST", 24, 24, 2, aceVar4);
        e7e e7eVar26 = new e7e("BOOL_LIST", 25, 25, 2, aceVar5);
        e7e e7eVar27 = new e7e("STRING_LIST", 26, 26, 2, aceVar6);
        e7e e7eVar28 = new e7e("MESSAGE_LIST", 27, 27, 2, aceVar7);
        e7e e7eVar29 = new e7e("BYTES_LIST", 28, 28, 2, aceVar8);
        e7e e7eVar30 = new e7e("UINT32_LIST", 29, 29, 2, aceVar4);
        e7e e7eVar31 = new e7e("ENUM_LIST", 30, 30, 2, aceVar9);
        e7e e7eVar32 = new e7e("SFIXED32_LIST", 31, 31, 2, aceVar4);
        e7e e7eVar33 = new e7e("SFIXED64_LIST", 32, 32, 2, aceVar3);
        e7e e7eVar34 = new e7e("SINT32_LIST", 33, 33, 2, aceVar4);
        e7e e7eVar35 = new e7e("SINT64_LIST", 34, 34, 2, aceVar3);
        e7e e7eVar36 = new e7e("DOUBLE_LIST_PACKED", 35, 35, 3, aceVar);
        b = e7eVar36;
        e7e e7eVar37 = new e7e("FLOAT_LIST_PACKED", 36, 36, 3, aceVar2);
        e7e e7eVar38 = new e7e("INT64_LIST_PACKED", 37, 37, 3, aceVar3);
        e7e e7eVar39 = new e7e("UINT64_LIST_PACKED", 38, 38, 3, aceVar3);
        e7e e7eVar40 = new e7e("INT32_LIST_PACKED", 39, 39, 3, aceVar4);
        e7e e7eVar41 = new e7e("FIXED64_LIST_PACKED", 40, 40, 3, aceVar3);
        e7e e7eVar42 = new e7e("FIXED32_LIST_PACKED", 41, 41, 3, aceVar4);
        e7e e7eVar43 = new e7e("BOOL_LIST_PACKED", 42, 42, 3, aceVar5);
        e7e e7eVar44 = new e7e("UINT32_LIST_PACKED", 43, 43, 3, aceVar4);
        e7e e7eVar45 = new e7e("ENUM_LIST_PACKED", 44, 44, 3, aceVar9);
        e7e e7eVar46 = new e7e("SFIXED32_LIST_PACKED", 45, 45, 3, aceVar4);
        e7e e7eVar47 = new e7e("SFIXED64_LIST_PACKED", 46, 46, 3, aceVar3);
        e7e e7eVar48 = new e7e("SINT32_LIST_PACKED", 47, 47, 3, aceVar4);
        e7e e7eVar49 = new e7e("SINT64_LIST_PACKED", 48, 48, 3, aceVar3);
        c = e7eVar49;
        e = new e7e[]{e7eVar, e7eVar2, e7eVar3, e7eVar4, e7eVar5, e7eVar6, e7eVar7, e7eVar8, e7eVar9, e7eVar10, e7eVar11, e7eVar12, e7eVar13, e7eVar14, e7eVar15, e7eVar16, e7eVar17, e7eVar18, e7eVar19, e7eVar20, e7eVar21, e7eVar22, e7eVar23, e7eVar24, e7eVar25, e7eVar26, e7eVar27, e7eVar28, e7eVar29, e7eVar30, e7eVar31, e7eVar32, e7eVar33, e7eVar34, e7eVar35, e7eVar36, e7eVar37, e7eVar38, e7eVar39, e7eVar40, e7eVar41, e7eVar42, e7eVar43, e7eVar44, e7eVar45, e7eVar46, e7eVar47, e7eVar48, e7eVar49, new e7e("GROUP_LIST", 49, 49, 2, aceVar7), new e7e("MAP", 50, 50, 4, ace.VOID)};
        e7e[] values = values();
        d = new e7e[values.length];
        for (e7e e7eVar50 : values) {
            d[e7eVar50.a] = e7eVar50;
        }
    }

    public e7e(String str, int i, int i2, int i3, ace aceVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = aceVar.a;
            }
        } else {
            Class cls2 = aceVar.a;
        }
        if (i3 == 1) {
            ace aceVar2 = ace.VOID;
            aceVar.ordinal();
        }
    }

    public static e7e[] values() {
        return (e7e[]) e.clone();
    }
}
