package defpackage;

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public abstract class qe9 {
    public int a = -1;
    public RecyclerView b;
    public fe9 c;
    public boolean d;
    public boolean e;
    public View f;
    public final pe9 g;
    public boolean h;

    public qe9() {
        ?? obj = new Object();
        obj.d = -1;
        obj.f = false;
        obj.g = 0;
        obj.a = 0;
        obj.b = 0;
        obj.c = Integer.MIN_VALUE;
        obj.e = null;
        this.g = obj;
    }

    public static void b(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        pointF.x /= sqrt;
        pointF.y /= sqrt;
    }

    public PointF a(int i) {
        fe9 fe9Var = this.c;
        if (fe9Var instanceof g96) {
            return ((g96) fe9Var).D0(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + g96.class.getCanonicalName());
        return null;
    }

    public final void c(int i, int i2) {
        PointF a;
        RecyclerView recyclerView = this.b;
        if (this.a == -1 || recyclerView == null) {
            h();
        }
        if (this.d && this.f == null && this.c != null && (a = a(this.a)) != null) {
            float f = a.x;
            if (f != 0.0f || a.y != 0.0f) {
                recyclerView.y0((int) Math.signum(f), (int) Math.signum(a.y), null);
            }
        }
        boolean z = false;
        this.d = false;
        View view = this.f;
        pe9 pe9Var = this.g;
        if (view != null) {
            this.b.getClass();
            if (RecyclerView.T(view) == this.a) {
                View view2 = this.f;
                re9 re9Var = recyclerView.v0;
                g(view2, pe9Var);
                pe9Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            re9 re9Var2 = recyclerView.v0;
            d(i, i2, pe9Var);
            if (pe9Var.d >= 0) {
                z = true;
            }
            pe9Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.s0.a();
            }
        }
    }

    public abstract void d(int i, int i2, pe9 pe9Var);

    public abstract void f();

    public abstract void g(View view, pe9 pe9Var);

    public final void h() {
        if (!this.e) {
            return;
        }
        this.e = false;
        f();
        this.b.v0.a = -1;
        this.f = null;
        this.a = -1;
        this.d = false;
        fe9 fe9Var = this.c;
        if (fe9Var.e == this) {
            fe9Var.e = null;
        }
        this.c = null;
        this.b = null;
    }

    public void e() {
    }
}
