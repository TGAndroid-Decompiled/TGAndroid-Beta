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
public final class dab extends View implements kpb {
    private Path E;
    public final boolean F;
    public int G;
    public int H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public final eab L;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final cab[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    public dab(eab eabVar, Context context) {
        super(context);
        this.L = eabVar;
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
        cab[] cabVarArr = {new cab(this), null};
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(hm.L(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(hm.o());
        textPaint2.setTextSize(hm.L(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, hm.L(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT >= 24) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
            if (nd6.a0) {
                alignment = i3b.a();
            } else {
                Layout.Alignment[] alignmentArr = i3b.a;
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

    public final void b(CharSequence charSequence, y9b y9bVar, y9b y9bVar2, boolean z, boolean z2) {
        boolean z3;
        if (charSequence == null) {
            charSequence = "";
        }
        cab[] cabVarArr = this.r;
        CharSequence charSequence2 = cabVarArr[0].n;
        Pattern pattern = iu6.U1;
        if (charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) {
            z3 = false;
        } else {
            z3 = iu6.M(iu6.d0(aec.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), iu6.d0(aec.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true));
        }
        if (z3) {
            cab cabVar = cabVarArr[0];
            if (cabVar.o == y9bVar && cabVar.p == y9bVar2) {
                cabVar.q = z;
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
            if (cabVarArr[1] == null) {
                cabVarArr[1] = new cab(this);
            }
            cab cabVar2 = cabVarArr[1];
            cab cabVar3 = cabVarArr[0];
            cabVar2.g(cabVar3.n, cabVar3.o, cabVar3.p);
            cab cabVar4 = cabVarArr[1];
            cab cabVar5 = cabVarArr[0];
            cabVar4.q = cabVar5.q;
            cabVar4.r.e(true, cabVar5.r.c);
            cabVarArr[0].g(charSequence, y9bVar, y9bVar2);
            cab cabVar6 = cabVarArr[0];
            cabVar6.q = z;
            cabVar6.r.e(true, 0.0f);
            this.I = 1.0f;
            ValueAnimator valueAnimator2 = this.K;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.J = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new pia(this, (byte) 17));
            this.K.addListener(new z89(this, (byte) 28));
            this.K.setDuration(180L);
            this.K.setInterpolator(r53.g);
            this.K.start();
            return;
        }
        cabVarArr[0].g(charSequence, y9bVar, y9bVar2);
        cabVarArr[0].q = z;
        invalidate();
        this.I = 0.0f;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dab.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public float getAnimatedHeight() {
        int i = this.H << 1;
        cab[] cabVarArr = this.r;
        int i2 = 0;
        int i3 = cabVarArr[0].l;
        cab cabVar = cabVarArr[1];
        if (cabVar != null) {
            i2 = cabVar.l;
        }
        return hm.U1(this.I, i3, i2) + i;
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
        cab cabVar = this.r[0];
        dab dabVar = cabVar.v;
        hn.release(dabVar, cabVar.d);
        hn.release(dabVar, cabVar.f);
        if (cabVar.h == null) {
            return;
        }
        while (true) {
            z9b[] z9bVarArr = cabVar.h;
            if (i < z9bVarArr.length) {
                z9b z9bVar = z9bVarArr[i];
                if (z9bVar != null) {
                    hn.release(dabVar, z9bVar.a);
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
        cab[] cabVarArr = this.r;
        cabVarArr[0].b(canvas2, 1.0f - this.I);
        cab cabVar = cabVarArr[1];
        if (cabVar != null) {
            cabVar.b(canvas2, this.I);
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
            canvas2.translate(this.n - hm.L(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, hm.L(32.0f), this.w.getHeight() + this.H, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - hm.L(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.H, paint2);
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
        this.G = hm.L(16.0f);
        this.H = hm.L(8.0f);
        int i4 = this.s;
        cab[] cabVarArr = this.r;
        int i5 = 0;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.G << 1));
            cabVarArr[0].e(max);
            cab cabVar = cabVarArr[1];
            if (cabVar != null) {
                cabVar.e(max);
            }
        }
        int i6 = this.H << 1;
        int i7 = cabVarArr[0].l;
        cab cabVar2 = cabVarArr[1];
        if (cabVar2 != null) {
            i5 = cabVar2.l;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.U1(this.I, i7, i5) + i6, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dab.onTouchEvent(android.view.MotionEvent):boolean");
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
        cab cabVar;
        y9b y9bVar;
        y9b y9bVar2;
        y9b y9bVar3;
        y9b y9bVar4;
        cab[] cabVarArr = this.r;
        cab cabVar2 = cabVarArr[0];
        if ((cabVar2 != null && (cabVar2.s == drawable || (((y9bVar3 = cabVar2.o) != null && y9bVar3.j == drawable) || ((y9bVar4 = cabVar2.p) != null && y9bVar4.j == drawable)))) || ((cabVar = cabVarArr[1]) != null && (cabVar.s == drawable || (((y9bVar = cabVar.o) != null && y9bVar.j == drawable) || ((y9bVar2 = cabVar.p) != null && y9bVar2.j == drawable))))) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
