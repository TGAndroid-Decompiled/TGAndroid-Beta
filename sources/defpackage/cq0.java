package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public abstract class cq0 extends View {
    public final qca a;
    public final dq0 b;
    public final d5f c;
    public int d;
    public float e;

    public cq0(int i, wue wueVar, Context context) {
        super(context);
        qca qcaVar = new qca(wueVar);
        this.a = qcaVar;
        this.b = new dq0(context, i, wueVar, qcaVar);
        d5f d5fVar = new d5f(i, this, wueVar, qcaVar, true);
        this.c = d5fVar;
        d5fVar.f = new ore("", 14.0f, pm.o());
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
        dq0 dq0Var = this.b;
        int i = ((measuredWidth - dq0Var.i) + sideMenuWidth) / 2;
        int M = pm.M(34.0f);
        float f = sideMenuWidth;
        this.a.c(getMeasuredWidth(), this.d, f / 2.0f, this.e);
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        dq0Var.setBounds(i, M, dq0Var.i + i, dq0Var.j + M);
        dq0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(40.0f) + this.b.j, 1073741824));
    }

    public void setDialogId(long j) {
        dq0 dq0Var = this.b;
        ore oreVar = dq0Var.e;
        s8d b2 = gg7.w1(dq0Var.b).b2(Long.valueOf(j));
        ore oreVar2 = dq0Var.f;
        oreVar2.l(1);
        oreVar2.o(9999.0f);
        oreVar2.p(rf6.a0(null, null, 2131753025, iif.r(b2)));
        float b = (oreVar2.b() / 2.0f) * 1.2f;
        oreVar2.l(4);
        float f = (int) (pm.q.x * 0.95f);
        oreVar2.o(Math.min(f, b));
        if (oreVar2.b.getLineCount() > 2) {
            oreVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, oreVar2.b()), oreVar.b()) + pm.M(32.0f), f);
        float h = oreVar.h();
        float h2 = oreVar2.h();
        dq0Var.i = (int) min;
        dq0Var.j = (int) (h2 + h + pm.M(17.0f) + 0.0f + pm.M(70.0f) + pm.M(14.0f) + pm.M(4.0f) + pm.M(2.0f) + pm.M(20.0f) + pm.M(5.0f));
    }
}
