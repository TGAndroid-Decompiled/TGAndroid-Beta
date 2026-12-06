package defpackage;
public final class ae4 {
    public static final ae4 b;
    public static final ae4 c;
    public static final ae4[] d;
    public static final ae4[] e;
    public final byte a;
    ae4 EF0;

    static {
        qz5 qz5Var = qz5.DOUBLE;
        ae4 ae4Var = new ae4("DOUBLE", 0, 0, 1, qz5Var);
        qz5 qz5Var2 = qz5.FLOAT;
        ae4 ae4Var2 = new ae4("FLOAT", 1, 1, 1, qz5Var2);
        qz5 qz5Var3 = qz5.LONG;
        ae4 ae4Var3 = new ae4("INT64", 2, 2, 1, qz5Var3);
        ae4 ae4Var4 = new ae4("UINT64", 3, 3, 1, qz5Var3);
        qz5 qz5Var4 = qz5.INT;
        ae4 ae4Var5 = new ae4("INT32", 4, 4, 1, qz5Var4);
        ae4 ae4Var6 = new ae4("FIXED64", 5, 5, 1, qz5Var3);
        ae4 ae4Var7 = new ae4("FIXED32", 6, 6, 1, qz5Var4);
        qz5 qz5Var5 = qz5.BOOLEAN;
        ae4 ae4Var8 = new ae4("BOOL", 7, 7, 1, qz5Var5);
        qz5 qz5Var6 = qz5.STRING;
        ae4 ae4Var9 = new ae4("STRING", 8, 8, 1, qz5Var6);
        qz5 qz5Var7 = qz5.MESSAGE;
        ae4 ae4Var10 = new ae4("MESSAGE", 9, 9, 1, qz5Var7);
        qz5 qz5Var8 = qz5.BYTE_STRING;
        ae4 ae4Var11 = new ae4("BYTES", 10, 10, 1, qz5Var8);
        ae4 ae4Var12 = new ae4("UINT32", 11, 11, 1, qz5Var4);
        qz5 qz5Var9 = qz5.ENUM;
        ae4 ae4Var13 = new ae4("ENUM", 12, 12, 1, qz5Var9);
        ae4 ae4Var14 = new ae4("SFIXED32", 13, 13, 1, qz5Var4);
        ae4 ae4Var15 = new ae4("SFIXED64", 14, 14, 1, qz5Var3);
        ae4 ae4Var16 = new ae4("SINT32", 15, 15, 1, qz5Var4);
        ae4 ae4Var17 = new ae4("SINT64", 16, 16, 1, qz5Var3);
        ae4 ae4Var18 = new ae4("GROUP", 17, 17, 1, qz5Var7);
        ae4 ae4Var19 = new ae4("DOUBLE_LIST", 18, 18, 2, qz5Var);
        ae4 ae4Var20 = new ae4("FLOAT_LIST", 19, 19, 2, qz5Var2);
        ae4 ae4Var21 = new ae4("INT64_LIST", 20, 20, 2, qz5Var3);
        ae4 ae4Var22 = new ae4("UINT64_LIST", 21, 21, 2, qz5Var3);
        ae4 ae4Var23 = new ae4("INT32_LIST", 22, 22, 2, qz5Var4);
        ae4 ae4Var24 = new ae4("FIXED64_LIST", 23, 23, 2, qz5Var3);
        ae4 ae4Var25 = new ae4("FIXED32_LIST", 24, 24, 2, qz5Var4);
        ae4 ae4Var26 = new ae4("BOOL_LIST", 25, 25, 2, qz5Var5);
        ae4 ae4Var27 = new ae4("STRING_LIST", 26, 26, 2, qz5Var6);
        ae4 ae4Var28 = new ae4("MESSAGE_LIST", 27, 27, 2, qz5Var7);
        ae4 ae4Var29 = new ae4("BYTES_LIST", 28, 28, 2, qz5Var8);
        ae4 ae4Var30 = new ae4("UINT32_LIST", 29, 29, 2, qz5Var4);
        ae4 ae4Var31 = new ae4("ENUM_LIST", 30, 30, 2, qz5Var9);
        ae4 ae4Var32 = new ae4("SFIXED32_LIST", 31, 31, 2, qz5Var4);
        ae4 ae4Var33 = new ae4("SFIXED64_LIST", 32, 32, 2, qz5Var3);
        ae4 ae4Var34 = new ae4("SINT32_LIST", 33, 33, 2, qz5Var4);
        ae4 ae4Var35 = new ae4("SINT64_LIST", 34, 34, 2, qz5Var3);
        ae4 ae4Var36 = new ae4("DOUBLE_LIST_PACKED", 35, 35, 3, qz5Var);
        b = ae4Var36;
        ae4 ae4Var37 = new ae4("FLOAT_LIST_PACKED", 36, 36, 3, qz5Var2);
        ae4 ae4Var38 = new ae4("INT64_LIST_PACKED", 37, 37, 3, qz5Var3);
        ae4 ae4Var39 = new ae4("UINT64_LIST_PACKED", 38, 38, 3, qz5Var3);
        ae4 ae4Var40 = new ae4("INT32_LIST_PACKED", 39, 39, 3, qz5Var4);
        ae4 ae4Var41 = new ae4("FIXED64_LIST_PACKED", 40, 40, 3, qz5Var3);
        ae4 ae4Var42 = new ae4("FIXED32_LIST_PACKED", 41, 41, 3, qz5Var4);
        ae4 ae4Var43 = new ae4("BOOL_LIST_PACKED", 42, 42, 3, qz5Var5);
        ae4 ae4Var44 = new ae4("UINT32_LIST_PACKED", 43, 43, 3, qz5Var4);
        ae4 ae4Var45 = new ae4("ENUM_LIST_PACKED", 44, 44, 3, qz5Var9);
        ae4 ae4Var46 = new ae4("SFIXED32_LIST_PACKED", 45, 45, 3, qz5Var4);
        ae4 ae4Var47 = new ae4("SFIXED64_LIST_PACKED", 46, 46, 3, qz5Var3);
        ae4 ae4Var48 = new ae4("SINT32_LIST_PACKED", 47, 47, 3, qz5Var4);
        ae4 ae4Var49 = new ae4("SINT64_LIST_PACKED", 48, 48, 3, qz5Var3);
        c = ae4Var49;
        e = new ae4[]{ae4Var, ae4Var2, ae4Var3, ae4Var4, ae4Var5, ae4Var6, ae4Var7, ae4Var8, ae4Var9, ae4Var10, ae4Var11, ae4Var12, ae4Var13, ae4Var14, ae4Var15, ae4Var16, ae4Var17, ae4Var18, ae4Var19, ae4Var20, ae4Var21, ae4Var22, ae4Var23, ae4Var24, ae4Var25, ae4Var26, ae4Var27, ae4Var28, ae4Var29, ae4Var30, ae4Var31, ae4Var32, ae4Var33, ae4Var34, ae4Var35, ae4Var36, ae4Var37, ae4Var38, ae4Var39, ae4Var40, ae4Var41, ae4Var42, ae4Var43, ae4Var44, ae4Var45, ae4Var46, ae4Var47, ae4Var48, ae4Var49, new ae4("GROUP_LIST", 49, 49, 2, qz5Var7), new ae4("MAP", 50, 50, 4, qz5.VOID)};
        ae4[] values = values();
        d = new ae4[values.length];
        for (ae4 ae4Var50 : values) {
            d[ae4Var50.a] = ae4Var50;
        }
    }

    public ae4(String str, int i, int i2, int i3, qz5 qz5Var) {
        this.a = i2;
        int F = er8.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = qz5Var.a;
            }
        } else {
            Class cls2 = qz5Var.a;
        }
        if (i3 == 1) {
            qz5Var.ordinal();
        }
    }

    public static ae4 valueOf(String str) {
        return (ae4) Enum.valueOf(ae4.class, str);
    }

    public static ae4[] values() {
        return (ae4[]) e.clone();
    }
}
