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
public final class kp0 extends ReplacementSpan {
    public final Drawable a;
    public final Drawable b;
    public boolean c;
    public boolean d;
    public final jp e;
    public final TextPaint f;
    public final int h;

    public kp0(dg2 dg2Var, TextPaint textPaint, int i) {
        this.f = textPaint;
        jp jpVar = new jp(false, false, true);
        this.e = jpVar;
        jpVar.n(0.3f, 250L, k93.h);
        jpVar.setCallback(dg2Var);
        jpVar.w(cn.M(11.5f));
        jpVar.x(cn.o());
        jpVar.t("", true, true);
        jpVar.b = 17;
        Drawable mutate = dg2Var.getContext().getDrawable(2131231943).mutate();
        this.a = mutate;
        Drawable mutate2 = dg2Var.getContext().getDrawable(2131231944).mutate();
        this.b = mutate2;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
        this.h = i;
        jpVar.t(i > 1 ? String.valueOf(i) : "", false, true);
    }

    public static Pair a(dg2 dg2Var, TextPaint textPaint, int i) {
        SpannableString spannableString = new SpannableString("d");
        kp0 kp0Var = new kp0(dg2Var, textPaint, i);
        spannableString.setSpan(kp0Var, 0, 1, 33);
        return new Pair(spannableString, kp0Var);
    }

    public final int b() {
        int i;
        if (this.d) {
            i = 8;
        } else {
            i = 0;
        }
        return (int) (this.e.e() + cn.M(i + 16));
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int i6;
        TextPaint textPaint = this.f;
        int color = textPaint.getColor();
        jp jpVar = this.e;
        TextPaint textPaint2 = jpVar.a;
        TextPaint textPaint3 = jpVar.a;
        int color2 = textPaint2.getColor();
        Drawable drawable = this.b;
        Drawable drawable2 = this.a;
        if (color != color2) {
            jpVar.u(textPaint.getColor());
            int color3 = textPaint3.getColor();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable2.setColorFilter(new PorterDuffColorFilter(color3, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(textPaint3.getColor(), mode));
        }
        canvas.save();
        if (this.d && !this.c) {
            i6 = cn.M(8.0f);
        } else {
            i6 = 0;
        }
        canvas.translate(f + i6, -cn.M(0.2f));
        if (this.h == 1) {
            canvas.translate(cn.M(1.5f), 0.0f);
            drawable2.draw(canvas);
        } else {
            drawable.draw(canvas);
        }
        canvas.translate(cn.M(16.0f), 0.0f);
        Rect rect = cn.Q;
        rect.set(0, 0, (int) jpVar.c(), (int) jpVar.e);
        jpVar.setBounds(rect);
        jpVar.draw(canvas);
        canvas.restore();
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return b();
    }
}
