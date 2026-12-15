package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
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
import android.os.Build;
import android.text.TextPaint;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class bv4 extends FrameLayout {
    public static final float[] U = {0.0f, 11.2f, 11.0f, 6.0f, 1.0f, -30.5f, 11.0f, 6.0f};
    public static final float[] V = {150.0f, 22.0f, 7.0f, 0.0f, 210.0f, 22.0f, 7.0f, 0.0f, 120.0f, 35.0f, 6.0f, 0.0f, 240.0f, 35.0f, 6.0f, 0.0f, 181.0f, 42.0f, 20.0f, 1.0f, 114.0f, 56.0f, 17.0f, 2.0f, 246.0f, 56.0f, 17.0f, 3.0f, 15.0f, 59.0f, 15.0f, 3.0f, 80.0f, 59.0f, 6.0f, 0.0f, 280.0f, 58.0f, 6.0f, 0.0f, 339.0f, 60.0f, 15.0f, 4.0f, 66.0f, 80.0f, 15.0f, 4.0f, 297.0f, 83.0f, 17.0f, 2.0f, 62.0f, 118.0f, 17.0f, 3.0f, 299.0f, 124.0f, 18.0f, 1.0f, 45.0f, 129.0f, 6.0f, 0.0f, 316.0f, 130.0f, 6.0f, 0.0f, 27.0f, 152.0f, 13.0f, 1.0f, 85.0f, 148.0f, 6.0f, 0.0f, 276.0f, 148.0f, 6.0f, 0.0f, 348.0f, 152.0f, 14.0f, 4.0f, 83.0f, 168.0f, 17.0f, 4.0f, 277.0f, 170.0f, 15.0f, 2.0f, 179.0f, 180.0f, 15.0f, 3.0f};
    public int[] E;
    public float F;
    public int G;
    public ValueAnimator H;
    public final ll4 I;
    public final int[] J;
    public final int[] K;
    public int L;
    public float M;
    public float N;
    public ValueAnimator O;
    public ValueAnimator P;
    public final OvershootInterpolator Q;
    public final float[] R;
    public final long[] S;
    public long T;
    public final Paint[] a;
    public final Paint b;
    private final Path c;
    private final Path d;
    public final Matrix e;
    public final Drawable[] f;
    public final TextView h;
    public final TextView n;
    public final Rect r;
    public final Rect s;
    public final RectF w;
    public int x;
    public int[] y;

    public bv4(Activity activity, String str) {
        super(activity);
        this.a = new Paint[]{new Paint(1), new Paint(1)};
        this.b = new Paint(1);
        this.c = new Path();
        this.d = new Path();
        this.e = new Matrix();
        this.f = new Drawable[5];
        this.r = new Rect();
        this.s = new Rect();
        this.w = new RectF();
        this.I = new ll4(this, (byte) 11);
        this.J = new int[24];
        this.K = new int[24];
        this.M = 1.0f;
        this.N = 1.0f;
        this.Q = new OvershootInterpolator(2.0f);
        this.R = new float[12];
        this.S = new long[3];
        setWillNotDraw(false);
        this.y = cv4.b(this.x);
        int i = 0;
        while (true) {
            int[] iArr = this.J;
            if (i >= iArr.length) {
                break;
            }
            iArr[i] = (int) V[(i << 2) + 3];
            i++;
        }
        int[] iArr2 = {0, 2131232853, 2131231108, 2131232720, 2131232786};
        int i2 = 1;
        while (true) {
            Drawable[] drawableArr = this.f;
            if (i2 < drawableArr.length) {
                drawableArr[i2] = activity.getResources().getDrawable(iArr2[i2]).mutate();
                i2++;
            } else {
                c(this.y[2]);
                this.b.setColor(-1);
                TextView textView = new TextView(activity);
                this.h = textView;
                textView.setTypeface(bm.q1("fonts/username.ttf"));
                textView.setTextColor(-1);
                textView.setTextSize(1, 40.0f);
                textView.setLetterSpacing(-0.02f);
                textView.setSingleLine();
                textView.setGravity(17);
                textView.setText("@" + str);
                addView(textView, l3f.d(-1, -2.0f, 48, 0.0f, 75.4f, 0.0f, 0.0f));
                TextView textView2 = new TextView(activity);
                this.n = textView2;
                textView2.setTextColor(this.y[3]);
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setText(ki6.M0(2131750469, null));
                addView(textView2, l3f.d(-1, -2.0f, 48, 20.0f, 132.0f, 20.0f, 0.0f));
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
        d((0.582f * f4) + drawable.getBounds().left, (0.43f * f4) + drawable.getBounds().top, f4 * 0.143f);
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

    public final void b(int[] iArr, int i) {
        float max = Math.max(1, getWidth());
        float f = max / 2.0f;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, f, iArr[0], iArr[1], Shader.TileMode.CLAMP);
        Matrix matrix = this.e;
        matrix.reset();
        matrix.postScale(1.0f, bm.M(220.0f) / max);
        matrix.postTranslate(f, bm.M(106.0f));
        radialGradient.setLocalMatrix(matrix);
        this.a[i].setShader(radialGradient);
    }

    public final void c(int i) {
        if (this.G != i) {
            this.G = i;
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

    public final void d(float f, float f2, float f3) {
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
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bv4.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ll4 ll4Var = this.I;
        bm.r(ll4Var);
        bm.g3(ll4Var, 2000L);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.r(this.I);
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.O;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.P;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        Rect rect;
        int size = View.MeasureSpec.getSize(i) - bm.M(64.0f);
        TextView textView = this.h;
        textView.setTextSize(1, 40.0f);
        float measureText = textView.getPaint().measureText(textView.getText().toString());
        float f2 = size;
        if (measureText > f2 && measureText > 0.0f) {
            f = Math.max(20.0f, (f2 * 40.0f) / measureText);
            textView.setTextSize(1, f);
        } else {
            f = 40.0f;
        }
        TextPaint paint = textView.getPaint();
        paint.getTextBounds("k", 0, 1, this.r);
        textView.setTranslationY(((40.0f / f) - 1.0f) * ((-paint.getFontMetrics().top) + rect.top));
        String charSequence = textView.getText().toString();
        paint.getTextBounds(charSequence, 0, charSequence.length(), this.s);
        super.onMeasure(i, i2);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b(this.y, 0);
        int[] iArr = this.E;
        if (iArr != null) {
            b(iArr, 1);
        }
        float M = bm.M(12.0f);
        this.c.rewind();
        this.c.addRoundRect(0.0f, 0.0f, i, i2 + M, M, M, Path.Direction.CW);
    }
}
