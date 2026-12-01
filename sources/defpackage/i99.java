package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class i99 {
    public static i99 B;
    public static i99 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final g99 b;
    public final g99 c;
    public final g99 d;
    public final FrameLayout e;
    public final i99 f;
    public float g;
    public float h;
    public final f99 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final m99 p;
    public float q;
    public float r;
    public boolean s;
    public final w89 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public i99(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.y89 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.m99 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i99.<init>(android.content.Context, org.telegram.ui.ActionBar.e, y89, android.view.View, android.view.View, float, float, m99, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        i99 i99Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                i99Var = B;
            } else {
                i99Var = C;
            }
            if (i99Var != null) {
                if (z) {
                    i99Var.c();
                } else {
                    i99Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.y89 r15, defpackage.tf0 r16, android.view.View r17, float r18, float r19, defpackage.m99 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i99.d(org.telegram.ui.ActionBar.e, y89, tf0, android.view.View, float, float, m99, int, int):void");
    }

    public static int e() {
        return (int) ((gl.M(40.0f) * 2.0f) / gl.p);
    }

    public static void f() {
        i99 i99Var = B;
        if (i99Var != null) {
            i99Var.s = true;
            i99Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        i99 i99Var2 = C;
        if (i99Var2 != null) {
            View view = i99Var2.v;
            if (view instanceof yc2) {
                ((yc2) view).O.b(i99Var2.p);
            } else if (view instanceof rl1) {
                ((rl1) view).F0.b(i99Var2.p);
            }
        }
    }

    public static void g() {
        i99 i99Var = C;
        if (i99Var != null && !i99Var.s) {
            i99Var.s = true;
            i99Var.y = System.currentTimeMillis();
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
            f99 f99Var = this.i;
            if (z) {
                this.k.removeView(f99Var);
            } else {
                gl.C2(f99Var);
            }
        } catch (Exception unused) {
        }
    }
}
