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
public final class l9 extends FrameLayout implements hrd {
    public final z71 a;
    public final ip b;
    public final ip c;
    public final d55 d;
    public final Paint e;
    public final r23 f;
    public final hr2 h;
    public final hr2[] n;

    public l9(Context context, d55 d55Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new r23(new l0(this, (byte) 3));
        this.h = new hr2(2131231123, 0);
        this.n = new hr2[1];
        this.d = d55Var;
        setPadding(an.M(14.0f), an.M(9.0f), an.M(14.0f), an.M(9.0f));
        paint.setShadowLayer(an.M(1.0f), 0.0f, 0.0f, 536870912);
        paint.setColor(ord.v0(null, ord.X5, false));
        z71 z71Var = new z71(null, context, true);
        this.a = z71Var;
        hp hpVar = z71Var.d;
        hpVar.E = false;
        hpVar.F = true;
        hpVar.G = true;
        hpVar.H = true;
        hpVar.I = false;
        ?? imageView = new ImageView(context);
        ip ipVar = new ip(context, false, false, false);
        this.b = ipVar;
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setTypeface(an.o());
        qsd.U(ipVar, ord.A6, null);
        ip ipVar2 = new ip(context, false, false, false);
        this.c = ipVar2;
        ipVar2.setTextSize(an.M(12.0f));
        TLRPC.Document document = d55Var.d.sticker;
        if (document != null) {
            imageView.g(44, 44, document);
        }
        addView(ipVar, tzg.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(ipVar2, tzg.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView((View) imageView, tzg.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(z71Var, tzg.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = an.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) qo6.M0(2131750295, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        d55 d55Var = this.d;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = d55Var.f;
        if (tL_starGiftAuctionState != null) {
            this.b.c(qo6.a0(null, null, 2131750294, qo6.E(tL_starGiftAuctionState.current_round, ','), qo6.E(d55Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(qo6.E(d55Var.e.bid_amount, ','));
        int d = d55Var.d();
        hr2[] hr2VarArr = this.n;
        ip ipVar = this.c;
        if (d != 2 && d != 3) {
            ipVar.c(wib.j1(false, an.X2(qo6.a0(null, null, 2131750297, concat, Integer.valueOf(d55Var.i))), 0.66f, hr2VarArr), z, true);
            qsd.U(ipVar, ord.A6, null);
            return;
        }
        ipVar.c(wib.j1(false, an.X2(qo6.a0(null, null, 2131750296, concat)), 0.66f, hr2VarArr), z, true);
        qsd.U(ipVar, ord.k7, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRoundRect(an.M(14.0f), an.M(9.0f), getMeasuredWidth() - an.M(14.0f), getMeasuredHeight() - an.M(9.0f), an.M(8.0f), an.M(8.0f), this.e);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(146.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.e.setColor(ord.v0(null, ord.X5, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
