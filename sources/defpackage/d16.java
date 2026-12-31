package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;
public class d16 {
    public final View a;
    public View b;
    public final yjf c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final ml1 i;
    public final l95 j;
    public int k;
    public int l;

    public d16(View view, boolean z, yjf yjfVar) {
        ml1 ml1Var = new ml1(this, (byte) 7);
        this.i = ml1Var;
        l95 l95Var = new l95(this, (byte) 1);
        this.j = l95Var;
        this.a = view;
        this.c = yjfVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(l95Var);
            view.addOnLayoutChangeListener(ml1Var);
        }
        view.addOnAttachStateChangeListener(new c16(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l >= pm.M(20.0f) + pm.n) {
                this.e = false;
            } else {
                return;
            }
        }
        yjf yjfVar = this.c;
        if (yjfVar != null) {
            yjfVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        if (this.l <= pm.M(20.0f) + pm.n && !this.e) {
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
                WeakHashMap weakHashMap = fqf.a;
                qbg a = ypf.a(view);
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
                height = Math.max(0, height - pm.n);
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
