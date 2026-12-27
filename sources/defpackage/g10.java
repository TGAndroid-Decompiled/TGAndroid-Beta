package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class g10 extends LinearLayout implements a38 {
    public final vg0 a;
    public final ip b;
    public final ip c;
    public final ip d;
    public final hr2[] e;
    public boolean f;

    public g10(Context context, krd krdVar) {
        super(context);
        this.e = new hr2[1];
        setOrientation(0);
        ip ipVar = new ip(context, false, false, false);
        this.c = ipVar;
        int i = ord.A6;
        qsd.U(ipVar, i, krdVar);
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        ipVar.setEllipsizeByGradient(true);
        ip ipVar2 = new ip(context, false, false, false);
        this.d = ipVar2;
        qsd.U(ipVar2, ord.s6, krdVar);
        ipVar2.setTextSize(an.M(15.0f));
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        ip ipVar3 = new ip(context, false, false, false);
        this.b = ipVar3;
        ipVar3.setTextSize(an.M(15.0f));
        ipVar3.setPadding(an.M(20.0f), 0, 0, 0);
        qsd.U(ipVar3, i, krdVar);
        ipVar3.setTypeface(an.o());
        ipVar3.setGravity(17);
        addView(ipVar3, tzg.p(66, -2, 0.0f, 16));
        addView(vg0Var, tzg.p(32, 32, 0.0f, 16));
        addView(ipVar, tzg.p(0, -2, 1.0f, 16));
        addView(ipVar2, tzg.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        ip ipVar = this.b;
        if (z && i <= 3) {
            if (i == 1) {
                ipVar.c(p24.p("🥇", ipVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 2) {
                ipVar.c(p24.p("🥈", ipVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 3) {
                ipVar.c(p24.p("🥉", ipVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else {
                return;
            }
        }
        if (i >= 10000) {
            ipVar.setTextSize(an.M(12.0f));
        } else if (i >= 1000) {
            ipVar.setTextSize(an.M(14.0f));
        } else {
            ipVar.setTextSize(an.M(15.0f));
        }
        ipVar.c(Integer.toString(i), z2, true);
    }

    public final void b(TLRPC.User user) {
        je0 je0Var = new je0((krd) null);
        je0Var.q(user);
        vg0 vg0Var = this.a;
        vg0Var.g(user, je0Var);
        vg0Var.setRoundRadius(an.M(16.0f));
        this.c.setText(zfe.r(user));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.b.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(an.M(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - an.M(16.0f), getMeasuredHeight(), ord.h0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.e().b(this, e38.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.e().n(this, e38.r4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(52.0f), 1073741824));
    }
}
