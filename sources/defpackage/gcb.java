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
public final class gcb extends View implements mrb {
    private Path E;
    public final boolean F;
    public int G;
    public int H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public final hcb L;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final fcb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    public gcb(hcb hcbVar, Context context) {
        super(context);
        this.L = hcbVar;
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
        fcb[] fcbVarArr = {new fcb(this), null};
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(gl.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(gl.o());
        textPaint2.setTextSize(gl.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, gl.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT >= 24) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
            if (ve6.a0) {
                alignment = m5b.a();
            } else {
                Layout.Alignment[] alignmentArr = m5b.a;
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

    public final void b(CharSequence charSequence, ccb ccbVar, ccb ccbVar2, boolean z, boolean z2) {
        boolean z3;
        if (charSequence == null) {
            charSequence = "";
        }
        fcb[] fcbVarArr = this.r;
        CharSequence charSequence2 = fcbVarArr[0].n;
        Pattern pattern = ov6.U1;
        if (charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) {
            z3 = false;
        } else {
            z3 = ov6.M(ov6.d0(bgc.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), ov6.d0(bgc.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true));
        }
        if (z3) {
            fcb fcbVar = fcbVarArr[0];
            if (fcbVar.o == ccbVar && fcbVar.p == ccbVar2) {
                fcbVar.q = z;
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
            if (fcbVarArr[1] == null) {
                fcbVarArr[1] = new fcb(this);
            }
            fcb fcbVar2 = fcbVarArr[1];
            fcb fcbVar3 = fcbVarArr[0];
            fcbVar2.g(fcbVar3.n, fcbVar3.o, fcbVar3.p);
            fcb fcbVar4 = fcbVarArr[1];
            fcb fcbVar5 = fcbVarArr[0];
            fcbVar4.q = fcbVar5.q;
            fcbVar4.r.e(true, fcbVar5.r.c);
            fcbVarArr[0].g(charSequence, ccbVar, ccbVar2);
            fcb fcbVar6 = fcbVarArr[0];
            fcbVar6.q = z;
            fcbVar6.r.e(true, 0.0f);
            this.I = 1.0f;
            ValueAnimator valueAnimator2 = this.K;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.J = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new mia(this, (byte) 19));
            this.K.addListener(new ya9(this, (byte) 28));
            this.K.setDuration(180L);
            this.K.setInterpolator(q53.g);
            this.K.start();
            return;
        }
        fcbVarArr[0].g(charSequence, ccbVar, ccbVar2);
        fcbVarArr[0].q = z;
        invalidate();
        this.I = 0.0f;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gcb.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public float getAnimatedHeight() {
        int i = this.H << 1;
        fcb[] fcbVarArr = this.r;
        int i2 = 0;
        int i3 = fcbVarArr[0].l;
        fcb fcbVar = fcbVarArr[1];
        if (fcbVar != null) {
            i2 = fcbVar.l;
        }
        return gl.V1(this.I, i3, i2) + i;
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
        fcb fcbVar = this.r[0];
        gcb gcbVar = fcbVar.v;
        gm.release(gcbVar, fcbVar.d);
        gm.release(gcbVar, fcbVar.f);
        if (fcbVar.h == null) {
            return;
        }
        while (true) {
            dcb[] dcbVarArr = fcbVar.h;
            if (i < dcbVarArr.length) {
                dcb dcbVar = dcbVarArr[i];
                if (dcbVar != null) {
                    gm.release(gcbVar, dcbVar.a);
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
        fcb[] fcbVarArr = this.r;
        fcbVarArr[0].b(canvas2, 1.0f - this.I);
        fcb fcbVar = fcbVarArr[1];
        if (fcbVar != null) {
            fcbVar.b(canvas2, this.I);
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
            canvas2.translate(this.n - gl.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, gl.M(32.0f), this.w.getHeight() + this.H, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - gl.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.H, paint2);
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
        this.G = gl.M(16.0f);
        this.H = gl.M(8.0f);
        int i4 = this.s;
        fcb[] fcbVarArr = this.r;
        int i5 = 0;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.G << 1));
            fcbVarArr[0].e(max);
            fcb fcbVar = fcbVarArr[1];
            if (fcbVar != null) {
                fcbVar.e(max);
            }
        }
        int i6 = this.H << 1;
        int i7 = fcbVarArr[0].l;
        fcb fcbVar2 = fcbVarArr[1];
        if (fcbVar2 != null) {
            i5 = fcbVar2.l;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.V1(this.I, i7, i5) + i6, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gcb.onTouchEvent(android.view.MotionEvent):boolean");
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
        fcb fcbVar;
        ccb ccbVar;
        ccb ccbVar2;
        ccb ccbVar3;
        ccb ccbVar4;
        fcb[] fcbVarArr = this.r;
        fcb fcbVar2 = fcbVarArr[0];
        if ((fcbVar2 != null && (fcbVar2.s == drawable || (((ccbVar3 = fcbVar2.o) != null && ccbVar3.j == drawable) || ((ccbVar4 = fcbVar2.p) != null && ccbVar4.j == drawable)))) || ((fcbVar = fcbVarArr[1]) != null && (fcbVar.s == drawable || (((ccbVar = fcbVar.o) != null && ccbVar.j == drawable) || ((ccbVar2 = fcbVar.p) != null && ccbVar2.j == drawable))))) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
