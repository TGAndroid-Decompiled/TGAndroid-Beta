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
public final class hoa extends View implements v94 {
    public int E;
    public int F;
    public int G;
    public final eoa a;
    public final boolean b;
    public final goa c;
    public final foa d;
    public final Drawable e;
    public final kj2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final fn0 x;
    public final fn0 y;

    public hoa(Context context, eoa eoaVar, String str) {
        super(context);
        float f;
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        r53 r53Var = r53.h;
        this.x = new fn0(0, this, r53Var, 380L, true);
        this.y = new fn0(1, this, r53Var, 250L, false);
        this.a = eoaVar;
        this.b = true;
        this.c = (goa) zkd.j.a();
        this.d = (foa) zkd.k.a();
        this.s = str;
        this.e = context.getDrawable(2131231246).mutate();
        kj2 kj2Var = new kj2(hm.L(18.0f), hm.L(2.0f), -1);
        this.f = kj2Var;
        kj2Var.setCallback(this);
        textPaint.setTypeface(hm.o());
        textPaint.setTextSize(hm.L(15.0f));
        c();
        CharSequence charSequence = this.s;
        if (charSequence != null) {
            f = textPaint.measureText(charSequence, 0, charSequence.length());
        } else {
            f = 0.0f;
        }
        this.w = f;
        setContentDescription(str);
        setOnClickListener(new ama(this, (byte) 1));
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 0) {
            this.a.m();
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        w94 w94Var;
        fn0 fn0Var = this.x;
        if (fn0Var.f == z && (z2 || (w94Var = fn0Var.h) == null || !w94Var.h)) {
            return;
        }
        eoa eoaVar = this.a;
        if (z2 && eoaVar.A()) {
            z3 = true;
        } else {
            z3 = false;
        }
        fn0Var.a(z, z3);
        B(0, fn0Var.e, 0.0f, null);
        eoaVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.A());
        invalidate();
    }

    public final void c() {
        int i;
        eoa eoaVar = this.a;
        wqb wqbVar = eoaVar.a;
        this.E = brb.v0(brb.Fi, wqbVar);
        this.F = co2.f(0.5f, brb.v0(brb.a7, wqbVar), this.E);
        int v0 = brb.v0(brb.Ji, wqbVar);
        this.G = v0;
        int i2 = eoaVar.m0;
        goa goaVar = this.c;
        goa goaVar2 = goa.b;
        if (goaVar != goaVar2) {
            v0 = i2;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        this.f.b(v0);
        this.h.setColor(v0);
        if (goaVar == goaVar2) {
            i = brb.p1(0.2f, this.G);
        } else {
            i = eoaVar.o0;
        }
        setBackground(brb.Y(i, hm.L(23.0f), hm.L(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b ? 1 : 0;
    }

    public int getButtonWidth() {
        if (this.d != foa.a && !TextUtils.isEmpty(this.s)) {
            return ow6.e(32.0f, (int) Math.ceil(this.w), hm.L(46.0f));
        }
        return hm.L(46.0f);
    }

    public foa getShape() {
        return this.d;
    }

    public goa getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.c != goa.b && !this.x.f) {
            return 0.0f;
        }
        return 1.0f;
    }

    public float getVisibleFactor() {
        if (this.c == goa.b) {
            return 1.0f;
        }
        return this.x.e;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float width = getWidth();
        float height = getHeight();
        if (this.c == goa.b) {
            int f2 = co2.f(this.x.e, this.F, this.E);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float R1 = hm.R1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(R1, R1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d != foa.a && !TextUtils.isEmpty(this.s)) {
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
            float R12 = hm.R1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(R12, R12, width / 2.0f, height / 2.0f);
            kj2 kj2Var = this.f;
            kj2Var.setBounds(0, 0, (int) width, (int) height);
            kj2Var.setAlpha((int) (f4 * 255.0f));
            kj2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), hm.L(46.0f));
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
    public final void X(float f, int i) {
    }
}
