package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class g89 {
    public static g89 B;
    public static g89 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final e89 b;
    public final e89 c;
    public final e89 d;
    public final FrameLayout e;
    public final g89 f;
    public float g;
    public float h;
    public final d89 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final k89 p;
    public float q;
    public float r;
    public boolean s;
    public final u79 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public g89(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.w79 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.k89 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g89.<init>(android.content.Context, org.telegram.ui.ActionBar.e, w79, android.view.View, android.view.View, float, float, k89, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        g89 g89Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                g89Var = B;
            } else {
                g89Var = C;
            }
            if (g89Var != null) {
                if (z) {
                    g89Var.c();
                } else {
                    g89Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.w79 r15, defpackage.jf0 r16, android.view.View r17, float r18, float r19, defpackage.k89 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g89.d(org.telegram.ui.ActionBar.e, w79, jf0, android.view.View, float, float, k89, int, int):void");
    }

    public static int e() {
        return (int) ((hl.M(40.0f) * 2.0f) / hl.p);
    }

    public static void f() {
        g89 g89Var = B;
        if (g89Var != null) {
            g89Var.s = true;
            g89Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        g89 g89Var2 = C;
        if (g89Var2 != null) {
            View view = g89Var2.v;
            if (view instanceof fc2) {
                ((fc2) view).O.b(g89Var2.p);
            } else if (view instanceof fl1) {
                ((fl1) view).F0.b(g89Var2.p);
            }
        }
    }

    public static void g() {
        g89 g89Var = C;
        if (g89Var != null && !g89Var.s) {
            g89Var.s = true;
            g89Var.y = System.currentTimeMillis();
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
            d89 d89Var = this.i;
            if (z) {
                this.k.removeView(d89Var);
            } else {
                hl.C2(d89Var);
            }
        } catch (Exception unused) {
        }
    }
}
