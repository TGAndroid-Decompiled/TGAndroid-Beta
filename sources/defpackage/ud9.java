package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class ud9 {
    public static ud9 B;
    public static ud9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final sd9 b;
    public final sd9 c;
    public final sd9 d;
    public final FrameLayout e;
    public final ud9 f;
    public float g;
    public float h;
    public final rd9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final yd9 p;
    public float q;
    public float r;
    public boolean s;
    public final id9 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public ud9(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.kd9 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.yd9 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud9.<init>(android.content.Context, org.telegram.ui.ActionBar.e, kd9, android.view.View, android.view.View, float, float, yd9, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        ud9 ud9Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                ud9Var = B;
            } else {
                ud9Var = C;
            }
            if (ud9Var != null) {
                if (z) {
                    ud9Var.c();
                } else {
                    ud9Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.kd9 r15, defpackage.rg0 r16, android.view.View r17, float r18, float r19, defpackage.yd9 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud9.d(org.telegram.ui.ActionBar.e, kd9, rg0, android.view.View, float, float, yd9, int, int):void");
    }

    public static int e() {
        return (int) ((bm.M(40.0f) * 2.0f) / bm.p);
    }

    public static void f() {
        ud9 ud9Var = B;
        if (ud9Var != null) {
            ud9Var.s = true;
            ud9Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        ud9 ud9Var2 = C;
        if (ud9Var2 != null) {
            View view = ud9Var2.v;
            if (view instanceof yd2) {
                ((yd2) view).O.b(ud9Var2.p);
            } else if (view instanceof lm1) {
                ((lm1) view).a0.b(ud9Var2.p);
            }
        }
    }

    public static void g() {
        ud9 ud9Var = C;
        if (ud9Var != null && !ud9Var.s) {
            ud9Var.s = true;
            ud9Var.y = System.currentTimeMillis();
            if (C.a == 1 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                View view = C.v;
                if (view != null) {
                    view.performHapticFeedback(3);
                }
            }
        }
    }

    public final void c() {
        try {
            boolean z = this.w;
            rd9 rd9Var = this.i;
            if (z) {
                this.k.removeView(rd9Var);
            } else {
                bm.E2(rd9Var);
            }
        } catch (Exception unused) {
        }
    }
}
