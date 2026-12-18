package defpackage;
public final class hi4 {
    public static final hi4 b;
    public static final hi4 c;
    public static final hi4[] d;
    public static final hi4[] e;
    public final byte a;
    hi4 EF0;

    static {
        y66 y66Var = y66.DOUBLE;
        hi4 hi4Var = new hi4("DOUBLE", 0, 0, 1, y66Var);
        y66 y66Var2 = y66.FLOAT;
        hi4 hi4Var2 = new hi4("FLOAT", 1, 1, 1, y66Var2);
        y66 y66Var3 = y66.LONG;
        hi4 hi4Var3 = new hi4("INT64", 2, 2, 1, y66Var3);
        hi4 hi4Var4 = new hi4("UINT64", 3, 3, 1, y66Var3);
        y66 y66Var4 = y66.INT;
        hi4 hi4Var5 = new hi4("INT32", 4, 4, 1, y66Var4);
        hi4 hi4Var6 = new hi4("FIXED64", 5, 5, 1, y66Var3);
        hi4 hi4Var7 = new hi4("FIXED32", 6, 6, 1, y66Var4);
        y66 y66Var5 = y66.BOOLEAN;
        hi4 hi4Var8 = new hi4("BOOL", 7, 7, 1, y66Var5);
        y66 y66Var6 = y66.STRING;
        hi4 hi4Var9 = new hi4("STRING", 8, 8, 1, y66Var6);
        y66 y66Var7 = y66.MESSAGE;
        hi4 hi4Var10 = new hi4("MESSAGE", 9, 9, 1, y66Var7);
        y66 y66Var8 = y66.BYTE_STRING;
        hi4 hi4Var11 = new hi4("BYTES", 10, 10, 1, y66Var8);
        hi4 hi4Var12 = new hi4("UINT32", 11, 11, 1, y66Var4);
        y66 y66Var9 = y66.ENUM;
        hi4 hi4Var13 = new hi4("ENUM", 12, 12, 1, y66Var9);
        hi4 hi4Var14 = new hi4("SFIXED32", 13, 13, 1, y66Var4);
        hi4 hi4Var15 = new hi4("SFIXED64", 14, 14, 1, y66Var3);
        hi4 hi4Var16 = new hi4("SINT32", 15, 15, 1, y66Var4);
        hi4 hi4Var17 = new hi4("SINT64", 16, 16, 1, y66Var3);
        hi4 hi4Var18 = new hi4("GROUP", 17, 17, 1, y66Var7);
        hi4 hi4Var19 = new hi4("DOUBLE_LIST", 18, 18, 2, y66Var);
        hi4 hi4Var20 = new hi4("FLOAT_LIST", 19, 19, 2, y66Var2);
        hi4 hi4Var21 = new hi4("INT64_LIST", 20, 20, 2, y66Var3);
        hi4 hi4Var22 = new hi4("UINT64_LIST", 21, 21, 2, y66Var3);
        hi4 hi4Var23 = new hi4("INT32_LIST", 22, 22, 2, y66Var4);
        hi4 hi4Var24 = new hi4("FIXED64_LIST", 23, 23, 2, y66Var3);
        hi4 hi4Var25 = new hi4("FIXED32_LIST", 24, 24, 2, y66Var4);
        hi4 hi4Var26 = new hi4("BOOL_LIST", 25, 25, 2, y66Var5);
        hi4 hi4Var27 = new hi4("STRING_LIST", 26, 26, 2, y66Var6);
        hi4 hi4Var28 = new hi4("MESSAGE_LIST", 27, 27, 2, y66Var7);
        hi4 hi4Var29 = new hi4("BYTES_LIST", 28, 28, 2, y66Var8);
        hi4 hi4Var30 = new hi4("UINT32_LIST", 29, 29, 2, y66Var4);
        hi4 hi4Var31 = new hi4("ENUM_LIST", 30, 30, 2, y66Var9);
        hi4 hi4Var32 = new hi4("SFIXED32_LIST", 31, 31, 2, y66Var4);
        hi4 hi4Var33 = new hi4("SFIXED64_LIST", 32, 32, 2, y66Var3);
        hi4 hi4Var34 = new hi4("SINT32_LIST", 33, 33, 2, y66Var4);
        hi4 hi4Var35 = new hi4("SINT64_LIST", 34, 34, 2, y66Var3);
        hi4 hi4Var36 = new hi4("DOUBLE_LIST_PACKED", 35, 35, 3, y66Var);
        b = hi4Var36;
        hi4 hi4Var37 = new hi4("FLOAT_LIST_PACKED", 36, 36, 3, y66Var2);
        hi4 hi4Var38 = new hi4("INT64_LIST_PACKED", 37, 37, 3, y66Var3);
        hi4 hi4Var39 = new hi4("UINT64_LIST_PACKED", 38, 38, 3, y66Var3);
        hi4 hi4Var40 = new hi4("INT32_LIST_PACKED", 39, 39, 3, y66Var4);
        hi4 hi4Var41 = new hi4("FIXED64_LIST_PACKED", 40, 40, 3, y66Var3);
        hi4 hi4Var42 = new hi4("FIXED32_LIST_PACKED", 41, 41, 3, y66Var4);
        hi4 hi4Var43 = new hi4("BOOL_LIST_PACKED", 42, 42, 3, y66Var5);
        hi4 hi4Var44 = new hi4("UINT32_LIST_PACKED", 43, 43, 3, y66Var4);
        hi4 hi4Var45 = new hi4("ENUM_LIST_PACKED", 44, 44, 3, y66Var9);
        hi4 hi4Var46 = new hi4("SFIXED32_LIST_PACKED", 45, 45, 3, y66Var4);
        hi4 hi4Var47 = new hi4("SFIXED64_LIST_PACKED", 46, 46, 3, y66Var3);
        hi4 hi4Var48 = new hi4("SINT32_LIST_PACKED", 47, 47, 3, y66Var4);
        hi4 hi4Var49 = new hi4("SINT64_LIST_PACKED", 48, 48, 3, y66Var3);
        c = hi4Var49;
        e = new hi4[]{hi4Var, hi4Var2, hi4Var3, hi4Var4, hi4Var5, hi4Var6, hi4Var7, hi4Var8, hi4Var9, hi4Var10, hi4Var11, hi4Var12, hi4Var13, hi4Var14, hi4Var15, hi4Var16, hi4Var17, hi4Var18, hi4Var19, hi4Var20, hi4Var21, hi4Var22, hi4Var23, hi4Var24, hi4Var25, hi4Var26, hi4Var27, hi4Var28, hi4Var29, hi4Var30, hi4Var31, hi4Var32, hi4Var33, hi4Var34, hi4Var35, hi4Var36, hi4Var37, hi4Var38, hi4Var39, hi4Var40, hi4Var41, hi4Var42, hi4Var43, hi4Var44, hi4Var45, hi4Var46, hi4Var47, hi4Var48, hi4Var49, new hi4("GROUP_LIST", 49, 49, 2, y66Var7), new hi4("MAP", 50, 50, 4, y66.VOID)};
        hi4[] values = values();
        d = new hi4[values.length];
        for (hi4 hi4Var50 : values) {
            d[hi4Var50.a] = hi4Var50;
        }
    }

    public hi4(String str, int i, int i2, int i3, y66 y66Var) {
        this.a = i2;
        int F = wz8.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = y66Var.a;
            }
        } else {
            Class cls2 = y66Var.a;
        }
        if (i3 == 1) {
            y66Var.ordinal();
        }
    }

    public static hi4 valueOf(String str) {
        return (hi4) Enum.valueOf(hi4.class, str);
    }

    public static hi4[] values() {
        return (hi4[]) e.clone();
    }
}
