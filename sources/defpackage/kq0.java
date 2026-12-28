package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public abstract class kq0 extends View {
    public final dha a;
    public final lq0 b;
    public final ete c;
    public int d;
    public float e;

    public kq0(int i, wie wieVar, Context context) {
        super(context);
        dha dhaVar = new dha(wieVar);
        this.a = dhaVar;
        this.b = new lq0(context, i, wieVar, dhaVar);
        ete eteVar = new ete(i, this, wieVar, dhaVar, true);
        this.c = eteVar;
        eteVar.f = new qfe("", 14.0f, nm.o());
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
        lq0 lq0Var = this.b;
        int i = ((measuredWidth - lq0Var.i) + sideMenuWidth) / 2;
        int M = nm.M(34.0f);
        float f = sideMenuWidth;
        this.a.c(getMeasuredWidth(), this.d, f / 2.0f, this.e);
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        lq0Var.setBounds(i, M, lq0Var.i + i, lq0Var.j + M);
        lq0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(40.0f) + this.b.j, 1073741824));
    }

    public void setDialogId(long j) {
        lq0 lq0Var = this.b;
        qfe qfeVar = lq0Var.e;
        qzc b2 = gj7.w1(lq0Var.b).b2(Long.valueOf(j));
        qfe qfeVar2 = lq0Var.f;
        qfeVar2.l(1);
        qfeVar2.o(9999.0f);
        qfeVar2.p(ki6.a0(null, null, 2131753025, n6f.r(b2)));
        float b = (qfeVar2.b() / 2.0f) * 1.2f;
        qfeVar2.l(4);
        float f = (int) (nm.q.x * 0.95f);
        qfeVar2.o(Math.min(f, b));
        if (qfeVar2.b.getLineCount() > 2) {
            qfeVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, qfeVar2.b()), qfeVar.b()) + nm.M(32.0f), f);
        float h = qfeVar.h();
        float h2 = qfeVar2.h();
        lq0Var.i = (int) min;
        lq0Var.j = (int) (h2 + h + nm.M(17.0f) + 0.0f + nm.M(70.0f) + nm.M(14.0f) + nm.M(4.0f) + nm.M(2.0f) + nm.M(20.0f) + nm.M(5.0f));
    }
}
