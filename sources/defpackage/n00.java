package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
public final class n00 extends LinearLayout implements ss7 {
    public final wf0 a;
    public final xo b;
    public final xo c;
    public final xo d;
    public final fn2[] e;
    public boolean f;

    public n00(Context context, wue wueVar) {
        super(context);
        this.e = new fn2[1];
        setOrientation(0);
        xo xoVar = new xo(context, false, false, false);
        this.c = xoVar;
        int i = ave.A6;
        bwe.U(xoVar, i, wueVar);
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        xoVar.setEllipsizeByGradient(true);
        xo xoVar2 = new xo(context, false, false, false);
        this.d = xoVar2;
        bwe.U(xoVar2, ave.s6, wueVar);
        xoVar2.setTextSize(pm.M(15.0f));
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        xo xoVar3 = new xo(context, false, false, false);
        this.b = xoVar3;
        xoVar3.setTextSize(pm.M(15.0f));
        xoVar3.setPadding(pm.M(20.0f), 0, 0, 0);
        bwe.U(xoVar3, i, wueVar);
        xoVar3.setTypeface(pm.o());
        xoVar3.setGravity(17);
        addView(xoVar3, g2i.p(66, -2, 0.0f, 16));
        addView(wf0Var, g2i.p(32, 32, 0.0f, 16));
        addView(xoVar, g2i.p(0, -2, 1.0f, 16));
        addView(xoVar2, g2i.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        xo xoVar = this.b;
        if (z && i <= 3) {
            if (i == 1) {
                xoVar.c(wx3.p("🥇", xoVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 2) {
                xoVar.c(wx3.p("🥈", xoVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 3) {
                xoVar.c(wx3.p("🥉", xoVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else {
                return;
            }
        }
        if (i >= 10000) {
            xoVar.setTextSize(pm.M(12.0f));
        } else if (i >= 1000) {
            xoVar.setTextSize(pm.M(14.0f));
        } else {
            xoVar.setTextSize(pm.M(15.0f));
        }
        xoVar.c(Integer.toString(i), z2, true);
    }

    public final void b(s8d s8dVar) {
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.p(s8dVar);
        wf0 wf0Var = this.a;
        wf0Var.g(s8dVar, nd0Var);
        wf0Var.setRoundRadius(pm.M(16.0f));
        this.c.setText(iif.r(s8dVar));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.b.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(pm.M(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - pm.M(16.0f), getMeasuredHeight(), ave.h0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.r4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(52.0f), 1073741824));
    }
}
