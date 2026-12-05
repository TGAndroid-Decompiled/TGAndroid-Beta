package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class jb9 {
    public static jb9 B;
    public static jb9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final hb9 b;
    public final hb9 c;
    public final hb9 d;
    public final FrameLayout e;
    public final jb9 f;
    public float g;
    public float h;
    public final gb9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final nb9 p;
    public float q;
    public float r;
    public boolean s;
    public final xa9 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public jb9(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.za9 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.nb9 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb9.<init>(android.content.Context, org.telegram.ui.ActionBar.e, za9, android.view.View, android.view.View, float, float, nb9, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        jb9 jb9Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                jb9Var = B;
            } else {
                jb9Var = C;
            }
            if (jb9Var != null) {
                if (z) {
                    jb9Var.c();
                } else {
                    jb9Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.za9 r15, defpackage.hg0 r16, android.view.View r17, float r18, float r19, defpackage.nb9 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb9.d(org.telegram.ui.ActionBar.e, za9, hg0, android.view.View, float, float, nb9, int, int):void");
    }

    public static int e() {
        return (int) ((pl.M(40.0f) * 2.0f) / pl.p);
    }

    public static void f() {
        jb9 jb9Var = B;
        if (jb9Var != null) {
            jb9Var.s = true;
            jb9Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        jb9 jb9Var2 = C;
        if (jb9Var2 != null) {
            View view = jb9Var2.v;
            if (view instanceof ld2) {
                ((ld2) view).O.b(jb9Var2.p);
            } else if (view instanceof em1) {
                ((em1) view).F0.b(jb9Var2.p);
            }
        }
    }

    public static void g() {
        jb9 jb9Var = C;
        if (jb9Var != null && !jb9Var.s) {
            jb9Var.s = true;
            jb9Var.y = System.currentTimeMillis();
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
            gb9 gb9Var = this.i;
            if (z) {
                this.k.removeView(gb9Var);
            } else {
                pl.D2(gb9Var);
            }
        } catch (Exception unused) {
        }
    }
}
