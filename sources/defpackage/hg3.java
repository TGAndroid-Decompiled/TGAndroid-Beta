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
    public static final v28 l = new xr2(new v23((byte) 4));
    public ba4 a;
    public gd3 b;
    public ty4 c;
    public final Context d;
    public final ilf e;
    public cg3 f;
    public cg3 g;
    public volatile Thread h;
    public fya i;
    public y00 j;
    public Boolean k;

    public hg3(Context context, ilf ilfVar) {
        Context context2;
        cg3 cg3Var = cg3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = ilfVar;
        if (cg3Var == null) {
            cg3Var.getClass();
            bg3 bg3Var = new bg3(cg3Var);
            bg3Var.d(cg3Var);
            cg3Var = new cg3(bg3Var);
        }
        this.f = cg3Var;
        this.g = cg3Var;
        this.j = y00.i;
        if (cg3Var.A0 && context == null) {
            nqd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(ty4 ty4Var, cg3 cg3Var, ca4[] ca4VarArr) {
        int i = ty4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            ecc eccVar = ((ecc[]) ty4Var.c)[i2];
            Map map = (Map) cg3Var.D0.get(i2);
            if (map != null && map.containsKey(eccVar)) {
                Map map2 = (Map) cg3Var.D0.get(i2);
                if (map2 != null && map2.get(eccVar) != null) {
                    rfc.e();
                    return;
                }
                ca4VarArr[i2] = null;
            }
        }
    }

    public static void b(ty4 ty4Var, cg3 cg3Var, ca4[] ca4VarArr) {
        for (int i = 0; i < ty4Var.a; i++) {
            int i2 = ((int[]) ty4Var.b)[i];
            if (cg3Var.E0.get(i) || cg3Var.I.contains(Integer.valueOf(i2))) {
                ca4VarArr[i] = null;
            }
        }
    }

    public static void c(ty4 ty4Var, cg3 cg3Var, ca4[] ca4VarArr) {
        ca4 ca4Var;
        int i = ty4Var.a;
        ecc[] eccVarArr = (ecc[]) ty4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(eccVarArr[i2], cg3Var, hashMap);
        }
        d((ecc) ty4Var.f, cg3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            jcc jccVar = (jcc) hashMap.get(Integer.valueOf(((int[]) ty4Var.b)[i3]));
            if (jccVar != null) {
                dcc dccVar = jccVar.a;
                bv5 bv5Var = jccVar.b;
                if (!bv5Var.isEmpty() && eccVarArr[i3].b(dccVar) != -1) {
                    ca4Var = new ca4(dccVar, j1f.e(bv5Var));
                } else {
                    ca4Var = null;
                }
                ca4VarArr[i3] = ca4Var;
            }
        }
    }

    public static void d(ecc eccVar, cg3 cg3Var, HashMap hashMap) {
        for (int i = 0; i < eccVar.a; i++) {
            jcc jccVar = (jcc) cg3Var.H.get(eccVar.a(i));
            if (jccVar != null) {
                dcc dccVar = jccVar.a;
                jcc jccVar2 = (jcc) hashMap.get(Integer.valueOf(dccVar.c));
                if (jccVar2 == null || (jccVar2.b.isEmpty() && !jccVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(dccVar.c), jccVar);
                }
            }
        }
    }

    public static Pair e(ca4[] ca4VarArr, int i) {
        for (int i2 = 0; i2 < ca4VarArr.length; i2++) {
            ca4 ca4Var = ca4VarArr[i2];
            if (ca4Var != null && ca4Var.a.c == i) {
                return Pair.create(ca4Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(is4 is4Var, li9 li9Var) {
        for (int i = 0; i < li9Var.d; i++) {
            for (int i2 = 0; i2 < is4Var.c.size(); i2++) {
                if (((n56) is4Var.c.get(i2)).b.equals(li9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(is4 is4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(is4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(is4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = smc.a;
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

    public static boolean j(cg3 cg3Var, int i, is4 is4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        kcc kccVar = cg3Var.w;
        if (kccVar.c && (i & 2048) == 0) {
            return false;
        }
        if (kccVar.b) {
            if (is4Var.R == 0 && is4Var.S == 0) {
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

    public static ca4 k(ecc eccVar, int[][] iArr, cg3 cg3Var) {
        if (cg3Var.w.a != 2) {
            int i = 0;
            dcc dccVar = null;
            ag3 ag3Var = null;
            for (int i2 = 0; i2 < eccVar.a; i2++) {
                dcc a = eccVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (g37.c(iArr2[i3], cg3Var.B0)) {
                        ag3 ag3Var2 = new ag3(a.d[i3], iArr2[i3]);
                        if (ag3Var != null) {
                            if (as2.a.c(ag3Var2.b, ag3Var.b).c(ag3Var2.a, ag3Var.a).e() <= 0) {
                            }
                        }
                        dccVar = a;
                        i = i3;
                        ag3Var = ag3Var2;
                    }
                }
            }
            if (dccVar != null) {
                return new ca4(dccVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, ty4 ty4Var, int[][][] iArr, eg3 eg3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        ty4 ty4Var2 = ty4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = ty4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) ty4Var2.b)[i4]) {
                ecc eccVar = ((ecc[]) ty4Var2.c)[i4];
                for (int i5 = 0; i5 < eccVar.a; i5++) {
                    dcc a = eccVar.a(i5);
                    li9 q = eg3Var.q(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        fg3 fg3Var = (fg3) q.get(i7);
                        int a2 = fg3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = bv5.u(fg3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(fg3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    fg3 fg3Var2 = (fg3) q.get(i8);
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
            ty4Var2 = ty4Var;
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
        return Pair.create(new ca4(fg3Var3.b, iArr2), Integer.valueOf(fg3Var3.a));
    }

    public final void i(mcc mccVar) {
        if (mccVar == null) {
            return;
        }
        if (mccVar instanceof cg3) {
            this.g = (cg3) mccVar;
            return;
        }
        bg3 bg3Var = new bg3(this.g);
        bg3Var.d(mccVar);
        this.g = new cg3(bg3Var);
    }

    public final void m(mcc mccVar) {
        if (mccVar instanceof cg3) {
            n((cg3) mccVar);
        }
        bg3 bg3Var = new bg3(this.f);
        bg3Var.d(mccVar);
        n(new cg3(bg3Var));
    }

    public final void n(cg3 cg3Var) {
        boolean equals = this.f.equals(cg3Var);
        this.f = cg3Var;
        if (!equals) {
            if (cg3Var.A0 && this.d == null) {
                nqd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            ba4 ba4Var = this.a;
            if (ba4Var != null) {
                ba4Var.h.c(10, cg3Var).b();
            }
        }
    }
}
