package defpackage;
public final class lj4 {
    public static final lj4 b;
    public static final lj4 c;
    public static final lj4[] d;
    public static final lj4[] e;
    public final byte a;
    lj4 EF0;

    static {
        g86 g86Var = g86.DOUBLE;
        lj4 lj4Var = new lj4("DOUBLE", 0, 0, 1, g86Var);
        g86 g86Var2 = g86.FLOAT;
        lj4 lj4Var2 = new lj4("FLOAT", 1, 1, 1, g86Var2);
        g86 g86Var3 = g86.LONG;
        lj4 lj4Var3 = new lj4("INT64", 2, 2, 1, g86Var3);
        lj4 lj4Var4 = new lj4("UINT64", 3, 3, 1, g86Var3);
        g86 g86Var4 = g86.INT;
        lj4 lj4Var5 = new lj4("INT32", 4, 4, 1, g86Var4);
        lj4 lj4Var6 = new lj4("FIXED64", 5, 5, 1, g86Var3);
        lj4 lj4Var7 = new lj4("FIXED32", 6, 6, 1, g86Var4);
        g86 g86Var5 = g86.BOOLEAN;
        lj4 lj4Var8 = new lj4("BOOL", 7, 7, 1, g86Var5);
        g86 g86Var6 = g86.STRING;
        lj4 lj4Var9 = new lj4("STRING", 8, 8, 1, g86Var6);
        g86 g86Var7 = g86.MESSAGE;
        lj4 lj4Var10 = new lj4("MESSAGE", 9, 9, 1, g86Var7);
        g86 g86Var8 = g86.BYTE_STRING;
        lj4 lj4Var11 = new lj4("BYTES", 10, 10, 1, g86Var8);
        lj4 lj4Var12 = new lj4("UINT32", 11, 11, 1, g86Var4);
        g86 g86Var9 = g86.ENUM;
        lj4 lj4Var13 = new lj4("ENUM", 12, 12, 1, g86Var9);
        lj4 lj4Var14 = new lj4("SFIXED32", 13, 13, 1, g86Var4);
        lj4 lj4Var15 = new lj4("SFIXED64", 14, 14, 1, g86Var3);
        lj4 lj4Var16 = new lj4("SINT32", 15, 15, 1, g86Var4);
        lj4 lj4Var17 = new lj4("SINT64", 16, 16, 1, g86Var3);
        lj4 lj4Var18 = new lj4("GROUP", 17, 17, 1, g86Var7);
        lj4 lj4Var19 = new lj4("DOUBLE_LIST", 18, 18, 2, g86Var);
        lj4 lj4Var20 = new lj4("FLOAT_LIST", 19, 19, 2, g86Var2);
        lj4 lj4Var21 = new lj4("INT64_LIST", 20, 20, 2, g86Var3);
        lj4 lj4Var22 = new lj4("UINT64_LIST", 21, 21, 2, g86Var3);
        lj4 lj4Var23 = new lj4("INT32_LIST", 22, 22, 2, g86Var4);
        lj4 lj4Var24 = new lj4("FIXED64_LIST", 23, 23, 2, g86Var3);
        lj4 lj4Var25 = new lj4("FIXED32_LIST", 24, 24, 2, g86Var4);
        lj4 lj4Var26 = new lj4("BOOL_LIST", 25, 25, 2, g86Var5);
        lj4 lj4Var27 = new lj4("STRING_LIST", 26, 26, 2, g86Var6);
        lj4 lj4Var28 = new lj4("MESSAGE_LIST", 27, 27, 2, g86Var7);
        lj4 lj4Var29 = new lj4("BYTES_LIST", 28, 28, 2, g86Var8);
        lj4 lj4Var30 = new lj4("UINT32_LIST", 29, 29, 2, g86Var4);
        lj4 lj4Var31 = new lj4("ENUM_LIST", 30, 30, 2, g86Var9);
        lj4 lj4Var32 = new lj4("SFIXED32_LIST", 31, 31, 2, g86Var4);
        lj4 lj4Var33 = new lj4("SFIXED64_LIST", 32, 32, 2, g86Var3);
        lj4 lj4Var34 = new lj4("SINT32_LIST", 33, 33, 2, g86Var4);
        lj4 lj4Var35 = new lj4("SINT64_LIST", 34, 34, 2, g86Var3);
        lj4 lj4Var36 = new lj4("DOUBLE_LIST_PACKED", 35, 35, 3, g86Var);
        b = lj4Var36;
        lj4 lj4Var37 = new lj4("FLOAT_LIST_PACKED", 36, 36, 3, g86Var2);
        lj4 lj4Var38 = new lj4("INT64_LIST_PACKED", 37, 37, 3, g86Var3);
        lj4 lj4Var39 = new lj4("UINT64_LIST_PACKED", 38, 38, 3, g86Var3);
        lj4 lj4Var40 = new lj4("INT32_LIST_PACKED", 39, 39, 3, g86Var4);
        lj4 lj4Var41 = new lj4("FIXED64_LIST_PACKED", 40, 40, 3, g86Var3);
        lj4 lj4Var42 = new lj4("FIXED32_LIST_PACKED", 41, 41, 3, g86Var4);
        lj4 lj4Var43 = new lj4("BOOL_LIST_PACKED", 42, 42, 3, g86Var5);
        lj4 lj4Var44 = new lj4("UINT32_LIST_PACKED", 43, 43, 3, g86Var4);
        lj4 lj4Var45 = new lj4("ENUM_LIST_PACKED", 44, 44, 3, g86Var9);
        lj4 lj4Var46 = new lj4("SFIXED32_LIST_PACKED", 45, 45, 3, g86Var4);
        lj4 lj4Var47 = new lj4("SFIXED64_LIST_PACKED", 46, 46, 3, g86Var3);
        lj4 lj4Var48 = new lj4("SINT32_LIST_PACKED", 47, 47, 3, g86Var4);
        lj4 lj4Var49 = new lj4("SINT64_LIST_PACKED", 48, 48, 3, g86Var3);
        c = lj4Var49;
        e = new lj4[]{lj4Var, lj4Var2, lj4Var3, lj4Var4, lj4Var5, lj4Var6, lj4Var7, lj4Var8, lj4Var9, lj4Var10, lj4Var11, lj4Var12, lj4Var13, lj4Var14, lj4Var15, lj4Var16, lj4Var17, lj4Var18, lj4Var19, lj4Var20, lj4Var21, lj4Var22, lj4Var23, lj4Var24, lj4Var25, lj4Var26, lj4Var27, lj4Var28, lj4Var29, lj4Var30, lj4Var31, lj4Var32, lj4Var33, lj4Var34, lj4Var35, lj4Var36, lj4Var37, lj4Var38, lj4Var39, lj4Var40, lj4Var41, lj4Var42, lj4Var43, lj4Var44, lj4Var45, lj4Var46, lj4Var47, lj4Var48, lj4Var49, new lj4("GROUP_LIST", 49, 49, 2, g86Var7), new lj4("MAP", 50, 50, 4, g86.VOID)};
        lj4[] values = values();
        d = new lj4[values.length];
        for (lj4 lj4Var50 : values) {
            d[lj4Var50.a] = lj4Var50;
        }
    }

    public lj4(String str, int i, int i2, int i3, g86 g86Var) {
        this.a = i2;
        int F = j19.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = g86Var.a;
            }
        } else {
            Class cls2 = g86Var.a;
        }
        if (i3 == 1) {
            g86Var.ordinal();
        }
    }

    public static lj4 valueOf(String str) {
        return (lj4) Enum.valueOf(lj4.class, str);
    }

    public static lj4[] values() {
        return (lj4[]) e.clone();
    }
}
