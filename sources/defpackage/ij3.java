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
public final class ij3 {
    public static final x98 l = new du2(new b53((byte) 4));
    public ie4 a;
    public wf3 b;
    public w35 c;
    public final Context d;
    public final f6g e;
    public dj3 f;
    public dj3 g;
    public volatile Thread h;
    public y6b i;
    public e20 j;
    public Boolean k;

    public ij3(Context context, f6g f6gVar) {
        Context context2;
        dj3 dj3Var = dj3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = f6gVar;
        if (dj3Var == null) {
            dj3Var.getClass();
            cj3 cj3Var = new cj3(dj3Var);
            cj3Var.d(dj3Var);
            dj3Var = new dj3(cj3Var);
        }
        this.f = dj3Var;
        this.g = dj3Var;
        this.j = e20.i;
        if (dj3Var.A0 && context == null) {
            b2e.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(w35 w35Var, dj3 dj3Var, ke4[] ke4VarArr) {
        int i = w35Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            ilc ilcVar = ((ilc[]) w35Var.c)[i2];
            Map map = (Map) dj3Var.D0.get(i2);
            if (map != null && map.containsKey(ilcVar)) {
                Map map2 = (Map) dj3Var.D0.get(i2);
                if (map2 != null && map2.get(ilcVar) != null) {
                    qac.n();
                    return;
                }
                ke4VarArr[i2] = null;
            }
        }
    }

    public static void b(w35 w35Var, dj3 dj3Var, ke4[] ke4VarArr) {
        for (int i = 0; i < w35Var.a; i++) {
            int i2 = ((int[]) w35Var.b)[i];
            if (dj3Var.E0.get(i) || dj3Var.I.contains(Integer.valueOf(i2))) {
                ke4VarArr[i] = null;
            }
        }
    }

    public static void c(w35 w35Var, dj3 dj3Var, ke4[] ke4VarArr) {
        ke4 ke4Var;
        int i = w35Var.a;
        ilc[] ilcVarArr = (ilc[]) w35Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(ilcVarArr[i2], dj3Var, hashMap);
        }
        d((ilc) w35Var.f, dj3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            nlc nlcVar = (nlc) hashMap.get(Integer.valueOf(((int[]) w35Var.b)[i3]));
            if (nlcVar != null) {
                hlc hlcVar = nlcVar.a;
                x06 x06Var = nlcVar.b;
                if (!x06Var.isEmpty() && ilcVarArr[i3].b(hlcVar) != -1) {
                    ke4Var = new ke4(hlcVar, hdf.f(x06Var));
                } else {
                    ke4Var = null;
                }
                ke4VarArr[i3] = ke4Var;
            }
        }
    }

    public static void d(ilc ilcVar, dj3 dj3Var, HashMap hashMap) {
        for (int i = 0; i < ilcVar.a; i++) {
            nlc nlcVar = (nlc) dj3Var.H.get(ilcVar.a(i));
            if (nlcVar != null) {
                hlc hlcVar = nlcVar.a;
                nlc nlcVar2 = (nlc) hashMap.get(Integer.valueOf(hlcVar.c));
                if (nlcVar2 == null || (nlcVar2.b.isEmpty() && !nlcVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(hlcVar.c), nlcVar);
                }
            }
        }
    }

    public static Pair e(ke4[] ke4VarArr, int i) {
        for (int i2 = 0; i2 < ke4VarArr.length; i2++) {
            ke4 ke4Var = ke4VarArr[i2];
            if (ke4Var != null && ke4Var.a.c == i) {
                return Pair.create(ke4Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(gx4 gx4Var, zp9 zp9Var) {
        for (int i = 0; i < zp9Var.d; i++) {
            for (int i2 = 0; i2 < gx4Var.c.size(); i2++) {
                if (((xb6) gx4Var.c.get(i2)).b.equals(zp9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(gx4 gx4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(gx4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(gx4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = swc.a;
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

    public static boolean j(dj3 dj3Var, int i, gx4 gx4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        olc olcVar = dj3Var.w;
        if (olcVar.c && (i & 2048) == 0) {
            return false;
        }
        if (olcVar.b) {
            if (gx4Var.R == 0 && gx4Var.S == 0) {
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

    public static ke4 k(ilc ilcVar, int[][] iArr, dj3 dj3Var) {
        if (dj3Var.w.a != 2) {
            int i = 0;
            hlc hlcVar = null;
            bj3 bj3Var = null;
            for (int i2 = 0; i2 < ilcVar.a; i2++) {
                hlc a = ilcVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (hd9.c(iArr2[i3], dj3Var.B0)) {
                        bj3 bj3Var2 = new bj3(iArr2[i3], a.d[i3]);
                        if (bj3Var != null) {
                            if (gu2.a.d(bj3Var2.b, bj3Var.b).d(bj3Var2.a, bj3Var.a).f() <= 0) {
                            }
                        }
                        hlcVar = a;
                        i = i3;
                        bj3Var = bj3Var2;
                    }
                }
            }
            if (hlcVar != null) {
                return new ke4(hlcVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, w35 w35Var, int[][][] iArr, fj3 fj3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        w35 w35Var2 = w35Var;
        ArrayList arrayList = new ArrayList();
        int i3 = w35Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) w35Var2.b)[i4]) {
                ilc ilcVar = ((ilc[]) w35Var2.c)[i4];
                for (int i5 = 0; i5 < ilcVar.a; i5++) {
                    hlc a = ilcVar.a(i5);
                    zp9 e = fj3Var.e(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        gj3 gj3Var = (gj3) e.get(i7);
                        int a2 = gj3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = x06.u(gj3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(gj3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    gj3 gj3Var2 = (gj3) e.get(i8);
                                    int i9 = i3;
                                    if (gj3Var2.a() == 2 && gj3Var.b(gj3Var2)) {
                                        arrayList2.add(gj3Var2);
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
            w35Var2 = w35Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((gj3) list.get(i10)).c;
        }
        gj3 gj3Var3 = (gj3) list.get(0);
        return Pair.create(new ke4(gj3Var3.b, iArr2), Integer.valueOf(gj3Var3.a));
    }

    public final void i(qlc qlcVar) {
        if (qlcVar == null) {
            return;
        }
        if (qlcVar instanceof dj3) {
            this.g = (dj3) qlcVar;
            return;
        }
        cj3 cj3Var = new cj3(this.g);
        cj3Var.d(qlcVar);
        this.g = new dj3(cj3Var);
    }

    public final void m(qlc qlcVar) {
        if (qlcVar instanceof dj3) {
            n((dj3) qlcVar);
        }
        cj3 cj3Var = new cj3(this.f);
        cj3Var.d(qlcVar);
        n(new dj3(cj3Var));
    }

    public final void n(dj3 dj3Var) {
        boolean equals = this.f.equals(dj3Var);
        this.f = dj3Var;
        if (!equals) {
            if (dj3Var.A0 && this.d == null) {
                b2e.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            ie4 ie4Var = this.a;
            if (ie4Var != null) {
                ie4Var.h.c(10, dj3Var).b();
            }
        }
    }

    public ij3(Context context) {
        this(context, new f6g((byte) 13));
    }
}
