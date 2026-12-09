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
public final class vf3 {
    public static final w18 l = new mr2(new l23((byte) 4));
    public l94 a;
    public uc3 b;
    public cy4 c;
    public final Context d;
    public final kjf e;
    public qf3 f;
    public qf3 g;
    public volatile Thread h;
    public wwa i;
    public y00 j;
    public Boolean k;

    public vf3(Context context, kjf kjfVar) {
        Context context2;
        qf3 qf3Var = qf3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = kjfVar;
        if (qf3Var == null) {
            qf3Var.getClass();
            pf3 pf3Var = new pf3(qf3Var);
            pf3Var.d(qf3Var);
            qf3Var = new qf3(pf3Var);
        }
        this.f = qf3Var;
        this.g = qf3Var;
        this.j = y00.i;
        if (qf3Var.A0 && context == null) {
            ood.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(cy4 cy4Var, qf3 qf3Var, m94[] m94VarArr) {
        int i = cy4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            gac gacVar = ((gac[]) cy4Var.c)[i2];
            Map map = (Map) qf3Var.D0.get(i2);
            if (map != null && map.containsKey(gacVar)) {
                Map map2 = (Map) qf3Var.D0.get(i2);
                if (map2 != null && map2.get(gacVar) != null) {
                    ffc.d();
                    return;
                }
                m94VarArr[i2] = null;
            }
        }
    }

    public static void b(cy4 cy4Var, qf3 qf3Var, m94[] m94VarArr) {
        for (int i = 0; i < cy4Var.a; i++) {
            int i2 = ((int[]) cy4Var.b)[i];
            if (qf3Var.E0.get(i) || qf3Var.I.contains(Integer.valueOf(i2))) {
                m94VarArr[i] = null;
            }
        }
    }

    public static void c(cy4 cy4Var, qf3 qf3Var, m94[] m94VarArr) {
        m94 m94Var;
        int i = cy4Var.a;
        gac[] gacVarArr = (gac[]) cy4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(gacVarArr[i2], qf3Var, hashMap);
        }
        d((gac) cy4Var.f, qf3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            lac lacVar = (lac) hashMap.get(Integer.valueOf(((int[]) cy4Var.b)[i3]));
            if (lacVar != null) {
                fac facVar = lacVar.a;
                cu5 cu5Var = lacVar.b;
                if (!cu5Var.isEmpty() && gacVarArr[i3].b(facVar) != -1) {
                    m94Var = new m94(facVar, jze.e(cu5Var));
                } else {
                    m94Var = null;
                }
                m94VarArr[i3] = m94Var;
            }
        }
    }

    public static void d(gac gacVar, qf3 qf3Var, HashMap hashMap) {
        for (int i = 0; i < gacVar.a; i++) {
            lac lacVar = (lac) qf3Var.H.get(gacVar.a(i));
            if (lacVar != null) {
                fac facVar = lacVar.a;
                lac lacVar2 = (lac) hashMap.get(Integer.valueOf(facVar.c));
                if (lacVar2 == null || (lacVar2.b.isEmpty() && !lacVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(facVar.c), lacVar);
                }
            }
        }
    }

    public static Pair e(m94[] m94VarArr, int i) {
        for (int i2 = 0; i2 < m94VarArr.length; i2++) {
            m94 m94Var = m94VarArr[i2];
            if (m94Var != null && m94Var.a.c == i) {
                return Pair.create(m94Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(ur4 ur4Var, mh9 mh9Var) {
        for (int i = 0; i < mh9Var.d; i++) {
            for (int i2 = 0; i2 < ur4Var.c.size(); i2++) {
                if (((p46) ur4Var.c.get(i2)).b.equals(mh9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(ur4 ur4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(ur4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(ur4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = wkc.a;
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

    public static boolean j(qf3 qf3Var, int i, ur4 ur4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        mac macVar = qf3Var.w;
        if (macVar.c && (i & 2048) == 0) {
            return false;
        }
        if (macVar.b) {
            if (ur4Var.R == 0 && ur4Var.S == 0) {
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

    public static m94 k(gac gacVar, int[][] iArr, qf3 qf3Var) {
        if (qf3Var.w.a != 2) {
            int i = 0;
            fac facVar = null;
            of3 of3Var = null;
            for (int i2 = 0; i2 < gacVar.a; i2++) {
                fac a = gacVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (j07.c(iArr2[i3], qf3Var.B0)) {
                        of3 of3Var2 = new of3(a.d[i3], iArr2[i3]);
                        if (of3Var != null) {
                            if (pr2.a.c(of3Var2.b, of3Var.b).c(of3Var2.a, of3Var.a).e() <= 0) {
                            }
                        }
                        facVar = a;
                        i = i3;
                        of3Var = of3Var2;
                    }
                }
            }
            if (facVar != null) {
                return new m94(facVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, cy4 cy4Var, int[][][] iArr, sf3 sf3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        cy4 cy4Var2 = cy4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = cy4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) cy4Var2.b)[i4]) {
                gac gacVar = ((gac[]) cy4Var2.c)[i4];
                for (int i5 = 0; i5 < gacVar.a; i5++) {
                    fac a = gacVar.a(i5);
                    mh9 j = sf3Var.j(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        tf3 tf3Var = (tf3) j.get(i7);
                        int a2 = tf3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = cu5.u(tf3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(tf3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    tf3 tf3Var2 = (tf3) j.get(i8);
                                    int i9 = i3;
                                    if (tf3Var2.a() == 2 && tf3Var.b(tf3Var2)) {
                                        arrayList2.add(tf3Var2);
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
            cy4Var2 = cy4Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((tf3) list.get(i10)).c;
        }
        tf3 tf3Var3 = (tf3) list.get(0);
        return Pair.create(new m94(tf3Var3.b, iArr2), Integer.valueOf(tf3Var3.a));
    }

    public final void i(oac oacVar) {
        if (oacVar == null) {
            return;
        }
        if (oacVar instanceof qf3) {
            this.g = (qf3) oacVar;
            return;
        }
        pf3 pf3Var = new pf3(this.g);
        pf3Var.d(oacVar);
        this.g = new qf3(pf3Var);
    }

    public final void m(oac oacVar) {
        if (oacVar instanceof qf3) {
            n((qf3) oacVar);
        }
        pf3 pf3Var = new pf3(this.f);
        pf3Var.d(oacVar);
        n(new qf3(pf3Var));
    }

    public final void n(qf3 qf3Var) {
        boolean equals = this.f.equals(qf3Var);
        this.f = qf3Var;
        if (!equals) {
            if (qf3Var.A0 && this.d == null) {
                ood.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            l94 l94Var = this.a;
            if (l94Var != null) {
                l94Var.h.c(10, qf3Var).b();
            }
        }
    }
}
