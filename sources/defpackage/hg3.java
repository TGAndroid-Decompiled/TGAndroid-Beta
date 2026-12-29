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
public final class hg3 {
    public static final q48 l = new jr2(new b23((byte) 4));
    public pa4 a;
    public uc3 b;
    public tz4 c;
    public final Context d;
    public final wki e;
    public cg3 f;
    public cg3 g;
    public volatile Thread h;
    public jya i;
    public n10 j;
    public Boolean k;

    public hg3(Context context, wki wkiVar) {
        Context context2;
        cg3 cg3Var = cg3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = wkiVar;
        if (cg3Var == null) {
            cg3Var.getClass();
            bg3 bg3Var = new bg3(cg3Var);
            bg3Var.d(cg3Var);
            cg3Var = new cg3(bg3Var);
        }
        this.f = cg3Var;
        this.g = cg3Var;
        this.j = n10.i;
        if (cg3Var.A0 && context == null) {
            tgg.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(tz4 tz4Var, cg3 cg3Var, ra4[] ra4VarArr) {
        int i = tz4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            b0f b0fVar = ((b0f[]) tz4Var.c)[i2];
            Map map = (Map) cg3Var.D0.get(i2);
            if (map != null && map.containsKey(b0fVar)) {
                Map map2 = (Map) cg3Var.D0.get(i2);
                if (map2 != null && map2.get(b0fVar) != null) {
                    cze.e();
                    return;
                }
                ra4VarArr[i2] = null;
            }
        }
    }

    public static void b(tz4 tz4Var, cg3 cg3Var, ra4[] ra4VarArr) {
        for (int i = 0; i < tz4Var.a; i++) {
            int i2 = ((int[]) tz4Var.b)[i];
            if (cg3Var.E0.get(i) || cg3Var.I.contains(Integer.valueOf(i2))) {
                ra4VarArr[i] = null;
            }
        }
    }

    public static void c(tz4 tz4Var, cg3 cg3Var, ra4[] ra4VarArr) {
        ra4 ra4Var;
        int i = tz4Var.a;
        b0f[] b0fVarArr = (b0f[]) tz4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(b0fVarArr[i2], cg3Var, hashMap);
        }
        d((b0f) tz4Var.f, cg3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            g0f g0fVar = (g0f) hashMap.get(Integer.valueOf(((int[]) tz4Var.b)[i3]));
            if (g0fVar != null) {
                a0f a0fVar = g0fVar.a;
                fv5 fv5Var = g0fVar.b;
                if (!fv5Var.isEmpty() && b0fVarArr[i3].b(a0fVar) != -1) {
                    ra4Var = new ra4(a0fVar, xsh.f(fv5Var));
                } else {
                    ra4Var = null;
                }
                ra4VarArr[i3] = ra4Var;
            }
        }
    }

    public static void d(b0f b0fVar, cg3 cg3Var, HashMap hashMap) {
        for (int i = 0; i < b0fVar.a; i++) {
            g0f g0fVar = (g0f) cg3Var.H.get(b0fVar.a(i));
            if (g0fVar != null) {
                a0f a0fVar = g0fVar.a;
                g0f g0fVar2 = (g0f) hashMap.get(Integer.valueOf(a0fVar.c));
                if (g0fVar2 == null || (g0fVar2.b.isEmpty() && !g0fVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(a0fVar.c), g0fVar);
                }
            }
        }
    }

    public static Pair e(ra4[] ra4VarArr, int i) {
        for (int i2 = 0; i2 < ra4VarArr.length; i2++) {
            ra4 ra4Var = ra4VarArr[i2];
            if (ra4Var != null && ra4Var.a.c == i) {
                return Pair.create(ra4Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(et4 et4Var, gj9 gj9Var) {
        for (int i = 0; i < gj9Var.d; i++) {
            for (int i2 = 0; i2 < et4Var.c.size(); i2++) {
                if (((v56) et4Var.c.get(i2)).b.equals(gj9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(et4 et4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(et4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(et4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = lbf.a;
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

    public static boolean j(cg3 cg3Var, int i, et4 et4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        h0f h0fVar = cg3Var.w;
        if (h0fVar.c && (i & 2048) == 0) {
            return false;
        }
        if (h0fVar.b) {
            if (et4Var.R == 0 && et4Var.S == 0) {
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

    public static ra4 k(b0f b0fVar, int[][] iArr, cg3 cg3Var) {
        if (cg3Var.w.a != 2) {
            int i = 0;
            a0f a0fVar = null;
            ag3 ag3Var = null;
            for (int i2 = 0; i2 < b0fVar.a; i2++) {
                a0f a = b0fVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (y69.c(iArr2[i3], cg3Var.B0)) {
                        ag3 ag3Var2 = new ag3(iArr2[i3], a.d[i3]);
                        if (ag3Var != null) {
                            if (mr2.a.d(ag3Var2.b, ag3Var.b).d(ag3Var2.a, ag3Var.a).f() <= 0) {
                            }
                        }
                        a0fVar = a;
                        i = i3;
                        ag3Var = ag3Var2;
                    }
                }
            }
            if (a0fVar != null) {
                return new ra4(a0fVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, tz4 tz4Var, int[][][] iArr, eg3 eg3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        tz4 tz4Var2 = tz4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = tz4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) tz4Var2.b)[i4]) {
                b0f b0fVar = ((b0f[]) tz4Var2.c)[i4];
                for (int i5 = 0; i5 < b0fVar.a; i5++) {
                    a0f a = b0fVar.a(i5);
                    gj9 g = eg3Var.g(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        fg3 fg3Var = (fg3) g.get(i7);
                        int a2 = fg3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = fv5.u(fg3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(fg3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    fg3 fg3Var2 = (fg3) g.get(i8);
                                    int i9 = i3;
                                    if (fg3Var2.a() == 2 && fg3Var.b(fg3Var2)) {
                                        arrayList2.add(fg3Var2);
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
            tz4Var2 = tz4Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((fg3) list.get(i10)).c;
        }
        fg3 fg3Var3 = (fg3) list.get(0);
        return Pair.create(new ra4(fg3Var3.b, iArr2), Integer.valueOf(fg3Var3.a));
    }

    public final void i(j0f j0fVar) {
        if (j0fVar == null) {
            return;
        }
        if (j0fVar instanceof cg3) {
            this.g = (cg3) j0fVar;
            return;
        }
        bg3 bg3Var = new bg3(this.g);
        bg3Var.d(j0fVar);
        this.g = new cg3(bg3Var);
    }

    public final void m(j0f j0fVar) {
        if (j0fVar instanceof cg3) {
            n((cg3) j0fVar);
        }
        bg3 bg3Var = new bg3(this.f);
        bg3Var.d(j0fVar);
        n(new cg3(bg3Var));
    }

    public final void n(cg3 cg3Var) {
        boolean equals = this.f.equals(cg3Var);
        this.f = cg3Var;
        if (!equals) {
            if (cg3Var.A0 && this.d == null) {
                tgg.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            pa4 pa4Var = this.a;
            if (pa4Var != null) {
                pa4Var.h.c(10, cg3Var).b();
            }
        }
    }

    public hg3(Context context) {
        this(context, new wki((byte) 13));
    }
}
