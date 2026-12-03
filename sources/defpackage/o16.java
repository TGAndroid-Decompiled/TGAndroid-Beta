package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;
public class o16 {
    public final View a;
    public View b;
    public final qic c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final rl1 i;
    public final e85 j;
    public int k;
    public int l;

    public o16(View view, boolean z, qic qicVar) {
        rl1 rl1Var = new rl1(this, (byte) 6);
        this.i = rl1Var;
        e85 e85Var = new e85(this, (byte) 1);
        this.j = e85Var;
        this.a = view;
        this.c = qicVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(e85Var);
            view.addOnLayoutChangeListener(rl1Var);
        }
        view.addOnAttachStateChangeListener(new n16(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l >= pl.M(20.0f) + pl.n) {
                this.e = false;
            } else {
                return;
            }
        }
        qic qicVar = this.c;
        if (qicVar != null) {
            qicVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        if (this.l <= pl.M(20.0f) + pl.n && !this.e) {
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
                WeakHashMap weakHashMap = knc.a;
                d9d a = dnc.a(view);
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
                height = Math.max(0, height - pl.n);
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
