package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class l99 {
    public static l99 B;
    public static l99 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final j99 b;
    public final j99 c;
    public final j99 d;
    public final FrameLayout e;
    public final l99 f;
    public float g;
    public float h;
    public final i99 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final p99 p;
    public float q;
    public float r;
    public boolean s;
    public final a99 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public l99(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.c99 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.p99 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l99.<init>(android.content.Context, org.telegram.ui.ActionBar.e, c99, android.view.View, android.view.View, float, float, p99, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        l99 l99Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                l99Var = B;
            } else {
                l99Var = C;
            }
            if (l99Var != null) {
                if (z) {
                    l99Var.c();
                } else {
                    l99Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.c99 r15, defpackage.bh0 r16, android.view.View r17, float r18, float r19, defpackage.p99 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l99.d(org.telegram.ui.ActionBar.e, c99, bh0, android.view.View, float, float, p99, int, int):void");
    }

    public static int e() {
        return (int) ((pm.M(40.0f) * 2.0f) / pm.p);
    }

    public static void f() {
        l99 l99Var = B;
        if (l99Var != null) {
            l99Var.s = true;
            l99Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        l99 l99Var2 = C;
        if (l99Var2 != null) {
            View view = l99Var2.v;
            if (view instanceof hc2) {
                ((hc2) view).R.b(l99Var2.p);
            } else if (view instanceof wl1) {
                ((wl1) view).d0.b(l99Var2.p);
            }
        }
    }

    public static void g() {
        l99 l99Var = C;
        if (l99Var != null && !l99Var.s) {
            l99Var.s = true;
            l99Var.y = System.currentTimeMillis();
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
            i99 i99Var = this.i;
            if (z) {
                this.k.removeView(i99Var);
            } else {
                pm.F2(i99Var);
            }
        } catch (Exception unused) {
        }
    }
}
