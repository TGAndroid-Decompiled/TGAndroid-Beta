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
public final class lf3 {
    public static final k08 l = new dr2(new b23((byte) 4));
    public d94 a;
    public kc3 b;
    public sx4 c;
    public final Context d;
    public final lif e;
    public gf3 f;
    public gf3 g;
    public volatile Thread h;
    public sva i;
    public o00 j;
    public Boolean k;

    public lf3(Context context, lif lifVar) {
        Context context2;
        gf3 gf3Var = gf3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = lifVar;
        if (gf3Var == null) {
            gf3Var.getClass();
            ff3 ff3Var = new ff3(gf3Var);
            ff3Var.d(gf3Var);
            gf3Var = new gf3(ff3Var);
        }
        this.f = gf3Var;
        this.g = gf3Var;
        this.j = o00.i;
        if (gf3Var.A0 && context == null) {
            qnd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(sx4 sx4Var, gf3 gf3Var, e94[] e94VarArr) {
        int i = sx4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            g9c g9cVar = ((g9c[]) sx4Var.c)[i2];
            Map map = (Map) gf3Var.D0.get(i2);
            if (map != null && map.containsKey(g9cVar)) {
                Map map2 = (Map) gf3Var.D0.get(i2);
                if (map2 != null && map2.get(g9cVar) != null) {
                    ucc.d();
                    return;
                }
                e94VarArr[i2] = null;
            }
        }
    }

    public static void b(sx4 sx4Var, gf3 gf3Var, e94[] e94VarArr) {
        for (int i = 0; i < sx4Var.a; i++) {
            int i2 = ((int[]) sx4Var.b)[i];
            if (gf3Var.E0.get(i) || gf3Var.I.contains(Integer.valueOf(i2))) {
                e94VarArr[i] = null;
            }
        }
    }

    public static void c(sx4 sx4Var, gf3 gf3Var, e94[] e94VarArr) {
        e94 e94Var;
        int i = sx4Var.a;
        g9c[] g9cVarArr = (g9c[]) sx4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(g9cVarArr[i2], gf3Var, hashMap);
        }
        d((g9c) sx4Var.f, gf3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            l9c l9cVar = (l9c) hashMap.get(Integer.valueOf(((int[]) sx4Var.b)[i3]));
            if (l9cVar != null) {
                f9c f9cVar = l9cVar.a;
                rs5 rs5Var = l9cVar.b;
                if (!rs5Var.isEmpty() && g9cVarArr[i3].b(f9cVar) != -1) {
                    e94Var = new e94(f9cVar, kye.e(rs5Var));
                } else {
                    e94Var = null;
                }
                e94VarArr[i3] = e94Var;
            }
        }
    }

    public static void d(g9c g9cVar, gf3 gf3Var, HashMap hashMap) {
        for (int i = 0; i < g9cVar.a; i++) {
            l9c l9cVar = (l9c) gf3Var.H.get(g9cVar.a(i));
            if (l9cVar != null) {
                f9c f9cVar = l9cVar.a;
                l9c l9cVar2 = (l9c) hashMap.get(Integer.valueOf(f9cVar.c));
                if (l9cVar2 == null || (l9cVar2.b.isEmpty() && !l9cVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(f9cVar.c), l9cVar);
                }
            }
        }
    }

    public static Pair e(e94[] e94VarArr, int i) {
        for (int i2 = 0; i2 < e94VarArr.length; i2++) {
            e94 e94Var = e94VarArr[i2];
            if (e94Var != null && e94Var.a.c == i) {
                return Pair.create(e94Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(mr4 mr4Var, yf9 yf9Var) {
        for (int i = 0; i < yf9Var.d; i++) {
            for (int i2 = 0; i2 < mr4Var.c.size(); i2++) {
                if (((e36) mr4Var.c.get(i2)).b.equals(yf9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(mr4 mr4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(mr4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(mr4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = wjc.a;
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

    public static boolean j(gf3 gf3Var, int i, mr4 mr4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        m9c m9cVar = gf3Var.w;
        if (m9cVar.c && (i & 2048) == 0) {
            return false;
        }
        if (m9cVar.b) {
            if (mr4Var.R == 0 && mr4Var.S == 0) {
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

    public static e94 k(g9c g9cVar, int[][] iArr, gf3 gf3Var) {
        if (gf3Var.w.a != 2) {
            int i = 0;
            f9c f9cVar = null;
            ef3 ef3Var = null;
            for (int i2 = 0; i2 < g9cVar.a; i2++) {
                f9c a = g9cVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (wx6.c(iArr2[i3], gf3Var.B0)) {
                        ef3 ef3Var2 = new ef3(a.d[i3], iArr2[i3]);
                        if (ef3Var != null) {
                            if (gr2.a.c(ef3Var2.b, ef3Var.b).c(ef3Var2.a, ef3Var.a).e() <= 0) {
                            }
                        }
                        f9cVar = a;
                        i = i3;
                        ef3Var = ef3Var2;
                    }
                }
            }
            if (f9cVar != null) {
                return new e94(f9cVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, sx4 sx4Var, int[][][] iArr, if3 if3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        sx4 sx4Var2 = sx4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = sx4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) sx4Var2.b)[i4]) {
                g9c g9cVar = ((g9c[]) sx4Var2.c)[i4];
                for (int i5 = 0; i5 < g9cVar.a; i5++) {
                    f9c a = g9cVar.a(i5);
                    yf9 k = if3Var.k(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        jf3 jf3Var = (jf3) k.get(i7);
                        int a2 = jf3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = rs5.u(jf3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(jf3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    jf3 jf3Var2 = (jf3) k.get(i8);
                                    int i9 = i3;
                                    if (jf3Var2.a() == 2 && jf3Var.b(jf3Var2)) {
                                        arrayList2.add(jf3Var2);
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
            sx4Var2 = sx4Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((jf3) list.get(i10)).c;
        }
        jf3 jf3Var3 = (jf3) list.get(0);
        return Pair.create(new e94(jf3Var3.b, iArr2), Integer.valueOf(jf3Var3.a));
    }

    public final void i(o9c o9cVar) {
        if (o9cVar == null) {
            return;
        }
        if (o9cVar instanceof gf3) {
            this.g = (gf3) o9cVar;
            return;
        }
        ff3 ff3Var = new ff3(this.g);
        ff3Var.d(o9cVar);
        this.g = new gf3(ff3Var);
    }

    public final void m(o9c o9cVar) {
        if (o9cVar instanceof gf3) {
            n((gf3) o9cVar);
        }
        ff3 ff3Var = new ff3(this.f);
        ff3Var.d(o9cVar);
        n(new gf3(ff3Var));
    }

    public final void n(gf3 gf3Var) {
        boolean equals = this.f.equals(gf3Var);
        this.f = gf3Var;
        if (!equals) {
            if (gf3Var.A0 && this.d == null) {
                qnd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            d94 d94Var = this.a;
            if (d94Var != null) {
                d94Var.h.c(10, gf3Var).b();
            }
        }
    }
}
