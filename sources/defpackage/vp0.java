package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public abstract class vp0 extends View {
    public final wja a;
    public final wp0 b;
    public final dbc c;
    public int d;
    public float e;

    public vp0(int i, k0c k0cVar, Context context) {
        super(context);
        wja wjaVar = new wja(k0cVar);
        this.a = wjaVar;
        this.b = new wp0(context, i, k0cVar, wjaVar);
        dbc dbcVar = new dbc(i, this, k0cVar, wjaVar, true);
        this.c = dbcVar;
        dbcVar.f = new dxb("", 14.0f, bm.o());
    }

    public final void a(float f, int i) {
        this.d = i;
        this.e = f;
    }

    public int getSideMenuWidth() {
        return 0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int sideMenuWidth = getSideMenuWidth();
        int measuredWidth = getMeasuredWidth();
        wp0 wp0Var = this.b;
        int i = ((measuredWidth - wp0Var.i) + sideMenuWidth) / 2;
        int M = bm.M(34.0f);
        float f = sideMenuWidth;
        this.a.c(getMeasuredWidth(), this.d, f / 2.0f, this.e);
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        wp0Var.setBounds(i, M, wp0Var.i + i, wp0Var.j + M);
        wp0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(40.0f) + this.b.j, 1073741824));
    }

    public void setDialogId(long j) {
        wp0 wp0Var = this.b;
        dxb dxbVar = wp0Var.e;
        TLRPC.User Z1 = pk7.u1(wp0Var.b).Z1(Long.valueOf(j));
        dxb dxbVar2 = wp0Var.f;
        dxbVar2.l(1);
        dxbVar2.o(9999.0f);
        dxbVar2.p(wi6.a0(null, null, 2131753057, moc.r(Z1)));
        float b = (dxbVar2.b() / 2.0f) * 1.2f;
        dxbVar2.l(4);
        float f = (int) (bm.q.x * 0.95f);
        dxbVar2.o(Math.min(f, b));
        if (dxbVar2.b.getLineCount() > 2) {
            dxbVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, dxbVar2.b()), dxbVar.b()) + bm.M(32.0f), f);
        float h = dxbVar.h();
        float h2 = dxbVar2.h();
        wp0Var.i = (int) min;
        wp0Var.j = (int) (h2 + h + bm.M(17.0f) + 0.0f + bm.M(70.0f) + bm.M(14.0f) + bm.M(4.0f) + bm.M(2.0f) + bm.M(20.0f) + bm.M(5.0f));
    }
}
