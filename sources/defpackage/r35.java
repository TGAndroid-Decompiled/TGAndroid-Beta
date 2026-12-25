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
public final class r35 {
    public static final r35 l = b(new s25[0], new s25[0], Collections.EMPTY_MAP, null, new q35("", "", "", "", null), null);
    public final s25[] a;
    public final s25[] b;
    public final Map c;
    public final q35 d;
    public final p25 e;
    public final p25 f;
    public final p25 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final s25[] k;

    public r35(s25[] s25VarArr, s25[] s25VarArr2, Map map, q35 q35Var, p25 p25Var, p25 p25Var2, p25 p25Var3, List list, List list2) {
        s25 s25Var;
        s25 s25Var2;
        this.a = s25VarArr;
        this.b = s25VarArr2;
        this.c = map;
        this.d = q35Var;
        this.e = p25Var;
        this.f = p25Var2;
        this.g = p25Var3;
        this.h = list;
        this.i = list2;
        int length = s25VarArr.length + s25VarArr2.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            if (i < s25VarArr.length) {
                s25Var2 = s25VarArr[i];
            } else {
                s25Var2 = s25VarArr2[i - s25VarArr.length];
            }
            jArr[i] = (s25Var2.b() << 30) | i;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        s25[] s25VarArr3 = new s25[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            if (i3 < s25VarArr.length) {
                s25Var = s25VarArr[i3];
            } else {
                s25Var = s25VarArr2[i3 - s25VarArr.length];
            }
            s25VarArr3[i2] = s25Var;
        }
        this.j = jArr2;
        this.k = s25VarArr3;
    }

    public static String a(String str, s25 s25Var, q35 q35Var) {
        int i;
        String str2;
        String str3;
        String str4 = s25Var.e;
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
            nl2 nl2Var = q35Var.e;
            if (nl2Var != null) {
                synchronized (nl2Var) {
                    if ("/sdcard".equals(str2)) {
                        str5 = uo6.M0(2131748830, null);
                    } else {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) nl2Var.c) == null || elapsedRealtime - nl2Var.b > 10000) {
                            nl2Var.c = cn.g1();
                            nl2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i2 >= ((ArrayList) nl2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) nl2Var.c).get(i2);
                            if (!str2.equals(file.getAbsolutePath())) {
                                i2++;
                            } else if (i2 == 0) {
                                str5 = uo6.M0(2131748830, null);
                            } else {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    str3 = gk0.f(file);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null || str3.isEmpty()) {
                                    str3 = uo6.M0(2131745402, null);
                                }
                                str5 = str3;
                            }
                        }
                    }
                }
            } else if (str2.matches("/storage/emulated/\\d+") || str2.equals("/sdcard")) {
                str5 = q35Var.d;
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
        return q35Var.d;
    }

    public static r35 b(s25[] s25VarArr, s25[] s25VarArr2, Map map, String str, q35 q35Var, r35 r35Var) {
        boolean z;
        int i;
        p35 p35Var;
        s25 s25Var;
        String str2;
        int i2;
        int i3;
        p35 p35Var2;
        s25 s25Var2;
        s25[] s25VarArr3 = s25VarArr;
        String str3 = q35Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = s25VarArr3.length;
        p25 p25Var = null;
        p35 p35Var3 = null;
        p35 p35Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            s25 s25Var3 = s25VarArr3[i4];
            if (p35Var3 == null) {
                p35Var3 = new p35(1, 0, q35Var.b, s25Var3, s25VarArr3.length);
                arrayList2.add(0, p35Var3);
            }
            if (p35Var4 == null) {
                p35Var2 = p35Var3;
                i2 = length;
                i3 = i4;
                s25Var2 = s25Var3;
                p35 p35Var5 = new p35(0, 0, str3, s25Var2, s25VarArr3.length + s25VarArr2.length);
                arrayList.add(0, p35Var5);
                p35Var4 = p35Var5;
            } else {
                i2 = length;
                i3 = i4;
                p35Var2 = p35Var3;
                s25Var2 = s25Var3;
            }
            p35Var2.a(s25Var2);
            String str4 = s25Var2.e;
            int i5 = s25Var2.b;
            p35Var4.a(s25Var2);
            p35 p35Var6 = (p35) hashMap.get(Integer.valueOf(i5));
            if (p35Var6 == null) {
                int i6 = s25Var2.b;
                p35Var6 = new p35(3, i6, a((String) map.get(Integer.valueOf(i6)), s25Var2, q35Var), s25Var2, 16);
                hashMap.put(Integer.valueOf(i5), p35Var6);
                if (num == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList.add(0, p35Var6);
                    num = Integer.valueOf(i5);
                } else {
                    arrayList.add(p35Var6);
                }
            }
            p35Var6.a(s25Var2);
            p35 p35Var7 = (p35) hashMap2.get(Integer.valueOf(i5));
            if (p35Var7 == null) {
                int i7 = s25Var2.b;
                p35Var7 = new p35(4, i7, a((String) map.get(Integer.valueOf(i7)), s25Var2, q35Var), s25Var2, 16);
                hashMap2.put(Integer.valueOf(i5), p35Var7);
                if (num2 == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList2.add(0, p35Var7);
                    num2 = Integer.valueOf(i5);
                } else {
                    arrayList2.add(p35Var7);
                }
            }
            p35Var7.a(s25Var2);
            i4 = i3 + 1;
            s25VarArr3 = s25VarArr;
            p35Var3 = p35Var2;
            length = i2;
        }
        int length2 = s25VarArr2.length;
        p35 p35Var8 = null;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 >= length2) {
                break;
            }
            s25 s25Var4 = s25VarArr2[i8];
            if (p35Var8 == null) {
                p35Var8 = new p35(2, 0, q35Var.c, s25Var4, s25VarArr2.length);
                if (p35Var4 == null) {
                    i9 = 0;
                }
                if (p35Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), p35Var8);
            }
            p35 p35Var9 = p35Var8;
            if (p35Var4 == null) {
                i = length2;
                p35Var = p35Var3;
                s25Var = s25Var4;
                p35 p35Var10 = new p35(0, 0, str3, s25Var, s25VarArr2.length);
                arrayList.add(0, p35Var10);
                p35Var4 = p35Var10;
            } else {
                i = length2;
                p35Var = p35Var3;
                s25Var = s25Var4;
            }
            p35Var9.a(s25Var);
            int i10 = s25Var.b;
            p35Var4.a(s25Var);
            p35 p35Var11 = (p35) hashMap.get(Integer.valueOf(i10));
            if (p35Var11 == null) {
                int i11 = s25Var.b;
                p35Var11 = new p35(3, i11, a((String) map.get(Integer.valueOf(i11)), s25Var, q35Var), s25Var, 16);
                hashMap.put(Integer.valueOf(i10), p35Var11);
                if (num == null && str != null && (str2 = s25Var.e) != null && str2.startsWith(str)) {
                    arrayList.add(0, p35Var11);
                    num = Integer.valueOf(i10);
                } else {
                    arrayList.add(p35Var11);
                }
            }
            p35Var11.a(s25Var);
            i8++;
            p35Var3 = p35Var;
            p35Var8 = p35Var9;
            length2 = i;
        }
        p35 p35Var12 = p35Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        p25 p25Var2 = null;
        p25 p25Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            p35 p35Var13 = (p35) arrayList.get(i12);
            byte b = p35Var13.a;
            if (b != 0 && b != 3) {
                z = false;
            } else {
                z = true;
            }
            p25 f = f(r35Var, p35Var13.b(z));
            arrayList3.add(f);
            if (p35Var13 == p35Var4) {
                p25Var3 = f;
            } else if (p35Var13 == p35Var8) {
                p25Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            p35 p35Var14 = (p35) arrayList2.get(i13);
            p25 f2 = f(r35Var, p35Var14.b(false));
            arrayList4.add(f2);
            if (p35Var14 == p35Var12) {
                p25Var = f2;
            }
        }
        return new r35(s25VarArr, s25VarArr2, map, q35Var, p25Var3, p25Var, p25Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static s25[] e(s25[] s25VarArr, int i, s25[] s25VarArr2, int i2, int i3) {
        s25 s25Var;
        int i4;
        s25[] s25VarArr3 = new s25[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (s25.a(s25VarArr[i5], s25VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                s25Var = s25VarArr[i5];
            } else {
                int i8 = i5;
                s25Var = s25VarArr2[i2];
                i2++;
                i4 = i8;
            }
            s25VarArr3[i6] = s25Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            s25VarArr3[i6] = s25VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            s25VarArr3[i6] = s25VarArr2[i2];
            i6++;
            i2++;
        }
        return s25VarArr3;
    }

    public static p25 f(r35 r35Var, p25 p25Var) {
        p25 p25Var2;
        if (r35Var != null) {
            p25Var2 = r35Var.d(p25Var);
        } else {
            p25Var2 = null;
        }
        if (p25Var2 != null) {
            s25[] s25VarArr = p25Var2.e;
            s25 s25Var = p25Var2.d;
            s25 s25Var2 = p25Var.d;
            s25[] s25VarArr2 = p25Var.e;
            if (s25Var == s25Var2 && s25VarArr.length == s25VarArr2.length) {
                String str = p25Var2.c;
                String str2 = p25Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < s25VarArr.length; i++) {
                        if (s25VarArr[i] == s25VarArr2[i]) {
                        }
                    }
                    return p25Var2;
                }
            }
        }
        return p25Var;
    }

    public final s25 c(int i, boolean z) {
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

    public final p25 d(p25 p25Var) {
        List list;
        if (p25Var != null) {
            byte b = p25Var.a;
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
                            p25 p25Var2 = (p25) list.get(i);
                            if (p25Var2.a == b && p25Var2.b == p25Var.b) {
                                return p25Var2;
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
