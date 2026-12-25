package defpackage;
public final class jj4 {
    public static final jj4 b;
    public static final jj4 c;
    public static final jj4[] d;
    public static final jj4[] e;
    public final byte a;
    jj4 EF0;

    static {
        d86 d86Var = d86.DOUBLE;
        jj4 jj4Var = new jj4("DOUBLE", 0, 0, 1, d86Var);
        d86 d86Var2 = d86.FLOAT;
        jj4 jj4Var2 = new jj4("FLOAT", 1, 1, 1, d86Var2);
        d86 d86Var3 = d86.LONG;
        jj4 jj4Var3 = new jj4("INT64", 2, 2, 1, d86Var3);
        jj4 jj4Var4 = new jj4("UINT64", 3, 3, 1, d86Var3);
        d86 d86Var4 = d86.INT;
        jj4 jj4Var5 = new jj4("INT32", 4, 4, 1, d86Var4);
        jj4 jj4Var6 = new jj4("FIXED64", 5, 5, 1, d86Var3);
        jj4 jj4Var7 = new jj4("FIXED32", 6, 6, 1, d86Var4);
        d86 d86Var5 = d86.BOOLEAN;
        jj4 jj4Var8 = new jj4("BOOL", 7, 7, 1, d86Var5);
        d86 d86Var6 = d86.STRING;
        jj4 jj4Var9 = new jj4("STRING", 8, 8, 1, d86Var6);
        d86 d86Var7 = d86.MESSAGE;
        jj4 jj4Var10 = new jj4("MESSAGE", 9, 9, 1, d86Var7);
        d86 d86Var8 = d86.BYTE_STRING;
        jj4 jj4Var11 = new jj4("BYTES", 10, 10, 1, d86Var8);
        jj4 jj4Var12 = new jj4("UINT32", 11, 11, 1, d86Var4);
        d86 d86Var9 = d86.ENUM;
        jj4 jj4Var13 = new jj4("ENUM", 12, 12, 1, d86Var9);
        jj4 jj4Var14 = new jj4("SFIXED32", 13, 13, 1, d86Var4);
        jj4 jj4Var15 = new jj4("SFIXED64", 14, 14, 1, d86Var3);
        jj4 jj4Var16 = new jj4("SINT32", 15, 15, 1, d86Var4);
        jj4 jj4Var17 = new jj4("SINT64", 16, 16, 1, d86Var3);
        jj4 jj4Var18 = new jj4("GROUP", 17, 17, 1, d86Var7);
        jj4 jj4Var19 = new jj4("DOUBLE_LIST", 18, 18, 2, d86Var);
        jj4 jj4Var20 = new jj4("FLOAT_LIST", 19, 19, 2, d86Var2);
        jj4 jj4Var21 = new jj4("INT64_LIST", 20, 20, 2, d86Var3);
        jj4 jj4Var22 = new jj4("UINT64_LIST", 21, 21, 2, d86Var3);
        jj4 jj4Var23 = new jj4("INT32_LIST", 22, 22, 2, d86Var4);
        jj4 jj4Var24 = new jj4("FIXED64_LIST", 23, 23, 2, d86Var3);
        jj4 jj4Var25 = new jj4("FIXED32_LIST", 24, 24, 2, d86Var4);
        jj4 jj4Var26 = new jj4("BOOL_LIST", 25, 25, 2, d86Var5);
        jj4 jj4Var27 = new jj4("STRING_LIST", 26, 26, 2, d86Var6);
        jj4 jj4Var28 = new jj4("MESSAGE_LIST", 27, 27, 2, d86Var7);
        jj4 jj4Var29 = new jj4("BYTES_LIST", 28, 28, 2, d86Var8);
        jj4 jj4Var30 = new jj4("UINT32_LIST", 29, 29, 2, d86Var4);
        jj4 jj4Var31 = new jj4("ENUM_LIST", 30, 30, 2, d86Var9);
        jj4 jj4Var32 = new jj4("SFIXED32_LIST", 31, 31, 2, d86Var4);
        jj4 jj4Var33 = new jj4("SFIXED64_LIST", 32, 32, 2, d86Var3);
        jj4 jj4Var34 = new jj4("SINT32_LIST", 33, 33, 2, d86Var4);
        jj4 jj4Var35 = new jj4("SINT64_LIST", 34, 34, 2, d86Var3);
        jj4 jj4Var36 = new jj4("DOUBLE_LIST_PACKED", 35, 35, 3, d86Var);
        b = jj4Var36;
        jj4 jj4Var37 = new jj4("FLOAT_LIST_PACKED", 36, 36, 3, d86Var2);
        jj4 jj4Var38 = new jj4("INT64_LIST_PACKED", 37, 37, 3, d86Var3);
        jj4 jj4Var39 = new jj4("UINT64_LIST_PACKED", 38, 38, 3, d86Var3);
        jj4 jj4Var40 = new jj4("INT32_LIST_PACKED", 39, 39, 3, d86Var4);
        jj4 jj4Var41 = new jj4("FIXED64_LIST_PACKED", 40, 40, 3, d86Var3);
        jj4 jj4Var42 = new jj4("FIXED32_LIST_PACKED", 41, 41, 3, d86Var4);
        jj4 jj4Var43 = new jj4("BOOL_LIST_PACKED", 42, 42, 3, d86Var5);
        jj4 jj4Var44 = new jj4("UINT32_LIST_PACKED", 43, 43, 3, d86Var4);
        jj4 jj4Var45 = new jj4("ENUM_LIST_PACKED", 44, 44, 3, d86Var9);
        jj4 jj4Var46 = new jj4("SFIXED32_LIST_PACKED", 45, 45, 3, d86Var4);
        jj4 jj4Var47 = new jj4("SFIXED64_LIST_PACKED", 46, 46, 3, d86Var3);
        jj4 jj4Var48 = new jj4("SINT32_LIST_PACKED", 47, 47, 3, d86Var4);
        jj4 jj4Var49 = new jj4("SINT64_LIST_PACKED", 48, 48, 3, d86Var3);
        c = jj4Var49;
        e = new jj4[]{jj4Var, jj4Var2, jj4Var3, jj4Var4, jj4Var5, jj4Var6, jj4Var7, jj4Var8, jj4Var9, jj4Var10, jj4Var11, jj4Var12, jj4Var13, jj4Var14, jj4Var15, jj4Var16, jj4Var17, jj4Var18, jj4Var19, jj4Var20, jj4Var21, jj4Var22, jj4Var23, jj4Var24, jj4Var25, jj4Var26, jj4Var27, jj4Var28, jj4Var29, jj4Var30, jj4Var31, jj4Var32, jj4Var33, jj4Var34, jj4Var35, jj4Var36, jj4Var37, jj4Var38, jj4Var39, jj4Var40, jj4Var41, jj4Var42, jj4Var43, jj4Var44, jj4Var45, jj4Var46, jj4Var47, jj4Var48, jj4Var49, new jj4("GROUP_LIST", 49, 49, 2, d86Var7), new jj4("MAP", 50, 50, 4, d86.VOID)};
        jj4[] values = values();
        d = new jj4[values.length];
        for (jj4 jj4Var50 : values) {
            d[jj4Var50.a] = jj4Var50;
        }
    }

    public jj4(String str, int i, int i2, int i3, d86 d86Var) {
        this.a = i2;
        int F = k09.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = d86Var.a;
            }
        } else {
            Class cls2 = d86Var.a;
        }
        if (i3 == 1) {
            d86Var.ordinal();
        }
    }

    public static jj4 valueOf(String str) {
        return (jj4) Enum.valueOf(jj4.class, str);
    }

    public static jj4[] values() {
        return (jj4[]) e.clone();
    }
}
