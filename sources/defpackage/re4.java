package defpackage;
public final class re4 {
    public static final re4 b;
    public static final re4 c;
    public static final re4[] d;
    public static final re4[] e;
    public final byte a;
    re4 EF0;

    static {
        o16 o16Var = o16.DOUBLE;
        re4 re4Var = new re4("DOUBLE", 0, 0, 1, o16Var);
        o16 o16Var2 = o16.FLOAT;
        re4 re4Var2 = new re4("FLOAT", 1, 1, 1, o16Var2);
        o16 o16Var3 = o16.LONG;
        re4 re4Var3 = new re4("INT64", 2, 2, 1, o16Var3);
        re4 re4Var4 = new re4("UINT64", 3, 3, 1, o16Var3);
        o16 o16Var4 = o16.INT;
        re4 re4Var5 = new re4("INT32", 4, 4, 1, o16Var4);
        re4 re4Var6 = new re4("FIXED64", 5, 5, 1, o16Var3);
        re4 re4Var7 = new re4("FIXED32", 6, 6, 1, o16Var4);
        o16 o16Var5 = o16.BOOLEAN;
        re4 re4Var8 = new re4("BOOL", 7, 7, 1, o16Var5);
        o16 o16Var6 = o16.STRING;
        re4 re4Var9 = new re4("STRING", 8, 8, 1, o16Var6);
        o16 o16Var7 = o16.MESSAGE;
        re4 re4Var10 = new re4("MESSAGE", 9, 9, 1, o16Var7);
        o16 o16Var8 = o16.BYTE_STRING;
        re4 re4Var11 = new re4("BYTES", 10, 10, 1, o16Var8);
        re4 re4Var12 = new re4("UINT32", 11, 11, 1, o16Var4);
        o16 o16Var9 = o16.ENUM;
        re4 re4Var13 = new re4("ENUM", 12, 12, 1, o16Var9);
        re4 re4Var14 = new re4("SFIXED32", 13, 13, 1, o16Var4);
        re4 re4Var15 = new re4("SFIXED64", 14, 14, 1, o16Var3);
        re4 re4Var16 = new re4("SINT32", 15, 15, 1, o16Var4);
        re4 re4Var17 = new re4("SINT64", 16, 16, 1, o16Var3);
        re4 re4Var18 = new re4("GROUP", 17, 17, 1, o16Var7);
        re4 re4Var19 = new re4("DOUBLE_LIST", 18, 18, 2, o16Var);
        re4 re4Var20 = new re4("FLOAT_LIST", 19, 19, 2, o16Var2);
        re4 re4Var21 = new re4("INT64_LIST", 20, 20, 2, o16Var3);
        re4 re4Var22 = new re4("UINT64_LIST", 21, 21, 2, o16Var3);
        re4 re4Var23 = new re4("INT32_LIST", 22, 22, 2, o16Var4);
        re4 re4Var24 = new re4("FIXED64_LIST", 23, 23, 2, o16Var3);
        re4 re4Var25 = new re4("FIXED32_LIST", 24, 24, 2, o16Var4);
        re4 re4Var26 = new re4("BOOL_LIST", 25, 25, 2, o16Var5);
        re4 re4Var27 = new re4("STRING_LIST", 26, 26, 2, o16Var6);
        re4 re4Var28 = new re4("MESSAGE_LIST", 27, 27, 2, o16Var7);
        re4 re4Var29 = new re4("BYTES_LIST", 28, 28, 2, o16Var8);
        re4 re4Var30 = new re4("UINT32_LIST", 29, 29, 2, o16Var4);
        re4 re4Var31 = new re4("ENUM_LIST", 30, 30, 2, o16Var9);
        re4 re4Var32 = new re4("SFIXED32_LIST", 31, 31, 2, o16Var4);
        re4 re4Var33 = new re4("SFIXED64_LIST", 32, 32, 2, o16Var3);
        re4 re4Var34 = new re4("SINT32_LIST", 33, 33, 2, o16Var4);
        re4 re4Var35 = new re4("SINT64_LIST", 34, 34, 2, o16Var3);
        re4 re4Var36 = new re4("DOUBLE_LIST_PACKED", 35, 35, 3, o16Var);
        b = re4Var36;
        re4 re4Var37 = new re4("FLOAT_LIST_PACKED", 36, 36, 3, o16Var2);
        re4 re4Var38 = new re4("INT64_LIST_PACKED", 37, 37, 3, o16Var3);
        re4 re4Var39 = new re4("UINT64_LIST_PACKED", 38, 38, 3, o16Var3);
        re4 re4Var40 = new re4("INT32_LIST_PACKED", 39, 39, 3, o16Var4);
        re4 re4Var41 = new re4("FIXED64_LIST_PACKED", 40, 40, 3, o16Var3);
        re4 re4Var42 = new re4("FIXED32_LIST_PACKED", 41, 41, 3, o16Var4);
        re4 re4Var43 = new re4("BOOL_LIST_PACKED", 42, 42, 3, o16Var5);
        re4 re4Var44 = new re4("UINT32_LIST_PACKED", 43, 43, 3, o16Var4);
        re4 re4Var45 = new re4("ENUM_LIST_PACKED", 44, 44, 3, o16Var9);
        re4 re4Var46 = new re4("SFIXED32_LIST_PACKED", 45, 45, 3, o16Var4);
        re4 re4Var47 = new re4("SFIXED64_LIST_PACKED", 46, 46, 3, o16Var3);
        re4 re4Var48 = new re4("SINT32_LIST_PACKED", 47, 47, 3, o16Var4);
        re4 re4Var49 = new re4("SINT64_LIST_PACKED", 48, 48, 3, o16Var3);
        c = re4Var49;
        e = new re4[]{re4Var, re4Var2, re4Var3, re4Var4, re4Var5, re4Var6, re4Var7, re4Var8, re4Var9, re4Var10, re4Var11, re4Var12, re4Var13, re4Var14, re4Var15, re4Var16, re4Var17, re4Var18, re4Var19, re4Var20, re4Var21, re4Var22, re4Var23, re4Var24, re4Var25, re4Var26, re4Var27, re4Var28, re4Var29, re4Var30, re4Var31, re4Var32, re4Var33, re4Var34, re4Var35, re4Var36, re4Var37, re4Var38, re4Var39, re4Var40, re4Var41, re4Var42, re4Var43, re4Var44, re4Var45, re4Var46, re4Var47, re4Var48, re4Var49, new re4("GROUP_LIST", 49, 49, 2, o16Var7), new re4("MAP", 50, 50, 4, o16.VOID)};
        re4[] values = values();
        d = new re4[values.length];
        for (re4 re4Var50 : values) {
            d[re4Var50.a] = re4Var50;
        }
    }

    public re4(String str, int i, int i2, int i3, o16 o16Var) {
        this.a = i2;
        int F = zs8.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = o16Var.a;
            }
        } else {
            Class cls2 = o16Var.a;
        }
        if (i3 == 1) {
            o16Var.ordinal();
        }
    }

    public static re4 valueOf(String str) {
        return (re4) Enum.valueOf(re4.class, str);
    }

    public static re4[] values() {
        return (re4[]) e.clone();
    }
}
