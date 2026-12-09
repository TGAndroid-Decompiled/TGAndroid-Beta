package defpackage;

import android.util.SparseArray;
public enum gr7 {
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
        gr7 gr7Var;
        gr7 gr7Var2;
        gr7 gr7Var3;
        gr7 gr7Var4;
        gr7 gr7Var5;
        gr7 gr7Var6;
        gr7 gr7Var7;
        gr7 gr7Var8;
        gr7 gr7Var9;
        gr7 gr7Var10;
        gr7 gr7Var11;
        gr7 gr7Var12;
        gr7 gr7Var13;
        gr7 gr7Var14;
        gr7 gr7Var15;
        gr7 gr7Var16;
        gr7 gr7Var17;
        gr7 gr7Var18;
        gr7 gr7Var19;
        gr7 gr7Var20;
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, gr7Var);
        sparseArray.put(1, gr7Var2);
        sparseArray.put(2, gr7Var3);
        sparseArray.put(3, gr7Var4);
        sparseArray.put(4, gr7Var5);
        sparseArray.put(5, gr7Var6);
        sparseArray.put(6, gr7Var7);
        sparseArray.put(7, gr7Var8);
        sparseArray.put(8, gr7Var9);
        sparseArray.put(9, gr7Var10);
        sparseArray.put(10, gr7Var11);
        sparseArray.put(11, gr7Var12);
        sparseArray.put(12, gr7Var13);
        sparseArray.put(13, gr7Var14);
        sparseArray.put(14, gr7Var15);
        sparseArray.put(15, gr7Var16);
        sparseArray.put(16, gr7Var17);
        sparseArray.put(17, gr7Var18);
        sparseArray.put(18, gr7Var19);
        sparseArray.put(19, gr7Var20);
    }

    gr7(int i) {
    }
}
