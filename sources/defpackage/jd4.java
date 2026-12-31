package defpackage;
public final class jd4 {
    public static final jd4 b;
    public static final jd4 c;
    public static final jd4[] d;
    public static final jd4[] e;
    public final byte a;
    jd4 EF0;

    static {
        wy5 wy5Var = wy5.DOUBLE;
        jd4 jd4Var = new jd4("DOUBLE", 0, 0, 1, wy5Var);
        wy5 wy5Var2 = wy5.FLOAT;
        jd4 jd4Var2 = new jd4("FLOAT", 1, 1, 1, wy5Var2);
        wy5 wy5Var3 = wy5.LONG;
        jd4 jd4Var3 = new jd4("INT64", 2, 2, 1, wy5Var3);
        jd4 jd4Var4 = new jd4("UINT64", 3, 3, 1, wy5Var3);
        wy5 wy5Var4 = wy5.INT;
        jd4 jd4Var5 = new jd4("INT32", 4, 4, 1, wy5Var4);
        jd4 jd4Var6 = new jd4("FIXED64", 5, 5, 1, wy5Var3);
        jd4 jd4Var7 = new jd4("FIXED32", 6, 6, 1, wy5Var4);
        wy5 wy5Var5 = wy5.BOOLEAN;
        jd4 jd4Var8 = new jd4("BOOL", 7, 7, 1, wy5Var5);
        wy5 wy5Var6 = wy5.STRING;
        jd4 jd4Var9 = new jd4("STRING", 8, 8, 1, wy5Var6);
        wy5 wy5Var7 = wy5.MESSAGE;
        jd4 jd4Var10 = new jd4("MESSAGE", 9, 9, 1, wy5Var7);
        wy5 wy5Var8 = wy5.BYTE_STRING;
        jd4 jd4Var11 = new jd4("BYTES", 10, 10, 1, wy5Var8);
        jd4 jd4Var12 = new jd4("UINT32", 11, 11, 1, wy5Var4);
        wy5 wy5Var9 = wy5.ENUM;
        jd4 jd4Var13 = new jd4("ENUM", 12, 12, 1, wy5Var9);
        jd4 jd4Var14 = new jd4("SFIXED32", 13, 13, 1, wy5Var4);
        jd4 jd4Var15 = new jd4("SFIXED64", 14, 14, 1, wy5Var3);
        jd4 jd4Var16 = new jd4("SINT32", 15, 15, 1, wy5Var4);
        jd4 jd4Var17 = new jd4("SINT64", 16, 16, 1, wy5Var3);
        jd4 jd4Var18 = new jd4("GROUP", 17, 17, 1, wy5Var7);
        jd4 jd4Var19 = new jd4("DOUBLE_LIST", 18, 18, 2, wy5Var);
        jd4 jd4Var20 = new jd4("FLOAT_LIST", 19, 19, 2, wy5Var2);
        jd4 jd4Var21 = new jd4("INT64_LIST", 20, 20, 2, wy5Var3);
        jd4 jd4Var22 = new jd4("UINT64_LIST", 21, 21, 2, wy5Var3);
        jd4 jd4Var23 = new jd4("INT32_LIST", 22, 22, 2, wy5Var4);
        jd4 jd4Var24 = new jd4("FIXED64_LIST", 23, 23, 2, wy5Var3);
        jd4 jd4Var25 = new jd4("FIXED32_LIST", 24, 24, 2, wy5Var4);
        jd4 jd4Var26 = new jd4("BOOL_LIST", 25, 25, 2, wy5Var5);
        jd4 jd4Var27 = new jd4("STRING_LIST", 26, 26, 2, wy5Var6);
        jd4 jd4Var28 = new jd4("MESSAGE_LIST", 27, 27, 2, wy5Var7);
        jd4 jd4Var29 = new jd4("BYTES_LIST", 28, 28, 2, wy5Var8);
        jd4 jd4Var30 = new jd4("UINT32_LIST", 29, 29, 2, wy5Var4);
        jd4 jd4Var31 = new jd4("ENUM_LIST", 30, 30, 2, wy5Var9);
        jd4 jd4Var32 = new jd4("SFIXED32_LIST", 31, 31, 2, wy5Var4);
        jd4 jd4Var33 = new jd4("SFIXED64_LIST", 32, 32, 2, wy5Var3);
        jd4 jd4Var34 = new jd4("SINT32_LIST", 33, 33, 2, wy5Var4);
        jd4 jd4Var35 = new jd4("SINT64_LIST", 34, 34, 2, wy5Var3);
        jd4 jd4Var36 = new jd4("DOUBLE_LIST_PACKED", 35, 35, 3, wy5Var);
        b = jd4Var36;
        jd4 jd4Var37 = new jd4("FLOAT_LIST_PACKED", 36, 36, 3, wy5Var2);
        jd4 jd4Var38 = new jd4("INT64_LIST_PACKED", 37, 37, 3, wy5Var3);
        jd4 jd4Var39 = new jd4("UINT64_LIST_PACKED", 38, 38, 3, wy5Var3);
        jd4 jd4Var40 = new jd4("INT32_LIST_PACKED", 39, 39, 3, wy5Var4);
        jd4 jd4Var41 = new jd4("FIXED64_LIST_PACKED", 40, 40, 3, wy5Var3);
        jd4 jd4Var42 = new jd4("FIXED32_LIST_PACKED", 41, 41, 3, wy5Var4);
        jd4 jd4Var43 = new jd4("BOOL_LIST_PACKED", 42, 42, 3, wy5Var5);
        jd4 jd4Var44 = new jd4("UINT32_LIST_PACKED", 43, 43, 3, wy5Var4);
        jd4 jd4Var45 = new jd4("ENUM_LIST_PACKED", 44, 44, 3, wy5Var9);
        jd4 jd4Var46 = new jd4("SFIXED32_LIST_PACKED", 45, 45, 3, wy5Var4);
        jd4 jd4Var47 = new jd4("SFIXED64_LIST_PACKED", 46, 46, 3, wy5Var3);
        jd4 jd4Var48 = new jd4("SINT32_LIST_PACKED", 47, 47, 3, wy5Var4);
        jd4 jd4Var49 = new jd4("SINT64_LIST_PACKED", 48, 48, 3, wy5Var3);
        c = jd4Var49;
        e = new jd4[]{jd4Var, jd4Var2, jd4Var3, jd4Var4, jd4Var5, jd4Var6, jd4Var7, jd4Var8, jd4Var9, jd4Var10, jd4Var11, jd4Var12, jd4Var13, jd4Var14, jd4Var15, jd4Var16, jd4Var17, jd4Var18, jd4Var19, jd4Var20, jd4Var21, jd4Var22, jd4Var23, jd4Var24, jd4Var25, jd4Var26, jd4Var27, jd4Var28, jd4Var29, jd4Var30, jd4Var31, jd4Var32, jd4Var33, jd4Var34, jd4Var35, jd4Var36, jd4Var37, jd4Var38, jd4Var39, jd4Var40, jd4Var41, jd4Var42, jd4Var43, jd4Var44, jd4Var45, jd4Var46, jd4Var47, jd4Var48, jd4Var49, new jd4("GROUP_LIST", 49, 49, 2, wy5Var7), new jd4("MAP", 50, 50, 4, wy5.VOID)};
        jd4[] values = values();
        d = new jd4[values.length];
        for (jd4 jd4Var50 : values) {
            d[jd4Var50.a] = jd4Var50;
        }
    }

    public jd4(String str, int i, int i2, int i3, wy5 wy5Var) {
        this.a = i2;
        int F = qp8.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = wy5Var.a;
            }
        } else {
            Class cls2 = wy5Var.a;
        }
        if (i3 == 1) {
            wy5Var.ordinal();
        }
    }

    public static jd4 valueOf(String str) {
        return (jd4) Enum.valueOf(jd4.class, str);
    }

    public static jd4[] values() {
        return (jd4[]) e.clone();
    }
}
