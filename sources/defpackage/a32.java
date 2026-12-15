package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;
public final class a32 extends View {
    public final int a;
    public final s83 b;
    public final i75 c;
    public final i75 d;
    public int e;
    public int f;

    public a32(Context context, int i, s83 s83Var) {
        super(context);
        this.c = new i75(2);
        this.d = new i75(2);
        this.e = -1;
        this.f = -1;
        this.b = s83Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = rrc.a;
        ndd a = krc.a(this);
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
        i75 i75Var = this.c;
        i75Var.c(bm.M(12.0f) + statusBarInset, 0);
        i75Var.setBounds(0, 0, width, bm.M(52.0f) + statusBarInset);
        i75 i75Var2 = this.d;
        i75Var2.c(statusBarInset / 3, 0);
        i75Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        s83 s83Var = this.b;
        int p1 = cyb.p1(0.5f, cyb.u0(i, s83Var));
        i75 i75Var = this.c;
        i75Var.b(p1);
        i75Var.draw(canvas);
        int p12 = cyb.p1(0.95f, cyb.u0(i, s83Var));
        i75 i75Var2 = this.d;
        i75Var2.b(p12);
        i75Var2.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
