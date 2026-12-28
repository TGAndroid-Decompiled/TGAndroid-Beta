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
public final class j9 extends FrameLayout implements tie {
    public final v61 a;
    public final vo b;
    public final vo c;
    public final c15 d;
    public final Paint e;
    public final wz2 f;
    public final so2 h;
    public final so2[] n;

    public j9(Context context, c15 c15Var) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new wz2(new l0(this, (byte) 3));
        this.h = new so2(2131231123, 0);
        this.n = new so2[1];
        this.d = c15Var;
        setPadding(nm.M(14.0f), nm.M(9.0f), nm.M(14.0f), nm.M(9.0f));
        paint.setShadowLayer(nm.M(1.0f), 0.0f, 0.0f, 536870912);
        paint.setColor(aje.v0(null, aje.X5, false));
        v61 v61Var = new v61(null, context, true);
        this.a = v61Var;
        uo uoVar = v61Var.d;
        uoVar.E = false;
        uoVar.F = true;
        uoVar.G = true;
        uoVar.H = true;
        uoVar.I = false;
        ?? imageView = new ImageView(context);
        vo voVar = new vo(context, false, false, false);
        this.b = voVar;
        voVar.setTextSize(nm.M(14.0f));
        voVar.setTypeface(nm.o());
        cke.U(voVar, aje.A6, null);
        vo voVar2 = new vo(context, false, false, false);
        this.c = voVar2;
        voVar2.setTextSize(nm.M(12.0f));
        TLRPC.Document document = c15Var.d.sticker;
        if (document != null) {
            imageView.g(44, 44, document);
        }
        addView(voVar, nqh.d(-1, 18.0f, 51, 64.0f, 15.0f, 15.0f, 0.0f));
        addView(voVar2, nqh.d(-1, 17.0f, 51, 64.0f, 34.0f, 15.0f, 0.0f));
        addView((View) imageView, nqh.d(44, 44.0f, 51, 14.0f, 11.0f, 0.0f, 0.0f));
        addView(v61Var, nqh.d(-1, 44.0f, 80, 15.0f, 0.0f, 15.0f, 15.0f));
        b(false);
    }

    public final void a(long j, boolean z) {
        String i0 = nm.i0((int) j, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(this.h, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) ki6.M0(2131750295, null));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) i0);
        this.a.i(spannableStringBuilder, z, true);
    }

    public final void b(boolean z) {
        c15 c15Var = this.d;
        dqc dqcVar = c15Var.f;
        if (dqcVar != null) {
            this.b.c(ki6.a0(null, null, 2131750294, ki6.E(dqcVar.current_round, ','), ki6.E(c15Var.f.total_rounds, ',')), z, true);
        }
        String concat = "⭐️".concat(ki6.E(c15Var.e.bid_amount, ','));
        int d = c15Var.d();
        so2[] so2VarArr = this.n;
        vo voVar = this.c;
        if (d != 2 && d != 3) {
            voVar.c(s7b.j1(false, nm.X2(ki6.a0(null, null, 2131750297, concat, Integer.valueOf(c15Var.i))), 0.66f, so2VarArr), z, true);
            cke.U(voVar, aje.A6, null);
            return;
        }
        voVar.c(s7b.j1(false, nm.X2(ki6.a0(null, null, 2131750296, concat)), 0.66f, so2VarArr), z, true);
        cke.U(voVar, aje.k7, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRoundRect(nm.M(14.0f), nm.M(9.0f), getMeasuredWidth() - nm.M(14.0f), getMeasuredHeight() - nm.M(9.0f), nm.M(8.0f), nm.M(8.0f), this.e);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(146.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.e.setColor(aje.v0(null, aje.X5, false));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
