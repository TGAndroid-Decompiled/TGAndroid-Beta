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
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class jo8 extends f31 {
    public final LinearLayout a;
    public final TextView b;
    public final fd9 c;
    public final RectF d;
    private final Path e;
    public final hm0 f;
    public ValueAnimator h;
    public float n;
    public float r;
    public float s;
    public float w;
    public boolean x;

    public jo8(Context context, k0c k0cVar, Drawable drawable, SpannableStringBuilder spannableStringBuilder) {
        super(context, k0cVar);
        this.d = new RectF();
        this.e = new Path();
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.w = 1.0f;
        setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        setBackground(Integer.MIN_VALUE, 24);
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setGravity(16);
        linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageDrawable(drawable);
        imageView.setColorFilter(-1);
        linearLayout.addView((View) imageView, o6f.o(24, 24));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(16);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(spannableStringBuilder);
        linearLayout.addView(textView, o6f.m(1.0f, 0, -1, 12, 0, 0));
        addView(linearLayout, o6f.e(-1, 48, 17));
        this.f = new hm0(new e78(this, (byte) 10));
    }

    public static float h(float f) {
        return Math.max(0.0f, Math.min(1.0f, f));
    }

    @Override
    public final e31 createTransition() {
        return new pr4(this, (byte) 27);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width = (getWidth() - bm.M(8.0f)) * this.n;
        float M = bm.M(48.0f) * this.r;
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
            hm0 hm0Var = this.f;
            if (i < 0 && hm0Var.c == null) {
                hm0Var.b(getWidth(), getHeight(), 2.0f, bm.M(3.0f));
            }
            hm0Var.setBounds(0, 0, getWidth(), getHeight());
            hm0Var.i = Math.round(this.s * 255.0f);
            hm0Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void g(final boolean z, Runnable runnable, Runnable runnable2, final dw2 dw2Var) {
        final boolean z2;
        float f;
        long j;
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h.cancel();
            this.transitionRunningEnter = false;
        }
        this.f.a();
        f31.IN_OUT_OFFSET_Y.b(this, 0.0f);
        runnable.run();
        if (z && this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            f = 220.0f;
        } else if (z) {
            f = 320.0f;
        } else {
            f = 180.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f);
        this.h = ofFloat;
        if (z2) {
            j = 220;
        } else if (z) {
            j = 320;
        } else {
            j = 180;
        }
        ofFloat.setDuration(j);
        this.h.setInterpolator(null);
        this.h.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                jo8.this.i(z2, dw2Var, z, valueAnimator2);
            }
        });
        this.h.addListener(new sa8(this, runnable2, (byte) 2));
        if (z2) {
            this.w = 1.0f;
            this.s = 1.0f;
            this.r = 1.0f;
            this.n = 1.0f;
            setAlpha(0.0f);
            setScaleX(0.92f);
            setScaleY(0.92f);
            if (Build.VERSION.SDK_INT >= 31) {
                setRenderEffect(null);
            }
        } else if (z) {
            this.w = 0.0f;
            this.s = 0.0f;
            this.r = 0.0f;
            this.n = 0.0f;
        } else {
            setAlpha(1.0f);
            setScaleX(1.0f);
            setScaleY(1.0f);
        }
        this.h.start();
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public final void i(boolean z, dw2 dw2Var, boolean z2, ValueAnimator valueAnimator) {
        float h;
        RenderEffect renderEffect;
        Shader.TileMode tileMode;
        float sin;
        Float valueOf = Float.valueOf(0.0f);
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (z) {
            float pow = 1.0f - ((float) Math.pow(1.0f - h(floatValue / 220.0f), 3.0d));
            this.s = 1.0f;
            this.r = 1.0f;
            this.n = 1.0f;
            this.w = 1.0f;
            setAlpha(pow);
            float f = (pow * 0.08f) + 0.92f;
            setScaleX(f);
            setScaleY(f);
            dw2Var.accept(valueOf);
            invalidate();
            return;
        }
        if (z2) {
            if (floatValue <= 200.0f) {
                float h2 = 1.0f - h(floatValue / 200.0f);
                this.n = (1.0f - (h2 * h2)) * 1.027027f;
            } else {
                float h3 = 1.0f - h((floatValue - 200.0f) / 120.0f);
                this.n = o40.y(h3, 0.027027028f, h3, 1.0f);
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
            this.r = xr1.i(h4, 0.625f, h4, 1.0f);
            this.w = (1.0f - h((floatValue - 150.0f) / 30.0f)) * (1.0f - (h4 * 0.15f));
        }
        if (Build.VERSION.SDK_INT >= 31) {
            if (z2) {
                h = (1.0f - h(floatValue / 160.0f)) * bm.M(6.0f);
            } else {
                h = (h(floatValue / 180.0f) + 1.0f) * bm.M(3.0f);
            }
            if (h > 0.01f) {
                tileMode = Shader.TileMode.DECAL;
                renderEffect = RenderEffect.createBlurEffect(h, h, tileMode);
            } else {
                renderEffect = null;
            }
            setRenderEffect(renderEffect);
        }
        dw2Var.accept(valueOf);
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
        int min = Math.min(bm.M(304.0f), Math.max(0, View.MeasureSpec.getSize(i) - bm.M(24.0f)));
        if (this.x) {
            TextView textView = this.b;
            int paddingRight = getPaddingRight() + getPaddingLeft();
            LinearLayout linearLayout = this.a;
            int paddingRight2 = linearLayout.getPaddingRight();
            min = Math.min(min, bm.M(24.0f) + paddingRight2 + linearLayout.getPaddingLeft() + paddingRight + ((LinearLayout.LayoutParams) textView.getLayoutParams()).leftMargin + ((int) Math.ceil(Layout.getDesiredWidth(textView.getText(), textView.getPaint()))));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824));
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.c.d();
    }
}
