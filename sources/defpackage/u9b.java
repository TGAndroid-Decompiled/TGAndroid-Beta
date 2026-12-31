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
public final class u9b extends View implements ite {
    private Path H;
    public final boolean I;
    public int J;
    public int K;
    public float L;
    public boolean M;
    public ValueAnimator N;
    public final v9b O;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final t9b[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    public u9b(v9b v9bVar, Context context) {
        super(context);
        this.O = v9bVar;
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
        t9b[] t9bVarArr = {new t9b(this), null};
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(pm.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(pm.o());
        textPaint2.setTextSize(pm.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, pm.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT >= 24) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
            if (rf6.a0) {
                alignment = o3b.a();
            } else {
                Layout.Alignment[] alignmentArr = o3b.a;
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

    public final void b(CharSequence charSequence, q9b q9bVar, q9b q9bVar2, boolean z, boolean z2) {
        boolean z3;
        if (charSequence == null) {
            charSequence = "";
        }
        t9b[] t9bVarArr = this.r;
        CharSequence charSequence2 = t9bVarArr[0].n;
        Pattern pattern = cw6.X1;
        if (charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) {
            z3 = false;
        } else {
            z3 = cw6.N(cw6.e0(zhf.w0).Z(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), cw6.e0(zhf.w0).Z(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true));
        }
        if (z3) {
            t9b t9bVar = t9bVarArr[0];
            if (t9bVar.o == q9bVar && t9bVar.p == q9bVar2) {
                t9bVar.q = z;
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
            if (t9bVarArr[1] == null) {
                t9bVarArr[1] = new t9b(this);
            }
            t9b t9bVar2 = t9bVarArr[1];
            t9b t9bVar3 = t9bVarArr[0];
            t9bVar2.g(t9bVar3.n, t9bVar3.o, t9bVar3.p);
            t9b t9bVar4 = t9bVarArr[1];
            t9b t9bVar5 = t9bVarArr[0];
            t9bVar4.q = t9bVar5.q;
            t9bVar4.r.f(true, t9bVar5.r.c);
            t9bVarArr[0].g(charSequence, q9bVar, q9bVar2);
            t9b t9bVar6 = t9bVarArr[0];
            t9bVar6.q = z;
            t9bVar6.r.f(true, 0.0f);
            this.L = 1.0f;
            ValueAnimator valueAnimator2 = this.N;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.M = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, 0.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new f2a(this, (byte) 29));
            this.N.addListener(new msa(this, (byte) 9));
            this.N.setDuration(180L);
            this.N.setInterpolator(t43.g);
            this.N.start();
            return;
        }
        t9bVarArr[0].g(charSequence, q9bVar, q9bVar2);
        t9bVarArr[0].q = z;
        invalidate();
        this.L = 0.0f;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u9b.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public float getAnimatedHeight() {
        int i = this.K << 1;
        t9b[] t9bVarArr = this.r;
        int i2 = 0;
        int i3 = t9bVarArr[0].l;
        t9b t9bVar = t9bVarArr[1];
        if (t9bVar != null) {
            i2 = t9bVar.l;
        }
        return pm.Y1(this.L, i3, i2) + i;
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
        t9b t9bVar = this.r[0];
        u9b u9bVar = t9bVar.v;
        pn.release(u9bVar, t9bVar.d);
        pn.release(u9bVar, t9bVar.f);
        if (t9bVar.h == null) {
            return;
        }
        while (true) {
            r9b[] r9bVarArr = t9bVar.h;
            if (i < r9bVarArr.length) {
                r9b r9bVar = r9bVarArr[i];
                if (r9bVar != null) {
                    pn.release(u9bVar, r9bVar.a);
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
        t9b[] t9bVarArr = this.r;
        t9bVarArr[0].b(canvas2, 1.0f - this.L);
        t9b t9bVar = t9bVarArr[1];
        if (t9bVar != null) {
            t9bVar.b(canvas2, this.L);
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
            canvas2.translate(this.n - pm.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, pm.M(32.0f), this.w.getHeight() + this.K, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - pm.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.K, paint2);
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
        this.J = pm.M(16.0f);
        this.K = pm.M(8.0f);
        int i4 = this.s;
        t9b[] t9bVarArr = this.r;
        int i5 = 0;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.J << 1));
            t9bVarArr[0].e(max);
            t9b t9bVar = t9bVarArr[1];
            if (t9bVar != null) {
                t9bVar.e(max);
            }
        }
        int i6 = this.K << 1;
        int i7 = t9bVarArr[0].l;
        t9b t9bVar2 = t9bVarArr[1];
        if (t9bVar2 != null) {
            i5 = t9bVar2.l;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.Y1(this.L, i7, i5) + i6, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u9b.onTouchEvent(android.view.MotionEvent):boolean");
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
        t9b t9bVar;
        q9b q9bVar;
        q9b q9bVar2;
        q9b q9bVar3;
        q9b q9bVar4;
        t9b[] t9bVarArr = this.r;
        t9b t9bVar2 = t9bVarArr[0];
        if ((t9bVar2 != null && (t9bVar2.s == drawable || (((q9bVar3 = t9bVar2.o) != null && q9bVar3.j == drawable) || ((q9bVar4 = t9bVar2.p) != null && q9bVar4.j == drawable)))) || ((t9bVar = t9bVarArr[1]) != null && (t9bVar.s == drawable || (((q9bVar = t9bVar.o) != null && q9bVar.j == drawable) || ((q9bVar2 = t9bVar.p) != null && q9bVar2.j == drawable))))) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
