package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;
public class k96 {
    public final View a;
    public View b;
    public final yvc c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final xm1 i;
    public final hf5 j;
    public int k;
    public int l;

    public k96(View view, boolean z, yvc yvcVar) {
        xm1 xm1Var = new xm1(this, (byte) 7);
        this.i = xm1Var;
        hf5 hf5Var = new hf5(this, (byte) 1);
        this.j = hf5Var;
        this.a = view;
        this.c = yvcVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(hf5Var);
            view.addOnLayoutChangeListener(xm1Var);
        }
        view.addOnAttachStateChangeListener(new j96(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l >= cm.M(20.0f) + cm.n) {
                this.e = false;
            } else {
                return;
            }
        }
        yvc yvcVar = this.c;
        if (yvcVar != null) {
            yvcVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        if (this.l <= cm.M(20.0f) + cm.n && !this.e) {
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
                WeakHashMap weakHashMap = c2d.a;
                cod a = v1d.a(view);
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
                height = Math.max(0, height - cm.n);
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
