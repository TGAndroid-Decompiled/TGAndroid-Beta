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
public final class kj3 {
    public static final ua8 l = new fu2(new d53((byte) 4));
    public ke4 a;
    public yf3 b;
    public y35 c;
    public final Context d;
    public final o7g e;
    public fj3 f;
    public fj3 g;
    public volatile Thread h;
    public x7b i;
    public e20 j;
    public Boolean k;

    public kj3(Context context, o7g o7gVar) {
        Context context2;
        fj3 fj3Var = fj3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = o7gVar;
        if (fj3Var == null) {
            fj3Var.getClass();
            ej3 ej3Var = new ej3(fj3Var);
            ej3Var.d(fj3Var);
            fj3Var = new fj3(ej3Var);
        }
        this.f = fj3Var;
        this.g = fj3Var;
        this.j = e20.i;
        if (fj3Var.A0 && context == null) {
            j3e.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(y35 y35Var, fj3 fj3Var, me4[] me4VarArr) {
        int i = y35Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            smc smcVar = ((smc[]) y35Var.c)[i2];
            Map map = (Map) fj3Var.D0.get(i2);
            if (map != null && map.containsKey(smcVar)) {
                Map map2 = (Map) fj3Var.D0.get(i2);
                if (map2 != null && map2.get(smcVar) != null) {
                    w5c.o();
                    return;
                }
                me4VarArr[i2] = null;
            }
        }
    }

    public static void b(y35 y35Var, fj3 fj3Var, me4[] me4VarArr) {
        for (int i = 0; i < y35Var.a; i++) {
            int i2 = ((int[]) y35Var.b)[i];
            if (fj3Var.E0.get(i) || fj3Var.I.contains(Integer.valueOf(i2))) {
                me4VarArr[i] = null;
            }
        }
    }

    public static void c(y35 y35Var, fj3 fj3Var, me4[] me4VarArr) {
        me4 me4Var;
        int i = y35Var.a;
        smc[] smcVarArr = (smc[]) y35Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(smcVarArr[i2], fj3Var, hashMap);
        }
        d((smc) y35Var.f, fj3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            xmc xmcVar = (xmc) hashMap.get(Integer.valueOf(((int[]) y35Var.b)[i3]));
            if (xmcVar != null) {
                rmc rmcVar = xmcVar.a;
                b16 b16Var = xmcVar.b;
                if (!b16Var.isEmpty() && smcVarArr[i3].b(rmcVar) != -1) {
                    me4Var = new me4(rmcVar, oef.f(b16Var));
                } else {
                    me4Var = null;
                }
                me4VarArr[i3] = me4Var;
            }
        }
    }

    public static void d(smc smcVar, fj3 fj3Var, HashMap hashMap) {
        for (int i = 0; i < smcVar.a; i++) {
            xmc xmcVar = (xmc) fj3Var.H.get(smcVar.a(i));
            if (xmcVar != null) {
                rmc rmcVar = xmcVar.a;
                xmc xmcVar2 = (xmc) hashMap.get(Integer.valueOf(rmcVar.c));
                if (xmcVar2 == null || (xmcVar2.b.isEmpty() && !xmcVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(rmcVar.c), xmcVar);
                }
            }
        }
    }

    public static Pair e(me4[] me4VarArr, int i) {
        for (int i2 = 0; i2 < me4VarArr.length; i2++) {
            me4 me4Var = me4VarArr[i2];
            if (me4Var != null && me4Var.a.c == i) {
                return Pair.create(me4Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(ix4 ix4Var, zq9 zq9Var) {
        for (int i = 0; i < zq9Var.d; i++) {
            for (int i2 = 0; i2 < ix4Var.c.size(); i2++) {
                if (((ac6) ix4Var.c.get(i2)).b.equals(zq9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(ix4 ix4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(ix4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(ix4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = ayc.a;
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

    public static boolean j(fj3 fj3Var, int i, ix4 ix4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        ymc ymcVar = fj3Var.w;
        if (ymcVar.c && (i & 2048) == 0) {
            return false;
        }
        if (ymcVar.b) {
            if (ix4Var.R == 0 && ix4Var.S == 0) {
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

    public static me4 k(smc smcVar, int[][] iArr, fj3 fj3Var) {
        if (fj3Var.w.a != 2) {
            int i = 0;
            rmc rmcVar = null;
            dj3 dj3Var = null;
            for (int i2 = 0; i2 < smcVar.a; i2++) {
                rmc a = smcVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (dg9.c(iArr2[i3], fj3Var.B0)) {
                        dj3 dj3Var2 = new dj3(iArr2[i3], a.d[i3]);
                        if (dj3Var != null) {
                            if (iu2.a.d(dj3Var2.b, dj3Var.b).d(dj3Var2.a, dj3Var.a).f() <= 0) {
                            }
                        }
                        rmcVar = a;
                        i = i3;
                        dj3Var = dj3Var2;
                    }
                }
            }
            if (rmcVar != null) {
                return new me4(rmcVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, y35 y35Var, int[][][] iArr, hj3 hj3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        y35 y35Var2 = y35Var;
        ArrayList arrayList = new ArrayList();
        int i3 = y35Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) y35Var2.b)[i4]) {
                smc smcVar = ((smc[]) y35Var2.c)[i4];
                for (int i5 = 0; i5 < smcVar.a; i5++) {
                    rmc a = smcVar.a(i5);
                    zq9 e = hj3Var.e(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        ij3 ij3Var = (ij3) e.get(i7);
                        int a2 = ij3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = b16.u(ij3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(ij3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    ij3 ij3Var2 = (ij3) e.get(i8);
                                    int i9 = i3;
                                    if (ij3Var2.a() == 2 && ij3Var.b(ij3Var2)) {
                                        arrayList2.add(ij3Var2);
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
            y35Var2 = y35Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((ij3) list.get(i10)).c;
        }
        ij3 ij3Var3 = (ij3) list.get(0);
        return Pair.create(new me4(ij3Var3.b, iArr2), Integer.valueOf(ij3Var3.a));
    }

    public final void i(anc ancVar) {
        if (ancVar == null) {
            return;
        }
        if (ancVar instanceof fj3) {
            this.g = (fj3) ancVar;
            return;
        }
        ej3 ej3Var = new ej3(this.g);
        ej3Var.d(ancVar);
        this.g = new fj3(ej3Var);
    }

    public final void m(anc ancVar) {
        if (ancVar instanceof fj3) {
            n((fj3) ancVar);
        }
        ej3 ej3Var = new ej3(this.f);
        ej3Var.d(ancVar);
        n(new fj3(ej3Var));
    }

    public final void n(fj3 fj3Var) {
        boolean equals = this.f.equals(fj3Var);
        this.f = fj3Var;
        if (!equals) {
            if (fj3Var.A0 && this.d == null) {
                j3e.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            ke4 ke4Var = this.a;
            if (ke4Var != null) {
                ke4Var.h.c(10, fj3Var).b();
            }
        }
    }

    public kj3(Context context) {
        this(context, new o7g((byte) 13));
    }
}
