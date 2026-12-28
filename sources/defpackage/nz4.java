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
public final class nz4 {
    public static final nz4 l = b(new oy4[0], new oy4[0], Collections.EMPTY_MAP, null, new mz4("", "", "", "", null), null);
    public final oy4[] a;
    public final oy4[] b;
    public final Map c;
    public final mz4 d;
    public final ly4 e;
    public final ly4 f;
    public final ly4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final oy4[] k;

    public nz4(oy4[] oy4VarArr, oy4[] oy4VarArr2, Map map, mz4 mz4Var, ly4 ly4Var, ly4 ly4Var2, ly4 ly4Var3, List list, List list2) {
        oy4 oy4Var;
        oy4 oy4Var2;
        this.a = oy4VarArr;
        this.b = oy4VarArr2;
        this.c = map;
        this.d = mz4Var;
        this.e = ly4Var;
        this.f = ly4Var2;
        this.g = ly4Var3;
        this.h = list;
        this.i = list2;
        int length = oy4VarArr.length + oy4VarArr2.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            if (i < oy4VarArr.length) {
                oy4Var2 = oy4VarArr[i];
            } else {
                oy4Var2 = oy4VarArr2[i - oy4VarArr.length];
            }
            jArr[i] = (oy4Var2.b() << 30) | i;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        oy4[] oy4VarArr3 = new oy4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            if (i3 < oy4VarArr.length) {
                oy4Var = oy4VarArr[i3];
            } else {
                oy4Var = oy4VarArr2[i3 - oy4VarArr.length];
            }
            oy4VarArr3[i2] = oy4Var;
        }
        this.j = jArr2;
        this.k = oy4VarArr3;
    }

    public static String a(String str, oy4 oy4Var, mz4 mz4Var) {
        int i;
        String str2;
        String str3;
        String str4 = oy4Var.e;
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
            ti2 ti2Var = mz4Var.e;
            if (ti2Var != null) {
                synchronized (ti2Var) {
                    if ("/sdcard".equals(str2)) {
                        str5 = ki6.M0(2131748830, null);
                    } else {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) ti2Var.c) == null || elapsedRealtime - ti2Var.b > 10000) {
                            ti2Var.c = nm.g1();
                            ti2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i2 >= ((ArrayList) ti2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) ti2Var.c).get(i2);
                            if (!str2.equals(file.getAbsolutePath())) {
                                i2++;
                            } else if (i2 == 0) {
                                str5 = ki6.M0(2131748830, null);
                            } else {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    str3 = kj0.f(file);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null || str3.isEmpty()) {
                                    str3 = ki6.M0(2131745402, null);
                                }
                                str5 = str3;
                            }
                        }
                    }
                }
            } else if (str2.matches("/storage/emulated/\\d+") || str2.equals("/sdcard")) {
                str5 = mz4Var.d;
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
        return mz4Var.d;
    }

    public static nz4 b(oy4[] oy4VarArr, oy4[] oy4VarArr2, Map map, String str, mz4 mz4Var, nz4 nz4Var) {
        boolean z;
        int i;
        lz4 lz4Var;
        oy4 oy4Var;
        String str2;
        int i2;
        int i3;
        lz4 lz4Var2;
        oy4 oy4Var2;
        oy4[] oy4VarArr3 = oy4VarArr;
        String str3 = mz4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = oy4VarArr3.length;
        ly4 ly4Var = null;
        lz4 lz4Var3 = null;
        lz4 lz4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            oy4 oy4Var3 = oy4VarArr3[i4];
            if (lz4Var3 == null) {
                lz4Var3 = new lz4(1, 0, mz4Var.b, oy4Var3, oy4VarArr3.length);
                arrayList2.add(0, lz4Var3);
            }
            if (lz4Var4 == null) {
                lz4Var2 = lz4Var3;
                i2 = length;
                i3 = i4;
                oy4Var2 = oy4Var3;
                lz4 lz4Var5 = new lz4(0, 0, str3, oy4Var2, oy4VarArr3.length + oy4VarArr2.length);
                arrayList.add(0, lz4Var5);
                lz4Var4 = lz4Var5;
            } else {
                i2 = length;
                i3 = i4;
                lz4Var2 = lz4Var3;
                oy4Var2 = oy4Var3;
            }
            lz4Var2.a(oy4Var2);
            String str4 = oy4Var2.e;
            int i5 = oy4Var2.b;
            lz4Var4.a(oy4Var2);
            lz4 lz4Var6 = (lz4) hashMap.get(Integer.valueOf(i5));
            if (lz4Var6 == null) {
                int i6 = oy4Var2.b;
                lz4Var6 = new lz4(3, i6, a((String) map.get(Integer.valueOf(i6)), oy4Var2, mz4Var), oy4Var2, 16);
                hashMap.put(Integer.valueOf(i5), lz4Var6);
                if (num == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList.add(0, lz4Var6);
                    num = Integer.valueOf(i5);
                } else {
                    arrayList.add(lz4Var6);
                }
            }
            lz4Var6.a(oy4Var2);
            lz4 lz4Var7 = (lz4) hashMap2.get(Integer.valueOf(i5));
            if (lz4Var7 == null) {
                int i7 = oy4Var2.b;
                lz4Var7 = new lz4(4, i7, a((String) map.get(Integer.valueOf(i7)), oy4Var2, mz4Var), oy4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), lz4Var7);
                if (num2 == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList2.add(0, lz4Var7);
                    num2 = Integer.valueOf(i5);
                } else {
                    arrayList2.add(lz4Var7);
                }
            }
            lz4Var7.a(oy4Var2);
            i4 = i3 + 1;
            oy4VarArr3 = oy4VarArr;
            lz4Var3 = lz4Var2;
            length = i2;
        }
        int length2 = oy4VarArr2.length;
        lz4 lz4Var8 = null;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 >= length2) {
                break;
            }
            oy4 oy4Var4 = oy4VarArr2[i8];
            if (lz4Var8 == null) {
                lz4Var8 = new lz4(2, 0, mz4Var.c, oy4Var4, oy4VarArr2.length);
                if (lz4Var4 == null) {
                    i9 = 0;
                }
                if (lz4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), lz4Var8);
            }
            lz4 lz4Var9 = lz4Var8;
            if (lz4Var4 == null) {
                i = length2;
                lz4Var = lz4Var3;
                oy4Var = oy4Var4;
                lz4 lz4Var10 = new lz4(0, 0, str3, oy4Var, oy4VarArr2.length);
                arrayList.add(0, lz4Var10);
                lz4Var4 = lz4Var10;
            } else {
                i = length2;
                lz4Var = lz4Var3;
                oy4Var = oy4Var4;
            }
            lz4Var9.a(oy4Var);
            int i10 = oy4Var.b;
            lz4Var4.a(oy4Var);
            lz4 lz4Var11 = (lz4) hashMap.get(Integer.valueOf(i10));
            if (lz4Var11 == null) {
                int i11 = oy4Var.b;
                lz4Var11 = new lz4(3, i11, a((String) map.get(Integer.valueOf(i11)), oy4Var, mz4Var), oy4Var, 16);
                hashMap.put(Integer.valueOf(i10), lz4Var11);
                if (num == null && str != null && (str2 = oy4Var.e) != null && str2.startsWith(str)) {
                    arrayList.add(0, lz4Var11);
                    num = Integer.valueOf(i10);
                } else {
                    arrayList.add(lz4Var11);
                }
            }
            lz4Var11.a(oy4Var);
            i8++;
            lz4Var3 = lz4Var;
            lz4Var8 = lz4Var9;
            length2 = i;
        }
        lz4 lz4Var12 = lz4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        ly4 ly4Var2 = null;
        ly4 ly4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            lz4 lz4Var13 = (lz4) arrayList.get(i12);
            byte b = lz4Var13.a;
            if (b != 0 && b != 3) {
                z = false;
            } else {
                z = true;
            }
            ly4 f = f(nz4Var, lz4Var13.b(z));
            arrayList3.add(f);
            if (lz4Var13 == lz4Var4) {
                ly4Var3 = f;
            } else if (lz4Var13 == lz4Var8) {
                ly4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            lz4 lz4Var14 = (lz4) arrayList2.get(i13);
            ly4 f2 = f(nz4Var, lz4Var14.b(false));
            arrayList4.add(f2);
            if (lz4Var14 == lz4Var12) {
                ly4Var = f2;
            }
        }
        return new nz4(oy4VarArr, oy4VarArr2, map, mz4Var, ly4Var3, ly4Var, ly4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static oy4[] e(oy4[] oy4VarArr, int i, oy4[] oy4VarArr2, int i2, int i3) {
        oy4 oy4Var;
        int i4;
        oy4[] oy4VarArr3 = new oy4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (oy4.a(oy4VarArr[i5], oy4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                oy4Var = oy4VarArr[i5];
            } else {
                int i8 = i5;
                oy4Var = oy4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            oy4VarArr3[i6] = oy4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            oy4VarArr3[i6] = oy4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            oy4VarArr3[i6] = oy4VarArr2[i2];
            i6++;
            i2++;
        }
        return oy4VarArr3;
    }

    public static ly4 f(nz4 nz4Var, ly4 ly4Var) {
        ly4 ly4Var2;
        if (nz4Var != null) {
            ly4Var2 = nz4Var.d(ly4Var);
        } else {
            ly4Var2 = null;
        }
        if (ly4Var2 != null) {
            oy4[] oy4VarArr = ly4Var2.e;
            oy4 oy4Var = ly4Var2.d;
            oy4 oy4Var2 = ly4Var.d;
            oy4[] oy4VarArr2 = ly4Var.e;
            if (oy4Var == oy4Var2 && oy4VarArr.length == oy4VarArr2.length) {
                String str = ly4Var2.c;
                String str2 = ly4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < oy4VarArr.length; i++) {
                        if (oy4VarArr[i] == oy4VarArr2[i]) {
                        }
                    }
                    return ly4Var2;
                }
            }
        }
        return ly4Var;
    }

    public final oy4 c(int i, boolean z) {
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

    public final ly4 d(ly4 ly4Var) {
        List list;
        if (ly4Var != null) {
            byte b = ly4Var.a;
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
                            ly4 ly4Var2 = (ly4) list.get(i);
                            if (ly4Var2.a == b && ly4Var2.b == ly4Var.b) {
                                return ly4Var2;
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
