package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;
public final class c42 extends View {
    public final int a;
    public final y93 b;
    public final zb5 c;
    public final zb5 d;
    public int e;
    public int f;

    public c42(Context context, int i, y93 y93Var) {
        super(context);
        this.c = new zb5(2);
        this.d = new zb5(2);
        this.e = -1;
        this.f = -1;
        this.b = y93Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = c2d.a;
        cod a = v1d.a(this);
        if (a != null) {
            return cm.I0(a, false).b;
        }
        return cm.m;
    }

    public final void a() {
        int width = getWidth();
        int statusBarInset = getStatusBarInset();
        if (width == this.e && statusBarInset == this.f) {
            return;
        }
        this.e = width;
        this.f = statusBarInset;
        zb5 zb5Var = this.c;
        zb5Var.c(cm.M(12.0f) + statusBarInset, 0);
        zb5Var.setBounds(0, 0, width, cm.M(52.0f) + statusBarInset);
        zb5 zb5Var2 = this.d;
        zb5Var2.c(statusBarInset / 3, 0);
        zb5Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        y93 y93Var = this.b;
        int p1 = j6c.p1(0.5f, j6c.u0(i, y93Var));
        zb5 zb5Var = this.c;
        zb5Var.b(p1);
        zb5Var.draw(canvas);
        int p12 = j6c.p1(0.95f, j6c.u0(i, y93Var));
        zb5 zb5Var2 = this.d;
        zb5Var2.b(p12);
        zb5Var2.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
