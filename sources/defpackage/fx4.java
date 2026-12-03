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
public final class fx4 {
    public static final fx4 l = b(new fw4[0], new fw4[0], Collections.EMPTY_MAP, null, new ex4("", "", "", "", null), null);
    public final fw4[] a;
    public final fw4[] b;
    public final Map c;
    public final ex4 d;
    public final cw4 e;
    public final cw4 f;
    public final cw4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final fw4[] k;

    public fx4(fw4[] fw4VarArr, fw4[] fw4VarArr2, Map map, ex4 ex4Var, cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, List list, List list2) {
        fw4 fw4Var;
        fw4 fw4Var2;
        this.a = fw4VarArr;
        this.b = fw4VarArr2;
        this.c = map;
        this.d = ex4Var;
        this.e = cw4Var;
        this.f = cw4Var2;
        this.g = cw4Var3;
        this.h = list;
        this.i = list2;
        int length = fw4VarArr.length + fw4VarArr2.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            if (i < fw4VarArr.length) {
                fw4Var2 = fw4VarArr[i];
            } else {
                fw4Var2 = fw4VarArr2[i - fw4VarArr.length];
            }
            jArr[i] = (fw4Var2.b() << 30) | i;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        fw4[] fw4VarArr3 = new fw4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            if (i3 < fw4VarArr.length) {
                fw4Var = fw4VarArr[i3];
            } else {
                fw4Var = fw4VarArr2[i3 - fw4VarArr.length];
            }
            fw4VarArr3[i2] = fw4Var;
        }
        this.j = jArr2;
        this.k = fw4VarArr3;
    }

    public static String a(String str, fw4 fw4Var, ex4 ex4Var) {
        int i;
        String str2;
        String str3;
        String str4 = fw4Var.e;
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
            pi2 pi2Var = ex4Var.e;
            if (pi2Var != null) {
                synchronized (pi2Var) {
                    if ("/sdcard".equals(str2)) {
                        str5 = qf6.M0(2131748934, null);
                    } else {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) pi2Var.c) == null || elapsedRealtime - pi2Var.b > 10000) {
                            pi2Var.c = pl.e1();
                            pi2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i2 >= ((ArrayList) pi2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) pi2Var.c).get(i2);
                            if (!str2.equals(file.getAbsolutePath())) {
                                i2++;
                            } else if (i2 == 0) {
                                str5 = qf6.M0(2131748934, null);
                            } else {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    str3 = ji0.f(file);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null || str3.isEmpty()) {
                                    str3 = qf6.M0(2131745552, null);
                                }
                                str5 = str3;
                            }
                        }
                    }
                }
            } else if (str2.matches("/storage/emulated/\\d+") || str2.equals("/sdcard")) {
                str5 = ex4Var.d;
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
        return ex4Var.d;
    }

    public static fx4 b(fw4[] fw4VarArr, fw4[] fw4VarArr2, Map map, String str, ex4 ex4Var, fx4 fx4Var) {
        boolean z;
        int i;
        dx4 dx4Var;
        fw4 fw4Var;
        String str2;
        int i2;
        int i3;
        dx4 dx4Var2;
        fw4 fw4Var2;
        fw4[] fw4VarArr3 = fw4VarArr;
        String str3 = ex4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = fw4VarArr3.length;
        cw4 cw4Var = null;
        dx4 dx4Var3 = null;
        dx4 dx4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            fw4 fw4Var3 = fw4VarArr3[i4];
            if (dx4Var3 == null) {
                dx4Var3 = new dx4(1, 0, ex4Var.b, fw4Var3, fw4VarArr3.length);
                arrayList2.add(0, dx4Var3);
            }
            if (dx4Var4 == null) {
                dx4Var2 = dx4Var3;
                i2 = length;
                i3 = i4;
                fw4Var2 = fw4Var3;
                dx4 dx4Var5 = new dx4(0, 0, str3, fw4Var2, fw4VarArr3.length + fw4VarArr2.length);
                arrayList.add(0, dx4Var5);
                dx4Var4 = dx4Var5;
            } else {
                i2 = length;
                i3 = i4;
                dx4Var2 = dx4Var3;
                fw4Var2 = fw4Var3;
            }
            dx4Var2.a(fw4Var2);
            String str4 = fw4Var2.e;
            int i5 = fw4Var2.b;
            dx4Var4.a(fw4Var2);
            dx4 dx4Var6 = (dx4) hashMap.get(Integer.valueOf(i5));
            if (dx4Var6 == null) {
                int i6 = fw4Var2.b;
                dx4Var6 = new dx4(3, i6, a((String) map.get(Integer.valueOf(i6)), fw4Var2, ex4Var), fw4Var2, 16);
                hashMap.put(Integer.valueOf(i5), dx4Var6);
                if (num == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList.add(0, dx4Var6);
                    num = Integer.valueOf(i5);
                } else {
                    arrayList.add(dx4Var6);
                }
            }
            dx4Var6.a(fw4Var2);
            dx4 dx4Var7 = (dx4) hashMap2.get(Integer.valueOf(i5));
            if (dx4Var7 == null) {
                int i7 = fw4Var2.b;
                dx4Var7 = new dx4(4, i7, a((String) map.get(Integer.valueOf(i7)), fw4Var2, ex4Var), fw4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), dx4Var7);
                if (num2 == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList2.add(0, dx4Var7);
                    num2 = Integer.valueOf(i5);
                } else {
                    arrayList2.add(dx4Var7);
                }
            }
            dx4Var7.a(fw4Var2);
            i4 = i3 + 1;
            fw4VarArr3 = fw4VarArr;
            dx4Var3 = dx4Var2;
            length = i2;
        }
        int length2 = fw4VarArr2.length;
        dx4 dx4Var8 = null;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 >= length2) {
                break;
            }
            fw4 fw4Var4 = fw4VarArr2[i8];
            if (dx4Var8 == null) {
                dx4Var8 = new dx4(2, 0, ex4Var.c, fw4Var4, fw4VarArr2.length);
                if (dx4Var4 == null) {
                    i9 = 0;
                }
                if (dx4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), dx4Var8);
            }
            dx4 dx4Var9 = dx4Var8;
            if (dx4Var4 == null) {
                i = length2;
                dx4Var = dx4Var3;
                fw4Var = fw4Var4;
                dx4 dx4Var10 = new dx4(0, 0, str3, fw4Var, fw4VarArr2.length);
                arrayList.add(0, dx4Var10);
                dx4Var4 = dx4Var10;
            } else {
                i = length2;
                dx4Var = dx4Var3;
                fw4Var = fw4Var4;
            }
            dx4Var9.a(fw4Var);
            int i10 = fw4Var.b;
            dx4Var4.a(fw4Var);
            dx4 dx4Var11 = (dx4) hashMap.get(Integer.valueOf(i10));
            if (dx4Var11 == null) {
                int i11 = fw4Var.b;
                dx4Var11 = new dx4(3, i11, a((String) map.get(Integer.valueOf(i11)), fw4Var, ex4Var), fw4Var, 16);
                hashMap.put(Integer.valueOf(i10), dx4Var11);
                if (num == null && str != null && (str2 = fw4Var.e) != null && str2.startsWith(str)) {
                    arrayList.add(0, dx4Var11);
                    num = Integer.valueOf(i10);
                } else {
                    arrayList.add(dx4Var11);
                }
            }
            dx4Var11.a(fw4Var);
            i8++;
            dx4Var3 = dx4Var;
            dx4Var8 = dx4Var9;
            length2 = i;
        }
        dx4 dx4Var12 = dx4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        cw4 cw4Var2 = null;
        cw4 cw4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            dx4 dx4Var13 = (dx4) arrayList.get(i12);
            byte b = dx4Var13.a;
            if (b != 0 && b != 3) {
                z = false;
            } else {
                z = true;
            }
            cw4 f = f(fx4Var, dx4Var13.b(z));
            arrayList3.add(f);
            if (dx4Var13 == dx4Var4) {
                cw4Var3 = f;
            } else if (dx4Var13 == dx4Var8) {
                cw4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            dx4 dx4Var14 = (dx4) arrayList2.get(i13);
            cw4 f2 = f(fx4Var, dx4Var14.b(false));
            arrayList4.add(f2);
            if (dx4Var14 == dx4Var12) {
                cw4Var = f2;
            }
        }
        return new fx4(fw4VarArr, fw4VarArr2, map, ex4Var, cw4Var3, cw4Var, cw4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static fw4[] e(fw4[] fw4VarArr, int i, fw4[] fw4VarArr2, int i2, int i3) {
        fw4 fw4Var;
        int i4;
        fw4[] fw4VarArr3 = new fw4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (fw4.a(fw4VarArr[i5], fw4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                fw4Var = fw4VarArr[i5];
            } else {
                int i8 = i5;
                fw4Var = fw4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            fw4VarArr3[i6] = fw4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            fw4VarArr3[i6] = fw4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            fw4VarArr3[i6] = fw4VarArr2[i2];
            i6++;
            i2++;
        }
        return fw4VarArr3;
    }

    public static cw4 f(fx4 fx4Var, cw4 cw4Var) {
        cw4 cw4Var2;
        if (fx4Var != null) {
            cw4Var2 = fx4Var.d(cw4Var);
        } else {
            cw4Var2 = null;
        }
        if (cw4Var2 != null) {
            fw4[] fw4VarArr = cw4Var2.e;
            fw4 fw4Var = cw4Var2.d;
            fw4 fw4Var2 = cw4Var.d;
            fw4[] fw4VarArr2 = cw4Var.e;
            if (fw4Var == fw4Var2 && fw4VarArr.length == fw4VarArr2.length) {
                String str = cw4Var2.c;
                String str2 = cw4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < fw4VarArr.length; i++) {
                        if (fw4VarArr[i] == fw4VarArr2[i]) {
                        }
                    }
                    return cw4Var2;
                }
            }
        }
        return cw4Var;
    }

    public final fw4 c(int i, boolean z) {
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

    public final cw4 d(cw4 cw4Var) {
        List list;
        if (cw4Var != null) {
            byte b = cw4Var.a;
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
                            cw4 cw4Var2 = (cw4) list.get(i);
                            if (cw4Var2.a == b && cw4Var2.b == cw4Var.b) {
                                return cw4Var2;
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
