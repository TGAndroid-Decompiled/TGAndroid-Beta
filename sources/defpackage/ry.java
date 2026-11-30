package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class ry extends LinearLayout implements ap7 {
    public final de0 a;
    public final hn b;
    public final hn c;
    public final hn d;
    public final fn2[] e;
    public boolean f;

    public ry(Context context, kqb kqbVar) {
        super(context);
        this.e = new fn2[1];
        setOrientation(0);
        hn hnVar = new hn(context, false, false, false);
        this.c = hnVar;
        int i = pqb.G6;
        nrb.U(hnVar, i, kqbVar);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        hnVar.setEllipsizeByGradient(true);
        hn hnVar2 = new hn(context, false, false, false);
        this.d = hnVar2;
        nrb.U(hnVar2, pqb.y6, kqbVar);
        hnVar2.setTextSize(gl.M(15.0f));
        de0 de0Var = new de0(context);
        this.a = de0Var;
        hn hnVar3 = new hn(context, false, false, false);
        this.b = hnVar3;
        hnVar3.setTextSize(gl.M(15.0f));
        hnVar3.setPadding(gl.M(20.0f), 0, 0, 0);
        nrb.U(hnVar3, i, kqbVar);
        hnVar3.setTypeface(gl.o());
        hnVar3.setGravity(17);
        addView(hnVar3, que.p(66, -2, 0.0f, 16));
        addView(de0Var, que.p(32, 32, 0.0f, 16));
        addView(hnVar, que.p(0, -2, 1.0f, 16));
        addView(hnVar2, que.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        hn hnVar = this.b;
        if (z && i <= 3) {
            if (i == 1) {
                hnVar.c(yv3.o("🥇", hnVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 2) {
                hnVar.c(yv3.o("🥈", hnVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 3) {
                hnVar.c(yv3.o("🥉", hnVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else {
                return;
            }
        }
        if (i >= 10000) {
            hnVar.setTextSize(gl.M(12.0f));
        } else if (i >= 1000) {
            hnVar.setTextSize(gl.M(14.0f));
        } else {
            hnVar.setTextSize(gl.M(15.0f));
        }
        hnVar.c(Integer.toString(i), z2, true);
    }

    public final void b(TLRPC.User user) {
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.q(user);
        de0 de0Var = this.a;
        de0Var.g(user, rb0Var);
        de0Var.setRoundRadius(gl.M(16.0f));
        this.c.setText(cec.r(user));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.b.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(gl.M(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - gl.M(16.0f), getMeasuredHeight(), pqb.j0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.e().b(this, ep7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.l4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(52.0f), 1073741824));
    }
}
