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
public final class qe3 {
    public static final g08 l = new tp2(new m03((byte) 4));
    public o84 a;
    public fb3 b;
    public dx4 c;
    public final Context d;
    public final hsi e;
    public le3 f;
    public le3 g;
    public volatile Thread h;
    public rra i;
    public i10 j;
    public Boolean k;

    public qe3(Context context, hsi hsiVar) {
        Context context2;
        le3 le3Var = le3.F0;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.d = context2;
        this.e = hsiVar;
        if (le3Var == null) {
            le3Var.getClass();
            ke3 ke3Var = new ke3(le3Var);
            ke3Var.d(le3Var);
            le3Var = new le3(ke3Var);
        }
        this.f = le3Var;
        this.g = le3Var;
        this.j = i10.i;
        if (le3Var.A0 && context == null) {
            log.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(dx4 dx4Var, le3 le3Var, q84[] q84VarArr) {
        int i = dx4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            j8f j8fVar = ((j8f[]) dx4Var.c)[i2];
            Map map = (Map) le3Var.D0.get(i2);
            if (map != null && map.containsKey(j8fVar)) {
                Map map2 = (Map) le3Var.D0.get(i2);
                if (map2 != null && map2.get(j8fVar) != null) {
                    v8f.e();
                    return;
                }
                q84VarArr[i2] = null;
            }
        }
    }

    public static void b(dx4 dx4Var, le3 le3Var, q84[] q84VarArr) {
        for (int i = 0; i < dx4Var.a; i++) {
            int i2 = ((int[]) dx4Var.b)[i];
            if (le3Var.E0.get(i) || le3Var.I.contains(Integer.valueOf(i2))) {
                q84VarArr[i] = null;
            }
        }
    }

    public static void c(dx4 dx4Var, le3 le3Var, q84[] q84VarArr) {
        q84 q84Var;
        int i = dx4Var.a;
        j8f[] j8fVarArr = (j8f[]) dx4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(j8fVarArr[i2], le3Var, hashMap);
        }
        d((j8f) dx4Var.f, le3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            o8f o8fVar = (o8f) hashMap.get(Integer.valueOf(((int[]) dx4Var.b)[i3]));
            if (o8fVar != null) {
                i8f i8fVar = o8fVar.a;
                vr5 vr5Var = o8fVar.b;
                if (!vr5Var.isEmpty() && j8fVarArr[i3].b(i8fVar) != -1) {
                    q84Var = new q84(i8fVar, h1i.f(vr5Var));
                } else {
                    q84Var = null;
                }
                q84VarArr[i3] = q84Var;
            }
        }
    }

    public static void d(j8f j8fVar, le3 le3Var, HashMap hashMap) {
        for (int i = 0; i < j8fVar.a; i++) {
            o8f o8fVar = (o8f) le3Var.H.get(j8fVar.a(i));
            if (o8fVar != null) {
                i8f i8fVar = o8fVar.a;
                o8f o8fVar2 = (o8f) hashMap.get(Integer.valueOf(i8fVar.c));
                if (o8fVar2 == null || (o8fVar2.b.isEmpty() && !o8fVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(i8fVar.c), o8fVar);
                }
            }
        }
    }

    public static Pair e(q84[] q84VarArr, int i) {
        for (int i2 = 0; i2 < q84VarArr.length; i2++) {
            q84 q84Var = q84VarArr[i2];
            if (q84Var != null && q84Var.a.c == i) {
                return Pair.create(q84Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(qq4 qq4Var, wd9 wd9Var) {
        for (int i = 0; i < wd9Var.d; i++) {
            for (int i2 = 0; i2 < qq4Var.c.size(); i2++) {
                if (((k26) qq4Var.c.get(i2)).b.equals(wd9Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(qq4 qq4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(qq4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(qq4Var.d);
        if (h2 != null && h != null) {
            if (!h2.startsWith(h) && !h.startsWith(h2)) {
                String str2 = pjf.a;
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

    public static boolean j(le3 le3Var, int i, qq4 qq4Var) {
        boolean z;
        boolean z2;
        if ((i & 3584) == 0) {
            return false;
        }
        p8f p8fVar = le3Var.w;
        if (p8fVar.c && (i & 2048) == 0) {
            return false;
        }
        if (p8fVar.b) {
            if (qq4Var.R == 0 && qq4Var.S == 0) {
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

    public static q84 k(j8f j8fVar, int[][] iArr, le3 le3Var) {
        if (le3Var.w.a != 2) {
            int i = 0;
            i8f i8fVar = null;
            je3 je3Var = null;
            for (int i2 = 0; i2 < j8fVar.a; i2++) {
                i8f a = j8fVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (dd8.c(iArr2[i3], le3Var.B0)) {
                        je3 je3Var2 = new je3(iArr2[i3], a.d[i3]);
                        if (je3Var != null) {
                            if (wp2.a.d(je3Var2.b, je3Var.b).d(je3Var2.a, je3Var.a).f() <= 0) {
                            }
                        }
                        i8fVar = a;
                        i = i3;
                        je3Var = je3Var2;
                    }
                }
            }
            if (i8fVar != null) {
                return new q84(i8fVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, dx4 dx4Var, int[][][] iArr, ne3 ne3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        dx4 dx4Var2 = dx4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = dx4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) dx4Var2.b)[i4]) {
                j8f j8fVar = ((j8f[]) dx4Var2.c)[i4];
                for (int i5 = 0; i5 < j8fVar.a; i5++) {
                    i8f a = j8fVar.a(i5);
                    wd9 b = ne3Var.b(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        oe3 oe3Var = (oe3) b.get(i7);
                        int a2 = oe3Var.a();
                        if (!zArr[i7] && a2 != 0) {
                            if (a2 == 1) {
                                randomAccess = vr5.u(oe3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(oe3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    oe3 oe3Var2 = (oe3) b.get(i8);
                                    int i9 = i3;
                                    if (oe3Var2.a() == 2 && oe3Var.b(oe3Var2)) {
                                        arrayList2.add(oe3Var2);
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
            dx4Var2 = dx4Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((oe3) list.get(i10)).c;
        }
        oe3 oe3Var3 = (oe3) list.get(0);
        return Pair.create(new q84(oe3Var3.b, iArr2), Integer.valueOf(oe3Var3.a));
    }

    public final void i(r8f r8fVar) {
        if (r8fVar == null) {
            return;
        }
        if (r8fVar instanceof le3) {
            this.g = (le3) r8fVar;
            return;
        }
        ke3 ke3Var = new ke3(this.g);
        ke3Var.d(r8fVar);
        this.g = new le3(ke3Var);
    }

    public final void m(r8f r8fVar) {
        if (r8fVar instanceof le3) {
            n((le3) r8fVar);
        }
        ke3 ke3Var = new ke3(this.f);
        ke3Var.d(r8fVar);
        n(new le3(ke3Var));
    }

    public final void n(le3 le3Var) {
        boolean equals = this.f.equals(le3Var);
        this.f = le3Var;
        if (!equals) {
            if (le3Var.A0 && this.d == null) {
                log.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            o84 o84Var = this.a;
            if (o84Var != null) {
                o84Var.h.c(10, le3Var).b();
            }
        }
    }

    public qe3(Context context) {
        this(context, new hsi((byte) 13));
    }
}
