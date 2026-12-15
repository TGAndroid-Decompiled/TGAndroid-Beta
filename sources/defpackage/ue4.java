package defpackage;
public final class ue4 {
    public static final ue4 b;
    public static final ue4 c;
    public static final ue4[] d;
    public static final ue4[] e;
    public final byte a;
    ue4 EF0;

    static {
        t16 t16Var = t16.DOUBLE;
        ue4 ue4Var = new ue4("DOUBLE", 0, 0, 1, t16Var);
        t16 t16Var2 = t16.FLOAT;
        ue4 ue4Var2 = new ue4("FLOAT", 1, 1, 1, t16Var2);
        t16 t16Var3 = t16.LONG;
        ue4 ue4Var3 = new ue4("INT64", 2, 2, 1, t16Var3);
        ue4 ue4Var4 = new ue4("UINT64", 3, 3, 1, t16Var3);
        t16 t16Var4 = t16.INT;
        ue4 ue4Var5 = new ue4("INT32", 4, 4, 1, t16Var4);
        ue4 ue4Var6 = new ue4("FIXED64", 5, 5, 1, t16Var3);
        ue4 ue4Var7 = new ue4("FIXED32", 6, 6, 1, t16Var4);
        t16 t16Var5 = t16.BOOLEAN;
        ue4 ue4Var8 = new ue4("BOOL", 7, 7, 1, t16Var5);
        t16 t16Var6 = t16.STRING;
        ue4 ue4Var9 = new ue4("STRING", 8, 8, 1, t16Var6);
        t16 t16Var7 = t16.MESSAGE;
        ue4 ue4Var10 = new ue4("MESSAGE", 9, 9, 1, t16Var7);
        t16 t16Var8 = t16.BYTE_STRING;
        ue4 ue4Var11 = new ue4("BYTES", 10, 10, 1, t16Var8);
        ue4 ue4Var12 = new ue4("UINT32", 11, 11, 1, t16Var4);
        t16 t16Var9 = t16.ENUM;
        ue4 ue4Var13 = new ue4("ENUM", 12, 12, 1, t16Var9);
        ue4 ue4Var14 = new ue4("SFIXED32", 13, 13, 1, t16Var4);
        ue4 ue4Var15 = new ue4("SFIXED64", 14, 14, 1, t16Var3);
        ue4 ue4Var16 = new ue4("SINT32", 15, 15, 1, t16Var4);
        ue4 ue4Var17 = new ue4("SINT64", 16, 16, 1, t16Var3);
        ue4 ue4Var18 = new ue4("GROUP", 17, 17, 1, t16Var7);
        ue4 ue4Var19 = new ue4("DOUBLE_LIST", 18, 18, 2, t16Var);
        ue4 ue4Var20 = new ue4("FLOAT_LIST", 19, 19, 2, t16Var2);
        ue4 ue4Var21 = new ue4("INT64_LIST", 20, 20, 2, t16Var3);
        ue4 ue4Var22 = new ue4("UINT64_LIST", 21, 21, 2, t16Var3);
        ue4 ue4Var23 = new ue4("INT32_LIST", 22, 22, 2, t16Var4);
        ue4 ue4Var24 = new ue4("FIXED64_LIST", 23, 23, 2, t16Var3);
        ue4 ue4Var25 = new ue4("FIXED32_LIST", 24, 24, 2, t16Var4);
        ue4 ue4Var26 = new ue4("BOOL_LIST", 25, 25, 2, t16Var5);
        ue4 ue4Var27 = new ue4("STRING_LIST", 26, 26, 2, t16Var6);
        ue4 ue4Var28 = new ue4("MESSAGE_LIST", 27, 27, 2, t16Var7);
        ue4 ue4Var29 = new ue4("BYTES_LIST", 28, 28, 2, t16Var8);
        ue4 ue4Var30 = new ue4("UINT32_LIST", 29, 29, 2, t16Var4);
        ue4 ue4Var31 = new ue4("ENUM_LIST", 30, 30, 2, t16Var9);
        ue4 ue4Var32 = new ue4("SFIXED32_LIST", 31, 31, 2, t16Var4);
        ue4 ue4Var33 = new ue4("SFIXED64_LIST", 32, 32, 2, t16Var3);
        ue4 ue4Var34 = new ue4("SINT32_LIST", 33, 33, 2, t16Var4);
        ue4 ue4Var35 = new ue4("SINT64_LIST", 34, 34, 2, t16Var3);
        ue4 ue4Var36 = new ue4("DOUBLE_LIST_PACKED", 35, 35, 3, t16Var);
        b = ue4Var36;
        ue4 ue4Var37 = new ue4("FLOAT_LIST_PACKED", 36, 36, 3, t16Var2);
        ue4 ue4Var38 = new ue4("INT64_LIST_PACKED", 37, 37, 3, t16Var3);
        ue4 ue4Var39 = new ue4("UINT64_LIST_PACKED", 38, 38, 3, t16Var3);
        ue4 ue4Var40 = new ue4("INT32_LIST_PACKED", 39, 39, 3, t16Var4);
        ue4 ue4Var41 = new ue4("FIXED64_LIST_PACKED", 40, 40, 3, t16Var3);
        ue4 ue4Var42 = new ue4("FIXED32_LIST_PACKED", 41, 41, 3, t16Var4);
        ue4 ue4Var43 = new ue4("BOOL_LIST_PACKED", 42, 42, 3, t16Var5);
        ue4 ue4Var44 = new ue4("UINT32_LIST_PACKED", 43, 43, 3, t16Var4);
        ue4 ue4Var45 = new ue4("ENUM_LIST_PACKED", 44, 44, 3, t16Var9);
        ue4 ue4Var46 = new ue4("SFIXED32_LIST_PACKED", 45, 45, 3, t16Var4);
        ue4 ue4Var47 = new ue4("SFIXED64_LIST_PACKED", 46, 46, 3, t16Var3);
        ue4 ue4Var48 = new ue4("SINT32_LIST_PACKED", 47, 47, 3, t16Var4);
        ue4 ue4Var49 = new ue4("SINT64_LIST_PACKED", 48, 48, 3, t16Var3);
        c = ue4Var49;
        e = new ue4[]{ue4Var, ue4Var2, ue4Var3, ue4Var4, ue4Var5, ue4Var6, ue4Var7, ue4Var8, ue4Var9, ue4Var10, ue4Var11, ue4Var12, ue4Var13, ue4Var14, ue4Var15, ue4Var16, ue4Var17, ue4Var18, ue4Var19, ue4Var20, ue4Var21, ue4Var22, ue4Var23, ue4Var24, ue4Var25, ue4Var26, ue4Var27, ue4Var28, ue4Var29, ue4Var30, ue4Var31, ue4Var32, ue4Var33, ue4Var34, ue4Var35, ue4Var36, ue4Var37, ue4Var38, ue4Var39, ue4Var40, ue4Var41, ue4Var42, ue4Var43, ue4Var44, ue4Var45, ue4Var46, ue4Var47, ue4Var48, ue4Var49, new ue4("GROUP_LIST", 49, 49, 2, t16Var7), new ue4("MAP", 50, 50, 4, t16.VOID)};
        ue4[] values = values();
        d = new ue4[values.length];
        for (ue4 ue4Var50 : values) {
            d[ue4Var50.a] = ue4Var50;
        }
    }

    public ue4(String str, int i, int i2, int i3, t16 t16Var) {
        this.a = i2;
        int F = ft8.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = t16Var.a;
            }
        } else {
            Class cls2 = t16Var.a;
        }
        if (i3 == 1) {
            t16Var.ordinal();
        }
    }

    public static ue4 valueOf(String str) {
        return (ue4) Enum.valueOf(ue4.class, str);
    }

    public static ue4[] values() {
        return (ue4[]) e.clone();
    }
}
