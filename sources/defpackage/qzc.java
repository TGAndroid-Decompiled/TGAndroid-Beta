package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class qzc {
    public final HashMap a = new HashMap();

    public static qzc a(byte[] bArr) {
        int i;
        int i2;
        int i3;
        int i4;
        Object f;
        boolean z;
        qzc qzcVar = new qzc();
        int i5 = 0;
        nm0 nm0Var = new nm0(bArr, 0, bArr.length);
        while (nm0Var.b < nm0Var.c) {
            int g = (int) nm0Var.g();
            int i6 = 3;
            if ((g >>> 3) == 3) {
                int i7 = 2;
                if ((g & 7) == 2) {
                    int g2 = (int) nm0Var.g();
                    int i8 = nm0Var.b;
                    nm0 nm0Var2 = new nm0(bArr, i8, i8 + g2);
                    pzc pzcVar = new pzc();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        int i9 = 1;
                        if (nm0Var2.b < nm0Var2.c) {
                            i2 = 1;
                        } else {
                            i2 = i5;
                        }
                        byte[] bArr2 = nm0Var2.a;
                        if (i2 != 0) {
                            int g3 = (int) nm0Var2.g();
                            int i10 = g3 >>> 3;
                            if (i10 == 1) {
                                pzcVar.a = nm0Var2.f();
                            } else if (i10 == i7) {
                                int g4 = (int) nm0Var2.g();
                                int i11 = nm0Var2.b;
                                arrayList.add(new int[]{i11, i11 + g4});
                                nm0Var2.b += g4;
                            } else if (i10 == i6) {
                                pzcVar.c.add(nm0Var2.f());
                            } else {
                                if (i10 == 4) {
                                    int g5 = (int) nm0Var2.g();
                                    int i12 = nm0Var2.b;
                                    nm0 nm0Var3 = new nm0(bArr2, i12, i12 + g5);
                                    Object obj = null;
                                    while (nm0Var3.b < nm0Var3.c) {
                                        int g6 = (int) nm0Var3.g();
                                        switch (g6 >>> 3) {
                                            case 1:
                                                i4 = i5;
                                                f = nm0Var3.f();
                                                obj = f;
                                                i5 = i4;
                                            case 2:
                                                i4 = i5;
                                                f = Double.valueOf(Float.intBitsToFloat(nm0Var3.b()));
                                                obj = f;
                                                i5 = i4;
                                            case 3:
                                                i4 = i5;
                                                f = Double.valueOf(Double.longBitsToDouble((nm0Var3.b() & 4294967295L) | ((nm0Var3.b() & 4294967295L) << 32)));
                                                obj = f;
                                                i5 = i4;
                                            case 4:
                                            case 5:
                                                obj = Double.valueOf(nm0Var3.g());
                                                i4 = i5;
                                                i5 = i4;
                                            case 6:
                                                long g7 = nm0Var3.g();
                                                obj = Double.valueOf((-(g7 & 1)) ^ (g7 >>> 1));
                                                i4 = i5;
                                                i5 = i4;
                                            case 7:
                                                if (nm0Var3.g() != 0) {
                                                    z = 1;
                                                } else {
                                                    z = i5;
                                                }
                                                obj = Boolean.valueOf(z);
                                                i4 = i5;
                                                i5 = i4;
                                            default:
                                                nm0Var3.e(g6 & 7);
                                                i4 = i5;
                                                i5 = i4;
                                        }
                                    }
                                    i3 = i5;
                                    pzcVar.d.add(obj);
                                    nm0Var2.b += g5;
                                } else {
                                    i3 = i5;
                                    if (i10 == 5) {
                                        pzcVar.b = (int) nm0Var2.g();
                                    } else {
                                        nm0Var2.e(g3 & 7);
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
                            ArrayList arrayList2 = pzcVar.e;
                            arrayList2.ensureCapacity(size);
                            int size2 = arrayList.size();
                            int i13 = i;
                            while (i13 < size2) {
                                Object obj2 = arrayList.get(i13);
                                i13++;
                                int[] iArr = (int[]) obj2;
                                nm0 nm0Var4 = new nm0(bArr2, iArr[i], iArr[i9]);
                                ?? obj3 = new Object();
                                while (nm0Var4.b < nm0Var4.c) {
                                    int g8 = (int) nm0Var4.g();
                                    int i14 = g8 >>> 3;
                                    if (i14 == i9) {
                                        obj3.b = nm0Var4.g();
                                    } else if (i14 == 2) {
                                        obj3.d = nm0Var4.c();
                                    } else if (i14 == 3) {
                                        obj3.c = (int) nm0Var4.g();
                                    } else if (i14 == 4) {
                                        obj3.e = nm0Var4.c();
                                    } else {
                                        nm0Var4.e(g8 & 7);
                                    }
                                    i9 = 1;
                                }
                                obj3.a = pzcVar;
                                arrayList2.add(obj3);
                                i9 = 1;
                            }
                            nm0Var.b += g2;
                            String str = pzcVar.a;
                            if (str != null) {
                                qzcVar.a.put(str, pzcVar);
                            }
                            i5 = i;
                        }
                    }
                }
            }
            i = i5;
            nm0Var.e(g & 7);
            i5 = i;
        }
        return qzcVar;
    }
}
