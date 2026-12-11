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
public final class uf3 {
    public static final l18 l = new lr2(new j23((byte) 4));
    public k94 a;
    public sc3 b;
    public ay4 c;
    public final Context d;
    public final cjf e;
    public pf3 f;
    public pf3 g;
    public volatile Thread h;
    public qwa i;
    public x00 j;
    public Boolean k;

    public uf3(Context context, cjf cjfVar) {
        Context context2;
        pf3 pf3Var = pf3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = cjfVar;
        if (pf3Var == null) {
            pf3Var.getClass();
            of3 of3Var = new of3(pf3Var);
            of3Var.d(pf3Var);
            pf3Var = new pf3(of3Var);
        }
        this.f = pf3Var;
        this.g = pf3Var;
        this.j = x00.i;
        if (pf3Var.A0 && context == null) {
            hod.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(ay4 ay4Var, pf3 pf3Var, l94[] l94VarArr) {
        int i = ay4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            aac aacVar = ((aac[]) ay4Var.c)[i2];
            Map map = (Map) pf3Var.D0.get(i2);
            if (map != null && map.containsKey(aacVar)) {
                Map map2 = (Map) pf3Var.D0.get(i2);
                if (map2 != null && map2.get(aacVar) != null) {
                    odc.d();
                    return;
                }
                l94VarArr[i2] = null;
            }
        }
    }

    public static void b(ay4 ay4Var, pf3 pf3Var, l94[] l94VarArr) {
        for (int i = 0; i < ay4Var.a; i++) {
            int i2 = ((int[]) ay4Var.b)[i];
            if (pf3Var.E0.get(i) || pf3Var.I.contains(Integer.valueOf(i2))) {
                l94VarArr[i] = null;
            }
        }
    }

    public static void c(ay4 ay4Var, pf3 pf3Var, l94[] l94VarArr) {
        l94 l94Var;
        int i = ay4Var.a;
        aac[] aacVarArr = (aac[]) ay4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(aacVarArr[i2], pf3Var, hashMap);
        }
        d((aac) ay4Var.f, pf3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            fac facVar = (fac) hashMap.get(Integer.valueOf(((int[]) ay4Var.b)[i3]));
            if (facVar != null) {
                z9c z9cVar = facVar.a;
                bu5 bu5Var = facVar.b;
                if (!bu5Var.isEmpty() && aacVarArr[i3].b(z9cVar) != -1) {
                    l94Var = new l94(z9cVar, aze.e(bu5Var));
                } else {
                    l94Var = null;
                }
                l94VarArr[i3] = l94Var;
            }
        }
    }

    public static void d(aac aacVar, pf3 pf3Var, HashMap hashMap) {
        for (int i = 0; i < aacVar.a; i++) {
            fac facVar = (fac) pf3Var.H.get(aacVar.a(i));
            if (facVar != null) {
                z9c z9cVar = facVar.a;
                fac facVar2 = (fac) hashMap.get(Integer.valueOf(z9cVar.c));
                if (facVar2 == null || (facVar2.b.isEmpty() && !facVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(z9cVar.c), facVar);
                }
            }
        }
    }

    public static Pair e(l94[] l94VarArr, int i) {
        for (int i2 = 0; i2 < l94VarArr.length; i2++) {
            l94 l94Var = l94VarArr[i2];
            if (l94Var != null && l94Var.a.c == i) {
                return Pair.create(l94Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(sr4 sr4Var, dh9 dh9Var) {
        for (int i = 0; i < dh9Var.d; i++) {
            for (int i2 = 0; i2 < sr4Var.c.size(); i2++) {
                if (((m46) sr4Var.c.get(i2)).b.equals(dh9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(sr4 sr4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(sr4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(sr4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = nkc.a;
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

    public static boolean j(pf3 pf3Var, int i, sr4 sr4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        gac gacVar = pf3Var.w;
        if (gacVar.c && (i & 2048) == 0) {
            return false;
        }
        if (gacVar.b) {
            if (sr4Var.R == 0 && sr4Var.S == 0) {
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

    public static l94 k(aac aacVar, int[][] iArr, pf3 pf3Var) {
        if (pf3Var.w.a != 2) {
            int i = 0;
            z9c z9cVar = null;
            nf3 nf3Var = null;
            for (int i2 = 0; i2 < aacVar.a; i2++) {
                z9c a = aacVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (xz6.c(iArr2[i3], pf3Var.B0)) {
                        nf3 nf3Var2 = new nf3(a.d[i3], iArr2[i3]);
                        if (nf3Var != null) {
                            if (or2.a.c(nf3Var2.b, nf3Var.b).c(nf3Var2.a, nf3Var.a).e() <= 0) {
                            }
                        }
                        z9cVar = a;
                        i = i3;
                        nf3Var = nf3Var2;
                    }
                }
            }
            if (z9cVar != null) {
                return new l94(z9cVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, ay4 ay4Var, int[][][] iArr, rf3 rf3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        ay4 ay4Var2 = ay4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = ay4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) ay4Var2.b)[i4]) {
                aac aacVar = ((aac[]) ay4Var2.c)[i4];
                for (int i5 = 0; i5 < aacVar.a; i5++) {
                    z9c a = aacVar.a(i5);
                    dh9 f = rf3Var.f(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        sf3 sf3Var = (sf3) f.get(i7);
                        int a2 = sf3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = bu5.u(sf3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(sf3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    sf3 sf3Var2 = (sf3) f.get(i8);
                                    int i9 = i3;
                                    if (sf3Var2.a() == 2 && sf3Var.b(sf3Var2)) {
                                        arrayList2.add(sf3Var2);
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
            ay4Var2 = ay4Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((sf3) list.get(i10)).c;
        }
        sf3 sf3Var3 = (sf3) list.get(0);
        return Pair.create(new l94(sf3Var3.b, iArr2), Integer.valueOf(sf3Var3.a));
    }

    public final void i(iac iacVar) {
        if (iacVar == null) {
            return;
        }
        if (iacVar instanceof pf3) {
            this.g = (pf3) iacVar;
            return;
        }
        of3 of3Var = new of3(this.g);
        of3Var.d(iacVar);
        this.g = new pf3(of3Var);
    }

    public final void m(iac iacVar) {
        if (iacVar instanceof pf3) {
            n((pf3) iacVar);
        }
        of3 of3Var = new of3(this.f);
        of3Var.d(iacVar);
        n(new pf3(of3Var));
    }

    public final void n(pf3 pf3Var) {
        boolean equals = this.f.equals(pf3Var);
        this.f = pf3Var;
        if (!equals) {
            if (pf3Var.A0 && this.d == null) {
                hod.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            k94 k94Var = this.a;
            if (k94Var != null) {
                k94Var.h.c(10, pf3Var).b();
            }
        }
    }
}
