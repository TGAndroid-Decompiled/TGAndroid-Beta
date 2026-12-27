package defpackage;
public final class ej4 {
    public static final ej4 b;
    public static final ej4 c;
    public static final ej4[] d;
    public static final ej4[] e;
    public final byte a;
    ej4 EF0;

    static {
        y76 y76Var = y76.DOUBLE;
        ej4 ej4Var = new ej4("DOUBLE", 0, 0, 1, y76Var);
        y76 y76Var2 = y76.FLOAT;
        ej4 ej4Var2 = new ej4("FLOAT", 1, 1, 1, y76Var2);
        y76 y76Var3 = y76.LONG;
        ej4 ej4Var3 = new ej4("INT64", 2, 2, 1, y76Var3);
        ej4 ej4Var4 = new ej4("UINT64", 3, 3, 1, y76Var3);
        y76 y76Var4 = y76.INT;
        ej4 ej4Var5 = new ej4("INT32", 4, 4, 1, y76Var4);
        ej4 ej4Var6 = new ej4("FIXED64", 5, 5, 1, y76Var3);
        ej4 ej4Var7 = new ej4("FIXED32", 6, 6, 1, y76Var4);
        y76 y76Var5 = y76.BOOLEAN;
        ej4 ej4Var8 = new ej4("BOOL", 7, 7, 1, y76Var5);
        y76 y76Var6 = y76.STRING;
        ej4 ej4Var9 = new ej4("STRING", 8, 8, 1, y76Var6);
        y76 y76Var7 = y76.MESSAGE;
        ej4 ej4Var10 = new ej4("MESSAGE", 9, 9, 1, y76Var7);
        y76 y76Var8 = y76.BYTE_STRING;
        ej4 ej4Var11 = new ej4("BYTES", 10, 10, 1, y76Var8);
        ej4 ej4Var12 = new ej4("UINT32", 11, 11, 1, y76Var4);
        y76 y76Var9 = y76.ENUM;
        ej4 ej4Var13 = new ej4("ENUM", 12, 12, 1, y76Var9);
        ej4 ej4Var14 = new ej4("SFIXED32", 13, 13, 1, y76Var4);
        ej4 ej4Var15 = new ej4("SFIXED64", 14, 14, 1, y76Var3);
        ej4 ej4Var16 = new ej4("SINT32", 15, 15, 1, y76Var4);
        ej4 ej4Var17 = new ej4("SINT64", 16, 16, 1, y76Var3);
        ej4 ej4Var18 = new ej4("GROUP", 17, 17, 1, y76Var7);
        ej4 ej4Var19 = new ej4("DOUBLE_LIST", 18, 18, 2, y76Var);
        ej4 ej4Var20 = new ej4("FLOAT_LIST", 19, 19, 2, y76Var2);
        ej4 ej4Var21 = new ej4("INT64_LIST", 20, 20, 2, y76Var3);
        ej4 ej4Var22 = new ej4("UINT64_LIST", 21, 21, 2, y76Var3);
        ej4 ej4Var23 = new ej4("INT32_LIST", 22, 22, 2, y76Var4);
        ej4 ej4Var24 = new ej4("FIXED64_LIST", 23, 23, 2, y76Var3);
        ej4 ej4Var25 = new ej4("FIXED32_LIST", 24, 24, 2, y76Var4);
        ej4 ej4Var26 = new ej4("BOOL_LIST", 25, 25, 2, y76Var5);
        ej4 ej4Var27 = new ej4("STRING_LIST", 26, 26, 2, y76Var6);
        ej4 ej4Var28 = new ej4("MESSAGE_LIST", 27, 27, 2, y76Var7);
        ej4 ej4Var29 = new ej4("BYTES_LIST", 28, 28, 2, y76Var8);
        ej4 ej4Var30 = new ej4("UINT32_LIST", 29, 29, 2, y76Var4);
        ej4 ej4Var31 = new ej4("ENUM_LIST", 30, 30, 2, y76Var9);
        ej4 ej4Var32 = new ej4("SFIXED32_LIST", 31, 31, 2, y76Var4);
        ej4 ej4Var33 = new ej4("SFIXED64_LIST", 32, 32, 2, y76Var3);
        ej4 ej4Var34 = new ej4("SINT32_LIST", 33, 33, 2, y76Var4);
        ej4 ej4Var35 = new ej4("SINT64_LIST", 34, 34, 2, y76Var3);
        ej4 ej4Var36 = new ej4("DOUBLE_LIST_PACKED", 35, 35, 3, y76Var);
        b = ej4Var36;
        ej4 ej4Var37 = new ej4("FLOAT_LIST_PACKED", 36, 36, 3, y76Var2);
        ej4 ej4Var38 = new ej4("INT64_LIST_PACKED", 37, 37, 3, y76Var3);
        ej4 ej4Var39 = new ej4("UINT64_LIST_PACKED", 38, 38, 3, y76Var3);
        ej4 ej4Var40 = new ej4("INT32_LIST_PACKED", 39, 39, 3, y76Var4);
        ej4 ej4Var41 = new ej4("FIXED64_LIST_PACKED", 40, 40, 3, y76Var3);
        ej4 ej4Var42 = new ej4("FIXED32_LIST_PACKED", 41, 41, 3, y76Var4);
        ej4 ej4Var43 = new ej4("BOOL_LIST_PACKED", 42, 42, 3, y76Var5);
        ej4 ej4Var44 = new ej4("UINT32_LIST_PACKED", 43, 43, 3, y76Var4);
        ej4 ej4Var45 = new ej4("ENUM_LIST_PACKED", 44, 44, 3, y76Var9);
        ej4 ej4Var46 = new ej4("SFIXED32_LIST_PACKED", 45, 45, 3, y76Var4);
        ej4 ej4Var47 = new ej4("SFIXED64_LIST_PACKED", 46, 46, 3, y76Var3);
        ej4 ej4Var48 = new ej4("SINT32_LIST_PACKED", 47, 47, 3, y76Var4);
        ej4 ej4Var49 = new ej4("SINT64_LIST_PACKED", 48, 48, 3, y76Var3);
        c = ej4Var49;
        e = new ej4[]{ej4Var, ej4Var2, ej4Var3, ej4Var4, ej4Var5, ej4Var6, ej4Var7, ej4Var8, ej4Var9, ej4Var10, ej4Var11, ej4Var12, ej4Var13, ej4Var14, ej4Var15, ej4Var16, ej4Var17, ej4Var18, ej4Var19, ej4Var20, ej4Var21, ej4Var22, ej4Var23, ej4Var24, ej4Var25, ej4Var26, ej4Var27, ej4Var28, ej4Var29, ej4Var30, ej4Var31, ej4Var32, ej4Var33, ej4Var34, ej4Var35, ej4Var36, ej4Var37, ej4Var38, ej4Var39, ej4Var40, ej4Var41, ej4Var42, ej4Var43, ej4Var44, ej4Var45, ej4Var46, ej4Var47, ej4Var48, ej4Var49, new ej4("GROUP_LIST", 49, 49, 2, y76Var7), new ej4("MAP", 50, 50, 4, y76.VOID)};
        ej4[] values = values();
        d = new ej4[values.length];
        for (ej4 ej4Var50 : values) {
            d[ej4Var50.a] = ej4Var50;
        }
    }

    public ej4(String str, int i, int i2, int i3, y76 y76Var) {
        this.a = i2;
        int F = g19.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = y76Var.a;
            }
        } else {
            Class cls2 = y76Var.a;
        }
        if (i3 == 1) {
            y76Var.ordinal();
        }
    }

    public static ej4 valueOf(String str) {
        return (ej4) Enum.valueOf(ej4.class, str);
    }

    public static ej4[] values() {
        return (ej4[]) e.clone();
    }
}
