package defpackage;

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public abstract class dh9 {
    public int a = -1;
    public RecyclerView b;
    public sg9 c;
    public boolean d;
    public boolean e;
    public View f;
    public final ch9 g;
    public boolean h;

    public dh9() {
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
        sg9 sg9Var = this.c;
        if (sg9Var instanceof qb6) {
            return ((qb6) sg9Var).D0(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + qb6.class.getCanonicalName());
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
                recyclerView.z0((int) Math.signum(f), (int) Math.signum(a.y), null);
            }
        }
        boolean z = false;
        this.d = false;
        View view = this.f;
        ch9 ch9Var = this.g;
        if (view != null) {
            this.b.getClass();
            if (RecyclerView.U(view) == this.a) {
                View view2 = this.f;
                eh9 eh9Var = recyclerView.v0;
                g(view2, ch9Var);
                ch9Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            eh9 eh9Var2 = recyclerView.v0;
            d(i, i2, ch9Var);
            if (ch9Var.d >= 0) {
                z = true;
            }
            ch9Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.s0.a();
            }
        }
    }

    public abstract void d(int i, int i2, ch9 ch9Var);

    public abstract void f();

    public abstract void g(View view, ch9 ch9Var);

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
        sg9 sg9Var = this.c;
        if (sg9Var.e == this) {
            sg9Var.e = null;
        }
        this.c = null;
        this.b = null;
    }

    public void e() {
    }
}
