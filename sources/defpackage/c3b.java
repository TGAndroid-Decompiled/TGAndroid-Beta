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
public final class c3b extends View implements df4 {
    public final fo0 H;
    public int I;
    public int J;
    public int K;
    public final z2b a;
    public final int b;
    public final b3b c;
    public final a3b d;
    public final Drawable e;
    public final ql2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final fo0 x;
    public final fo0 y;

    public c3b(Context context, z2b z2bVar, int i, String str, b3b b3bVar, a3b a3bVar) {
        super(context);
        float f;
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        i83 i83Var = i83.h;
        this.x = new fo0(0, this, i83Var, 380L, true);
        this.y = new fo0(1, this, i83Var, 250L, false);
        this.H = new fo0(2, this, i83Var, 380L, true);
        this.a = z2bVar;
        this.b = i;
        this.c = b3bVar;
        this.d = a3bVar;
        this.s = str;
        this.e = context.getDrawable(2131231250).mutate();
        ql2 ql2Var = new ql2(cm.M(18.0f), cm.M(2.0f), -1);
        this.f = ql2Var;
        ql2Var.setCallback(this);
        textPaint.setTypeface(cm.o());
        textPaint.setTextSize(cm.M(15.0f));
        d();
        CharSequence charSequence = this.s;
        if (charSequence != null) {
            f = textPaint.measureText(charSequence, 0, charSequence.length());
        } else {
            f = 0.0f;
        }
        this.w = f;
        setContentDescription(str);
        setOnClickListener(new wya(this, (byte) 3));
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 0 || i == 2) {
            this.a.r();
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        ef4 ef4Var;
        fo0 fo0Var = this.x;
        if (fo0Var.f == z && (z2 || (ef4Var = fo0Var.h) == null || !ef4Var.h)) {
            return;
        }
        z2b z2bVar = this.a;
        if (z2 && z2bVar.M()) {
            z3 = true;
        } else {
            z3 = false;
        }
        fo0Var.a(z, z3);
        L(0, fo0Var.e, 0.0f, null);
        z2bVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.M());
        invalidate();
    }

    public final void c(boolean z, boolean z2) {
        boolean z3;
        ef4 ef4Var;
        fo0 fo0Var = this.H;
        if (fo0Var.f == z && (z2 || (ef4Var = fo0Var.h) == null || !ef4Var.h)) {
            return;
        }
        z2b z2bVar = this.a;
        if (z2 && z2bVar.M()) {
            z3 = true;
        } else {
            z3 = false;
        }
        fo0Var.a(z, z3);
        L(2, fo0Var.e, 0.0f, null);
        z2bVar.requestLayout();
    }

    public final void d() {
        int i;
        z2b z2bVar = this.a;
        f6c f6cVar = z2bVar.a;
        this.I = j6c.u0(j6c.xi, f6cVar);
        this.J = lq2.f(0.5f, j6c.u0(j6c.U6, f6cVar), this.I);
        int u0 = j6c.u0(j6c.Bi, f6cVar);
        this.K = u0;
        int i2 = z2bVar.u0;
        b3b b3bVar = this.c;
        b3b b3bVar2 = b3b.b;
        if (b3bVar != b3bVar2) {
            u0 = i2;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        this.f.b(u0);
        this.h.setColor(u0);
        if (b3bVar == b3bVar2) {
            i = j6c.p1(0.2f, this.K);
        } else {
            i = z2bVar.w0;
        }
        setBackground(j6c.V(i, cm.M(23.0f), cm.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d != a3b.a && !TextUtils.isEmpty(this.s)) {
            return ny6.c(32.0f, (int) Math.ceil(this.w), cm.M(46.0f));
        }
        return cm.M(46.0f);
    }

    public a3b getShape() {
        return this.d;
    }

    public float getShownFactor() {
        return this.H.e;
    }

    public b3b getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.H.f) {
            if (this.c == b3b.b || this.x.f) {
                return 1.0f;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public float getVisibleFactor() {
        float f;
        float f2 = this.H.e;
        if (this.c == b3b.b) {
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
        if (this.c == b3b.b) {
            int f2 = lq2.f(this.x.e, this.J, this.I);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float U1 = cm.U1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(U1, U1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d != a3b.a && !TextUtils.isEmpty(this.s)) {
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
            float U12 = cm.U1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(U12, U12, width / 2.0f, height / 2.0f);
            ql2 ql2Var = this.f;
            ql2Var.setBounds(0, 0, (int) width, (int) height);
            ql2Var.setAlpha((int) (f4 * 255.0f));
            ql2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), cm.M(46.0f));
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
    public final void z0(float f, int i) {
    }
}
