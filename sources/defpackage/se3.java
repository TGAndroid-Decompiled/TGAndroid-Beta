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
    public static final my7 l = new pq2(new i13((byte) 4));
    public i84 a;
    public rb3 b;
    public ow4 c;
    public final Context d;
    public final xff e;
    public ne3 f;
    public ne3 g;
    public volatile Thread h;
    public mta i;
    public a00 j;
    public Boolean k;

    public se3(Context context, xff xffVar) {
        Context context2;
        ne3 ne3Var = ne3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = xffVar;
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
            bld.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(ow4 ow4Var, ne3 ne3Var, j84[] j84VarArr) {
        int i = ow4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            z6c z6cVar = ((z6c[]) ow4Var.c)[i2];
            Map map = (Map) ne3Var.D0.get(i2);
            if (map != null && map.containsKey(z6cVar)) {
                Map map2 = (Map) ne3Var.D0.get(i2);
                if (map2 != null && map2.get(z6cVar) != null) {
                    nic.d();
                    return;
                }
                j84VarArr[i2] = null;
            }
        }
    }

    public static void b(ow4 ow4Var, ne3 ne3Var, j84[] j84VarArr) {
        for (int i = 0; i < ow4Var.a; i++) {
            int i2 = ((int[]) ow4Var.b)[i];
            if (ne3Var.E0.get(i) || ne3Var.I.contains(Integer.valueOf(i2))) {
                j84VarArr[i] = null;
            }
        }
    }

    public static void c(ow4 ow4Var, ne3 ne3Var, j84[] j84VarArr) {
        j84 j84Var;
        int i = ow4Var.a;
        z6c[] z6cVarArr = (z6c[]) ow4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(z6cVarArr[i2], ne3Var, hashMap);
        }
        d((z6c) ow4Var.f, ne3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            e7c e7cVar = (e7c) hashMap.get(Integer.valueOf(((int[]) ow4Var.b)[i3]));
            if (e7cVar != null) {
                y6c y6cVar = e7cVar.a;
                or5 or5Var = e7cVar.b;
                if (!or5Var.isEmpty() && z6cVarArr[i3].b(y6cVar) != -1) {
                    j84Var = new j84(y6cVar, wve.e(or5Var));
                } else {
                    j84Var = null;
                }
                j84VarArr[i3] = j84Var;
            }
        }
    }

    public static void d(z6c z6cVar, ne3 ne3Var, HashMap hashMap) {
        for (int i = 0; i < z6cVar.a; i++) {
            e7c e7cVar = (e7c) ne3Var.H.get(z6cVar.a(i));
            if (e7cVar != null) {
                y6c y6cVar = e7cVar.a;
                e7c e7cVar2 = (e7c) hashMap.get(Integer.valueOf(y6cVar.c));
                if (e7cVar2 == null || (e7cVar2.b.isEmpty() && !e7cVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(y6cVar.c), e7cVar);
                }
            }
        }
    }

    public static Pair e(j84[] j84VarArr, int i) {
        for (int i2 = 0; i2 < j84VarArr.length; i2++) {
            j84 j84Var = j84VarArr[i2];
            if (j84Var != null && j84Var.a.c == i) {
                return Pair.create(j84Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(jq4 jq4Var, de9 de9Var) {
        for (int i = 0; i < de9Var.d; i++) {
            for (int i2 = 0; i2 < jq4Var.c.size(); i2++) {
                if (((z16) jq4Var.c.get(i2)).b.equals(de9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(jq4 jq4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(jq4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(jq4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = mhc.a;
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

    public static boolean j(ne3 ne3Var, int i, jq4 jq4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        f7c f7cVar = ne3Var.w;
        if (f7cVar.c && (i & 2048) == 0) {
            return false;
        }
        if (f7cVar.b) {
            if (jq4Var.R == 0 && jq4Var.S == 0) {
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

    public static j84 k(z6c z6cVar, int[][] iArr, ne3 ne3Var) {
        if (ne3Var.w.a != 2) {
            int i = 0;
            y6c y6cVar = null;
            le3 le3Var = null;
            for (int i2 = 0; i2 < z6cVar.a; i2++) {
                y6c a = z6cVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (rw6.c(iArr2[i3], ne3Var.B0)) {
                        le3 le3Var2 = new le3(a.d[i3], iArr2[i3]);
                        if (le3Var != null) {
                            if (sq2.a.c(le3Var2.b, le3Var.b).c(le3Var2.a, le3Var.a).e() <= 0) {
                            }
                        }
                        y6cVar = a;
                        i = i3;
                        le3Var = le3Var2;
                    }
                }
            }
            if (y6cVar != null) {
                return new j84(y6cVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, ow4 ow4Var, int[][][] iArr, pe3 pe3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        ow4 ow4Var2 = ow4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = ow4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) ow4Var2.b)[i4]) {
                z6c z6cVar = ((z6c[]) ow4Var2.c)[i4];
                for (int i5 = 0; i5 < z6cVar.a; i5++) {
                    y6c a = z6cVar.a(i5);
                    de9 k = pe3Var.k(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        qe3 qe3Var = (qe3) k.get(i7);
                        int a2 = qe3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = or5.u(qe3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(qe3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    qe3 qe3Var2 = (qe3) k.get(i8);
                                    int i9 = i3;
                                    if (qe3Var2.a() == 2 && qe3Var.b(qe3Var2)) {
                                        arrayList2.add(qe3Var2);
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
            ow4Var2 = ow4Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((qe3) list.get(i10)).c;
        }
        qe3 qe3Var3 = (qe3) list.get(0);
        return Pair.create(new j84(qe3Var3.b, iArr2), Integer.valueOf(qe3Var3.a));
    }

    public final void i(h7c h7cVar) {
        if (h7cVar == null) {
            return;
        }
        if (h7cVar instanceof ne3) {
            this.g = (ne3) h7cVar;
            return;
        }
        me3 me3Var = new me3(this.g);
        me3Var.d(h7cVar);
        this.g = new ne3(me3Var);
    }

    public final void m(h7c h7cVar) {
        if (h7cVar instanceof ne3) {
            n((ne3) h7cVar);
        }
        me3 me3Var = new me3(this.f);
        me3Var.d(h7cVar);
        n(new ne3(me3Var));
    }

    public final void n(ne3 ne3Var) {
        boolean equals = this.f.equals(ne3Var);
        this.f = ne3Var;
        if (!equals) {
            if (ne3Var.A0 && this.d == null) {
                bld.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            i84 i84Var = this.a;
            if (i84Var != null) {
                i84Var.h.c(10, ne3Var).b();
            }
        }
    }
}
