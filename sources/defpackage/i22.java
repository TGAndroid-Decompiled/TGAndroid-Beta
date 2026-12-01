package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;
public final class i22 extends View {
    public final int a;
    public final d73 b;
    public final c45 c;
    public final c45 d;
    public int e;
    public int f;

    public i22(Context context, int i, d73 d73Var) {
        super(context);
        this.c = new c45(2);
        this.d = new c45(2);
        this.e = -1;
        this.f = -1;
        this.b = d73Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = imc.a;
        b8d a = bmc.a(this);
        if (a != null) {
            return gl.I0(a, false).b;
        }
        return gl.m;
    }

    public final void a() {
        int width = getWidth();
        int statusBarInset = getStatusBarInset();
        if (width == this.e && statusBarInset == this.f) {
            return;
        }
        this.e = width;
        this.f = statusBarInset;
        c45 c45Var = this.c;
        c45Var.c(gl.M(12.0f) + statusBarInset, 0);
        c45Var.setBounds(0, 0, width, gl.M(52.0f) + statusBarInset);
        c45 c45Var2 = this.d;
        c45Var2.c(statusBarInset / 3, 0);
        c45Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        d73 d73Var = this.b;
        int p1 = zsb.p1(0.5f, zsb.v0(i, d73Var));
        c45 c45Var = this.c;
        c45Var.b(p1);
        c45Var.draw(canvas);
        int p12 = zsb.p1(0.95f, zsb.v0(i, d73Var));
        c45 c45Var2 = this.d;
        c45Var2.b(p12);
        c45Var2.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
