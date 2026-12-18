package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
public class g5b extends vg6 {
    public final i83 r;
    public int s;
    public float t;

    public g5b(Context context) {
        super(context);
        this.r = i83.f;
        this.t = 1.0f;
    }

    @Override
    public final void g(View view, xn9 xn9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            xn9Var.b(-j, -k, m, this.r);
        }
        cm.g3(new f5b(this, (byte) 0), Math.max(0, m));
    }

    @Override
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), 150) * this.t);
    }

    @Override
    public final void q(xn9 xn9Var) {
        PointF a = a(this.a);
        if (a != null && (a.x != 0.0f || a.y != 0.0f)) {
            yn9.b(a);
            this.k = a;
            this.o = (int) (a.x * 10000.0f);
            this.p = (int) (a.y * 10000.0f);
            xn9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
            return;
        }
        xn9Var.d = this.a;
        h();
    }
}
