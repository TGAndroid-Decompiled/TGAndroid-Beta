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
    public static final n28 l = new xr2(new v23((byte) 4));
    public y94 a;
    public gd3 b;
    public oy4 c;
    public final Context d;
    public final ukf e;
    public cg3 f;
    public cg3 g;
    public volatile Thread h;
    public zxa i;
    public y00 j;
    public Boolean k;

    public hg3(Context context, ukf ukfVar) {
        Context context2;
        cg3 cg3Var = cg3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = ukfVar;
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
            zpd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(oy4 oy4Var, cg3 cg3Var, z94[] z94VarArr) {
        int i = oy4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            tbc tbcVar = ((tbc[]) oy4Var.c)[i2];
            Map map = (Map) cg3Var.D0.get(i2);
            if (map != null && map.containsKey(tbcVar)) {
                Map map2 = (Map) cg3Var.D0.get(i2);
                if (map2 != null && map2.get(tbcVar) != null) {
                    gfc.e();
                    return;
                }
                z94VarArr[i2] = null;
            }
        }
    }

    public static void b(oy4 oy4Var, cg3 cg3Var, z94[] z94VarArr) {
        for (int i = 0; i < oy4Var.a; i++) {
            int i2 = ((int[]) oy4Var.b)[i];
            if (cg3Var.E0.get(i) || cg3Var.I.contains(Integer.valueOf(i2))) {
                z94VarArr[i] = null;
            }
        }
    }

    public static void c(oy4 oy4Var, cg3 cg3Var, z94[] z94VarArr) {
        z94 z94Var;
        int i = oy4Var.a;
        tbc[] tbcVarArr = (tbc[]) oy4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(tbcVarArr[i2], cg3Var, hashMap);
        }
        d((tbc) oy4Var.f, cg3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            ybc ybcVar = (ybc) hashMap.get(Integer.valueOf(((int[]) oy4Var.b)[i3]));
            if (ybcVar != null) {
                sbc sbcVar = ybcVar.a;
                wu5 wu5Var = ybcVar.b;
                if (!wu5Var.isEmpty() && tbcVarArr[i3].b(sbcVar) != -1) {
                    z94Var = new z94(sbcVar, v0f.e(wu5Var));
                } else {
                    z94Var = null;
                }
                z94VarArr[i3] = z94Var;
            }
        }
    }

    public static void d(tbc tbcVar, cg3 cg3Var, HashMap hashMap) {
        for (int i = 0; i < tbcVar.a; i++) {
            ybc ybcVar = (ybc) cg3Var.H.get(tbcVar.a(i));
            if (ybcVar != null) {
                sbc sbcVar = ybcVar.a;
                ybc ybcVar2 = (ybc) hashMap.get(Integer.valueOf(sbcVar.c));
                if (ybcVar2 == null || (ybcVar2.b.isEmpty() && !ybcVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(sbcVar.c), ybcVar);
                }
            }
        }
    }

    public static Pair e(z94[] z94VarArr, int i) {
        for (int i2 = 0; i2 < z94VarArr.length; i2++) {
            z94 z94Var = z94VarArr[i2];
            if (z94Var != null && z94Var.a.c == i) {
                return Pair.create(z94Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(fs4 fs4Var, fi9 fi9Var) {
        for (int i = 0; i < fi9Var.d; i++) {
            for (int i2 = 0; i2 < fs4Var.c.size(); i2++) {
                if (((i56) fs4Var.c.get(i2)).b.equals(fi9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(fs4 fs4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(fs4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(fs4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = gmc.a;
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

    public static boolean j(cg3 cg3Var, int i, fs4 fs4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        zbc zbcVar = cg3Var.w;
        if (zbcVar.c && (i & 2048) == 0) {
            return false;
        }
        if (zbcVar.b) {
            if (fs4Var.R == 0 && fs4Var.S == 0) {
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

    public static z94 k(tbc tbcVar, int[][] iArr, cg3 cg3Var) {
        if (cg3Var.w.a != 2) {
            int i = 0;
            sbc sbcVar = null;
            ag3 ag3Var = null;
            for (int i2 = 0; i2 < tbcVar.a; i2++) {
                sbc a = tbcVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (a37.c(iArr2[i3], cg3Var.B0)) {
                        ag3 ag3Var2 = new ag3(a.d[i3], iArr2[i3]);
                        if (ag3Var != null) {
                            if (as2.a.c(ag3Var2.b, ag3Var.b).c(ag3Var2.a, ag3Var.a).e() <= 0) {
                            }
                        }
                        sbcVar = a;
                        i = i3;
                        ag3Var = ag3Var2;
                    }
                }
            }
            if (sbcVar != null) {
                return new z94(sbcVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, oy4 oy4Var, int[][][] iArr, eg3 eg3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        oy4 oy4Var2 = oy4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = oy4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) oy4Var2.b)[i4]) {
                tbc tbcVar = ((tbc[]) oy4Var2.c)[i4];
                for (int i5 = 0; i5 < tbcVar.a; i5++) {
                    sbc a = tbcVar.a(i5);
                    fi9 q = eg3Var.q(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        fg3 fg3Var = (fg3) q.get(i7);
                        int a2 = fg3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = wu5.u(fg3Var);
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
            oy4Var2 = oy4Var;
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
        return Pair.create(new z94(fg3Var3.b, iArr2), Integer.valueOf(fg3Var3.a));
    }

    public final void i(bcc bccVar) {
        if (bccVar == null) {
            return;
        }
        if (bccVar instanceof cg3) {
            this.g = (cg3) bccVar;
            return;
        }
        bg3 bg3Var = new bg3(this.g);
        bg3Var.d(bccVar);
        this.g = new cg3(bg3Var);
    }

    public final void m(bcc bccVar) {
        if (bccVar instanceof cg3) {
            n((cg3) bccVar);
        }
        bg3 bg3Var = new bg3(this.f);
        bg3Var.d(bccVar);
        n(new cg3(bg3Var));
    }

    public final void n(cg3 cg3Var) {
        boolean equals = this.f.equals(cg3Var);
        this.f = cg3Var;
        if (!equals) {
            if (cg3Var.A0 && this.d == null) {
                zpd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            y94 y94Var = this.a;
            if (y94Var != null) {
                y94Var.h.c(10, cg3Var).b();
            }
        }
    }
}
