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
public final class l9 extends FrameLayout implements c6c {
    public final f71 a;
    public final ko b;
    public final ko c;
    public final e45 d;
    public final Paint e;
    public final x13 f;
    public final mq2 h;
    public final mq2[] n;

    public l9(Context context, e45 e45Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new x13(new l0(this, (byte) 3));
        this.h = new mq2(2131231122, 0);
        this.n = new mq2[1];
        this.d = e45Var;
        setPadding(cm.M(14.0f), cm.M(9.0f), cm.M(14.0f), cm.M(9.0f));
        paint.setShadowLayer(cm.M(1.0f), 0.0f, 0.0f, 536870912);
        paint.setColor(j6c.v0(null, j6c.X5, false));
        f71 f71Var = new f71(null, context, true);
        this.a = f71Var;
        jo joVar = f71Var.d;
        joVar.E = false;
        joVar.F = true;
        joVar.G = true;
        joVar.H = true;
        joVar.I = false;
        ?? imageView = new ImageView(context);
        ko koVar = new ko(context, false, false, false);
        this.b = koVar;
        koVar.setTextSize(cm.M(14.0f));
        koVar.setTypeface(cm.o());
        m7c.U(koVar, j6c.A6, null);
        ko koVar2 = new ko(context, false, false, false);
        this.c = koVar2;
        koVar2.setTextSize(cm.M(12.0f));
        TLRPC.Document document = e45Var.d.sticker;
        if (document != null) {
            imageView.g(44, 44, document);
        }
        addView(koVar, zdf.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(koVar2, zdf.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView((View) imageView, zdf.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(f71Var, zdf.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = cm.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) on6.M0(2131750342, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        e45 e45Var = this.d;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = e45Var.f;
        if (tL_starGiftAuctionState != null) {
            this.b.c(on6.a0(null, null, 2131750341, on6.E(tL_starGiftAuctionState.current_round, ','), on6.E(e45Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(on6.E(e45Var.e.bid_amount, ','));
        int d = e45Var.d();
        mq2[] mq2VarArr = this.n;
        ko koVar = this.c;
        if (d != 2 && d != 3) {
            koVar.c(fhb.j1(false, cm.V2(on6.a0(null, null, 2131750344, concat, Integer.valueOf(e45Var.i))), 0.66f, mq2VarArr), z, true);
            m7c.U(koVar, j6c.A6, null);
            return;
        }
        koVar.c(fhb.j1(false, cm.V2(on6.a0(null, null, 2131750343, concat)), 0.66f, mq2VarArr), z, true);
        m7c.U(koVar, j6c.k7, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRoundRect(cm.M(14.0f), cm.M(9.0f), getMeasuredWidth() - cm.M(14.0f), getMeasuredHeight() - cm.M(9.0f), cm.M(8.0f), cm.M(8.0f), this.e);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(146.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.e.setColor(j6c.v0(null, j6c.X5, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
