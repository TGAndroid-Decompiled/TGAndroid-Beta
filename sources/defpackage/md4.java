package defpackage;
public final class md4 {
    public static final md4 b;
    public static final md4 c;
    public static final md4[] d;
    public static final md4[] e;
    public final byte a;
    md4 EF0;

    static {
        zy5 zy5Var = zy5.DOUBLE;
        md4 md4Var = new md4("DOUBLE", 0, 0, 1, zy5Var);
        zy5 zy5Var2 = zy5.FLOAT;
        md4 md4Var2 = new md4("FLOAT", 1, 1, 1, zy5Var2);
        zy5 zy5Var3 = zy5.LONG;
        md4 md4Var3 = new md4("INT64", 2, 2, 1, zy5Var3);
        md4 md4Var4 = new md4("UINT64", 3, 3, 1, zy5Var3);
        zy5 zy5Var4 = zy5.INT;
        md4 md4Var5 = new md4("INT32", 4, 4, 1, zy5Var4);
        md4 md4Var6 = new md4("FIXED64", 5, 5, 1, zy5Var3);
        md4 md4Var7 = new md4("FIXED32", 6, 6, 1, zy5Var4);
        zy5 zy5Var5 = zy5.BOOLEAN;
        md4 md4Var8 = new md4("BOOL", 7, 7, 1, zy5Var5);
        zy5 zy5Var6 = zy5.STRING;
        md4 md4Var9 = new md4("STRING", 8, 8, 1, zy5Var6);
        zy5 zy5Var7 = zy5.MESSAGE;
        md4 md4Var10 = new md4("MESSAGE", 9, 9, 1, zy5Var7);
        zy5 zy5Var8 = zy5.BYTE_STRING;
        md4 md4Var11 = new md4("BYTES", 10, 10, 1, zy5Var8);
        md4 md4Var12 = new md4("UINT32", 11, 11, 1, zy5Var4);
        zy5 zy5Var9 = zy5.ENUM;
        md4 md4Var13 = new md4("ENUM", 12, 12, 1, zy5Var9);
        md4 md4Var14 = new md4("SFIXED32", 13, 13, 1, zy5Var4);
        md4 md4Var15 = new md4("SFIXED64", 14, 14, 1, zy5Var3);
        md4 md4Var16 = new md4("SINT32", 15, 15, 1, zy5Var4);
        md4 md4Var17 = new md4("SINT64", 16, 16, 1, zy5Var3);
        md4 md4Var18 = new md4("GROUP", 17, 17, 1, zy5Var7);
        md4 md4Var19 = new md4("DOUBLE_LIST", 18, 18, 2, zy5Var);
        md4 md4Var20 = new md4("FLOAT_LIST", 19, 19, 2, zy5Var2);
        md4 md4Var21 = new md4("INT64_LIST", 20, 20, 2, zy5Var3);
        md4 md4Var22 = new md4("UINT64_LIST", 21, 21, 2, zy5Var3);
        md4 md4Var23 = new md4("INT32_LIST", 22, 22, 2, zy5Var4);
        md4 md4Var24 = new md4("FIXED64_LIST", 23, 23, 2, zy5Var3);
        md4 md4Var25 = new md4("FIXED32_LIST", 24, 24, 2, zy5Var4);
        md4 md4Var26 = new md4("BOOL_LIST", 25, 25, 2, zy5Var5);
        md4 md4Var27 = new md4("STRING_LIST", 26, 26, 2, zy5Var6);
        md4 md4Var28 = new md4("MESSAGE_LIST", 27, 27, 2, zy5Var7);
        md4 md4Var29 = new md4("BYTES_LIST", 28, 28, 2, zy5Var8);
        md4 md4Var30 = new md4("UINT32_LIST", 29, 29, 2, zy5Var4);
        md4 md4Var31 = new md4("ENUM_LIST", 30, 30, 2, zy5Var9);
        md4 md4Var32 = new md4("SFIXED32_LIST", 31, 31, 2, zy5Var4);
        md4 md4Var33 = new md4("SFIXED64_LIST", 32, 32, 2, zy5Var3);
        md4 md4Var34 = new md4("SINT32_LIST", 33, 33, 2, zy5Var4);
        md4 md4Var35 = new md4("SINT64_LIST", 34, 34, 2, zy5Var3);
        md4 md4Var36 = new md4("DOUBLE_LIST_PACKED", 35, 35, 3, zy5Var);
        b = md4Var36;
        md4 md4Var37 = new md4("FLOAT_LIST_PACKED", 36, 36, 3, zy5Var2);
        md4 md4Var38 = new md4("INT64_LIST_PACKED", 37, 37, 3, zy5Var3);
        md4 md4Var39 = new md4("UINT64_LIST_PACKED", 38, 38, 3, zy5Var3);
        md4 md4Var40 = new md4("INT32_LIST_PACKED", 39, 39, 3, zy5Var4);
        md4 md4Var41 = new md4("FIXED64_LIST_PACKED", 40, 40, 3, zy5Var3);
        md4 md4Var42 = new md4("FIXED32_LIST_PACKED", 41, 41, 3, zy5Var4);
        md4 md4Var43 = new md4("BOOL_LIST_PACKED", 42, 42, 3, zy5Var5);
        md4 md4Var44 = new md4("UINT32_LIST_PACKED", 43, 43, 3, zy5Var4);
        md4 md4Var45 = new md4("ENUM_LIST_PACKED", 44, 44, 3, zy5Var9);
        md4 md4Var46 = new md4("SFIXED32_LIST_PACKED", 45, 45, 3, zy5Var4);
        md4 md4Var47 = new md4("SFIXED64_LIST_PACKED", 46, 46, 3, zy5Var3);
        md4 md4Var48 = new md4("SINT32_LIST_PACKED", 47, 47, 3, zy5Var4);
        md4 md4Var49 = new md4("SINT64_LIST_PACKED", 48, 48, 3, zy5Var3);
        c = md4Var49;
        e = new md4[]{md4Var, md4Var2, md4Var3, md4Var4, md4Var5, md4Var6, md4Var7, md4Var8, md4Var9, md4Var10, md4Var11, md4Var12, md4Var13, md4Var14, md4Var15, md4Var16, md4Var17, md4Var18, md4Var19, md4Var20, md4Var21, md4Var22, md4Var23, md4Var24, md4Var25, md4Var26, md4Var27, md4Var28, md4Var29, md4Var30, md4Var31, md4Var32, md4Var33, md4Var34, md4Var35, md4Var36, md4Var37, md4Var38, md4Var39, md4Var40, md4Var41, md4Var42, md4Var43, md4Var44, md4Var45, md4Var46, md4Var47, md4Var48, md4Var49, new md4("GROUP_LIST", 49, 49, 2, zy5Var7), new md4("MAP", 50, 50, 4, zy5.VOID)};
        md4[] values = values();
        d = new md4[values.length];
        for (md4 md4Var50 : values) {
            d[md4Var50.a] = md4Var50;
        }
    }

    public md4(String str, int i, int i2, int i3, zy5 zy5Var) {
        this.a = i2;
        int F = np8.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = zy5Var.a;
            }
        } else {
            Class cls2 = zy5Var.a;
        }
        if (i3 == 1) {
            zy5Var.ordinal();
        }
    }

    public static md4 valueOf(String str) {
        return (md4) Enum.valueOf(md4.class, str);
    }

    public static md4[] values() {
        return (md4[]) e.clone();
    }
}
