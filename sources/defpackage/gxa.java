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
public final class gxa extends View implements nb4 {
    public final mn0 E;
    public int F;
    public int G;
    public int H;
    public final dxa a;
    public final int b;
    public final fxa c;
    public final exa d;
    public final Drawable e;
    public final nk2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final mn0 x;
    public final mn0 y;

    public gxa(Context context, dxa dxaVar, int i, String str, fxa fxaVar, exa exaVar) {
        super(context);
        float f;
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        a73 a73Var = a73.h;
        this.x = new mn0(0, this, a73Var, 380L, true);
        this.y = new mn0(1, this, a73Var, 250L, false);
        this.E = new mn0(2, this, a73Var, 380L, true);
        this.a = dxaVar;
        this.b = i;
        this.c = fxaVar;
        this.d = exaVar;
        this.s = str;
        this.e = context.getDrawable(2131231250).mutate();
        nk2 nk2Var = new nk2(bm.M(18.0f), bm.M(2.0f), -1);
        this.f = nk2Var;
        nk2Var.setCallback(this);
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.M(15.0f));
        d();
        CharSequence charSequence = this.s;
        if (charSequence != null) {
            f = textPaint.measureText(charSequence, 0, charSequence.length());
        } else {
            f = 0.0f;
        }
        this.w = f;
        setContentDescription(str);
        setOnClickListener(new wsa(this, (byte) 4));
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        ob4 ob4Var;
        mn0 mn0Var = this.x;
        if (mn0Var.f == z && (z2 || (ob4Var = mn0Var.h) == null || !ob4Var.h)) {
            return;
        }
        dxa dxaVar = this.a;
        if (z2 && dxaVar.M()) {
            z3 = true;
        } else {
            z3 = false;
        }
        mn0Var.a(z, z3);
        y(0, mn0Var.e, 0.0f, null);
        dxaVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.M());
        invalidate();
    }

    public final void c(boolean z, boolean z2) {
        boolean z3;
        ob4 ob4Var;
        mn0 mn0Var = this.E;
        if (mn0Var.f == z && (z2 || (ob4Var = mn0Var.h) == null || !ob4Var.h)) {
            return;
        }
        dxa dxaVar = this.a;
        if (z2 && dxaVar.M()) {
            z3 = true;
        } else {
            z3 = false;
        }
        mn0Var.a(z, z3);
        y(2, mn0Var.e, 0.0f, null);
        dxaVar.requestLayout();
    }

    public final void d() {
        int i;
        dxa dxaVar = this.a;
        k0c k0cVar = dxaVar.a;
        this.F = p0c.u0(p0c.xi, k0cVar);
        this.G = fp2.f(0.5f, p0c.u0(p0c.U6, k0cVar), this.F);
        int u0 = p0c.u0(p0c.Bi, k0cVar);
        this.H = u0;
        int i2 = dxaVar.r0;
        fxa fxaVar = this.c;
        fxa fxaVar2 = fxa.b;
        if (fxaVar != fxaVar2) {
            u0 = i2;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        this.f.b(u0);
        this.h.setColor(u0);
        if (fxaVar == fxaVar2) {
            i = p0c.p1(0.2f, this.H);
        } else {
            i = dxaVar.t0;
        }
        setBackground(p0c.W(i, bm.M(23.0f), bm.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d != exa.a && !TextUtils.isEmpty(this.s)) {
            return j47.e(32.0f, (int) Math.ceil(this.w), bm.M(46.0f));
        }
        return bm.M(46.0f);
    }

    public exa getShape() {
        return this.d;
    }

    public float getShownFactor() {
        return this.E.e;
    }

    public fxa getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.E.f) {
            if (this.c == fxa.b || this.x.f) {
                return 1.0f;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public float getVisibleFactor() {
        float f;
        float f2 = this.E.e;
        if (this.c == fxa.b) {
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
        if (this.c == fxa.b) {
            int f2 = fp2.f(this.x.e, this.G, this.F);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float V1 = bm.V1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(V1, V1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d != exa.a && !TextUtils.isEmpty(this.s)) {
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
            float V12 = bm.V1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(V12, V12, width / 2.0f, height / 2.0f);
            nk2 nk2Var = this.f;
            nk2Var.setBounds(0, 0, (int) width, (int) height);
            nk2Var.setAlpha((int) (f4 * 255.0f));
            nk2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), bm.M(46.0f));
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
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0 || i == 2) {
            this.a.r();
        }
        invalidate();
    }

    @Override
    public final void o0(float f, int i) {
    }
}
