package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;
public class pa6 {
    public final View a;
    public View b;
    public final cxc c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final tn1 i;
    public final mg5 j;
    public int k;
    public int l;

    public pa6(View view, boolean z, cxc cxcVar) {
        tn1 tn1Var = new tn1(this, (byte) 7);
        this.i = tn1Var;
        mg5 mg5Var = new mg5(this, (byte) 1);
        this.j = mg5Var;
        this.a = view;
        this.c = cxcVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(mg5Var);
            view.addOnLayoutChangeListener(tn1Var);
        }
        view.addOnAttachStateChangeListener(new oa6(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l >= cn.M(20.0f) + cn.n) {
                this.e = false;
            } else {
                return;
            }
        }
        cxc cxcVar = this.c;
        if (cxcVar != null) {
            cxcVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        if (this.l <= cn.M(20.0f) + cn.n && !this.e) {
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
                WeakHashMap weakHashMap = b3d.a;
                ipd a = u2d.a(view);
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
                height = Math.max(0, height - cn.n);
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
