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
public final class kw4 {
    public static final kw4 l = b(new lv4[0], new lv4[0], Collections.EMPTY_MAP, null, new jw4("", "", "", "", null), null);
    public final lv4[] a;
    public final lv4[] b;
    public final Map c;
    public final jw4 d;
    public final iv4 e;
    public final iv4 f;
    public final iv4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final lv4[] k;

    public kw4(lv4[] lv4VarArr, lv4[] lv4VarArr2, Map map, jw4 jw4Var, iv4 iv4Var, iv4 iv4Var2, iv4 iv4Var3, List list, List list2) {
        lv4 lv4Var;
        lv4 lv4Var2;
        this.a = lv4VarArr;
        this.b = lv4VarArr2;
        this.c = map;
        this.d = jw4Var;
        this.e = iv4Var;
        this.f = iv4Var2;
        this.g = iv4Var3;
        this.h = list;
        this.i = list2;
        int length = lv4VarArr.length + lv4VarArr2.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            if (i < lv4VarArr.length) {
                lv4Var2 = lv4VarArr[i];
            } else {
                lv4Var2 = lv4VarArr2[i - lv4VarArr.length];
            }
            jArr[i] = (lv4Var2.b() << 30) | i;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        lv4[] lv4VarArr3 = new lv4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            if (i3 < lv4VarArr.length) {
                lv4Var = lv4VarArr[i3];
            } else {
                lv4Var = lv4VarArr2[i3 - lv4VarArr.length];
            }
            lv4VarArr3[i2] = lv4Var;
        }
        this.j = jArr2;
        this.k = lv4VarArr3;
    }

    public static String a(String str, lv4 lv4Var, jw4 jw4Var) {
        int i;
        String str2;
        String str3;
        String str4 = lv4Var.e;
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
            bi2 bi2Var = jw4Var.e;
            if (bi2Var != null) {
                synchronized (bi2Var) {
                    if ("/sdcard".equals(str2)) {
                        str5 = ve6.M0(2131748934, null);
                    } else {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) bi2Var.c) == null || elapsedRealtime - bi2Var.b > 10000) {
                            bi2Var.c = gl.d1();
                            bi2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i2 >= ((ArrayList) bi2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) bi2Var.c).get(i2);
                            if (!str2.equals(file.getAbsolutePath())) {
                                i2++;
                            } else if (i2 == 0) {
                                str5 = ve6.M0(2131748934, null);
                            } else {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    str3 = vh0.f(file);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null || str3.isEmpty()) {
                                    str3 = ve6.M0(2131745560, null);
                                }
                                str5 = str3;
                            }
                        }
                    }
                }
            } else if (str2.matches("/storage/emulated/\\d+") || str2.equals("/sdcard")) {
                str5 = jw4Var.d;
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
        return jw4Var.d;
    }

    public static kw4 b(lv4[] lv4VarArr, lv4[] lv4VarArr2, Map map, String str, jw4 jw4Var, kw4 kw4Var) {
        boolean z;
        int i;
        iw4 iw4Var;
        lv4 lv4Var;
        String str2;
        int i2;
        int i3;
        iw4 iw4Var2;
        lv4 lv4Var2;
        lv4[] lv4VarArr3 = lv4VarArr;
        String str3 = jw4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = lv4VarArr3.length;
        iv4 iv4Var = null;
        iw4 iw4Var3 = null;
        iw4 iw4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            lv4 lv4Var3 = lv4VarArr3[i4];
            if (iw4Var3 == null) {
                iw4Var3 = new iw4(1, 0, jw4Var.b, lv4Var3, lv4VarArr3.length);
                arrayList2.add(0, iw4Var3);
            }
            if (iw4Var4 == null) {
                iw4Var2 = iw4Var3;
                i2 = length;
                i3 = i4;
                lv4Var2 = lv4Var3;
                iw4 iw4Var5 = new iw4(0, 0, str3, lv4Var2, lv4VarArr3.length + lv4VarArr2.length);
                arrayList.add(0, iw4Var5);
                iw4Var4 = iw4Var5;
            } else {
                i2 = length;
                i3 = i4;
                iw4Var2 = iw4Var3;
                lv4Var2 = lv4Var3;
            }
            iw4Var2.a(lv4Var2);
            String str4 = lv4Var2.e;
            int i5 = lv4Var2.b;
            iw4Var4.a(lv4Var2);
            iw4 iw4Var6 = (iw4) hashMap.get(Integer.valueOf(i5));
            if (iw4Var6 == null) {
                int i6 = lv4Var2.b;
                iw4Var6 = new iw4(3, i6, a((String) map.get(Integer.valueOf(i6)), lv4Var2, jw4Var), lv4Var2, 16);
                hashMap.put(Integer.valueOf(i5), iw4Var6);
                if (num == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList.add(0, iw4Var6);
                    num = Integer.valueOf(i5);
                } else {
                    arrayList.add(iw4Var6);
                }
            }
            iw4Var6.a(lv4Var2);
            iw4 iw4Var7 = (iw4) hashMap2.get(Integer.valueOf(i5));
            if (iw4Var7 == null) {
                int i7 = lv4Var2.b;
                iw4Var7 = new iw4(4, i7, a((String) map.get(Integer.valueOf(i7)), lv4Var2, jw4Var), lv4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), iw4Var7);
                if (num2 == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList2.add(0, iw4Var7);
                    num2 = Integer.valueOf(i5);
                } else {
                    arrayList2.add(iw4Var7);
                }
            }
            iw4Var7.a(lv4Var2);
            i4 = i3 + 1;
            lv4VarArr3 = lv4VarArr;
            iw4Var3 = iw4Var2;
            length = i2;
        }
        int length2 = lv4VarArr2.length;
        iw4 iw4Var8 = null;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 >= length2) {
                break;
            }
            lv4 lv4Var4 = lv4VarArr2[i8];
            if (iw4Var8 == null) {
                iw4Var8 = new iw4(2, 0, jw4Var.c, lv4Var4, lv4VarArr2.length);
                if (iw4Var4 == null) {
                    i9 = 0;
                }
                if (iw4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), iw4Var8);
            }
            iw4 iw4Var9 = iw4Var8;
            if (iw4Var4 == null) {
                i = length2;
                iw4Var = iw4Var3;
                lv4Var = lv4Var4;
                iw4 iw4Var10 = new iw4(0, 0, str3, lv4Var, lv4VarArr2.length);
                arrayList.add(0, iw4Var10);
                iw4Var4 = iw4Var10;
            } else {
                i = length2;
                iw4Var = iw4Var3;
                lv4Var = lv4Var4;
            }
            iw4Var9.a(lv4Var);
            int i10 = lv4Var.b;
            iw4Var4.a(lv4Var);
            iw4 iw4Var11 = (iw4) hashMap.get(Integer.valueOf(i10));
            if (iw4Var11 == null) {
                int i11 = lv4Var.b;
                iw4Var11 = new iw4(3, i11, a((String) map.get(Integer.valueOf(i11)), lv4Var, jw4Var), lv4Var, 16);
                hashMap.put(Integer.valueOf(i10), iw4Var11);
                if (num == null && str != null && (str2 = lv4Var.e) != null && str2.startsWith(str)) {
                    arrayList.add(0, iw4Var11);
                    num = Integer.valueOf(i10);
                } else {
                    arrayList.add(iw4Var11);
                }
            }
            iw4Var11.a(lv4Var);
            i8++;
            iw4Var3 = iw4Var;
            iw4Var8 = iw4Var9;
            length2 = i;
        }
        iw4 iw4Var12 = iw4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        iv4 iv4Var2 = null;
        iv4 iv4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            iw4 iw4Var13 = (iw4) arrayList.get(i12);
            byte b = iw4Var13.a;
            if (b != 0 && b != 3) {
                z = false;
            } else {
                z = true;
            }
            iv4 f = f(kw4Var, iw4Var13.b(z));
            arrayList3.add(f);
            if (iw4Var13 == iw4Var4) {
                iv4Var3 = f;
            } else if (iw4Var13 == iw4Var8) {
                iv4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            iw4 iw4Var14 = (iw4) arrayList2.get(i13);
            iv4 f2 = f(kw4Var, iw4Var14.b(false));
            arrayList4.add(f2);
            if (iw4Var14 == iw4Var12) {
                iv4Var = f2;
            }
        }
        return new kw4(lv4VarArr, lv4VarArr2, map, jw4Var, iv4Var3, iv4Var, iv4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static lv4[] e(lv4[] lv4VarArr, int i, lv4[] lv4VarArr2, int i2, int i3) {
        lv4 lv4Var;
        int i4;
        lv4[] lv4VarArr3 = new lv4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (lv4.a(lv4VarArr[i5], lv4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                lv4Var = lv4VarArr[i5];
            } else {
                int i8 = i5;
                lv4Var = lv4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            lv4VarArr3[i6] = lv4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            lv4VarArr3[i6] = lv4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            lv4VarArr3[i6] = lv4VarArr2[i2];
            i6++;
            i2++;
        }
        return lv4VarArr3;
    }

    public static iv4 f(kw4 kw4Var, iv4 iv4Var) {
        iv4 iv4Var2;
        if (kw4Var != null) {
            iv4Var2 = kw4Var.d(iv4Var);
        } else {
            iv4Var2 = null;
        }
        if (iv4Var2 != null) {
            lv4[] lv4VarArr = iv4Var2.e;
            lv4 lv4Var = iv4Var2.d;
            lv4 lv4Var2 = iv4Var.d;
            lv4[] lv4VarArr2 = iv4Var.e;
            if (lv4Var == lv4Var2 && lv4VarArr.length == lv4VarArr2.length) {
                String str = iv4Var2.c;
                String str2 = iv4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < lv4VarArr.length; i++) {
                        if (lv4VarArr[i] == lv4VarArr2[i]) {
                        }
                    }
                    return iv4Var2;
                }
            }
        }
        return iv4Var;
    }

    public final lv4 c(int i, boolean z) {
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

    public final iv4 d(iv4 iv4Var) {
        List list;
        if (iv4Var != null) {
            byte b = iv4Var.a;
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
                            iv4 iv4Var2 = (iv4) list.get(i);
                            if (iv4Var2.a == b && iv4Var2.b == iv4Var.b) {
                                return iv4Var2;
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
