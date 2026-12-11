package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;
public class f36 {
    public final View a;
    public View b;
    public final xkc c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final yl1 i;
    public final w95 j;
    public int k;
    public int l;

    public f36(View view, boolean z, xkc xkcVar) {
        yl1 yl1Var = new yl1(this, (byte) 7);
        this.i = yl1Var;
        w95 w95Var = new w95(this, (byte) 1);
        this.j = w95Var;
        this.a = view;
        this.c = xkcVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(w95Var);
            view.addOnLayoutChangeListener(yl1Var);
        }
        view.addOnAttachStateChangeListener(new e36(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l >= am.M(20.0f) + am.n) {
                this.e = false;
            } else {
                return;
            }
        }
        xkc xkcVar = this.c;
        if (xkcVar != null) {
            xkcVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        if (this.l <= am.M(20.0f) + am.n && !this.e) {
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
                WeakHashMap weakHashMap = qpc.a;
                kbd a = jpc.a(view);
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
                height = Math.max(0, height - am.n);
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
