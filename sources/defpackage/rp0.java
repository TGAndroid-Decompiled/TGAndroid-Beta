package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public abstract class rp0 extends View {
    public final nvb a;
    public final sp0 b;
    public final w5c c;
    public int d;
    public float e;

    public rp0(int i, nvb nvbVar, Context context) {
        super(context);
        this.a = nvbVar;
        this.b = new sp0(i, nvbVar, context);
        w5c w5cVar = new w5c(i, this, nvbVar, true);
        this.c = w5cVar;
        w5cVar.e = new hsb("", 14.0f, ul.o());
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
        sp0 sp0Var = this.b;
        int i = ((measuredWidth - sp0Var.h) + sideMenuWidth) / 2;
        int M = ul.M(34.0f);
        int measuredWidth2 = getMeasuredWidth();
        float f = sideMenuWidth;
        float f2 = f / 2.0f;
        int i2 = this.d;
        float f3 = this.e;
        nvb nvbVar = this.a;
        if (nvbVar != null) {
            nvbVar.c(f2, f3, measuredWidth2, i2);
        } else {
            svb.q(f2, f3, measuredWidth2, i2);
        }
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        sp0Var.setBounds(i, M, sp0Var.h + i, sp0Var.i + M);
        sp0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), er8.B(40.0f, this.b.i, 1073741824));
    }

    public void setDialogId(long j) {
        sp0 sp0Var = this.b;
        hsb hsbVar = sp0Var.d;
        TLRPC.User X1 = qh7.s1(sp0Var.b).X1(Long.valueOf(j));
        hsb hsbVar2 = sp0Var.e;
        hsbVar2.l(1);
        hsbVar2.o(9999.0f);
        hsbVar2.p(fg6.a0(null, null, 2131753056, ijc.r(X1)));
        float b = (hsbVar2.b() / 2.0f) * 1.2f;
        hsbVar2.l(4);
        float f = (int) (ul.q.x * 0.95f);
        hsbVar2.o(Math.min(f, b));
        if (hsbVar2.b.getLineCount() > 2) {
            hsbVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, hsbVar2.b()), hsbVar.b()) + ul.M(32.0f), f);
        float h = hsbVar.h();
        float h2 = hsbVar2.h();
        sp0Var.h = (int) min;
        sp0Var.i = (int) (h2 + h + ul.M(17.0f) + 0.0f + ul.M(70.0f) + ul.M(14.0f) + ul.M(4.0f) + ul.M(2.0f) + ul.M(20.0f) + ul.M(5.0f));
    }
}
