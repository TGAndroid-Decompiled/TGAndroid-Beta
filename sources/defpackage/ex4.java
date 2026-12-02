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
public final class ex4 {
    public static final ex4 l = b(new ew4[0], new ew4[0], Collections.EMPTY_MAP, null, new dx4("", "", "", "", null), null);
    public final ew4[] a;
    public final ew4[] b;
    public final Map c;
    public final dx4 d;
    public final bw4 e;
    public final bw4 f;
    public final bw4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final ew4[] k;

    public ex4(ew4[] ew4VarArr, ew4[] ew4VarArr2, Map map, dx4 dx4Var, bw4 bw4Var, bw4 bw4Var2, bw4 bw4Var3, List list, List list2) {
        ew4 ew4Var;
        ew4 ew4Var2;
        this.a = ew4VarArr;
        this.b = ew4VarArr2;
        this.c = map;
        this.d = dx4Var;
        this.e = bw4Var;
        this.f = bw4Var2;
        this.g = bw4Var3;
        this.h = list;
        this.i = list2;
        int length = ew4VarArr.length + ew4VarArr2.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            if (i < ew4VarArr.length) {
                ew4Var2 = ew4VarArr[i];
            } else {
                ew4Var2 = ew4VarArr2[i - ew4VarArr.length];
            }
            jArr[i] = (ew4Var2.b() << 30) | i;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        ew4[] ew4VarArr3 = new ew4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            if (i3 < ew4VarArr.length) {
                ew4Var = ew4VarArr[i3];
            } else {
                ew4Var = ew4VarArr2[i3 - ew4VarArr.length];
            }
            ew4VarArr3[i2] = ew4Var;
        }
        this.j = jArr2;
        this.k = ew4VarArr3;
    }

    public static String a(String str, ew4 ew4Var, dx4 dx4Var) {
        int i;
        String str2;
        String str3;
        String str4 = ew4Var.e;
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
            oi2 oi2Var = dx4Var.e;
            if (oi2Var != null) {
                synchronized (oi2Var) {
                    if ("/sdcard".equals(str2)) {
                        str5 = pf6.M0(2131748934, null);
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
                                str5 = pf6.M0(2131748934, null);
                            } else {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    str3 = ii0.f(file);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null || str3.isEmpty()) {
                                    str3 = pf6.M0(2131745555, null);
                                }
                                str5 = str3;
                            }
                        }
                    }
                }
            } else if (str2.matches("/storage/emulated/\\d+") || str2.equals("/sdcard")) {
                str5 = dx4Var.d;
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
        return dx4Var.d;
    }

    public static ex4 b(ew4[] ew4VarArr, ew4[] ew4VarArr2, Map map, String str, dx4 dx4Var, ex4 ex4Var) {
        boolean z;
        int i;
        cx4 cx4Var;
        ew4 ew4Var;
        String str2;
        int i2;
        int i3;
        cx4 cx4Var2;
        ew4 ew4Var2;
        ew4[] ew4VarArr3 = ew4VarArr;
        String str3 = dx4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = ew4VarArr3.length;
        bw4 bw4Var = null;
        cx4 cx4Var3 = null;
        cx4 cx4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            ew4 ew4Var3 = ew4VarArr3[i4];
            if (cx4Var3 == null) {
                cx4Var3 = new cx4(1, 0, dx4Var.b, ew4Var3, ew4VarArr3.length);
                arrayList2.add(0, cx4Var3);
            }
            if (cx4Var4 == null) {
                cx4Var2 = cx4Var3;
                i2 = length;
                i3 = i4;
                ew4Var2 = ew4Var3;
                cx4 cx4Var5 = new cx4(0, 0, str3, ew4Var2, ew4VarArr3.length + ew4VarArr2.length);
                arrayList.add(0, cx4Var5);
                cx4Var4 = cx4Var5;
            } else {
                i2 = length;
                i3 = i4;
                cx4Var2 = cx4Var3;
                ew4Var2 = ew4Var3;
            }
            cx4Var2.a(ew4Var2);
            String str4 = ew4Var2.e;
            int i5 = ew4Var2.b;
            cx4Var4.a(ew4Var2);
            cx4 cx4Var6 = (cx4) hashMap.get(Integer.valueOf(i5));
            if (cx4Var6 == null) {
                int i6 = ew4Var2.b;
                cx4Var6 = new cx4(3, i6, a((String) map.get(Integer.valueOf(i6)), ew4Var2, dx4Var), ew4Var2, 16);
                hashMap.put(Integer.valueOf(i5), cx4Var6);
                if (num == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList.add(0, cx4Var6);
                    num = Integer.valueOf(i5);
                } else {
                    arrayList.add(cx4Var6);
                }
            }
            cx4Var6.a(ew4Var2);
            cx4 cx4Var7 = (cx4) hashMap2.get(Integer.valueOf(i5));
            if (cx4Var7 == null) {
                int i7 = ew4Var2.b;
                cx4Var7 = new cx4(4, i7, a((String) map.get(Integer.valueOf(i7)), ew4Var2, dx4Var), ew4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), cx4Var7);
                if (num2 == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList2.add(0, cx4Var7);
                    num2 = Integer.valueOf(i5);
                } else {
                    arrayList2.add(cx4Var7);
                }
            }
            cx4Var7.a(ew4Var2);
            i4 = i3 + 1;
            ew4VarArr3 = ew4VarArr;
            cx4Var3 = cx4Var2;
            length = i2;
        }
        int length2 = ew4VarArr2.length;
        cx4 cx4Var8 = null;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 >= length2) {
                break;
            }
            ew4 ew4Var4 = ew4VarArr2[i8];
            if (cx4Var8 == null) {
                cx4Var8 = new cx4(2, 0, dx4Var.c, ew4Var4, ew4VarArr2.length);
                if (cx4Var4 == null) {
                    i9 = 0;
                }
                if (cx4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), cx4Var8);
            }
            cx4 cx4Var9 = cx4Var8;
            if (cx4Var4 == null) {
                i = length2;
                cx4Var = cx4Var3;
                ew4Var = ew4Var4;
                cx4 cx4Var10 = new cx4(0, 0, str3, ew4Var, ew4VarArr2.length);
                arrayList.add(0, cx4Var10);
                cx4Var4 = cx4Var10;
            } else {
                i = length2;
                cx4Var = cx4Var3;
                ew4Var = ew4Var4;
            }
            cx4Var9.a(ew4Var);
            int i10 = ew4Var.b;
            cx4Var4.a(ew4Var);
            cx4 cx4Var11 = (cx4) hashMap.get(Integer.valueOf(i10));
            if (cx4Var11 == null) {
                int i11 = ew4Var.b;
                cx4Var11 = new cx4(3, i11, a((String) map.get(Integer.valueOf(i11)), ew4Var, dx4Var), ew4Var, 16);
                hashMap.put(Integer.valueOf(i10), cx4Var11);
                if (num == null && str != null && (str2 = ew4Var.e) != null && str2.startsWith(str)) {
                    arrayList.add(0, cx4Var11);
                    num = Integer.valueOf(i10);
                } else {
                    arrayList.add(cx4Var11);
                }
            }
            cx4Var11.a(ew4Var);
            i8++;
            cx4Var3 = cx4Var;
            cx4Var8 = cx4Var9;
            length2 = i;
        }
        cx4 cx4Var12 = cx4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        bw4 bw4Var2 = null;
        bw4 bw4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            cx4 cx4Var13 = (cx4) arrayList.get(i12);
            byte b = cx4Var13.a;
            if (b != 0 && b != 3) {
                z = false;
            } else {
                z = true;
            }
            bw4 f = f(ex4Var, cx4Var13.b(z));
            arrayList3.add(f);
            if (cx4Var13 == cx4Var4) {
                bw4Var3 = f;
            } else if (cx4Var13 == cx4Var8) {
                bw4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            cx4 cx4Var14 = (cx4) arrayList2.get(i13);
            bw4 f2 = f(ex4Var, cx4Var14.b(false));
            arrayList4.add(f2);
            if (cx4Var14 == cx4Var12) {
                bw4Var = f2;
            }
        }
        return new ex4(ew4VarArr, ew4VarArr2, map, dx4Var, bw4Var3, bw4Var, bw4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static ew4[] e(ew4[] ew4VarArr, int i, ew4[] ew4VarArr2, int i2, int i3) {
        ew4 ew4Var;
        int i4;
        ew4[] ew4VarArr3 = new ew4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (ew4.a(ew4VarArr[i5], ew4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                ew4Var = ew4VarArr[i5];
            } else {
                int i8 = i5;
                ew4Var = ew4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            ew4VarArr3[i6] = ew4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            ew4VarArr3[i6] = ew4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            ew4VarArr3[i6] = ew4VarArr2[i2];
            i6++;
            i2++;
        }
        return ew4VarArr3;
    }

    public static bw4 f(ex4 ex4Var, bw4 bw4Var) {
        bw4 bw4Var2;
        if (ex4Var != null) {
            bw4Var2 = ex4Var.d(bw4Var);
        } else {
            bw4Var2 = null;
        }
        if (bw4Var2 != null) {
            ew4[] ew4VarArr = bw4Var2.e;
            ew4 ew4Var = bw4Var2.d;
            ew4 ew4Var2 = bw4Var.d;
            ew4[] ew4VarArr2 = bw4Var.e;
            if (ew4Var == ew4Var2 && ew4VarArr.length == ew4VarArr2.length) {
                String str = bw4Var2.c;
                String str2 = bw4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < ew4VarArr.length; i++) {
                        if (ew4VarArr[i] == ew4VarArr2[i]) {
                        }
                    }
                    return bw4Var2;
                }
            }
        }
        return bw4Var;
    }

    public final ew4 c(int i, boolean z) {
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

    public final bw4 d(bw4 bw4Var) {
        List list;
        if (bw4Var != null) {
            byte b = bw4Var.a;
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
                            bw4 bw4Var2 = (bw4) list.get(i);
                            if (bw4Var2.a == b && bw4Var2.b == bw4Var.b) {
                                return bw4Var2;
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
