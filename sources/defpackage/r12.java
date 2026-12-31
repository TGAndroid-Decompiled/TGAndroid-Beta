package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;
public final class r12 extends View {
    public final int a;
    public final j63 b;
    public final f65 c;
    public final f65 d;
    public int e;
    public int f;

    public r12(Context context, int i, j63 j63Var) {
        super(context);
        this.c = new f65(2);
        this.d = new f65(2);
        this.e = -1;
        this.f = -1;
        this.b = j63Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = fqf.a;
        qbg a = ypf.a(this);
        if (a != null) {
            return pm.J0(a, false).b;
        }
        return pm.m;
    }

    public final void a() {
        int width = getWidth();
        int statusBarInset = getStatusBarInset();
        if (width == this.e && statusBarInset == this.f) {
            return;
        }
        this.e = width;
        this.f = statusBarInset;
        f65 f65Var = this.c;
        f65Var.c(pm.M(12.0f) + statusBarInset, 0);
        f65Var.setBounds(0, 0, width, pm.M(52.0f) + statusBarInset);
        f65 f65Var2 = this.d;
        f65Var2.c(statusBarInset / 3, 0);
        f65Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        j63 j63Var = this.b;
        int q1 = ave.q1(0.5f, ave.u0(i, j63Var));
        f65 f65Var = this.c;
        f65Var.b(q1);
        f65Var.draw(canvas);
        int q12 = ave.q1(0.95f, ave.u0(i, j63Var));
        f65 f65Var2 = this.d;
        f65Var2.b(q12);
        f65Var2.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
