package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class oc9 {
    public static oc9 B;
    public static oc9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final mc9 b;
    public final mc9 c;
    public final mc9 d;
    public final FrameLayout e;
    public final oc9 f;
    public float g;
    public float h;
    public final lc9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final sc9 p;
    public float q;
    public float r;
    public boolean s;
    public final cc9 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public oc9(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.ec9 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.sc9 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc9.<init>(android.content.Context, org.telegram.ui.ActionBar.e, ec9, android.view.View, android.view.View, float, float, sc9, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        oc9 oc9Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                oc9Var = B;
            } else {
                oc9Var = C;
            }
            if (oc9Var != null) {
                if (z) {
                    oc9Var.c();
                } else {
                    oc9Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.ec9 r15, defpackage.rg0 r16, android.view.View r17, float r18, float r19, defpackage.sc9 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc9.d(org.telegram.ui.ActionBar.e, ec9, rg0, android.view.View, float, float, sc9, int, int):void");
    }

    public static int e() {
        return (int) ((am.M(40.0f) * 2.0f) / am.p);
    }

    public static void f() {
        oc9 oc9Var = B;
        if (oc9Var != null) {
            oc9Var.s = true;
            oc9Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        oc9 oc9Var2 = C;
        if (oc9Var2 != null) {
            View view = oc9Var2.v;
            if (view instanceof td2) {
                ((td2) view).N.b(oc9Var2.p);
            } else if (view instanceof mm1) {
                ((mm1) view).E0.b(oc9Var2.p);
            }
        }
    }

    public static void g() {
        oc9 oc9Var = C;
        if (oc9Var != null && !oc9Var.s) {
            oc9Var.s = true;
            oc9Var.y = System.currentTimeMillis();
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
            lc9 lc9Var = this.i;
            if (z) {
                this.k.removeView(lc9Var);
            } else {
                am.E2(lc9Var);
            }
        } catch (Exception unused) {
        }
    }
}
