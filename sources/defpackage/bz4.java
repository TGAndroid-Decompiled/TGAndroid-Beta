package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class bz4 extends FrameLayout {
    public static final float[] f0 = {0.0f, 11.2f, 11.0f, 6.0f, 1.0f, -30.5f, 11.0f, 6.0f};
    public static final float[] g0 = {150.0f, 22.0f, 7.0f, 0.0f, 210.0f, 22.0f, 7.0f, 0.0f, 120.0f, 35.0f, 6.0f, 0.0f, 240.0f, 35.0f, 6.0f, 0.0f, 181.0f, 42.0f, 20.0f, 1.0f, 114.0f, 56.0f, 17.0f, 2.0f, 246.0f, 56.0f, 17.0f, 3.0f, 15.0f, 59.0f, 15.0f, 3.0f, 80.0f, 59.0f, 6.0f, 0.0f, 280.0f, 58.0f, 6.0f, 0.0f, 339.0f, 60.0f, 15.0f, 4.0f, 66.0f, 80.0f, 15.0f, 4.0f, 297.0f, 83.0f, 17.0f, 2.0f, 62.0f, 118.0f, 17.0f, 3.0f, 299.0f, 124.0f, 18.0f, 1.0f, 45.0f, 129.0f, 6.0f, 0.0f, 316.0f, 130.0f, 6.0f, 0.0f, 27.0f, 152.0f, 13.0f, 1.0f, 85.0f, 148.0f, 6.0f, 0.0f, 276.0f, 148.0f, 6.0f, 0.0f, 348.0f, 152.0f, 14.0f, 4.0f, 83.0f, 168.0f, 17.0f, 4.0f, 277.0f, 170.0f, 15.0f, 2.0f, 179.0f, 180.0f, 15.0f, 3.0f};
    public final Rect H;
    public final RectF I;
    public final boolean J;
    public int K;
    public int[] L;
    public int[] M;
    public float N;
    public int O;
    public ValueAnimator P;
    public final cp4 Q;
    public final int[] R;
    public final int[] S;
    public int T;
    public float U;
    public float V;
    public ValueAnimator W;
    public final Paint[] a;
    public ValueAnimator a0;
    public final Paint b;
    public final OvershootInterpolator b0;
    private final Path c;
    public final float[] c0;
    private final Path d;
    public final long[] d0;
    public final Matrix e;
    public long e0;
    public final Drawable[] f;
    public final TextView h;
    public final TextView n;
    public GradientDrawable r;
    public LinearLayout s;
    public je9[] w;
    public float x;
    public final Rect y;

    public bz4(Context context, String str, TLRPC.TL_shareThemeBackdropOption tL_shareThemeBackdropOption) {
        super(context);
        boolean z;
        int[] iArr;
        this.a = new Paint[]{new Paint(1), new Paint(1)};
        this.b = new Paint(1);
        this.c = new Path();
        this.d = new Path();
        this.e = new Matrix();
        this.f = new Drawable[5];
        this.y = new Rect();
        this.H = new Rect();
        this.I = new RectF();
        this.Q = new cp4(this, (byte) 11);
        this.R = new int[24];
        this.S = new int[24];
        this.U = 1.0f;
        this.V = 1.0f;
        this.b0 = new OvershootInterpolator(2.0f);
        this.c0 = new float[12];
        this.d0 = new long[3];
        setWillNotDraw(false);
        if (tL_shareThemeBackdropOption == null) {
            z = true;
        } else {
            z = false;
        }
        this.J = z;
        if (z) {
            iArr = cz4.c(this.K);
        } else {
            iArr = new int[]{tL_shareThemeBackdropOption.center_color | (-16777216), tL_shareThemeBackdropOption.edge_color | (-16777216), tL_shareThemeBackdropOption.pattern_color | (-16777216), tL_shareThemeBackdropOption.text_color | (-16777216)};
        }
        this.L = iArr;
        int i = 0;
        while (true) {
            int[] iArr2 = this.R;
            if (i >= iArr2.length) {
                break;
            }
            iArr2[i] = (int) g0[(i << 2) + 3];
            i++;
        }
        int[] iArr3 = {0, 2131232857, 2131231108, 2131232724, 2131232790};
        int i2 = 1;
        while (true) {
            Drawable[] drawableArr = this.f;
            if (i2 < drawableArr.length) {
                drawableArr[i2] = context.getResources().getDrawable(iArr3[i2]).mutate();
                i2++;
            } else {
                d(this.L[2]);
                this.b.setColor(-1);
                TextView textView = new TextView(context);
                this.h = textView;
                textView.setTypeface(cm.q1("fonts/username.ttf"));
                textView.setTextColor(-1);
                textView.setTextSize(1, 38.9f);
                textView.setSingleLine();
                textView.setGravity(17);
                SpannableString spannableString = new SpannableString(y40.i("@", str));
                spannableString.setSpan(new CharacterStyle(), 0, 1, 33);
                textView.setText(spannableString);
                addView(textView, zdf.d(-1, -2.0f, 48, 0.0f, 61.9f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.n = textView2;
                textView2.setTextColor(this.L[3]);
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setText(on6.M0(2131750462, null));
                addView(textView2, zdf.d(-1, -2.0f, 48, 20.0f, 122.4f, 20.0f, 0.0f));
                return;
            }
        }
    }

    public final void a(Canvas canvas, int i, float f, float f2, float f3, int i2) {
        Drawable drawable = this.f[i];
        if (i == 1) {
            f3 *= 1.26f;
        }
        drawable.setBounds((int) (f - f3), (int) (f2 - f3), (int) (f + f3), (int) (f2 + f3));
        drawable.setAlpha(i2);
        if (i != 1) {
            drawable.draw(canvas);
            return;
        }
        float f4 = f3 * 2.0f;
        e((0.582f * f4) + drawable.getBounds().left, (0.43f * f4) + drawable.getBounds().top, f4 * 0.143f);
        canvas.save();
        int i3 = Build.VERSION.SDK_INT;
        Path path = this.d;
        if (i3 >= 26) {
            canvas.clipOutPath(path);
        } else {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
        }
        drawable.draw(canvas);
        canvas.restore();
    }

    public final void b() {
        float f;
        float f2 = 0.0f;
        if (this.s == null) {
            f = 0.0f;
        } else if (this.w == null) {
            f = 15.0f;
        } else {
            f = 16.0f;
        }
        ((FrameLayout.LayoutParams) this.h.getLayoutParams()).topMargin = cm.M((this.x + 61.9f) - f);
        ((FrameLayout.LayoutParams) this.n.getLayoutParams()).topMargin = cm.M((this.x + 122.4f) - f);
        LinearLayout linearLayout = this.s;
        if (linearLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            float f3 = this.x + 137.3f;
            if (this.w != null) {
                f2 = 1.0f;
            }
            layoutParams.topMargin = cm.M(f3 - f2);
        }
    }

    public final void c(int[] iArr, int i) {
        float max = Math.max(1, getWidth());
        float f = max / 2.0f;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, f, iArr[0], iArr[1], Shader.TileMode.CLAMP);
        Matrix matrix = this.e;
        matrix.reset();
        matrix.postScale(1.0f, cm.M(220.0f) / max);
        matrix.postTranslate(f, cm.M(this.x + 94.0f));
        radialGradient.setLocalMatrix(matrix);
        this.a[i].setShader(radialGradient);
    }

    public final void d(int i) {
        if (this.O != i) {
            this.O = i;
            int i2 = 1;
            while (true) {
                Drawable[] drawableArr = this.f;
                if (i2 < drawableArr.length) {
                    drawableArr[i2].setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz4.dispatchDraw(android.graphics.Canvas):void");
    }

    public final void e(float f, float f2, float f3) {
        this.d.rewind();
        float f4 = f2 - f3;
        this.d.moveTo(f, f4);
        float f5 = 0.28f * f3 * 0.3f;
        float f6 = f + f5;
        float f7 = f2 - f5;
        this.d.quadTo(f6, f7, f + f3, f2);
        float f8 = f2 + f5;
        this.d.quadTo(f6, f8, f, f2 + f3);
        float f9 = f - f5;
        this.d.quadTo(f9, f8, f - f3, f2);
        this.d.quadTo(f9, f7, f, f4);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cp4 cp4Var = this.Q;
        cm.r(cp4Var);
        if (this.J) {
            cm.g3(cp4Var, 2000L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cm.r(this.Q);
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.W;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.a0;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        Rect rect;
        int size = View.MeasureSpec.getSize(i) - cm.M(64.0f);
        TextView textView = this.h;
        textView.setTextSize(1, 38.9f);
        float measureText = textView.getPaint().measureText(textView.getText().toString());
        float f2 = size;
        if (measureText > f2 && measureText > 0.0f) {
            f = Math.max(20.0f, (f2 * 38.9f) / measureText);
            textView.setTextSize(1, f);
        } else {
            f = 38.9f;
        }
        TextPaint paint = textView.getPaint();
        paint.getTextBounds("k", 0, 1, this.y);
        textView.setTranslationY(((38.9f / f) - 1.0f) * ((-paint.getFontMetrics().top) + rect.top));
        String charSequence = textView.getText().toString();
        paint.getTextBounds(charSequence, 0, charSequence.length(), this.H);
        super.onMeasure(i, i2);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        c(this.L, 0);
        int[] iArr = this.M;
        if (iArr != null) {
            c(iArr, 1);
        }
        float M = cm.M(20.0f);
        this.c.rewind();
        this.c.addRoundRect(0.0f, 0.0f, i, i2 + M, M, M, Path.Direction.CW);
    }
}
