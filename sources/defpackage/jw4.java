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
public final class jw4 {
    public static final jw4 l = b(new kv4[0], new kv4[0], Collections.EMPTY_MAP, null, new iw4("", "", "", "", null), null);
    public final kv4[] a;
    public final kv4[] b;
    public final Map c;
    public final iw4 d;
    public final hv4 e;
    public final hv4 f;
    public final hv4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final kv4[] k;

    public jw4(kv4[] kv4VarArr, kv4[] kv4VarArr2, Map map, iw4 iw4Var, hv4 hv4Var, hv4 hv4Var2, hv4 hv4Var3, List list, List list2) {
        kv4 kv4Var;
        kv4 kv4Var2;
        this.a = kv4VarArr;
        this.b = kv4VarArr2;
        this.c = map;
        this.d = iw4Var;
        this.e = hv4Var;
        this.f = hv4Var2;
        this.g = hv4Var3;
        this.h = list;
        this.i = list2;
        int length = kv4VarArr.length + kv4VarArr2.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            if (i < kv4VarArr.length) {
                kv4Var2 = kv4VarArr[i];
            } else {
                kv4Var2 = kv4VarArr2[i - kv4VarArr.length];
            }
            jArr[i] = (kv4Var2.b() << 30) | i;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        kv4[] kv4VarArr3 = new kv4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            if (i3 < kv4VarArr.length) {
                kv4Var = kv4VarArr[i3];
            } else {
                kv4Var = kv4VarArr2[i3 - kv4VarArr.length];
            }
            kv4VarArr3[i2] = kv4Var;
        }
        this.j = jArr2;
        this.k = kv4VarArr3;
    }

    public static String a(String str, kv4 kv4Var, iw4 iw4Var) {
        int i;
        String str2;
        String str3;
        String str4 = kv4Var.e;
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
            bi2 bi2Var = iw4Var.e;
            if (bi2Var != null) {
                synchronized (bi2Var) {
                    if ("/sdcard".equals(str2)) {
                        str5 = ue6.M0(2131748934, null);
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
                                str5 = ue6.M0(2131748934, null);
                            } else {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    str3 = vh0.f(file);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null || str3.isEmpty()) {
                                    str3 = ue6.M0(2131745560, null);
                                }
                                str5 = str3;
                            }
                        }
                    }
                }
            } else if (str2.matches("/storage/emulated/\\d+") || str2.equals("/sdcard")) {
                str5 = iw4Var.d;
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
        return iw4Var.d;
    }

    public static jw4 b(kv4[] kv4VarArr, kv4[] kv4VarArr2, Map map, String str, iw4 iw4Var, jw4 jw4Var) {
        boolean z;
        int i;
        hw4 hw4Var;
        kv4 kv4Var;
        String str2;
        int i2;
        int i3;
        hw4 hw4Var2;
        kv4 kv4Var2;
        kv4[] kv4VarArr3 = kv4VarArr;
        String str3 = iw4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = kv4VarArr3.length;
        hv4 hv4Var = null;
        hw4 hw4Var3 = null;
        hw4 hw4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            kv4 kv4Var3 = kv4VarArr3[i4];
            if (hw4Var3 == null) {
                hw4Var3 = new hw4(1, 0, iw4Var.b, kv4Var3, kv4VarArr3.length);
                arrayList2.add(0, hw4Var3);
            }
            if (hw4Var4 == null) {
                hw4Var2 = hw4Var3;
                i2 = length;
                i3 = i4;
                kv4Var2 = kv4Var3;
                hw4 hw4Var5 = new hw4(0, 0, str3, kv4Var2, kv4VarArr3.length + kv4VarArr2.length);
                arrayList.add(0, hw4Var5);
                hw4Var4 = hw4Var5;
            } else {
                i2 = length;
                i3 = i4;
                hw4Var2 = hw4Var3;
                kv4Var2 = kv4Var3;
            }
            hw4Var2.a(kv4Var2);
            String str4 = kv4Var2.e;
            int i5 = kv4Var2.b;
            hw4Var4.a(kv4Var2);
            hw4 hw4Var6 = (hw4) hashMap.get(Integer.valueOf(i5));
            if (hw4Var6 == null) {
                int i6 = kv4Var2.b;
                hw4Var6 = new hw4(3, i6, a((String) map.get(Integer.valueOf(i6)), kv4Var2, iw4Var), kv4Var2, 16);
                hashMap.put(Integer.valueOf(i5), hw4Var6);
                if (num == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList.add(0, hw4Var6);
                    num = Integer.valueOf(i5);
                } else {
                    arrayList.add(hw4Var6);
                }
            }
            hw4Var6.a(kv4Var2);
            hw4 hw4Var7 = (hw4) hashMap2.get(Integer.valueOf(i5));
            if (hw4Var7 == null) {
                int i7 = kv4Var2.b;
                hw4Var7 = new hw4(4, i7, a((String) map.get(Integer.valueOf(i7)), kv4Var2, iw4Var), kv4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), hw4Var7);
                if (num2 == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList2.add(0, hw4Var7);
                    num2 = Integer.valueOf(i5);
                } else {
                    arrayList2.add(hw4Var7);
                }
            }
            hw4Var7.a(kv4Var2);
            i4 = i3 + 1;
            kv4VarArr3 = kv4VarArr;
            hw4Var3 = hw4Var2;
            length = i2;
        }
        int length2 = kv4VarArr2.length;
        hw4 hw4Var8 = null;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 >= length2) {
                break;
            }
            kv4 kv4Var4 = kv4VarArr2[i8];
            if (hw4Var8 == null) {
                hw4Var8 = new hw4(2, 0, iw4Var.c, kv4Var4, kv4VarArr2.length);
                if (hw4Var4 == null) {
                    i9 = 0;
                }
                if (hw4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), hw4Var8);
            }
            hw4 hw4Var9 = hw4Var8;
            if (hw4Var4 == null) {
                i = length2;
                hw4Var = hw4Var3;
                kv4Var = kv4Var4;
                hw4 hw4Var10 = new hw4(0, 0, str3, kv4Var, kv4VarArr2.length);
                arrayList.add(0, hw4Var10);
                hw4Var4 = hw4Var10;
            } else {
                i = length2;
                hw4Var = hw4Var3;
                kv4Var = kv4Var4;
            }
            hw4Var9.a(kv4Var);
            int i10 = kv4Var.b;
            hw4Var4.a(kv4Var);
            hw4 hw4Var11 = (hw4) hashMap.get(Integer.valueOf(i10));
            if (hw4Var11 == null) {
                int i11 = kv4Var.b;
                hw4Var11 = new hw4(3, i11, a((String) map.get(Integer.valueOf(i11)), kv4Var, iw4Var), kv4Var, 16);
                hashMap.put(Integer.valueOf(i10), hw4Var11);
                if (num == null && str != null && (str2 = kv4Var.e) != null && str2.startsWith(str)) {
                    arrayList.add(0, hw4Var11);
                    num = Integer.valueOf(i10);
                } else {
                    arrayList.add(hw4Var11);
                }
            }
            hw4Var11.a(kv4Var);
            i8++;
            hw4Var3 = hw4Var;
            hw4Var8 = hw4Var9;
            length2 = i;
        }
        hw4 hw4Var12 = hw4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        hv4 hv4Var2 = null;
        hv4 hv4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            hw4 hw4Var13 = (hw4) arrayList.get(i12);
            byte b = hw4Var13.a;
            if (b != 0 && b != 3) {
                z = false;
            } else {
                z = true;
            }
            hv4 f = f(jw4Var, hw4Var13.b(z));
            arrayList3.add(f);
            if (hw4Var13 == hw4Var4) {
                hv4Var3 = f;
            } else if (hw4Var13 == hw4Var8) {
                hv4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            hw4 hw4Var14 = (hw4) arrayList2.get(i13);
            hv4 f2 = f(jw4Var, hw4Var14.b(false));
            arrayList4.add(f2);
            if (hw4Var14 == hw4Var12) {
                hv4Var = f2;
            }
        }
        return new jw4(kv4VarArr, kv4VarArr2, map, iw4Var, hv4Var3, hv4Var, hv4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static kv4[] e(kv4[] kv4VarArr, int i, kv4[] kv4VarArr2, int i2, int i3) {
        kv4 kv4Var;
        int i4;
        kv4[] kv4VarArr3 = new kv4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (kv4.a(kv4VarArr[i5], kv4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                kv4Var = kv4VarArr[i5];
            } else {
                int i8 = i5;
                kv4Var = kv4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            kv4VarArr3[i6] = kv4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            kv4VarArr3[i6] = kv4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            kv4VarArr3[i6] = kv4VarArr2[i2];
            i6++;
            i2++;
        }
        return kv4VarArr3;
    }

    public static hv4 f(jw4 jw4Var, hv4 hv4Var) {
        hv4 hv4Var2;
        if (jw4Var != null) {
            hv4Var2 = jw4Var.d(hv4Var);
        } else {
            hv4Var2 = null;
        }
        if (hv4Var2 != null) {
            kv4[] kv4VarArr = hv4Var2.e;
            kv4 kv4Var = hv4Var2.d;
            kv4 kv4Var2 = hv4Var.d;
            kv4[] kv4VarArr2 = hv4Var.e;
            if (kv4Var == kv4Var2 && kv4VarArr.length == kv4VarArr2.length) {
                String str = hv4Var2.c;
                String str2 = hv4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < kv4VarArr.length; i++) {
                        if (kv4VarArr[i] == kv4VarArr2[i]) {
                        }
                    }
                    return hv4Var2;
                }
            }
        }
        return hv4Var;
    }

    public final kv4 c(int i, boolean z) {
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

    public final hv4 d(hv4 hv4Var) {
        List list;
        if (hv4Var != null) {
            byte b = hv4Var.a;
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
                            hv4 hv4Var2 = (hv4) list.get(i);
                            if (hv4Var2.a == b && hv4Var2.b == hv4Var.b) {
                                return hv4Var2;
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
