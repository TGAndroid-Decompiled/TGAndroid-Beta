package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.Utilities;
public final class m29 extends View {
    public final Paint a;
    public final Paint b;
    public final StaticLayout c;
    public final float d;
    public final float e;
    public final int f;
    public final int h;
    public final boolean n;
    public final io r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final n29 y;

    public m29(n29 n29Var, Context context, String str, boolean z) {
        super(context);
        CharSequence upperCase;
        float f;
        this.y = n29Var;
        TextPaint textPaint = new TextPaint(1);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.r = new io(this, 0L, 220L, k93.h);
        this.s = true;
        this.n = z;
        paint.setColor(-15098625);
        paint2.setColor(1610612736);
        textPaint.setTextSize(cn.M(13.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(cn.o());
        if (z) {
            SpannableString spannableString = new SpannableString(">");
            Drawable mutate = getResources().getDrawable(2131230879).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            mutate.setBounds(0, 0, cn.M(12.0f), cn.M(12.0f));
            spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
            if (uo6.a0) {
                upperCase = new SpannableStringBuilder(spannableString).append((CharSequence) "\u2009").append((CharSequence) str.toUpperCase());
            } else {
                upperCase = new SpannableStringBuilder(str.toUpperCase()).append((CharSequence) "\u2009").append((CharSequence) spannableString);
            }
        } else {
            upperCase = str.toUpperCase();
        }
        StaticLayout staticLayout = new StaticLayout(upperCase, textPaint, cn.M(180.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.c = staticLayout;
        if (staticLayout.getLineCount() > 0) {
            f = staticLayout.getLineLeft(0);
        } else {
            f = 0.0f;
        }
        this.d = f;
        float lineWidth = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
        this.e = lineWidth;
        int M = cn.M(48.0f) + ((int) lineWidth);
        this.f = M;
        if (!z) {
            this.f = Math.max(cn.M(80.0f), M);
        }
        this.h = cn.M(40.0f);
        setOnClickListener(new uy8(this, (byte) 5));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2 = 0.0f;
        if (isPressed()) {
            float f3 = this.w;
            if (f3 != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / cn.r) / 80.0f) + f3;
                this.w = min;
                this.w = Utilities.i(min, 1.0f, 0.0f);
                invalidate();
            }
        }
        if (this.s) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        float f4 = this.r.f(false, f);
        int saveCount = canvas.getSaveCount();
        if (f4 < 1.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f4 * 255.0f), 31);
        }
        float f5 = ((1.0f - this.w) * 0.1f) + 0.9f;
        canvas.save();
        canvas.scale(f5, f5, getWidth() / 2.0f, getHeight() / 2.0f);
        canvas.drawRect(cn.M(25.0f), cn.M(4.0f), getWidth() - cn.M(25.0f), getHeight() - cn.M(4.0f), this.b);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        RectF rectF = cn.P;
        rectF.set(cn.M(10.0f), cn.M(4.0f), getWidth() - cn.M(10.0f), getHeight() - cn.M(4.0f));
        canvas.drawRoundRect(rectF, cn.M(20.0f), cn.M(20.0f), this.a);
        canvas.save();
        float f6 = (this.f - this.e) / 2.0f;
        if (this.n) {
            f2 = 3.0f;
        }
        float M = (f6 + cn.M(f2)) - this.d;
        int height = getHeight();
        StaticLayout staticLayout = this.c;
        canvas.translate(M, (height - staticLayout.getHeight()) / 2.0f);
        staticLayout.draw(canvas);
        canvas.restore();
        canvas.restoreToCount(saveCount);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f, 1073741824), View.MeasureSpec.makeMeasureSpec(this.h, 1073741824));
    }

    @Override
    public final void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.x) != null) {
                valueAnimator.removeAllListeners();
                this.x.cancel();
            }
            if (!z) {
                float f = this.w;
                if (f != 0.0f) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                    this.x = ofFloat;
                    ofFloat.addUpdateListener(new qg6(this, (byte) 27));
                    this.x.addListener(new a58(this, (byte) 28));
                    y50.p(1.5f, this.x);
                    this.x.setDuration(350L);
                    this.x.start();
                }
            }
        }
    }
}
