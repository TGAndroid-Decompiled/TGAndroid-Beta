package defpackage;
public final class nd4 {
    public static final nd4 b;
    public static final nd4 c;
    public static final nd4[] d;
    public static final nd4[] e;
    public final byte a;
    nd4 EF0;

    static {
        bz5 bz5Var = bz5.DOUBLE;
        nd4 nd4Var = new nd4("DOUBLE", 0, 0, 1, bz5Var);
        bz5 bz5Var2 = bz5.FLOAT;
        nd4 nd4Var2 = new nd4("FLOAT", 1, 1, 1, bz5Var2);
        bz5 bz5Var3 = bz5.LONG;
        nd4 nd4Var3 = new nd4("INT64", 2, 2, 1, bz5Var3);
        nd4 nd4Var4 = new nd4("UINT64", 3, 3, 1, bz5Var3);
        bz5 bz5Var4 = bz5.INT;
        nd4 nd4Var5 = new nd4("INT32", 4, 4, 1, bz5Var4);
        nd4 nd4Var6 = new nd4("FIXED64", 5, 5, 1, bz5Var3);
        nd4 nd4Var7 = new nd4("FIXED32", 6, 6, 1, bz5Var4);
        bz5 bz5Var5 = bz5.BOOLEAN;
        nd4 nd4Var8 = new nd4("BOOL", 7, 7, 1, bz5Var5);
        bz5 bz5Var6 = bz5.STRING;
        nd4 nd4Var9 = new nd4("STRING", 8, 8, 1, bz5Var6);
        bz5 bz5Var7 = bz5.MESSAGE;
        nd4 nd4Var10 = new nd4("MESSAGE", 9, 9, 1, bz5Var7);
        bz5 bz5Var8 = bz5.BYTE_STRING;
        nd4 nd4Var11 = new nd4("BYTES", 10, 10, 1, bz5Var8);
        nd4 nd4Var12 = new nd4("UINT32", 11, 11, 1, bz5Var4);
        bz5 bz5Var9 = bz5.ENUM;
        nd4 nd4Var13 = new nd4("ENUM", 12, 12, 1, bz5Var9);
        nd4 nd4Var14 = new nd4("SFIXED32", 13, 13, 1, bz5Var4);
        nd4 nd4Var15 = new nd4("SFIXED64", 14, 14, 1, bz5Var3);
        nd4 nd4Var16 = new nd4("SINT32", 15, 15, 1, bz5Var4);
        nd4 nd4Var17 = new nd4("SINT64", 16, 16, 1, bz5Var3);
        nd4 nd4Var18 = new nd4("GROUP", 17, 17, 1, bz5Var7);
        nd4 nd4Var19 = new nd4("DOUBLE_LIST", 18, 18, 2, bz5Var);
        nd4 nd4Var20 = new nd4("FLOAT_LIST", 19, 19, 2, bz5Var2);
        nd4 nd4Var21 = new nd4("INT64_LIST", 20, 20, 2, bz5Var3);
        nd4 nd4Var22 = new nd4("UINT64_LIST", 21, 21, 2, bz5Var3);
        nd4 nd4Var23 = new nd4("INT32_LIST", 22, 22, 2, bz5Var4);
        nd4 nd4Var24 = new nd4("FIXED64_LIST", 23, 23, 2, bz5Var3);
        nd4 nd4Var25 = new nd4("FIXED32_LIST", 24, 24, 2, bz5Var4);
        nd4 nd4Var26 = new nd4("BOOL_LIST", 25, 25, 2, bz5Var5);
        nd4 nd4Var27 = new nd4("STRING_LIST", 26, 26, 2, bz5Var6);
        nd4 nd4Var28 = new nd4("MESSAGE_LIST", 27, 27, 2, bz5Var7);
        nd4 nd4Var29 = new nd4("BYTES_LIST", 28, 28, 2, bz5Var8);
        nd4 nd4Var30 = new nd4("UINT32_LIST", 29, 29, 2, bz5Var4);
        nd4 nd4Var31 = new nd4("ENUM_LIST", 30, 30, 2, bz5Var9);
        nd4 nd4Var32 = new nd4("SFIXED32_LIST", 31, 31, 2, bz5Var4);
        nd4 nd4Var33 = new nd4("SFIXED64_LIST", 32, 32, 2, bz5Var3);
        nd4 nd4Var34 = new nd4("SINT32_LIST", 33, 33, 2, bz5Var4);
        nd4 nd4Var35 = new nd4("SINT64_LIST", 34, 34, 2, bz5Var3);
        nd4 nd4Var36 = new nd4("DOUBLE_LIST_PACKED", 35, 35, 3, bz5Var);
        b = nd4Var36;
        nd4 nd4Var37 = new nd4("FLOAT_LIST_PACKED", 36, 36, 3, bz5Var2);
        nd4 nd4Var38 = new nd4("INT64_LIST_PACKED", 37, 37, 3, bz5Var3);
        nd4 nd4Var39 = new nd4("UINT64_LIST_PACKED", 38, 38, 3, bz5Var3);
        nd4 nd4Var40 = new nd4("INT32_LIST_PACKED", 39, 39, 3, bz5Var4);
        nd4 nd4Var41 = new nd4("FIXED64_LIST_PACKED", 40, 40, 3, bz5Var3);
        nd4 nd4Var42 = new nd4("FIXED32_LIST_PACKED", 41, 41, 3, bz5Var4);
        nd4 nd4Var43 = new nd4("BOOL_LIST_PACKED", 42, 42, 3, bz5Var5);
        nd4 nd4Var44 = new nd4("UINT32_LIST_PACKED", 43, 43, 3, bz5Var4);
        nd4 nd4Var45 = new nd4("ENUM_LIST_PACKED", 44, 44, 3, bz5Var9);
        nd4 nd4Var46 = new nd4("SFIXED32_LIST_PACKED", 45, 45, 3, bz5Var4);
        nd4 nd4Var47 = new nd4("SFIXED64_LIST_PACKED", 46, 46, 3, bz5Var3);
        nd4 nd4Var48 = new nd4("SINT32_LIST_PACKED", 47, 47, 3, bz5Var4);
        nd4 nd4Var49 = new nd4("SINT64_LIST_PACKED", 48, 48, 3, bz5Var3);
        c = nd4Var49;
        e = new nd4[]{nd4Var, nd4Var2, nd4Var3, nd4Var4, nd4Var5, nd4Var6, nd4Var7, nd4Var8, nd4Var9, nd4Var10, nd4Var11, nd4Var12, nd4Var13, nd4Var14, nd4Var15, nd4Var16, nd4Var17, nd4Var18, nd4Var19, nd4Var20, nd4Var21, nd4Var22, nd4Var23, nd4Var24, nd4Var25, nd4Var26, nd4Var27, nd4Var28, nd4Var29, nd4Var30, nd4Var31, nd4Var32, nd4Var33, nd4Var34, nd4Var35, nd4Var36, nd4Var37, nd4Var38, nd4Var39, nd4Var40, nd4Var41, nd4Var42, nd4Var43, nd4Var44, nd4Var45, nd4Var46, nd4Var47, nd4Var48, nd4Var49, new nd4("GROUP_LIST", 49, 49, 2, bz5Var7), new nd4("MAP", 50, 50, 4, bz5.VOID)};
        nd4[] values = values();
        d = new nd4[values.length];
        for (nd4 nd4Var50 : values) {
            d[nd4Var50.a] = nd4Var50;
        }
    }

    public nd4(String str, int i, int i2, int i3, bz5 bz5Var) {
        this.a = i2;
        int F = op8.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = bz5Var.a;
            }
        } else {
            Class cls2 = bz5Var.a;
        }
        if (i3 == 1) {
            bz5Var.ordinal();
        }
    }

    public static nd4 valueOf(String str) {
        return (nd4) Enum.valueOf(nd4.class, str);
    }

    public static nd4[] values() {
        return (nd4[]) e.clone();
    }
}
