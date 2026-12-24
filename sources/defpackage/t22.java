package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;
public final class t22 extends View {
    public final int a;
    public final n83 b;
    public final t75 c;
    public final t75 d;
    public int e;
    public int f;

    public t22(Context context, int i, n83 n83Var) {
        super(context);
        this.c = new t75(2);
        this.d = new t75(2);
        this.e = -1;
        this.f = -1;
        this.b = n83Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = cvc.a;
        bhd a = vuc.a(this);
        if (a != null) {
            return bm.J0(a, false).b;
        }
        return bm.m;
    }

    public final void a() {
        int width = getWidth();
        int statusBarInset = getStatusBarInset();
        if (width == this.e && statusBarInset == this.f) {
            return;
        }
        this.e = width;
        this.f = statusBarInset;
        t75 t75Var = this.c;
        t75Var.c(bm.M(12.0f) + statusBarInset, 0);
        t75Var.setBounds(0, 0, width, bm.M(52.0f) + statusBarInset);
        t75 t75Var2 = this.d;
        t75Var2.c(statusBarInset / 3, 0);
        t75Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        n83 n83Var = this.b;
        int p1 = p0c.p1(0.5f, p0c.u0(i, n83Var));
        t75 t75Var = this.c;
        t75Var.b(p1);
        t75Var.draw(canvas);
        int p12 = p0c.p1(0.95f, p0c.u0(i, n83Var));
        t75 t75Var2 = this.d;
        t75Var2.b(p12);
        t75Var2.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
