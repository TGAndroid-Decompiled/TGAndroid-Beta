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
public final class ffb extends View implements khe {
    private Path H;
    public final boolean I;
    public int J;
    public int K;
    public float L;
    public boolean M;
    public ValueAnimator N;
    public final gfb O;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final efb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    public ffb(gfb gfbVar, Context context) {
        super(context);
        this.O = gfbVar;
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
        efb[] efbVarArr = {new efb(this), null};
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(nm.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(nm.o());
        textPaint2.setTextSize(nm.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, nm.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT >= 24) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
            if (ki6.a0) {
                alignment = t8b.a();
            } else {
                Layout.Alignment[] alignmentArr = t8b.a;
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

    public final void b(CharSequence charSequence, bfb bfbVar, bfb bfbVar2, boolean z, boolean z2) {
        boolean z3;
        if (charSequence == null) {
            charSequence = "";
        }
        efb[] efbVarArr = this.r;
        CharSequence charSequence2 = efbVarArr[0].n;
        Pattern pattern = sy6.X1;
        if (charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) {
            z3 = false;
        } else {
            z3 = sy6.N(sy6.e0(b6f.w0).Z(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), sy6.e0(b6f.w0).Z(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true));
        }
        if (z3) {
            efb efbVar = efbVarArr[0];
            if (efbVar.o == bfbVar && efbVar.p == bfbVar2) {
                efbVar.q = z;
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
            if (efbVarArr[1] == null) {
                efbVarArr[1] = new efb(this);
            }
            efb efbVar2 = efbVarArr[1];
            efb efbVar3 = efbVarArr[0];
            efbVar2.g(efbVar3.n, efbVar3.o, efbVar3.p);
            efb efbVar4 = efbVarArr[1];
            efb efbVar5 = efbVarArr[0];
            efbVar4.q = efbVar5.q;
            efbVar4.r.f(true, efbVar5.r.c);
            efbVarArr[0].g(charSequence, bfbVar, bfbVar2);
            efb efbVar6 = efbVarArr[0];
            efbVar6.q = z;
            efbVar6.r.f(true, 0.0f);
            this.L = 1.0f;
            ValueAnimator valueAnimator2 = this.N;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.M = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, 0.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new k6a(this, (byte) 29));
            this.N.addListener(new jxa(this, (byte) 9));
            this.N.setDuration(180L);
            this.N.setInterpolator(h63.g);
            this.N.start();
            return;
        }
        efbVarArr[0].g(charSequence, bfbVar, bfbVar2);
        efbVarArr[0].q = z;
        invalidate();
        this.L = 0.0f;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ffb.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public float getAnimatedHeight() {
        int i = this.K << 1;
        efb[] efbVarArr = this.r;
        int i2 = 0;
        int i3 = efbVarArr[0].l;
        efb efbVar = efbVarArr[1];
        if (efbVar != null) {
            i2 = efbVar.l;
        }
        return nm.Y1(this.L, i3, i2) + i;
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
        efb efbVar = this.r[0];
        ffb ffbVar = efbVar.v;
        nn.release(ffbVar, efbVar.d);
        nn.release(ffbVar, efbVar.f);
        if (efbVar.h == null) {
            return;
        }
        while (true) {
            cfb[] cfbVarArr = efbVar.h;
            if (i < cfbVarArr.length) {
                cfb cfbVar = cfbVarArr[i];
                if (cfbVar != null) {
                    nn.release(ffbVar, cfbVar.a);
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
        efb[] efbVarArr = this.r;
        efbVarArr[0].b(canvas2, 1.0f - this.L);
        efb efbVar = efbVarArr[1];
        if (efbVar != null) {
            efbVar.b(canvas2, this.L);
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
            canvas2.translate(this.n - nm.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, nm.M(32.0f), this.w.getHeight() + this.K, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - nm.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.K, paint2);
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
        this.J = nm.M(16.0f);
        this.K = nm.M(8.0f);
        int i4 = this.s;
        efb[] efbVarArr = this.r;
        int i5 = 0;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.J << 1));
            efbVarArr[0].e(max);
            efb efbVar = efbVarArr[1];
            if (efbVar != null) {
                efbVar.e(max);
            }
        }
        int i6 = this.K << 1;
        int i7 = efbVarArr[0].l;
        efb efbVar2 = efbVarArr[1];
        if (efbVar2 != null) {
            i5 = efbVar2.l;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.Y1(this.L, i7, i5) + i6, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ffb.onTouchEvent(android.view.MotionEvent):boolean");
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
        efb efbVar;
        bfb bfbVar;
        bfb bfbVar2;
        bfb bfbVar3;
        bfb bfbVar4;
        efb[] efbVarArr = this.r;
        efb efbVar2 = efbVarArr[0];
        if ((efbVar2 != null && (efbVar2.s == drawable || (((bfbVar3 = efbVar2.o) != null && bfbVar3.j == drawable) || ((bfbVar4 = efbVar2.p) != null && bfbVar4.j == drawable)))) || ((efbVar = efbVarArr[1]) != null && (efbVar.s == drawable || (((bfbVar = efbVar.o) != null && bfbVar.j == drawable) || ((bfbVar2 = efbVar.p) != null && bfbVar2.j == drawable))))) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
