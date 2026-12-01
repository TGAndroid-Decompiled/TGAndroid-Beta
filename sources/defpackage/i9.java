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
public final class i9 extends FrameLayout implements vsb {
    public final o51 a;
    public final hn b;
    public final hn c;
    public final zx4 d;
    public final Paint e;
    public final fz2 f;
    public final zn2 h;
    public final zn2[] n;

    public i9(Context context, zx4 zx4Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new fz2(new m0(this, (byte) 3));
        this.h = new zn2(2131231122, 0);
        this.n = new zn2[1];
        this.d = zx4Var;
        setPadding(gl.M(14.0f), gl.M(9.0f), gl.M(14.0f), gl.M(9.0f));
        paint.setShadowLayer(gl.M(1.0f), 0.0f, 0.0f, 536870912);
        paint.setColor(ctb.w0(null, ctb.d6, false));
        o51 o51Var = new o51(null, context, true);
        this.a = o51Var;
        gn gnVar = o51Var.d;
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
        aub.U(hnVar, ctb.G6, null);
        hn hnVar2 = new hn(context, false, false, false);
        this.c = hnVar2;
        hnVar2.setTextSize(gl.M(12.0f));
        TLRPC.Document document = zx4Var.d.sticker;
        if (document != null) {
            imageView.g(44, 44, document);
        }
        addView(hnVar, uxe.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(hnVar2, uxe.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView((View) imageView, uxe.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(o51Var, uxe.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = gl.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) ve6.M0(2131750368, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        zx4 zx4Var = this.d;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = zx4Var.f;
        if (tL_starGiftAuctionState != null) {
            this.b.c(ve6.a0(null, null, 2131750367, ve6.E(tL_starGiftAuctionState.current_round, ','), ve6.E(zx4Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(ve6.E(zx4Var.e.bid_amount, ','));
        int d = zx4Var.d();
        zn2[] zn2VarArr = this.n;
        hn hnVar = this.c;
        if (d != 2 && d != 3) {
            hnVar.c(l4b.a1(false, gl.T2(ve6.a0(null, null, 2131750370, concat, Integer.valueOf(zx4Var.i))), 0.66f, zn2VarArr), z, true);
            aub.U(hnVar, ctb.G6, null);
            return;
        }
        hnVar.c(l4b.a1(false, gl.T2(ve6.a0(null, null, 2131750369, concat)), 0.66f, zn2VarArr), z, true);
        aub.U(hnVar, ctb.q7, null);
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
            this.e.setColor(ctb.w0(null, ctb.d6, false));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
