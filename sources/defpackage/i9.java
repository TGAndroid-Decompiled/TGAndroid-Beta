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
public final class i9 extends FrameLayout implements otb {
    public final a61 a;
    public final un b;
    public final un c;
    public final sy4 d;
    public final Paint e;
    public final yz2 f;
    public final mo2 h;
    public final mo2[] n;

    public i9(Context context, sy4 sy4Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new yz2(new m0(this, (byte) 3));
        this.h = new mo2(2131231122, 0);
        this.n = new mo2[1];
        this.d = sy4Var;
        setPadding(ol.M(14.0f), ol.M(9.0f), ol.M(14.0f), ol.M(9.0f));
        paint.setShadowLayer(ol.M(1.0f), 0.0f, 0.0f, 536870912);
        paint.setColor(wtb.w0(null, wtb.d6, false));
        a61 a61Var = new a61(null, context, true);
        this.a = a61Var;
        tn tnVar = a61Var.d;
        tnVar.E = false;
        tnVar.F = true;
        tnVar.G = true;
        tnVar.H = true;
        tnVar.I = false;
        ?? imageView = new ImageView(context);
        un unVar = new un(context, false, false, false);
        this.b = unVar;
        unVar.setTextSize(ol.M(14.0f));
        unVar.setTypeface(ol.o());
        uub.U(unVar, wtb.G6, null);
        un unVar2 = new un(context, false, false, false);
        this.c = unVar2;
        unVar2.setTextSize(ol.M(12.0f));
        TLRPC.Document document = sy4Var.d.sticker;
        if (document != null) {
            imageView.g(44, 44, document);
        }
        addView(unVar, sye.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(unVar2, sye.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView((View) imageView, sye.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(a61Var, sye.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = ol.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) of6.M0(2131750368, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        sy4 sy4Var = this.d;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = sy4Var.f;
        if (tL_starGiftAuctionState != null) {
            this.b.c(of6.a0(null, null, 2131750367, of6.E(tL_starGiftAuctionState.current_round, ','), of6.E(sy4Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(of6.E(sy4Var.e.bid_amount, ','));
        int d = sy4Var.d();
        mo2[] mo2VarArr = this.n;
        un unVar = this.c;
        if (d != 2 && d != 3) {
            unVar.c(e5b.b1(false, ol.T2(of6.a0(null, null, 2131750370, concat, Integer.valueOf(sy4Var.i))), 0.66f, mo2VarArr), z, true);
            uub.U(unVar, wtb.G6, null);
            return;
        }
        unVar.c(e5b.b1(false, ol.T2(of6.a0(null, null, 2131750369, concat)), 0.66f, mo2VarArr), z, true);
        uub.U(unVar, wtb.q7, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRoundRect(ol.M(14.0f), ol.M(9.0f), getMeasuredWidth() - ol.M(14.0f), getMeasuredHeight() - ol.M(9.0f), ol.M(8.0f), ol.M(8.0f), this.e);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(146.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.e.setColor(wtb.w0(null, wtb.d6, false));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
