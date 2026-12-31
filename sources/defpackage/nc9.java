package defpackage;

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public abstract class nc9 {
    public int a = -1;
    public RecyclerView b;
    public cc9 c;
    public boolean d;
    public boolean e;
    public View f;
    public final mc9 g;
    public boolean h;

    public nc9() {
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
        cc9 cc9Var = this.c;
        if (cc9Var instanceof l86) {
            return ((l86) cc9Var).D0(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + l86.class.getCanonicalName());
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
                recyclerView.A0((int) Math.signum(f), (int) Math.signum(a.y), null);
            }
        }
        boolean z = false;
        this.d = false;
        View view = this.f;
        mc9 mc9Var = this.g;
        if (view != null) {
            this.b.getClass();
            if (RecyclerView.V(view) == this.a) {
                View view2 = this.f;
                oc9 oc9Var = recyclerView.y0;
                g(view2, mc9Var);
                mc9Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            oc9 oc9Var2 = recyclerView.y0;
            d(i, i2, mc9Var);
            if (mc9Var.d >= 0) {
                z = true;
            }
            mc9Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.v0.a();
            }
        }
    }

    public abstract void d(int i, int i2, mc9 mc9Var);

    public abstract void f();

    public abstract void g(View view, mc9 mc9Var);

    public final void h() {
        if (!this.e) {
            return;
        }
        this.e = false;
        f();
        this.b.y0.a = -1;
        this.f = null;
        this.a = -1;
        this.d = false;
        cc9 cc9Var = this.c;
        if (cc9Var.e == this) {
            cc9Var.e = null;
        }
        this.c = null;
        this.b = null;
    }

    public void e() {
    }
}
