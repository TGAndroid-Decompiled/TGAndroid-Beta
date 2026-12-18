package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
public final class fi3 {
    public static final f98 l = new ct2(new a43((byte) 4));
    public fd4 a;
    public ve3 b;
    public u25 c;
    public final Context d;
    public final c5g e;
    public ai3 f;
    public ai3 g;
    public volatile Thread h;
    public b6b i;
    public e10 j;
    public Boolean k;

    public fi3(Context context, c5g c5gVar) {
        Context context2;
        ai3 ai3Var = ai3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = c5gVar;
        if (ai3Var == null) {
            ai3Var.getClass();
            zh3 zh3Var = new zh3(ai3Var);
            zh3Var.d(ai3Var);
            ai3Var = new ai3(zh3Var);
        }
        this.f = ai3Var;
        this.g = ai3Var;
        this.j = e10.i;
        if (ai3Var.A0 && context == null) {
            v0e.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(u25 u25Var, ai3 ai3Var, hd4[] hd4VarArr) {
        int i = u25Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            okc okcVar = ((okc[]) u25Var.c)[i2];
            Map map = (Map) ai3Var.D0.get(i2);
            if (map != null && map.containsKey(okcVar)) {
                Map map2 = (Map) ai3Var.D0.get(i2);
                if (map2 != null && map2.get(okcVar) != null) {
                    nhc.g();
                    return;
                }
                hd4VarArr[i2] = null;
            }
        }
    }

    public static void b(u25 u25Var, ai3 ai3Var, hd4[] hd4VarArr) {
        for (int i = 0; i < u25Var.a; i++) {
            int i2 = ((int[]) u25Var.b)[i];
            if (ai3Var.E0.get(i) || ai3Var.I.contains(Integer.valueOf(i2))) {
                hd4VarArr[i] = null;
            }
        }
    }

    public static void c(u25 u25Var, ai3 ai3Var, hd4[] hd4VarArr) {
        hd4 hd4Var;
        int i = u25Var.a;
        okc[] okcVarArr = (okc[]) u25Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(okcVarArr[i2], ai3Var, hashMap);
        }
        d((okc) u25Var.f, ai3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            tkc tkcVar = (tkc) hashMap.get(Integer.valueOf(((int[]) u25Var.b)[i3]));
            if (tkcVar != null) {
                nkc nkcVar = tkcVar.a;
                uz5 uz5Var = tkcVar.b;
                if (!uz5Var.isEmpty() && okcVarArr[i3].b(nkcVar) != -1) {
                    hd4Var = new hd4(nkcVar, bcf.f(uz5Var));
                } else {
                    hd4Var = null;
                }
                hd4VarArr[i3] = hd4Var;
            }
        }
    }

    public static void d(okc okcVar, ai3 ai3Var, HashMap hashMap) {
        for (int i = 0; i < okcVar.a; i++) {
            tkc tkcVar = (tkc) ai3Var.H.get(okcVar.a(i));
            if (tkcVar != null) {
                nkc nkcVar = tkcVar.a;
                tkc tkcVar2 = (tkc) hashMap.get(Integer.valueOf(nkcVar.c));
                if (tkcVar2 == null || (tkcVar2.b.isEmpty() && !tkcVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(nkcVar.c), tkcVar);
                }
            }
        }
    }

    public static Pair e(hd4[] hd4VarArr, int i) {
        for (int i2 = 0; i2 < hd4VarArr.length; i2++) {
            hd4 hd4Var = hd4VarArr[i2];
            if (hd4Var != null && hd4Var.a.c == i) {
                return Pair.create(hd4Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(ew4 ew4Var, hp9 hp9Var) {
        for (int i = 0; i < hp9Var.d; i++) {
            for (int i2 = 0; i2 < ew4Var.c.size(); i2++) {
                if (((sa6) ew4Var.c.get(i2)).b.equals(hp9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(ew4 ew4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(ew4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(ew4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = ovc.a;
                if (!h2.split("-", 2)[0].equals(h.split("-", 2)[0])) {
                    return 0;
                }
                return 2;
            }
            return 3;
        } else if (!z || h2 != null) {
            return 0;
        } else {
            return 1;
        }
    }

    public static String h(String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "und")) {
            return str;
        }
        return null;
    }

    public static boolean j(ai3 ai3Var, int i, ew4 ew4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        ukc ukcVar = ai3Var.w;
        if (ukcVar.c && (i & 2048) == 0) {
            return false;
        }
        if (ukcVar.b) {
            if (ew4Var.R == 0 && ew4Var.S == 0) {
                z = false;
            } else {
                z = true;
            }
            if ((i & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && !z2) {
                return false;
            }
        }
        return true;
    }

    public static hd4 k(okc okcVar, int[][] iArr, ai3 ai3Var) {
        if (ai3Var.w.a != 2) {
            int i = 0;
            nkc nkcVar = null;
            yh3 yh3Var = null;
            for (int i2 = 0; i2 < okcVar.a; i2++) {
                nkc a = okcVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (le9.d(iArr2[i3], ai3Var.B0)) {
                        yh3 yh3Var2 = new yh3(iArr2[i3], a.d[i3]);
                        if (yh3Var != null) {
                            if (ft2.a.d(yh3Var2.b, yh3Var.b).d(yh3Var2.a, yh3Var.a).f() <= 0) {
                            }
                        }
                        nkcVar = a;
                        i = i3;
                        yh3Var = yh3Var2;
                    }
                }
            }
            if (nkcVar != null) {
                return new hd4(nkcVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, u25 u25Var, int[][][] iArr, ci3 ci3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        u25 u25Var2 = u25Var;
        ArrayList arrayList = new ArrayList();
        int i3 = u25Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) u25Var2.b)[i4]) {
                okc okcVar = ((okc[]) u25Var2.c)[i4];
                for (int i5 = 0; i5 < okcVar.a; i5++) {
                    nkc a = okcVar.a(i5);
                    hp9 e = ci3Var.e(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        di3 di3Var = (di3) e.get(i7);
                        int a2 = di3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = uz5.u(di3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(di3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    di3 di3Var2 = (di3) e.get(i8);
                                    int i9 = i3;
                                    if (di3Var2.a() == 2 && di3Var.b(di3Var2)) {
                                        arrayList2.add(di3Var2);
                                        zArr[i8] = true;
                                    }
                                    i8++;
                                    i3 = i9;
                                }
                                randomAccess = arrayList2;
                            }
                            i2 = i3;
                            arrayList.add(randomAccess);
                        } else {
                            i2 = i3;
                        }
                        i7++;
                        i3 = i2;
                    }
                }
            }
            i4++;
            u25Var2 = u25Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((di3) list.get(i10)).c;
        }
        di3 di3Var3 = (di3) list.get(0);
        return Pair.create(new hd4(di3Var3.b, iArr2), Integer.valueOf(di3Var3.a));
    }

    public final void i(wkc wkcVar) {
        if (wkcVar == null) {
            return;
        }
        if (wkcVar instanceof ai3) {
            this.g = (ai3) wkcVar;
            return;
        }
        zh3 zh3Var = new zh3(this.g);
        zh3Var.d(wkcVar);
        this.g = new ai3(zh3Var);
    }

    public final void m(wkc wkcVar) {
        if (wkcVar instanceof ai3) {
            n((ai3) wkcVar);
        }
        zh3 zh3Var = new zh3(this.f);
        zh3Var.d(wkcVar);
        n(new ai3(zh3Var));
    }

    public final void n(ai3 ai3Var) {
        boolean equals = this.f.equals(ai3Var);
        this.f = ai3Var;
        if (!equals) {
            if (ai3Var.A0 && this.d == null) {
                v0e.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            fd4 fd4Var = this.a;
            if (fd4Var != null) {
                fd4Var.h.c(10, ai3Var).b();
            }
        }
    }

    public fi3(Context context) {
        this(context, new c5g((byte) 13));
    }
}
