package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class rya extends View {
    public float E;
    public int F;
    public String[] G;
    public int[] H;
    public Drawable[] I;
    public int J;
    public int K;
    public float L;
    public final gn M;
    public final gn N;
    public qya O;
    public final k0c P;
    public final rf6 a;
    public final Paint b;
    public final Paint c;
    public final TextPaint d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public boolean x;
    public float y;

    public rya(Context context, k0c k0cVar) {
        super(context);
        this.s = -1;
        this.K = Integer.MIN_VALUE;
        a73 a73Var = a73.f;
        this.M = new gn(120L, this, a73Var);
        this.N = new gn(150L, this, a73Var);
        this.P = k0cVar;
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        textPaint.setTextSize(bm.M(13.0f));
        this.a = new rf6(this, (byte) 2);
    }

    public void setOption(int i) {
        if (this.J != i) {
            bm.b4(this);
        }
        this.J = i;
        qya qyaVar = this.O;
        if (qyaVar != null) {
            qyaVar.l(i);
        }
        invalidate();
    }

    public final void b(int i, Drawable[] drawableArr, String... strArr) {
        String[] strArr2;
        this.G = strArr;
        this.I = drawableArr;
        this.J = i;
        this.H = new int[strArr.length];
        int i2 = 0;
        while (true) {
            if (i2 >= this.G.length) {
                break;
            }
            this.H[i2] = (int) Math.ceil(this.d.measureText(strArr2[i2]));
            i2++;
        }
        Drawable[] drawableArr2 = this.I;
        if (drawableArr2 != null) {
            for (Drawable drawable : drawableArr2) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            }
        }
        requestLayout();
    }

    public int getSelectedIndex() {
        return this.J;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        float f5;
        int M;
        int M2;
        int i2;
        Canvas canvas2 = canvas;
        char c = 0;
        float f6 = this.M.f(false, this.J);
        float f7 = 0.0f;
        float f8 = 1.0f;
        if (this.w) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f9 = this.N.f(false, f);
        int i3 = 2;
        int M3 = bm.M(11.0f) + (getMeasuredHeight() / 2);
        int i4 = 0;
        while (true) {
            int length = this.G.length;
            int i5 = this.n;
            int i6 = this.r;
            k0c k0cVar = this.P;
            Paint paint = this.b;
            if (i4 < length) {
                int i7 = i6 + (this.h << 1);
                int i8 = this.f;
                int i9 = (i8 / i3) + ((i7 + i8) * i4) + i5;
                float f10 = i4;
                float f11 = f10 - f6;
                char c2 = c;
                float max = Math.max(f7, f8 - Math.abs(f11));
                float a = u7f.a((f6 - f10) + f8, f7, f8);
                int u0 = p0c.u0(p0c.G6, k0cVar);
                float f12 = f8;
                int u02 = p0c.u0(p0c.H6, k0cVar);
                int i10 = this.K;
                int i11 = i3;
                if (i10 != Integer.MIN_VALUE && i4 <= i10) {
                    f2 = 0.5f;
                } else {
                    f2 = f12;
                }
                int f13 = fp2.f(a, u0, p0c.p1(f2, u02));
                paint.setColor(f13);
                Paint paint2 = this.c;
                paint2.setColor(f13);
                float f14 = M3;
                canvas2.drawCircle(i9, f14, bm.Y1(max, this.f / 2, bm.M(6.0f)), paint);
                if (i4 != 0) {
                    int i12 = (i9 - (this.f / 2)) - this.h;
                    int i13 = this.r;
                    int i14 = i12 - i13;
                    f3 = 3.0f;
                    int i15 = this.s;
                    if (i15 != -1 && i4 - 1 >= i15) {
                        int M4 = bm.M(3.0f) + i14;
                        int M5 = (i13 - bm.M(3.0f)) / bm.M(13.0f);
                        if (this.e != M5) {
                            i2 = M4;
                            i = i9;
                            float[] fArr = new float[i11];
                            fArr[c2] = bm.M(6.0f);
                            fArr[1] = (M2 - (bm.M(8.0f) * M5)) / (M5 - 1);
                            paint2.setPathEffect(new DashPathEffect(fArr, 0.0f));
                            this.e = M5;
                        } else {
                            i2 = M4;
                            i = i9;
                        }
                        canvas2 = canvas;
                        canvas2.drawLine(bm.M(f12) + i2, f14, (i2 + M2) - bm.M(f12), f14, paint2);
                    } else {
                        i = i9;
                        float f15 = f11 - f12;
                        float a2 = u7f.a(f12 - Math.abs(f15), 0.0f, f12);
                        int M6 = (int) (i13 - (bm.M(3.0f) * u7f.a(f12 - Math.min(Math.abs(f11), Math.abs(f15)), 0.0f, f12)));
                        f12 = 1.0f;
                        canvas2 = canvas;
                        canvas2.drawRect((int) ((bm.M(3.0f) * a2) + i14), M3 - bm.M(1.0f), M6 + M, bm.M(1.0f) + M3, paint);
                    }
                } else {
                    i = i9;
                    f3 = 3.0f;
                }
                int i16 = this.H[i4];
                String str = this.G[i4];
                int f16 = fp2.f(max, p0c.u0(p0c.s6, k0cVar), p0c.u0(p0c.h6, k0cVar));
                TextPaint textPaint = this.d;
                textPaint.setColor(f16);
                if (this.I != null) {
                    canvas2.save();
                    if (i4 == 0) {
                        canvas2.translate(bm.M(12.0f), bm.M(15.5f));
                    } else if (i4 == this.G.length - 1) {
                        canvas2.translate(((getMeasuredWidth() - i16) - bm.M(22.0f)) - bm.M(10.0f), bm.M(28.0f) - bm.M(12.5f));
                    } else {
                        canvas2.translate((i - (i16 / 2)) - bm.M(10.0f), bm.M(28.0f) - bm.M(12.5f));
                    }
                    this.I[i4].setColorFilter(textPaint.getColor(), PorterDuff.Mode.MULTIPLY);
                    this.I[i4].draw(canvas2);
                    canvas2.restore();
                    canvas2.save();
                    float intrinsicWidth = this.I[i4].getIntrinsicWidth() / 2.0f;
                    if (i4 == 0) {
                        f5 = f3;
                    } else {
                        f5 = 2.0f;
                    }
                    f4 = 0.0f;
                    canvas2.translate(intrinsicWidth - bm.M(f5), 0.0f);
                } else {
                    f4 = 0.0f;
                }
                if (i4 == 0) {
                    canvas2.drawText(str, bm.M(22.0f), bm.M(28.0f), textPaint);
                } else if (i4 == this.G.length - 1) {
                    canvas2.drawText(str, (getMeasuredWidth() - i16) - bm.M(22.0f), bm.M(28.0f), textPaint);
                } else {
                    canvas2.drawText(str, i - (i16 / 2), bm.M(28.0f), textPaint);
                }
                if (this.I != null) {
                    canvas2.restore();
                }
                i4++;
                f7 = f4;
                c = c2;
                f8 = f12;
                i3 = 2;
            } else {
                int i17 = this.f;
                float f17 = ((i6 + (this.h << 1) + i17) * f6) + i5 + (i17 / 2);
                int i18 = p0c.H6;
                paint.setColor(fp2.p(p0c.u0(i18, k0cVar), 80));
                float f18 = M3;
                canvas2.drawCircle(f17, f18, bm.M(f9 * 12.0f), paint);
                paint.setColor(p0c.u0(i18, k0cVar));
                canvas2.drawCircle(f17, f18, bm.M(6.0f), paint);
                return;
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(74.0f), 1073741824));
        this.f = bm.M(6.0f);
        this.h = bm.M(2.0f);
        this.n = bm.M(22.0f);
        int measuredWidth = getMeasuredWidth();
        int i3 = this.f;
        String[] strArr = this.G;
        this.r = (((measuredWidth - (i3 * strArr.length)) - ((strArr.length - 1) * (this.h << 1))) - (this.n << 1)) / Math.max(1, strArr.length - 1);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        boolean z;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float a = u7f.a(((this.f / 2.0f) + (x - this.n)) / ((this.r + (this.h << 1)) + i), 0.0f, this.G.length - 1);
        if (Math.abs(a - Math.round(a)) < 0.35f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            a = Math.round(a);
        }
        int i2 = this.K;
        if (i2 != Integer.MIN_VALUE) {
            a = Math.max(a, i2);
        }
        if (motionEvent.getAction() == 0) {
            this.y = x;
            this.E = y;
            this.L = a;
            this.F = this.J;
            this.x = true;
            invalidate();
            return true;
        } else if (motionEvent.getAction() == 2) {
            if (!this.w && Math.abs(this.y - x) > Math.abs(this.E - y)) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if (this.x && Math.abs(this.y - x) >= bm.e) {
                this.w = true;
                this.x = false;
            }
            if (this.w) {
                this.L = a;
                invalidate();
                if (Math.round(this.L) != this.J && z) {
                    setOption(Math.round(this.L));
                }
            }
            invalidate();
            return true;
        } else if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return true;
        } else {
            if (!this.w) {
                this.L = a;
                if (motionEvent.getAction() == 1 && Math.round(this.L) != this.J) {
                    setOption(Math.round(this.L));
                }
            } else {
                int i3 = this.J;
                if (i3 != this.F) {
                    setOption(i3);
                }
            }
            qya qyaVar = this.O;
            if (qyaVar != null) {
                qyaVar.p();
            }
            this.x = false;
            this.w = false;
            invalidate();
            getParent().requestDisallowInterceptTouchEvent(false);
            return true;
        }
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (!super.performAccessibilityAction(i, bundle) && !this.a.g(this, i, bundle)) {
            return false;
        }
        return true;
    }

    public void setCallback(qya qyaVar) {
        this.O = qyaVar;
    }

    public void setDashedFrom(int i) {
        this.s = i;
    }

    public void setMinAllowedIndex(int i) {
        String[] strArr;
        if (i != -1 && (strArr = this.G) != null) {
            i = Math.min(i, strArr.length - 1);
        }
        if (this.K != i) {
            this.K = i;
            if (this.J < i) {
                this.J = i;
            }
            invalidate();
        }
    }
}
