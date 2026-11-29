package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class h79 {
    public static h79 B;
    public static h79 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final f79 b;
    public final f79 c;
    public final f79 d;
    public final FrameLayout e;
    public final h79 f;
    public float g;
    public float h;
    public final e79 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final l79 p;
    public float q;
    public float r;
    public boolean s;
    public final v69 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public h79(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.x69 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.l79 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h79.<init>(android.content.Context, org.telegram.ui.ActionBar.e, x69, android.view.View, android.view.View, float, float, l79, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        h79 h79Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                h79Var = B;
            } else {
                h79Var = C;
            }
            if (h79Var != null) {
                if (z) {
                    h79Var.c();
                } else {
                    h79Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.x69 r15, defpackage.jg0 r16, android.view.View r17, float r18, float r19, defpackage.l79 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h79.d(org.telegram.ui.ActionBar.e, x69, jg0, android.view.View, float, float, l79, int, int):void");
    }

    public static int e() {
        return (int) ((hm.L(40.0f) * 2.0f) / hm.p);
    }

    public static void f() {
        h79 h79Var = B;
        if (h79Var != null) {
            h79Var.s = true;
            h79Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        h79 h79Var2 = C;
        if (h79Var2 != null) {
            View view = h79Var2.v;
            if (view instanceof bd2) {
                ((bd2) view).O.b(h79Var2.p);
            } else if (view instanceof dm1) {
                ((dm1) view).F0.b(h79Var2.p);
            }
        }
    }

    public static void g() {
        h79 h79Var = C;
        if (h79Var != null && !h79Var.s) {
            h79Var.s = true;
            h79Var.y = System.currentTimeMillis();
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
            e79 e79Var = this.i;
            if (z) {
                this.k.removeView(e79Var);
            } else {
                hm.B2(e79Var);
            }
        } catch (Exception unused) {
        }
    }
}
