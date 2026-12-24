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
public final class sy4 {
    public static final sy4 l = b(new sx4[0], new sx4[0], Collections.EMPTY_MAP, null, new ry4("", "", "", "", null), null);
    public final sx4[] a;
    public final sx4[] b;
    public final Map c;
    public final ry4 d;
    public final px4 e;
    public final px4 f;
    public final px4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final sx4[] k;

    public sy4(sx4[] sx4VarArr, sx4[] sx4VarArr2, Map map, ry4 ry4Var, px4 px4Var, px4 px4Var2, px4 px4Var3, List list, List list2) {
        sx4 sx4Var;
        sx4 sx4Var2;
        this.a = sx4VarArr;
        this.b = sx4VarArr2;
        this.c = map;
        this.d = ry4Var;
        this.e = px4Var;
        this.f = px4Var2;
        this.g = px4Var3;
        this.h = list;
        this.i = list2;
        int length = sx4VarArr.length + sx4VarArr2.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            if (i < sx4VarArr.length) {
                sx4Var2 = sx4VarArr[i];
            } else {
                sx4Var2 = sx4VarArr2[i - sx4VarArr.length];
            }
            jArr[i] = (sx4Var2.b() << 30) | i;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        sx4[] sx4VarArr3 = new sx4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            if (i3 < sx4VarArr.length) {
                sx4Var = sx4VarArr[i3];
            } else {
                sx4Var = sx4VarArr2[i3 - sx4VarArr.length];
            }
            sx4VarArr3[i2] = sx4Var;
        }
        this.j = jArr2;
        this.k = sx4VarArr3;
    }

    public static String a(String str, sx4 sx4Var, ry4 ry4Var) {
        int i;
        String str2;
        String str3;
        String str4 = sx4Var.e;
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
            jj2 jj2Var = ry4Var.e;
            if (jj2Var != null) {
                synchronized (jj2Var) {
                    if ("/sdcard".equals(str2)) {
                        str5 = wi6.M0(2131748860, null);
                    } else {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) jj2Var.c) == null || elapsedRealtime - jj2Var.b > 10000) {
                            jj2Var.c = bm.g1();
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
                                str5 = wi6.M0(2131748860, null);
                            } else {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    str3 = ui0.f(file);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null || str3.isEmpty()) {
                                    str3 = wi6.M0(2131745430, null);
                                }
                                str5 = str3;
                            }
                        }
                    }
                }
            } else if (str2.matches("/storage/emulated/\\d+") || str2.equals("/sdcard")) {
                str5 = ry4Var.d;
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
        return ry4Var.d;
    }

    public static sy4 b(sx4[] sx4VarArr, sx4[] sx4VarArr2, Map map, String str, ry4 ry4Var, sy4 sy4Var) {
        boolean z;
        int i;
        qy4 qy4Var;
        sx4 sx4Var;
        String str2;
        int i2;
        int i3;
        qy4 qy4Var2;
        sx4 sx4Var2;
        sx4[] sx4VarArr3 = sx4VarArr;
        String str3 = ry4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = sx4VarArr3.length;
        px4 px4Var = null;
        qy4 qy4Var3 = null;
        qy4 qy4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            sx4 sx4Var3 = sx4VarArr3[i4];
            if (qy4Var3 == null) {
                qy4Var3 = new qy4(1, 0, ry4Var.b, sx4Var3, sx4VarArr3.length);
                arrayList2.add(0, qy4Var3);
            }
            if (qy4Var4 == null) {
                qy4Var2 = qy4Var3;
                i2 = length;
                i3 = i4;
                sx4Var2 = sx4Var3;
                qy4 qy4Var5 = new qy4(0, 0, str3, sx4Var2, sx4VarArr3.length + sx4VarArr2.length);
                arrayList.add(0, qy4Var5);
                qy4Var4 = qy4Var5;
            } else {
                i2 = length;
                i3 = i4;
                qy4Var2 = qy4Var3;
                sx4Var2 = sx4Var3;
            }
            qy4Var2.a(sx4Var2);
            String str4 = sx4Var2.e;
            int i5 = sx4Var2.b;
            qy4Var4.a(sx4Var2);
            qy4 qy4Var6 = (qy4) hashMap.get(Integer.valueOf(i5));
            if (qy4Var6 == null) {
                int i6 = sx4Var2.b;
                qy4Var6 = new qy4(3, i6, a((String) map.get(Integer.valueOf(i6)), sx4Var2, ry4Var), sx4Var2, 16);
                hashMap.put(Integer.valueOf(i5), qy4Var6);
                if (num == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList.add(0, qy4Var6);
                    num = Integer.valueOf(i5);
                } else {
                    arrayList.add(qy4Var6);
                }
            }
            qy4Var6.a(sx4Var2);
            qy4 qy4Var7 = (qy4) hashMap2.get(Integer.valueOf(i5));
            if (qy4Var7 == null) {
                int i7 = sx4Var2.b;
                qy4Var7 = new qy4(4, i7, a((String) map.get(Integer.valueOf(i7)), sx4Var2, ry4Var), sx4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), qy4Var7);
                if (num2 == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList2.add(0, qy4Var7);
                    num2 = Integer.valueOf(i5);
                } else {
                    arrayList2.add(qy4Var7);
                }
            }
            qy4Var7.a(sx4Var2);
            i4 = i3 + 1;
            sx4VarArr3 = sx4VarArr;
            qy4Var3 = qy4Var2;
            length = i2;
        }
        int length2 = sx4VarArr2.length;
        qy4 qy4Var8 = null;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 >= length2) {
                break;
            }
            sx4 sx4Var4 = sx4VarArr2[i8];
            if (qy4Var8 == null) {
                qy4Var8 = new qy4(2, 0, ry4Var.c, sx4Var4, sx4VarArr2.length);
                if (qy4Var4 == null) {
                    i9 = 0;
                }
                if (qy4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), qy4Var8);
            }
            qy4 qy4Var9 = qy4Var8;
            if (qy4Var4 == null) {
                i = length2;
                qy4Var = qy4Var3;
                sx4Var = sx4Var4;
                qy4 qy4Var10 = new qy4(0, 0, str3, sx4Var, sx4VarArr2.length);
                arrayList.add(0, qy4Var10);
                qy4Var4 = qy4Var10;
            } else {
                i = length2;
                qy4Var = qy4Var3;
                sx4Var = sx4Var4;
            }
            qy4Var9.a(sx4Var);
            int i10 = sx4Var.b;
            qy4Var4.a(sx4Var);
            qy4 qy4Var11 = (qy4) hashMap.get(Integer.valueOf(i10));
            if (qy4Var11 == null) {
                int i11 = sx4Var.b;
                qy4Var11 = new qy4(3, i11, a((String) map.get(Integer.valueOf(i11)), sx4Var, ry4Var), sx4Var, 16);
                hashMap.put(Integer.valueOf(i10), qy4Var11);
                if (num == null && str != null && (str2 = sx4Var.e) != null && str2.startsWith(str)) {
                    arrayList.add(0, qy4Var11);
                    num = Integer.valueOf(i10);
                } else {
                    arrayList.add(qy4Var11);
                }
            }
            qy4Var11.a(sx4Var);
            i8++;
            qy4Var3 = qy4Var;
            qy4Var8 = qy4Var9;
            length2 = i;
        }
        qy4 qy4Var12 = qy4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        px4 px4Var2 = null;
        px4 px4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            qy4 qy4Var13 = (qy4) arrayList.get(i12);
            byte b = qy4Var13.a;
            if (b != 0 && b != 3) {
                z = false;
            } else {
                z = true;
            }
            px4 f = f(sy4Var, qy4Var13.b(z));
            arrayList3.add(f);
            if (qy4Var13 == qy4Var4) {
                px4Var3 = f;
            } else if (qy4Var13 == qy4Var8) {
                px4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            qy4 qy4Var14 = (qy4) arrayList2.get(i13);
            px4 f2 = f(sy4Var, qy4Var14.b(false));
            arrayList4.add(f2);
            if (qy4Var14 == qy4Var12) {
                px4Var = f2;
            }
        }
        return new sy4(sx4VarArr, sx4VarArr2, map, ry4Var, px4Var3, px4Var, px4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static sx4[] e(sx4[] sx4VarArr, int i, sx4[] sx4VarArr2, int i2, int i3) {
        sx4 sx4Var;
        int i4;
        sx4[] sx4VarArr3 = new sx4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (sx4.a(sx4VarArr[i5], sx4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                sx4Var = sx4VarArr[i5];
            } else {
                int i8 = i5;
                sx4Var = sx4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            sx4VarArr3[i6] = sx4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            sx4VarArr3[i6] = sx4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            sx4VarArr3[i6] = sx4VarArr2[i2];
            i6++;
            i2++;
        }
        return sx4VarArr3;
    }

    public static px4 f(sy4 sy4Var, px4 px4Var) {
        px4 px4Var2;
        if (sy4Var != null) {
            px4Var2 = sy4Var.d(px4Var);
        } else {
            px4Var2 = null;
        }
        if (px4Var2 != null) {
            sx4[] sx4VarArr = px4Var2.e;
            sx4 sx4Var = px4Var2.d;
            sx4 sx4Var2 = px4Var.d;
            sx4[] sx4VarArr2 = px4Var.e;
            if (sx4Var == sx4Var2 && sx4VarArr.length == sx4VarArr2.length) {
                String str = px4Var2.c;
                String str2 = px4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < sx4VarArr.length; i++) {
                        if (sx4VarArr[i] == sx4VarArr2[i]) {
                        }
                    }
                    return px4Var2;
                }
            }
        }
        return px4Var;
    }

    public final sx4 c(int i, boolean z) {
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

    public final px4 d(px4 px4Var) {
        List list;
        if (px4Var != null) {
            byte b = px4Var.a;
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
                            px4 px4Var2 = (px4) list.get(i);
                            if (px4Var2.a == b && px4Var2.b == px4Var.b) {
                                return px4Var2;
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
