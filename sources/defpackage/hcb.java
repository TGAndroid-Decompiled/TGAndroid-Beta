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
public final class hcb extends View implements orb {
    private Path E;
    public final boolean F;
    public int G;
    public int H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public final icb L;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final gcb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    public hcb(icb icbVar, Context context) {
        super(context);
        this.L = icbVar;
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
        gcb[] gcbVarArr = {new gcb(this), null};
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
            if (ue6.a0) {
                alignment = n5b.a();
            } else {
                Layout.Alignment[] alignmentArr = n5b.a;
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

    public final void b(CharSequence charSequence, dcb dcbVar, dcb dcbVar2, boolean z, boolean z2) {
        boolean z3;
        if (charSequence == null) {
            charSequence = "";
        }
        gcb[] gcbVarArr = this.r;
        CharSequence charSequence2 = gcbVarArr[0].n;
        Pattern pattern = nv6.U1;
        if (charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) {
            z3 = false;
        } else {
            z3 = nv6.M(nv6.d0(dgc.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), nv6.d0(dgc.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true));
        }
        if (z3) {
            gcb gcbVar = gcbVarArr[0];
            if (gcbVar.o == dcbVar && gcbVar.p == dcbVar2) {
                gcbVar.q = z;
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
            if (gcbVarArr[1] == null) {
                gcbVarArr[1] = new gcb(this);
            }
            gcb gcbVar2 = gcbVarArr[1];
            gcb gcbVar3 = gcbVarArr[0];
            gcbVar2.g(gcbVar3.n, gcbVar3.o, gcbVar3.p);
            gcb gcbVar4 = gcbVarArr[1];
            gcb gcbVar5 = gcbVarArr[0];
            gcbVar4.q = gcbVar5.q;
            gcbVar4.r.e(true, gcbVar5.r.c);
            gcbVarArr[0].g(charSequence, dcbVar, dcbVar2);
            gcb gcbVar6 = gcbVarArr[0];
            gcbVar6.q = z;
            gcbVar6.r.e(true, 0.0f);
            this.I = 1.0f;
            ValueAnimator valueAnimator2 = this.K;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.J = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new nia(this, (byte) 19));
            this.K.addListener(new za9(this, (byte) 28));
            this.K.setDuration(180L);
            this.K.setInterpolator(q53.g);
            this.K.start();
            return;
        }
        gcbVarArr[0].g(charSequence, dcbVar, dcbVar2);
        gcbVarArr[0].q = z;
        invalidate();
        this.I = 0.0f;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hcb.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public float getAnimatedHeight() {
        int i = this.H << 1;
        gcb[] gcbVarArr = this.r;
        int i2 = 0;
        int i3 = gcbVarArr[0].l;
        gcb gcbVar = gcbVarArr[1];
        if (gcbVar != null) {
            i2 = gcbVar.l;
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
        gcb gcbVar = this.r[0];
        hcb hcbVar = gcbVar.v;
        gm.release(hcbVar, gcbVar.d);
        gm.release(hcbVar, gcbVar.f);
        if (gcbVar.h == null) {
            return;
        }
        while (true) {
            ecb[] ecbVarArr = gcbVar.h;
            if (i < ecbVarArr.length) {
                ecb ecbVar = ecbVarArr[i];
                if (ecbVar != null) {
                    gm.release(hcbVar, ecbVar.a);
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
        gcb[] gcbVarArr = this.r;
        gcbVarArr[0].b(canvas2, 1.0f - this.I);
        gcb gcbVar = gcbVarArr[1];
        if (gcbVar != null) {
            gcbVar.b(canvas2, this.I);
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
        gcb[] gcbVarArr = this.r;
        int i5 = 0;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.G << 1));
            gcbVarArr[0].e(max);
            gcb gcbVar = gcbVarArr[1];
            if (gcbVar != null) {
                gcbVar.e(max);
            }
        }
        int i6 = this.H << 1;
        int i7 = gcbVarArr[0].l;
        gcb gcbVar2 = gcbVarArr[1];
        if (gcbVar2 != null) {
            i5 = gcbVar2.l;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.V1(this.I, i7, i5) + i6, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hcb.onTouchEvent(android.view.MotionEvent):boolean");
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
        gcb gcbVar;
        dcb dcbVar;
        dcb dcbVar2;
        dcb dcbVar3;
        dcb dcbVar4;
        gcb[] gcbVarArr = this.r;
        gcb gcbVar2 = gcbVarArr[0];
        if ((gcbVar2 != null && (gcbVar2.s == drawable || (((dcbVar3 = gcbVar2.o) != null && dcbVar3.j == drawable) || ((dcbVar4 = gcbVar2.p) != null && dcbVar4.j == drawable)))) || ((gcbVar = gcbVarArr[1]) != null && (gcbVar.s == drawable || (((dcbVar = gcbVar.o) != null && dcbVar.j == drawable) || ((dcbVar2 = gcbVar.p) != null && dcbVar2.j == drawable))))) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
