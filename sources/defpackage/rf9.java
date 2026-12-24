package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class rf9 {
    public static rf9 B;
    public static rf9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final pf9 b;
    public final pf9 c;
    public final pf9 d;
    public final FrameLayout e;
    public final rf9 f;
    public float g;
    public float h;
    public final of9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final vf9 p;
    public float q;
    public float r;
    public boolean s;
    public final ff9 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public rf9(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.hf9 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.vf9 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf9.<init>(android.content.Context, org.telegram.ui.ActionBar.e, hf9, android.view.View, android.view.View, float, float, vf9, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        rf9 rf9Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                rf9Var = B;
            } else {
                rf9Var = C;
            }
            if (rf9Var != null) {
                if (z) {
                    rf9Var.c();
                } else {
                    rf9Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.hf9 r15, defpackage.rg0 r16, android.view.View r17, float r18, float r19, defpackage.vf9 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf9.d(org.telegram.ui.ActionBar.e, hf9, rg0, android.view.View, float, float, vf9, int, int):void");
    }

    public static int e() {
        return (int) ((bm.M(40.0f) * 2.0f) / bm.p);
    }

    public static void f() {
        rf9 rf9Var = B;
        if (rf9Var != null) {
            rf9Var.s = true;
            rf9Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        rf9 rf9Var2 = C;
        if (rf9Var2 != null) {
            View view = rf9Var2.v;
            if (view instanceof yd2) {
                ((yd2) view).O.b(rf9Var2.p);
            } else if (view instanceof im1) {
                ((im1) view).a0.b(rf9Var2.p);
            }
        }
    }

    public static void g() {
        rf9 rf9Var = C;
        if (rf9Var != null && !rf9Var.s) {
            rf9Var.s = true;
            rf9Var.y = System.currentTimeMillis();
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
            of9 of9Var = this.i;
            if (z) {
                this.k.removeView(of9Var);
            } else {
                bm.F2(of9Var);
            }
        } catch (Exception unused) {
        }
    }
}
