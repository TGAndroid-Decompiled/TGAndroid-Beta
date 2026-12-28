package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class ed9 {
    public static ed9 B;
    public static ed9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final cd9 b;
    public final cd9 c;
    public final cd9 d;
    public final FrameLayout e;
    public final ed9 f;
    public float g;
    public float h;
    public final bd9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final id9 p;
    public float q;
    public float r;
    public boolean s;
    public final tc9 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public ed9(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.vc9 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.id9 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed9.<init>(android.content.Context, org.telegram.ui.ActionBar.e, vc9, android.view.View, android.view.View, float, float, id9, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        ed9 ed9Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                ed9Var = B;
            } else {
                ed9Var = C;
            }
            if (ed9Var != null) {
                if (z) {
                    ed9Var.c();
                } else {
                    ed9Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.vc9 r15, defpackage.hh0 r16, android.view.View r17, float r18, float r19, defpackage.id9 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed9.d(org.telegram.ui.ActionBar.e, vc9, hh0, android.view.View, float, float, id9, int, int):void");
    }

    public static int e() {
        return (int) ((nm.M(40.0f) * 2.0f) / nm.p);
    }

    public static void f() {
        ed9 ed9Var = B;
        if (ed9Var != null) {
            ed9Var.s = true;
            ed9Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        ed9 ed9Var2 = C;
        if (ed9Var2 != null) {
            View view = ed9Var2.v;
            if (view instanceof od2) {
                ((od2) view).R.b(ed9Var2.p);
            } else if (view instanceof om1) {
                ((om1) view).d0.b(ed9Var2.p);
            }
        }
    }

    public static void g() {
        ed9 ed9Var = C;
        if (ed9Var != null && !ed9Var.s) {
            ed9Var.s = true;
            ed9Var.y = System.currentTimeMillis();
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
            bd9 bd9Var = this.i;
            if (z) {
                this.k.removeView(bd9Var);
            } else {
                nm.F2(bd9Var);
            }
        } catch (Exception unused) {
        }
    }
}
