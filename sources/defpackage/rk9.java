package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class rk9 {
    public static rk9 B;
    public static rk9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final pk9 b;
    public final pk9 c;
    public final pk9 d;
    public final FrameLayout e;
    public final rk9 f;
    public float g;
    public float h;
    public final ok9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final vk9 p;
    public float q;
    public float r;
    public boolean s;
    public final fk9 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public rk9(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.hk9 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.vk9 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk9.<init>(android.content.Context, org.telegram.ui.ActionBar.e, hk9, android.view.View, android.view.View, float, float, vk9, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        rk9 rk9Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                rk9Var = B;
            } else {
                rk9Var = C;
            }
            if (rk9Var != null) {
                if (z) {
                    rk9Var.c();
                } else {
                    rk9Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.hk9 r15, defpackage.ch0 r16, android.view.View r17, float r18, float r19, defpackage.vk9 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk9.d(org.telegram.ui.ActionBar.e, hk9, ch0, android.view.View, float, float, vk9, int, int):void");
    }

    public static int e() {
        return (int) ((cm.M(40.0f) * 2.0f) / cm.p);
    }

    public static void f() {
        rk9 rk9Var = B;
        if (rk9Var != null) {
            rk9Var.s = true;
            rk9Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        rk9 rk9Var2 = C;
        if (rk9Var2 != null) {
            View view = rk9Var2.v;
            if (view instanceof bf2) {
                ((bf2) view).R.b(rk9Var2.p);
            } else if (view instanceof hn1) {
                ((hn1) view).d0.b(rk9Var2.p);
            }
        }
    }

    public static void g() {
        rk9 rk9Var = C;
        if (rk9Var != null && !rk9Var.s) {
            rk9Var.s = true;
            rk9Var.y = System.currentTimeMillis();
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
            ok9 ok9Var = this.i;
            if (z) {
                this.k.removeView(ok9Var);
            } else {
                cm.E2(ok9Var);
            }
        } catch (Exception unused) {
        }
    }
}
