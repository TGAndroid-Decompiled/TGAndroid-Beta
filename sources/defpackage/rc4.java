package defpackage;
public final class rc4 {
    public static final rc4 b;
    public static final rc4 c;
    public static final rc4[] d;
    public static final rc4[] e;
    public final byte a;
    rc4 EF0;

    static {
        fy5 fy5Var = fy5.DOUBLE;
        rc4 rc4Var = new rc4("DOUBLE", 0, 0, 1, fy5Var);
        fy5 fy5Var2 = fy5.FLOAT;
        rc4 rc4Var2 = new rc4("FLOAT", 1, 1, 1, fy5Var2);
        fy5 fy5Var3 = fy5.LONG;
        rc4 rc4Var3 = new rc4("INT64", 2, 2, 1, fy5Var3);
        rc4 rc4Var4 = new rc4("UINT64", 3, 3, 1, fy5Var3);
        fy5 fy5Var4 = fy5.INT;
        rc4 rc4Var5 = new rc4("INT32", 4, 4, 1, fy5Var4);
        rc4 rc4Var6 = new rc4("FIXED64", 5, 5, 1, fy5Var3);
        rc4 rc4Var7 = new rc4("FIXED32", 6, 6, 1, fy5Var4);
        fy5 fy5Var5 = fy5.BOOLEAN;
        rc4 rc4Var8 = new rc4("BOOL", 7, 7, 1, fy5Var5);
        fy5 fy5Var6 = fy5.STRING;
        rc4 rc4Var9 = new rc4("STRING", 8, 8, 1, fy5Var6);
        fy5 fy5Var7 = fy5.MESSAGE;
        rc4 rc4Var10 = new rc4("MESSAGE", 9, 9, 1, fy5Var7);
        fy5 fy5Var8 = fy5.BYTE_STRING;
        rc4 rc4Var11 = new rc4("BYTES", 10, 10, 1, fy5Var8);
        rc4 rc4Var12 = new rc4("UINT32", 11, 11, 1, fy5Var4);
        fy5 fy5Var9 = fy5.ENUM;
        rc4 rc4Var13 = new rc4("ENUM", 12, 12, 1, fy5Var9);
        rc4 rc4Var14 = new rc4("SFIXED32", 13, 13, 1, fy5Var4);
        rc4 rc4Var15 = new rc4("SFIXED64", 14, 14, 1, fy5Var3);
        rc4 rc4Var16 = new rc4("SINT32", 15, 15, 1, fy5Var4);
        rc4 rc4Var17 = new rc4("SINT64", 16, 16, 1, fy5Var3);
        rc4 rc4Var18 = new rc4("GROUP", 17, 17, 1, fy5Var7);
        rc4 rc4Var19 = new rc4("DOUBLE_LIST", 18, 18, 2, fy5Var);
        rc4 rc4Var20 = new rc4("FLOAT_LIST", 19, 19, 2, fy5Var2);
        rc4 rc4Var21 = new rc4("INT64_LIST", 20, 20, 2, fy5Var3);
        rc4 rc4Var22 = new rc4("UINT64_LIST", 21, 21, 2, fy5Var3);
        rc4 rc4Var23 = new rc4("INT32_LIST", 22, 22, 2, fy5Var4);
        rc4 rc4Var24 = new rc4("FIXED64_LIST", 23, 23, 2, fy5Var3);
        rc4 rc4Var25 = new rc4("FIXED32_LIST", 24, 24, 2, fy5Var4);
        rc4 rc4Var26 = new rc4("BOOL_LIST", 25, 25, 2, fy5Var5);
        rc4 rc4Var27 = new rc4("STRING_LIST", 26, 26, 2, fy5Var6);
        rc4 rc4Var28 = new rc4("MESSAGE_LIST", 27, 27, 2, fy5Var7);
        rc4 rc4Var29 = new rc4("BYTES_LIST", 28, 28, 2, fy5Var8);
        rc4 rc4Var30 = new rc4("UINT32_LIST", 29, 29, 2, fy5Var4);
        rc4 rc4Var31 = new rc4("ENUM_LIST", 30, 30, 2, fy5Var9);
        rc4 rc4Var32 = new rc4("SFIXED32_LIST", 31, 31, 2, fy5Var4);
        rc4 rc4Var33 = new rc4("SFIXED64_LIST", 32, 32, 2, fy5Var3);
        rc4 rc4Var34 = new rc4("SINT32_LIST", 33, 33, 2, fy5Var4);
        rc4 rc4Var35 = new rc4("SINT64_LIST", 34, 34, 2, fy5Var3);
        rc4 rc4Var36 = new rc4("DOUBLE_LIST_PACKED", 35, 35, 3, fy5Var);
        b = rc4Var36;
        rc4 rc4Var37 = new rc4("FLOAT_LIST_PACKED", 36, 36, 3, fy5Var2);
        rc4 rc4Var38 = new rc4("INT64_LIST_PACKED", 37, 37, 3, fy5Var3);
        rc4 rc4Var39 = new rc4("UINT64_LIST_PACKED", 38, 38, 3, fy5Var3);
        rc4 rc4Var40 = new rc4("INT32_LIST_PACKED", 39, 39, 3, fy5Var4);
        rc4 rc4Var41 = new rc4("FIXED64_LIST_PACKED", 40, 40, 3, fy5Var3);
        rc4 rc4Var42 = new rc4("FIXED32_LIST_PACKED", 41, 41, 3, fy5Var4);
        rc4 rc4Var43 = new rc4("BOOL_LIST_PACKED", 42, 42, 3, fy5Var5);
        rc4 rc4Var44 = new rc4("UINT32_LIST_PACKED", 43, 43, 3, fy5Var4);
        rc4 rc4Var45 = new rc4("ENUM_LIST_PACKED", 44, 44, 3, fy5Var9);
        rc4 rc4Var46 = new rc4("SFIXED32_LIST_PACKED", 45, 45, 3, fy5Var4);
        rc4 rc4Var47 = new rc4("SFIXED64_LIST_PACKED", 46, 46, 3, fy5Var3);
        rc4 rc4Var48 = new rc4("SINT32_LIST_PACKED", 47, 47, 3, fy5Var4);
        rc4 rc4Var49 = new rc4("SINT64_LIST_PACKED", 48, 48, 3, fy5Var3);
        c = rc4Var49;
        e = new rc4[]{rc4Var, rc4Var2, rc4Var3, rc4Var4, rc4Var5, rc4Var6, rc4Var7, rc4Var8, rc4Var9, rc4Var10, rc4Var11, rc4Var12, rc4Var13, rc4Var14, rc4Var15, rc4Var16, rc4Var17, rc4Var18, rc4Var19, rc4Var20, rc4Var21, rc4Var22, rc4Var23, rc4Var24, rc4Var25, rc4Var26, rc4Var27, rc4Var28, rc4Var29, rc4Var30, rc4Var31, rc4Var32, rc4Var33, rc4Var34, rc4Var35, rc4Var36, rc4Var37, rc4Var38, rc4Var39, rc4Var40, rc4Var41, rc4Var42, rc4Var43, rc4Var44, rc4Var45, rc4Var46, rc4Var47, rc4Var48, rc4Var49, new rc4("GROUP_LIST", 49, 49, 2, fy5Var7), new rc4("MAP", 50, 50, 4, fy5.VOID)};
        rc4[] values = values();
        d = new rc4[values.length];
        for (rc4 rc4Var50 : values) {
            d[rc4Var50.a] = rc4Var50;
        }
    }

    public rc4(String str, int i, int i2, int i3, fy5 fy5Var) {
        this.a = i2;
        int F = vo8.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = fy5Var.a;
            }
        } else {
            Class cls2 = fy5Var.a;
        }
        if (i3 == 1) {
            fy5Var.ordinal();
        }
    }

    public static rc4 valueOf(String str) {
        return (rc4) Enum.valueOf(rc4.class, str);
    }

    public static rc4[] values() {
        return (rc4[]) e.clone();
    }
}
