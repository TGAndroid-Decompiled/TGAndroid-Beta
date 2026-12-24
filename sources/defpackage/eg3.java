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
public final class eg3 {
    public static final h48 l = new vr2(new t23((byte) 4));
    public y94 a;
    public bd3 b;
    public xy4 c;
    public final Context d;
    public final rof e;
    public zf3 f;
    public zf3 g;
    public volatile Thread h;
    public d0b i;
    public z00 j;
    public Boolean k;

    public eg3(Context context, rof rofVar) {
        Context context2;
        zf3 zf3Var = zf3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = rofVar;
        if (zf3Var == null) {
            zf3Var.getClass();
            yf3 yf3Var = new yf3(zf3Var);
            yf3Var.d(zf3Var);
            zf3Var = new zf3(yf3Var);
        }
        this.f = zf3Var;
        this.g = zf3Var;
        this.j = z00.i;
        if (zf3Var.A0 && context == null) {
            rtd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(xy4 xy4Var, zf3 zf3Var, z94[] z94VarArr) {
        int i = xy4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            tec tecVar = ((tec[]) xy4Var.c)[i2];
            Map map = (Map) zf3Var.D0.get(i2);
            if (map != null && map.containsKey(tecVar)) {
                Map map2 = (Map) zf3Var.D0.get(i2);
                if (map2 != null && map2.get(tecVar) != null) {
                    xhc.e();
                    return;
                }
                z94VarArr[i2] = null;
            }
        }
    }

    public static void b(xy4 xy4Var, zf3 zf3Var, z94[] z94VarArr) {
        for (int i = 0; i < xy4Var.a; i++) {
            int i2 = ((int[]) xy4Var.b)[i];
            if (zf3Var.E0.get(i) || zf3Var.I.contains(Integer.valueOf(i2))) {
                z94VarArr[i] = null;
            }
        }
    }

    public static void c(xy4 xy4Var, zf3 zf3Var, z94[] z94VarArr) {
        z94 z94Var;
        int i = xy4Var.a;
        tec[] tecVarArr = (tec[]) xy4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(tecVarArr[i2], zf3Var, hashMap);
        }
        d((tec) xy4Var.f, zf3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            yec yecVar = (yec) hashMap.get(Integer.valueOf(((int[]) xy4Var.b)[i3]));
            if (yecVar != null) {
                sec secVar = yecVar.a;
                lv5 lv5Var = yecVar.b;
                if (!lv5Var.isEmpty() && tecVarArr[i3].b(secVar) != -1) {
                    z94Var = new z94(secVar, p4f.e(lv5Var));
                } else {
                    z94Var = null;
                }
                z94VarArr[i3] = z94Var;
            }
        }
    }

    public static void d(tec tecVar, zf3 zf3Var, HashMap hashMap) {
        for (int i = 0; i < tecVar.a; i++) {
            yec yecVar = (yec) zf3Var.H.get(tecVar.a(i));
            if (yecVar != null) {
                sec secVar = yecVar.a;
                yec yecVar2 = (yec) hashMap.get(Integer.valueOf(secVar.c));
                if (yecVar2 == null || (yecVar2.b.isEmpty() && !yecVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(secVar.c), yecVar);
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

    public static int f(is4 is4Var, gk9 gk9Var) {
        for (int i = 0; i < gk9Var.d; i++) {
            for (int i2 = 0; i2 < is4Var.c.size(); i2++) {
                if (((z56) is4Var.c.get(i2)).b.equals(gk9Var.get(i))) {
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
                String str2 = spc.a;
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

    public static boolean j(zf3 zf3Var, int i, is4 is4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        zec zecVar = zf3Var.w;
        if (zecVar.c && (i & 2048) == 0) {
            return false;
        }
        if (zecVar.b) {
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

    public static z94 k(tec tecVar, int[][] iArr, zf3 zf3Var) {
        if (zf3Var.w.a != 2) {
            int i = 0;
            sec secVar = null;
            xf3 xf3Var = null;
            for (int i2 = 0; i2 < tecVar.a; i2++) {
                sec a = tecVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (j47.c(iArr2[i3], zf3Var.B0)) {
                        xf3 xf3Var2 = new xf3(a.d[i3], iArr2[i3]);
                        if (xf3Var != null) {
                            if (yr2.a.c(xf3Var2.b, xf3Var.b).c(xf3Var2.a, xf3Var.a).e() <= 0) {
                            }
                        }
                        secVar = a;
                        i = i3;
                        xf3Var = xf3Var2;
                    }
                }
            }
            if (secVar != null) {
                return new z94(secVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, xy4 xy4Var, int[][][] iArr, bg3 bg3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        xy4 xy4Var2 = xy4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = xy4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) xy4Var2.b)[i4]) {
                tec tecVar = ((tec[]) xy4Var2.c)[i4];
                for (int i5 = 0; i5 < tecVar.a; i5++) {
                    sec a = tecVar.a(i5);
                    gk9 k = bg3Var.k(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        cg3 cg3Var = (cg3) k.get(i7);
                        int a2 = cg3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = lv5.u(cg3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(cg3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    cg3 cg3Var2 = (cg3) k.get(i8);
                                    int i9 = i3;
                                    if (cg3Var2.a() == 2 && cg3Var.b(cg3Var2)) {
                                        arrayList2.add(cg3Var2);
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
            xy4Var2 = xy4Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((cg3) list.get(i10)).c;
        }
        cg3 cg3Var3 = (cg3) list.get(0);
        return Pair.create(new z94(cg3Var3.b, iArr2), Integer.valueOf(cg3Var3.a));
    }

    public final void i(bfc bfcVar) {
        if (bfcVar == null) {
            return;
        }
        if (bfcVar instanceof zf3) {
            this.g = (zf3) bfcVar;
            return;
        }
        yf3 yf3Var = new yf3(this.g);
        yf3Var.d(bfcVar);
        this.g = new zf3(yf3Var);
    }

    public final void m(bfc bfcVar) {
        if (bfcVar instanceof zf3) {
            n((zf3) bfcVar);
        }
        yf3 yf3Var = new yf3(this.f);
        yf3Var.d(bfcVar);
        n(new zf3(yf3Var));
    }

    public final void n(zf3 zf3Var) {
        boolean equals = this.f.equals(zf3Var);
        this.f = zf3Var;
        if (!equals) {
            if (zf3Var.A0 && this.d == null) {
                rtd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            y94 y94Var = this.a;
            if (y94Var != null) {
                y94Var.h.c(10, zf3Var).b();
            }
        }
    }
}
