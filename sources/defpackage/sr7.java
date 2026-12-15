package defpackage;

import android.util.SparseArray;
public enum sr7 {
    UNKNOWN_MOBILE_SUBTYPE(0),
    GPRS(1),
    EDGE(2),
    UMTS(3),
    CDMA(4),
    EVDO_0(5),
    EVDO_A(6),
    RTT(7),
    HSDPA(8),
    HSUPA(9),
    HSPA(10),
    IDEN(11),
    EVDO_B(12),
    LTE_CA(13),
    TD_SCDMA(14),
    IWLAN(15),
    LTE_CA(16),
    TD_SCDMA(17),
    IWLAN(18),
    LTE_CA(19),
    COMBINED(100);
    
    public static final SparseArray a;

    static {
        sr7 sr7Var;
        sr7 sr7Var2;
        sr7 sr7Var3;
        sr7 sr7Var4;
        sr7 sr7Var5;
        sr7 sr7Var6;
        sr7 sr7Var7;
        sr7 sr7Var8;
        sr7 sr7Var9;
        sr7 sr7Var10;
        sr7 sr7Var11;
        sr7 sr7Var12;
        sr7 sr7Var13;
        sr7 sr7Var14;
        sr7 sr7Var15;
        sr7 sr7Var16;
        sr7 sr7Var17;
        sr7 sr7Var18;
        sr7 sr7Var19;
        sr7 sr7Var20;
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, sr7Var);
        sparseArray.put(1, sr7Var2);
        sparseArray.put(2, sr7Var3);
        sparseArray.put(3, sr7Var4);
        sparseArray.put(4, sr7Var5);
        sparseArray.put(5, sr7Var6);
        sparseArray.put(6, sr7Var7);
        sparseArray.put(7, sr7Var8);
        sparseArray.put(8, sr7Var9);
        sparseArray.put(9, sr7Var10);
        sparseArray.put(10, sr7Var11);
        sparseArray.put(11, sr7Var12);
        sparseArray.put(12, sr7Var13);
        sparseArray.put(13, sr7Var14);
        sparseArray.put(14, sr7Var15);
        sparseArray.put(15, sr7Var16);
        sparseArray.put(16, sr7Var17);
        sparseArray.put(17, sr7Var18);
        sparseArray.put(18, sr7Var19);
        sparseArray.put(19, sr7Var20);
    }

    sr7(int i) {
    }
}
