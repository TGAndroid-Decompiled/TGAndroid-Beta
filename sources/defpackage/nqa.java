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
public final class nqa extends View implements z94 {
    public int E;
    public int F;
    public int G;
    public final kqa a;
    public final byte b;
    public final mqa c;
    public final lqa d;
    public final Drawable e;
    public final fj2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final qm0 x;
    public final qm0 y;

    public nqa(Context context, kqa kqaVar, int i, String str, mqa mqaVar, lqa lqaVar) {
        super(context);
        float f;
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        q53 q53Var = q53.h;
        this.x = new qm0(0, this, q53Var, 380L, true);
        this.y = new qm0(1, this, q53Var, 250L, false);
        this.a = kqaVar;
        this.b = i;
        this.c = mqaVar;
        this.d = lqaVar;
        this.s = str;
        this.e = context.getDrawable(2131231248).mutate();
        fj2 fj2Var = new fj2(gl.M(18.0f), gl.M(2.0f), -1);
        this.f = fj2Var;
        fj2Var.setCallback(this);
        textPaint.setTypeface(gl.o());
        textPaint.setTextSize(gl.M(15.0f));
        c();
        CharSequence charSequence = this.s;
        if (charSequence != null) {
            f = textPaint.measureText(charSequence, 0, charSequence.length());
        } else {
            f = 0.0f;
        }
        this.w = f;
        setContentDescription(str);
        setOnClickListener(new gs8(this, (byte) 28));
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        aa4 aa4Var;
        qm0 qm0Var = this.x;
        if (qm0Var.f == z && (z2 || (aa4Var = qm0Var.h) == null || !aa4Var.h)) {
            return;
        }
        kqa kqaVar = this.a;
        if (z2 && kqaVar.O()) {
            z3 = true;
        } else {
            z3 = false;
        }
        qm0Var.a(z, z3);
        v(0, qm0Var.e, 0.0f, null);
        kqaVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.O());
        invalidate();
    }

    public final void c() {
        int i;
        kqa kqaVar = this.a;
        ysb ysbVar = kqaVar.a;
        this.E = ctb.v0(ctb.Fi, ysbVar);
        this.F = yn2.f(0.5f, ctb.v0(ctb.a7, ysbVar), this.E);
        int v0 = ctb.v0(ctb.Ji, ysbVar);
        this.G = v0;
        int i2 = kqaVar.r0;
        mqa mqaVar = this.c;
        mqa mqaVar2 = mqa.b;
        if (mqaVar != mqaVar2) {
            v0 = i2;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        this.f.b(v0);
        this.h.setColor(v0);
        if (mqaVar == mqaVar2) {
            i = ctb.p1(0.2f, this.G);
        } else {
            i = kqaVar.t0;
        }
        setBackground(ctb.Y(i, gl.M(23.0f), gl.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d != lqa.a && !TextUtils.isEmpty(this.s)) {
            return sw6.e(32.0f, (int) Math.ceil(this.w), gl.M(46.0f));
        }
        return gl.M(46.0f);
    }

    public lqa getShape() {
        return this.d;
    }

    public mqa getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.c != mqa.b && !this.x.f) {
            return 0.0f;
        }
        return 1.0f;
    }

    public float getVisibleFactor() {
        if (this.c == mqa.b) {
            return 1.0f;
        }
        return this.x.e;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float width = getWidth();
        float height = getHeight();
        if (this.c == mqa.b) {
            int f2 = yn2.f(this.x.e, this.F, this.E);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float S1 = gl.S1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(S1, S1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d != lqa.a && !TextUtils.isEmpty(this.s)) {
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
            float S12 = gl.S1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(S12, S12, width / 2.0f, height / 2.0f);
            fj2 fj2Var = this.f;
            fj2Var.setBounds(0, 0, (int) width, (int) height);
            fj2Var.setAlpha((int) (f4 * 255.0f));
            fj2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), gl.M(46.0f));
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
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 0) {
            this.a.r();
        }
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.f && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void D(float f, int i) {
    }
}
