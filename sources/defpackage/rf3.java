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
public final class rf3 {
    public static final r08 l = new hr2(new g23((byte) 4));
    public h94 a;
    public pc3 b;
    public yx4 c;
    public final Context d;
    public final rif e;
    public mf3 f;
    public mf3 g;
    public volatile Thread h;
    public awa i;
    public t00 j;
    public Boolean k;

    public rf3(Context context, rif rifVar) {
        Context context2;
        mf3 mf3Var = mf3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = rifVar;
        if (mf3Var == null) {
            mf3Var.getClass();
            lf3 lf3Var = new lf3(mf3Var);
            lf3Var.d(mf3Var);
            mf3Var = new mf3(lf3Var);
        }
        this.f = mf3Var;
        this.g = mf3Var;
        this.j = t00.i;
        if (mf3Var.A0 && context == null) {
            vnd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(yx4 yx4Var, mf3 mf3Var, i94[] i94VarArr) {
        int i = yx4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            m9c m9cVar = ((m9c[]) yx4Var.c)[i2];
            Map map = (Map) mf3Var.D0.get(i2);
            if (map != null && map.containsKey(m9cVar)) {
                Map map2 = (Map) mf3Var.D0.get(i2);
                if (map2 != null && map2.get(m9cVar) != null) {
                    lec.d();
                    return;
                }
                i94VarArr[i2] = null;
            }
        }
    }

    public static void b(yx4 yx4Var, mf3 mf3Var, i94[] i94VarArr) {
        for (int i = 0; i < yx4Var.a; i++) {
            int i2 = ((int[]) yx4Var.b)[i];
            if (mf3Var.E0.get(i) || mf3Var.I.contains(Integer.valueOf(i2))) {
                i94VarArr[i] = null;
            }
        }
    }

    public static void c(yx4 yx4Var, mf3 mf3Var, i94[] i94VarArr) {
        i94 i94Var;
        int i = yx4Var.a;
        m9c[] m9cVarArr = (m9c[]) yx4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(m9cVarArr[i2], mf3Var, hashMap);
        }
        d((m9c) yx4Var.f, mf3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            r9c r9cVar = (r9c) hashMap.get(Integer.valueOf(((int[]) yx4Var.b)[i3]));
            if (r9cVar != null) {
                l9c l9cVar = r9cVar.a;
                ys5 ys5Var = r9cVar.b;
                if (!ys5Var.isEmpty() && m9cVarArr[i3].b(l9cVar) != -1) {
                    i94Var = new i94(l9cVar, oye.e(ys5Var));
                } else {
                    i94Var = null;
                }
                i94VarArr[i3] = i94Var;
            }
        }
    }

    public static void d(m9c m9cVar, mf3 mf3Var, HashMap hashMap) {
        for (int i = 0; i < m9cVar.a; i++) {
            r9c r9cVar = (r9c) mf3Var.H.get(m9cVar.a(i));
            if (r9cVar != null) {
                l9c l9cVar = r9cVar.a;
                r9c r9cVar2 = (r9c) hashMap.get(Integer.valueOf(l9cVar.c));
                if (r9cVar2 == null || (r9cVar2.b.isEmpty() && !r9cVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(l9cVar.c), r9cVar);
                }
            }
        }
    }

    public static Pair e(i94[] i94VarArr, int i) {
        for (int i2 = 0; i2 < i94VarArr.length; i2++) {
            i94 i94Var = i94VarArr[i2];
            if (i94Var != null && i94Var.a.c == i) {
                return Pair.create(i94Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(or4 or4Var, ig9 ig9Var) {
        for (int i = 0; i < ig9Var.d; i++) {
            for (int i2 = 0; i2 < or4Var.c.size(); i2++) {
                if (((j36) or4Var.c.get(i2)).b.equals(ig9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(or4 or4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(or4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(or4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = dkc.a;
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

    public static boolean j(mf3 mf3Var, int i, or4 or4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        s9c s9cVar = mf3Var.w;
        if (s9cVar.c && (i & 2048) == 0) {
            return false;
        }
        if (s9cVar.b) {
            if (or4Var.R == 0 && or4Var.S == 0) {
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

    public static i94 k(m9c m9cVar, int[][] iArr, mf3 mf3Var) {
        if (mf3Var.w.a != 2) {
            int i = 0;
            l9c l9cVar = null;
            kf3 kf3Var = null;
            for (int i2 = 0; i2 < m9cVar.a; i2++) {
                l9c a = m9cVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (ez6.c(iArr2[i3], mf3Var.B0)) {
                        kf3 kf3Var2 = new kf3(a.d[i3], iArr2[i3]);
                        if (kf3Var != null) {
                            if (kr2.a.c(kf3Var2.b, kf3Var.b).c(kf3Var2.a, kf3Var.a).e() <= 0) {
                            }
                        }
                        l9cVar = a;
                        i = i3;
                        kf3Var = kf3Var2;
                    }
                }
            }
            if (l9cVar != null) {
                return new i94(l9cVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, yx4 yx4Var, int[][][] iArr, of3 of3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        yx4 yx4Var2 = yx4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = yx4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) yx4Var2.b)[i4]) {
                m9c m9cVar = ((m9c[]) yx4Var2.c)[i4];
                for (int i5 = 0; i5 < m9cVar.a; i5++) {
                    l9c a = m9cVar.a(i5);
                    ig9 i6 = of3Var.i(i4, a, iArr[i4][i5]);
                    int i7 = a.a;
                    boolean[] zArr = new boolean[i7];
                    int i8 = 0;
                    while (i8 < i7) {
                        pf3 pf3Var = (pf3) i6.get(i8);
                        int a2 = pf3Var.a();
                        if (!zArr[i8] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = ys5.u(pf3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pf3Var);
                                int i9 = i8 + 1;
                                while (i9 < i7) {
                                    pf3 pf3Var2 = (pf3) i6.get(i9);
                                    int i10 = i3;
                                    if (pf3Var2.a() == 2 && pf3Var.b(pf3Var2)) {
                                        arrayList2.add(pf3Var2);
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
            yx4Var2 = yx4Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            iArr2[i11] = ((pf3) list.get(i11)).c;
        }
        pf3 pf3Var3 = (pf3) list.get(0);
        return Pair.create(new i94(pf3Var3.b, iArr2), Integer.valueOf(pf3Var3.a));
    }

    public final void i(u9c u9cVar) {
        if (u9cVar == null) {
            return;
        }
        if (u9cVar instanceof mf3) {
            this.g = (mf3) u9cVar;
            return;
        }
        lf3 lf3Var = new lf3(this.g);
        lf3Var.d(u9cVar);
        this.g = new mf3(lf3Var);
    }

    public final void m(u9c u9cVar) {
        if (u9cVar instanceof mf3) {
            n((mf3) u9cVar);
        }
        lf3 lf3Var = new lf3(this.f);
        lf3Var.d(u9cVar);
        n(new mf3(lf3Var));
    }

    public final void n(mf3 mf3Var) {
        boolean equals = this.f.equals(mf3Var);
        this.f = mf3Var;
        if (!equals) {
            if (mf3Var.A0 && this.d == null) {
                vnd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            h94 h94Var = this.a;
            if (h94Var != null) {
                h94Var.h.c(10, mf3Var).b();
            }
        }
    }
}
