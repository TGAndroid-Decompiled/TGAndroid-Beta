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
public final class adb extends View implements hsb {
    private Path E;
    public final boolean F;
    public int G;
    public int H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public final bdb L;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final zcb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    public adb(bdb bdbVar, Context context) {
        super(context);
        this.L = bdbVar;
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
        zcb[] zcbVarArr = {new zcb(this), null};
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(ol.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(ol.o());
        textPaint2.setTextSize(ol.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, ol.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT >= 24) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
            if (pf6.a0) {
                alignment = g6b.a();
            } else {
                Layout.Alignment[] alignmentArr = g6b.a;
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

    public final void b(CharSequence charSequence, wcb wcbVar, wcb wcbVar2, boolean z, boolean z2) {
        boolean z3;
        if (charSequence == null) {
            charSequence = "";
        }
        zcb[] zcbVarArr = this.r;
        CharSequence charSequence2 = zcbVarArr[0].n;
        Pattern pattern = hw6.U1;
        if (charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) {
            z3 = false;
        } else {
            z3 = hw6.M(hw6.d0(ygc.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), hw6.d0(ygc.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true));
        }
        if (z3) {
            zcb zcbVar = zcbVarArr[0];
            if (zcbVar.o == wcbVar && zcbVar.p == wcbVar2) {
                zcbVar.q = z;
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
            if (zcbVarArr[1] == null) {
                zcbVarArr[1] = new zcb(this);
            }
            zcb zcbVar2 = zcbVarArr[1];
            zcb zcbVar3 = zcbVarArr[0];
            zcbVar2.g(zcbVar3.n, zcbVar3.o, zcbVar3.p);
            zcb zcbVar4 = zcbVarArr[1];
            zcb zcbVar5 = zcbVarArr[0];
            zcbVar4.q = zcbVar5.q;
            zcbVar4.r.e(true, zcbVar5.r.c);
            zcbVarArr[0].g(charSequence, wcbVar, wcbVar2);
            zcb zcbVar6 = zcbVarArr[0];
            zcbVar6.q = z;
            zcbVar6.r.e(true, 0.0f);
            this.I = 1.0f;
            ValueAnimator valueAnimator2 = this.K;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.J = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new dja(this, (byte) 19));
            this.K.addListener(new rb9(this, (byte) 28));
            this.K.setDuration(180L);
            this.K.setInterpolator(j63.g);
            this.K.start();
            return;
        }
        zcbVarArr[0].g(charSequence, wcbVar, wcbVar2);
        zcbVarArr[0].q = z;
        invalidate();
        this.I = 0.0f;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.adb.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public float getAnimatedHeight() {
        int i = this.H << 1;
        zcb[] zcbVarArr = this.r;
        int i2 = 0;
        int i3 = zcbVarArr[0].l;
        zcb zcbVar = zcbVarArr[1];
        if (zcbVar != null) {
            i2 = zcbVar.l;
        }
        return ol.V1(this.I, i3, i2) + i;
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
        zcb zcbVar = this.r[0];
        adb adbVar = zcbVar.v;
        om.release(adbVar, zcbVar.d);
        om.release(adbVar, zcbVar.f);
        if (zcbVar.h == null) {
            return;
        }
        while (true) {
            xcb[] xcbVarArr = zcbVar.h;
            if (i < xcbVarArr.length) {
                xcb xcbVar = xcbVarArr[i];
                if (xcbVar != null) {
                    om.release(adbVar, xcbVar.a);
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
        zcb[] zcbVarArr = this.r;
        zcbVarArr[0].b(canvas2, 1.0f - this.I);
        zcb zcbVar = zcbVarArr[1];
        if (zcbVar != null) {
            zcbVar.b(canvas2, this.I);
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
            canvas2.translate(this.n - ol.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, ol.M(32.0f), this.w.getHeight() + this.H, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - ol.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.H, paint2);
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
        this.G = ol.M(16.0f);
        this.H = ol.M(8.0f);
        int i4 = this.s;
        zcb[] zcbVarArr = this.r;
        int i5 = 0;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.G << 1));
            zcbVarArr[0].e(max);
            zcb zcbVar = zcbVarArr[1];
            if (zcbVar != null) {
                zcbVar.e(max);
            }
        }
        int i6 = this.H << 1;
        int i7 = zcbVarArr[0].l;
        zcb zcbVar2 = zcbVarArr[1];
        if (zcbVar2 != null) {
            i5 = zcbVar2.l;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.V1(this.I, i7, i5) + i6, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.adb.onTouchEvent(android.view.MotionEvent):boolean");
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
        zcb zcbVar;
        wcb wcbVar;
        wcb wcbVar2;
        wcb wcbVar3;
        wcb wcbVar4;
        zcb[] zcbVarArr = this.r;
        zcb zcbVar2 = zcbVarArr[0];
        if ((zcbVar2 != null && (zcbVar2.s == drawable || (((wcbVar3 = zcbVar2.o) != null && wcbVar3.j == drawable) || ((wcbVar4 = zcbVar2.p) != null && wcbVar4.j == drawable)))) || ((zcbVar = zcbVarArr[1]) != null && (zcbVar.s == drawable || (((wcbVar = zcbVar.o) != null && wcbVar.j == drawable) || ((wcbVar2 = zcbVar.p) != null && wcbVar2.j == drawable))))) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
