package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class adf {
    public final HashMap a = new HashMap();

    public static adf a(byte[] bArr) {
        int i;
        int i2;
        int i3;
        int i4;
        Object f;
        boolean z;
        adf adfVar = new adf();
        int i5 = 0;
        pl0 pl0Var = new pl0(bArr, 0, bArr.length);
        while (pl0Var.b < pl0Var.c) {
            int g = (int) pl0Var.g();
            int i6 = 3;
            if ((g >>> 3) == 3) {
                int i7 = 2;
                if ((g & 7) == 2) {
                    int g2 = (int) pl0Var.g();
                    int i8 = pl0Var.b;
                    pl0 pl0Var2 = new pl0(bArr, i8, i8 + g2);
                    zcf zcfVar = new zcf();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        int i9 = 1;
                        if (pl0Var2.b < pl0Var2.c) {
                            i2 = 1;
                        } else {
                            i2 = i5;
                        }
                        byte[] bArr2 = pl0Var2.a;
                        if (i2 != 0) {
                            int g3 = (int) pl0Var2.g();
                            int i10 = g3 >>> 3;
                            if (i10 == 1) {
                                zcfVar.a = pl0Var2.f();
                            } else if (i10 == i7) {
                                int g4 = (int) pl0Var2.g();
                                int i11 = pl0Var2.b;
                                arrayList.add(new int[]{i11, i11 + g4});
                                pl0Var2.b += g4;
                            } else if (i10 == i6) {
                                zcfVar.c.add(pl0Var2.f());
                            } else {
                                if (i10 == 4) {
                                    int g5 = (int) pl0Var2.g();
                                    int i12 = pl0Var2.b;
                                    pl0 pl0Var3 = new pl0(bArr2, i12, i12 + g5);
                                    Object obj = null;
                                    while (pl0Var3.b < pl0Var3.c) {
                                        int g6 = (int) pl0Var3.g();
                                        switch (g6 >>> 3) {
                                            case 1:
                                                i4 = i5;
                                                f = pl0Var3.f();
                                                obj = f;
                                                i5 = i4;
                                            case 2:
                                                i4 = i5;
                                                f = Double.valueOf(Float.intBitsToFloat(pl0Var3.b()));
                                                obj = f;
                                                i5 = i4;
                                            case 3:
                                                i4 = i5;
                                                f = Double.valueOf(Double.longBitsToDouble((pl0Var3.b() & 4294967295L) | ((pl0Var3.b() & 4294967295L) << 32)));
                                                obj = f;
                                                i5 = i4;
                                            case 4:
                                            case 5:
                                                obj = Double.valueOf(pl0Var3.g());
                                                i4 = i5;
                                                i5 = i4;
                                            case 6:
                                                long g7 = pl0Var3.g();
                                                obj = Double.valueOf((-(g7 & 1)) ^ (g7 >>> 1));
                                                i4 = i5;
                                                i5 = i4;
                                            case 7:
                                                if (pl0Var3.g() != 0) {
                                                    z = 1;
                                                } else {
                                                    z = i5;
                                                }
                                                obj = Boolean.valueOf(z);
                                                i4 = i5;
                                                i5 = i4;
                                            default:
                                                pl0Var3.e(g6 & 7);
                                                i4 = i5;
                                                i5 = i4;
                                        }
                                    }
                                    i3 = i5;
                                    zcfVar.d.add(obj);
                                    pl0Var2.b += g5;
                                } else {
                                    i3 = i5;
                                    if (i10 == 5) {
                                        zcfVar.b = (int) pl0Var2.g();
                                    } else {
                                        pl0Var2.e(g3 & 7);
                                    }
                                }
                                i5 = i3;
                                i6 = 3;
                                i7 = 2;
                            }
                            i3 = i5;
                            i5 = i3;
                            i6 = 3;
                            i7 = 2;
                        } else {
                            i = i5;
                            int size = arrayList.size();
                            ArrayList arrayList2 = zcfVar.e;
                            arrayList2.ensureCapacity(size);
                            int size2 = arrayList.size();
                            int i13 = i;
                            while (i13 < size2) {
                                Object obj2 = arrayList.get(i13);
                                i13++;
                                int[] iArr = (int[]) obj2;
                                pl0 pl0Var4 = new pl0(bArr2, iArr[i], iArr[i9]);
                                ?? obj3 = new Object();
                                while (pl0Var4.b < pl0Var4.c) {
                                    int g8 = (int) pl0Var4.g();
                                    int i14 = g8 >>> 3;
                                    if (i14 == i9) {
                                        obj3.b = pl0Var4.g();
                                    } else if (i14 == 2) {
                                        obj3.d = pl0Var4.c();
                                    } else if (i14 == 3) {
                                        obj3.c = (int) pl0Var4.g();
                                    } else if (i14 == 4) {
                                        obj3.e = pl0Var4.c();
                                    } else {
                                        pl0Var4.e(g8 & 7);
                                    }
                                    i9 = 1;
                                }
                                obj3.a = zcfVar;
                                arrayList2.add(obj3);
                                i9 = 1;
                            }
                            pl0Var.b += g2;
                            String str = zcfVar.a;
                            if (str != null) {
                                adfVar.a.put(str, zcfVar);
                            }
                            i5 = i;
                        }
                    }
                }
            }
            i = i5;
            pl0Var.e(g & 7);
            i5 = i;
        }
        return adfVar;
    }
}
