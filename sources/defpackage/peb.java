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
public final class peb extends View implements utb {
    private Path E;
    public final boolean F;
    public int G;
    public int H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public final qeb L;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final oeb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    public peb(qeb qebVar, Context context) {
        super(context);
        this.L = qebVar;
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
        oeb[] oebVarArr = {new oeb(this), null};
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(pl.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(pl.o());
        textPaint2.setTextSize(pl.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, pl.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT >= 24) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
            if (ag6.a0) {
                alignment = u7b.a();
            } else {
                Layout.Alignment[] alignmentArr = u7b.a;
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

    public final void b(CharSequence charSequence, leb lebVar, leb lebVar2, boolean z, boolean z2) {
        boolean z3;
        if (charSequence == null) {
            charSequence = "";
        }
        oeb[] oebVarArr = this.r;
        CharSequence charSequence2 = oebVarArr[0].n;
        Pattern pattern = sw6.U1;
        if (charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) {
            z3 = false;
        } else {
            z3 = sw6.M(sw6.d0(nic.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), sw6.d0(nic.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true));
        }
        if (z3) {
            oeb oebVar = oebVarArr[0];
            if (oebVar.o == lebVar && oebVar.p == lebVar2) {
                oebVar.q = z;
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
            if (oebVarArr[1] == null) {
                oebVarArr[1] = new oeb(this);
            }
            oeb oebVar2 = oebVarArr[1];
            oeb oebVar3 = oebVarArr[0];
            oebVar2.g(oebVar3.n, oebVar3.o, oebVar3.p);
            oeb oebVar4 = oebVarArr[1];
            oeb oebVar5 = oebVarArr[0];
            oebVar4.q = oebVar5.q;
            oebVar4.r.e(true, oebVar5.r.c);
            oebVarArr[0].g(charSequence, lebVar, lebVar2);
            oeb oebVar6 = oebVarArr[0];
            oebVar6.q = z;
            oebVar6.r.e(true, 0.0f);
            this.I = 1.0f;
            ValueAnimator valueAnimator2 = this.K;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.J = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new saa(this, (byte) 23));
            this.K.addListener(new kcb(this, (byte) 2));
            this.K.setDuration(180L);
            this.K.setInterpolator(j63.g);
            this.K.start();
            return;
        }
        oebVarArr[0].g(charSequence, lebVar, lebVar2);
        oebVarArr[0].q = z;
        invalidate();
        this.I = 0.0f;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.peb.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public float getAnimatedHeight() {
        int i = this.H << 1;
        oeb[] oebVarArr = this.r;
        int i2 = 0;
        int i3 = oebVarArr[0].l;
        oeb oebVar = oebVarArr[1];
        if (oebVar != null) {
            i2 = oebVar.l;
        }
        return pl.W1(this.I, i3, i2) + i;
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
        oeb oebVar = this.r[0];
        peb pebVar = oebVar.v;
        pm.release(pebVar, oebVar.d);
        pm.release(pebVar, oebVar.f);
        if (oebVar.h == null) {
            return;
        }
        while (true) {
            meb[] mebVarArr = oebVar.h;
            if (i < mebVarArr.length) {
                meb mebVar = mebVarArr[i];
                if (mebVar != null) {
                    pm.release(pebVar, mebVar.a);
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
        oeb[] oebVarArr = this.r;
        oebVarArr[0].b(canvas2, 1.0f - this.I);
        oeb oebVar = oebVarArr[1];
        if (oebVar != null) {
            oebVar.b(canvas2, this.I);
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
            canvas2.translate(this.n - pl.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, pl.M(32.0f), this.w.getHeight() + this.H, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - pl.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.H, paint2);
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
        this.G = pl.M(16.0f);
        this.H = pl.M(8.0f);
        int i4 = this.s;
        oeb[] oebVarArr = this.r;
        int i5 = 0;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.G << 1));
            oebVarArr[0].e(max);
            oeb oebVar = oebVarArr[1];
            if (oebVar != null) {
                oebVar.e(max);
            }
        }
        int i6 = this.H << 1;
        int i7 = oebVarArr[0].l;
        oeb oebVar2 = oebVarArr[1];
        if (oebVar2 != null) {
            i5 = oebVar2.l;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.W1(this.I, i7, i5) + i6, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.peb.onTouchEvent(android.view.MotionEvent):boolean");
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
        oeb oebVar;
        leb lebVar;
        leb lebVar2;
        leb lebVar3;
        leb lebVar4;
        oeb[] oebVarArr = this.r;
        oeb oebVar2 = oebVarArr[0];
        if ((oebVar2 != null && (oebVar2.s == drawable || (((lebVar3 = oebVar2.o) != null && lebVar3.j == drawable) || ((lebVar4 = oebVar2.p) != null && lebVar4.j == drawable)))) || ((oebVar = oebVarArr[1]) != null && (oebVar.s == drawable || (((lebVar = oebVar.o) != null && lebVar.j == drawable) || ((lebVar2 = oebVar.p) != null && lebVar2.j == drawable))))) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
