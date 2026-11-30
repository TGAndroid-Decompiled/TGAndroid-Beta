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
public final class i9 extends FrameLayout implements hqb {
    public final d51 a;
    public final hn b;
    public final hn c;
    public final hw4 d;
    public final Paint e;
    public final ky2 f;
    public final fn2 h;
    public final fn2[] n;

    public i9(Context context, hw4 hw4Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new ky2(new m0(this, (byte) 3));
        this.h = new fn2(2131231122, 0);
        this.n = new fn2[1];
        this.d = hw4Var;
        setPadding(gl.M(14.0f), gl.M(9.0f), gl.M(14.0f), gl.M(9.0f));
        paint.setShadowLayer(gl.M(1.0f), 0.0f, 0.0f, 536870912);
        paint.setColor(pqb.w0(null, pqb.d6, false));
        d51 d51Var = new d51(null, context, true);
        this.a = d51Var;
        gn gnVar = d51Var.d;
        gnVar.E = false;
        gnVar.F = true;
        gnVar.G = true;
        gnVar.H = true;
        gnVar.I = false;
        ?? imageView = new ImageView(context);
        hn hnVar = new hn(context, false, false, false);
        this.b = hnVar;
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setTypeface(gl.o());
        nrb.U(hnVar, pqb.G6, null);
        hn hnVar2 = new hn(context, false, false, false);
        this.c = hnVar2;
        hnVar2.setTextSize(gl.M(12.0f));
        TLRPC.Document document = hw4Var.d.sticker;
        if (document != null) {
            imageView.g(44, 44, document);
        }
        addView(hnVar, que.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(hnVar2, que.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView((View) imageView, que.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(d51Var, que.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = gl.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) sc6.M0(2131750368, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        hw4 hw4Var = this.d;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = hw4Var.f;
        if (tL_starGiftAuctionState != null) {
            this.b.c(sc6.a0(null, null, 2131750367, sc6.E(tL_starGiftAuctionState.current_round, ','), sc6.E(hw4Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(sc6.E(hw4Var.e.bid_amount, ','));
        int d = hw4Var.d();
        fn2[] fn2VarArr = this.n;
        hn hnVar = this.c;
        if (d != 2 && d != 3) {
            hnVar.c(b2b.a1(false, gl.T2(sc6.a0(null, null, 2131750370, concat, Integer.valueOf(hw4Var.i))), 0.66f, fn2VarArr), z, true);
            nrb.U(hnVar, pqb.G6, null);
            return;
        }
        hnVar.c(b2b.a1(false, gl.T2(sc6.a0(null, null, 2131750369, concat)), 0.66f, fn2VarArr), z, true);
        nrb.U(hnVar, pqb.q7, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRoundRect(gl.M(14.0f), gl.M(9.0f), getMeasuredWidth() - gl.M(14.0f), getMeasuredHeight() - gl.M(9.0f), gl.M(8.0f), gl.M(8.0f), this.e);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(146.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.e.setColor(pqb.w0(null, pqb.d6, false));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
