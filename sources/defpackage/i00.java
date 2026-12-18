package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class i00 extends LinearLayout implements r18 {
    public final xf0 a;
    public final ko b;
    public final ko c;
    public final ko d;
    public final mq2[] e;
    public boolean f;

    public i00(Context context, f6c f6cVar) {
        super(context);
        this.e = new mq2[1];
        setOrientation(0);
        ko koVar = new ko(context, false, false, false);
        this.c = koVar;
        int i = j6c.A6;
        m7c.U(koVar, i, f6cVar);
        koVar.setTextSize(cm.M(15.0f));
        koVar.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        koVar.setEllipsizeByGradient(true);
        ko koVar2 = new ko(context, false, false, false);
        this.d = koVar2;
        m7c.U(koVar2, j6c.s6, f6cVar);
        koVar2.setTextSize(cm.M(15.0f));
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        ko koVar3 = new ko(context, false, false, false);
        this.b = koVar3;
        koVar3.setTextSize(cm.M(15.0f));
        koVar3.setPadding(cm.M(20.0f), 0, 0, 0);
        m7c.U(koVar3, i, f6cVar);
        koVar3.setTypeface(cm.o());
        koVar3.setGravity(17);
        addView(koVar3, zdf.p(66, -2, 0.0f, 16));
        addView(xf0Var, zdf.p(32, 32, 0.0f, 16));
        addView(koVar, zdf.p(0, -2, 1.0f, 16));
        addView(koVar2, zdf.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        ko koVar = this.b;
        if (z && i <= 3) {
            if (i == 1) {
                koVar.c(m14.p("🥇", koVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 2) {
                koVar.c(m14.p("🥈", koVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 3) {
                koVar.c(m14.p("🥉", koVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else {
                return;
            }
        }
        if (i >= 10000) {
            koVar.setTextSize(cm.M(12.0f));
        } else if (i >= 1000) {
            koVar.setTextSize(cm.M(14.0f));
        } else {
            koVar.setTextSize(cm.M(15.0f));
        }
        koVar.c(Integer.toString(i), z2, true);
    }

    public final void b(TLRPC.User user) {
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.q(user);
        xf0 xf0Var = this.a;
        xf0Var.g(user, ld0Var);
        xf0Var.setRoundRadius(cm.M(16.0f));
        this.c.setText(muc.r(user));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.b.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(cm.M(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - cm.M(16.0f), getMeasuredHeight(), j6c.h0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.e().n(this, v18.n4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(52.0f), 1073741824));
    }
}
