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
public final class bj3 {
    public static final qa8 l = new xt2(new v43((byte) 4));
    public de4 a;
    public qf3 b;
    public t35 c;
    public final Context d;
    public final vqh e;
    public wi3 f;
    public wi3 g;
    public volatile Thread h;
    public q7b i;
    public c20 j;
    public Boolean k;

    public bj3(Context context, vqh vqhVar) {
        Context context2;
        wi3 wi3Var = wi3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = vqhVar;
        if (wi3Var == null) {
            wi3Var.getClass();
            vi3 vi3Var = new vi3(wi3Var);
            vi3Var.d(wi3Var);
            wi3Var = new wi3(vi3Var);
        }
        this.f = wi3Var;
        this.g = wi3Var;
        this.j = c20.i;
        if (wi3Var.A0 && context == null) {
            rmf.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(t35 t35Var, wi3 wi3Var, fe4[] fe4VarArr) {
        int i = t35Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            w5e w5eVar = ((w5e[]) t35Var.c)[i2];
            Map map = (Map) wi3Var.D0.get(i2);
            if (map != null && map.containsKey(w5eVar)) {
                Map map2 = (Map) wi3Var.D0.get(i2);
                if (map2 != null && map2.get(w5eVar) != null) {
                    zwd.f();
                    return;
                }
                fe4VarArr[i2] = null;
            }
        }
    }

    public static void b(t35 t35Var, wi3 wi3Var, fe4[] fe4VarArr) {
        for (int i = 0; i < t35Var.a; i++) {
            int i2 = ((int[]) t35Var.b)[i];
            if (wi3Var.E0.get(i) || wi3Var.I.contains(Integer.valueOf(i2))) {
                fe4VarArr[i] = null;
            }
        }
    }

    public static void c(t35 t35Var, wi3 wi3Var, fe4[] fe4VarArr) {
        fe4 fe4Var;
        int i = t35Var.a;
        w5e[] w5eVarArr = (w5e[]) t35Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(w5eVarArr[i2], wi3Var, hashMap);
        }
        d((w5e) t35Var.f, wi3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            b6e b6eVar = (b6e) hashMap.get(Integer.valueOf(((int[]) t35Var.b)[i3]));
            if (b6eVar != null) {
                v5e v5eVar = b6eVar.a;
                t06 t06Var = b6eVar.b;
                if (!t06Var.isEmpty() && w5eVarArr[i3].b(v5eVar) != -1) {
                    fe4Var = new fe4(v5eVar, wxg.f(t06Var));
                } else {
                    fe4Var = null;
                }
                fe4VarArr[i3] = fe4Var;
            }
        }
    }

    public static void d(w5e w5eVar, wi3 wi3Var, HashMap hashMap) {
        for (int i = 0; i < w5eVar.a; i++) {
            b6e b6eVar = (b6e) wi3Var.H.get(w5eVar.a(i));
            if (b6eVar != null) {
                v5e v5eVar = b6eVar.a;
                b6e b6eVar2 = (b6e) hashMap.get(Integer.valueOf(v5eVar.c));
                if (b6eVar2 == null || (b6eVar2.b.isEmpty() && !b6eVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(v5eVar.c), b6eVar);
                }
            }
        }
    }

    public static Pair e(fe4[] fe4VarArr, int i) {
        for (int i2 = 0; i2 < fe4VarArr.length; i2++) {
            fe4 fe4Var = fe4VarArr[i2];
            if (fe4Var != null && fe4Var.a.c == i) {
                return Pair.create(fe4Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(cx4 cx4Var, tq9 tq9Var) {
        for (int i = 0; i < tq9Var.d; i++) {
            for (int i2 = 0; i2 < cx4Var.c.size(); i2++) {
                if (((sb6) cx4Var.c.get(i2)).b.equals(tq9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(cx4 cx4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(cx4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(cx4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = ghe.a;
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

    public static boolean j(wi3 wi3Var, int i, cx4 cx4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        c6e c6eVar = wi3Var.w;
        if (c6eVar.c && (i & 2048) == 0) {
            return false;
        }
        if (c6eVar.b) {
            if (cx4Var.R == 0 && cx4Var.S == 0) {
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

    public static fe4 k(w5e w5eVar, int[][] iArr, wi3 wi3Var) {
        if (wi3Var.w.a != 2) {
            int i = 0;
            v5e v5eVar = null;
            ui3 ui3Var = null;
            for (int i2 = 0; i2 < w5eVar.a; i2++) {
                v5e a = w5eVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (de9.c(iArr2[i3], wi3Var.B0)) {
                        ui3 ui3Var2 = new ui3(iArr2[i3], a.d[i3]);
                        if (ui3Var != null) {
                            if (au2.a.d(ui3Var2.b, ui3Var.b).d(ui3Var2.a, ui3Var.a).f() <= 0) {
                            }
                        }
                        v5eVar = a;
                        i = i3;
                        ui3Var = ui3Var2;
                    }
                }
            }
            if (v5eVar != null) {
                return new fe4(v5eVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, t35 t35Var, int[][][] iArr, yi3 yi3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        t35 t35Var2 = t35Var;
        ArrayList arrayList = new ArrayList();
        int i3 = t35Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) t35Var2.b)[i4]) {
                w5e w5eVar = ((w5e[]) t35Var2.c)[i4];
                for (int i5 = 0; i5 < w5eVar.a; i5++) {
                    v5e a = w5eVar.a(i5);
                    tq9 e = yi3Var.e(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        zi3 zi3Var = (zi3) e.get(i7);
                        int a2 = zi3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = t06.u(zi3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(zi3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    zi3 zi3Var2 = (zi3) e.get(i8);
                                    int i9 = i3;
                                    if (zi3Var2.a() == 2 && zi3Var.b(zi3Var2)) {
                                        arrayList2.add(zi3Var2);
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
            t35Var2 = t35Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((zi3) list.get(i10)).c;
        }
        zi3 zi3Var3 = (zi3) list.get(0);
        return Pair.create(new fe4(zi3Var3.b, iArr2), Integer.valueOf(zi3Var3.a));
    }

    public final void i(e6e e6eVar) {
        if (e6eVar == null) {
            return;
        }
        if (e6eVar instanceof wi3) {
            this.g = (wi3) e6eVar;
            return;
        }
        vi3 vi3Var = new vi3(this.g);
        vi3Var.d(e6eVar);
        this.g = new wi3(vi3Var);
    }

    public final void m(e6e e6eVar) {
        if (e6eVar instanceof wi3) {
            n((wi3) e6eVar);
        }
        vi3 vi3Var = new vi3(this.f);
        vi3Var.d(e6eVar);
        n(new wi3(vi3Var));
    }

    public final void n(wi3 wi3Var) {
        boolean equals = this.f.equals(wi3Var);
        this.f = wi3Var;
        if (!equals) {
            if (wi3Var.A0 && this.d == null) {
                rmf.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            de4 de4Var = this.a;
            if (de4Var != null) {
                de4Var.h.c(10, wi3Var).b();
            }
        }
    }

    public bj3(Context context) {
        this(context, new vqh((byte) 13));
    }
}
