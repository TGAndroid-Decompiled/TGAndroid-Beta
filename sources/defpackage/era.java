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
public final class era extends View implements ta4 {
    public final dn0 E;
    public int F;
    public int G;
    public int H;
    public final bra a;
    public final int b;
    public final dra c;
    public final cra d;
    public final Drawable e;
    public final tj2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final dn0 x;
    public final dn0 y;

    public era(Context context, bra braVar, int i, String str, dra draVar, cra craVar) {
        super(context);
        float f;
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        k63 k63Var = k63.h;
        this.x = new dn0(0, this, k63Var, 380L, true);
        this.y = new dn0(1, this, k63Var, 250L, false);
        this.E = new dn0(2, this, k63Var, 380L, true);
        this.a = braVar;
        this.b = i;
        this.c = draVar;
        this.d = craVar;
        this.s = str;
        this.e = context.getDrawable(2131231248).mutate();
        tj2 tj2Var = new tj2(pl.M(18.0f), pl.M(2.0f), -1);
        this.f = tj2Var;
        tj2Var.setCallback(this);
        textPaint.setTypeface(pl.o());
        textPaint.setTextSize(pl.M(15.0f));
        d();
        CharSequence charSequence = this.s;
        if (charSequence != null) {
            f = textPaint.measureText(charSequence, 0, charSequence.length());
        } else {
            f = 0.0f;
        }
        this.w = f;
        setContentDescription(str);
        setOnClickListener(new xs8(this, (byte) 28));
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0 || i == 2) {
            this.a.r();
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        ua4 ua4Var;
        dn0 dn0Var = this.x;
        if (dn0Var.f == z && (z2 || (ua4Var = dn0Var.h) == null || !ua4Var.h)) {
            return;
        }
        bra braVar = this.a;
        if (z2 && braVar.N()) {
            z3 = true;
        } else {
            z3 = false;
        }
        dn0Var.a(z, z3);
        D(0, dn0Var.e, 0.0f, null);
        braVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.N());
        invalidate();
    }

    public final void c(boolean z, boolean z2) {
        boolean z3;
        ua4 ua4Var;
        dn0 dn0Var = this.E;
        if (dn0Var.f == z && (z2 || (ua4Var = dn0Var.h) == null || !ua4Var.h)) {
            return;
        }
        bra braVar = this.a;
        if (z2 && braVar.N()) {
            z3 = true;
        } else {
            z3 = false;
        }
        dn0Var.a(z, z3);
        D(2, dn0Var.e, 0.0f, null);
        braVar.requestLayout();
    }

    public final void d() {
        int i;
        bra braVar = this.a;
        stb stbVar = braVar.a;
        this.F = wtb.v0(wtb.Fi, stbVar);
        this.G = mo2.f(0.5f, wtb.v0(wtb.a7, stbVar), this.F);
        int v0 = wtb.v0(wtb.Ji, stbVar);
        this.H = v0;
        int i2 = braVar.r0;
        dra draVar = this.c;
        dra draVar2 = dra.b;
        if (draVar != draVar2) {
            v0 = i2;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        this.f.b(v0);
        this.h.setColor(v0);
        if (draVar == draVar2) {
            i = wtb.p1(0.2f, this.H);
        } else {
            i = braVar.t0;
        }
        setBackground(wtb.Y(i, pl.M(23.0f), pl.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d != cra.a && !TextUtils.isEmpty(this.s)) {
            return x07.e(32.0f, (int) Math.ceil(this.w), pl.M(46.0f));
        }
        return pl.M(46.0f);
    }

    public cra getShape() {
        return this.d;
    }

    public float getShownFactor() {
        return this.E.e;
    }

    public dra getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.E.f) {
            if (this.c == dra.b || this.x.f) {
                return 1.0f;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public float getVisibleFactor() {
        float f;
        float f2 = this.E.e;
        if (this.c == dra.b) {
            f = 1.0f;
        } else {
            f = this.x.e;
        }
        return f2 * f;
    }

    @Override
    public final boolean isShown() {
        return this.E.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float width = getWidth();
        float height = getHeight();
        if (this.c == dra.b) {
            int f2 = mo2.f(this.x.e, this.G, this.F);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float T1 = pl.T1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(T1, T1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d != cra.a && !TextUtils.isEmpty(this.s)) {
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
            float T12 = pl.T1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(T12, T12, width / 2.0f, height / 2.0f);
            tj2 tj2Var = this.f;
            tj2Var.setBounds(0, 0, (int) width, (int) height);
            tj2Var.setAlpha((int) (f4 * 255.0f));
            tj2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), pl.M(46.0f));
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
    public final void G(float f, int i) {
    }
}
