package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
import java.util.Arrays;
import org.telegram.ui.ActionBar.a;
public abstract class td0 extends View implements n19 {
    public final GradientDrawable[] H;
    public final boolean[] I;
    public final float[] J;
    public float K;
    public float[] L;
    public long M;
    public float N;
    public int O;
    public float P;
    public int Q;
    public float R;
    public int S;
    public s19 T;
    public final TextPaint U;
    public float V;
    public int W;
    public final RectF a;
    public String a0;
    public byte b;
    public final Rect c;
    public final Rect d;
    public final RectF e;
    public final GradientDrawable f;
    public final GradientDrawable h;
    public final float[] n;
    public final Paint r;
    public final Paint s;
    public final Paint w;
    Path x;
    public final RectF y;

    public td0(Context context) {
        super(context);
        GradientDrawable.Orientation orientation;
        this.a = new RectF();
        this.b = (byte) 1;
        this.c = new Rect();
        this.d = new Rect();
        this.e = new RectF();
        this.n = new float[]{0.0f, 1.0f};
        this.x = new Path();
        this.y = new RectF();
        this.H = new GradientDrawable[2];
        this.I = new boolean[2];
        this.J = new float[2];
        this.K = 0.0f;
        this.L = null;
        this.O = -1;
        this.S = 1;
        this.W = -1;
        Paint paint = new Paint(1);
        this.s = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setColor(-1);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{1107296256, 0});
        this.f = gradientDrawable;
        gradientDrawable.setShape(0);
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1107296256, 0});
        this.h = gradientDrawable2;
        gradientDrawable2.setShape(0);
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                orientation = GradientDrawable.Orientation.LEFT_RIGHT;
            } else {
                orientation = GradientDrawable.Orientation.RIGHT_LEFT;
            }
            this.H[i] = new GradientDrawable(orientation, new int[]{838860800, 0});
            this.H[i].setShape(0);
        }
        Paint paint3 = new Paint(1);
        this.r = paint3;
        paint3.setColor(-16777216);
        paint3.setAlpha(66);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(h63.j);
        ofFloat.addUpdateListener(new f0(this, (byte) 13));
        ofFloat.addListener(new g0(this, (byte) 19));
        TextPaint textPaint = new TextPaint(1);
        this.U = textPaint;
        textPaint.setColor(-1);
        textPaint.setTypeface(Typeface.SANS_SERIF);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(nm.O(15.0f));
    }

    private String getCurrentTitle() {
        if (this.W != this.T.getCurrentItem()) {
            this.a0 = ((String) this.T.getAdapter().d(this.T.getCurrentItem())).toString();
            this.W = this.T.getCurrentItem();
        }
        return this.a0;
    }

    @Override
    public final void a() {
        Arrays.fill(this.I, false);
        postInvalidateOnAnimation();
    }

    @Override
    public final void b(boolean z) {
        this.I[!z ? 1 : 0] = true;
        postInvalidateOnAnimation();
    }

    @Override
    public final void d() {
        invalidate();
    }

    public s19 getProfileGalleryView() {
        return this.T;
    }

    @Override
    public void onDraw(Canvas canvas) {
        float[] fArr;
        float f;
        float[] fArr2;
        Paint paint;
        boolean z;
        float f2;
        float f3;
        int i;
        boolean z2;
        boolean z3;
        float[] fArr3;
        Paint paint2;
        Paint paint3;
        int i2;
        float f4;
        float f5;
        Paint paint4;
        int i3 = 0;
        while (true) {
            fArr = this.J;
            f = 0.0f;
            if (i3 >= 2) {
                break;
            }
            float f6 = fArr[i3];
            if (f6 > 0.0f) {
                GradientDrawable[] gradientDrawableArr = this.H;
                gradientDrawableArr[i3].setAlpha((int) (f6 * 255.0f));
                gradientDrawableArr[i3].draw(canvas);
            }
            i3++;
        }
        this.f.draw(canvas);
        Rect rect = this.c;
        Paint paint5 = this.r;
        canvas.drawRect(rect, paint5);
        int realCount = this.T.getRealCount();
        this.Q = this.T.getRealPosition();
        float[] fArr4 = this.L;
        if (fArr4 == null || fArr4.length != realCount) {
            float[] fArr5 = new float[realCount];
            this.L = fArr5;
            Arrays.fill(fArr5, 0.0f);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.M;
        j = (j < 0 || j > 20) ? 17L : 17L;
        this.M = elapsedRealtime;
        float f7 = 1.0f;
        if (realCount > 1 && realCount <= 20) {
            byte b = this.b;
            if (b == 0) {
                this.K = 0.0f;
                this.b = (byte) 3;
                b = 3;
            } else if (b == 1) {
                this.K = 0.0f;
                this.b = (byte) 2;
                b = 2;
            }
            f2 = 180.0f;
            Paint paint6 = this.w;
            f3 = 8.0f;
            Paint paint7 = this.s;
            if (b == 2) {
                paint7.setAlpha((int) (this.K * 85.0f));
                paint6.setAlpha((int) (this.K * 255.0f));
            }
            z = true;
            int E = vs8.E((realCount - 1) << 1, getMeasuredWidth() - nm.M(10.0f), realCount);
            int M = nm.M(8.0f);
            int i4 = 0;
            z2 = false;
            while (i4 < realCount) {
                int M2 = (E * i4) + nm.M((i4 << 1) + 5);
                int i5 = this.O;
                float f8 = f;
                RectF rectF = this.e;
                if (i4 == i5 && Math.abs(this.N - f7) > 1.0E-4f) {
                    float f9 = this.N;
                    canvas.save();
                    float f10 = f7;
                    float f11 = M2;
                    fArr3 = fArr;
                    float f12 = M;
                    paint3 = paint6;
                    float f13 = M2 + E;
                    paint2 = paint5;
                    canvas.clipRect((E * f9) + f11, f12, f13, nm.M(2.0f) + M);
                    rectF.set(f11, f12, f13, nm.M(2.0f) + M);
                    paint7.setAlpha((int) (this.K * 85.0f));
                    canvas.drawRoundRect(rectF, nm.M(f10), nm.M(f10), paint7);
                    canvas.restore();
                    f4 = f9;
                    i2 = 80;
                    z2 = true;
                } else {
                    fArr3 = fArr;
                    paint2 = paint5;
                    paint3 = paint6;
                    float f14 = f7;
                    i2 = 85;
                    if (i4 == this.Q) {
                        if (this.T.I()) {
                            float currentItemProgress = this.T.getCurrentItemProgress();
                            this.P = currentItemProgress;
                            if ((currentItemProgress <= f8 && this.T.J()) || this.R > f8) {
                                float f15 = this.R;
                                int i6 = this.S;
                                f5 = currentItemProgress;
                                float f16 = (((float) (i6 * j)) / 500.0f) + f15;
                                this.R = f16;
                                if (f16 > f14) {
                                    this.R = f14;
                                    this.S = i6 * (-1);
                                } else if (f16 <= f8) {
                                    this.R = f8;
                                    this.S = i6 * (-1);
                                }
                            } else {
                                f5 = currentItemProgress;
                            }
                            rectF.set(M2, M, M2 + E, nm.M(2.0f) + M);
                            paint7.setAlpha((int) (((this.R * 48.0f) + 85.0f) * this.K));
                            canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), paint7);
                            f4 = f5;
                            z2 = true;
                            i2 = 80;
                        } else {
                            this.P = f14;
                        }
                    }
                    f4 = 1.0f;
                }
                float f17 = M2;
                rectF.set(f17, M, (E * f4) + f17, nm.M(2.0f) + M);
                if (i4 != this.Q) {
                    if (this.b == 3) {
                        paint7.setAlpha((int) (nm.Y1(h63.j.getInterpolation(this.L[i4]), i2, 255) * this.K));
                    }
                } else {
                    this.L[i4] = 0.75f;
                }
                float M3 = nm.M(1.0f);
                float M4 = nm.M(1.0f);
                if (i4 == this.Q) {
                    paint4 = paint3;
                } else {
                    paint4 = paint7;
                }
                canvas.drawRoundRect(rectF, M3, M4, paint4);
                i4++;
                fArr = fArr3;
                paint6 = paint3;
                paint5 = paint2;
                f = 0.0f;
                f7 = 1.0f;
            }
            fArr2 = fArr;
            paint = paint5;
            byte b2 = this.b;
            if (b2 == 2) {
                float f18 = this.K;
                if (f18 < 1.0f) {
                    float f19 = (((float) j) / 180.0f) + f18;
                    this.K = f19;
                    if (f19 > 1.0f) {
                        this.K = 1.0f;
                    }
                    z2 = true;
                } else {
                    this.b = (byte) 3;
                }
            } else if (b2 == 3) {
                int i7 = 0;
                while (true) {
                    float[] fArr6 = this.L;
                    if (i7 >= fArr6.length) {
                        break;
                    }
                    if (i7 != this.Q) {
                        float f20 = fArr6[i7];
                        if (f20 > 0.0f) {
                            float f21 = f20 - (((float) j) / 500.0f);
                            fArr6[i7] = f21;
                            if (f21 <= 0.0f) {
                                fArr6[i7] = 0.0f;
                                if (i7 == this.O) {
                                    this.O = -1;
                                }
                            }
                            z2 = true;
                            i7++;
                        }
                    }
                    if (i7 == this.O) {
                        this.O = -1;
                    }
                    i7++;
                }
            }
            i = 20;
        } else {
            fArr2 = fArr;
            paint = paint5;
            z = true;
            f2 = 180.0f;
            f3 = 8.0f;
            i = 20;
            z2 = false;
        }
        if (realCount > i || this.V != 0.0f) {
            String currentTitle = getCurrentTitle();
            TextPaint textPaint = this.U;
            float measureText = textPaint.measureText(currentTitle);
            float measuredWidth = getMeasuredWidth() - nm.M(f3);
            RectF rectF2 = this.a;
            rectF2.right = measuredWidth;
            rectF2.left = measuredWidth - (nm.O(16.0f) + measureText);
            float M5 = nm.M(f3);
            rectF2.top = M5;
            rectF2.bottom = M5 + nm.M(26.0f);
            float O = nm.O(12.0f);
            canvas.save();
            if (realCount > 20) {
                z3 = z;
            } else {
                z3 = false;
            }
            float f22 = this.V;
            if (z3) {
                if (f22 != 1.0f) {
                    f22 += ((float) j) / 150.0f;
                    this.V = f22;
                }
            } else if (f22 != 0.0f) {
                f22 -= ((float) j) / 150.0f;
                this.V = f22;
            }
            if (f22 >= 1.0f) {
                this.V = 1.0f;
            } else if (f22 <= 0.0f) {
                this.V = 0.0f;
            } else {
                invalidate();
            }
            float f23 = this.V;
            canvas.scale(f23, f23, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, O, O, paint);
            canvas.drawText(getCurrentTitle(), rectF2.centerX(), nm.O(18.5f) + rectF2.top, textPaint);
            canvas.restore();
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (this.I[i8]) {
                float f24 = fArr2[i8];
                if (f24 < 1.0f) {
                    float f25 = (((float) j) / f2) + f24;
                    fArr2[i8] = f25;
                    if (f25 > 1.0f) {
                        fArr2[i8] = 1.0f;
                    }
                    z2 = z;
                }
            } else {
                float f26 = fArr2[i8];
                if (f26 > 0.0f) {
                    float f27 = f26 - (((float) j) / f2);
                    fArr2[i8] = f27;
                    if (f27 < 0.0f) {
                        fArr2[i8] = 0.0f;
                    }
                    z2 = z;
                }
            }
        }
        if (z2) {
            postInvalidateOnAnimation();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.x.reset();
        RectF rectF = this.y;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.x.addRoundRect(rectF, new float[]{nm.M(13.0f), nm.M(13.0f), nm.M(13.0f), nm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        Rect rect = this.c;
        rect.set(0, 0, i, (int) (currentActionBarHeight * 0.5f));
        Rect rect2 = this.d;
        rect2.set(0, (int) (i2 - (nm.M(72.0f) * 0.5f)), i, i2);
        this.f.setBounds(0, rect.bottom, i, nm.M(16.0f) + currentActionBarHeight);
        this.h.setBounds(0, (i2 - nm.M(72.0f)) - nm.M(24.0f), i, rect2.top);
        GradientDrawable[] gradientDrawableArr = this.H;
        int i5 = i / 5;
        gradientDrawableArr[0].setBounds(0, 0, i5, i2);
        gradientDrawableArr[1].setBounds(i - i5, 0, i, i2);
    }

    public void setProfileGalleryView(s19 s19Var) {
        this.T = s19Var;
    }

    @Override
    public void c() {
    }
}
