package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;
public class n46 {
    public final View a;
    public View b;
    public final d8f c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final em1 i;
    public final dc5 j;
    public int k;
    public int l;

    public n46(View view, boolean z, d8f d8fVar) {
        em1 em1Var = new em1(this, (byte) 7);
        this.i = em1Var;
        dc5 dc5Var = new dc5(this, (byte) 1);
        this.j = dc5Var;
        this.a = view;
        this.c = d8fVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(dc5Var);
            view.addOnLayoutChangeListener(em1Var);
        }
        view.addOnAttachStateChangeListener(new m46(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l >= nm.M(20.0f) + nm.n) {
                this.e = false;
            } else {
                return;
            }
        }
        d8f d8fVar = this.c;
        if (d8fVar != null) {
            d8fVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        if (this.l <= nm.M(20.0f) + nm.n && !this.e) {
            return false;
        }
        return true;
    }

    public final void d() {
        int height;
        if (!this.d) {
            boolean z = this.f;
            boolean z2 = false;
            View view = this.a;
            if (z) {
                View view2 = this.b;
                if (view2 != null) {
                    view = view2;
                }
                WeakHashMap weakHashMap = fef.a;
                g0g a = ydf.a(view);
                if (a != null) {
                    height = a.a.f(8).d;
                } else {
                    height = 0;
                }
                this.l = height;
            } else {
                Rect rect = this.h;
                view.getWindowVisibleDisplayFrame(rect);
                View view3 = this.b;
                if (view3 != null) {
                    view = view3;
                }
                height = view.getHeight() - rect.bottom;
                this.l = height;
            }
            if (this.g) {
                height = Math.max(0, height - nm.n);
                this.l = height;
            }
            if (this.k != height) {
                z2 = true;
            }
            this.k = height;
            if (z2) {
                a();
            }
        }
    }
}
