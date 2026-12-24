package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class lm9 {
    public static lm9 B;
    public static lm9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final jm9 b;
    public final jm9 c;
    public final jm9 d;
    public final FrameLayout e;
    public final lm9 f;
    public float g;
    public float h;
    public final im9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final pm9 p;
    public float q;
    public float r;
    public boolean s;
    public final zl9 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public lm9(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.bm9 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.pm9 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lm9.<init>(android.content.Context, org.telegram.ui.ActionBar.e, bm9, android.view.View, android.view.View, float, float, pm9, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        lm9 lm9Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                lm9Var = B;
            } else {
                lm9Var = C;
            }
            if (lm9Var != null) {
                if (z) {
                    lm9Var.c();
                } else {
                    lm9Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.bm9 r15, defpackage.di0 r16, android.view.View r17, float r18, float r19, defpackage.pm9 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lm9.d(org.telegram.ui.ActionBar.e, bm9, di0, android.view.View, float, float, pm9, int, int):void");
    }

    public static int e() {
        return (int) ((cn.M(40.0f) * 2.0f) / cn.p);
    }

    public static void f() {
        lm9 lm9Var = B;
        if (lm9Var != null) {
            lm9Var.s = true;
            lm9Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        lm9 lm9Var2 = C;
        if (lm9Var2 != null) {
            View view = lm9Var2.v;
            if (view instanceof eg2) {
                ((eg2) view).R.b(lm9Var2.p);
            } else if (view instanceof fo1) {
                ((fo1) view).d0.b(lm9Var2.p);
            }
        }
    }

    public static void g() {
        lm9 lm9Var = C;
        if (lm9Var != null && !lm9Var.s) {
            lm9Var.s = true;
            lm9Var.y = System.currentTimeMillis();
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
            im9 im9Var = this.i;
            if (z) {
                this.k.removeView(im9Var);
            } else {
                cn.F2(im9Var);
            }
        } catch (Exception unused) {
        }
    }
}
