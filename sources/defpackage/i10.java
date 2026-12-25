package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class i10 extends LinearLayout implements r28 {
    public final yg0 a;
    public final kp b;
    public final kp c;
    public final kp d;
    public final nr2[] e;
    public boolean f;

    public i10(Context context, z6c z6cVar) {
        super(context);
        this.e = new nr2[1];
        setOrientation(0);
        kp kpVar = new kp(context, false, false, false);
        this.c = kpVar;
        int i = d7c.A6;
        f8c.U(kpVar, i, z6cVar);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        kpVar.setEllipsizeByGradient(true);
        kp kpVar2 = new kp(context, false, false, false);
        this.d = kpVar2;
        f8c.U(kpVar2, d7c.s6, z6cVar);
        kpVar2.setTextSize(cn.M(15.0f));
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        kp kpVar3 = new kp(context, false, false, false);
        this.b = kpVar3;
        kpVar3.setTextSize(cn.M(15.0f));
        kpVar3.setPadding(cn.M(20.0f), 0, 0, 0);
        f8c.U(kpVar3, i, z6cVar);
        kpVar3.setTypeface(cn.o());
        kpVar3.setGravity(17);
        addView(kpVar3, eff.p(66, -2, 0.0f, 16));
        addView(yg0Var, eff.p(32, 32, 0.0f, 16));
        addView(kpVar, eff.p(0, -2, 1.0f, 16));
        addView(kpVar2, eff.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        kp kpVar = this.b;
        if (z && i <= 3) {
            if (i == 1) {
                kpVar.c(s24.p("🥇", kpVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 2) {
                kpVar.c(s24.p("🥈", kpVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 3) {
                kpVar.c(s24.p("🥉", kpVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else {
                return;
            }
        }
        if (i >= 10000) {
            kpVar.setTextSize(cn.M(12.0f));
        } else if (i >= 1000) {
            kpVar.setTextSize(cn.M(14.0f));
        } else {
            kpVar.setTextSize(cn.M(15.0f));
        }
        kpVar.c(Integer.toString(i), z2, true);
    }

    public final void b(TLRPC.User user) {
        le0 le0Var = new le0((z6c) null);
        le0Var.q(user);
        yg0 yg0Var = this.a;
        yg0Var.g(user, le0Var);
        yg0Var.setRoundRadius(cn.M(16.0f));
        this.c.setText(lvc.r(user));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.b.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(cn.M(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - cn.M(16.0f), getMeasuredHeight(), d7c.h0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.e().b(this, v28.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.e().n(this, v28.r4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(52.0f), 1073741824));
    }
}
