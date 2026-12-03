package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public abstract class lp0 extends View {
    public final rtb a;
    public final mp0 b;
    public final a4c c;
    public int d;
    public float e;

    public lp0(int i, rtb rtbVar, Context context) {
        super(context);
        this.a = rtbVar;
        this.b = new mp0(i, rtbVar, context);
        a4c a4cVar = new a4c(i, this, rtbVar, true);
        this.c = a4cVar;
        a4cVar.e = new mqb("", 14.0f, ol.o());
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
        mp0 mp0Var = this.b;
        int i = ((measuredWidth - mp0Var.h) + sideMenuWidth) / 2;
        int M = ol.M(34.0f);
        int measuredWidth2 = getMeasuredWidth();
        float f = sideMenuWidth;
        float f2 = f / 2.0f;
        int i2 = this.d;
        float f3 = this.e;
        rtb rtbVar = this.a;
        if (rtbVar != null) {
            rtbVar.c(f2, f3, measuredWidth2, i2);
        } else {
            wtb.q(f2, f3, measuredWidth2, i2);
        }
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        mp0Var.setBounds(i, M, mp0Var.h + i, mp0Var.i + M);
        mp0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), np8.E(40.0f, this.b.i, 1073741824));
    }

    public void setDialogId(long j) {
        mp0 mp0Var = this.b;
        mqb mqbVar = mp0Var.d;
        TLRPC.User X1 = yg7.s1(mp0Var.b).X1(Long.valueOf(j));
        mqb mqbVar2 = mp0Var.e;
        mqbVar2.l(1);
        mqbVar2.o(9999.0f);
        mqbVar2.p(of6.a0(null, null, 2131753055, lhc.r(X1)));
        float b = (mqbVar2.b() / 2.0f) * 1.2f;
        mqbVar2.l(4);
        float f = (int) (ol.q.x * 0.95f);
        mqbVar2.o(Math.min(f, b));
        if (mqbVar2.b.getLineCount() > 2) {
            mqbVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, mqbVar2.b()), mqbVar.b()) + ol.M(32.0f), f);
        float h = mqbVar.h();
        float h2 = mqbVar2.h();
        mp0Var.h = (int) min;
        mp0Var.i = (int) (h2 + h + ol.M(17.0f) + 0.0f + ol.M(70.0f) + ol.M(14.0f) + ol.M(4.0f) + ol.M(2.0f) + ol.M(20.0f) + ol.M(5.0f));
    }
}
