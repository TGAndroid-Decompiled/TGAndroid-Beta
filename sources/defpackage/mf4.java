package defpackage;
public final class mf4 {
    public static final mf4 b;
    public static final mf4 c;
    public static final mf4[] d;
    public static final mf4[] e;
    public final byte a;
    mf4 EF0;

    static {
        g26 g26Var = g26.DOUBLE;
        mf4 mf4Var = new mf4("DOUBLE", 0, 0, 1, g26Var);
        g26 g26Var2 = g26.FLOAT;
        mf4 mf4Var2 = new mf4("FLOAT", 1, 1, 1, g26Var2);
        g26 g26Var3 = g26.LONG;
        mf4 mf4Var3 = new mf4("INT64", 2, 2, 1, g26Var3);
        mf4 mf4Var4 = new mf4("UINT64", 3, 3, 1, g26Var3);
        g26 g26Var4 = g26.INT;
        mf4 mf4Var5 = new mf4("INT32", 4, 4, 1, g26Var4);
        mf4 mf4Var6 = new mf4("FIXED64", 5, 5, 1, g26Var3);
        mf4 mf4Var7 = new mf4("FIXED32", 6, 6, 1, g26Var4);
        g26 g26Var5 = g26.BOOLEAN;
        mf4 mf4Var8 = new mf4("BOOL", 7, 7, 1, g26Var5);
        g26 g26Var6 = g26.STRING;
        mf4 mf4Var9 = new mf4("STRING", 8, 8, 1, g26Var6);
        g26 g26Var7 = g26.MESSAGE;
        mf4 mf4Var10 = new mf4("MESSAGE", 9, 9, 1, g26Var7);
        g26 g26Var8 = g26.BYTE_STRING;
        mf4 mf4Var11 = new mf4("BYTES", 10, 10, 1, g26Var8);
        mf4 mf4Var12 = new mf4("UINT32", 11, 11, 1, g26Var4);
        g26 g26Var9 = g26.ENUM;
        mf4 mf4Var13 = new mf4("ENUM", 12, 12, 1, g26Var9);
        mf4 mf4Var14 = new mf4("SFIXED32", 13, 13, 1, g26Var4);
        mf4 mf4Var15 = new mf4("SFIXED64", 14, 14, 1, g26Var3);
        mf4 mf4Var16 = new mf4("SINT32", 15, 15, 1, g26Var4);
        mf4 mf4Var17 = new mf4("SINT64", 16, 16, 1, g26Var3);
        mf4 mf4Var18 = new mf4("GROUP", 17, 17, 1, g26Var7);
        mf4 mf4Var19 = new mf4("DOUBLE_LIST", 18, 18, 2, g26Var);
        mf4 mf4Var20 = new mf4("FLOAT_LIST", 19, 19, 2, g26Var2);
        mf4 mf4Var21 = new mf4("INT64_LIST", 20, 20, 2, g26Var3);
        mf4 mf4Var22 = new mf4("UINT64_LIST", 21, 21, 2, g26Var3);
        mf4 mf4Var23 = new mf4("INT32_LIST", 22, 22, 2, g26Var4);
        mf4 mf4Var24 = new mf4("FIXED64_LIST", 23, 23, 2, g26Var3);
        mf4 mf4Var25 = new mf4("FIXED32_LIST", 24, 24, 2, g26Var4);
        mf4 mf4Var26 = new mf4("BOOL_LIST", 25, 25, 2, g26Var5);
        mf4 mf4Var27 = new mf4("STRING_LIST", 26, 26, 2, g26Var6);
        mf4 mf4Var28 = new mf4("MESSAGE_LIST", 27, 27, 2, g26Var7);
        mf4 mf4Var29 = new mf4("BYTES_LIST", 28, 28, 2, g26Var8);
        mf4 mf4Var30 = new mf4("UINT32_LIST", 29, 29, 2, g26Var4);
        mf4 mf4Var31 = new mf4("ENUM_LIST", 30, 30, 2, g26Var9);
        mf4 mf4Var32 = new mf4("SFIXED32_LIST", 31, 31, 2, g26Var4);
        mf4 mf4Var33 = new mf4("SFIXED64_LIST", 32, 32, 2, g26Var3);
        mf4 mf4Var34 = new mf4("SINT32_LIST", 33, 33, 2, g26Var4);
        mf4 mf4Var35 = new mf4("SINT64_LIST", 34, 34, 2, g26Var3);
        mf4 mf4Var36 = new mf4("DOUBLE_LIST_PACKED", 35, 35, 3, g26Var);
        b = mf4Var36;
        mf4 mf4Var37 = new mf4("FLOAT_LIST_PACKED", 36, 36, 3, g26Var2);
        mf4 mf4Var38 = new mf4("INT64_LIST_PACKED", 37, 37, 3, g26Var3);
        mf4 mf4Var39 = new mf4("UINT64_LIST_PACKED", 38, 38, 3, g26Var3);
        mf4 mf4Var40 = new mf4("INT32_LIST_PACKED", 39, 39, 3, g26Var4);
        mf4 mf4Var41 = new mf4("FIXED64_LIST_PACKED", 40, 40, 3, g26Var3);
        mf4 mf4Var42 = new mf4("FIXED32_LIST_PACKED", 41, 41, 3, g26Var4);
        mf4 mf4Var43 = new mf4("BOOL_LIST_PACKED", 42, 42, 3, g26Var5);
        mf4 mf4Var44 = new mf4("UINT32_LIST_PACKED", 43, 43, 3, g26Var4);
        mf4 mf4Var45 = new mf4("ENUM_LIST_PACKED", 44, 44, 3, g26Var9);
        mf4 mf4Var46 = new mf4("SFIXED32_LIST_PACKED", 45, 45, 3, g26Var4);
        mf4 mf4Var47 = new mf4("SFIXED64_LIST_PACKED", 46, 46, 3, g26Var3);
        mf4 mf4Var48 = new mf4("SINT32_LIST_PACKED", 47, 47, 3, g26Var4);
        mf4 mf4Var49 = new mf4("SINT64_LIST_PACKED", 48, 48, 3, g26Var3);
        c = mf4Var49;
        e = new mf4[]{mf4Var, mf4Var2, mf4Var3, mf4Var4, mf4Var5, mf4Var6, mf4Var7, mf4Var8, mf4Var9, mf4Var10, mf4Var11, mf4Var12, mf4Var13, mf4Var14, mf4Var15, mf4Var16, mf4Var17, mf4Var18, mf4Var19, mf4Var20, mf4Var21, mf4Var22, mf4Var23, mf4Var24, mf4Var25, mf4Var26, mf4Var27, mf4Var28, mf4Var29, mf4Var30, mf4Var31, mf4Var32, mf4Var33, mf4Var34, mf4Var35, mf4Var36, mf4Var37, mf4Var38, mf4Var39, mf4Var40, mf4Var41, mf4Var42, mf4Var43, mf4Var44, mf4Var45, mf4Var46, mf4Var47, mf4Var48, mf4Var49, new mf4("GROUP_LIST", 49, 49, 2, g26Var7), new mf4("MAP", 50, 50, 4, g26.VOID)};
        mf4[] values = values();
        d = new mf4[values.length];
        for (mf4 mf4Var50 : values) {
            d[mf4Var50.a] = mf4Var50;
        }
    }

    public mf4(String str, int i, int i2, int i3, g26 g26Var) {
        this.a = i2;
        int F = vs8.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = g26Var.a;
            }
        } else {
            Class cls2 = g26Var.a;
        }
        if (i3 == 1) {
            g26Var.ordinal();
        }
    }

    public static mf4 valueOf(String str) {
        return (mf4) Enum.valueOf(mf4.class, str);
    }

    public static mf4[] values() {
        return (mf4[]) e.clone();
    }
}
