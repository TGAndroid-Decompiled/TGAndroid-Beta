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
public final class k9 extends FrameLayout implements bwb {
    public final l61 a;
    public final io b;
    public final io c;
    public final kz4 d;
    public final Paint e;
    public final f03 f;
    public final wo2 h;
    public final wo2[] n;

    public k9(Context context, kz4 kz4Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new f03(new m0(this, (byte) 3));
        this.h = new wo2(2131231122, 0);
        this.n = new wo2[1];
        this.d = kz4Var;
        setPadding(am.M(14.0f), am.M(9.0f), am.M(14.0f), am.M(9.0f));
        paint.setShadowLayer(am.M(1.0f), 0.0f, 0.0f, 536870912);
        paint.setColor(jwb.x0(null, jwb.d6, false));
        l61 l61Var = new l61(null, context, true);
        this.a = l61Var;
        ho hoVar = l61Var.d;
        hoVar.E = false;
        hoVar.F = true;
        hoVar.G = true;
        hoVar.H = true;
        hoVar.I = false;
        ?? imageView = new ImageView(context);
        io ioVar = new io(context, false, false, false);
        this.b = ioVar;
        ioVar.setTextSize(am.M(14.0f));
        ioVar.setTypeface(am.o());
        hxb.U(ioVar, jwb.G6, null);
        io ioVar2 = new io(context, false, false, false);
        this.c = ioVar2;
        ioVar2.setTextSize(am.M(12.0f));
        TLRPC.Document document = kz4Var.d.sticker;
        if (document != null) {
            imageView.g(44, 44, document);
        }
        addView(ioVar, b1f.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(ioVar2, b1f.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView((View) imageView, b1f.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(l61Var, b1f.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = am.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) jh6.M0(2131750370, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        kz4 kz4Var = this.d;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = kz4Var.f;
        if (tL_starGiftAuctionState != null) {
            this.b.c(jh6.a0(null, null, 2131750369, jh6.E(tL_starGiftAuctionState.current_round, ','), jh6.E(kz4Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(jh6.E(kz4Var.e.bid_amount, ','));
        int d = kz4Var.d();
        wo2[] wo2VarArr = this.n;
        io ioVar = this.c;
        if (d != 2 && d != 3) {
            ioVar.c(t7b.c1(false, am.V2(jh6.a0(null, null, 2131750372, concat, Integer.valueOf(kz4Var.i))), 0.66f, wo2VarArr), z, true);
            hxb.U(ioVar, jwb.G6, null);
            return;
        }
        ioVar.c(t7b.c1(false, am.V2(jh6.a0(null, null, 2131750371, concat)), 0.66f, wo2VarArr), z, true);
        hxb.U(ioVar, jwb.q7, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRoundRect(am.M(14.0f), am.M(9.0f), getMeasuredWidth() - am.M(14.0f), getMeasuredHeight() - am.M(9.0f), am.M(8.0f), am.M(8.0f), this.e);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(146.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.e.setColor(jwb.x0(null, jwb.d6, false));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
