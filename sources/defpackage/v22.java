package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;
public final class v22 extends View {
    public final int a;
    public final w73 b;
    public final w45 c;
    public final w45 d;
    public int e;
    public int f;

    public v22(Context context, int i, w73 w73Var) {
        super(context);
        this.c = new w45(2);
        this.d = new w45(2);
        this.e = -1;
        this.f = -1;
        this.b = w73Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = jnc.a;
        d9d a = cnc.a(this);
        if (a != null) {
            return ol.I0(a, false).b;
        }
        return ol.m;
    }

    public final void a() {
        int width = getWidth();
        int statusBarInset = getStatusBarInset();
        if (width == this.e && statusBarInset == this.f) {
            return;
        }
        this.e = width;
        this.f = statusBarInset;
        w45 w45Var = this.c;
        w45Var.c(ol.M(12.0f) + statusBarInset, 0);
        w45Var.setBounds(0, 0, width, ol.M(52.0f) + statusBarInset);
        w45 w45Var2 = this.d;
        w45Var2.c(statusBarInset / 3, 0);
        w45Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        w73 w73Var = this.b;
        int p1 = wtb.p1(0.5f, wtb.v0(i, w73Var));
        w45 w45Var = this.c;
        w45Var.b(p1);
        w45Var.draw(canvas);
        int p12 = wtb.p1(0.95f, wtb.v0(i, w73Var));
        w45 w45Var2 = this.d;
        w45Var2.b(p12);
        w45Var2.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
