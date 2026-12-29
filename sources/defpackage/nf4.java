package defpackage;
public final class nf4 {
    public static final nf4 b;
    public static final nf4 c;
    public static final nf4[] d;
    public static final nf4[] e;
    public final byte a;
    nf4 EF0;

    static {
        h26 h26Var = h26.DOUBLE;
        nf4 nf4Var = new nf4("DOUBLE", 0, 0, 1, h26Var);
        h26 h26Var2 = h26.FLOAT;
        nf4 nf4Var2 = new nf4("FLOAT", 1, 1, 1, h26Var2);
        h26 h26Var3 = h26.LONG;
        nf4 nf4Var3 = new nf4("INT64", 2, 2, 1, h26Var3);
        nf4 nf4Var4 = new nf4("UINT64", 3, 3, 1, h26Var3);
        h26 h26Var4 = h26.INT;
        nf4 nf4Var5 = new nf4("INT32", 4, 4, 1, h26Var4);
        nf4 nf4Var6 = new nf4("FIXED64", 5, 5, 1, h26Var3);
        nf4 nf4Var7 = new nf4("FIXED32", 6, 6, 1, h26Var4);
        h26 h26Var5 = h26.BOOLEAN;
        nf4 nf4Var8 = new nf4("BOOL", 7, 7, 1, h26Var5);
        h26 h26Var6 = h26.STRING;
        nf4 nf4Var9 = new nf4("STRING", 8, 8, 1, h26Var6);
        h26 h26Var7 = h26.MESSAGE;
        nf4 nf4Var10 = new nf4("MESSAGE", 9, 9, 1, h26Var7);
        h26 h26Var8 = h26.BYTE_STRING;
        nf4 nf4Var11 = new nf4("BYTES", 10, 10, 1, h26Var8);
        nf4 nf4Var12 = new nf4("UINT32", 11, 11, 1, h26Var4);
        h26 h26Var9 = h26.ENUM;
        nf4 nf4Var13 = new nf4("ENUM", 12, 12, 1, h26Var9);
        nf4 nf4Var14 = new nf4("SFIXED32", 13, 13, 1, h26Var4);
        nf4 nf4Var15 = new nf4("SFIXED64", 14, 14, 1, h26Var3);
        nf4 nf4Var16 = new nf4("SINT32", 15, 15, 1, h26Var4);
        nf4 nf4Var17 = new nf4("SINT64", 16, 16, 1, h26Var3);
        nf4 nf4Var18 = new nf4("GROUP", 17, 17, 1, h26Var7);
        nf4 nf4Var19 = new nf4("DOUBLE_LIST", 18, 18, 2, h26Var);
        nf4 nf4Var20 = new nf4("FLOAT_LIST", 19, 19, 2, h26Var2);
        nf4 nf4Var21 = new nf4("INT64_LIST", 20, 20, 2, h26Var3);
        nf4 nf4Var22 = new nf4("UINT64_LIST", 21, 21, 2, h26Var3);
        nf4 nf4Var23 = new nf4("INT32_LIST", 22, 22, 2, h26Var4);
        nf4 nf4Var24 = new nf4("FIXED64_LIST", 23, 23, 2, h26Var3);
        nf4 nf4Var25 = new nf4("FIXED32_LIST", 24, 24, 2, h26Var4);
        nf4 nf4Var26 = new nf4("BOOL_LIST", 25, 25, 2, h26Var5);
        nf4 nf4Var27 = new nf4("STRING_LIST", 26, 26, 2, h26Var6);
        nf4 nf4Var28 = new nf4("MESSAGE_LIST", 27, 27, 2, h26Var7);
        nf4 nf4Var29 = new nf4("BYTES_LIST", 28, 28, 2, h26Var8);
        nf4 nf4Var30 = new nf4("UINT32_LIST", 29, 29, 2, h26Var4);
        nf4 nf4Var31 = new nf4("ENUM_LIST", 30, 30, 2, h26Var9);
        nf4 nf4Var32 = new nf4("SFIXED32_LIST", 31, 31, 2, h26Var4);
        nf4 nf4Var33 = new nf4("SFIXED64_LIST", 32, 32, 2, h26Var3);
        nf4 nf4Var34 = new nf4("SINT32_LIST", 33, 33, 2, h26Var4);
        nf4 nf4Var35 = new nf4("SINT64_LIST", 34, 34, 2, h26Var3);
        nf4 nf4Var36 = new nf4("DOUBLE_LIST_PACKED", 35, 35, 3, h26Var);
        b = nf4Var36;
        nf4 nf4Var37 = new nf4("FLOAT_LIST_PACKED", 36, 36, 3, h26Var2);
        nf4 nf4Var38 = new nf4("INT64_LIST_PACKED", 37, 37, 3, h26Var3);
        nf4 nf4Var39 = new nf4("UINT64_LIST_PACKED", 38, 38, 3, h26Var3);
        nf4 nf4Var40 = new nf4("INT32_LIST_PACKED", 39, 39, 3, h26Var4);
        nf4 nf4Var41 = new nf4("FIXED64_LIST_PACKED", 40, 40, 3, h26Var3);
        nf4 nf4Var42 = new nf4("FIXED32_LIST_PACKED", 41, 41, 3, h26Var4);
        nf4 nf4Var43 = new nf4("BOOL_LIST_PACKED", 42, 42, 3, h26Var5);
        nf4 nf4Var44 = new nf4("UINT32_LIST_PACKED", 43, 43, 3, h26Var4);
        nf4 nf4Var45 = new nf4("ENUM_LIST_PACKED", 44, 44, 3, h26Var9);
        nf4 nf4Var46 = new nf4("SFIXED32_LIST_PACKED", 45, 45, 3, h26Var4);
        nf4 nf4Var47 = new nf4("SFIXED64_LIST_PACKED", 46, 46, 3, h26Var3);
        nf4 nf4Var48 = new nf4("SINT32_LIST_PACKED", 47, 47, 3, h26Var4);
        nf4 nf4Var49 = new nf4("SINT64_LIST_PACKED", 48, 48, 3, h26Var3);
        c = nf4Var49;
        e = new nf4[]{nf4Var, nf4Var2, nf4Var3, nf4Var4, nf4Var5, nf4Var6, nf4Var7, nf4Var8, nf4Var9, nf4Var10, nf4Var11, nf4Var12, nf4Var13, nf4Var14, nf4Var15, nf4Var16, nf4Var17, nf4Var18, nf4Var19, nf4Var20, nf4Var21, nf4Var22, nf4Var23, nf4Var24, nf4Var25, nf4Var26, nf4Var27, nf4Var28, nf4Var29, nf4Var30, nf4Var31, nf4Var32, nf4Var33, nf4Var34, nf4Var35, nf4Var36, nf4Var37, nf4Var38, nf4Var39, nf4Var40, nf4Var41, nf4Var42, nf4Var43, nf4Var44, nf4Var45, nf4Var46, nf4Var47, nf4Var48, nf4Var49, new nf4("GROUP_LIST", 49, 49, 2, h26Var7), new nf4("MAP", 50, 50, 4, h26.VOID)};
        nf4[] values = values();
        d = new nf4[values.length];
        for (nf4 nf4Var50 : values) {
            d[nf4Var50.a] = nf4Var50;
        }
    }

    public nf4(String str, int i, int i2, int i3, h26 h26Var) {
        this.a = i2;
        int F = nu8.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = h26Var.a;
            }
        } else {
            Class cls2 = h26Var.a;
        }
        if (i3 == 1) {
            h26Var.ordinal();
        }
    }

    public static nf4 valueOf(String str) {
        return (nf4) Enum.valueOf(nf4.class, str);
    }

    public static nf4[] values() {
        return (nf4[]) e.clone();
    }
}
