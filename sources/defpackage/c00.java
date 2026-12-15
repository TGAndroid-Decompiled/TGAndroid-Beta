package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class c00 extends LinearLayout implements nv7 {
    public final mf0 a;
    public final jo b;
    public final jo c;
    public final jo d;
    public final ip2[] e;
    public boolean f;

    public c00(Context context, yxb yxbVar) {
        super(context);
        this.e = new ip2[1];
        setOrientation(0);
        jo joVar = new jo(context, false, false, false);
        this.c = joVar;
        int i = cyb.A6;
        ezb.U(joVar, i, yxbVar);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        joVar.setEllipsizeByGradient(true);
        jo joVar2 = new jo(context, false, false, false);
        this.d = joVar2;
        ezb.U(joVar2, cyb.s6, yxbVar);
        joVar2.setTextSize(bm.M(15.0f));
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        jo joVar3 = new jo(context, false, false, false);
        this.b = joVar3;
        joVar3.setTextSize(bm.M(15.0f));
        joVar3.setPadding(bm.M(20.0f), 0, 0, 0);
        ezb.U(joVar3, i, yxbVar);
        joVar3.setTypeface(bm.o());
        joVar3.setGravity(17);
        addView(joVar3, h3f.p(66, -2, 0.0f, 16));
        addView(mf0Var, h3f.p(32, 32, 0.0f, 16));
        addView(joVar, h3f.p(0, -2, 1.0f, 16));
        addView(joVar2, h3f.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        jo joVar = this.b;
        if (z && i <= 3) {
            if (i == 1) {
                joVar.c(qy3.p("🥇", joVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 2) {
                joVar.c(qy3.p("🥈", joVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 3) {
                joVar.c(qy3.p("🥉", joVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else {
                return;
            }
        }
        if (i >= 10000) {
            joVar.setTextSize(bm.M(12.0f));
        } else if (i >= 1000) {
            joVar.setTextSize(bm.M(14.0f));
        } else {
            joVar.setTextSize(bm.M(15.0f));
        }
        joVar.c(Integer.toString(i), z2, true);
    }

    public final void b(TLRPC.User user) {
        ad0 ad0Var = new ad0((yxb) null);
        ad0Var.q(user);
        mf0 mf0Var = this.a;
        mf0Var.g(user, ad0Var);
        mf0Var.setRoundRadius(bm.M(16.0f));
        this.c.setText(rlc.r(user));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.b.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(bm.M(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - bm.M(16.0f), getMeasuredHeight(), cyb.h0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.e().b(this, rv7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.e().n(this, rv7.n4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(52.0f), 1073741824));
    }
}
