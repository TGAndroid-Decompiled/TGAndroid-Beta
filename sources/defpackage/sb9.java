package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class sb9 {
    public static sb9 B;
    public static sb9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final qb9 b;
    public final qb9 c;
    public final qb9 d;
    public final FrameLayout e;
    public final sb9 f;
    public float g;
    public float h;
    public final pb9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final wb9 p;
    public float q;
    public float r;
    public boolean s;
    public final gb9 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public sb9(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.ib9 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.wb9 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb9.<init>(android.content.Context, org.telegram.ui.ActionBar.e, ib9, android.view.View, android.view.View, float, float, wb9, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        sb9 sb9Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                sb9Var = B;
            } else {
                sb9Var = C;
            }
            if (sb9Var != null) {
                if (z) {
                    sb9Var.c();
                } else {
                    sb9Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.ib9 r15, defpackage.mg0 r16, android.view.View r17, float r18, float r19, defpackage.wb9 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb9.d(org.telegram.ui.ActionBar.e, ib9, mg0, android.view.View, float, float, wb9, int, int):void");
    }

    public static int e() {
        return (int) ((ul.M(40.0f) * 2.0f) / ul.p);
    }

    public static void f() {
        sb9 sb9Var = B;
        if (sb9Var != null) {
            sb9Var.s = true;
            sb9Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        sb9 sb9Var2 = C;
        if (sb9Var2 != null) {
            View view = sb9Var2.v;
            if (view instanceof qd2) {
                ((qd2) view).N.b(sb9Var2.p);
            } else if (view instanceof km1) {
                ((km1) view).E0.b(sb9Var2.p);
            }
        }
    }

    public static void g() {
        sb9 sb9Var = C;
        if (sb9Var != null && !sb9Var.s) {
            sb9Var.s = true;
            sb9Var.y = System.currentTimeMillis();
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
            pb9 pb9Var = this.i;
            if (z) {
                this.k.removeView(pb9Var);
            } else {
                ul.D2(pb9Var);
            }
        } catch (Exception unused) {
        }
    }
}
