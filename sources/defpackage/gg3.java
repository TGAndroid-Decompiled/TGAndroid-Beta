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
public final class gg3 {
    public static final z28 l = new ir2(new a23((byte) 4));
    public oa4 a;
    public tc3 b;
    public sz4 c;
    public final Context d;
    public final chi e;
    public bg3 f;
    public bg3 g;
    public volatile Thread h;
    public owa i;
    public n10 j;
    public Boolean k;

    public gg3(Context context, chi chiVar) {
        Context context2;
        bg3 bg3Var = bg3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = chiVar;
        if (bg3Var == null) {
            bg3Var.getClass();
            ag3 ag3Var = new ag3(bg3Var);
            ag3Var.d(bg3Var);
            bg3Var = new bg3(ag3Var);
        }
        this.f = bg3Var;
        this.g = bg3Var;
        this.j = n10.i;
        if (bg3Var.A0 && context == null) {
            cdg.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(sz4 sz4Var, bg3 bg3Var, qa4[] qa4VarArr) {
        int i = sz4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            xwe xweVar = ((xwe[]) sz4Var.c)[i2];
            Map map = (Map) bg3Var.D0.get(i2);
            if (map != null && map.containsKey(xweVar)) {
                Map map2 = (Map) bg3Var.D0.get(i2);
                if (map2 != null && map2.get(xweVar) != null) {
                    wte.g();
                    return;
                }
                qa4VarArr[i2] = null;
            }
        }
    }

    public static void b(sz4 sz4Var, bg3 bg3Var, qa4[] qa4VarArr) {
        for (int i = 0; i < sz4Var.a; i++) {
            int i2 = ((int[]) sz4Var.b)[i];
            if (bg3Var.E0.get(i) || bg3Var.I.contains(Integer.valueOf(i2))) {
                qa4VarArr[i] = null;
            }
        }
    }

    public static void c(sz4 sz4Var, bg3 bg3Var, qa4[] qa4VarArr) {
        qa4 qa4Var;
        int i = sz4Var.a;
        xwe[] xweVarArr = (xwe[]) sz4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(xweVarArr[i2], bg3Var, hashMap);
        }
        d((xwe) sz4Var.f, bg3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            cxe cxeVar = (cxe) hashMap.get(Integer.valueOf(((int[]) sz4Var.b)[i3]));
            if (cxeVar != null) {
                wwe wweVar = cxeVar.a;
                dv5 dv5Var = cxeVar.b;
                if (!dv5Var.isEmpty() && xweVarArr[i3].b(wweVar) != -1) {
                    qa4Var = new qa4(wweVar, eph.f(dv5Var));
                } else {
                    qa4Var = null;
                }
                qa4VarArr[i3] = qa4Var;
            }
        }
    }

    public static void d(xwe xweVar, bg3 bg3Var, HashMap hashMap) {
        for (int i = 0; i < xweVar.a; i++) {
            cxe cxeVar = (cxe) bg3Var.H.get(xweVar.a(i));
            if (cxeVar != null) {
                wwe wweVar = cxeVar.a;
                cxe cxeVar2 = (cxe) hashMap.get(Integer.valueOf(wweVar.c));
                if (cxeVar2 == null || (cxeVar2.b.isEmpty() && !cxeVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(wweVar.c), cxeVar);
                }
            }
        }
    }

    public static Pair e(qa4[] qa4VarArr, int i) {
        for (int i2 = 0; i2 < qa4VarArr.length; i2++) {
            qa4 qa4Var = qa4VarArr[i2];
            if (qa4Var != null && qa4Var.a.c == i) {
                return Pair.create(qa4Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(dt4 dt4Var, oh9 oh9Var) {
        for (int i = 0; i < oh9Var.d; i++) {
            for (int i2 = 0; i2 < dt4Var.c.size(); i2++) {
                if (((u56) dt4Var.c.get(i2)).b.equals(oh9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(dt4 dt4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(dt4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(dt4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = t7f.a;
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

    public static boolean j(bg3 bg3Var, int i, dt4 dt4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        dxe dxeVar = bg3Var.w;
        if (dxeVar.c && (i & 2048) == 0) {
            return false;
        }
        if (dxeVar.b) {
            if (dt4Var.R == 0 && dt4Var.S == 0) {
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

    public static qa4 k(xwe xweVar, int[][] iArr, bg3 bg3Var) {
        if (bg3Var.w.a != 2) {
            int i = 0;
            wwe wweVar = null;
            zf3 zf3Var = null;
            for (int i2 = 0; i2 < xweVar.a; i2++) {
                wwe a = xweVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (g59.c(iArr2[i3], bg3Var.B0)) {
                        zf3 zf3Var2 = new zf3(iArr2[i3], a.d[i3]);
                        if (zf3Var != null) {
                            if (lr2.a.d(zf3Var2.b, zf3Var.b).d(zf3Var2.a, zf3Var.a).f() <= 0) {
                            }
                        }
                        wweVar = a;
                        i = i3;
                        zf3Var = zf3Var2;
                    }
                }
            }
            if (wweVar != null) {
                return new qa4(wweVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, sz4 sz4Var, int[][][] iArr, dg3 dg3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        sz4 sz4Var2 = sz4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = sz4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) sz4Var2.b)[i4]) {
                xwe xweVar = ((xwe[]) sz4Var2.c)[i4];
                for (int i5 = 0; i5 < xweVar.a; i5++) {
                    wwe a = xweVar.a(i5);
                    oh9 g = dg3Var.g(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        eg3 eg3Var = (eg3) g.get(i7);
                        int a2 = eg3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = dv5.u(eg3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(eg3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    eg3 eg3Var2 = (eg3) g.get(i8);
                                    int i9 = i3;
                                    if (eg3Var2.a() == 2 && eg3Var.b(eg3Var2)) {
                                        arrayList2.add(eg3Var2);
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
            sz4Var2 = sz4Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((eg3) list.get(i10)).c;
        }
        eg3 eg3Var3 = (eg3) list.get(0);
        return Pair.create(new qa4(eg3Var3.b, iArr2), Integer.valueOf(eg3Var3.a));
    }

    public final void i(fxe fxeVar) {
        if (fxeVar == null) {
            return;
        }
        if (fxeVar instanceof bg3) {
            this.g = (bg3) fxeVar;
            return;
        }
        ag3 ag3Var = new ag3(this.g);
        ag3Var.d(fxeVar);
        this.g = new bg3(ag3Var);
    }

    public final void m(fxe fxeVar) {
        if (fxeVar instanceof bg3) {
            n((bg3) fxeVar);
        }
        ag3 ag3Var = new ag3(this.f);
        ag3Var.d(fxeVar);
        n(new bg3(ag3Var));
    }

    public final void n(bg3 bg3Var) {
        boolean equals = this.f.equals(bg3Var);
        this.f = bg3Var;
        if (!equals) {
            if (bg3Var.A0 && this.d == null) {
                cdg.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            oa4 oa4Var = this.a;
            if (oa4Var != null) {
                oa4Var.h.c(10, bg3Var).b();
            }
        }
    }

    public gg3(Context context) {
        this(context, new chi((byte) 13));
    }
}
