package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public abstract class ir0 extends View {
    public final gra a;
    public final jr0 b;
    public final f2e c;
    public int d;
    public float e;

    public ir0(int i, krd krdVar, Context context) {
        super(context);
        gra graVar = new gra(krdVar);
        this.a = graVar;
        this.b = new jr0(context, i, krdVar, graVar);
        f2e f2eVar = new f2e(i, this, krdVar, graVar, true);
        this.c = f2eVar;
        f2eVar.f = new eod("", 14.0f, an.o());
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
        jr0 jr0Var = this.b;
        int i = ((measuredWidth - jr0Var.i) + sideMenuWidth) / 2;
        int M = an.M(34.0f);
        float f = sideMenuWidth;
        this.a.c(getMeasuredWidth(), this.d, f / 2.0f, this.e);
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        jr0Var.setBounds(i, M, jr0Var.i + i, jr0Var.j + M);
        jr0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(40.0f) + this.b.j, 1073741824));
    }

    public void setDialogId(long j) {
        jr0 jr0Var = this.b;
        eod eodVar = jr0Var.e;
        TLRPC.User b2 = kq7.w1(jr0Var.b).b2(Long.valueOf(j));
        eod eodVar2 = jr0Var.f;
        eodVar2.l(1);
        eodVar2.o(9999.0f);
        eodVar2.p(qo6.a0(null, null, 2131753025, zfe.r(b2)));
        float b = (eodVar2.b() / 2.0f) * 1.2f;
        eodVar2.l(4);
        float f = (int) (an.q.x * 0.95f);
        eodVar2.o(Math.min(f, b));
        if (eodVar2.b.getLineCount() > 2) {
            eodVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, eodVar2.b()), eodVar.b()) + an.M(32.0f), f);
        float h = eodVar.h();
        float h2 = eodVar2.h();
        jr0Var.i = (int) min;
        jr0Var.j = (int) (h2 + h + an.M(17.0f) + 0.0f + an.M(70.0f) + an.M(14.0f) + an.M(4.0f) + an.M(2.0f) + an.M(20.0f) + an.M(5.0f));
    }
}
