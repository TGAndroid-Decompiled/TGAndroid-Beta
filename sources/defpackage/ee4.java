package defpackage;
public final class ee4 {
    public static final ee4 b;
    public static final ee4 c;
    public static final ee4[] d;
    public static final ee4[] e;
    public final byte a;
    ee4 EF0;

    static {
        u06 u06Var = u06.DOUBLE;
        ee4 ee4Var = new ee4("DOUBLE", 0, 0, 1, u06Var);
        u06 u06Var2 = u06.FLOAT;
        ee4 ee4Var2 = new ee4("FLOAT", 1, 1, 1, u06Var2);
        u06 u06Var3 = u06.LONG;
        ee4 ee4Var3 = new ee4("INT64", 2, 2, 1, u06Var3);
        ee4 ee4Var4 = new ee4("UINT64", 3, 3, 1, u06Var3);
        u06 u06Var4 = u06.INT;
        ee4 ee4Var5 = new ee4("INT32", 4, 4, 1, u06Var4);
        ee4 ee4Var6 = new ee4("FIXED64", 5, 5, 1, u06Var3);
        ee4 ee4Var7 = new ee4("FIXED32", 6, 6, 1, u06Var4);
        u06 u06Var5 = u06.BOOLEAN;
        ee4 ee4Var8 = new ee4("BOOL", 7, 7, 1, u06Var5);
        u06 u06Var6 = u06.STRING;
        ee4 ee4Var9 = new ee4("STRING", 8, 8, 1, u06Var6);
        u06 u06Var7 = u06.MESSAGE;
        ee4 ee4Var10 = new ee4("MESSAGE", 9, 9, 1, u06Var7);
        u06 u06Var8 = u06.BYTE_STRING;
        ee4 ee4Var11 = new ee4("BYTES", 10, 10, 1, u06Var8);
        ee4 ee4Var12 = new ee4("UINT32", 11, 11, 1, u06Var4);
        u06 u06Var9 = u06.ENUM;
        ee4 ee4Var13 = new ee4("ENUM", 12, 12, 1, u06Var9);
        ee4 ee4Var14 = new ee4("SFIXED32", 13, 13, 1, u06Var4);
        ee4 ee4Var15 = new ee4("SFIXED64", 14, 14, 1, u06Var3);
        ee4 ee4Var16 = new ee4("SINT32", 15, 15, 1, u06Var4);
        ee4 ee4Var17 = new ee4("SINT64", 16, 16, 1, u06Var3);
        ee4 ee4Var18 = new ee4("GROUP", 17, 17, 1, u06Var7);
        ee4 ee4Var19 = new ee4("DOUBLE_LIST", 18, 18, 2, u06Var);
        ee4 ee4Var20 = new ee4("FLOAT_LIST", 19, 19, 2, u06Var2);
        ee4 ee4Var21 = new ee4("INT64_LIST", 20, 20, 2, u06Var3);
        ee4 ee4Var22 = new ee4("UINT64_LIST", 21, 21, 2, u06Var3);
        ee4 ee4Var23 = new ee4("INT32_LIST", 22, 22, 2, u06Var4);
        ee4 ee4Var24 = new ee4("FIXED64_LIST", 23, 23, 2, u06Var3);
        ee4 ee4Var25 = new ee4("FIXED32_LIST", 24, 24, 2, u06Var4);
        ee4 ee4Var26 = new ee4("BOOL_LIST", 25, 25, 2, u06Var5);
        ee4 ee4Var27 = new ee4("STRING_LIST", 26, 26, 2, u06Var6);
        ee4 ee4Var28 = new ee4("MESSAGE_LIST", 27, 27, 2, u06Var7);
        ee4 ee4Var29 = new ee4("BYTES_LIST", 28, 28, 2, u06Var8);
        ee4 ee4Var30 = new ee4("UINT32_LIST", 29, 29, 2, u06Var4);
        ee4 ee4Var31 = new ee4("ENUM_LIST", 30, 30, 2, u06Var9);
        ee4 ee4Var32 = new ee4("SFIXED32_LIST", 31, 31, 2, u06Var4);
        ee4 ee4Var33 = new ee4("SFIXED64_LIST", 32, 32, 2, u06Var3);
        ee4 ee4Var34 = new ee4("SINT32_LIST", 33, 33, 2, u06Var4);
        ee4 ee4Var35 = new ee4("SINT64_LIST", 34, 34, 2, u06Var3);
        ee4 ee4Var36 = new ee4("DOUBLE_LIST_PACKED", 35, 35, 3, u06Var);
        b = ee4Var36;
        ee4 ee4Var37 = new ee4("FLOAT_LIST_PACKED", 36, 36, 3, u06Var2);
        ee4 ee4Var38 = new ee4("INT64_LIST_PACKED", 37, 37, 3, u06Var3);
        ee4 ee4Var39 = new ee4("UINT64_LIST_PACKED", 38, 38, 3, u06Var3);
        ee4 ee4Var40 = new ee4("INT32_LIST_PACKED", 39, 39, 3, u06Var4);
        ee4 ee4Var41 = new ee4("FIXED64_LIST_PACKED", 40, 40, 3, u06Var3);
        ee4 ee4Var42 = new ee4("FIXED32_LIST_PACKED", 41, 41, 3, u06Var4);
        ee4 ee4Var43 = new ee4("BOOL_LIST_PACKED", 42, 42, 3, u06Var5);
        ee4 ee4Var44 = new ee4("UINT32_LIST_PACKED", 43, 43, 3, u06Var4);
        ee4 ee4Var45 = new ee4("ENUM_LIST_PACKED", 44, 44, 3, u06Var9);
        ee4 ee4Var46 = new ee4("SFIXED32_LIST_PACKED", 45, 45, 3, u06Var4);
        ee4 ee4Var47 = new ee4("SFIXED64_LIST_PACKED", 46, 46, 3, u06Var3);
        ee4 ee4Var48 = new ee4("SINT32_LIST_PACKED", 47, 47, 3, u06Var4);
        ee4 ee4Var49 = new ee4("SINT64_LIST_PACKED", 48, 48, 3, u06Var3);
        c = ee4Var49;
        e = new ee4[]{ee4Var, ee4Var2, ee4Var3, ee4Var4, ee4Var5, ee4Var6, ee4Var7, ee4Var8, ee4Var9, ee4Var10, ee4Var11, ee4Var12, ee4Var13, ee4Var14, ee4Var15, ee4Var16, ee4Var17, ee4Var18, ee4Var19, ee4Var20, ee4Var21, ee4Var22, ee4Var23, ee4Var24, ee4Var25, ee4Var26, ee4Var27, ee4Var28, ee4Var29, ee4Var30, ee4Var31, ee4Var32, ee4Var33, ee4Var34, ee4Var35, ee4Var36, ee4Var37, ee4Var38, ee4Var39, ee4Var40, ee4Var41, ee4Var42, ee4Var43, ee4Var44, ee4Var45, ee4Var46, ee4Var47, ee4Var48, ee4Var49, new ee4("GROUP_LIST", 49, 49, 2, u06Var7), new ee4("MAP", 50, 50, 4, u06.VOID)};
        ee4[] values = values();
        d = new ee4[values.length];
        for (ee4 ee4Var50 : values) {
            d[ee4Var50.a] = ee4Var50;
        }
    }

    public ee4(String str, int i, int i2, int i3, u06 u06Var) {
        this.a = i2;
        int F = js8.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = u06Var.a;
            }
        } else {
            Class cls2 = u06Var.a;
        }
        if (i3 == 1) {
            u06Var.ordinal();
        }
    }

    public static ee4 valueOf(String str) {
        return (ee4) Enum.valueOf(ee4.class, str);
    }

    public static ee4[] values() {
        return (ee4[]) e.clone();
    }
}
