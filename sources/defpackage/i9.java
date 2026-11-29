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
public final class i9 extends FrameLayout implements tqb {
    public final c61 a;
    public final jo b;
    public final jo c;
    public final cx4 d;
    public final Paint e;
    public final hz2 f;
    public final do2 h;
    public final do2[] n;

    public i9(Context context, cx4 cx4Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new hz2(new m0(this, (byte) 3));
        this.h = new do2(2131231120, 0);
        this.n = new do2[1];
        this.d = cx4Var;
        setPadding(hm.L(14.0f), hm.L(9.0f), hm.L(14.0f), hm.L(9.0f));
        paint.setShadowLayer(hm.L(1.0f), 0.0f, 0.0f, 536870912);
        paint.setColor(brb.w0(null, brb.d6, false));
        c61 c61Var = new c61(null, context, true);
        this.a = c61Var;
        io ioVar = c61Var.d;
        ioVar.E = false;
        ioVar.F = true;
        ioVar.G = true;
        ioVar.H = true;
        ioVar.I = false;
        ?? imageView = new ImageView(context);
        jo joVar = new jo(context, false, false, false);
        this.b = joVar;
        joVar.setTextSize(hm.L(14.0f));
        joVar.setTypeface(hm.o());
        asb.U(joVar, brb.G6, null);
        jo joVar2 = new jo(context, false, false, false);
        this.c = joVar2;
        joVar2.setTextSize(hm.L(12.0f));
        TLRPC.Document document = cx4Var.d.sticker;
        if (document != null) {
            imageView.g(44, 44, document);
        }
        addView(joVar, dve.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(joVar2, dve.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView((View) imageView, dve.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(c61Var, dve.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String h0 = hm.h0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) nd6.M0(2131750344, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) h0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        cx4 cx4Var = this.d;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cx4Var.f;
        if (tL_starGiftAuctionState != null) {
            this.b.c(nd6.a0(null, null, 2131750343, nd6.E(tL_starGiftAuctionState.current_round, ','), nd6.E(cx4Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(nd6.E(cx4Var.e.bid_amount, ','));
        int d = cx4Var.d();
        do2[] do2VarArr = this.n;
        jo joVar = this.c;
        if (d != 2 && d != 3) {
            joVar.c(h2b.b1(false, hm.S2(nd6.a0(null, null, 2131750346, concat, Integer.valueOf(cx4Var.i))), 0.66f, do2VarArr), z, true);
            asb.U(joVar, brb.G6, null);
            return;
        }
        joVar.c(h2b.b1(false, hm.S2(nd6.a0(null, null, 2131750345, concat)), 0.66f, do2VarArr), z, true);
        asb.U(joVar, brb.q7, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRoundRect(hm.L(14.0f), hm.L(9.0f), getMeasuredWidth() - hm.L(14.0f), getMeasuredHeight() - hm.L(9.0f), hm.L(8.0f), hm.L(8.0f), this.e);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(146.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.e.setColor(brb.w0(null, brb.d6, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
