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
    public static final r28 l = new xr2(new v23((byte) 4));
    public aa4 a;
    public gd3 b;
    public qy4 c;
    public final Context d;
    public final elf e;
    public cg3 f;
    public cg3 g;
    public volatile Thread h;
    public cya i;
    public y00 j;
    public Boolean k;

    public hg3(Context context, elf elfVar) {
        Context context2;
        cg3 cg3Var = cg3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = elfVar;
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
            jqd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(qy4 qy4Var, cg3 cg3Var, ba4[] ba4VarArr) {
        int i = qy4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            acc accVar = ((acc[]) qy4Var.c)[i2];
            Map map = (Map) cg3Var.D0.get(i2);
            if (map != null && map.containsKey(accVar)) {
                Map map2 = (Map) cg3Var.D0.get(i2);
                if (map2 != null && map2.get(accVar) != null) {
                    nfc.e();
                    return;
                }
                ba4VarArr[i2] = null;
            }
        }
    }

    public static void b(qy4 qy4Var, cg3 cg3Var, ba4[] ba4VarArr) {
        for (int i = 0; i < qy4Var.a; i++) {
            int i2 = ((int[]) qy4Var.b)[i];
            if (cg3Var.E0.get(i) || cg3Var.I.contains(Integer.valueOf(i2))) {
                ba4VarArr[i] = null;
            }
        }
    }

    public static void c(qy4 qy4Var, cg3 cg3Var, ba4[] ba4VarArr) {
        ba4 ba4Var;
        int i = qy4Var.a;
        acc[] accVarArr = (acc[]) qy4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(accVarArr[i2], cg3Var, hashMap);
        }
        d((acc) qy4Var.f, cg3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            fcc fccVar = (fcc) hashMap.get(Integer.valueOf(((int[]) qy4Var.b)[i3]));
            if (fccVar != null) {
                zbc zbcVar = fccVar.a;
                yu5 yu5Var = fccVar.b;
                if (!yu5Var.isEmpty() && accVarArr[i3].b(zbcVar) != -1) {
                    ba4Var = new ba4(zbcVar, f1f.e(yu5Var));
                } else {
                    ba4Var = null;
                }
                ba4VarArr[i3] = ba4Var;
            }
        }
    }

    public static void d(acc accVar, cg3 cg3Var, HashMap hashMap) {
        for (int i = 0; i < accVar.a; i++) {
            fcc fccVar = (fcc) cg3Var.H.get(accVar.a(i));
            if (fccVar != null) {
                zbc zbcVar = fccVar.a;
                fcc fccVar2 = (fcc) hashMap.get(Integer.valueOf(zbcVar.c));
                if (fccVar2 == null || (fccVar2.b.isEmpty() && !fccVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(zbcVar.c), fccVar);
                }
            }
        }
    }

    public static Pair e(ba4[] ba4VarArr, int i) {
        for (int i2 = 0; i2 < ba4VarArr.length; i2++) {
            ba4 ba4Var = ba4VarArr[i2];
            if (ba4Var != null && ba4Var.a.c == i) {
                return Pair.create(ba4Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(hs4 hs4Var, ii9 ii9Var) {
        for (int i = 0; i < ii9Var.d; i++) {
            for (int i2 = 0; i2 < hs4Var.c.size(); i2++) {
                if (((k56) hs4Var.c.get(i2)).b.equals(ii9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(hs4 hs4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(hs4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(hs4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = nmc.a;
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

    public static boolean j(cg3 cg3Var, int i, hs4 hs4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        gcc gccVar = cg3Var.w;
        if (gccVar.c && (i & 2048) == 0) {
            return false;
        }
        if (gccVar.b) {
            if (hs4Var.R == 0 && hs4Var.S == 0) {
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

    public static ba4 k(acc accVar, int[][] iArr, cg3 cg3Var) {
        if (cg3Var.w.a != 2) {
            int i = 0;
            zbc zbcVar = null;
            ag3 ag3Var = null;
            for (int i2 = 0; i2 < accVar.a; i2++) {
                zbc a = accVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (d37.c(iArr2[i3], cg3Var.B0)) {
                        ag3 ag3Var2 = new ag3(a.d[i3], iArr2[i3]);
                        if (ag3Var != null) {
                            if (as2.a.c(ag3Var2.b, ag3Var.b).c(ag3Var2.a, ag3Var.a).e() <= 0) {
                            }
                        }
                        zbcVar = a;
                        i = i3;
                        ag3Var = ag3Var2;
                    }
                }
            }
            if (zbcVar != null) {
                return new ba4(zbcVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, qy4 qy4Var, int[][][] iArr, eg3 eg3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        qy4 qy4Var2 = qy4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = qy4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) qy4Var2.b)[i4]) {
                acc accVar = ((acc[]) qy4Var2.c)[i4];
                for (int i5 = 0; i5 < accVar.a; i5++) {
                    zbc a = accVar.a(i5);
                    ii9 q = eg3Var.q(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        fg3 fg3Var = (fg3) q.get(i7);
                        int a2 = fg3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = yu5.u(fg3Var);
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
            qy4Var2 = qy4Var;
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
        return Pair.create(new ba4(fg3Var3.b, iArr2), Integer.valueOf(fg3Var3.a));
    }

    public final void i(icc iccVar) {
        if (iccVar == null) {
            return;
        }
        if (iccVar instanceof cg3) {
            this.g = (cg3) iccVar;
            return;
        }
        bg3 bg3Var = new bg3(this.g);
        bg3Var.d(iccVar);
        this.g = new cg3(bg3Var);
    }

    public final void m(icc iccVar) {
        if (iccVar instanceof cg3) {
            n((cg3) iccVar);
        }
        bg3 bg3Var = new bg3(this.f);
        bg3Var.d(iccVar);
        n(new cg3(bg3Var));
    }

    public final void n(cg3 cg3Var) {
        boolean equals = this.f.equals(cg3Var);
        this.f = cg3Var;
        if (!equals) {
            if (cg3Var.A0 && this.d == null) {
                jqd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            aa4 aa4Var = this.a;
            if (aa4Var != null) {
                aa4Var.h.c(10, cg3Var).b();
            }
        }
    }
}
