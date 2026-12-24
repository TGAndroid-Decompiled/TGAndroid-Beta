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
public final class l9 extends FrameLayout implements e8c {
    public final f81 a;
    public final kp b;
    public final kp c;
    public final i55 d;
    public final Paint e;
    public final z23 f;
    public final pr2 h;
    public final pr2[] n;

    public l9(Context context, i55 i55Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new z23(new l0(this, (byte) 3));
        this.h = new pr2(2131231123, 0);
        this.n = new pr2[1];
        this.d = i55Var;
        setPadding(cn.M(14.0f), cn.M(9.0f), cn.M(14.0f), cn.M(9.0f));
        paint.setShadowLayer(cn.M(1.0f), 0.0f, 0.0f, 536870912);
        paint.setColor(l8c.v0(null, l8c.X5, false));
        f81 f81Var = new f81(null, context, true);
        this.a = f81Var;
        jp jpVar = f81Var.d;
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
        n9c.U(kpVar, l8c.A6, null);
        kp kpVar2 = new kp(context, false, false, false);
        this.c = kpVar2;
        kpVar2.setTextSize(cn.M(12.0f));
        TLRPC.Document document = i55Var.d.sticker;
        if (document != null) {
            imageView.g(44, 44, document);
        }
        addView(kpVar, mgf.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(kpVar2, mgf.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView((View) imageView, mgf.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(f81Var, mgf.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = cn.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) xo6.M0(2131750296, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        i55 i55Var = this.d;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = i55Var.f;
        if (tL_starGiftAuctionState != null) {
            this.b.c(xo6.a0(null, null, 2131750295, xo6.E(tL_starGiftAuctionState.current_round, ','), xo6.E(i55Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(xo6.E(i55Var.e.bid_amount, ','));
        int d = i55Var.d();
        pr2[] pr2VarArr = this.n;
        kp kpVar = this.c;
        if (d != 2 && d != 3) {
            kpVar.c(djb.j1(false, cn.W2(xo6.a0(null, null, 2131750298, concat, Integer.valueOf(i55Var.i))), 0.66f, pr2VarArr), z, true);
            n9c.U(kpVar, l8c.A6, null);
            return;
        }
        kpVar.c(djb.j1(false, cn.W2(xo6.a0(null, null, 2131750297, concat)), 0.66f, pr2VarArr), z, true);
        n9c.U(kpVar, l8c.k7, null);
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
            this.e.setColor(l8c.v0(null, l8c.X5, false));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
