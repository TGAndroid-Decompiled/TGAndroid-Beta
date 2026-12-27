package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class pqb extends View implements ypd {
    private Path H;
    public final boolean I;
    public int J;
    public int K;
    public float L;
    public boolean M;
    public ValueAnimator N;
    public final qqb O;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final oqb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    public pqb(qqb qqbVar, Context context) {
        super(context);
        this.O = qqbVar;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        this.r = r7;
        this.s = 0;
        this.H = new Path();
        this.I = true;
        this.M = false;
        oqb[] oqbVarArr = {new oqb(this), null};
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(an.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(an.o());
        textPaint2.setTextSize(an.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, an.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT >= 24) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
            if (qo6.a0) {
                alignment = xjb.a();
            } else {
                Layout.Alignment[] alignmentArr = xjb.a;
                if (alignmentArr.length >= 5) {
                    alignment = alignmentArr[3];
                } else {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                }
            }
            return hyphenationFrequency.setAlignment(alignment).build();
        }
        return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    public final void b(CharSequence charSequence, lqb lqbVar, lqb lqbVar2, boolean z, boolean z2) {
        boolean z3;
        if (charSequence == null) {
            charSequence = "";
        }
        oqb[] oqbVarArr = this.r;
        CharSequence charSequence2 = oqbVarArr[0].n;
        Pattern pattern = q57.X1;
        if (charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) {
            z3 = false;
        } else {
            z3 = q57.N(q57.e0(mfe.w0).Z(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), q57.e0(mfe.w0).Z(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true));
        }
        if (z3) {
            oqb oqbVar = oqbVarArr[0];
            if (oqbVar.o == lqbVar && oqbVar.p == lqbVar2) {
                oqbVar.q = z;
                invalidate();
                return;
            }
        }
        this.y = false;
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M = false;
        if (z2) {
            if (oqbVarArr[1] == null) {
                oqbVarArr[1] = new oqb(this);
            }
            oqb oqbVar2 = oqbVarArr[1];
            oqb oqbVar3 = oqbVarArr[0];
            oqbVar2.g(oqbVar3.n, oqbVar3.o, oqbVar3.p);
            oqb oqbVar4 = oqbVarArr[1];
            oqb oqbVar5 = oqbVarArr[0];
            oqbVar4.q = oqbVar5.q;
            oqbVar4.r.f(true, oqbVar5.r.c);
            oqbVarArr[0].g(charSequence, lqbVar, lqbVar2);
            oqb oqbVar6 = oqbVarArr[0];
            oqbVar6.q = z;
            oqbVar6.r.f(true, 0.0f);
            this.L = 1.0f;
            ValueAnimator valueAnimator2 = this.N;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.M = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, 0.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new fga(this, (byte) 29));
            this.N.addListener(new wcb(this, (byte) 8));
            this.N.setDuration(180L);
            this.N.setInterpolator(d93.g);
            this.N.start();
            return;
        }
        oqbVarArr[0].g(charSequence, lqbVar, lqbVar2);
        oqbVarArr[0].q = z;
        invalidate();
        this.L = 0.0f;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pqb.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public float getAnimatedHeight() {
        int i = this.K << 1;
        oqb[] oqbVarArr = this.r;
        int i2 = 0;
        int i3 = oqbVarArr[0].l;
        oqb oqbVar = oqbVarArr[1];
        if (oqbVar != null) {
            i2 = oqbVar.l;
        }
        return an.Y1(this.L, i3, i2) + i;
    }

    public Paint getPaint() {
        return this.c;
    }

    @Override
    public Layout getStaticTextLayout() {
        return this.r[0].e;
    }

    @Override
    public CharSequence getText() {
        return this.r[0].n;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        oqb oqbVar = this.r[0];
        pqb pqbVar = oqbVar.v;
        ao.release(pqbVar, oqbVar.d);
        ao.release(pqbVar, oqbVar.f);
        if (oqbVar.h == null) {
            return;
        }
        while (true) {
            mqb[] mqbVarArr = oqbVar.h;
            if (i < mqbVarArr.length) {
                mqb mqbVar = mqbVarArr[i];
                if (mqbVar != null) {
                    ao.release(pqbVar, mqbVar.a);
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.w != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        oqb[] oqbVarArr = this.r;
        oqbVarArr[0].b(canvas2, 1.0f - this.L);
        oqb oqbVar = oqbVarArr[1];
        if (oqbVar != null) {
            oqbVar.b(canvas2, this.L);
        }
        if (this.w != null) {
            float scrollY = this.h + this.O.getScrollY();
            int i = (int) ((1.0f - Utilities.i(this.x / 0.5f, 1.0f, 0.0f)) * 255.0f);
            Paint paint = this.f;
            paint.setAlpha(i);
            Paint paint2 = this.e;
            paint2.setAlpha(i);
            this.d.setAlpha(i);
            canvas2.save();
            canvas2.translate(this.n - an.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, an.M(32.0f), this.w.getHeight() + this.K, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - an.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.K, paint2);
            canvas2.save();
            canvas2.translate(this.n, scrollY);
            this.w.draw(canvas2);
            canvas2.restore();
        }
        canvas2.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = (i2 + i) << 16;
        this.J = an.M(16.0f);
        this.K = an.M(8.0f);
        int i4 = this.s;
        oqb[] oqbVarArr = this.r;
        int i5 = 0;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.J << 1));
            oqbVarArr[0].e(max);
            oqb oqbVar = oqbVarArr[1];
            if (oqbVar != null) {
                oqbVar.e(max);
            }
        }
        int i6 = this.K << 1;
        int i7 = oqbVarArr[0].l;
        oqb oqbVar2 = oqbVarArr[1];
        if (oqbVar2 != null) {
            i5 = oqbVar2.l;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.Y1(this.L, i7, i5) + i6, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pqb.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public void setPressed(boolean z) {
        boolean z2;
        if (z != isPressed()) {
            z2 = true;
        } else {
            z2 = false;
        }
        super.setPressed(z);
        if (z2) {
            invalidate();
        }
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.O.invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        oqb oqbVar;
        lqb lqbVar;
        lqb lqbVar2;
        lqb lqbVar3;
        lqb lqbVar4;
        oqb[] oqbVarArr = this.r;
        oqb oqbVar2 = oqbVarArr[0];
        if ((oqbVar2 != null && (oqbVar2.s == drawable || (((lqbVar3 = oqbVar2.o) != null && lqbVar3.j == drawable) || ((lqbVar4 = oqbVar2.p) != null && lqbVar4.j == drawable)))) || ((oqbVar = oqbVarArr[1]) != null && (oqbVar.s == drawable || (((lqbVar = oqbVar.o) != null && lqbVar.j == drawable) || ((lqbVar2 = oqbVar.p) != null && lqbVar2.j == drawable))))) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
