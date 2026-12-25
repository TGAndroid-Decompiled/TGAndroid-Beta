package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class l9 extends FrameLayout implements w6c {
    public final d81 a;
    public final kp b;
    public final kp c;
    public final g55 d;
    public final Paint e;
    public final x23 f;
    public final nr2 h;
    public final nr2[] n;

    public l9(Context context, g55 g55Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new x23(new l0(this, (byte) 3));
        this.h = new nr2(2131231123, 0);
        this.n = new nr2[1];
        this.d = g55Var;
        setPadding(cn.M(14.0f), cn.M(9.0f), cn.M(14.0f), cn.M(9.0f));
        paint.setShadowLayer(cn.M(1.0f), 0.0f, 0.0f, 536870912);
        paint.setColor(d7c.v0(null, d7c.X5, false));
        d81 d81Var = new d81(null, context, true);
        this.a = d81Var;
        jp jpVar = d81Var.d;
        jpVar.E = false;
        jpVar.F = true;
        jpVar.G = true;
        jpVar.H = true;
        jpVar.I = false;
        ?? imageView = new ImageView(context);
        kp kpVar = new kp(context, false, false, false);
        this.b = kpVar;
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setTypeface(cn.o());
        f8c.U(kpVar, d7c.A6, null);
        kp kpVar2 = new kp(context, false, false, false);
        this.c = kpVar2;
        kpVar2.setTextSize(cn.M(12.0f));
        TLRPC.Document document = g55Var.d.sticker;
        if (document != null) {
            imageView.g(44, 44, document);
        }
        addView(kpVar, eff.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(kpVar2, eff.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView((View) imageView, eff.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(d81Var, eff.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = cn.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) uo6.M0(2131750295, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        g55 g55Var = this.d;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = g55Var.f;
        if (tL_starGiftAuctionState != null) {
            this.b.c(uo6.a0(null, null, 2131750294, uo6.E(tL_starGiftAuctionState.current_round, ','), uo6.E(g55Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(uo6.E(g55Var.e.bid_amount, ','));
        int d = g55Var.d();
        nr2[] nr2VarArr = this.n;
        kp kpVar = this.c;
        if (d != 2 && d != 3) {
            kpVar.c(eib.j1(false, cn.W2(uo6.a0(null, null, 2131750297, concat, Integer.valueOf(g55Var.i))), 0.66f, nr2VarArr), z, true);
            f8c.U(kpVar, d7c.A6, null);
            return;
        }
        kpVar.c(eib.j1(false, cn.W2(uo6.a0(null, null, 2131750296, concat)), 0.66f, nr2VarArr), z, true);
        f8c.U(kpVar, d7c.k7, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRoundRect(cn.M(14.0f), cn.M(9.0f), getMeasuredWidth() - cn.M(14.0f), getMeasuredHeight() - cn.M(9.0f), cn.M(8.0f), cn.M(8.0f), this.e);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(146.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.e.setColor(d7c.v0(null, d7c.X5, false));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
