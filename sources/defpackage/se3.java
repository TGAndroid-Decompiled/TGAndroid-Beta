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
public final class se3 {
    public static final ly7 l = new pq2(new i13((byte) 4));
    public j84 a;
    public rb3 b;
    public pw4 c;
    public final Context d;
    public final wff e;
    public ne3 f;
    public ne3 g;
    public volatile Thread h;
    public lta i;
    public a00 j;
    public Boolean k;

    public se3(Context context, wff wffVar) {
        Context context2;
        ne3 ne3Var = ne3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = wffVar;
        if (ne3Var == null) {
            ne3Var.getClass();
            me3 me3Var = new me3(ne3Var);
            me3Var.d(ne3Var);
            ne3Var = new ne3(me3Var);
        }
        this.f = ne3Var;
        this.g = ne3Var;
        this.j = a00.i;
        if (ne3Var.A0 && context == null) {
            ald.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(pw4 pw4Var, ne3 ne3Var, k84[] k84VarArr) {
        int i = pw4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            x6c x6cVar = ((x6c[]) pw4Var.c)[i2];
            Map map = (Map) ne3Var.D0.get(i2);
            if (map != null && map.containsKey(x6cVar)) {
                Map map2 = (Map) ne3Var.D0.get(i2);
                if (map2 != null && map2.get(x6cVar) != null) {
                    kic.d();
                    return;
                }
                k84VarArr[i2] = null;
            }
        }
    }

    public static void b(pw4 pw4Var, ne3 ne3Var, k84[] k84VarArr) {
        for (int i = 0; i < pw4Var.a; i++) {
            int i2 = ((int[]) pw4Var.b)[i];
            if (ne3Var.E0.get(i) || ne3Var.I.contains(Integer.valueOf(i2))) {
                k84VarArr[i] = null;
            }
        }
    }

    public static void c(pw4 pw4Var, ne3 ne3Var, k84[] k84VarArr) {
        k84 k84Var;
        int i = pw4Var.a;
        x6c[] x6cVarArr = (x6c[]) pw4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(x6cVarArr[i2], ne3Var, hashMap);
        }
        d((x6c) pw4Var.f, ne3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            c7c c7cVar = (c7c) hashMap.get(Integer.valueOf(((int[]) pw4Var.b)[i3]));
            if (c7cVar != null) {
                w6c w6cVar = c7cVar.a;
                pr5 pr5Var = c7cVar.b;
                if (!pr5Var.isEmpty() && x6cVarArr[i3].b(w6cVar) != -1) {
                    k84Var = new k84(w6cVar, vve.e(pr5Var));
                } else {
                    k84Var = null;
                }
                k84VarArr[i3] = k84Var;
            }
        }
    }

    public static void d(x6c x6cVar, ne3 ne3Var, HashMap hashMap) {
        for (int i = 0; i < x6cVar.a; i++) {
            c7c c7cVar = (c7c) ne3Var.H.get(x6cVar.a(i));
            if (c7cVar != null) {
                w6c w6cVar = c7cVar.a;
                c7c c7cVar2 = (c7c) hashMap.get(Integer.valueOf(w6cVar.c));
                if (c7cVar2 == null || (c7cVar2.b.isEmpty() && !c7cVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(w6cVar.c), c7cVar);
                }
            }
        }
    }

    public static Pair e(k84[] k84VarArr, int i) {
        for (int i2 = 0; i2 < k84VarArr.length; i2++) {
            k84 k84Var = k84VarArr[i2];
            if (k84Var != null && k84Var.a.c == i) {
                return Pair.create(k84Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(kq4 kq4Var, ce9 ce9Var) {
        for (int i = 0; i < ce9Var.d; i++) {
            for (int i2 = 0; i2 < kq4Var.c.size(); i2++) {
                if (((a26) kq4Var.c.get(i2)).b.equals(ce9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(kq4 kq4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(kq4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(kq4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = jhc.a;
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

    public static boolean j(ne3 ne3Var, int i, kq4 kq4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        d7c d7cVar = ne3Var.w;
        if (d7cVar.c && (i & 2048) == 0) {
            return false;
        }
        if (d7cVar.b) {
            if (kq4Var.R == 0 && kq4Var.S == 0) {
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

    public static k84 k(x6c x6cVar, int[][] iArr, ne3 ne3Var) {
        if (ne3Var.w.a != 2) {
            int i = 0;
            w6c w6cVar = null;
            le3 le3Var = null;
            for (int i2 = 0; i2 < x6cVar.a; i2++) {
                w6c a = x6cVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (sw6.c(iArr2[i3], ne3Var.B0)) {
                        le3 le3Var2 = new le3(a.d[i3], iArr2[i3]);
                        if (le3Var != null) {
                            if (sq2.a.c(le3Var2.b, le3Var.b).c(le3Var2.a, le3Var.a).e() <= 0) {
                            }
                        }
                        w6cVar = a;
                        i = i3;
                        le3Var = le3Var2;
                    }
                }
            }
            if (w6cVar != null) {
                return new k84(w6cVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, pw4 pw4Var, int[][][] iArr, pe3 pe3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        pw4 pw4Var2 = pw4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = pw4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) pw4Var2.b)[i4]) {
                x6c x6cVar = ((x6c[]) pw4Var2.c)[i4];
                for (int i5 = 0; i5 < x6cVar.a; i5++) {
                    w6c a = x6cVar.a(i5);
                    ce9 i6 = pe3Var.i(i4, a, iArr[i4][i5]);
                    int i7 = a.a;
                    boolean[] zArr = new boolean[i7];
                    int i8 = 0;
                    while (i8 < i7) {
                        qe3 qe3Var = (qe3) i6.get(i8);
                        int a2 = qe3Var.a();
                        if (!zArr[i8] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = pr5.u(qe3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(qe3Var);
                                int i9 = i8 + 1;
                                while (i9 < i7) {
                                    qe3 qe3Var2 = (qe3) i6.get(i9);
                                    int i10 = i3;
                                    if (qe3Var2.a() == 2 && qe3Var.b(qe3Var2)) {
                                        arrayList2.add(qe3Var2);
                                        zArr[i9] = true;
                                    }
                                    i9++;
                                    i3 = i10;
                                }
                                randomAccess = arrayList2;
                            }
                            i2 = i3;
                            arrayList.add(randomAccess);
                        } else {
                            i2 = i3;
                        }
                        i8++;
                        i3 = i2;
                    }
                }
            }
            i4++;
            pw4Var2 = pw4Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            iArr2[i11] = ((qe3) list.get(i11)).c;
        }
        qe3 qe3Var3 = (qe3) list.get(0);
        return Pair.create(new k84(qe3Var3.b, iArr2), Integer.valueOf(qe3Var3.a));
    }

    public final void i(f7c f7cVar) {
        if (f7cVar == null) {
            return;
        }
        if (f7cVar instanceof ne3) {
            this.g = (ne3) f7cVar;
            return;
        }
        me3 me3Var = new me3(this.g);
        me3Var.d(f7cVar);
        this.g = new ne3(me3Var);
    }

    public final void m(f7c f7cVar) {
        if (f7cVar instanceof ne3) {
            n((ne3) f7cVar);
        }
        me3 me3Var = new me3(this.f);
        me3Var.d(f7cVar);
        n(new ne3(me3Var));
    }

    public final void n(ne3 ne3Var) {
        boolean equals = this.f.equals(ne3Var);
        this.f = ne3Var;
        if (!equals) {
            if (ne3Var.A0 && this.d == null) {
                ald.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            j84 j84Var = this.a;
            if (j84Var != null) {
                j84Var.h.c(10, ne3Var).b();
            }
        }
    }
}
