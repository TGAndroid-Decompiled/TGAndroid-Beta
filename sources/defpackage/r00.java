package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
public final class r00 extends LinearLayout implements uv7 {
    public final cg0 a;
    public final vo b;
    public final vo c;
    public final vo d;
    public final so2[] e;
    public boolean f;

    public r00(Context context, wie wieVar) {
        super(context);
        this.e = new so2[1];
        setOrientation(0);
        vo voVar = new vo(context, false, false, false);
        this.c = voVar;
        int i = aje.A6;
        cke.U(voVar, i, wieVar);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        voVar.setEllipsizeByGradient(true);
        vo voVar2 = new vo(context, false, false, false);
        this.d = voVar2;
        cke.U(voVar2, aje.s6, wieVar);
        voVar2.setTextSize(nm.M(15.0f));
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        vo voVar3 = new vo(context, false, false, false);
        this.b = voVar3;
        voVar3.setTextSize(nm.M(15.0f));
        voVar3.setPadding(nm.M(20.0f), 0, 0, 0);
        cke.U(voVar3, i, wieVar);
        voVar3.setTypeface(nm.o());
        voVar3.setGravity(17);
        addView(voVar3, nqh.p(66, -2, 0.0f, 16));
        addView(cg0Var, nqh.p(32, 32, 0.0f, 16));
        addView(voVar, nqh.p(0, -2, 1.0f, 16));
        addView(voVar2, nqh.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        vo voVar = this.b;
        if (z && i <= 3) {
            if (i == 1) {
                voVar.c(nz3.p("🥇", voVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 2) {
                voVar.c(nz3.p("🥈", voVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 3) {
                voVar.c(nz3.p("🥉", voVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else {
                return;
            }
        }
        if (i >= 10000) {
            voVar.setTextSize(nm.M(12.0f));
        } else if (i >= 1000) {
            voVar.setTextSize(nm.M(14.0f));
        } else {
            voVar.setTextSize(nm.M(15.0f));
        }
        voVar.c(Integer.toString(i), z2, true);
    }

    public final void b(qzc qzcVar) {
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.p(qzcVar);
        cg0 cg0Var = this.a;
        cg0Var.g(qzcVar, sd0Var);
        cg0Var.setRoundRadius(nm.M(16.0f));
        this.c.setText(n6f.r(qzcVar));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.b.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(nm.M(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - nm.M(16.0f), getMeasuredHeight(), aje.h0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.e().b(this, yv7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.e().n(this, yv7.r4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(52.0f), 1073741824));
    }
}
