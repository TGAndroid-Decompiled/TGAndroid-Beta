package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class qz extends LinearLayout implements as7 {
    public final af0 a;
    public final un b;
    public final un c;
    public final un d;
    public final mo2[] e;
    public boolean f;

    public qz(Context context, stb stbVar) {
        super(context);
        this.e = new mo2[1];
        setOrientation(0);
        un unVar = new un(context, false, false, false);
        this.c = unVar;
        int i = xtb.G6;
        vub.U(unVar, i, stbVar);
        unVar.setTextSize(ol.M(15.0f));
        unVar.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        unVar.setEllipsizeByGradient(true);
        un unVar2 = new un(context, false, false, false);
        this.d = unVar2;
        vub.U(unVar2, xtb.y6, stbVar);
        unVar2.setTextSize(ol.M(15.0f));
        af0 af0Var = new af0(context);
        this.a = af0Var;
        un unVar3 = new un(context, false, false, false);
        this.b = unVar3;
        unVar3.setTextSize(ol.M(15.0f));
        unVar3.setPadding(ol.M(20.0f), 0, 0, 0);
        vub.U(unVar3, i, stbVar);
        unVar3.setTypeface(ol.o());
        unVar3.setGravity(17);
        addView(unVar3, tye.p(66, -2, 0.0f, 16));
        addView(af0Var, tye.p(32, 32, 0.0f, 16));
        addView(unVar, tye.p(0, -2, 1.0f, 16));
        addView(unVar2, tye.q(-2, -2, 0.0f, 16, 0, 0, 20, 0));
    }

    public final void a(int i, boolean z, boolean z2) {
        un unVar = this.b;
        if (z && i <= 3) {
            if (i == 1) {
                unVar.c(sx3.o("🥇", unVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 2) {
                unVar.c(sx3.o("🥈", unVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else if (i == 3) {
                unVar.c(sx3.o("🥉", unVar.getPaint().getFontMetricsInt(), 20, null), z2, true);
                return;
            } else {
                return;
            }
        }
        if (i >= 10000) {
            unVar.setTextSize(ol.M(12.0f));
        } else if (i >= 1000) {
            unVar.setTextSize(ol.M(14.0f));
        } else {
            unVar.setTextSize(ol.M(15.0f));
        }
        unVar.c(Integer.toString(i), z2, true);
    }

    public final void b(TLRPC.User user) {
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.q(user);
        af0 af0Var = this.a;
        af0Var.g(user, oc0Var);
        af0Var.setRoundRadius(ol.M(16.0f));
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
            canvas.drawLine(ol.M(112.0f), getMeasuredHeight() - 1, getMeasuredWidth() - ol.M(16.0f), getMeasuredHeight(), xtb.j0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(52.0f), 1073741824));
    }
}
