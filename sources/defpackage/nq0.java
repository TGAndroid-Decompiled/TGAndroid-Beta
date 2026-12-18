package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public abstract class nq0 extends View {
    public final xpa a;
    public final oq0 b;
    public final vgc c;
    public int d;
    public float e;

    public nq0(int i, f6c f6cVar, Context context) {
        super(context);
        xpa xpaVar = new xpa(f6cVar);
        this.a = xpaVar;
        this.b = new oq0(context, i, f6cVar, xpaVar);
        vgc vgcVar = new vgc(i, this, f6cVar, xpaVar, true);
        this.c = vgcVar;
        vgcVar.f = new y2c("", 14.0f, cm.o());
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
        oq0 oq0Var = this.b;
        int i = ((measuredWidth - oq0Var.i) + sideMenuWidth) / 2;
        int M = cm.M(34.0f);
        float f = sideMenuWidth;
        this.a.c(getMeasuredWidth(), this.d, f / 2.0f, this.e);
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        oq0Var.setBounds(i, M, oq0Var.i + i, oq0Var.j + M);
        oq0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(40.0f) + this.b.j, 1073741824));
    }

    public void setDialogId(long j) {
        oq0 oq0Var = this.b;
        y2c y2cVar = oq0Var.e;
        TLRPC.User X1 = ep7.s1(oq0Var.b).X1(Long.valueOf(j));
        y2c y2cVar2 = oq0Var.f;
        y2cVar2.l(1);
        y2cVar2.o(9999.0f);
        y2cVar2.p(on6.a0(null, null, 2131753057, muc.r(X1)));
        float b = (y2cVar2.b() / 2.0f) * 1.2f;
        y2cVar2.l(4);
        float f = (int) (cm.q.x * 0.95f);
        y2cVar2.o(Math.min(f, b));
        if (y2cVar2.b.getLineCount() > 2) {
            y2cVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, y2cVar2.b()), y2cVar.b()) + cm.M(32.0f), f);
        float h = y2cVar.h();
        float h2 = y2cVar2.h();
        oq0Var.i = (int) min;
        oq0Var.j = (int) (h2 + h + cm.M(17.0f) + 0.0f + cm.M(70.0f) + cm.M(14.0f) + cm.M(4.0f) + cm.M(2.0f) + cm.M(20.0f) + cm.M(5.0f));
    }
}
