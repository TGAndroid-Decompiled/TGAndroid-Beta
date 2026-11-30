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
public final class i9 extends FrameLayout implements qrb {
    public final d51 a;
    public final in b;
    public final in c;
    public final cx4 d;
    public final Paint e;
    public final my2 f;
    public final gn2 h;
    public final gn2[] n;

    public i9(Context context, cx4 cx4Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new my2(new m0(this, (byte) 3));
        this.h = new gn2(2131231122, 0);
        this.n = new gn2[1];
        this.d = cx4Var;
        setPadding(hl.M(14.0f), hl.M(9.0f), hl.M(14.0f), hl.M(9.0f));
        paint.setShadowLayer(hl.M(1.0f), 0.0f, 0.0f, 536870912);
        paint.setColor(xrb.w0(null, xrb.d6, false));
        d51 d51Var = new d51(null, context, true);
        this.a = d51Var;
        hn hnVar = d51Var.d;
        hnVar.E = false;
        hnVar.F = true;
        hnVar.G = true;
        hnVar.H = true;
        hnVar.I = false;
        ?? imageView = new ImageView(context);
        in inVar = new in(context, false, false, false);
        this.b = inVar;
        inVar.setTextSize(hl.M(14.0f));
        inVar.setTypeface(hl.o());
        vsb.U(inVar, xrb.G6, null);
        in inVar2 = new in(context, false, false, false);
        this.c = inVar2;
        inVar2.setTextSize(hl.M(12.0f));
        TLRPC.Document document = cx4Var.d.sticker;
        if (document != null) {
            imageView.g(44, 44, document);
        }
        addView(inVar, rwe.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(inVar2, rwe.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView((View) imageView, rwe.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(d51Var, rwe.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = hl.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) xd6.M0(2131750368, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        cx4 cx4Var = this.d;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cx4Var.f;
        if (tL_starGiftAuctionState != null) {
            this.b.c(xd6.a0(null, null, 2131750367, xd6.E(tL_starGiftAuctionState.current_round, ','), xd6.E(cx4Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(xd6.E(cx4Var.e.bid_amount, ','));
        int d = cx4Var.d();
        gn2[] gn2VarArr = this.n;
        in inVar = this.c;
        if (d != 2 && d != 3) {
            inVar.c(h3b.a1(false, hl.T2(xd6.a0(null, null, 2131750370, concat, Integer.valueOf(cx4Var.i))), 0.66f, gn2VarArr), z, true);
            vsb.U(inVar, xrb.G6, null);
            return;
        }
        inVar.c(h3b.a1(false, hl.T2(xd6.a0(null, null, 2131750369, concat)), 0.66f, gn2VarArr), z, true);
        vsb.U(inVar, xrb.q7, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRoundRect(hl.M(14.0f), hl.M(9.0f), getMeasuredWidth() - hl.M(14.0f), getMeasuredHeight() - hl.M(9.0f), hl.M(8.0f), hl.M(8.0f), this.e);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(146.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.e.setColor(xrb.w0(null, xrb.d6, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
