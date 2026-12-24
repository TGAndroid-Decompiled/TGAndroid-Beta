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
public final class t35 {
    public static final t35 l = b(new u25[0], new u25[0], Collections.EMPTY_MAP, null, new s35("", "", "", "", null), null);
    public final u25[] a;
    public final u25[] b;
    public final Map c;
    public final s35 d;
    public final r25 e;
    public final r25 f;
    public final r25 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final u25[] k;

    public t35(u25[] u25VarArr, u25[] u25VarArr2, Map map, s35 s35Var, r25 r25Var, r25 r25Var2, r25 r25Var3, List list, List list2) {
        u25 u25Var;
        u25 u25Var2;
        this.a = u25VarArr;
        this.b = u25VarArr2;
        this.c = map;
        this.d = s35Var;
        this.e = r25Var;
        this.f = r25Var2;
        this.g = r25Var3;
        this.h = list;
        this.i = list2;
        int length = u25VarArr.length + u25VarArr2.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            if (i < u25VarArr.length) {
                u25Var2 = u25VarArr[i];
            } else {
                u25Var2 = u25VarArr2[i - u25VarArr.length];
            }
            jArr[i] = (u25Var2.b() << 30) | i;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        u25[] u25VarArr3 = new u25[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            if (i3 < u25VarArr.length) {
                u25Var = u25VarArr[i3];
            } else {
                u25Var = u25VarArr2[i3 - u25VarArr.length];
            }
            u25VarArr3[i2] = u25Var;
        }
        this.j = jArr2;
        this.k = u25VarArr3;
    }

    public static String a(String str, u25 u25Var, s35 s35Var) {
        int i;
        String str2;
        String str3;
        String str4 = u25Var.e;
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
            pl2 pl2Var = s35Var.e;
            if (pl2Var != null) {
                synchronized (pl2Var) {
                    if ("/sdcard".equals(str2)) {
                        str5 = xo6.M0(2131748827, null);
                    } else {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) pl2Var.c) == null || elapsedRealtime - pl2Var.b > 10000) {
                            pl2Var.c = cn.g1();
                            pl2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i2 >= ((ArrayList) pl2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) pl2Var.c).get(i2);
                            if (!str2.equals(file.getAbsolutePath())) {
                                i2++;
                            } else if (i2 == 0) {
                                str5 = xo6.M0(2131748827, null);
                            } else {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    str3 = gk0.f(file);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null || str3.isEmpty()) {
                                    str3 = xo6.M0(2131745399, null);
                                }
                                str5 = str3;
                            }
                        }
                    }
                }
            } else if (str2.matches("/storage/emulated/\\d+") || str2.equals("/sdcard")) {
                str5 = s35Var.d;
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
        return s35Var.d;
    }

    public static t35 b(u25[] u25VarArr, u25[] u25VarArr2, Map map, String str, s35 s35Var, t35 t35Var) {
        boolean z;
        int i;
        r35 r35Var;
        u25 u25Var;
        String str2;
        int i2;
        int i3;
        r35 r35Var2;
        u25 u25Var2;
        u25[] u25VarArr3 = u25VarArr;
        String str3 = s35Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = u25VarArr3.length;
        r25 r25Var = null;
        r35 r35Var3 = null;
        r35 r35Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            u25 u25Var3 = u25VarArr3[i4];
            if (r35Var3 == null) {
                r35Var3 = new r35(1, 0, s35Var.b, u25Var3, u25VarArr3.length);
                arrayList2.add(0, r35Var3);
            }
            if (r35Var4 == null) {
                r35Var2 = r35Var3;
                i2 = length;
                i3 = i4;
                u25Var2 = u25Var3;
                r35 r35Var5 = new r35(0, 0, str3, u25Var2, u25VarArr3.length + u25VarArr2.length);
                arrayList.add(0, r35Var5);
                r35Var4 = r35Var5;
            } else {
                i2 = length;
                i3 = i4;
                r35Var2 = r35Var3;
                u25Var2 = u25Var3;
            }
            r35Var2.a(u25Var2);
            String str4 = u25Var2.e;
            int i5 = u25Var2.b;
            r35Var4.a(u25Var2);
            r35 r35Var6 = (r35) hashMap.get(Integer.valueOf(i5));
            if (r35Var6 == null) {
                int i6 = u25Var2.b;
                r35Var6 = new r35(3, i6, a((String) map.get(Integer.valueOf(i6)), u25Var2, s35Var), u25Var2, 16);
                hashMap.put(Integer.valueOf(i5), r35Var6);
                if (num == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList.add(0, r35Var6);
                    num = Integer.valueOf(i5);
                } else {
                    arrayList.add(r35Var6);
                }
            }
            r35Var6.a(u25Var2);
            r35 r35Var7 = (r35) hashMap2.get(Integer.valueOf(i5));
            if (r35Var7 == null) {
                int i7 = u25Var2.b;
                r35Var7 = new r35(4, i7, a((String) map.get(Integer.valueOf(i7)), u25Var2, s35Var), u25Var2, 16);
                hashMap2.put(Integer.valueOf(i5), r35Var7);
                if (num2 == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList2.add(0, r35Var7);
                    num2 = Integer.valueOf(i5);
                } else {
                    arrayList2.add(r35Var7);
                }
            }
            r35Var7.a(u25Var2);
            i4 = i3 + 1;
            u25VarArr3 = u25VarArr;
            r35Var3 = r35Var2;
            length = i2;
        }
        int length2 = u25VarArr2.length;
        r35 r35Var8 = null;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 >= length2) {
                break;
            }
            u25 u25Var4 = u25VarArr2[i8];
            if (r35Var8 == null) {
                r35Var8 = new r35(2, 0, s35Var.c, u25Var4, u25VarArr2.length);
                if (r35Var4 == null) {
                    i9 = 0;
                }
                if (r35Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), r35Var8);
            }
            r35 r35Var9 = r35Var8;
            if (r35Var4 == null) {
                i = length2;
                r35Var = r35Var3;
                u25Var = u25Var4;
                r35 r35Var10 = new r35(0, 0, str3, u25Var, u25VarArr2.length);
                arrayList.add(0, r35Var10);
                r35Var4 = r35Var10;
            } else {
                i = length2;
                r35Var = r35Var3;
                u25Var = u25Var4;
            }
            r35Var9.a(u25Var);
            int i10 = u25Var.b;
            r35Var4.a(u25Var);
            r35 r35Var11 = (r35) hashMap.get(Integer.valueOf(i10));
            if (r35Var11 == null) {
                int i11 = u25Var.b;
                r35Var11 = new r35(3, i11, a((String) map.get(Integer.valueOf(i11)), u25Var, s35Var), u25Var, 16);
                hashMap.put(Integer.valueOf(i10), r35Var11);
                if (num == null && str != null && (str2 = u25Var.e) != null && str2.startsWith(str)) {
                    arrayList.add(0, r35Var11);
                    num = Integer.valueOf(i10);
                } else {
                    arrayList.add(r35Var11);
                }
            }
            r35Var11.a(u25Var);
            i8++;
            r35Var3 = r35Var;
            r35Var8 = r35Var9;
            length2 = i;
        }
        r35 r35Var12 = r35Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        r25 r25Var2 = null;
        r25 r25Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            r35 r35Var13 = (r35) arrayList.get(i12);
            byte b = r35Var13.a;
            if (b != 0 && b != 3) {
                z = false;
            } else {
                z = true;
            }
            r25 f = f(t35Var, r35Var13.b(z));
            arrayList3.add(f);
            if (r35Var13 == r35Var4) {
                r25Var3 = f;
            } else if (r35Var13 == r35Var8) {
                r25Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            r35 r35Var14 = (r35) arrayList2.get(i13);
            r25 f2 = f(t35Var, r35Var14.b(false));
            arrayList4.add(f2);
            if (r35Var14 == r35Var12) {
                r25Var = f2;
            }
        }
        return new t35(u25VarArr, u25VarArr2, map, s35Var, r25Var3, r25Var, r25Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static u25[] e(u25[] u25VarArr, int i, u25[] u25VarArr2, int i2, int i3) {
        u25 u25Var;
        int i4;
        u25[] u25VarArr3 = new u25[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (u25.a(u25VarArr[i5], u25VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                u25Var = u25VarArr[i5];
            } else {
                int i8 = i5;
                u25Var = u25VarArr2[i2];
                i2++;
                i4 = i8;
            }
            u25VarArr3[i6] = u25Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            u25VarArr3[i6] = u25VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            u25VarArr3[i6] = u25VarArr2[i2];
            i6++;
            i2++;
        }
        return u25VarArr3;
    }

    public static r25 f(t35 t35Var, r25 r25Var) {
        r25 r25Var2;
        if (t35Var != null) {
            r25Var2 = t35Var.d(r25Var);
        } else {
            r25Var2 = null;
        }
        if (r25Var2 != null) {
            u25[] u25VarArr = r25Var2.e;
            u25 u25Var = r25Var2.d;
            u25 u25Var2 = r25Var.d;
            u25[] u25VarArr2 = r25Var.e;
            if (u25Var == u25Var2 && u25VarArr.length == u25VarArr2.length) {
                String str = r25Var2.c;
                String str2 = r25Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < u25VarArr.length; i++) {
                        if (u25VarArr[i] == u25VarArr2[i]) {
                        }
                    }
                    return r25Var2;
                }
            }
        }
        return r25Var;
    }

    public final u25 c(int i, boolean z) {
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

    public final r25 d(r25 r25Var) {
        List list;
        if (r25Var != null) {
            byte b = r25Var.a;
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
                            r25 r25Var2 = (r25) list.get(i);
                            if (r25Var2.a == b && r25Var2.b == r25Var.b) {
                                return r25Var2;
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
