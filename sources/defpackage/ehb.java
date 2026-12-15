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
public final class ehb extends View implements pwb {
    private Path E;
    public final boolean F;
    public int G;
    public int H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public final fhb L;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final dhb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    public ehb(fhb fhbVar, Context context) {
        super(context);
        this.L = fhbVar;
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
        this.E = new Path();
        this.F = true;
        this.J = false;
        dhb[] dhbVarArr = {new dhb(this), null};
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(bm.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(bm.o());
        textPaint2.setTextSize(bm.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, bm.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT >= 24) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
            if (ii6.a0) {
                alignment = lab.a();
            } else {
                Layout.Alignment[] alignmentArr = lab.a;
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

    public final void b(CharSequence charSequence, ahb ahbVar, ahb ahbVar2, boolean z, boolean z2) {
        boolean z3;
        if (charSequence == null) {
            charSequence = "";
        }
        dhb[] dhbVarArr = this.r;
        CharSequence charSequence2 = dhbVarArr[0].n;
        Pattern pattern = qy6.U1;
        if (charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) {
            z3 = false;
        } else {
            z3 = qy6.M(qy6.d0(glc.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), qy6.d0(glc.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true));
        }
        if (z3) {
            dhb dhbVar = dhbVarArr[0];
            if (dhbVar.o == ahbVar && dhbVar.p == ahbVar2) {
                dhbVar.q = z;
                invalidate();
                return;
            }
        }
        this.y = false;
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.J = false;
        if (z2) {
            if (dhbVarArr[1] == null) {
                dhbVarArr[1] = new dhb(this);
            }
            dhb dhbVar2 = dhbVarArr[1];
            dhb dhbVar3 = dhbVarArr[0];
            dhbVar2.g(dhbVar3.n, dhbVar3.o, dhbVar3.p);
            dhb dhbVar4 = dhbVarArr[1];
            dhb dhbVar5 = dhbVarArr[0];
            dhbVar4.q = dhbVar5.q;
            dhbVar4.r.e(true, dhbVar5.r.c);
            dhbVarArr[0].g(charSequence, ahbVar, ahbVar2);
            dhb dhbVar6 = dhbVarArr[0];
            dhbVar6.q = z;
            dhbVar6.r.e(true, 0.0f);
            this.I = 1.0f;
            ValueAnimator valueAnimator2 = this.K;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.J = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new eaa(this, (byte) 26));
            this.K.addListener(new icb(this, (byte) 5));
            this.K.setDuration(180L);
            this.K.setInterpolator(f73.g);
            this.K.start();
            return;
        }
        dhbVarArr[0].g(charSequence, ahbVar, ahbVar2);
        dhbVarArr[0].q = z;
        invalidate();
        this.I = 0.0f;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ehb.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public float getAnimatedHeight() {
        int i = this.H << 1;
        dhb[] dhbVarArr = this.r;
        int i2 = 0;
        int i3 = dhbVarArr[0].l;
        dhb dhbVar = dhbVarArr[1];
        if (dhbVar != null) {
            i2 = dhbVar.l;
        }
        return bm.X1(this.I, i3, i2) + i;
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
        dhb dhbVar = this.r[0];
        ehb ehbVar = dhbVar.v;
        bn.release(ehbVar, dhbVar.d);
        bn.release(ehbVar, dhbVar.f);
        if (dhbVar.h == null) {
            return;
        }
        while (true) {
            bhb[] bhbVarArr = dhbVar.h;
            if (i < bhbVarArr.length) {
                bhb bhbVar = bhbVarArr[i];
                if (bhbVar != null) {
                    bn.release(ehbVar, bhbVar.a);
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
        dhb[] dhbVarArr = this.r;
        dhbVarArr[0].b(canvas2, 1.0f - this.I);
        dhb dhbVar = dhbVarArr[1];
        if (dhbVar != null) {
            dhbVar.b(canvas2, this.I);
        }
        if (this.w != null) {
            float scrollY = this.h + this.L.getScrollY();
            int i = (int) ((1.0f - Utilities.i(this.x / 0.5f, 1.0f, 0.0f)) * 255.0f);
            Paint paint = this.f;
            paint.setAlpha(i);
            Paint paint2 = this.e;
            paint2.setAlpha(i);
            this.d.setAlpha(i);
            canvas2.save();
            canvas2.translate(this.n - bm.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, bm.M(32.0f), this.w.getHeight() + this.H, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - bm.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.H, paint2);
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
        this.G = bm.M(16.0f);
        this.H = bm.M(8.0f);
        int i4 = this.s;
        dhb[] dhbVarArr = this.r;
        int i5 = 0;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.G << 1));
            dhbVarArr[0].e(max);
            dhb dhbVar = dhbVarArr[1];
            if (dhbVar != null) {
                dhbVar.e(max);
            }
        }
        int i6 = this.H << 1;
        int i7 = dhbVarArr[0].l;
        dhb dhbVar2 = dhbVarArr[1];
        if (dhbVar2 != null) {
            i5 = dhbVar2.l;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.X1(this.I, i7, i5) + i6, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ehb.onTouchEvent(android.view.MotionEvent):boolean");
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
            this.L.invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        dhb dhbVar;
        ahb ahbVar;
        ahb ahbVar2;
        ahb ahbVar3;
        ahb ahbVar4;
        dhb[] dhbVarArr = this.r;
        dhb dhbVar2 = dhbVarArr[0];
        if ((dhbVar2 != null && (dhbVar2.s == drawable || (((ahbVar3 = dhbVar2.o) != null && ahbVar3.j == drawable) || ((ahbVar4 = dhbVar2.p) != null && ahbVar4.j == drawable)))) || ((dhbVar = dhbVarArr[1]) != null && (dhbVar.s == drawable || (((ahbVar = dhbVar.o) != null && ahbVar.j == drawable) || ((ahbVar2 = dhbVar.p) != null && ahbVar2.j == drawable))))) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
