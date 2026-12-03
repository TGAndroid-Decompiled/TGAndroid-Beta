package defpackage;

import android.os.Build;
import android.os.SystemClock;
import j$.util.DesugarCollections;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class dx4 {
    public static final dx4 l = b(new dw4[0], new dw4[0], Collections.EMPTY_MAP, null, new cx4("", "", "", "", null), null);
    public final dw4[] a;
    public final dw4[] b;
    public final Map c;
    public final cx4 d;
    public final aw4 e;
    public final aw4 f;
    public final aw4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final dw4[] k;

    public dx4(dw4[] dw4VarArr, dw4[] dw4VarArr2, Map map, cx4 cx4Var, aw4 aw4Var, aw4 aw4Var2, aw4 aw4Var3, List list, List list2) {
        dw4 dw4Var;
        dw4 dw4Var2;
        this.a = dw4VarArr;
        this.b = dw4VarArr2;
        this.c = map;
        this.d = cx4Var;
        this.e = aw4Var;
        this.f = aw4Var2;
        this.g = aw4Var3;
        this.h = list;
        this.i = list2;
        int length = dw4VarArr.length + dw4VarArr2.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            if (i < dw4VarArr.length) {
                dw4Var2 = dw4VarArr[i];
            } else {
                dw4Var2 = dw4VarArr2[i - dw4VarArr.length];
            }
            jArr[i] = (dw4Var2.b() << 30) | i;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        dw4[] dw4VarArr3 = new dw4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            if (i3 < dw4VarArr.length) {
                dw4Var = dw4VarArr[i3];
            } else {
                dw4Var = dw4VarArr2[i3 - dw4VarArr.length];
            }
            dw4VarArr3[i2] = dw4Var;
        }
        this.j = jArr2;
        this.k = dw4VarArr3;
    }

    public static String a(String str, dw4 dw4Var, cx4 cx4Var) {
        int i;
        String str2;
        String str3;
        String str4 = dw4Var.e;
        if (str4 != null) {
            i = str4.lastIndexOf(47);
        } else {
            i = -1;
        }
        int i2 = 0;
        String str5 = null;
        if (i > 0) {
            str2 = str4.substring(0, i);
        } else {
            str2 = null;
        }
        if (str2 != null) {
            oi2 oi2Var = cx4Var.e;
            if (oi2Var != null) {
                synchronized (oi2Var) {
                    if ("/sdcard".equals(str2)) {
                        str5 = of6.M0(2131748934, null);
                    } else {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) oi2Var.c) == null || elapsedRealtime - oi2Var.b > 10000) {
                            oi2Var.c = ol.d1();
                            oi2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i2 >= ((ArrayList) oi2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) oi2Var.c).get(i2);
                            if (!str2.equals(file.getAbsolutePath())) {
                                i2++;
                            } else if (i2 == 0) {
                                str5 = of6.M0(2131748934, null);
                            } else {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    str3 = ii0.f(file);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null || str3.isEmpty()) {
                                    str3 = of6.M0(2131745555, null);
                                }
                                str5 = str3;
                            }
                        }
                    }
                }
            } else if (str2.matches("/storage/emulated/\\d+") || str2.equals("/sdcard")) {
                str5 = cx4Var.d;
            }
            if (str5 != null) {
                return str5;
            }
        }
        if (str != null && !str.isEmpty()) {
            return str;
        }
        if (str2 != null) {
            String substring = str2.substring(str2.lastIndexOf(47) + 1);
            if (!substring.isEmpty()) {
                return substring;
            }
        }
        return cx4Var.d;
    }

    public static dx4 b(dw4[] dw4VarArr, dw4[] dw4VarArr2, Map map, String str, cx4 cx4Var, dx4 dx4Var) {
        boolean z;
        int i;
        bx4 bx4Var;
        dw4 dw4Var;
        String str2;
        int i2;
        int i3;
        bx4 bx4Var2;
        dw4 dw4Var2;
        dw4[] dw4VarArr3 = dw4VarArr;
        String str3 = cx4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = dw4VarArr3.length;
        aw4 aw4Var = null;
        bx4 bx4Var3 = null;
        bx4 bx4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            dw4 dw4Var3 = dw4VarArr3[i4];
            if (bx4Var3 == null) {
                bx4Var3 = new bx4(1, 0, cx4Var.b, dw4Var3, dw4VarArr3.length);
                arrayList2.add(0, bx4Var3);
            }
            if (bx4Var4 == null) {
                bx4Var2 = bx4Var3;
                i2 = length;
                i3 = i4;
                dw4Var2 = dw4Var3;
                bx4 bx4Var5 = new bx4(0, 0, str3, dw4Var2, dw4VarArr3.length + dw4VarArr2.length);
                arrayList.add(0, bx4Var5);
                bx4Var4 = bx4Var5;
            } else {
                i2 = length;
                i3 = i4;
                bx4Var2 = bx4Var3;
                dw4Var2 = dw4Var3;
            }
            bx4Var2.a(dw4Var2);
            String str4 = dw4Var2.e;
            int i5 = dw4Var2.b;
            bx4Var4.a(dw4Var2);
            bx4 bx4Var6 = (bx4) hashMap.get(Integer.valueOf(i5));
            if (bx4Var6 == null) {
                int i6 = dw4Var2.b;
                bx4Var6 = new bx4(3, i6, a((String) map.get(Integer.valueOf(i6)), dw4Var2, cx4Var), dw4Var2, 16);
                hashMap.put(Integer.valueOf(i5), bx4Var6);
                if (num == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList.add(0, bx4Var6);
                    num = Integer.valueOf(i5);
                } else {
                    arrayList.add(bx4Var6);
                }
            }
            bx4Var6.a(dw4Var2);
            bx4 bx4Var7 = (bx4) hashMap2.get(Integer.valueOf(i5));
            if (bx4Var7 == null) {
                int i7 = dw4Var2.b;
                bx4Var7 = new bx4(4, i7, a((String) map.get(Integer.valueOf(i7)), dw4Var2, cx4Var), dw4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), bx4Var7);
                if (num2 == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList2.add(0, bx4Var7);
                    num2 = Integer.valueOf(i5);
                } else {
                    arrayList2.add(bx4Var7);
                }
            }
            bx4Var7.a(dw4Var2);
            i4 = i3 + 1;
            dw4VarArr3 = dw4VarArr;
            bx4Var3 = bx4Var2;
            length = i2;
        }
        int length2 = dw4VarArr2.length;
        bx4 bx4Var8 = null;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 >= length2) {
                break;
            }
            dw4 dw4Var4 = dw4VarArr2[i8];
            if (bx4Var8 == null) {
                bx4Var8 = new bx4(2, 0, cx4Var.c, dw4Var4, dw4VarArr2.length);
                if (bx4Var4 == null) {
                    i9 = 0;
                }
                if (bx4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), bx4Var8);
            }
            bx4 bx4Var9 = bx4Var8;
            if (bx4Var4 == null) {
                i = length2;
                bx4Var = bx4Var3;
                dw4Var = dw4Var4;
                bx4 bx4Var10 = new bx4(0, 0, str3, dw4Var, dw4VarArr2.length);
                arrayList.add(0, bx4Var10);
                bx4Var4 = bx4Var10;
            } else {
                i = length2;
                bx4Var = bx4Var3;
                dw4Var = dw4Var4;
            }
            bx4Var9.a(dw4Var);
            int i10 = dw4Var.b;
            bx4Var4.a(dw4Var);
            bx4 bx4Var11 = (bx4) hashMap.get(Integer.valueOf(i10));
            if (bx4Var11 == null) {
                int i11 = dw4Var.b;
                bx4Var11 = new bx4(3, i11, a((String) map.get(Integer.valueOf(i11)), dw4Var, cx4Var), dw4Var, 16);
                hashMap.put(Integer.valueOf(i10), bx4Var11);
                if (num == null && str != null && (str2 = dw4Var.e) != null && str2.startsWith(str)) {
                    arrayList.add(0, bx4Var11);
                    num = Integer.valueOf(i10);
                } else {
                    arrayList.add(bx4Var11);
                }
            }
            bx4Var11.a(dw4Var);
            i8++;
            bx4Var3 = bx4Var;
            bx4Var8 = bx4Var9;
            length2 = i;
        }
        bx4 bx4Var12 = bx4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        aw4 aw4Var2 = null;
        aw4 aw4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            bx4 bx4Var13 = (bx4) arrayList.get(i12);
            byte b = bx4Var13.a;
            if (b != 0 && b != 3) {
                z = false;
            } else {
                z = true;
            }
            aw4 f = f(dx4Var, bx4Var13.b(z));
            arrayList3.add(f);
            if (bx4Var13 == bx4Var4) {
                aw4Var3 = f;
            } else if (bx4Var13 == bx4Var8) {
                aw4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            bx4 bx4Var14 = (bx4) arrayList2.get(i13);
            aw4 f2 = f(dx4Var, bx4Var14.b(false));
            arrayList4.add(f2);
            if (bx4Var14 == bx4Var12) {
                aw4Var = f2;
            }
        }
        return new dx4(dw4VarArr, dw4VarArr2, map, cx4Var, aw4Var3, aw4Var, aw4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static dw4[] e(dw4[] dw4VarArr, int i, dw4[] dw4VarArr2, int i2, int i3) {
        dw4 dw4Var;
        int i4;
        dw4[] dw4VarArr3 = new dw4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (dw4.a(dw4VarArr[i5], dw4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                dw4Var = dw4VarArr[i5];
            } else {
                int i8 = i5;
                dw4Var = dw4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            dw4VarArr3[i6] = dw4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            dw4VarArr3[i6] = dw4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            dw4VarArr3[i6] = dw4VarArr2[i2];
            i6++;
            i2++;
        }
        return dw4VarArr3;
    }

    public static aw4 f(dx4 dx4Var, aw4 aw4Var) {
        aw4 aw4Var2;
        if (dx4Var != null) {
            aw4Var2 = dx4Var.d(aw4Var);
        } else {
            aw4Var2 = null;
        }
        if (aw4Var2 != null) {
            dw4[] dw4VarArr = aw4Var2.e;
            dw4 dw4Var = aw4Var2.d;
            dw4 dw4Var2 = aw4Var.d;
            dw4[] dw4VarArr2 = aw4Var.e;
            if (dw4Var == dw4Var2 && dw4VarArr.length == dw4VarArr2.length) {
                String str = aw4Var2.c;
                String str2 = aw4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < dw4VarArr.length; i++) {
                        if (dw4VarArr[i] == dw4VarArr2[i]) {
                        }
                    }
                    return aw4Var2;
                }
            }
        }
        return aw4Var;
    }

    public final dw4 c(int i, boolean z) {
        long j;
        if (z) {
            j = 4294967296L;
        } else {
            j = 0;
        }
        int binarySearch = Arrays.binarySearch(this.j, j | (i & 4294967295L));
        if (binarySearch >= 0) {
            return this.k[binarySearch];
        }
        return null;
    }

    public final aw4 d(aw4 aw4Var) {
        List list;
        if (aw4Var != null) {
            byte b = aw4Var.a;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b == 4) {
                            list = this.i;
                        } else {
                            list = this.h;
                        }
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            aw4 aw4Var2 = (aw4) list.get(i);
                            if (aw4Var2.a == b && aw4Var2.b == aw4Var.b) {
                                return aw4Var2;
                            }
                        }
                        return null;
                    }
                    return this.g;
                }
                return this.f;
            }
            return this.e;
        }
        return null;
    }
}
