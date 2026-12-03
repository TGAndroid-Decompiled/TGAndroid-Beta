package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class ca9 {
    public static ca9 B;
    public static ca9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final aa9 b;
    public final aa9 c;
    public final aa9 d;
    public final FrameLayout e;
    public final ca9 f;
    public float g;
    public float h;
    public final z99 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final ga9 p;
    public float q;
    public float r;
    public boolean s;
    public final q99 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public ca9(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.s99 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.ga9 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca9.<init>(android.content.Context, org.telegram.ui.ActionBar.e, s99, android.view.View, android.view.View, float, float, ga9, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        ca9 ca9Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                ca9Var = B;
            } else {
                ca9Var = C;
            }
            if (ca9Var != null) {
                if (z) {
                    ca9Var.c();
                } else {
                    ca9Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.s99 r15, defpackage.hg0 r16, android.view.View r17, float r18, float r19, defpackage.ga9 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca9.d(org.telegram.ui.ActionBar.e, s99, hg0, android.view.View, float, float, ga9, int, int):void");
    }

    public static int e() {
        return (int) ((pl.M(40.0f) * 2.0f) / pl.p);
    }

    public static void f() {
        ca9 ca9Var = B;
        if (ca9Var != null) {
            ca9Var.s = true;
            ca9Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        ca9 ca9Var2 = C;
        if (ca9Var2 != null) {
            View view = ca9Var2.v;
            if (view instanceof md2) {
                ((md2) view).O.b(ca9Var2.p);
            } else if (view instanceof fm1) {
                ((fm1) view).F0.b(ca9Var2.p);
            }
        }
    }

    public static void g() {
        ca9 ca9Var = C;
        if (ca9Var != null && !ca9Var.s) {
            ca9Var.s = true;
            ca9Var.y = System.currentTimeMillis();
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
            z99 z99Var = this.i;
            if (z) {
                this.k.removeView(z99Var);
            } else {
                pl.D2(z99Var);
            }
        } catch (Exception unused) {
        }
    }
}
