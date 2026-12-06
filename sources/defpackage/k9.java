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
public final class k9 extends FrameLayout implements kvb {
    public final g61 a;
    public final ao b;
    public final ao c;
    public final iz4 d;
    public final Paint e;
    public final d03 f;
    public final ro2 h;
    public final ro2[] n;

    public k9(Context context, iz4 iz4Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new d03(new m0(this, (byte) 3));
        this.h = new ro2(2131231122, 0);
        this.n = new ro2[1];
        this.d = iz4Var;
        setPadding(ul.M(14.0f), ul.M(9.0f), ul.M(14.0f), ul.M(9.0f));
        paint.setShadowLayer(ul.M(1.0f), 0.0f, 0.0f, 536870912);
        paint.setColor(svb.x0(null, svb.d6, false));
        g61 g61Var = new g61(null, context, true);
        this.a = g61Var;
        zn znVar = g61Var.d;
        znVar.E = false;
        znVar.F = true;
        znVar.G = true;
        znVar.H = true;
        znVar.I = false;
        ?? imageView = new ImageView(context);
        ao aoVar = new ao(context, false, false, false);
        this.b = aoVar;
        aoVar.setTextSize(ul.M(14.0f));
        aoVar.setTypeface(ul.o());
        qwb.U(aoVar, svb.G6, null);
        ao aoVar2 = new ao(context, false, false, false);
        this.c = aoVar2;
        aoVar2.setTextSize(ul.M(12.0f));
        TLRPC.Document document = iz4Var.d.sticker;
        if (document != null) {
            imageView.g(44, 44, document);
        }
        addView(aoVar, n0f.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(aoVar2, n0f.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView((View) imageView, n0f.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(g61Var, n0f.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = ul.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) fg6.M0(2131750369, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        iz4 iz4Var = this.d;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = iz4Var.f;
        if (tL_starGiftAuctionState != null) {
            this.b.c(fg6.a0(null, null, 2131750368, fg6.E(tL_starGiftAuctionState.current_round, ','), fg6.E(iz4Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(fg6.E(iz4Var.e.bid_amount, ','));
        int d = iz4Var.d();
        ro2[] ro2VarArr = this.n;
        ao aoVar = this.c;
        if (d != 2 && d != 3) {
            aoVar.c(c7b.b1(false, ul.U2(fg6.a0(null, null, 2131750371, concat, Integer.valueOf(iz4Var.i))), 0.66f, ro2VarArr), z, true);
            qwb.U(aoVar, svb.G6, null);
            return;
        }
        aoVar.c(c7b.b1(false, ul.U2(fg6.a0(null, null, 2131750370, concat)), 0.66f, ro2VarArr), z, true);
        qwb.U(aoVar, svb.q7, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRoundRect(ul.M(14.0f), ul.M(9.0f), getMeasuredWidth() - ul.M(14.0f), getMeasuredHeight() - ul.M(9.0f), ul.M(8.0f), ul.M(8.0f), this.e);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(146.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.e.setColor(svb.x0(null, svb.d6, false));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
