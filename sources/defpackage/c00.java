package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class c00 extends LinearLayout implements zu7 {
    public final lf0 a;
    public final io b;
    public final io c;
    public final io d;
    public final wo2[] e;
    public boolean f;

    public c00(Context context, iwb iwbVar) {
        super(context);
        this.e = new wo2[1];
        setOrientation(0);
        io ioVar = new io(context, false, false, false);
        this.c = ioVar;
        int i = nwb.G6;
        lxb.U(ioVar, i, iwbVar);
        ioVar.setTextSize(bm.M(15.0f));
        ioVar.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        ioVar.setEllipsizeByGradient(true);
        io ioVar2 = new io(context, false, false, false);
        this.d = ioVar2;
        lxb.U(ioVar2, nwb.y6, iwbVar);
        ioVar2.setTextSize(bm.M(15.0f));
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        io ioVar3 = new io(context, false, false, false);
        this.b = ioVar3;
        ioVar3.setTextSize(bm.M(15.0f));
        ioVar3.setPadding(bm.M(20.0f), 0, 0, 0);
        lxb.U(ioVar3, i, iwbVar);
        ioVar3.setTypeface(bm.o());
        ioVar3.setGravity(17);
        addView(ioVar3, k1f.p(66, -2, 0.0f, 16));
        addView(lf0Var, k1f.p(32, 32, 0.0f, 16));
        addView(ioVar, k1f.p(0, -2, 1.0f, 16));
        addView(ioVar2, k1f.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        io ioVar = this.b;
        if (z && i <= 3) {
            if (i == 1) {
                ioVar.c(dy3.o("🥇", ioVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 2) {
                ioVar.c(dy3.o("🥈", ioVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 3) {
                ioVar.c(dy3.o("🥉", ioVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else {
                return;
            }
        }
        if (i >= 10000) {
            ioVar.setTextSize(bm.M(12.0f));
        } else if (i >= 1000) {
            ioVar.setTextSize(bm.M(14.0f));
        } else {
            ioVar.setTextSize(bm.M(15.0f));
        }
        ioVar.c(Integer.toString(i), z2, true);
    }

    public final void b(TLRPC.User user) {
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.q(user);
        lf0 lf0Var = this.a;
        lf0Var.g(user, zc0Var);
        lf0Var.setRoundRadius(bm.M(16.0f));
        this.c.setText(bkc.r(user));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.b.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(bm.M(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - bm.M(16.0f), getMeasuredHeight(), nwb.j0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.e().b(this, dv7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.e().n(this, dv7.n4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(52.0f), 1073741824));
    }
}
