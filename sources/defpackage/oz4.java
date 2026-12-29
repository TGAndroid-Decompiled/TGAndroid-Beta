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
public final class oz4 {
    public static final oz4 l = b(new py4[0], new py4[0], Collections.EMPTY_MAP, null, new nz4("", "", "", "", null), null);
    public final py4[] a;
    public final py4[] b;
    public final Map c;
    public final nz4 d;
    public final my4 e;
    public final my4 f;
    public final my4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final py4[] k;

    public oz4(py4[] py4VarArr, py4[] py4VarArr2, Map map, nz4 nz4Var, my4 my4Var, my4 my4Var2, my4 my4Var3, List list, List list2) {
        py4 py4Var;
        py4 py4Var2;
        this.a = py4VarArr;
        this.b = py4VarArr2;
        this.c = map;
        this.d = nz4Var;
        this.e = my4Var;
        this.f = my4Var2;
        this.g = my4Var3;
        this.h = list;
        this.i = list2;
        int length = py4VarArr.length + py4VarArr2.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            if (i < py4VarArr.length) {
                py4Var2 = py4VarArr[i];
            } else {
                py4Var2 = py4VarArr2[i - py4VarArr.length];
            }
            jArr[i] = (py4Var2.b() << 30) | i;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        py4[] py4VarArr3 = new py4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            if (i3 < py4VarArr.length) {
                py4Var = py4VarArr[i3];
            } else {
                py4Var = py4VarArr2[i3 - py4VarArr.length];
            }
            py4VarArr3[i2] = py4Var;
        }
        this.j = jArr2;
        this.k = py4VarArr3;
    }

    public static String a(String str, py4 py4Var, nz4 nz4Var) {
        int i;
        String str2;
        String str3;
        String str4 = py4Var.e;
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
            ui2 ui2Var = nz4Var.e;
            if (ui2Var != null) {
                synchronized (ui2Var) {
                    if ("/sdcard".equals(str2)) {
                        str5 = fj6.M0(2131748830, null);
                    } else {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) ui2Var.c) == null || elapsedRealtime - ui2Var.b > 10000) {
                            ui2Var.c = nm.g1();
                            ui2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i2 >= ((ArrayList) ui2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) ui2Var.c).get(i2);
                            if (!str2.equals(file.getAbsolutePath())) {
                                i2++;
                            } else if (i2 == 0) {
                                str5 = fj6.M0(2131748830, null);
                            } else {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    str3 = kj0.f(file);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null || str3.isEmpty()) {
                                    str3 = fj6.M0(2131745369, null);
                                }
                                str5 = str3;
                            }
                        }
                    }
                }
            } else if (str2.matches("/storage/emulated/\\d+") || str2.equals("/sdcard")) {
                str5 = nz4Var.d;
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
        return nz4Var.d;
    }

    public static oz4 b(py4[] py4VarArr, py4[] py4VarArr2, Map map, String str, nz4 nz4Var, oz4 oz4Var) {
        boolean z;
        int i;
        mz4 mz4Var;
        py4 py4Var;
        String str2;
        int i2;
        int i3;
        mz4 mz4Var2;
        py4 py4Var2;
        py4[] py4VarArr3 = py4VarArr;
        String str3 = nz4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = py4VarArr3.length;
        my4 my4Var = null;
        mz4 mz4Var3 = null;
        mz4 mz4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            py4 py4Var3 = py4VarArr3[i4];
            if (mz4Var3 == null) {
                mz4Var3 = new mz4(1, 0, nz4Var.b, py4Var3, py4VarArr3.length);
                arrayList2.add(0, mz4Var3);
            }
            if (mz4Var4 == null) {
                mz4Var2 = mz4Var3;
                i2 = length;
                i3 = i4;
                py4Var2 = py4Var3;
                mz4 mz4Var5 = new mz4(0, 0, str3, py4Var2, py4VarArr3.length + py4VarArr2.length);
                arrayList.add(0, mz4Var5);
                mz4Var4 = mz4Var5;
            } else {
                i2 = length;
                i3 = i4;
                mz4Var2 = mz4Var3;
                py4Var2 = py4Var3;
            }
            mz4Var2.a(py4Var2);
            String str4 = py4Var2.e;
            int i5 = py4Var2.b;
            mz4Var4.a(py4Var2);
            mz4 mz4Var6 = (mz4) hashMap.get(Integer.valueOf(i5));
            if (mz4Var6 == null) {
                int i6 = py4Var2.b;
                mz4Var6 = new mz4(3, i6, a((String) map.get(Integer.valueOf(i6)), py4Var2, nz4Var), py4Var2, 16);
                hashMap.put(Integer.valueOf(i5), mz4Var6);
                if (num == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList.add(0, mz4Var6);
                    num = Integer.valueOf(i5);
                } else {
                    arrayList.add(mz4Var6);
                }
            }
            mz4Var6.a(py4Var2);
            mz4 mz4Var7 = (mz4) hashMap2.get(Integer.valueOf(i5));
            if (mz4Var7 == null) {
                int i7 = py4Var2.b;
                mz4Var7 = new mz4(4, i7, a((String) map.get(Integer.valueOf(i7)), py4Var2, nz4Var), py4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), mz4Var7);
                if (num2 == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList2.add(0, mz4Var7);
                    num2 = Integer.valueOf(i5);
                } else {
                    arrayList2.add(mz4Var7);
                }
            }
            mz4Var7.a(py4Var2);
            i4 = i3 + 1;
            py4VarArr3 = py4VarArr;
            mz4Var3 = mz4Var2;
            length = i2;
        }
        int length2 = py4VarArr2.length;
        mz4 mz4Var8 = null;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 >= length2) {
                break;
            }
            py4 py4Var4 = py4VarArr2[i8];
            if (mz4Var8 == null) {
                mz4Var8 = new mz4(2, 0, nz4Var.c, py4Var4, py4VarArr2.length);
                if (mz4Var4 == null) {
                    i9 = 0;
                }
                if (mz4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), mz4Var8);
            }
            mz4 mz4Var9 = mz4Var8;
            if (mz4Var4 == null) {
                i = length2;
                mz4Var = mz4Var3;
                py4Var = py4Var4;
                mz4 mz4Var10 = new mz4(0, 0, str3, py4Var, py4VarArr2.length);
                arrayList.add(0, mz4Var10);
                mz4Var4 = mz4Var10;
            } else {
                i = length2;
                mz4Var = mz4Var3;
                py4Var = py4Var4;
            }
            mz4Var9.a(py4Var);
            int i10 = py4Var.b;
            mz4Var4.a(py4Var);
            mz4 mz4Var11 = (mz4) hashMap.get(Integer.valueOf(i10));
            if (mz4Var11 == null) {
                int i11 = py4Var.b;
                mz4Var11 = new mz4(3, i11, a((String) map.get(Integer.valueOf(i11)), py4Var, nz4Var), py4Var, 16);
                hashMap.put(Integer.valueOf(i10), mz4Var11);
                if (num == null && str != null && (str2 = py4Var.e) != null && str2.startsWith(str)) {
                    arrayList.add(0, mz4Var11);
                    num = Integer.valueOf(i10);
                } else {
                    arrayList.add(mz4Var11);
                }
            }
            mz4Var11.a(py4Var);
            i8++;
            mz4Var3 = mz4Var;
            mz4Var8 = mz4Var9;
            length2 = i;
        }
        mz4 mz4Var12 = mz4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        my4 my4Var2 = null;
        my4 my4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            mz4 mz4Var13 = (mz4) arrayList.get(i12);
            byte b = mz4Var13.a;
            if (b != 0 && b != 3) {
                z = false;
            } else {
                z = true;
            }
            my4 f = f(oz4Var, mz4Var13.b(z));
            arrayList3.add(f);
            if (mz4Var13 == mz4Var4) {
                my4Var3 = f;
            } else if (mz4Var13 == mz4Var8) {
                my4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            mz4 mz4Var14 = (mz4) arrayList2.get(i13);
            my4 f2 = f(oz4Var, mz4Var14.b(false));
            arrayList4.add(f2);
            if (mz4Var14 == mz4Var12) {
                my4Var = f2;
            }
        }
        return new oz4(py4VarArr, py4VarArr2, map, nz4Var, my4Var3, my4Var, my4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static py4[] e(py4[] py4VarArr, int i, py4[] py4VarArr2, int i2, int i3) {
        py4 py4Var;
        int i4;
        py4[] py4VarArr3 = new py4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (py4.a(py4VarArr[i5], py4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                py4Var = py4VarArr[i5];
            } else {
                int i8 = i5;
                py4Var = py4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            py4VarArr3[i6] = py4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            py4VarArr3[i6] = py4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            py4VarArr3[i6] = py4VarArr2[i2];
            i6++;
            i2++;
        }
        return py4VarArr3;
    }

    public static my4 f(oz4 oz4Var, my4 my4Var) {
        my4 my4Var2;
        if (oz4Var != null) {
            my4Var2 = oz4Var.d(my4Var);
        } else {
            my4Var2 = null;
        }
        if (my4Var2 != null) {
            py4[] py4VarArr = my4Var2.e;
            py4 py4Var = my4Var2.d;
            py4 py4Var2 = my4Var.d;
            py4[] py4VarArr2 = my4Var.e;
            if (py4Var == py4Var2 && py4VarArr.length == py4VarArr2.length) {
                String str = my4Var2.c;
                String str2 = my4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < py4VarArr.length; i++) {
                        if (py4VarArr[i] == py4VarArr2[i]) {
                        }
                    }
                    return my4Var2;
                }
            }
        }
        return my4Var;
    }

    public final py4 c(int i, boolean z) {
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

    public final my4 d(my4 my4Var) {
        List list;
        if (my4Var != null) {
            byte b = my4Var.a;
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
                            my4 my4Var2 = (my4) list.get(i);
                            if (my4Var2.a == b && my4Var2.b == my4Var.b) {
                                return my4Var2;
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
