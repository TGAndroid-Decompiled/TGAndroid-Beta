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
public final class ue3 {
    public static final jw7 l = new sq2(new k13((byte) 4));
    public f84 a;
    public tb3 b;
    public sv4 c;
    public final Context d;
    public final odf e;
    public pe3 f;
    public pe3 g;
    public volatile Thread h;
    public ira i;
    public o00 j;
    public Boolean k;

    public ue3(Context context, odf odfVar) {
        Context context2;
        pe3 pe3Var = pe3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = odfVar;
        if (pe3Var == null) {
            pe3Var.getClass();
            oe3 oe3Var = new oe3(pe3Var);
            oe3Var.d(pe3Var);
            pe3Var = new pe3(oe3Var);
        }
        this.f = pe3Var;
        this.g = pe3Var;
        this.j = o00.i;
        if (pe3Var.A0 && context == null) {
            rid.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(sv4 sv4Var, pe3 pe3Var, g84[] g84VarArr) {
        int i = sv4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            v4c v4cVar = ((v4c[]) sv4Var.c)[i2];
            Map map = (Map) pe3Var.D0.get(i2);
            if (map != null && map.containsKey(v4cVar)) {
                Map map2 = (Map) pe3Var.D0.get(i2);
                if (map2 != null && map2.get(v4cVar) != null) {
                    xjc.d();
                    return;
                }
                g84VarArr[i2] = null;
            }
        }
    }

    public static void b(sv4 sv4Var, pe3 pe3Var, g84[] g84VarArr) {
        for (int i = 0; i < sv4Var.a; i++) {
            int i2 = ((int[]) sv4Var.b)[i];
            if (pe3Var.E0.get(i) || pe3Var.I.contains(Integer.valueOf(i2))) {
                g84VarArr[i] = null;
            }
        }
    }

    public static void c(sv4 sv4Var, pe3 pe3Var, g84[] g84VarArr) {
        g84 g84Var;
        int i = sv4Var.a;
        v4c[] v4cVarArr = (v4c[]) sv4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(v4cVarArr[i2], pe3Var, hashMap);
        }
        d((v4c) sv4Var.f, pe3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            a5c a5cVar = (a5c) hashMap.get(Integer.valueOf(((int[]) sv4Var.b)[i3]));
            if (a5cVar != null) {
                u4c u4cVar = a5cVar.a;
                kq5 kq5Var = a5cVar.b;
                if (!kq5Var.isEmpty() && v4cVarArr[i3].b(u4cVar) != -1) {
                    g84Var = new g84(u4cVar, ite.e(kq5Var));
                } else {
                    g84Var = null;
                }
                g84VarArr[i3] = g84Var;
            }
        }
    }

    public static void d(v4c v4cVar, pe3 pe3Var, HashMap hashMap) {
        for (int i = 0; i < v4cVar.a; i++) {
            a5c a5cVar = (a5c) pe3Var.H.get(v4cVar.a(i));
            if (a5cVar != null) {
                u4c u4cVar = a5cVar.a;
                a5c a5cVar2 = (a5c) hashMap.get(Integer.valueOf(u4cVar.c));
                if (a5cVar2 == null || (a5cVar2.b.isEmpty() && !a5cVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(u4cVar.c), a5cVar);
                }
            }
        }
    }

    public static Pair e(g84[] g84VarArr, int i) {
        for (int i2 = 0; i2 < g84VarArr.length; i2++) {
            g84 g84Var = g84VarArr[i2];
            if (g84Var != null && g84Var.a.c == i) {
                return Pair.create(g84Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(np4 np4Var, bc9 bc9Var) {
        for (int i = 0; i < bc9Var.d; i++) {
            for (int i2 = 0; i2 < np4Var.c.size(); i2++) {
                if (((u06) np4Var.c.get(i2)).b.equals(bc9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(np4 np4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(np4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(np4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = ifc.a;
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

    public static boolean j(pe3 pe3Var, int i, np4 np4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        b5c b5cVar = pe3Var.w;
        if (b5cVar.c && (i & 2048) == 0) {
            return false;
        }
        if (b5cVar.b) {
            if (np4Var.R == 0 && np4Var.S == 0) {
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

    public static g84 k(v4c v4cVar, int[][] iArr, pe3 pe3Var) {
        if (pe3Var.w.a != 2) {
            int i = 0;
            u4c u4cVar = null;
            ne3 ne3Var = null;
            for (int i2 = 0; i2 < v4cVar.a; i2++) {
                u4c a = v4cVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (ow6.c(iArr2[i3], pe3Var.B0)) {
                        ne3 ne3Var2 = new ne3(a.d[i3], iArr2[i3]);
                        if (ne3Var != null) {
                            if (vq2.a.c(ne3Var2.b, ne3Var.b).c(ne3Var2.a, ne3Var.a).e() <= 0) {
                            }
                        }
                        u4cVar = a;
                        i = i3;
                        ne3Var = ne3Var2;
                    }
                }
            }
            if (u4cVar != null) {
                return new g84(u4cVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, sv4 sv4Var, int[][][] iArr, re3 re3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        sv4 sv4Var2 = sv4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = sv4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) sv4Var2.b)[i4]) {
                v4c v4cVar = ((v4c[]) sv4Var2.c)[i4];
                for (int i5 = 0; i5 < v4cVar.a; i5++) {
                    u4c a = v4cVar.a(i5);
                    bc9 f = re3Var.f(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        se3 se3Var = (se3) f.get(i7);
                        int a2 = se3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = kq5.u(se3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(se3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    se3 se3Var2 = (se3) f.get(i8);
                                    int i9 = i3;
                                    if (se3Var2.a() == 2 && se3Var.b(se3Var2)) {
                                        arrayList2.add(se3Var2);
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
            sv4Var2 = sv4Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((se3) list.get(i10)).c;
        }
        se3 se3Var3 = (se3) list.get(0);
        return Pair.create(new g84(se3Var3.b, iArr2), Integer.valueOf(se3Var3.a));
    }

    public final void i(d5c d5cVar) {
        if (d5cVar == null) {
            return;
        }
        if (d5cVar instanceof pe3) {
            this.g = (pe3) d5cVar;
            return;
        }
        oe3 oe3Var = new oe3(this.g);
        oe3Var.d(d5cVar);
        this.g = new pe3(oe3Var);
    }

    public final void m(d5c d5cVar) {
        if (d5cVar instanceof pe3) {
            n((pe3) d5cVar);
        }
        oe3 oe3Var = new oe3(this.f);
        oe3Var.d(d5cVar);
        n(new pe3(oe3Var));
    }

    public final void n(pe3 pe3Var) {
        boolean equals = this.f.equals(pe3Var);
        this.f = pe3Var;
        if (!equals) {
            if (pe3Var.A0 && this.d == null) {
                rid.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            f84 f84Var = this.a;
            if (f84Var != null) {
                f84Var.h.c(10, pe3Var).b();
            }
        }
    }
}
