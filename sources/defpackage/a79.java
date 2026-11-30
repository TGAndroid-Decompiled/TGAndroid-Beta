package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class a79 {
    public static a79 B;
    public static a79 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final y69 b;
    public final y69 c;
    public final y69 d;
    public final FrameLayout e;
    public final a79 f;
    public float g;
    public float h;
    public final x69 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final e79 p;
    public float q;
    public float r;
    public boolean s;
    public final o69 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public a79(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.q69 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.e79 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a79.<init>(android.content.Context, org.telegram.ui.ActionBar.e, q69, android.view.View, android.view.View, float, float, e79, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        a79 a79Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                a79Var = B;
            } else {
                a79Var = C;
            }
            if (a79Var != null) {
                if (z) {
                    a79Var.c();
                } else {
                    a79Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.q69 r15, defpackage.jf0 r16, android.view.View r17, float r18, float r19, defpackage.e79 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a79.d(org.telegram.ui.ActionBar.e, q69, jf0, android.view.View, float, float, e79, int, int):void");
    }

    public static int e() {
        return (int) ((gl.M(40.0f) * 2.0f) / gl.p);
    }

    public static void f() {
        a79 a79Var = B;
        if (a79Var != null) {
            a79Var.s = true;
            a79Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        a79 a79Var2 = C;
        if (a79Var2 != null) {
            View view = a79Var2.v;
            if (view instanceof ec2) {
                ((ec2) view).O.b(a79Var2.p);
            } else if (view instanceof fl1) {
                ((fl1) view).F0.b(a79Var2.p);
            }
        }
    }

    public static void g() {
        a79 a79Var = C;
        if (a79Var != null && !a79Var.s) {
            a79Var.s = true;
            a79Var.y = System.currentTimeMillis();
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
            x69 x69Var = this.i;
            if (z) {
                this.k.removeView(x69Var);
            } else {
                gl.C2(x69Var);
            }
        } catch (Exception unused) {
        }
    }
}
