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
public final class fpa extends View implements d94 {
    public int E;
    public int F;
    public int G;
    public final cpa a;
    public final boolean b;
    public final epa c;
    public final dpa d;
    public final Drawable e;
    public final mi2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final fm0 x;
    public final fm0 y;

    public fpa(Context context, cpa cpaVar, String str) {
        super(context);
        float f;
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        v43 v43Var = v43.h;
        this.x = new fm0(0, this, v43Var, 380L, true);
        this.y = new fm0(1, this, v43Var, 250L, false);
        this.a = cpaVar;
        this.b = true;
        this.c = (epa) gmd.j.a();
        this.d = (dpa) gmd.k.a();
        this.s = str;
        this.e = context.getDrawable(2131231248).mutate();
        mi2 mi2Var = new mi2(hl.M(18.0f), hl.M(2.0f), -1);
        this.f = mi2Var;
        mi2Var.setCallback(this);
        textPaint.setTypeface(hl.o());
        textPaint.setTextSize(hl.M(15.0f));
        c();
        CharSequence charSequence = this.s;
        if (charSequence != null) {
            f = textPaint.measureText(charSequence, 0, charSequence.length());
        } else {
            f = 0.0f;
        }
        this.w = f;
        setContentDescription(str);
        setOnClickListener(new cr8(this, (byte) 28));
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 0) {
            this.a.l();
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        e94 e94Var;
        fm0 fm0Var = this.x;
        if (fm0Var.f == z && (z2 || (e94Var = fm0Var.h) == null || !e94Var.h)) {
            return;
        }
        cpa cpaVar = this.a;
        if (z2 && cpaVar.z()) {
            z3 = true;
        } else {
            z3 = false;
        }
        fm0Var.a(z, z3);
        B(0, fm0Var.e, 0.0f, null);
        cpaVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.z());
        invalidate();
    }

    public final void c() {
        int i;
        cpa cpaVar = this.a;
        trb trbVar = cpaVar.a;
        this.E = xrb.v0(xrb.Fi, trbVar);
        this.F = fn2.f(0.5f, xrb.v0(xrb.a7, trbVar), this.E);
        int v0 = xrb.v0(xrb.Ji, trbVar);
        this.G = v0;
        int i2 = cpaVar.m0;
        epa epaVar = this.c;
        epa epaVar2 = epa.b;
        if (epaVar != epaVar2) {
            v0 = i2;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        this.f.b(v0);
        this.h.setColor(v0);
        if (epaVar == epaVar2) {
            i = xrb.p1(0.2f, this.G);
        } else {
            i = cpaVar.o0;
        }
        setBackground(xrb.Y(i, hl.M(23.0f), hl.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b ? 1 : 0;
    }

    public int getButtonWidth() {
        if (this.d != dpa.a && !TextUtils.isEmpty(this.s)) {
            return uv6.e(32.0f, (int) Math.ceil(this.w), hl.M(46.0f));
        }
        return hl.M(46.0f);
    }

    public dpa getShape() {
        return this.d;
    }

    public epa getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.c != epa.b && !this.x.f) {
            return 0.0f;
        }
        return 1.0f;
    }

    public float getVisibleFactor() {
        if (this.c == epa.b) {
            return 1.0f;
        }
        return this.x.e;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float width = getWidth();
        float height = getHeight();
        if (this.c == epa.b) {
            int f2 = fn2.f(this.x.e, this.F, this.E);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float S1 = hl.S1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(S1, S1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d != dpa.a && !TextUtils.isEmpty(this.s)) {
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
            float S12 = hl.S1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(S12, S12, width / 2.0f, height / 2.0f);
            mi2 mi2Var = this.f;
            mi2Var.setBounds(0, 0, (int) width, (int) height);
            mi2Var.setAlpha((int) (f4 * 255.0f));
            mi2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), hl.M(46.0f));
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
