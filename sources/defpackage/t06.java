package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;
public class t06 {
    public final View a;
    public View b;
    public final shc c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final dl1 i;
    public final j75 j;
    public int k;
    public int l;

    public t06(View view, boolean z, shc shcVar) {
        dl1 dl1Var = new dl1(this, (byte) 5);
        this.i = dl1Var;
        j75 j75Var = new j75(this, (byte) 1);
        this.j = j75Var;
        this.a = view;
        this.c = shcVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(j75Var);
            view.addOnLayoutChangeListener(dl1Var);
        }
        view.addOnAttachStateChangeListener(new s06(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l >= gl.M(20.0f) + gl.n) {
                this.e = false;
            } else {
                return;
            }
        }
        shc shcVar = this.c;
        if (shcVar != null) {
            shcVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        if (this.l <= gl.M(20.0f) + gl.n && !this.e) {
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
                WeakHashMap weakHashMap = lmc.a;
                e8d a = emc.a(view);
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
                height = Math.max(0, height - gl.n);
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
