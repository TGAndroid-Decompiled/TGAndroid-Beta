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
public final class aua extends View implements ab4 {
    public final nn0 E;
    public int F;
    public int G;
    public int H;
    public final xta a;
    public final int b;
    public final zta c;
    public final yta d;
    public final Drawable e;
    public final bk2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final nn0 x;
    public final nn0 y;

    public aua(Context context, xta xtaVar, int i, String str, zta ztaVar, yta ytaVar) {
        super(context);
        float f;
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        t63 t63Var = t63.h;
        this.x = new nn0(0, this, t63Var, 380L, true);
        this.y = new nn0(1, this, t63Var, 250L, false);
        this.E = new nn0(2, this, t63Var, 380L, true);
        this.a = xtaVar;
        this.b = i;
        this.c = ztaVar;
        this.d = ytaVar;
        this.s = str;
        this.e = context.getDrawable(2131231248).mutate();
        bk2 bk2Var = new bk2(bm.M(18.0f), bm.M(2.0f), -1);
        this.f = bk2Var;
        bk2Var.setCallback(this);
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
        setOnClickListener(new lra(this, (byte) 1));
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        bb4 bb4Var;
        nn0 nn0Var = this.x;
        if (nn0Var.f == z && (z2 || (bb4Var = nn0Var.h) == null || !bb4Var.h)) {
            return;
        }
        xta xtaVar = this.a;
        if (z2 && xtaVar.N()) {
            z3 = true;
        } else {
            z3 = false;
        }
        nn0Var.a(z, z3);
        t(0, nn0Var.e, 0.0f, null);
        xtaVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.N());
        invalidate();
    }

    public final void c(boolean z, boolean z2) {
        boolean z3;
        bb4 bb4Var;
        nn0 nn0Var = this.E;
        if (nn0Var.f == z && (z2 || (bb4Var = nn0Var.h) == null || !bb4Var.h)) {
            return;
        }
        xta xtaVar = this.a;
        if (z2 && xtaVar.N()) {
            z3 = true;
        } else {
            z3 = false;
        }
        nn0Var.a(z, z3);
        t(2, nn0Var.e, 0.0f, null);
        xtaVar.requestLayout();
    }

    public final void d() {
        int i;
        xta xtaVar = this.a;
        iwb iwbVar = xtaVar.a;
        this.F = nwb.w0(nwb.Di, iwbVar);
        this.G = vo2.f(0.5f, nwb.w0(nwb.a7, iwbVar), this.F);
        int w0 = nwb.w0(nwb.Hi, iwbVar);
        this.H = w0;
        int i2 = xtaVar.r0;
        zta ztaVar = this.c;
        zta ztaVar2 = zta.b;
        if (ztaVar != ztaVar2) {
            w0 = i2;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        this.f.b(w0);
        this.h.setColor(w0);
        if (ztaVar == ztaVar2) {
            i = nwb.r1(0.2f, this.H);
        } else {
            i = xtaVar.t0;
        }
        setBackground(nwb.Y(i, bm.M(23.0f), bm.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d != yta.a && !TextUtils.isEmpty(this.s)) {
            return j07.e(32.0f, (int) Math.ceil(this.w), bm.M(46.0f));
        }
        return bm.M(46.0f);
    }

    public yta getShape() {
        return this.d;
    }

    public float getShownFactor() {
        return this.E.e;
    }

    public zta getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.E.f) {
            if (this.c == zta.b || this.x.f) {
                return 1.0f;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public float getVisibleFactor() {
        float f;
        float f2 = this.E.e;
        if (this.c == zta.b) {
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
        if (this.c == zta.b) {
            int f2 = vo2.f(this.x.e, this.G, this.F);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float U1 = bm.U1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(U1, U1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d != yta.a && !TextUtils.isEmpty(this.s)) {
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
            float U12 = bm.U1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(U12, U12, width / 2.0f, height / 2.0f);
            bk2 bk2Var = this.f;
            bk2Var.setBounds(0, 0, (int) width, (int) height);
            bk2Var.setAlpha((int) (f4 * 255.0f));
            bk2Var.draw(canvas);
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
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 0 || i == 2) {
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
