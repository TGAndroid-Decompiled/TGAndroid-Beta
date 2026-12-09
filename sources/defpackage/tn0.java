package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import android.util.Pair;
public final class tn0 extends ReplacementSpan {
    public final Drawable a;
    public final Drawable b;
    public boolean c;
    public boolean d;
    public final ho e;
    public final TextPaint f;
    public final int h;

    public tn0(vd2 vd2Var, TextPaint textPaint, int i) {
        this.f = textPaint;
        ho hoVar = new ho(false, false, true);
        this.e = hoVar;
        hoVar.n(0.3f, 250L, t63.h);
        hoVar.setCallback(vd2Var);
        hoVar.w(bm.M(11.5f));
        hoVar.x(bm.o());
        hoVar.t("", true, true);
        hoVar.b = 17;
        Drawable mutate = vd2Var.getContext().getDrawable(2131231938).mutate();
        this.a = mutate;
        Drawable mutate2 = vd2Var.getContext().getDrawable(2131231939).mutate();
        this.b = mutate2;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
        this.h = i;
        hoVar.t(i > 1 ? String.valueOf(i) : "", false, true);
    }

    public static Pair a(vd2 vd2Var, TextPaint textPaint, int i) {
        SpannableString spannableString = new SpannableString("d");
        tn0 tn0Var = new tn0(vd2Var, textPaint, i);
        spannableString.setSpan(tn0Var, 0, 1, 33);
        return new Pair(spannableString, tn0Var);
    }

    public final int b() {
        int i;
        if (this.d) {
            i = 8;
        } else {
            i = 0;
        }
        return (int) (this.e.e() + bm.M(i + 16));
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int i6;
        TextPaint textPaint = this.f;
        int color = textPaint.getColor();
        ho hoVar = this.e;
        TextPaint textPaint2 = hoVar.a;
        TextPaint textPaint3 = hoVar.a;
        int color2 = textPaint2.getColor();
        Drawable drawable = this.b;
        Drawable drawable2 = this.a;
        if (color != color2) {
            hoVar.u(textPaint.getColor());
            int color3 = textPaint3.getColor();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable2.setColorFilter(new PorterDuffColorFilter(color3, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(textPaint3.getColor(), mode));
        }
        canvas.save();
        if (this.d && !this.c) {
            i6 = bm.M(8.0f);
        } else {
            i6 = 0;
        }
        canvas.translate(f + i6, -bm.M(0.2f));
        if (this.h == 1) {
            canvas.translate(bm.M(1.5f), 0.0f);
            drawable2.draw(canvas);
        } else {
            drawable.draw(canvas);
        }
        canvas.translate(bm.M(16.0f), 0.0f);
        Rect rect = bm.Q;
        rect.set(0, 0, (int) hoVar.c(), (int) hoVar.e);
        hoVar.setBounds(rect);
        hoVar.draw(canvas);
        canvas.restore();
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return b();
    }
}
