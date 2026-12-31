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
public final class soa extends View implements ka4 {
    public final zn0 H;
    public int I;
    public int J;
    public int K;
    public final poa a;
    public final int b;
    public final roa c;
    public final qoa d;
    public final Drawable e;
    public final mi2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final zn0 x;
    public final zn0 y;

    public soa(Context context, poa poaVar, int i, String str, roa roaVar, qoa qoaVar) {
        super(context);
        float f;
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        t43 t43Var = t43.h;
        this.x = new zn0(0, this, t43Var, 380L, true);
        this.y = new zn0(1, this, t43Var, 250L, false);
        this.H = new zn0(2, this, t43Var, 380L, true);
        this.a = poaVar;
        this.b = i;
        this.c = roaVar;
        this.d = qoaVar;
        this.s = str;
        this.e = context.getDrawable(2131231251).mutate();
        mi2 mi2Var = new mi2(pm.M(18.0f), pm.M(2.0f), -1);
        this.f = mi2Var;
        mi2Var.setCallback(this);
        textPaint.setTypeface(pm.o());
        textPaint.setTextSize(pm.M(15.0f));
        d();
        CharSequence charSequence = this.s;
        if (charSequence != null) {
            f = textPaint.measureText(charSequence, 0, charSequence.length());
        } else {
            f = 0.0f;
        }
        this.w = f;
        setContentDescription(str);
        setOnClickListener(new nea(this, (byte) 6));
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0 || i == 2) {
            this.a.t();
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        la4 la4Var;
        zn0 zn0Var = this.x;
        if (zn0Var.f == z && (z2 || (la4Var = zn0Var.h) == null || !la4Var.h)) {
            return;
        }
        poa poaVar = this.a;
        if (z2 && poaVar.N()) {
            z3 = true;
        } else {
            z3 = false;
        }
        zn0Var.a(z, z3);
        Q(0, zn0Var.e, 0.0f, null);
        poaVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.N());
        invalidate();
    }

    public final void c(boolean z, boolean z2) {
        boolean z3;
        la4 la4Var;
        zn0 zn0Var = this.H;
        if (zn0Var.f == z && (z2 || (la4Var = zn0Var.h) == null || !la4Var.h)) {
            return;
        }
        poa poaVar = this.a;
        if (z2 && poaVar.N()) {
            z3 = true;
        } else {
            z3 = false;
        }
        zn0Var.a(z, z3);
        Q(2, zn0Var.e, 0.0f, null);
        poaVar.requestLayout();
    }

    public final void d() {
        int i;
        poa poaVar = this.a;
        wue wueVar = poaVar.a;
        this.I = ave.u0(ave.xi, wueVar);
        this.J = en2.f(0.5f, ave.u0(ave.U6, wueVar), this.I);
        int u0 = ave.u0(ave.Bi, wueVar);
        this.K = u0;
        int i2 = poaVar.u0;
        roa roaVar = this.c;
        roa roaVar2 = roa.b;
        if (roaVar != roaVar2) {
            u0 = i2;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        this.f.b(u0);
        this.h.setColor(u0);
        if (roaVar == roaVar2) {
            i = ave.q1(0.2f, this.K);
        } else {
            i = poaVar.w0;
        }
        setBackground(ave.W(i, pm.M(23.0f), pm.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d != qoa.a && !TextUtils.isEmpty(this.s)) {
            return zo6.f(32.0f, (int) Math.ceil(this.w), pm.M(46.0f));
        }
        return pm.M(46.0f);
    }

    public qoa getShape() {
        return this.d;
    }

    public float getShownFactor() {
        return this.H.e;
    }

    public roa getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.H.f) {
            if (this.c == roa.b || this.x.f) {
                return 1.0f;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public float getVisibleFactor() {
        float f;
        float f2 = this.H.e;
        if (this.c == roa.b) {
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
        if (this.c == roa.b) {
            int f2 = en2.f(this.x.e, this.J, this.I);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float V1 = pm.V1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(V1, V1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d != qoa.a && !TextUtils.isEmpty(this.s)) {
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
            float V12 = pm.V1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(V12, V12, width / 2.0f, height / 2.0f);
            mi2 mi2Var = this.f;
            mi2Var.setBounds(0, 0, (int) width, (int) height);
            mi2Var.setAlpha((int) (f4 * 255.0f));
            mi2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), pm.M(46.0f));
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
    public final void G0(float f, int i) {
    }
}
