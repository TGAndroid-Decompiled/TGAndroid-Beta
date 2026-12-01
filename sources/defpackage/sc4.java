package defpackage;
public final class sc4 {
    public static final sc4 b;
    public static final sc4 c;
    public static final sc4[] d;
    public static final sc4[] e;
    public final byte a;
    sc4 EF0;

    static {
        gy5 gy5Var = gy5.DOUBLE;
        sc4 sc4Var = new sc4("DOUBLE", 0, 0, 1, gy5Var);
        gy5 gy5Var2 = gy5.FLOAT;
        sc4 sc4Var2 = new sc4("FLOAT", 1, 1, 1, gy5Var2);
        gy5 gy5Var3 = gy5.LONG;
        sc4 sc4Var3 = new sc4("INT64", 2, 2, 1, gy5Var3);
        sc4 sc4Var4 = new sc4("UINT64", 3, 3, 1, gy5Var3);
        gy5 gy5Var4 = gy5.INT;
        sc4 sc4Var5 = new sc4("INT32", 4, 4, 1, gy5Var4);
        sc4 sc4Var6 = new sc4("FIXED64", 5, 5, 1, gy5Var3);
        sc4 sc4Var7 = new sc4("FIXED32", 6, 6, 1, gy5Var4);
        gy5 gy5Var5 = gy5.BOOLEAN;
        sc4 sc4Var8 = new sc4("BOOL", 7, 7, 1, gy5Var5);
        gy5 gy5Var6 = gy5.STRING;
        sc4 sc4Var9 = new sc4("STRING", 8, 8, 1, gy5Var6);
        gy5 gy5Var7 = gy5.MESSAGE;
        sc4 sc4Var10 = new sc4("MESSAGE", 9, 9, 1, gy5Var7);
        gy5 gy5Var8 = gy5.BYTE_STRING;
        sc4 sc4Var11 = new sc4("BYTES", 10, 10, 1, gy5Var8);
        sc4 sc4Var12 = new sc4("UINT32", 11, 11, 1, gy5Var4);
        gy5 gy5Var9 = gy5.ENUM;
        sc4 sc4Var13 = new sc4("ENUM", 12, 12, 1, gy5Var9);
        sc4 sc4Var14 = new sc4("SFIXED32", 13, 13, 1, gy5Var4);
        sc4 sc4Var15 = new sc4("SFIXED64", 14, 14, 1, gy5Var3);
        sc4 sc4Var16 = new sc4("SINT32", 15, 15, 1, gy5Var4);
        sc4 sc4Var17 = new sc4("SINT64", 16, 16, 1, gy5Var3);
        sc4 sc4Var18 = new sc4("GROUP", 17, 17, 1, gy5Var7);
        sc4 sc4Var19 = new sc4("DOUBLE_LIST", 18, 18, 2, gy5Var);
        sc4 sc4Var20 = new sc4("FLOAT_LIST", 19, 19, 2, gy5Var2);
        sc4 sc4Var21 = new sc4("INT64_LIST", 20, 20, 2, gy5Var3);
        sc4 sc4Var22 = new sc4("UINT64_LIST", 21, 21, 2, gy5Var3);
        sc4 sc4Var23 = new sc4("INT32_LIST", 22, 22, 2, gy5Var4);
        sc4 sc4Var24 = new sc4("FIXED64_LIST", 23, 23, 2, gy5Var3);
        sc4 sc4Var25 = new sc4("FIXED32_LIST", 24, 24, 2, gy5Var4);
        sc4 sc4Var26 = new sc4("BOOL_LIST", 25, 25, 2, gy5Var5);
        sc4 sc4Var27 = new sc4("STRING_LIST", 26, 26, 2, gy5Var6);
        sc4 sc4Var28 = new sc4("MESSAGE_LIST", 27, 27, 2, gy5Var7);
        sc4 sc4Var29 = new sc4("BYTES_LIST", 28, 28, 2, gy5Var8);
        sc4 sc4Var30 = new sc4("UINT32_LIST", 29, 29, 2, gy5Var4);
        sc4 sc4Var31 = new sc4("ENUM_LIST", 30, 30, 2, gy5Var9);
        sc4 sc4Var32 = new sc4("SFIXED32_LIST", 31, 31, 2, gy5Var4);
        sc4 sc4Var33 = new sc4("SFIXED64_LIST", 32, 32, 2, gy5Var3);
        sc4 sc4Var34 = new sc4("SINT32_LIST", 33, 33, 2, gy5Var4);
        sc4 sc4Var35 = new sc4("SINT64_LIST", 34, 34, 2, gy5Var3);
        sc4 sc4Var36 = new sc4("DOUBLE_LIST_PACKED", 35, 35, 3, gy5Var);
        b = sc4Var36;
        sc4 sc4Var37 = new sc4("FLOAT_LIST_PACKED", 36, 36, 3, gy5Var2);
        sc4 sc4Var38 = new sc4("INT64_LIST_PACKED", 37, 37, 3, gy5Var3);
        sc4 sc4Var39 = new sc4("UINT64_LIST_PACKED", 38, 38, 3, gy5Var3);
        sc4 sc4Var40 = new sc4("INT32_LIST_PACKED", 39, 39, 3, gy5Var4);
        sc4 sc4Var41 = new sc4("FIXED64_LIST_PACKED", 40, 40, 3, gy5Var3);
        sc4 sc4Var42 = new sc4("FIXED32_LIST_PACKED", 41, 41, 3, gy5Var4);
        sc4 sc4Var43 = new sc4("BOOL_LIST_PACKED", 42, 42, 3, gy5Var5);
        sc4 sc4Var44 = new sc4("UINT32_LIST_PACKED", 43, 43, 3, gy5Var4);
        sc4 sc4Var45 = new sc4("ENUM_LIST_PACKED", 44, 44, 3, gy5Var9);
        sc4 sc4Var46 = new sc4("SFIXED32_LIST_PACKED", 45, 45, 3, gy5Var4);
        sc4 sc4Var47 = new sc4("SFIXED64_LIST_PACKED", 46, 46, 3, gy5Var3);
        sc4 sc4Var48 = new sc4("SINT32_LIST_PACKED", 47, 47, 3, gy5Var4);
        sc4 sc4Var49 = new sc4("SINT64_LIST_PACKED", 48, 48, 3, gy5Var3);
        c = sc4Var49;
        e = new sc4[]{sc4Var, sc4Var2, sc4Var3, sc4Var4, sc4Var5, sc4Var6, sc4Var7, sc4Var8, sc4Var9, sc4Var10, sc4Var11, sc4Var12, sc4Var13, sc4Var14, sc4Var15, sc4Var16, sc4Var17, sc4Var18, sc4Var19, sc4Var20, sc4Var21, sc4Var22, sc4Var23, sc4Var24, sc4Var25, sc4Var26, sc4Var27, sc4Var28, sc4Var29, sc4Var30, sc4Var31, sc4Var32, sc4Var33, sc4Var34, sc4Var35, sc4Var36, sc4Var37, sc4Var38, sc4Var39, sc4Var40, sc4Var41, sc4Var42, sc4Var43, sc4Var44, sc4Var45, sc4Var46, sc4Var47, sc4Var48, sc4Var49, new sc4("GROUP_LIST", 49, 49, 2, gy5Var7), new sc4("MAP", 50, 50, 4, gy5.VOID)};
        sc4[] values = values();
        d = new sc4[values.length];
        for (sc4 sc4Var50 : values) {
            d[sc4Var50.a] = sc4Var50;
        }
    }

    public sc4(String str, int i, int i2, int i3, gy5 gy5Var) {
        this.a = i2;
        int F = yo8.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = gy5Var.a;
            }
        } else {
            Class cls2 = gy5Var.a;
        }
        if (i3 == 1) {
            gy5Var.ordinal();
        }
    }

    public static sc4 valueOf(String str) {
        return (sc4) Enum.valueOf(sc4.class, str);
    }

    public static sc4[] values() {
        return (sc4[]) e.clone();
    }
}
