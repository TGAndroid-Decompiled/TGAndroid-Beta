package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public abstract class oo0 extends View {
    public final kqb a;
    public final po0 b;
    public final s0c c;
    public int d;
    public float e;

    public oo0(int i, kqb kqbVar, Context context) {
        super(context);
        this.a = kqbVar;
        this.b = new po0(i, kqbVar, context);
        s0c s0cVar = new s0c(i, this, kqbVar, true);
        this.c = s0cVar;
        s0cVar.e = new enb("", 14.0f, gl.o());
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
        po0 po0Var = this.b;
        int i = ((measuredWidth - po0Var.h) + sideMenuWidth) / 2;
        int M = gl.M(34.0f);
        int measuredWidth2 = getMeasuredWidth();
        float f = sideMenuWidth;
        float f2 = f / 2.0f;
        int i2 = this.d;
        float f3 = this.e;
        kqb kqbVar = this.a;
        if (kqbVar != null) {
            kqbVar.b(f2, f3, measuredWidth2, i2);
        } else {
            pqb.q(f2, f3, measuredWidth2, i2);
        }
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        po0Var.setBounds(i, M, po0Var.h + i, po0Var.i + M);
        po0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), km8.E(40.0f, this.b.i, 1073741824));
    }

    public void setDialogId(long j) {
        po0 po0Var = this.b;
        enb enbVar = po0Var.d;
        TLRPC.User X1 = ce7.s1(po0Var.b).X1(Long.valueOf(j));
        enb enbVar2 = po0Var.e;
        enbVar2.l(1);
        enbVar2.o(9999.0f);
        enbVar2.p(sc6.a0(null, null, 2131753055, cec.r(X1)));
        float b = (enbVar2.b() / 2.0f) * 1.2f;
        enbVar2.l(4);
        float f = (int) (gl.q.x * 0.95f);
        enbVar2.o(Math.min(f, b));
        if (enbVar2.b.getLineCount() > 2) {
            enbVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, enbVar2.b()), enbVar.b()) + gl.M(32.0f), f);
        float h = enbVar.h();
        float h2 = enbVar2.h();
        po0Var.h = (int) min;
        po0Var.i = (int) (h2 + h + gl.M(17.0f) + 0.0f + gl.M(70.0f) + gl.M(14.0f) + gl.M(4.0f) + gl.M(2.0f) + gl.M(20.0f) + gl.M(5.0f));
    }
}
