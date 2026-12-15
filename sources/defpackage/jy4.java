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
public final class jy4 {
    public static final jy4 l = b(new ix4[0], new ix4[0], Collections.EMPTY_MAP, null, new iy4("", "", "", "", null), null);
    public final ix4[] a;
    public final ix4[] b;
    public final Map c;
    public final iy4 d;
    public final fx4 e;
    public final fx4 f;
    public final fx4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final ix4[] k;

    public jy4(ix4[] ix4VarArr, ix4[] ix4VarArr2, Map map, iy4 iy4Var, fx4 fx4Var, fx4 fx4Var2, fx4 fx4Var3, List list, List list2) {
        ix4 ix4Var;
        ix4 ix4Var2;
        this.a = ix4VarArr;
        this.b = ix4VarArr2;
        this.c = map;
        this.d = iy4Var;
        this.e = fx4Var;
        this.f = fx4Var2;
        this.g = fx4Var3;
        this.h = list;
        this.i = list2;
        int length = ix4VarArr.length + ix4VarArr2.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            if (i < ix4VarArr.length) {
                ix4Var2 = ix4VarArr[i];
            } else {
                ix4Var2 = ix4VarArr2[i - ix4VarArr.length];
            }
            jArr[i] = (ix4Var2.b() << 30) | i;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        ix4[] ix4VarArr3 = new ix4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            if (i3 < ix4VarArr.length) {
                ix4Var = ix4VarArr[i3];
            } else {
                ix4Var = ix4VarArr2[i3 - ix4VarArr.length];
            }
            ix4VarArr3[i2] = ix4Var;
        }
        this.j = jArr2;
        this.k = ix4VarArr3;
    }

    public static String a(String str, ix4 ix4Var, iy4 iy4Var) {
        int i;
        String str2;
        String str3;
        String str4 = ix4Var.e;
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
            jj2 jj2Var = iy4Var.e;
            if (jj2Var != null) {
                synchronized (jj2Var) {
                    if ("/sdcard".equals(str2)) {
                        str5 = fi6.M0(2131748909, null);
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
                                str5 = fi6.M0(2131748909, null);
                            } else {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    str3 = ui0.f(file);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null || str3.isEmpty()) {
                                    str3 = fi6.M0(2131745480, null);
                                }
                                str5 = str3;
                            }
                        }
                    }
                }
            } else if (str2.matches("/storage/emulated/\\d+") || str2.equals("/sdcard")) {
                str5 = iy4Var.d;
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
        return iy4Var.d;
    }

    public static jy4 b(ix4[] ix4VarArr, ix4[] ix4VarArr2, Map map, String str, iy4 iy4Var, jy4 jy4Var) {
        boolean z;
        int i;
        hy4 hy4Var;
        ix4 ix4Var;
        String str2;
        int i2;
        int i3;
        hy4 hy4Var2;
        ix4 ix4Var2;
        ix4[] ix4VarArr3 = ix4VarArr;
        String str3 = iy4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = ix4VarArr3.length;
        fx4 fx4Var = null;
        hy4 hy4Var3 = null;
        hy4 hy4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            ix4 ix4Var3 = ix4VarArr3[i4];
            if (hy4Var3 == null) {
                hy4Var3 = new hy4(1, 0, iy4Var.b, ix4Var3, ix4VarArr3.length);
                arrayList2.add(0, hy4Var3);
            }
            if (hy4Var4 == null) {
                hy4Var2 = hy4Var3;
                i2 = length;
                i3 = i4;
                ix4Var2 = ix4Var3;
                hy4 hy4Var5 = new hy4(0, 0, str3, ix4Var2, ix4VarArr3.length + ix4VarArr2.length);
                arrayList.add(0, hy4Var5);
                hy4Var4 = hy4Var5;
            } else {
                i2 = length;
                i3 = i4;
                hy4Var2 = hy4Var3;
                ix4Var2 = ix4Var3;
            }
            hy4Var2.a(ix4Var2);
            String str4 = ix4Var2.e;
            int i5 = ix4Var2.b;
            hy4Var4.a(ix4Var2);
            hy4 hy4Var6 = (hy4) hashMap.get(Integer.valueOf(i5));
            if (hy4Var6 == null) {
                int i6 = ix4Var2.b;
                hy4Var6 = new hy4(3, i6, a((String) map.get(Integer.valueOf(i6)), ix4Var2, iy4Var), ix4Var2, 16);
                hashMap.put(Integer.valueOf(i5), hy4Var6);
                if (num == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList.add(0, hy4Var6);
                    num = Integer.valueOf(i5);
                } else {
                    arrayList.add(hy4Var6);
                }
            }
            hy4Var6.a(ix4Var2);
            hy4 hy4Var7 = (hy4) hashMap2.get(Integer.valueOf(i5));
            if (hy4Var7 == null) {
                int i7 = ix4Var2.b;
                hy4Var7 = new hy4(4, i7, a((String) map.get(Integer.valueOf(i7)), ix4Var2, iy4Var), ix4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), hy4Var7);
                if (num2 == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList2.add(0, hy4Var7);
                    num2 = Integer.valueOf(i5);
                } else {
                    arrayList2.add(hy4Var7);
                }
            }
            hy4Var7.a(ix4Var2);
            i4 = i3 + 1;
            ix4VarArr3 = ix4VarArr;
            hy4Var3 = hy4Var2;
            length = i2;
        }
        int length2 = ix4VarArr2.length;
        hy4 hy4Var8 = null;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 >= length2) {
                break;
            }
            ix4 ix4Var4 = ix4VarArr2[i8];
            if (hy4Var8 == null) {
                hy4Var8 = new hy4(2, 0, iy4Var.c, ix4Var4, ix4VarArr2.length);
                if (hy4Var4 == null) {
                    i9 = 0;
                }
                if (hy4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), hy4Var8);
            }
            hy4 hy4Var9 = hy4Var8;
            if (hy4Var4 == null) {
                i = length2;
                hy4Var = hy4Var3;
                ix4Var = ix4Var4;
                hy4 hy4Var10 = new hy4(0, 0, str3, ix4Var, ix4VarArr2.length);
                arrayList.add(0, hy4Var10);
                hy4Var4 = hy4Var10;
            } else {
                i = length2;
                hy4Var = hy4Var3;
                ix4Var = ix4Var4;
            }
            hy4Var9.a(ix4Var);
            int i10 = ix4Var.b;
            hy4Var4.a(ix4Var);
            hy4 hy4Var11 = (hy4) hashMap.get(Integer.valueOf(i10));
            if (hy4Var11 == null) {
                int i11 = ix4Var.b;
                hy4Var11 = new hy4(3, i11, a((String) map.get(Integer.valueOf(i11)), ix4Var, iy4Var), ix4Var, 16);
                hashMap.put(Integer.valueOf(i10), hy4Var11);
                if (num == null && str != null && (str2 = ix4Var.e) != null && str2.startsWith(str)) {
                    arrayList.add(0, hy4Var11);
                    num = Integer.valueOf(i10);
                } else {
                    arrayList.add(hy4Var11);
                }
            }
            hy4Var11.a(ix4Var);
            i8++;
            hy4Var3 = hy4Var;
            hy4Var8 = hy4Var9;
            length2 = i;
        }
        hy4 hy4Var12 = hy4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        fx4 fx4Var2 = null;
        fx4 fx4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            hy4 hy4Var13 = (hy4) arrayList.get(i12);
            byte b = hy4Var13.a;
            if (b != 0 && b != 3) {
                z = false;
            } else {
                z = true;
            }
            fx4 f = f(jy4Var, hy4Var13.b(z));
            arrayList3.add(f);
            if (hy4Var13 == hy4Var4) {
                fx4Var3 = f;
            } else if (hy4Var13 == hy4Var8) {
                fx4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            hy4 hy4Var14 = (hy4) arrayList2.get(i13);
            fx4 f2 = f(jy4Var, hy4Var14.b(false));
            arrayList4.add(f2);
            if (hy4Var14 == hy4Var12) {
                fx4Var = f2;
            }
        }
        return new jy4(ix4VarArr, ix4VarArr2, map, iy4Var, fx4Var3, fx4Var, fx4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static ix4[] e(ix4[] ix4VarArr, int i, ix4[] ix4VarArr2, int i2, int i3) {
        ix4 ix4Var;
        int i4;
        ix4[] ix4VarArr3 = new ix4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (ix4.a(ix4VarArr[i5], ix4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                ix4Var = ix4VarArr[i5];
            } else {
                int i8 = i5;
                ix4Var = ix4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            ix4VarArr3[i6] = ix4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            ix4VarArr3[i6] = ix4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            ix4VarArr3[i6] = ix4VarArr2[i2];
            i6++;
            i2++;
        }
        return ix4VarArr3;
    }

    public static fx4 f(jy4 jy4Var, fx4 fx4Var) {
        fx4 fx4Var2;
        if (jy4Var != null) {
            fx4Var2 = jy4Var.d(fx4Var);
        } else {
            fx4Var2 = null;
        }
        if (fx4Var2 != null) {
            ix4[] ix4VarArr = fx4Var2.e;
            ix4 ix4Var = fx4Var2.d;
            ix4 ix4Var2 = fx4Var.d;
            ix4[] ix4VarArr2 = fx4Var.e;
            if (ix4Var == ix4Var2 && ix4VarArr.length == ix4VarArr2.length) {
                String str = fx4Var2.c;
                String str2 = fx4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < ix4VarArr.length; i++) {
                        if (ix4VarArr[i] == ix4VarArr2[i]) {
                        }
                    }
                    return fx4Var2;
                }
            }
        }
        return fx4Var;
    }

    public final ix4 c(int i, boolean z) {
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

    public final fx4 d(fx4 fx4Var) {
        List list;
        if (fx4Var != null) {
            byte b = fx4Var.a;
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
                            fx4 fx4Var2 = (fx4) list.get(i);
                            if (fx4Var2.a == b && fx4Var2.b == fx4Var.b) {
                                return fx4Var2;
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
