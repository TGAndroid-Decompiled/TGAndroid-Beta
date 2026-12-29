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
public final class r04 extends q04 {
    public Drawable i;
    public Drawable j;
    public StaticLayout k;
    public float l;
    public float m;
    public Paint n;
    public final u04 o;

    public r04(u04 u04Var, int i, int i2, String str) {
        super(u04Var);
        float f;
        this.o = u04Var;
        this.a = i;
        Drawable mutate = u04Var.getContext().getResources().getDrawable(i2).mutate();
        this.i = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        String upperCase = str.toUpperCase();
        TextPaint textPaint = u04Var.b;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(upperCase, textPaint, nm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.k = staticLayout;
        if (staticLayout.getLineCount() > 0) {
            f = this.k.getLineWidth(0);
        } else {
            f = 0.0f;
        }
        this.l = f;
        this.m = this.k.getLineCount() > 0 ? this.k.getLineLeft(0) : 0.0f;
        this.b = nm.O(45.6f) + this.l;
        this.c = nm.O(36.0f);
    }

    @Override
    public final void a(Canvas canvas, float f, float f2) {
        RectF rectF = this.f;
        rectF.set(f, f2, this.b + f, this.c + f2);
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.drawRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), this.o.a);
        if (this.j != null) {
            canvas.saveLayerAlpha(rectF, 255, 31);
        }
        Drawable drawable = this.i;
        int i = 0;
        kz3 kz3Var = drawable;
        if (drawable == null) {
            kz3 f3 = oz3.f(null);
            this.i = f3;
            boolean B = nu8.B(f3);
            kz3Var = f3;
            if (B) {
                f3.a = false;
                kz3Var = f3;
            }
        }
        if (kz3Var != null) {
            float M = nm.M(24.0f) / 2;
            this.i.setBounds((int) ((rectF.left + nm.M(18.0f)) - M), (int) (((this.c / 2.0f) + rectF.top) - M), (int) (rectF.left + nm.M(18.0f) + M), (int) ((this.c / 2.0f) + rectF.top + M));
            this.i.draw(canvas);
        }
        if (this.j != null) {
            RectF rectF2 = nm.P;
            rectF2.set(rectF.left + nm.M(18.55f), ((rectF.top + this.c) - nm.M(5.0f)) - nm.M(12.55f), rectF.left + nm.M(29.45f), rectF.left + nm.M(31.0f));
            canvas.drawRoundRect(rectF2, nm.M(6.0f), nm.M(6.0f), this.n);
            this.j.setBounds((int) (rectF.left + nm.M(18.0f)), (int) (((rectF.top + this.c) - nm.M(5.0f)) - nm.M(12.0f)), (int) (rectF.left + nm.M(30.0f)), (int) ((rectF.top + this.c) - nm.M(5.0f)));
            this.j.draw(canvas);
            canvas.restore();
        }
        float f4 = rectF.left;
        if (this.i != null) {
            i = 28;
        }
        y69.m(this.k.getHeight(), 2.0f, (this.c / 2.0f) + rectF.top, (f4 + nm.M(6 + i)) - this.m, canvas);
        this.k.draw(canvas);
        canvas.restore();
    }

    public r04(u04 u04Var, CharSequence charSequence) {
        super(u04Var);
        this.o = u04Var;
        this.a = (byte) 5;
        TextPaint textPaint = u04Var.b;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint, nm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.k = staticLayout;
        this.l = staticLayout.getLineCount() > 0 ? this.k.getLineWidth(0) : 0.0f;
        this.m = this.k.getLineCount() > 0 ? this.k.getLineLeft(0) : 0.0f;
        this.b = nm.O(12.0f) + this.l;
        this.c = nm.O(36.0f);
    }
}
