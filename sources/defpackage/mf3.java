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
public final class mf3 {
    public static final cz7 l = new dr2(new c23((byte) 4));
    public e94 a;
    public lc3 b;
    public kx4 c;
    public final Context d;
    public final wgf e;
    public hf3 f;
    public hf3 g;
    public volatile Thread h;
    public fua i;
    public o00 j;
    public Boolean k;

    public mf3(Context context, wgf wgfVar) {
        Context context2;
        hf3 hf3Var = hf3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = wgfVar;
        if (hf3Var == null) {
            hf3Var.getClass();
            gf3 gf3Var = new gf3(hf3Var);
            gf3Var.d(hf3Var);
            hf3Var = new hf3(gf3Var);
        }
        this.f = hf3Var;
        this.g = hf3Var;
        this.j = o00.i;
        if (hf3Var.A0 && context == null) {
            amd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(kx4 kx4Var, hf3 hf3Var, f94[] f94VarArr) {
        int i = kx4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            s7c s7cVar = ((s7c[]) kx4Var.c)[i2];
            Map map = (Map) hf3Var.D0.get(i2);
            if (map != null && map.containsKey(s7cVar)) {
                Map map2 = (Map) hf3Var.D0.get(i2);
                if (map2 != null && map2.get(s7cVar) != null) {
                    rkc.c();
                    return;
                }
                f94VarArr[i2] = null;
            }
        }
    }

    public static void b(kx4 kx4Var, hf3 hf3Var, f94[] f94VarArr) {
        for (int i = 0; i < kx4Var.a; i++) {
            int i2 = ((int[]) kx4Var.b)[i];
            if (hf3Var.E0.get(i) || hf3Var.I.contains(Integer.valueOf(i2))) {
                f94VarArr[i] = null;
            }
        }
    }

    public static void c(kx4 kx4Var, hf3 hf3Var, f94[] f94VarArr) {
        f94 f94Var;
        int i = kx4Var.a;
        s7c[] s7cVarArr = (s7c[]) kx4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(s7cVarArr[i2], hf3Var, hashMap);
        }
        d((s7c) kx4Var.f, hf3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            x7c x7cVar = (x7c) hashMap.get(Integer.valueOf(((int[]) kx4Var.b)[i3]));
            if (x7cVar != null) {
                r7c r7cVar = x7cVar.a;
                ks5 ks5Var = x7cVar.b;
                if (!ks5Var.isEmpty() && s7cVarArr[i3].b(r7cVar) != -1) {
                    f94Var = new f94(r7cVar, twe.e(ks5Var));
                } else {
                    f94Var = null;
                }
                f94VarArr[i3] = f94Var;
            }
        }
    }

    public static void d(s7c s7cVar, hf3 hf3Var, HashMap hashMap) {
        for (int i = 0; i < s7cVar.a; i++) {
            x7c x7cVar = (x7c) hf3Var.H.get(s7cVar.a(i));
            if (x7cVar != null) {
                r7c r7cVar = x7cVar.a;
                x7c x7cVar2 = (x7c) hashMap.get(Integer.valueOf(r7cVar.c));
                if (x7cVar2 == null || (x7cVar2.b.isEmpty() && !x7cVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(r7cVar.c), x7cVar);
                }
            }
        }
    }

    public static Pair e(f94[] f94VarArr, int i) {
        for (int i2 = 0; i2 < f94VarArr.length; i2++) {
            f94 f94Var = f94VarArr[i2];
            if (f94Var != null && f94Var.a.c == i) {
                return Pair.create(f94Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(er4 er4Var, te9 te9Var) {
        for (int i = 0; i < te9Var.d; i++) {
            for (int i2 = 0; i2 < er4Var.c.size(); i2++) {
                if (((v26) er4Var.c.get(i2)).b.equals(te9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(er4 er4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(er4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(er4Var.d);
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

    public static boolean j(hf3 hf3Var, int i, er4 er4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        y7c y7cVar = hf3Var.w;
        if (y7cVar.c && (i & 2048) == 0) {
            return false;
        }
        if (y7cVar.b) {
            if (er4Var.R == 0 && er4Var.S == 0) {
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

    public static f94 k(s7c s7cVar, int[][] iArr, hf3 hf3Var) {
        if (hf3Var.w.a != 2) {
            int i = 0;
            r7c r7cVar = null;
            ff3 ff3Var = null;
            for (int i2 = 0; i2 < s7cVar.a; i2++) {
                r7c a = s7cVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (x07.c(iArr2[i3], hf3Var.B0)) {
                        ff3 ff3Var2 = new ff3(a.d[i3], iArr2[i3]);
                        if (ff3Var != null) {
                            if (gr2.a.c(ff3Var2.b, ff3Var.b).c(ff3Var2.a, ff3Var.a).e() <= 0) {
                            }
                        }
                        r7cVar = a;
                        i = i3;
                        ff3Var = ff3Var2;
                    }
                }
            }
            if (r7cVar != null) {
                return new f94(r7cVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, kx4 kx4Var, int[][][] iArr, jf3 jf3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        kx4 kx4Var2 = kx4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = kx4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) kx4Var2.b)[i4]) {
                s7c s7cVar = ((s7c[]) kx4Var2.c)[i4];
                for (int i5 = 0; i5 < s7cVar.a; i5++) {
                    r7c a = s7cVar.a(i5);
                    te9 l2 = jf3Var.l(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        kf3 kf3Var = (kf3) l2.get(i7);
                        int a2 = kf3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = ks5.u(kf3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(kf3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    kf3 kf3Var2 = (kf3) l2.get(i8);
                                    int i9 = i3;
                                    if (kf3Var2.a() == 2 && kf3Var.b(kf3Var2)) {
                                        arrayList2.add(kf3Var2);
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
            kx4Var2 = kx4Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((kf3) list.get(i10)).c;
        }
        kf3 kf3Var3 = (kf3) list.get(0);
        return Pair.create(new f94(kf3Var3.b, iArr2), Integer.valueOf(kf3Var3.a));
    }

    public final void i(a8c a8cVar) {
        if (a8cVar == null) {
            return;
        }
        if (a8cVar instanceof hf3) {
            this.g = (hf3) a8cVar;
            return;
        }
        gf3 gf3Var = new gf3(this.g);
        gf3Var.d(a8cVar);
        this.g = new hf3(gf3Var);
    }

    public final void m(a8c a8cVar) {
        if (a8cVar instanceof hf3) {
            n((hf3) a8cVar);
        }
        gf3 gf3Var = new gf3(this.f);
        gf3Var.d(a8cVar);
        n(new hf3(gf3Var));
    }

    public final void n(hf3 hf3Var) {
        boolean equals = this.f.equals(hf3Var);
        this.f = hf3Var;
        if (!equals) {
            if (hf3Var.A0 && this.d == null) {
                amd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            e94 e94Var = this.a;
            if (e94Var != null) {
                e94Var.h.c(10, hf3Var).b();
            }
        }
    }
}
