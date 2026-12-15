package defpackage;
public final class te4 {
    public static final te4 b;
    public static final te4 c;
    public static final te4[] d;
    public static final te4[] e;
    public final byte a;
    te4 EF0;

    static {
        q16 q16Var = q16.DOUBLE;
        te4 te4Var = new te4("DOUBLE", 0, 0, 1, q16Var);
        q16 q16Var2 = q16.FLOAT;
        te4 te4Var2 = new te4("FLOAT", 1, 1, 1, q16Var2);
        q16 q16Var3 = q16.LONG;
        te4 te4Var3 = new te4("INT64", 2, 2, 1, q16Var3);
        te4 te4Var4 = new te4("UINT64", 3, 3, 1, q16Var3);
        q16 q16Var4 = q16.INT;
        te4 te4Var5 = new te4("INT32", 4, 4, 1, q16Var4);
        te4 te4Var6 = new te4("FIXED64", 5, 5, 1, q16Var3);
        te4 te4Var7 = new te4("FIXED32", 6, 6, 1, q16Var4);
        q16 q16Var5 = q16.BOOLEAN;
        te4 te4Var8 = new te4("BOOL", 7, 7, 1, q16Var5);
        q16 q16Var6 = q16.STRING;
        te4 te4Var9 = new te4("STRING", 8, 8, 1, q16Var6);
        q16 q16Var7 = q16.MESSAGE;
        te4 te4Var10 = new te4("MESSAGE", 9, 9, 1, q16Var7);
        q16 q16Var8 = q16.BYTE_STRING;
        te4 te4Var11 = new te4("BYTES", 10, 10, 1, q16Var8);
        te4 te4Var12 = new te4("UINT32", 11, 11, 1, q16Var4);
        q16 q16Var9 = q16.ENUM;
        te4 te4Var13 = new te4("ENUM", 12, 12, 1, q16Var9);
        te4 te4Var14 = new te4("SFIXED32", 13, 13, 1, q16Var4);
        te4 te4Var15 = new te4("SFIXED64", 14, 14, 1, q16Var3);
        te4 te4Var16 = new te4("SINT32", 15, 15, 1, q16Var4);
        te4 te4Var17 = new te4("SINT64", 16, 16, 1, q16Var3);
        te4 te4Var18 = new te4("GROUP", 17, 17, 1, q16Var7);
        te4 te4Var19 = new te4("DOUBLE_LIST", 18, 18, 2, q16Var);
        te4 te4Var20 = new te4("FLOAT_LIST", 19, 19, 2, q16Var2);
        te4 te4Var21 = new te4("INT64_LIST", 20, 20, 2, q16Var3);
        te4 te4Var22 = new te4("UINT64_LIST", 21, 21, 2, q16Var3);
        te4 te4Var23 = new te4("INT32_LIST", 22, 22, 2, q16Var4);
        te4 te4Var24 = new te4("FIXED64_LIST", 23, 23, 2, q16Var3);
        te4 te4Var25 = new te4("FIXED32_LIST", 24, 24, 2, q16Var4);
        te4 te4Var26 = new te4("BOOL_LIST", 25, 25, 2, q16Var5);
        te4 te4Var27 = new te4("STRING_LIST", 26, 26, 2, q16Var6);
        te4 te4Var28 = new te4("MESSAGE_LIST", 27, 27, 2, q16Var7);
        te4 te4Var29 = new te4("BYTES_LIST", 28, 28, 2, q16Var8);
        te4 te4Var30 = new te4("UINT32_LIST", 29, 29, 2, q16Var4);
        te4 te4Var31 = new te4("ENUM_LIST", 30, 30, 2, q16Var9);
        te4 te4Var32 = new te4("SFIXED32_LIST", 31, 31, 2, q16Var4);
        te4 te4Var33 = new te4("SFIXED64_LIST", 32, 32, 2, q16Var3);
        te4 te4Var34 = new te4("SINT32_LIST", 33, 33, 2, q16Var4);
        te4 te4Var35 = new te4("SINT64_LIST", 34, 34, 2, q16Var3);
        te4 te4Var36 = new te4("DOUBLE_LIST_PACKED", 35, 35, 3, q16Var);
        b = te4Var36;
        te4 te4Var37 = new te4("FLOAT_LIST_PACKED", 36, 36, 3, q16Var2);
        te4 te4Var38 = new te4("INT64_LIST_PACKED", 37, 37, 3, q16Var3);
        te4 te4Var39 = new te4("UINT64_LIST_PACKED", 38, 38, 3, q16Var3);
        te4 te4Var40 = new te4("INT32_LIST_PACKED", 39, 39, 3, q16Var4);
        te4 te4Var41 = new te4("FIXED64_LIST_PACKED", 40, 40, 3, q16Var3);
        te4 te4Var42 = new te4("FIXED32_LIST_PACKED", 41, 41, 3, q16Var4);
        te4 te4Var43 = new te4("BOOL_LIST_PACKED", 42, 42, 3, q16Var5);
        te4 te4Var44 = new te4("UINT32_LIST_PACKED", 43, 43, 3, q16Var4);
        te4 te4Var45 = new te4("ENUM_LIST_PACKED", 44, 44, 3, q16Var9);
        te4 te4Var46 = new te4("SFIXED32_LIST_PACKED", 45, 45, 3, q16Var4);
        te4 te4Var47 = new te4("SFIXED64_LIST_PACKED", 46, 46, 3, q16Var3);
        te4 te4Var48 = new te4("SINT32_LIST_PACKED", 47, 47, 3, q16Var4);
        te4 te4Var49 = new te4("SINT64_LIST_PACKED", 48, 48, 3, q16Var3);
        c = te4Var49;
        e = new te4[]{te4Var, te4Var2, te4Var3, te4Var4, te4Var5, te4Var6, te4Var7, te4Var8, te4Var9, te4Var10, te4Var11, te4Var12, te4Var13, te4Var14, te4Var15, te4Var16, te4Var17, te4Var18, te4Var19, te4Var20, te4Var21, te4Var22, te4Var23, te4Var24, te4Var25, te4Var26, te4Var27, te4Var28, te4Var29, te4Var30, te4Var31, te4Var32, te4Var33, te4Var34, te4Var35, te4Var36, te4Var37, te4Var38, te4Var39, te4Var40, te4Var41, te4Var42, te4Var43, te4Var44, te4Var45, te4Var46, te4Var47, te4Var48, te4Var49, new te4("GROUP_LIST", 49, 49, 2, q16Var7), new te4("MAP", 50, 50, 4, q16.VOID)};
        te4[] values = values();
        d = new te4[values.length];
        for (te4 te4Var50 : values) {
            d[te4Var50.a] = te4Var50;
        }
    }

    public te4(String str, int i, int i2, int i3, q16 q16Var) {
        this.a = i2;
        int F = ct8.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = q16Var.a;
            }
        } else {
            Class cls2 = q16Var.a;
        }
        if (i3 == 1) {
            q16Var.ordinal();
        }
    }

    public static te4 valueOf(String str) {
        return (te4) Enum.valueOf(te4.class, str);
    }

    public static te4[] values() {
        return (te4[]) e.clone();
    }
}
