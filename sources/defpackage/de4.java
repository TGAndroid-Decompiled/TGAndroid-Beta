package defpackage;
public final class de4 {
    public static final de4 b;
    public static final de4 c;
    public static final de4[] d;
    public static final de4[] e;
    public final byte a;
    de4 EF0;

    static {
        s06 s06Var = s06.DOUBLE;
        de4 de4Var = new de4("DOUBLE", 0, 0, 1, s06Var);
        s06 s06Var2 = s06.FLOAT;
        de4 de4Var2 = new de4("FLOAT", 1, 1, 1, s06Var2);
        s06 s06Var3 = s06.LONG;
        de4 de4Var3 = new de4("INT64", 2, 2, 1, s06Var3);
        de4 de4Var4 = new de4("UINT64", 3, 3, 1, s06Var3);
        s06 s06Var4 = s06.INT;
        de4 de4Var5 = new de4("INT32", 4, 4, 1, s06Var4);
        de4 de4Var6 = new de4("FIXED64", 5, 5, 1, s06Var3);
        de4 de4Var7 = new de4("FIXED32", 6, 6, 1, s06Var4);
        s06 s06Var5 = s06.BOOLEAN;
        de4 de4Var8 = new de4("BOOL", 7, 7, 1, s06Var5);
        s06 s06Var6 = s06.STRING;
        de4 de4Var9 = new de4("STRING", 8, 8, 1, s06Var6);
        s06 s06Var7 = s06.MESSAGE;
        de4 de4Var10 = new de4("MESSAGE", 9, 9, 1, s06Var7);
        s06 s06Var8 = s06.BYTE_STRING;
        de4 de4Var11 = new de4("BYTES", 10, 10, 1, s06Var8);
        de4 de4Var12 = new de4("UINT32", 11, 11, 1, s06Var4);
        s06 s06Var9 = s06.ENUM;
        de4 de4Var13 = new de4("ENUM", 12, 12, 1, s06Var9);
        de4 de4Var14 = new de4("SFIXED32", 13, 13, 1, s06Var4);
        de4 de4Var15 = new de4("SFIXED64", 14, 14, 1, s06Var3);
        de4 de4Var16 = new de4("SINT32", 15, 15, 1, s06Var4);
        de4 de4Var17 = new de4("SINT64", 16, 16, 1, s06Var3);
        de4 de4Var18 = new de4("GROUP", 17, 17, 1, s06Var7);
        de4 de4Var19 = new de4("DOUBLE_LIST", 18, 18, 2, s06Var);
        de4 de4Var20 = new de4("FLOAT_LIST", 19, 19, 2, s06Var2);
        de4 de4Var21 = new de4("INT64_LIST", 20, 20, 2, s06Var3);
        de4 de4Var22 = new de4("UINT64_LIST", 21, 21, 2, s06Var3);
        de4 de4Var23 = new de4("INT32_LIST", 22, 22, 2, s06Var4);
        de4 de4Var24 = new de4("FIXED64_LIST", 23, 23, 2, s06Var3);
        de4 de4Var25 = new de4("FIXED32_LIST", 24, 24, 2, s06Var4);
        de4 de4Var26 = new de4("BOOL_LIST", 25, 25, 2, s06Var5);
        de4 de4Var27 = new de4("STRING_LIST", 26, 26, 2, s06Var6);
        de4 de4Var28 = new de4("MESSAGE_LIST", 27, 27, 2, s06Var7);
        de4 de4Var29 = new de4("BYTES_LIST", 28, 28, 2, s06Var8);
        de4 de4Var30 = new de4("UINT32_LIST", 29, 29, 2, s06Var4);
        de4 de4Var31 = new de4("ENUM_LIST", 30, 30, 2, s06Var9);
        de4 de4Var32 = new de4("SFIXED32_LIST", 31, 31, 2, s06Var4);
        de4 de4Var33 = new de4("SFIXED64_LIST", 32, 32, 2, s06Var3);
        de4 de4Var34 = new de4("SINT32_LIST", 33, 33, 2, s06Var4);
        de4 de4Var35 = new de4("SINT64_LIST", 34, 34, 2, s06Var3);
        de4 de4Var36 = new de4("DOUBLE_LIST_PACKED", 35, 35, 3, s06Var);
        b = de4Var36;
        de4 de4Var37 = new de4("FLOAT_LIST_PACKED", 36, 36, 3, s06Var2);
        de4 de4Var38 = new de4("INT64_LIST_PACKED", 37, 37, 3, s06Var3);
        de4 de4Var39 = new de4("UINT64_LIST_PACKED", 38, 38, 3, s06Var3);
        de4 de4Var40 = new de4("INT32_LIST_PACKED", 39, 39, 3, s06Var4);
        de4 de4Var41 = new de4("FIXED64_LIST_PACKED", 40, 40, 3, s06Var3);
        de4 de4Var42 = new de4("FIXED32_LIST_PACKED", 41, 41, 3, s06Var4);
        de4 de4Var43 = new de4("BOOL_LIST_PACKED", 42, 42, 3, s06Var5);
        de4 de4Var44 = new de4("UINT32_LIST_PACKED", 43, 43, 3, s06Var4);
        de4 de4Var45 = new de4("ENUM_LIST_PACKED", 44, 44, 3, s06Var9);
        de4 de4Var46 = new de4("SFIXED32_LIST_PACKED", 45, 45, 3, s06Var4);
        de4 de4Var47 = new de4("SFIXED64_LIST_PACKED", 46, 46, 3, s06Var3);
        de4 de4Var48 = new de4("SINT32_LIST_PACKED", 47, 47, 3, s06Var4);
        de4 de4Var49 = new de4("SINT64_LIST_PACKED", 48, 48, 3, s06Var3);
        c = de4Var49;
        e = new de4[]{de4Var, de4Var2, de4Var3, de4Var4, de4Var5, de4Var6, de4Var7, de4Var8, de4Var9, de4Var10, de4Var11, de4Var12, de4Var13, de4Var14, de4Var15, de4Var16, de4Var17, de4Var18, de4Var19, de4Var20, de4Var21, de4Var22, de4Var23, de4Var24, de4Var25, de4Var26, de4Var27, de4Var28, de4Var29, de4Var30, de4Var31, de4Var32, de4Var33, de4Var34, de4Var35, de4Var36, de4Var37, de4Var38, de4Var39, de4Var40, de4Var41, de4Var42, de4Var43, de4Var44, de4Var45, de4Var46, de4Var47, de4Var48, de4Var49, new de4("GROUP_LIST", 49, 49, 2, s06Var7), new de4("MAP", 50, 50, 4, s06.VOID)};
        de4[] values = values();
        d = new de4[values.length];
        for (de4 de4Var50 : values) {
            d[de4Var50.a] = de4Var50;
        }
    }

    public de4(String str, int i, int i2, int i3, s06 s06Var) {
        this.a = i2;
        int F = zr8.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = s06Var.a;
            }
        } else {
            Class cls2 = s06Var.a;
        }
        if (i3 == 1) {
            s06Var.ordinal();
        }
    }

    public static de4 valueOf(String str) {
        return (de4) Enum.valueOf(de4.class, str);
    }

    public static de4[] values() {
        return (de4[]) e.clone();
    }
}
