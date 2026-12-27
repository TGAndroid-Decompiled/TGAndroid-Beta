package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;
public class ka6 {
    public final View a;
    public View b;
    public final qhe c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final pn1 i;
    public final ig5 j;
    public int k;
    public int l;

    public ka6(View view, boolean z, qhe qheVar) {
        pn1 pn1Var = new pn1(this, (byte) 7);
        this.i = pn1Var;
        ig5 ig5Var = new ig5(this, (byte) 1);
        this.j = ig5Var;
        this.a = view;
        this.c = qheVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(ig5Var);
            view.addOnLayoutChangeListener(pn1Var);
        }
        view.addOnAttachStateChangeListener(new ja6(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l >= an.M(20.0f) + an.n) {
                this.e = false;
            } else {
                return;
            }
        }
        qhe qheVar = this.c;
        if (qheVar != null) {
            qheVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        if (this.l <= an.M(20.0f) + an.n && !this.e) {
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
                WeakHashMap weakHashMap = sne.a;
                w9f a = lne.a(view);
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
                height = Math.max(0, height - an.n);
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
