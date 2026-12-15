package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;
public final class a32 extends View {
    public final int a;
    public final s83 b;
    public final g75 c;
    public final g75 d;
    public int e;
    public int f;

    public a32(Context context, int i, s83 s83Var) {
        super(context);
        this.c = new g75(2);
        this.d = new g75(2);
        this.e = -1;
        this.f = -1;
        this.b = s83Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = jrc.a;
        edd a = crc.a(this);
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
        g75 g75Var = this.c;
        g75Var.c(bm.M(12.0f) + statusBarInset, 0);
        g75Var.setBounds(0, 0, width, bm.M(52.0f) + statusBarInset);
        g75 g75Var2 = this.d;
        g75Var2.c(statusBarInset / 3, 0);
        g75Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        s83 s83Var = this.b;
        int p1 = vxb.p1(0.5f, vxb.u0(i, s83Var));
        g75 g75Var = this.c;
        g75Var.b(p1);
        g75Var.draw(canvas);
        int p12 = vxb.p1(0.95f, vxb.u0(i, s83Var));
        g75 g75Var2 = this.d;
        g75Var2.b(p12);
        g75Var2.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
