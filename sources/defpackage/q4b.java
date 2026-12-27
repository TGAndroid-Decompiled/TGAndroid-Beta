package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
public final class q4b extends View implements ag4 {
    public final bp0 H;
    public int I;
    public int J;
    public int K;
    public final n4b a;
    public final int b;
    public final p4b c;
    public final o4b d;
    public final Drawable e;
    public final lm2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final bp0 x;
    public final bp0 y;

    public q4b(Context context, n4b n4bVar, int i, String str, p4b p4bVar, o4b o4bVar) {
        super(context);
        float f;
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        d93 d93Var = d93.h;
        this.x = new bp0(0, this, d93Var, 380L, true);
        this.y = new bp0(1, this, d93Var, 250L, false);
        this.H = new bp0(2, this, d93Var, 380L, true);
        this.a = n4bVar;
        this.b = i;
        this.c = p4bVar;
        this.d = o4bVar;
        this.s = str;
        this.e = context.getDrawable(2131231251).mutate();
        lm2 lm2Var = new lm2(an.M(18.0f), an.M(2.0f), -1);
        this.f = lm2Var;
        lm2Var.setCallback(this);
        textPaint.setTypeface(an.o());
        textPaint.setTextSize(an.M(15.0f));
        d();
        CharSequence charSequence = this.s;
        if (charSequence != null) {
            f = textPaint.measureText(charSequence, 0, charSequence.length());
        } else {
            f = 0.0f;
        }
        this.w = f;
        setContentDescription(str);
        setOnClickListener(new nta(this, (byte) 6));
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0 || i == 2) {
            this.a.t();
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        bg4 bg4Var;
        bp0 bp0Var = this.x;
        if (bp0Var.f == z && (z2 || (bg4Var = bp0Var.h) == null || !bg4Var.h)) {
            return;
        }
        n4b n4bVar = this.a;
        if (z2 && n4bVar.N()) {
            z3 = true;
        } else {
            z3 = false;
        }
        bp0Var.a(z, z3);
        P(0, bp0Var.e, 0.0f, null);
        n4bVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.N());
        invalidate();
    }

    public final void c(boolean z, boolean z2) {
        boolean z3;
        bg4 bg4Var;
        bp0 bp0Var = this.H;
        if (bp0Var.f == z && (z2 || (bg4Var = bp0Var.h) == null || !bg4Var.h)) {
            return;
        }
        n4b n4bVar = this.a;
        if (z2 && n4bVar.N()) {
            z3 = true;
        } else {
            z3 = false;
        }
        bp0Var.a(z, z3);
        P(2, bp0Var.e, 0.0f, null);
        n4bVar.requestLayout();
    }

    public final void d() {
        int i;
        n4b n4bVar = this.a;
        krd krdVar = n4bVar.a;
        this.I = ord.u0(ord.xi, krdVar);
        this.J = gr2.f(0.5f, ord.u0(ord.U6, krdVar), this.I);
        int u0 = ord.u0(ord.Bi, krdVar);
        this.K = u0;
        int i2 = n4bVar.u0;
        p4b p4bVar = this.c;
        p4b p4bVar2 = p4b.b;
        if (p4bVar != p4bVar2) {
            u0 = i2;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        this.f.b(u0);
        this.h.setColor(u0);
        if (p4bVar == p4bVar2) {
            i = ord.q1(0.2f, this.K);
        } else {
            i = n4bVar.w0;
        }
        setBackground(ord.W(i, an.M(23.0f), an.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d != o4b.a && !TextUtils.isEmpty(this.s)) {
            return qz6.d(32.0f, (int) Math.ceil(this.w), an.M(46.0f));
        }
        return an.M(46.0f);
    }

    public o4b getShape() {
        return this.d;
    }

    public float getShownFactor() {
        return this.H.e;
    }

    public p4b getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.H.f) {
            if (this.c == p4b.b || this.x.f) {
                return 1.0f;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public float getVisibleFactor() {
        float f;
        float f2 = this.H.e;
        if (this.c == p4b.b) {
            f = 1.0f;
        } else {
            f = this.x.e;
        }
        return f2 * f;
    }

    @Override
    public final boolean isShown() {
        return this.H.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float width = getWidth();
        float height = getHeight();
        if (this.c == p4b.b) {
            int f2 = gr2.f(this.x.e, this.J, this.I);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float V1 = an.V1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(V1, V1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d != o4b.a && !TextUtils.isEmpty(this.s)) {
                TextPaint textPaint = this.h;
                int alpha = textPaint.getAlpha();
                textPaint.setAlpha((int) (alpha * f5));
                float descent = ((height - textPaint.descent()) - textPaint.ascent()) / 2.0f;
                CharSequence charSequence = this.s;
                f = 0.0f;
                canvas.drawText(charSequence, 0, charSequence.length(), (width - this.w) / 2.0f, descent, textPaint);
                textPaint.setAlpha(alpha);
            } else {
                f = 0.0f;
                Drawable drawable = this.e;
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = drawable.getIntrinsicHeight();
                drawable.setBounds((int) ((width - intrinsicWidth) / 2.0f), (int) ((height - intrinsicHeight) / 2.0f), (int) ((intrinsicWidth + width) / 2.0f), (int) ((intrinsicHeight + height) / 2.0f));
                drawable.setAlpha(i);
                drawable.draw(canvas);
            }
            canvas.restore();
        } else {
            f = 0.0f;
        }
        if (f4 > f) {
            float V12 = an.V1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(V12, V12, width / 2.0f, height / 2.0f);
            lm2 lm2Var = this.f;
            lm2Var.setBounds(0, 0, (int) width, (int) height);
            lm2Var.setAlpha((int) (f4 * 255.0f));
            lm2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), an.M(46.0f));
    }

    public void setText(CharSequence charSequence) {
        float f;
        if (TextUtils.equals(this.s, charSequence)) {
            return;
        }
        this.s = charSequence;
        setContentDescription(charSequence);
        CharSequence charSequence2 = this.s;
        if (charSequence2 != null) {
            f = this.h.measureText(charSequence2, 0, charSequence2.length());
        } else {
            f = 0.0f;
        }
        this.w = f;
        requestLayout();
        this.a.requestLayout();
    }

    @Override
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        this.a.invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.f && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void e0(float f, int i) {
    }
}
