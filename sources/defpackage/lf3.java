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
    public static final cz7 l = new cr2(new b23((byte) 4));
    public d94 a;
    public kc3 b;
    public jx4 c;
    public final Context d;
    public final xgf e;
    public gf3 f;
    public gf3 g;
    public volatile Thread h;
    public fua i;
    public n00 j;
    public Boolean k;

    public lf3(Context context, xgf xgfVar) {
        Context context2;
        gf3 gf3Var = gf3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = xgfVar;
        if (gf3Var == null) {
            gf3Var.getClass();
            ff3 ff3Var = new ff3(gf3Var);
            ff3Var.d(gf3Var);
            gf3Var = new gf3(ff3Var);
        }
        this.f = gf3Var;
        this.g = gf3Var;
        this.j = n00.i;
        if (gf3Var.A0 && context == null) {
            bmd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(jx4 jx4Var, gf3 gf3Var, e94[] e94VarArr) {
        int i = jx4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            s7c s7cVar = ((s7c[]) jx4Var.c)[i2];
            Map map = (Map) gf3Var.D0.get(i2);
            if (map != null && map.containsKey(s7cVar)) {
                Map map2 = (Map) gf3Var.D0.get(i2);
                if (map2 != null && map2.get(s7cVar) != null) {
                    rkc.c();
                    return;
                }
                e94VarArr[i2] = null;
            }
        }
    }

    public static void b(jx4 jx4Var, gf3 gf3Var, e94[] e94VarArr) {
        for (int i = 0; i < jx4Var.a; i++) {
            int i2 = ((int[]) jx4Var.b)[i];
            if (gf3Var.E0.get(i) || gf3Var.I.contains(Integer.valueOf(i2))) {
                e94VarArr[i] = null;
            }
        }
    }

    public static void c(jx4 jx4Var, gf3 gf3Var, e94[] e94VarArr) {
        e94 e94Var;
        int i = jx4Var.a;
        s7c[] s7cVarArr = (s7c[]) jx4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(s7cVarArr[i2], gf3Var, hashMap);
        }
        d((s7c) jx4Var.f, gf3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            x7c x7cVar = (x7c) hashMap.get(Integer.valueOf(((int[]) jx4Var.b)[i3]));
            if (x7cVar != null) {
                r7c r7cVar = x7cVar.a;
                js5 js5Var = x7cVar.b;
                if (!js5Var.isEmpty() && s7cVarArr[i3].b(r7cVar) != -1) {
                    e94Var = new e94(r7cVar, uwe.e(js5Var));
                } else {
                    e94Var = null;
                }
                e94VarArr[i3] = e94Var;
            }
        }
    }

    public static void d(s7c s7cVar, gf3 gf3Var, HashMap hashMap) {
        for (int i = 0; i < s7cVar.a; i++) {
            x7c x7cVar = (x7c) gf3Var.H.get(s7cVar.a(i));
            if (x7cVar != null) {
                r7c r7cVar = x7cVar.a;
                x7c x7cVar2 = (x7c) hashMap.get(Integer.valueOf(r7cVar.c));
                if (x7cVar2 == null || (x7cVar2.b.isEmpty() && !x7cVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(r7cVar.c), x7cVar);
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

    public static int f(dr4 dr4Var, te9 te9Var) {
        for (int i = 0; i < te9Var.d; i++) {
            for (int i2 = 0; i2 < dr4Var.c.size(); i2++) {
                if (((u26) dr4Var.c.get(i2)).b.equals(te9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(dr4 dr4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(dr4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(dr4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = hic.a;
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

    public static boolean j(gf3 gf3Var, int i, dr4 dr4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        y7c y7cVar = gf3Var.w;
        if (y7cVar.c && (i & 2048) == 0) {
            return false;
        }
        if (y7cVar.b) {
            if (dr4Var.R == 0 && dr4Var.S == 0) {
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

    public static e94 k(s7c s7cVar, int[][] iArr, gf3 gf3Var) {
        if (gf3Var.w.a != 2) {
            int i = 0;
            r7c r7cVar = null;
            ef3 ef3Var = null;
            for (int i2 = 0; i2 < s7cVar.a; i2++) {
                r7c a = s7cVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (ny6.c(iArr2[i3], gf3Var.B0)) {
                        ef3 ef3Var2 = new ef3(a.d[i3], iArr2[i3]);
                        if (ef3Var != null) {
                            if (fr2.a.c(ef3Var2.b, ef3Var.b).c(ef3Var2.a, ef3Var.a).e() <= 0) {
                            }
                        }
                        r7cVar = a;
                        i = i3;
                        ef3Var = ef3Var2;
                    }
                }
            }
            if (r7cVar != null) {
                return new e94(r7cVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, jx4 jx4Var, int[][][] iArr, if3 if3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        jx4 jx4Var2 = jx4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = jx4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) jx4Var2.b)[i4]) {
                s7c s7cVar = ((s7c[]) jx4Var2.c)[i4];
                for (int i5 = 0; i5 < s7cVar.a; i5++) {
                    r7c a = s7cVar.a(i5);
                    te9 l2 = if3Var.l(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        jf3 jf3Var = (jf3) l2.get(i7);
                        int a2 = jf3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = js5.u(jf3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(jf3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    jf3 jf3Var2 = (jf3) l2.get(i8);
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
            jx4Var2 = jx4Var;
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

    public final void i(a8c a8cVar) {
        if (a8cVar == null) {
            return;
        }
        if (a8cVar instanceof gf3) {
            this.g = (gf3) a8cVar;
            return;
        }
        ff3 ff3Var = new ff3(this.g);
        ff3Var.d(a8cVar);
        this.g = new gf3(ff3Var);
    }

    public final void m(a8c a8cVar) {
        if (a8cVar instanceof gf3) {
            n((gf3) a8cVar);
        }
        ff3 ff3Var = new ff3(this.f);
        ff3Var.d(a8cVar);
        n(new gf3(ff3Var));
    }

    public final void n(gf3 gf3Var) {
        boolean equals = this.f.equals(gf3Var);
        this.f = gf3Var;
        if (!equals) {
            if (gf3Var.A0 && this.d == null) {
                bmd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            d94 d94Var = this.a;
            if (d94Var != null) {
                d94Var.h.c(10, gf3Var).b();
            }
        }
    }
}
