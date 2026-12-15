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
public final class ly4 {
    public static final ly4 l = b(new kx4[0], new kx4[0], Collections.EMPTY_MAP, null, new ky4("", "", "", "", null), null);
    public final kx4[] a;
    public final kx4[] b;
    public final Map c;
    public final ky4 d;
    public final hx4 e;
    public final hx4 f;
    public final hx4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final kx4[] k;

    public ly4(kx4[] kx4VarArr, kx4[] kx4VarArr2, Map map, ky4 ky4Var, hx4 hx4Var, hx4 hx4Var2, hx4 hx4Var3, List list, List list2) {
        kx4 kx4Var;
        kx4 kx4Var2;
        this.a = kx4VarArr;
        this.b = kx4VarArr2;
        this.c = map;
        this.d = ky4Var;
        this.e = hx4Var;
        this.f = hx4Var2;
        this.g = hx4Var3;
        this.h = list;
        this.i = list2;
        int length = kx4VarArr.length + kx4VarArr2.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            if (i < kx4VarArr.length) {
                kx4Var2 = kx4VarArr[i];
            } else {
                kx4Var2 = kx4VarArr2[i - kx4VarArr.length];
            }
            jArr[i] = (kx4Var2.b() << 30) | i;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        kx4[] kx4VarArr3 = new kx4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            if (i3 < kx4VarArr.length) {
                kx4Var = kx4VarArr[i3];
            } else {
                kx4Var = kx4VarArr2[i3 - kx4VarArr.length];
            }
            kx4VarArr3[i2] = kx4Var;
        }
        this.j = jArr2;
        this.k = kx4VarArr3;
    }

    public static String a(String str, kx4 kx4Var, ky4 ky4Var) {
        int i;
        String str2;
        String str3;
        String str4 = kx4Var.e;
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
            jj2 jj2Var = ky4Var.e;
            if (jj2Var != null) {
                synchronized (jj2Var) {
                    if ("/sdcard".equals(str2)) {
                        str5 = hi6.M0(2131748909, null);
                    } else {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) jj2Var.c) == null || elapsedRealtime - jj2Var.b > 10000) {
                            jj2Var.c = bm.f1();
                            jj2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i2 >= ((ArrayList) jj2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) jj2Var.c).get(i2);
                            if (!str2.equals(file.getAbsolutePath())) {
                                i2++;
                            } else if (i2 == 0) {
                                str5 = hi6.M0(2131748909, null);
                            } else {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    str3 = ui0.f(file);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null || str3.isEmpty()) {
                                    str3 = hi6.M0(2131745480, null);
                                }
                                str5 = str3;
                            }
                        }
                    }
                }
            } else if (str2.matches("/storage/emulated/\\d+") || str2.equals("/sdcard")) {
                str5 = ky4Var.d;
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
        return ky4Var.d;
    }

    public static ly4 b(kx4[] kx4VarArr, kx4[] kx4VarArr2, Map map, String str, ky4 ky4Var, ly4 ly4Var) {
        boolean z;
        int i;
        jy4 jy4Var;
        kx4 kx4Var;
        String str2;
        int i2;
        int i3;
        jy4 jy4Var2;
        kx4 kx4Var2;
        kx4[] kx4VarArr3 = kx4VarArr;
        String str3 = ky4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = kx4VarArr3.length;
        hx4 hx4Var = null;
        jy4 jy4Var3 = null;
        jy4 jy4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            kx4 kx4Var3 = kx4VarArr3[i4];
            if (jy4Var3 == null) {
                jy4Var3 = new jy4(1, 0, ky4Var.b, kx4Var3, kx4VarArr3.length);
                arrayList2.add(0, jy4Var3);
            }
            if (jy4Var4 == null) {
                jy4Var2 = jy4Var3;
                i2 = length;
                i3 = i4;
                kx4Var2 = kx4Var3;
                jy4 jy4Var5 = new jy4(0, 0, str3, kx4Var2, kx4VarArr3.length + kx4VarArr2.length);
                arrayList.add(0, jy4Var5);
                jy4Var4 = jy4Var5;
            } else {
                i2 = length;
                i3 = i4;
                jy4Var2 = jy4Var3;
                kx4Var2 = kx4Var3;
            }
            jy4Var2.a(kx4Var2);
            String str4 = kx4Var2.e;
            int i5 = kx4Var2.b;
            jy4Var4.a(kx4Var2);
            jy4 jy4Var6 = (jy4) hashMap.get(Integer.valueOf(i5));
            if (jy4Var6 == null) {
                int i6 = kx4Var2.b;
                jy4Var6 = new jy4(3, i6, a((String) map.get(Integer.valueOf(i6)), kx4Var2, ky4Var), kx4Var2, 16);
                hashMap.put(Integer.valueOf(i5), jy4Var6);
                if (num == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList.add(0, jy4Var6);
                    num = Integer.valueOf(i5);
                } else {
                    arrayList.add(jy4Var6);
                }
            }
            jy4Var6.a(kx4Var2);
            jy4 jy4Var7 = (jy4) hashMap2.get(Integer.valueOf(i5));
            if (jy4Var7 == null) {
                int i7 = kx4Var2.b;
                jy4Var7 = new jy4(4, i7, a((String) map.get(Integer.valueOf(i7)), kx4Var2, ky4Var), kx4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), jy4Var7);
                if (num2 == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList2.add(0, jy4Var7);
                    num2 = Integer.valueOf(i5);
                } else {
                    arrayList2.add(jy4Var7);
                }
            }
            jy4Var7.a(kx4Var2);
            i4 = i3 + 1;
            kx4VarArr3 = kx4VarArr;
            jy4Var3 = jy4Var2;
            length = i2;
        }
        int length2 = kx4VarArr2.length;
        jy4 jy4Var8 = null;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 >= length2) {
                break;
            }
            kx4 kx4Var4 = kx4VarArr2[i8];
            if (jy4Var8 == null) {
                jy4Var8 = new jy4(2, 0, ky4Var.c, kx4Var4, kx4VarArr2.length);
                if (jy4Var4 == null) {
                    i9 = 0;
                }
                if (jy4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), jy4Var8);
            }
            jy4 jy4Var9 = jy4Var8;
            if (jy4Var4 == null) {
                i = length2;
                jy4Var = jy4Var3;
                kx4Var = kx4Var4;
                jy4 jy4Var10 = new jy4(0, 0, str3, kx4Var, kx4VarArr2.length);
                arrayList.add(0, jy4Var10);
                jy4Var4 = jy4Var10;
            } else {
                i = length2;
                jy4Var = jy4Var3;
                kx4Var = kx4Var4;
            }
            jy4Var9.a(kx4Var);
            int i10 = kx4Var.b;
            jy4Var4.a(kx4Var);
            jy4 jy4Var11 = (jy4) hashMap.get(Integer.valueOf(i10));
            if (jy4Var11 == null) {
                int i11 = kx4Var.b;
                jy4Var11 = new jy4(3, i11, a((String) map.get(Integer.valueOf(i11)), kx4Var, ky4Var), kx4Var, 16);
                hashMap.put(Integer.valueOf(i10), jy4Var11);
                if (num == null && str != null && (str2 = kx4Var.e) != null && str2.startsWith(str)) {
                    arrayList.add(0, jy4Var11);
                    num = Integer.valueOf(i10);
                } else {
                    arrayList.add(jy4Var11);
                }
            }
            jy4Var11.a(kx4Var);
            i8++;
            jy4Var3 = jy4Var;
            jy4Var8 = jy4Var9;
            length2 = i;
        }
        jy4 jy4Var12 = jy4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        hx4 hx4Var2 = null;
        hx4 hx4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            jy4 jy4Var13 = (jy4) arrayList.get(i12);
            byte b = jy4Var13.a;
            if (b != 0 && b != 3) {
                z = false;
            } else {
                z = true;
            }
            hx4 f = f(ly4Var, jy4Var13.b(z));
            arrayList3.add(f);
            if (jy4Var13 == jy4Var4) {
                hx4Var3 = f;
            } else if (jy4Var13 == jy4Var8) {
                hx4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            jy4 jy4Var14 = (jy4) arrayList2.get(i13);
            hx4 f2 = f(ly4Var, jy4Var14.b(false));
            arrayList4.add(f2);
            if (jy4Var14 == jy4Var12) {
                hx4Var = f2;
            }
        }
        return new ly4(kx4VarArr, kx4VarArr2, map, ky4Var, hx4Var3, hx4Var, hx4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static kx4[] e(kx4[] kx4VarArr, int i, kx4[] kx4VarArr2, int i2, int i3) {
        kx4 kx4Var;
        int i4;
        kx4[] kx4VarArr3 = new kx4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (kx4.a(kx4VarArr[i5], kx4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                kx4Var = kx4VarArr[i5];
            } else {
                int i8 = i5;
                kx4Var = kx4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            kx4VarArr3[i6] = kx4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            kx4VarArr3[i6] = kx4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            kx4VarArr3[i6] = kx4VarArr2[i2];
            i6++;
            i2++;
        }
        return kx4VarArr3;
    }

    public static hx4 f(ly4 ly4Var, hx4 hx4Var) {
        hx4 hx4Var2;
        if (ly4Var != null) {
            hx4Var2 = ly4Var.d(hx4Var);
        } else {
            hx4Var2 = null;
        }
        if (hx4Var2 != null) {
            kx4[] kx4VarArr = hx4Var2.e;
            kx4 kx4Var = hx4Var2.d;
            kx4 kx4Var2 = hx4Var.d;
            kx4[] kx4VarArr2 = hx4Var.e;
            if (kx4Var == kx4Var2 && kx4VarArr.length == kx4VarArr2.length) {
                String str = hx4Var2.c;
                String str2 = hx4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < kx4VarArr.length; i++) {
                        if (kx4VarArr[i] == kx4VarArr2[i]) {
                        }
                    }
                    return hx4Var2;
                }
            }
        }
        return hx4Var;
    }

    public final kx4 c(int i, boolean z) {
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

    public final hx4 d(hx4 hx4Var) {
        List list;
        if (hx4Var != null) {
            byte b = hx4Var.a;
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
                            hx4 hx4Var2 = (hx4) list.get(i);
                            if (hx4Var2.a == b && hx4Var2.b == hx4Var.b) {
                                return hx4Var2;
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
