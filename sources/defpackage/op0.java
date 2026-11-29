package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public abstract class op0 extends View {
    public final wqb a;
    public final pp0 b;
    public final d1c c;
    public int d;
    public float e;

    public op0(int i, wqb wqbVar, Context context) {
        super(context);
        this.a = wqbVar;
        this.b = new pp0(i, wqbVar, context);
        d1c d1cVar = new d1c(i, this, wqbVar, true);
        this.c = d1cVar;
        d1cVar.e = new qnb("", 14.0f, hm.o());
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
        pp0 pp0Var = this.b;
        int i = ((measuredWidth - pp0Var.h) + sideMenuWidth) / 2;
        int L = hm.L(34.0f);
        int measuredWidth2 = getMeasuredWidth();
        float f = sideMenuWidth;
        float f2 = f / 2.0f;
        int i2 = this.d;
        float f3 = this.e;
        wqb wqbVar = this.a;
        if (wqbVar != null) {
            wqbVar.b(f2, f3, measuredWidth2, i2);
        } else {
            brb.q(f2, f3, measuredWidth2, i2);
        }
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        pp0Var.setBounds(i, L, pp0Var.h + i, pp0Var.i + L);
        pp0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), um8.E(40.0f, this.b.i, 1073741824));
    }

    public void setDialogId(long j) {
        pp0 pp0Var = this.b;
        qnb qnbVar = pp0Var.d;
        TLRPC.User Y1 = ye7.t1(pp0Var.b).Y1(Long.valueOf(j));
        qnb qnbVar2 = pp0Var.e;
        qnbVar2.l(1);
        qnbVar2.o(9999.0f);
        qnbVar2.p(nd6.a0(null, null, 2131753031, nec.r(Y1)));
        float b = (qnbVar2.b() / 2.0f) * 1.2f;
        qnbVar2.l(4);
        float f = (int) (hm.q.x * 0.95f);
        qnbVar2.o(Math.min(f, b));
        if (qnbVar2.b.getLineCount() > 2) {
            qnbVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, qnbVar2.b()), qnbVar.b()) + hm.L(32.0f), f);
        float h = qnbVar.h();
        float h2 = qnbVar2.h();
        pp0Var.h = (int) min;
        pp0Var.i = (int) (h2 + h + hm.L(17.0f) + 0.0f + hm.L(70.0f) + hm.L(14.0f) + hm.L(4.0f) + hm.L(2.0f) + hm.L(20.0f) + hm.L(5.0f));
    }
}
