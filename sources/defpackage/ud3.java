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
public final class ud3 {
    public static final aw7 l = new vp2(new o03((byte) 4));
    public l74 a;
    public ua3 b;
    public ko c;
    public final Context d;
    public final cdf e;
    public pd3 f;
    public pd3 g;
    public volatile Thread h;
    public zqa i;
    public nz j;
    public Boolean k;

    public ud3(Context context, cdf cdfVar) {
        Context context2;
        pd3 pd3Var = pd3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = cdfVar;
        if (pd3Var == null) {
            pd3Var.getClass();
            od3 od3Var = new od3(pd3Var);
            od3Var.d(pd3Var);
            pd3Var = new pd3(od3Var);
        }
        this.f = pd3Var;
        this.g = pd3Var;
        this.j = nz.i;
        if (pd3Var.A0 && context == null) {
            bid.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(ko koVar, pd3 pd3Var, m74[] m74VarArr) {
        int i = koVar.a;
        for (int i2 = 0; i2 < i; i2++) {
            l4c l4cVar = ((l4c[]) koVar.c)[i2];
            Map map = (Map) pd3Var.D0.get(i2);
            if (map != null && map.containsKey(l4cVar)) {
                Map map2 = (Map) pd3Var.D0.get(i2);
                if (map2 != null && map2.get(l4cVar) != null) {
                    wtb.o();
                    return;
                }
                m74VarArr[i2] = null;
            }
        }
    }

    public static void b(ko koVar, pd3 pd3Var, m74[] m74VarArr) {
        for (int i = 0; i < koVar.a; i++) {
            int i2 = ((int[]) koVar.b)[i];
            if (pd3Var.E0.get(i) || pd3Var.I.contains(Integer.valueOf(i2))) {
                m74VarArr[i] = null;
            }
        }
    }

    public static void c(ko koVar, pd3 pd3Var, m74[] m74VarArr) {
        m74 m74Var;
        int i = koVar.a;
        l4c[] l4cVarArr = (l4c[]) koVar.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(l4cVarArr[i2], pd3Var, hashMap);
        }
        d((l4c) koVar.f, pd3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            q4c q4cVar = (q4c) hashMap.get(Integer.valueOf(((int[]) koVar.b)[i3]));
            if (q4cVar != null) {
                k4c k4cVar = q4cVar.a;
                op5 op5Var = q4cVar.b;
                if (!op5Var.isEmpty() && l4cVarArr[i3].b(k4cVar) != -1) {
                    m74Var = new m74(k4cVar, vse.e(op5Var));
                } else {
                    m74Var = null;
                }
                m74VarArr[i3] = m74Var;
            }
        }
    }

    public static void d(l4c l4cVar, pd3 pd3Var, HashMap hashMap) {
        for (int i = 0; i < l4cVar.a; i++) {
            q4c q4cVar = (q4c) pd3Var.H.get(l4cVar.a(i));
            if (q4cVar != null) {
                k4c k4cVar = q4cVar.a;
                q4c q4cVar2 = (q4c) hashMap.get(Integer.valueOf(k4cVar.c));
                if (q4cVar2 == null || (q4cVar2.b.isEmpty() && !q4cVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(k4cVar.c), q4cVar);
                }
            }
        }
    }

    public static Pair e(m74[] m74VarArr, int i) {
        for (int i2 = 0; i2 < m74VarArr.length; i2++) {
            m74 m74Var = m74VarArr[i2];
            if (m74Var != null && m74Var.a.c == i) {
                return Pair.create(m74Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(ip4 ip4Var, rb9 rb9Var) {
        for (int i = 0; i < rb9Var.d; i++) {
            for (int i2 = 0; i2 < ip4Var.c.size(); i2++) {
                if (((zz5) ip4Var.c.get(i2)).b.equals(rb9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(ip4 ip4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(ip4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(ip4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = xec.a;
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

    public static boolean j(pd3 pd3Var, int i, ip4 ip4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        r4c r4cVar = pd3Var.w;
        if (r4cVar.c && (i & 2048) == 0) {
            return false;
        }
        if (r4cVar.b) {
            if (ip4Var.R == 0 && ip4Var.S == 0) {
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

    public static m74 k(l4c l4cVar, int[][] iArr, pd3 pd3Var) {
        if (pd3Var.w.a != 2) {
            int i = 0;
            k4c k4cVar = null;
            nd3 nd3Var = null;
            for (int i2 = 0; i2 < l4cVar.a; i2++) {
                k4c a = l4cVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (uv6.c(iArr2[i3], pd3Var.B0)) {
                        nd3 nd3Var2 = new nd3(a.d[i3], iArr2[i3]);
                        if (nd3Var != null) {
                            if (yp2.a.c(nd3Var2.b, nd3Var.b).c(nd3Var2.a, nd3Var.a).e() <= 0) {
                            }
                        }
                        k4cVar = a;
                        i = i3;
                        nd3Var = nd3Var2;
                    }
                }
            }
            if (k4cVar != null) {
                return new m74(k4cVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, ko koVar, int[][][] iArr, rd3 rd3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        ko koVar2 = koVar;
        ArrayList arrayList = new ArrayList();
        int i3 = koVar2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) koVar2.b)[i4]) {
                l4c l4cVar = ((l4c[]) koVar2.c)[i4];
                for (int i5 = 0; i5 < l4cVar.a; i5++) {
                    k4c a = l4cVar.a(i5);
                    rb9 f = rd3Var.f(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        sd3 sd3Var = (sd3) f.get(i7);
                        int a2 = sd3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = op5.u(sd3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(sd3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    sd3 sd3Var2 = (sd3) f.get(i8);
                                    int i9 = i3;
                                    if (sd3Var2.a() == 2 && sd3Var.b(sd3Var2)) {
                                        arrayList2.add(sd3Var2);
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
            koVar2 = koVar;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((sd3) list.get(i10)).c;
        }
        sd3 sd3Var3 = (sd3) list.get(0);
        return Pair.create(new m74(sd3Var3.b, iArr2), Integer.valueOf(sd3Var3.a));
    }

    public final void i(t4c t4cVar) {
        if (t4cVar == null) {
            return;
        }
        if (t4cVar instanceof pd3) {
            this.g = (pd3) t4cVar;
            return;
        }
        od3 od3Var = new od3(this.g);
        od3Var.d(t4cVar);
        this.g = new pd3(od3Var);
    }

    public final void m(t4c t4cVar) {
        if (t4cVar instanceof pd3) {
            n((pd3) t4cVar);
        }
        od3 od3Var = new od3(this.f);
        od3Var.d(t4cVar);
        n(new pd3(od3Var));
    }

    public final void n(pd3 pd3Var) {
        boolean equals = this.f.equals(pd3Var);
        this.f = pd3Var;
        if (!equals) {
            if (pd3Var.A0 && this.d == null) {
                bid.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            l74 l74Var = this.a;
            if (l74Var != null) {
                l74Var.h.c(10, pd3Var).b();
            }
        }
    }
}
