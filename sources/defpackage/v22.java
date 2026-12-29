package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;
public final class v22 extends View {
    public final int a;
    public final y73 b;
    public final a95 c;
    public final a95 d;
    public int e;
    public int f;

    public v22(Context context, int i, y73 y73Var) {
        super(context);
        this.c = new a95(2);
        this.d = new a95(2);
        this.e = -1;
        this.f = -1;
        this.b = y73Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = cif.a;
        b4g a = vhf.a(this);
        if (a != null) {
            return nm.J0(a, false).b;
        }
        return nm.m;
    }

    public final void a() {
        int width = getWidth();
        int statusBarInset = getStatusBarInset();
        if (width == this.e && statusBarInset == this.f) {
            return;
        }
        this.e = width;
        this.f = statusBarInset;
        a95 a95Var = this.c;
        a95Var.c(nm.M(12.0f) + statusBarInset, 0);
        a95Var.setBounds(0, 0, width, nm.M(52.0f) + statusBarInset);
        a95 a95Var2 = this.d;
        a95Var2.c(statusBarInset / 3, 0);
        a95Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        y73 y73Var = this.b;
        int q1 = yle.q1(0.5f, yle.u0(i, y73Var));
        a95 a95Var = this.c;
        a95Var.b(q1);
        a95Var.draw(canvas);
        int q12 = yle.q1(0.95f, yle.u0(i, y73Var));
        a95 a95Var2 = this.d;
        a95Var2.b(q12);
        a95Var2.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
