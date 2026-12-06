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
public final class tx4 {
    public static final tx4 l = b(new sw4[0], new sw4[0], Collections.EMPTY_MAP, null, new sx4("", "", "", "", null), null);
    public final sw4[] a;
    public final sw4[] b;
    public final Map c;
    public final sx4 d;
    public final pw4 e;
    public final pw4 f;
    public final pw4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final sw4[] k;

    public tx4(sw4[] sw4VarArr, sw4[] sw4VarArr2, Map map, sx4 sx4Var, pw4 pw4Var, pw4 pw4Var2, pw4 pw4Var3, List list, List list2) {
        sw4 sw4Var;
        sw4 sw4Var2;
        this.a = sw4VarArr;
        this.b = sw4VarArr2;
        this.c = map;
        this.d = sx4Var;
        this.e = pw4Var;
        this.f = pw4Var2;
        this.g = pw4Var3;
        this.h = list;
        this.i = list2;
        int length = sw4VarArr.length + sw4VarArr2.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            if (i < sw4VarArr.length) {
                sw4Var2 = sw4VarArr[i];
            } else {
                sw4Var2 = sw4VarArr2[i - sw4VarArr.length];
            }
            jArr[i] = (sw4Var2.b() << 30) | i;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        sw4[] sw4VarArr3 = new sw4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            if (i3 < sw4VarArr.length) {
                sw4Var = sw4VarArr[i3];
            } else {
                sw4Var = sw4VarArr2[i3 - sw4VarArr.length];
            }
            sw4VarArr3[i2] = sw4Var;
        }
        this.j = jArr2;
        this.k = sw4VarArr3;
    }

    public static String a(String str, sw4 sw4Var, sx4 sx4Var) {
        int i;
        String str2;
        String str3;
        String str4 = sw4Var.e;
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
            ti2 ti2Var = sx4Var.e;
            if (ti2Var != null) {
                synchronized (ti2Var) {
                    if ("/sdcard".equals(str2)) {
                        str5 = fg6.M0(2131748935, null);
                    } else {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) ti2Var.c) == null || elapsedRealtime - ti2Var.b > 10000) {
                            ti2Var.c = ul.e1();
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
                                str5 = fg6.M0(2131748935, null);
                            } else {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    str3 = oi0.f(file);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null || str3.isEmpty()) {
                                    str3 = fg6.M0(2131745513, null);
                                }
                                str5 = str3;
                            }
                        }
                    }
                }
            } else if (str2.matches("/storage/emulated/\\d+") || str2.equals("/sdcard")) {
                str5 = sx4Var.d;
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
        return sx4Var.d;
    }

    public static tx4 b(sw4[] sw4VarArr, sw4[] sw4VarArr2, Map map, String str, sx4 sx4Var, tx4 tx4Var) {
        boolean z;
        int i;
        rx4 rx4Var;
        sw4 sw4Var;
        String str2;
        int i2;
        int i3;
        rx4 rx4Var2;
        sw4 sw4Var2;
        sw4[] sw4VarArr3 = sw4VarArr;
        String str3 = sx4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = sw4VarArr3.length;
        pw4 pw4Var = null;
        rx4 rx4Var3 = null;
        rx4 rx4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            sw4 sw4Var3 = sw4VarArr3[i4];
            if (rx4Var3 == null) {
                rx4Var3 = new rx4(1, 0, sx4Var.b, sw4Var3, sw4VarArr3.length);
                arrayList2.add(0, rx4Var3);
            }
            if (rx4Var4 == null) {
                rx4Var2 = rx4Var3;
                i2 = length;
                i3 = i4;
                sw4Var2 = sw4Var3;
                rx4 rx4Var5 = new rx4(0, 0, str3, sw4Var2, sw4VarArr3.length + sw4VarArr2.length);
                arrayList.add(0, rx4Var5);
                rx4Var4 = rx4Var5;
            } else {
                i2 = length;
                i3 = i4;
                rx4Var2 = rx4Var3;
                sw4Var2 = sw4Var3;
            }
            rx4Var2.a(sw4Var2);
            String str4 = sw4Var2.e;
            int i5 = sw4Var2.b;
            rx4Var4.a(sw4Var2);
            rx4 rx4Var6 = (rx4) hashMap.get(Integer.valueOf(i5));
            if (rx4Var6 == null) {
                int i6 = sw4Var2.b;
                rx4Var6 = new rx4(3, i6, a((String) map.get(Integer.valueOf(i6)), sw4Var2, sx4Var), sw4Var2, 16);
                hashMap.put(Integer.valueOf(i5), rx4Var6);
                if (num == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList.add(0, rx4Var6);
                    num = Integer.valueOf(i5);
                } else {
                    arrayList.add(rx4Var6);
                }
            }
            rx4Var6.a(sw4Var2);
            rx4 rx4Var7 = (rx4) hashMap2.get(Integer.valueOf(i5));
            if (rx4Var7 == null) {
                int i7 = sw4Var2.b;
                rx4Var7 = new rx4(4, i7, a((String) map.get(Integer.valueOf(i7)), sw4Var2, sx4Var), sw4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), rx4Var7);
                if (num2 == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList2.add(0, rx4Var7);
                    num2 = Integer.valueOf(i5);
                } else {
                    arrayList2.add(rx4Var7);
                }
            }
            rx4Var7.a(sw4Var2);
            i4 = i3 + 1;
            sw4VarArr3 = sw4VarArr;
            rx4Var3 = rx4Var2;
            length = i2;
        }
        int length2 = sw4VarArr2.length;
        rx4 rx4Var8 = null;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 >= length2) {
                break;
            }
            sw4 sw4Var4 = sw4VarArr2[i8];
            if (rx4Var8 == null) {
                rx4Var8 = new rx4(2, 0, sx4Var.c, sw4Var4, sw4VarArr2.length);
                if (rx4Var4 == null) {
                    i9 = 0;
                }
                if (rx4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), rx4Var8);
            }
            rx4 rx4Var9 = rx4Var8;
            if (rx4Var4 == null) {
                i = length2;
                rx4Var = rx4Var3;
                sw4Var = sw4Var4;
                rx4 rx4Var10 = new rx4(0, 0, str3, sw4Var, sw4VarArr2.length);
                arrayList.add(0, rx4Var10);
                rx4Var4 = rx4Var10;
            } else {
                i = length2;
                rx4Var = rx4Var3;
                sw4Var = sw4Var4;
            }
            rx4Var9.a(sw4Var);
            int i10 = sw4Var.b;
            rx4Var4.a(sw4Var);
            rx4 rx4Var11 = (rx4) hashMap.get(Integer.valueOf(i10));
            if (rx4Var11 == null) {
                int i11 = sw4Var.b;
                rx4Var11 = new rx4(3, i11, a((String) map.get(Integer.valueOf(i11)), sw4Var, sx4Var), sw4Var, 16);
                hashMap.put(Integer.valueOf(i10), rx4Var11);
                if (num == null && str != null && (str2 = sw4Var.e) != null && str2.startsWith(str)) {
                    arrayList.add(0, rx4Var11);
                    num = Integer.valueOf(i10);
                } else {
                    arrayList.add(rx4Var11);
                }
            }
            rx4Var11.a(sw4Var);
            i8++;
            rx4Var3 = rx4Var;
            rx4Var8 = rx4Var9;
            length2 = i;
        }
        rx4 rx4Var12 = rx4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        pw4 pw4Var2 = null;
        pw4 pw4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            rx4 rx4Var13 = (rx4) arrayList.get(i12);
            byte b = rx4Var13.a;
            if (b != 0 && b != 3) {
                z = false;
            } else {
                z = true;
            }
            pw4 f = f(tx4Var, rx4Var13.b(z));
            arrayList3.add(f);
            if (rx4Var13 == rx4Var4) {
                pw4Var3 = f;
            } else if (rx4Var13 == rx4Var8) {
                pw4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            rx4 rx4Var14 = (rx4) arrayList2.get(i13);
            pw4 f2 = f(tx4Var, rx4Var14.b(false));
            arrayList4.add(f2);
            if (rx4Var14 == rx4Var12) {
                pw4Var = f2;
            }
        }
        return new tx4(sw4VarArr, sw4VarArr2, map, sx4Var, pw4Var3, pw4Var, pw4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static sw4[] e(sw4[] sw4VarArr, int i, sw4[] sw4VarArr2, int i2, int i3) {
        sw4 sw4Var;
        int i4;
        sw4[] sw4VarArr3 = new sw4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (sw4.a(sw4VarArr[i5], sw4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                sw4Var = sw4VarArr[i5];
            } else {
                int i8 = i5;
                sw4Var = sw4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            sw4VarArr3[i6] = sw4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            sw4VarArr3[i6] = sw4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            sw4VarArr3[i6] = sw4VarArr2[i2];
            i6++;
            i2++;
        }
        return sw4VarArr3;
    }

    public static pw4 f(tx4 tx4Var, pw4 pw4Var) {
        pw4 pw4Var2;
        if (tx4Var != null) {
            pw4Var2 = tx4Var.d(pw4Var);
        } else {
            pw4Var2 = null;
        }
        if (pw4Var2 != null) {
            sw4[] sw4VarArr = pw4Var2.e;
            sw4 sw4Var = pw4Var2.d;
            sw4 sw4Var2 = pw4Var.d;
            sw4[] sw4VarArr2 = pw4Var.e;
            if (sw4Var == sw4Var2 && sw4VarArr.length == sw4VarArr2.length) {
                String str = pw4Var2.c;
                String str2 = pw4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < sw4VarArr.length; i++) {
                        if (sw4VarArr[i] == sw4VarArr2[i]) {
                        }
                    }
                    return pw4Var2;
                }
            }
        }
        return pw4Var;
    }

    public final sw4 c(int i, boolean z) {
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

    public final pw4 d(pw4 pw4Var) {
        List list;
        if (pw4Var != null) {
            byte b = pw4Var.a;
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
                            pw4 pw4Var2 = (pw4) list.get(i);
                            if (pw4Var2.a == b && pw4Var2.b == pw4Var.b) {
                                return pw4Var2;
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
