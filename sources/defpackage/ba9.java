package defpackage;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class ba9 {
    public static ba9 B;
    public static ba9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final z99 b;
    public final z99 c;
    public final z99 d;
    public final FrameLayout e;
    public final ba9 f;
    public float g;
    public float h;
    public final y99 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final fa9 p;
    public float q;
    public float r;
    public boolean s;
    public final p99 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    public ba9(android.content.Context r34, org.telegram.ui.ActionBar.e r35, defpackage.r99 r36, android.view.View r37, android.view.View r38, float r39, float r40, defpackage.fa9 r41, int r42, int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba9.<init>(android.content.Context, org.telegram.ui.ActionBar.e, r99, android.view.View, android.view.View, float, float, fa9, int, int, boolean):void");
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        ba9 ba9Var;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                ba9Var = B;
            } else {
                ba9Var = C;
            }
            if (ba9Var != null) {
                if (z) {
                    ba9Var.c();
                } else {
                    ba9Var.l = true;
                }
            }
        }
        C = null;
        B = null;
    }

    public static void d(org.telegram.ui.ActionBar.e r14, defpackage.r99 r15, defpackage.gg0 r16, android.view.View r17, float r18, float r19, defpackage.fa9 r20, int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba9.d(org.telegram.ui.ActionBar.e, r99, gg0, android.view.View, float, float, fa9, int, int):void");
    }

    public static int e() {
        return (int) ((ol.M(40.0f) * 2.0f) / ol.p);
    }

    public static void f() {
        ba9 ba9Var = B;
        if (ba9Var != null) {
            ba9Var.s = true;
            ba9Var.y = System.currentTimeMillis();
            if (B.a == 0 && System.currentTimeMillis() - E > 200) {
                E = System.currentTimeMillis();
                B.v.performHapticFeedback(3);
                return;
            }
            return;
        }
        g();
        ba9 ba9Var2 = C;
        if (ba9Var2 != null) {
            View view = ba9Var2.v;
            if (view instanceof ld2) {
                ((ld2) view).O.b(ba9Var2.p);
            } else if (view instanceof em1) {
                ((em1) view).F0.b(ba9Var2.p);
            }
        }
    }

    public static void g() {
        ba9 ba9Var = C;
        if (ba9Var != null && !ba9Var.s) {
            ba9Var.s = true;
            ba9Var.y = System.currentTimeMillis();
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
            y99 y99Var = this.i;
            if (z) {
                this.k.removeView(y99Var);
            } else {
                ol.C2(y99Var);
            }
        } catch (Exception unused) {
        }
    }
}
