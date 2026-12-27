package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class fm9 {
    public static fm9 B;
    public static fm9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final dm9 b;
    public final dm9 c;
    public final dm9 d;
    public final FrameLayout e;
    public final fm9 f;
    public float g;
    public float h;
    public final cm9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final jm9 p;
    public float q;
    public float r;
    public boolean s;
    public final tl9 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public fm9(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.vl9 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.jm9 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fm9.<init>(android.content.Context, org.telegram.ui.ActionBar.e, vl9, android.view.View, android.view.View, float, float, jm9, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        fm9 fm9Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                fm9Var = B;
            } else {
                fm9Var = C;
            }
            if (fm9Var != null) {
                if (z) {
                    fm9Var.c();
                } else {
                    fm9Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.vl9 r15, defpackage.ai0 r16, android.view.View r17, float r18, float r19, defpackage.jm9 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fm9.d(org.telegram.ui.ActionBar.e, vl9, ai0, android.view.View, float, float, jm9, int, int):void");
    }

    public static int e() {
        return (int) ((an.M(40.0f) * 2.0f) / an.p);
    }

    public static void f() {
        fm9 fm9Var = B;
        if (fm9Var != null) {
            fm9Var.s = true;
            fm9Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        fm9 fm9Var2 = C;
        if (fm9Var2 != null) {
            View view = fm9Var2.v;
            if (view instanceof wf2) {
                ((wf2) view).R.b(fm9Var2.p);
            } else if (view instanceof zn1) {
                ((zn1) view).d0.b(fm9Var2.p);
            }
        }
    }

    public static void g() {
        fm9 fm9Var = C;
        if (fm9Var != null && !fm9Var.s) {
            fm9Var.s = true;
            fm9Var.y = System.currentTimeMillis();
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
            cm9 cm9Var = this.i;
            if (z) {
                this.k.removeView(cm9Var);
            } else {
                an.F2(cm9Var);
            }
        } catch (Exception unused) {
        }
    }
}
