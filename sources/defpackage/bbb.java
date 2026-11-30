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
public final class bbb extends View implements gqb {
    private Path E;
    public final boolean F;
    public int G;
    public int H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public final cbb L;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final abb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    public bbb(cbb cbbVar, Context context) {
        super(context);
        this.L = cbbVar;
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
        abb[] abbVarArr = {new abb(this), null};
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(hl.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(hl.o());
        textPaint2.setTextSize(hl.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, hl.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT >= 24) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
            if (xd6.a0) {
                alignment = i4b.a();
            } else {
                Layout.Alignment[] alignmentArr = i4b.a;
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

    public final void b(CharSequence charSequence, xab xabVar, xab xabVar2, boolean z, boolean z2) {
        boolean z3;
        if (charSequence == null) {
            charSequence = "";
        }
        abb[] abbVarArr = this.r;
        CharSequence charSequence2 = abbVarArr[0].n;
        Pattern pattern = qu6.U1;
        if (charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) {
            z3 = false;
        } else {
            z3 = qu6.M(qu6.d0(wec.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), qu6.d0(wec.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true));
        }
        if (z3) {
            abb abbVar = abbVarArr[0];
            if (abbVar.o == xabVar && abbVar.p == xabVar2) {
                abbVar.q = z;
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
            if (abbVarArr[1] == null) {
                abbVarArr[1] = new abb(this);
            }
            abb abbVar2 = abbVarArr[1];
            abb abbVar3 = abbVarArr[0];
            abbVar2.g(abbVar3.n, abbVar3.o, abbVar3.p);
            abb abbVar4 = abbVarArr[1];
            abb abbVar5 = abbVarArr[0];
            abbVar4.q = abbVar5.q;
            abbVar4.r.e(true, abbVar5.r.c);
            abbVarArr[0].g(charSequence, xabVar, xabVar2);
            abb abbVar6 = abbVarArr[0];
            abbVar6.q = z;
            abbVar6.r.e(true, 0.0f);
            this.I = 1.0f;
            ValueAnimator valueAnimator2 = this.K;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.J = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new opa(this, (byte) 15));
            this.K.addListener(new gs9(this, (byte) 26));
            this.K.setDuration(180L);
            this.K.setInterpolator(v43.g);
            this.K.start();
            return;
        }
        abbVarArr[0].g(charSequence, xabVar, xabVar2);
        abbVarArr[0].q = z;
        invalidate();
        this.I = 0.0f;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bbb.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public float getAnimatedHeight() {
        int i = this.H << 1;
        abb[] abbVarArr = this.r;
        int i2 = 0;
        int i3 = abbVarArr[0].l;
        abb abbVar = abbVarArr[1];
        if (abbVar != null) {
            i2 = abbVar.l;
        }
        return hl.V1(this.I, i3, i2) + i;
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
        abb abbVar = this.r[0];
        bbb bbbVar = abbVar.v;
        hm.release(bbbVar, abbVar.d);
        hm.release(bbbVar, abbVar.f);
        if (abbVar.h == null) {
            return;
        }
        while (true) {
            yab[] yabVarArr = abbVar.h;
            if (i < yabVarArr.length) {
                yab yabVar = yabVarArr[i];
                if (yabVar != null) {
                    hm.release(bbbVar, yabVar.a);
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
        abb[] abbVarArr = this.r;
        abbVarArr[0].b(canvas2, 1.0f - this.I);
        abb abbVar = abbVarArr[1];
        if (abbVar != null) {
            abbVar.b(canvas2, this.I);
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
            canvas2.translate(this.n - hl.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, hl.M(32.0f), this.w.getHeight() + this.H, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - hl.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.H, paint2);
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
        this.G = hl.M(16.0f);
        this.H = hl.M(8.0f);
        int i4 = this.s;
        abb[] abbVarArr = this.r;
        int i5 = 0;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.G << 1));
            abbVarArr[0].e(max);
            abb abbVar = abbVarArr[1];
            if (abbVar != null) {
                abbVar.e(max);
            }
        }
        int i6 = this.H << 1;
        int i7 = abbVarArr[0].l;
        abb abbVar2 = abbVarArr[1];
        if (abbVar2 != null) {
            i5 = abbVar2.l;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.V1(this.I, i7, i5) + i6, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bbb.onTouchEvent(android.view.MotionEvent):boolean");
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
        abb abbVar;
        xab xabVar;
        xab xabVar2;
        xab xabVar3;
        xab xabVar4;
        abb[] abbVarArr = this.r;
        abb abbVar2 = abbVarArr[0];
        if ((abbVar2 != null && (abbVar2.s == drawable || (((xabVar3 = abbVar2.o) != null && xabVar3.j == drawable) || ((xabVar4 = abbVar2.p) != null && xabVar4.j == drawable)))) || ((abbVar = abbVarArr[1]) != null && (abbVar.s == drawable || (((xabVar = abbVar.o) != null && xabVar.j == drawable) || ((xabVar2 = abbVar.p) != null && xabVar2.j == drawable))))) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
