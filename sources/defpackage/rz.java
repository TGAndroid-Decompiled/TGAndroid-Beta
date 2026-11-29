package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class rz extends LinearLayout implements kp7 {
    public final df0 a;
    public final jo b;
    public final jo c;
    public final jo d;
    public final do2[] e;
    public boolean f;

    public rz(Context context, wqb wqbVar) {
        super(context);
        this.e = new do2[1];
        setOrientation(0);
        jo joVar = new jo(context, false, false, false);
        this.c = joVar;
        int i = brb.G6;
        asb.U(joVar, i, wqbVar);
        joVar.setTextSize(hm.L(15.0f));
        joVar.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        joVar.setEllipsizeByGradient(true);
        jo joVar2 = new jo(context, false, false, false);
        this.d = joVar2;
        asb.U(joVar2, brb.y6, wqbVar);
        joVar2.setTextSize(hm.L(15.0f));
        df0 df0Var = new df0(context);
        this.a = df0Var;
        jo joVar3 = new jo(context, false, false, false);
        this.b = joVar3;
        joVar3.setTextSize(hm.L(15.0f));
        joVar3.setPadding(hm.L(20.0f), 0, 0, 0);
        asb.U(joVar3, i, wqbVar);
        joVar3.setTypeface(hm.o());
        joVar3.setGravity(17);
        addView(joVar3, dve.p(66, -2, 0.0f, 16));
        addView(df0Var, dve.p(32, 32, 0.0f, 16));
        addView(joVar, dve.p(0, -2, 1.0f, 16));
        addView(joVar2, dve.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        jo joVar = this.b;
        if (z && i <= 3) {
            if (i == 1) {
                joVar.c(uw3.o("🥇", joVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 2) {
                joVar.c(uw3.o("🥈", joVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 3) {
                joVar.c(uw3.o("🥉", joVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else {
                return;
            }
        }
        if (i >= 10000) {
            joVar.setTextSize(hm.L(12.0f));
        } else if (i >= 1000) {
            joVar.setTextSize(hm.L(14.0f));
        } else {
            joVar.setTextSize(hm.L(15.0f));
        }
        joVar.c(Integer.toString(i), z2, true);
    }

    public final void b(TLRPC.User user) {
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.q(user);
        df0 df0Var = this.a;
        df0Var.g(user, rc0Var);
        df0Var.setRoundRadius(hm.L(16.0f));
        this.c.setText(nec.r(user));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.b.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(hm.L(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - hm.L(16.0f), getMeasuredHeight(), brb.j0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.e().b(this, op7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.l4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(52.0f), 1073741824));
    }
}
