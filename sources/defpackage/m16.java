package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;
public class m16 {
    public final View a;
    public View b;
    public final pic c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final ql1 i;
    public final c85 j;
    public int k;
    public int l;

    public m16(View view, boolean z, pic picVar) {
        ql1 ql1Var = new ql1(this, (byte) 5);
        this.i = ql1Var;
        c85 c85Var = new c85(this, (byte) 1);
        this.j = c85Var;
        this.a = view;
        this.c = picVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(c85Var);
            view.addOnLayoutChangeListener(ql1Var);
        }
        view.addOnAttachStateChangeListener(new l16(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l >= ol.M(20.0f) + ol.n) {
                this.e = false;
            } else {
                return;
            }
        }
        pic picVar = this.c;
        if (picVar != null) {
            picVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        if (this.l <= ol.M(20.0f) + ol.n && !this.e) {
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
                WeakHashMap weakHashMap = jnc.a;
                d9d a = cnc.a(view);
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
                height = Math.max(0, height - ol.n);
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
