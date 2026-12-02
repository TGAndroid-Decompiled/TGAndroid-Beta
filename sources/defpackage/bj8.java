package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class bj8 extends x21 {
    public final LinearLayout a;
    public final TextView b;
    public final o79 c;
    public final RectF d;
    private final Path e;
    public final xl0 f;
    public ValueAnimator h;
    public float n;
    public float r;
    public float s;
    public float w;

    public bj8(Context context, stb stbVar, Drawable drawable, SpannableStringBuilder spannableStringBuilder) {
        super(context, stbVar);
        this.d = new RectF();
        this.e = new Path();
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.w = 1.0f;
        setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        setBackground(Integer.MIN_VALUE, 24);
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setGravity(16);
        linearLayout.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageDrawable(drawable);
        imageView.setColorFilter(-1);
        linearLayout.addView((View) imageView, tye.o(24, 24));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(16);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(spannableStringBuilder);
        linearLayout.addView(textView, tye.m(1.0f, 0, -1, 12, 0, 0));
        addView(linearLayout, tye.e(-1, 48, 17));
        this.f = new xl0(new i48(this, (byte) 7));
    }

    public static float h(float f) {
        return Math.max(0.0f, Math.min(1.0f, f));
    }

    @Override
    public final w21 createTransition() {
        return new nz3(this, (byte) 29);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width = (getWidth() - ol.M(8.0f)) * this.n;
        float M = ol.M(48.0f) * this.r;
        RectF rectF = this.d;
        rectF.set((getWidth() - width) / 2.0f, (getHeight() - M) / 2.0f, (getWidth() + width) / 2.0f, (getHeight() + M) / 2.0f);
        this.background.setBounds(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        this.background.setAlpha(Math.round(this.w * 255.0f));
        this.background.draw(canvas);
        this.background.setAlpha(255);
        if (this.s > 0.0f) {
            canvas.save();
            this.e.rewind();
            float f = M / 2.0f;
            this.e.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.e);
            int i = (this.s > 1.0f ? 1 : (this.s == 1.0f ? 0 : -1));
            xl0 xl0Var = this.f;
            if (i < 0 && xl0Var.c == null) {
                xl0Var.b(getWidth(), getHeight(), 2.0f, ol.M(3.0f));
            }
            xl0Var.setBounds(0, 0, getWidth(), getHeight());
            xl0Var.i = Math.round(this.s * 255.0f);
            xl0Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void g(final boolean z, Runnable runnable, Runnable runnable2, final lv2 lv2Var) {
        float f;
        long j;
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h.cancel();
            this.transitionRunningEnter = false;
        }
        this.f.a();
        x21.IN_OUT_OFFSET_Y.b(this, 0.0f);
        runnable.run();
        if (z) {
            f = 320.0f;
        } else {
            f = 180.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f);
        this.h = ofFloat;
        if (z) {
            j = 320;
        } else {
            j = 180;
        }
        ofFloat.setDuration(j);
        this.h.setInterpolator(null);
        this.h.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                bj8.this.i(z, lv2Var, valueAnimator2);
            }
        });
        this.h.addListener(new aj8(this, runnable2, (byte) 0));
        if (z) {
            this.w = 0.0f;
            this.s = 0.0f;
            this.r = 0.0f;
            this.n = 0.0f;
        }
        this.h.start();
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public final void i(boolean z, lv2 lv2Var, ValueAnimator valueAnimator) {
        float h;
        RenderEffect renderEffect;
        Shader.TileMode tileMode;
        float sin;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (z) {
            if (floatValue <= 200.0f) {
                float h2 = 1.0f - h(floatValue / 200.0f);
                this.n = (1.0f - (h2 * h2)) * 1.027027f;
            } else {
                float h3 = 1.0f - h((floatValue - 200.0f) / 120.0f);
                this.n = z00.x(h3, 0.027027028f, h3, 1.0f);
            }
            if (floatValue < 160.0f) {
                sin = 1.0f - ((float) Math.pow(1.0f - (floatValue / 160.0f), 3.0d));
            } else {
                sin = (((float) Math.sin(h((floatValue - 160.0f) / 160.0f) * 3.141592653589793d)) / 48.0f) + 1.0f;
            }
            this.r = sin;
            this.s = h((floatValue - 130.0f) / 70.0f);
            this.w = h(floatValue / 160.0f);
        } else {
            this.s = 1.0f - h(floatValue / 60.0f);
            float h4 = h(floatValue / 150.0f);
            this.n = 1.0f - (((float) Math.pow(h4, 0.7d)) * 0.8783784f);
            this.r = cq1.v(h4, 0.625f, h4, 1.0f);
            this.w = (1.0f - h((floatValue - 150.0f) / 30.0f)) * (1.0f - (h4 * 0.15f));
        }
        if (Build.VERSION.SDK_INT >= 31) {
            if (z) {
                h = (1.0f - h(floatValue / 160.0f)) * ol.M(6.0f);
            } else {
                h = (h(floatValue / 180.0f) + 1.0f) * ol.M(3.0f);
            }
            if (h > 0.01f) {
                tileMode = Shader.TileMode.DECAL;
                renderEffect = RenderEffect.createBlurEffect(h, h, tileMode);
            } else {
                renderEffect = null;
            }
            setRenderEffect(renderEffect);
        }
        lv2Var.accept(Float.valueOf(0.0f));
        invalidate();
    }

    public final void j(Canvas canvas, int i) {
        int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), i);
        drawChild(canvas, this.a, getDrawingTime());
        canvas.restoreToCount(saveLayerAlpha);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h.cancel();
            this.h = null;
        }
        this.f.a();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(304.0f), Math.max(0, View.MeasureSpec.getSize(i) - ol.M(24.0f))), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), 1073741824));
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.c.d();
    }
}
