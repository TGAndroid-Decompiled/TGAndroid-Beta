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
public final class ofb extends View implements tub {
    private Path E;
    public final boolean F;
    public int G;
    public int H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public final pfb L;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final nfb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    public ofb(pfb pfbVar, Context context) {
        super(context);
        this.L = pfbVar;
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
        nfb[] nfbVarArr = {new nfb(this), null};
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(am.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(am.o());
        textPaint2.setTextSize(am.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, am.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT >= 24) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
            if (jh6.a0) {
                alignment = u8b.a();
            } else {
                Layout.Alignment[] alignmentArr = u8b.a;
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

    public final void b(CharSequence charSequence, kfb kfbVar, kfb kfbVar2, boolean z, boolean z2) {
        boolean z3;
        if (charSequence == null) {
            charSequence = "";
        }
        nfb[] nfbVarArr = this.r;
        CharSequence charSequence2 = nfbVarArr[0].n;
        Pattern pattern = rx6.U1;
        if (charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) {
            z3 = false;
        } else {
            z3 = rx6.M(rx6.d0(djc.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), rx6.d0(djc.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true));
        }
        if (z3) {
            nfb nfbVar = nfbVarArr[0];
            if (nfbVar.o == kfbVar && nfbVar.p == kfbVar2) {
                nfbVar.q = z;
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
            if (nfbVarArr[1] == null) {
                nfbVarArr[1] = new nfb(this);
            }
            nfb nfbVar2 = nfbVarArr[1];
            nfb nfbVar3 = nfbVarArr[0];
            nfbVar2.g(nfbVar3.n, nfbVar3.o, nfbVar3.p);
            nfb nfbVar4 = nfbVarArr[1];
            nfb nfbVar5 = nfbVarArr[0];
            nfbVar4.q = nfbVar5.q;
            nfbVar4.r.e(true, nfbVar5.r.c);
            nfbVarArr[0].g(charSequence, kfbVar, kfbVar2);
            nfb nfbVar6 = nfbVarArr[0];
            nfbVar6.q = z;
            nfbVar6.r.e(true, 0.0f);
            this.I = 1.0f;
            ValueAnimator valueAnimator2 = this.K;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.J = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new oaa(this, (byte) 25));
            this.K.addListener(new ocb(this, (byte) 4));
            this.K.setDuration(180L);
            this.K.setInterpolator(r63.g);
            this.K.start();
            return;
        }
        nfbVarArr[0].g(charSequence, kfbVar, kfbVar2);
        nfbVarArr[0].q = z;
        invalidate();
        this.I = 0.0f;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ofb.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public float getAnimatedHeight() {
        int i = this.H << 1;
        nfb[] nfbVarArr = this.r;
        int i2 = 0;
        int i3 = nfbVarArr[0].l;
        nfb nfbVar = nfbVarArr[1];
        if (nfbVar != null) {
            i2 = nfbVar.l;
        }
        return am.X1(this.I, i3, i2) + i;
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
        nfb nfbVar = this.r[0];
        ofb ofbVar = nfbVar.v;
        an.release(ofbVar, nfbVar.d);
        an.release(ofbVar, nfbVar.f);
        if (nfbVar.h == null) {
            return;
        }
        while (true) {
            lfb[] lfbVarArr = nfbVar.h;
            if (i < lfbVarArr.length) {
                lfb lfbVar = lfbVarArr[i];
                if (lfbVar != null) {
                    an.release(ofbVar, lfbVar.a);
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
        nfb[] nfbVarArr = this.r;
        nfbVarArr[0].b(canvas2, 1.0f - this.I);
        nfb nfbVar = nfbVarArr[1];
        if (nfbVar != null) {
            nfbVar.b(canvas2, this.I);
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
            canvas2.translate(this.n - am.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, am.M(32.0f), this.w.getHeight() + this.H, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - am.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.H, paint2);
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
        this.G = am.M(16.0f);
        this.H = am.M(8.0f);
        int i4 = this.s;
        nfb[] nfbVarArr = this.r;
        int i5 = 0;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.G << 1));
            nfbVarArr[0].e(max);
            nfb nfbVar = nfbVarArr[1];
            if (nfbVar != null) {
                nfbVar.e(max);
            }
        }
        int i6 = this.H << 1;
        int i7 = nfbVarArr[0].l;
        nfb nfbVar2 = nfbVarArr[1];
        if (nfbVar2 != null) {
            i5 = nfbVar2.l;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.X1(this.I, i7, i5) + i6, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ofb.onTouchEvent(android.view.MotionEvent):boolean");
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
        nfb nfbVar;
        kfb kfbVar;
        kfb kfbVar2;
        kfb kfbVar3;
        kfb kfbVar4;
        nfb[] nfbVarArr = this.r;
        nfb nfbVar2 = nfbVarArr[0];
        if ((nfbVar2 != null && (nfbVar2.s == drawable || (((kfbVar3 = nfbVar2.o) != null && kfbVar3.j == drawable) || ((kfbVar4 = nfbVar2.p) != null && kfbVar4.j == drawable)))) || ((nfbVar = nfbVarArr[1]) != null && (nfbVar.s == drawable || (((kfbVar = nfbVar.o) != null && kfbVar.j == drawable) || ((kfbVar2 = nfbVar.p) != null && kfbVar2.j == drawable))))) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
