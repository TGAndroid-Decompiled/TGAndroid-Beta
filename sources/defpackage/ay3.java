package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
public final class ay3 extends zx3 {
    public Drawable i;
    public Drawable j;
    public StaticLayout k;
    public float l;
    public float m;
    public Paint n;
    public final dy3 o;

    public ay3(dy3 dy3Var, int i, int i2, String str) {
        super(dy3Var);
        float f;
        this.o = dy3Var;
        this.a = i;
        Drawable mutate = dy3Var.getContext().getResources().getDrawable(i2).mutate();
        this.i = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        String upperCase = str.toUpperCase();
        TextPaint textPaint = dy3Var.b;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(upperCase, textPaint, hm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.k = staticLayout;
        if (staticLayout.getLineCount() > 0) {
            f = this.k.getLineWidth(0);
        } else {
            f = 0.0f;
        }
        this.l = f;
        this.m = this.k.getLineCount() > 0 ? this.k.getLineLeft(0) : 0.0f;
        this.b = hm.N(45.6f) + this.l;
        this.c = hm.N(36.0f);
    }

    @Override
    public final void a(Canvas canvas, float f, float f2) {
        RectF rectF = this.f;
        rectF.set(f, f2, this.b + f, this.c + f2);
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.drawRoundRect(rectF, hm.L(8.0f), hm.L(8.0f), this.o.a);
        if (this.j != null) {
            canvas.saveLayerAlpha(rectF, 255, 31);
        }
        Drawable drawable = this.i;
        int i = 0;
        qw3 qw3Var = drawable;
        if (drawable == null) {
            qw3 f3 = uw3.f(null);
            this.i = f3;
            boolean A = um8.A(f3);
            qw3Var = f3;
            if (A) {
                f3.a = false;
                qw3Var = f3;
            }
        }
        if (qw3Var != null) {
            float L = hm.L(24.0f) / 2;
            this.i.setBounds((int) ((rectF.left + hm.L(18.0f)) - L), (int) (((this.c / 2.0f) + rectF.top) - L), (int) (rectF.left + hm.L(18.0f) + L), (int) ((this.c / 2.0f) + rectF.top + L));
            this.i.draw(canvas);
        }
        if (this.j != null) {
            RectF rectF2 = hm.P;
            rectF2.set(rectF.left + hm.L(18.55f), ((rectF.top + this.c) - hm.L(5.0f)) - hm.L(12.55f), rectF.left + hm.L(29.45f), rectF.left + hm.L(31.0f));
            canvas.drawRoundRect(rectF2, hm.L(6.0f), hm.L(6.0f), this.n);
            this.j.setBounds((int) (rectF.left + hm.L(18.0f)), (int) (((rectF.top + this.c) - hm.L(5.0f)) - hm.L(12.0f)), (int) (rectF.left + hm.L(30.0f)), (int) ((rectF.top + this.c) - hm.L(5.0f)));
            this.j.draw(canvas);
            canvas.restore();
        }
        float f4 = rectF.left;
        if (this.i != null) {
            i = 28;
        }
        mk9.n(this.k.getHeight(), 2.0f, (this.c / 2.0f) + rectF.top, (f4 + hm.L(6 + i)) - this.m, canvas);
        this.k.draw(canvas);
        canvas.restore();
    }

    public ay3(dy3 dy3Var, CharSequence charSequence) {
        super(dy3Var);
        this.o = dy3Var;
        this.a = (byte) 5;
        TextPaint textPaint = dy3Var.b;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint, hm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.k = staticLayout;
        this.l = staticLayout.getLineCount() > 0 ? this.k.getLineWidth(0) : 0.0f;
        this.m = this.k.getLineCount() > 0 ? this.k.getLineLeft(0) : 0.0f;
        this.b = hm.N(12.0f) + this.l;
        this.c = hm.N(36.0f);
    }
}
