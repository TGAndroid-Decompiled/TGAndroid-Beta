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
public final class oy4 {
    public static final oy4 l = b(new nx4[0], new nx4[0], Collections.EMPTY_MAP, null, new ny4("", "", "", "", null), null);
    public final nx4[] a;
    public final nx4[] b;
    public final Map c;
    public final ny4 d;
    public final kx4 e;
    public final kx4 f;
    public final kx4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final nx4[] k;

    public oy4(nx4[] nx4VarArr, nx4[] nx4VarArr2, Map map, ny4 ny4Var, kx4 kx4Var, kx4 kx4Var2, kx4 kx4Var3, List list, List list2) {
        nx4 nx4Var;
        nx4 nx4Var2;
        this.a = nx4VarArr;
        this.b = nx4VarArr2;
        this.c = map;
        this.d = ny4Var;
        this.e = kx4Var;
        this.f = kx4Var2;
        this.g = kx4Var3;
        this.h = list;
        this.i = list2;
        int length = nx4VarArr.length + nx4VarArr2.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            if (i < nx4VarArr.length) {
                nx4Var2 = nx4VarArr[i];
            } else {
                nx4Var2 = nx4VarArr2[i - nx4VarArr.length];
            }
            jArr[i] = (nx4Var2.b() << 30) | i;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        nx4[] nx4VarArr3 = new nx4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            if (i3 < nx4VarArr.length) {
                nx4Var = nx4VarArr[i3];
            } else {
                nx4Var = nx4VarArr2[i3 - nx4VarArr.length];
            }
            nx4VarArr3[i2] = nx4Var;
        }
        this.j = jArr2;
        this.k = nx4VarArr3;
    }

    public static String a(String str, nx4 nx4Var, ny4 ny4Var) {
        int i;
        String str2;
        String str3;
        String str4 = nx4Var.e;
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
            jj2 jj2Var = ny4Var.e;
            if (jj2Var != null) {
                synchronized (jj2Var) {
                    if ("/sdcard".equals(str2)) {
                        str5 = ki6.M0(2131748909, null);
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
                                str5 = ki6.M0(2131748909, null);
                            } else {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    str3 = ui0.f(file);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null || str3.isEmpty()) {
                                    str3 = ki6.M0(2131745480, null);
                                }
                                str5 = str3;
                            }
                        }
                    }
                }
            } else if (str2.matches("/storage/emulated/\\d+") || str2.equals("/sdcard")) {
                str5 = ny4Var.d;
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
        return ny4Var.d;
    }

    public static oy4 b(nx4[] nx4VarArr, nx4[] nx4VarArr2, Map map, String str, ny4 ny4Var, oy4 oy4Var) {
        boolean z;
        int i;
        my4 my4Var;
        nx4 nx4Var;
        String str2;
        int i2;
        int i3;
        my4 my4Var2;
        nx4 nx4Var2;
        nx4[] nx4VarArr3 = nx4VarArr;
        String str3 = ny4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = nx4VarArr3.length;
        kx4 kx4Var = null;
        my4 my4Var3 = null;
        my4 my4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            nx4 nx4Var3 = nx4VarArr3[i4];
            if (my4Var3 == null) {
                my4Var3 = new my4(1, 0, ny4Var.b, nx4Var3, nx4VarArr3.length);
                arrayList2.add(0, my4Var3);
            }
            if (my4Var4 == null) {
                my4Var2 = my4Var3;
                i2 = length;
                i3 = i4;
                nx4Var2 = nx4Var3;
                my4 my4Var5 = new my4(0, 0, str3, nx4Var2, nx4VarArr3.length + nx4VarArr2.length);
                arrayList.add(0, my4Var5);
                my4Var4 = my4Var5;
            } else {
                i2 = length;
                i3 = i4;
                my4Var2 = my4Var3;
                nx4Var2 = nx4Var3;
            }
            my4Var2.a(nx4Var2);
            String str4 = nx4Var2.e;
            int i5 = nx4Var2.b;
            my4Var4.a(nx4Var2);
            my4 my4Var6 = (my4) hashMap.get(Integer.valueOf(i5));
            if (my4Var6 == null) {
                int i6 = nx4Var2.b;
                my4Var6 = new my4(3, i6, a((String) map.get(Integer.valueOf(i6)), nx4Var2, ny4Var), nx4Var2, 16);
                hashMap.put(Integer.valueOf(i5), my4Var6);
                if (num == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList.add(0, my4Var6);
                    num = Integer.valueOf(i5);
                } else {
                    arrayList.add(my4Var6);
                }
            }
            my4Var6.a(nx4Var2);
            my4 my4Var7 = (my4) hashMap2.get(Integer.valueOf(i5));
            if (my4Var7 == null) {
                int i7 = nx4Var2.b;
                my4Var7 = new my4(4, i7, a((String) map.get(Integer.valueOf(i7)), nx4Var2, ny4Var), nx4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), my4Var7);
                if (num2 == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList2.add(0, my4Var7);
                    num2 = Integer.valueOf(i5);
                } else {
                    arrayList2.add(my4Var7);
                }
            }
            my4Var7.a(nx4Var2);
            i4 = i3 + 1;
            nx4VarArr3 = nx4VarArr;
            my4Var3 = my4Var2;
            length = i2;
        }
        int length2 = nx4VarArr2.length;
        my4 my4Var8 = null;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 >= length2) {
                break;
            }
            nx4 nx4Var4 = nx4VarArr2[i8];
            if (my4Var8 == null) {
                my4Var8 = new my4(2, 0, ny4Var.c, nx4Var4, nx4VarArr2.length);
                if (my4Var4 == null) {
                    i9 = 0;
                }
                if (my4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), my4Var8);
            }
            my4 my4Var9 = my4Var8;
            if (my4Var4 == null) {
                i = length2;
                my4Var = my4Var3;
                nx4Var = nx4Var4;
                my4 my4Var10 = new my4(0, 0, str3, nx4Var, nx4VarArr2.length);
                arrayList.add(0, my4Var10);
                my4Var4 = my4Var10;
            } else {
                i = length2;
                my4Var = my4Var3;
                nx4Var = nx4Var4;
            }
            my4Var9.a(nx4Var);
            int i10 = nx4Var.b;
            my4Var4.a(nx4Var);
            my4 my4Var11 = (my4) hashMap.get(Integer.valueOf(i10));
            if (my4Var11 == null) {
                int i11 = nx4Var.b;
                my4Var11 = new my4(3, i11, a((String) map.get(Integer.valueOf(i11)), nx4Var, ny4Var), nx4Var, 16);
                hashMap.put(Integer.valueOf(i10), my4Var11);
                if (num == null && str != null && (str2 = nx4Var.e) != null && str2.startsWith(str)) {
                    arrayList.add(0, my4Var11);
                    num = Integer.valueOf(i10);
                } else {
                    arrayList.add(my4Var11);
                }
            }
            my4Var11.a(nx4Var);
            i8++;
            my4Var3 = my4Var;
            my4Var8 = my4Var9;
            length2 = i;
        }
        my4 my4Var12 = my4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        kx4 kx4Var2 = null;
        kx4 kx4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            my4 my4Var13 = (my4) arrayList.get(i12);
            byte b = my4Var13.a;
            if (b != 0 && b != 3) {
                z = false;
            } else {
                z = true;
            }
            kx4 f = f(oy4Var, my4Var13.b(z));
            arrayList3.add(f);
            if (my4Var13 == my4Var4) {
                kx4Var3 = f;
            } else if (my4Var13 == my4Var8) {
                kx4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            my4 my4Var14 = (my4) arrayList2.get(i13);
            kx4 f2 = f(oy4Var, my4Var14.b(false));
            arrayList4.add(f2);
            if (my4Var14 == my4Var12) {
                kx4Var = f2;
            }
        }
        return new oy4(nx4VarArr, nx4VarArr2, map, ny4Var, kx4Var3, kx4Var, kx4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static nx4[] e(nx4[] nx4VarArr, int i, nx4[] nx4VarArr2, int i2, int i3) {
        nx4 nx4Var;
        int i4;
        nx4[] nx4VarArr3 = new nx4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (nx4.a(nx4VarArr[i5], nx4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                nx4Var = nx4VarArr[i5];
            } else {
                int i8 = i5;
                nx4Var = nx4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            nx4VarArr3[i6] = nx4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            nx4VarArr3[i6] = nx4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            nx4VarArr3[i6] = nx4VarArr2[i2];
            i6++;
            i2++;
        }
        return nx4VarArr3;
    }

    public static kx4 f(oy4 oy4Var, kx4 kx4Var) {
        kx4 kx4Var2;
        if (oy4Var != null) {
            kx4Var2 = oy4Var.d(kx4Var);
        } else {
            kx4Var2 = null;
        }
        if (kx4Var2 != null) {
            nx4[] nx4VarArr = kx4Var2.e;
            nx4 nx4Var = kx4Var2.d;
            nx4 nx4Var2 = kx4Var.d;
            nx4[] nx4VarArr2 = kx4Var.e;
            if (nx4Var == nx4Var2 && nx4VarArr.length == nx4VarArr2.length) {
                String str = kx4Var2.c;
                String str2 = kx4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < nx4VarArr.length; i++) {
                        if (nx4VarArr[i] == nx4VarArr2[i]) {
                        }
                    }
                    return kx4Var2;
                }
            }
        }
        return kx4Var;
    }

    public final nx4 c(int i, boolean z) {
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

    public final kx4 d(kx4 kx4Var) {
        List list;
        if (kx4Var != null) {
            byte b = kx4Var.a;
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
                            kx4 kx4Var2 = (kx4) list.get(i);
                            if (kx4Var2.a == b && kx4Var2.b == kx4Var.b) {
                                return kx4Var2;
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
