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
public final class dcb extends View implements jrb {
    private Path E;
    public final boolean F;
    public int G;
    public int H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public final ecb L;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final ccb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    public dcb(ecb ecbVar, Context context) {
        super(context);
        this.L = ecbVar;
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
        ccb[] ccbVarArr = {new ccb(this), null};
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
                alignment = j5b.a();
            } else {
                Layout.Alignment[] alignmentArr = j5b.a;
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

    public final void b(CharSequence charSequence, zbb zbbVar, zbb zbbVar2, boolean z, boolean z2) {
        boolean z3;
        if (charSequence == null) {
            charSequence = "";
        }
        ccb[] ccbVarArr = this.r;
        CharSequence charSequence2 = ccbVarArr[0].n;
        Pattern pattern = nv6.U1;
        if (charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) {
            z3 = false;
        } else {
            z3 = nv6.M(nv6.d0(yfc.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), nv6.d0(yfc.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true));
        }
        if (z3) {
            ccb ccbVar = ccbVarArr[0];
            if (ccbVar.o == zbbVar && ccbVar.p == zbbVar2) {
                ccbVar.q = z;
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
            if (ccbVarArr[1] == null) {
                ccbVarArr[1] = new ccb(this);
            }
            ccb ccbVar2 = ccbVarArr[1];
            ccb ccbVar3 = ccbVarArr[0];
            ccbVar2.g(ccbVar3.n, ccbVar3.o, ccbVar3.p);
            ccb ccbVar4 = ccbVarArr[1];
            ccb ccbVar5 = ccbVarArr[0];
            ccbVar4.q = ccbVar5.q;
            ccbVar4.r.e(true, ccbVar5.r.c);
            ccbVarArr[0].g(charSequence, zbbVar, zbbVar2);
            ccb ccbVar6 = ccbVarArr[0];
            ccbVar6.q = z;
            ccbVar6.r.e(true, 0.0f);
            this.I = 1.0f;
            ValueAnimator valueAnimator2 = this.K;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.J = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new jia(this, (byte) 19));
            this.K.addListener(new va9(this, (byte) 28));
            this.K.setDuration(180L);
            this.K.setInterpolator(q53.g);
            this.K.start();
            return;
        }
        ccbVarArr[0].g(charSequence, zbbVar, zbbVar2);
        ccbVarArr[0].q = z;
        invalidate();
        this.I = 0.0f;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dcb.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public float getAnimatedHeight() {
        int i = this.H << 1;
        ccb[] ccbVarArr = this.r;
        int i2 = 0;
        int i3 = ccbVarArr[0].l;
        ccb ccbVar = ccbVarArr[1];
        if (ccbVar != null) {
            i2 = ccbVar.l;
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
        ccb ccbVar = this.r[0];
        dcb dcbVar = ccbVar.v;
        gm.release(dcbVar, ccbVar.d);
        gm.release(dcbVar, ccbVar.f);
        if (ccbVar.h == null) {
            return;
        }
        while (true) {
            acb[] acbVarArr = ccbVar.h;
            if (i < acbVarArr.length) {
                acb acbVar = acbVarArr[i];
                if (acbVar != null) {
                    gm.release(dcbVar, acbVar.a);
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
        ccb[] ccbVarArr = this.r;
        ccbVarArr[0].b(canvas2, 1.0f - this.I);
        ccb ccbVar = ccbVarArr[1];
        if (ccbVar != null) {
            ccbVar.b(canvas2, this.I);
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
        ccb[] ccbVarArr = this.r;
        int i5 = 0;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.G << 1));
            ccbVarArr[0].e(max);
            ccb ccbVar = ccbVarArr[1];
            if (ccbVar != null) {
                ccbVar.e(max);
            }
        }
        int i6 = this.H << 1;
        int i7 = ccbVarArr[0].l;
        ccb ccbVar2 = ccbVarArr[1];
        if (ccbVar2 != null) {
            i5 = ccbVar2.l;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.V1(this.I, i7, i5) + i6, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dcb.onTouchEvent(android.view.MotionEvent):boolean");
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
        ccb ccbVar;
        zbb zbbVar;
        zbb zbbVar2;
        zbb zbbVar3;
        zbb zbbVar4;
        ccb[] ccbVarArr = this.r;
        ccb ccbVar2 = ccbVarArr[0];
        if ((ccbVar2 != null && (ccbVar2.s == drawable || (((zbbVar3 = ccbVar2.o) != null && zbbVar3.j == drawable) || ((zbbVar4 = ccbVar2.p) != null && zbbVar4.j == drawable)))) || ((ccbVar = ccbVarArr[1]) != null && (ccbVar.s == drawable || (((zbbVar = ccbVar.o) != null && zbbVar.j == drawable) || ((zbbVar2 = ccbVar.p) != null && zbbVar2.j == drawable))))) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
