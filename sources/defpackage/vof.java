package defpackage;
public final class vof {
    public static final vof b;
    public static final vof c;
    public static final vof[] d;
    public static final vof[] e;
    public final byte a;
    vof EF0;

    static {
        qpf qpfVar = qpf.DOUBLE;
        vof vofVar = new vof("DOUBLE", 0, 0, 1, qpfVar);
        qpf qpfVar2 = qpf.FLOAT;
        vof vofVar2 = new vof("FLOAT", 1, 1, 1, qpfVar2);
        qpf qpfVar3 = qpf.LONG;
        vof vofVar3 = new vof("INT64", 2, 2, 1, qpfVar3);
        vof vofVar4 = new vof("UINT64", 3, 3, 1, qpfVar3);
        qpf qpfVar4 = qpf.INT;
        vof vofVar5 = new vof("INT32", 4, 4, 1, qpfVar4);
        vof vofVar6 = new vof("FIXED64", 5, 5, 1, qpfVar3);
        vof vofVar7 = new vof("FIXED32", 6, 6, 1, qpfVar4);
        qpf qpfVar5 = qpf.BOOLEAN;
        vof vofVar8 = new vof("BOOL", 7, 7, 1, qpfVar5);
        qpf qpfVar6 = qpf.STRING;
        vof vofVar9 = new vof("STRING", 8, 8, 1, qpfVar6);
        qpf qpfVar7 = qpf.MESSAGE;
        vof vofVar10 = new vof("MESSAGE", 9, 9, 1, qpfVar7);
        qpf qpfVar8 = qpf.BYTE_STRING;
        vof vofVar11 = new vof("BYTES", 10, 10, 1, qpfVar8);
        vof vofVar12 = new vof("UINT32", 11, 11, 1, qpfVar4);
        qpf qpfVar9 = qpf.ENUM;
        vof vofVar13 = new vof("ENUM", 12, 12, 1, qpfVar9);
        vof vofVar14 = new vof("SFIXED32", 13, 13, 1, qpfVar4);
        vof vofVar15 = new vof("SFIXED64", 14, 14, 1, qpfVar3);
        vof vofVar16 = new vof("SINT32", 15, 15, 1, qpfVar4);
        vof vofVar17 = new vof("SINT64", 16, 16, 1, qpfVar3);
        vof vofVar18 = new vof("GROUP", 17, 17, 1, qpfVar7);
        vof vofVar19 = new vof("DOUBLE_LIST", 18, 18, 2, qpfVar);
        vof vofVar20 = new vof("FLOAT_LIST", 19, 19, 2, qpfVar2);
        vof vofVar21 = new vof("INT64_LIST", 20, 20, 2, qpfVar3);
        vof vofVar22 = new vof("UINT64_LIST", 21, 21, 2, qpfVar3);
        vof vofVar23 = new vof("INT32_LIST", 22, 22, 2, qpfVar4);
        vof vofVar24 = new vof("FIXED64_LIST", 23, 23, 2, qpfVar3);
        vof vofVar25 = new vof("FIXED32_LIST", 24, 24, 2, qpfVar4);
        vof vofVar26 = new vof("BOOL_LIST", 25, 25, 2, qpfVar5);
        vof vofVar27 = new vof("STRING_LIST", 26, 26, 2, qpfVar6);
        vof vofVar28 = new vof("MESSAGE_LIST", 27, 27, 2, qpfVar7);
        vof vofVar29 = new vof("BYTES_LIST", 28, 28, 2, qpfVar8);
        vof vofVar30 = new vof("UINT32_LIST", 29, 29, 2, qpfVar4);
        vof vofVar31 = new vof("ENUM_LIST", 30, 30, 2, qpfVar9);
        vof vofVar32 = new vof("SFIXED32_LIST", 31, 31, 2, qpfVar4);
        vof vofVar33 = new vof("SFIXED64_LIST", 32, 32, 2, qpfVar3);
        vof vofVar34 = new vof("SINT32_LIST", 33, 33, 2, qpfVar4);
        vof vofVar35 = new vof("SINT64_LIST", 34, 34, 2, qpfVar3);
        vof vofVar36 = new vof("DOUBLE_LIST_PACKED", 35, 35, 3, qpfVar);
        b = vofVar36;
        vof vofVar37 = new vof("FLOAT_LIST_PACKED", 36, 36, 3, qpfVar2);
        vof vofVar38 = new vof("INT64_LIST_PACKED", 37, 37, 3, qpfVar3);
        vof vofVar39 = new vof("UINT64_LIST_PACKED", 38, 38, 3, qpfVar3);
        vof vofVar40 = new vof("INT32_LIST_PACKED", 39, 39, 3, qpfVar4);
        vof vofVar41 = new vof("FIXED64_LIST_PACKED", 40, 40, 3, qpfVar3);
        vof vofVar42 = new vof("FIXED32_LIST_PACKED", 41, 41, 3, qpfVar4);
        vof vofVar43 = new vof("BOOL_LIST_PACKED", 42, 42, 3, qpfVar5);
        vof vofVar44 = new vof("UINT32_LIST_PACKED", 43, 43, 3, qpfVar4);
        vof vofVar45 = new vof("ENUM_LIST_PACKED", 44, 44, 3, qpfVar9);
        vof vofVar46 = new vof("SFIXED32_LIST_PACKED", 45, 45, 3, qpfVar4);
        vof vofVar47 = new vof("SFIXED64_LIST_PACKED", 46, 46, 3, qpfVar3);
        vof vofVar48 = new vof("SINT32_LIST_PACKED", 47, 47, 3, qpfVar4);
        vof vofVar49 = new vof("SINT64_LIST_PACKED", 48, 48, 3, qpfVar3);
        c = vofVar49;
        e = new vof[]{vofVar, vofVar2, vofVar3, vofVar4, vofVar5, vofVar6, vofVar7, vofVar8, vofVar9, vofVar10, vofVar11, vofVar12, vofVar13, vofVar14, vofVar15, vofVar16, vofVar17, vofVar18, vofVar19, vofVar20, vofVar21, vofVar22, vofVar23, vofVar24, vofVar25, vofVar26, vofVar27, vofVar28, vofVar29, vofVar30, vofVar31, vofVar32, vofVar33, vofVar34, vofVar35, vofVar36, vofVar37, vofVar38, vofVar39, vofVar40, vofVar41, vofVar42, vofVar43, vofVar44, vofVar45, vofVar46, vofVar47, vofVar48, vofVar49, new vof("GROUP_LIST", 49, 49, 2, qpfVar7), new vof("MAP", 50, 50, 4, qpf.VOID)};
        vof[] values = values();
        d = new vof[values.length];
        for (vof vofVar50 : values) {
            d[vofVar50.a] = vofVar50;
        }
    }

    public vof(String str, int i, int i2, int i3, qpf qpfVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = qpfVar.a;
            }
        } else {
            Class cls2 = qpfVar.a;
        }
        if (i3 == 1) {
            qpf qpfVar2 = qpf.VOID;
            qpfVar.ordinal();
        }
    }

    public static vof[] values() {
        return (vof[]) e.clone();
    }
}
