package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;
public final class e32 extends View {
    public final int a;
    public final g83 b;
    public final q65 c;
    public final q65 d;
    public int e;
    public int f;

    public e32(Context context, int i, g83 g83Var) {
        super(context);
        this.c = new q65(2);
        this.d = new q65(2);
        this.e = -1;
        this.f = -1;
        this.b = g83Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = aqc.a;
        sbd a = tpc.a(this);
        if (a != null) {
            return bm.I0(a, false).b;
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
        q65 q65Var = this.c;
        q65Var.c(bm.M(12.0f) + statusBarInset, 0);
        q65Var.setBounds(0, 0, width, bm.M(52.0f) + statusBarInset);
        q65 q65Var2 = this.d;
        q65Var2.c(statusBarInset / 3, 0);
        q65Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        g83 g83Var = this.b;
        int r1 = nwb.r1(0.5f, nwb.w0(i, g83Var));
        q65 q65Var = this.c;
        q65Var.b(r1);
        q65Var.draw(canvas);
        int r12 = nwb.r1(0.95f, nwb.w0(i, g83Var));
        q65 q65Var2 = this.d;
        q65Var2.b(r12);
        q65Var2.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
