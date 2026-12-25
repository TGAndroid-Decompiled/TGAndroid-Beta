package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class ll9 {
    public static ll9 B;
    public static ll9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final jl9 b;
    public final jl9 c;
    public final jl9 d;
    public final FrameLayout e;
    public final ll9 f;
    public float g;
    public float h;
    public final il9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final pl9 p;
    public float q;
    public float r;
    public boolean s;
    public final zk9 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public ll9(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.bl9 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.pl9 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll9.<init>(android.content.Context, org.telegram.ui.ActionBar.e, bl9, android.view.View, android.view.View, float, float, pl9, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        ll9 ll9Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                ll9Var = B;
            } else {
                ll9Var = C;
            }
            if (ll9Var != null) {
                if (z) {
                    ll9Var.c();
                } else {
                    ll9Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.bl9 r15, defpackage.di0 r16, android.view.View r17, float r18, float r19, defpackage.pl9 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll9.d(org.telegram.ui.ActionBar.e, bl9, di0, android.view.View, float, float, pl9, int, int):void");
    }

    public static int e() {
        return (int) ((cn.M(40.0f) * 2.0f) / cn.p);
    }

    public static void f() {
        ll9 ll9Var = B;
        if (ll9Var != null) {
            ll9Var.s = true;
            ll9Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        ll9 ll9Var2 = C;
        if (ll9Var2 != null) {
            View view = ll9Var2.v;
            if (view instanceof dg2) {
                ((dg2) view).R.b(ll9Var2.p);
            } else if (view instanceof do1) {
                ((do1) view).d0.b(ll9Var2.p);
            }
        }
    }

    public static void g() {
        ll9 ll9Var = C;
        if (ll9Var != null && !ll9Var.s) {
            ll9Var.s = true;
            ll9Var.y = System.currentTimeMillis();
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
            il9 il9Var = this.i;
            if (z) {
                this.k.removeView(il9Var);
            } else {
                cn.F2(il9Var);
            }
        } catch (Exception unused) {
        }
    }
}
