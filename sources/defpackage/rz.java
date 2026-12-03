package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class rz extends LinearLayout implements as7 {
    public final bf0 a;
    public final vn b;
    public final vn c;
    public final vn d;
    public final no2[] e;
    public boolean f;

    public rz(Context context, stb stbVar) {
        super(context);
        this.e = new no2[1];
        setOrientation(0);
        vn vnVar = new vn(context, false, false, false);
        this.c = vnVar;
        int i = wtb.G6;
        uub.U(vnVar, i, stbVar);
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        vnVar.setEllipsizeByGradient(true);
        vn vnVar2 = new vn(context, false, false, false);
        this.d = vnVar2;
        uub.U(vnVar2, wtb.y6, stbVar);
        vnVar2.setTextSize(pl.M(15.0f));
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        vn vnVar3 = new vn(context, false, false, false);
        this.b = vnVar3;
        vnVar3.setTextSize(pl.M(15.0f));
        vnVar3.setPadding(pl.M(20.0f), 0, 0, 0);
        uub.U(vnVar3, i, stbVar);
        vnVar3.setTypeface(pl.o());
        vnVar3.setGravity(17);
        addView(vnVar3, sye.p(66, -2, 0.0f, 16));
        addView(bf0Var, sye.p(32, 32, 0.0f, 16));
        addView(vnVar, sye.p(0, -2, 1.0f, 16));
        addView(vnVar2, sye.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        vn vnVar = this.b;
        if (z && i <= 3) {
            if (i == 1) {
                vnVar.c(tx3.o("🥇", vnVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 2) {
                vnVar.c(tx3.o("🥈", vnVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 3) {
                vnVar.c(tx3.o("🥉", vnVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else {
                return;
            }
        }
        if (i >= 10000) {
            vnVar.setTextSize(pl.M(12.0f));
        } else if (i >= 1000) {
            vnVar.setTextSize(pl.M(14.0f));
        } else {
            vnVar.setTextSize(pl.M(15.0f));
        }
        vnVar.c(Integer.toString(i), z2, true);
    }

    public final void b(TLRPC.User user) {
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.q(user);
        bf0 bf0Var = this.a;
        bf0Var.g(user, pc0Var);
        bf0Var.setRoundRadius(pl.M(16.0f));
        this.c.setText(mhc.r(user));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.b.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(pl.M(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - pl.M(16.0f), getMeasuredHeight(), wtb.j0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.e().b(this, es7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.e().n(this, es7.l4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(52.0f), 1073741824));
    }
}
