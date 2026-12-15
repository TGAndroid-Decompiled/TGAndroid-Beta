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
public final class l9 extends FrameLayout implements xxb {
    public final o61 a;
    public final jo b;
    public final jo c;
    public final b05 d;
    public final Paint e;
    public final s03 f;
    public final ip2 h;
    public final ip2[] n;

    public l9(Context context, b05 b05Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new s03(new m0(this, (byte) 3));
        this.h = new ip2(2131231122, 0);
        this.n = new ip2[1];
        this.d = b05Var;
        setPadding(bm.M(14.0f), bm.M(9.0f), bm.M(14.0f), bm.M(9.0f));
        paint.setShadowLayer(bm.M(1.0f), 0.0f, 0.0f, 536870912);
        paint.setColor(eyb.v0(null, eyb.X5, false));
        o61 o61Var = new o61(null, context, true);
        this.a = o61Var;
        io ioVar = o61Var.d;
        ioVar.E = false;
        ioVar.F = true;
        ioVar.G = true;
        ioVar.H = true;
        ioVar.I = false;
        ?? imageView = new ImageView(context);
        jo joVar = new jo(context, false, false, false);
        this.b = joVar;
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        gzb.U(joVar, eyb.A6, null);
        jo joVar2 = new jo(context, false, false, false);
        this.c = joVar2;
        joVar2.setTextSize(bm.M(12.0f));
        TLRPC.Document document = b05Var.d.sticker;
        if (document != null) {
            imageView.g(44, 44, document);
        }
        addView(joVar, j3f.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(joVar2, j3f.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView((View) imageView, j3f.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(o61Var, j3f.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = bm.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) ii6.M0(2131750366, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        b05 b05Var = this.d;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = b05Var.f;
        if (tL_starGiftAuctionState != null) {
            this.b.c(ii6.a0(null, null, 2131750365, ii6.E(tL_starGiftAuctionState.current_round, ','), ii6.E(b05Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(ii6.E(b05Var.e.bid_amount, ','));
        int d = b05Var.d();
        ip2[] ip2VarArr = this.n;
        jo joVar = this.c;
        if (d != 2 && d != 3) {
            joVar.c(k9b.c1(false, bm.V2(ii6.a0(null, null, 2131750368, concat, Integer.valueOf(b05Var.i))), 0.66f, ip2VarArr), z, true);
            gzb.U(joVar, eyb.A6, null);
            return;
        }
        joVar.c(k9b.c1(false, bm.V2(ii6.a0(null, null, 2131750367, concat)), 0.66f, ip2VarArr), z, true);
        gzb.U(joVar, eyb.k7, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRoundRect(bm.M(14.0f), bm.M(9.0f), getMeasuredWidth() - bm.M(14.0f), getMeasuredHeight() - bm.M(9.0f), bm.M(8.0f), bm.M(8.0f), this.e);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(146.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.e.setColor(eyb.v0(null, eyb.X5, false));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
