package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class o61 extends FrameLayout implements qrb {
    public float[] E;
    public final a71 F;
    public final in a;
    public final TextView[] b;
    public final RectF c;
    public final dd6 d;
    public Float e;
    public Float f;
    public final mm h;
    public final mm n;
    public final mm r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    private Path y;

    public o61(a71 a71Var, Context context) {
        super(context);
        float f;
        this.F = a71Var;
        this.b = new TextView[3];
        this.c = new RectF();
        this.d = new dd6();
        v43 v43Var = v43.h;
        this.h = new mm(450L, this, v43Var);
        this.n = new mm(450L, this, v43Var);
        this.r = new mm(450L, this, v43Var);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        in inVar = new in(context, false, false, false);
        this.a = inVar;
        inVar.b(0.35f, 350L, v43Var);
        inVar.setTypeface(hl.o());
        inVar.setTextSize(hl.M(20.0f));
        inVar.setText(xd6.M0(2131744465, null));
        inVar.setGravity(17);
        vsb.U(inVar, xrb.G6, null);
        addView(inVar, rwe.e(-2, 26, 49));
        for (int i = 0; i < 3; i++) {
            this.b[i] = new TextView(context);
            this.b[i].setTextSize(1, 13.0f);
            this.b[i].setGravity(17);
            this.b[i].setPadding(hl.M(24.0f), 0, hl.M(24.0f), 0);
            if (i == 0) {
                this.b[i].setText(xd6.M0(2131744464, null));
            } else if (i == 1) {
                this.b[i].setAlpha(0.0f);
                this.b[i].setText(xd6.M0(2131744462, null));
                this.b[i].setVisibility(4);
            } else if (i == 2) {
                this.b[i].setText(xd6.M0(2131744470, null));
                this.b[i].setAlpha(0.0f);
                this.b[i].setVisibility(4);
            }
            vsb.X(this.b[i], xrb.B6, null);
            View view = this.b[i];
            if (i == 2) {
                f = 12.0f;
            } else {
                f = -6.0f;
            }
            addView(view, rwe.d(-2, -2.0f, 17, 0.0f, f, 0.0f, 0.0f));
        }
        this.d.f(xrb.w0(null, xrb.z8, false), xrb.p1(0.2f, xrb.w0(null, xrb.B6, false)));
        this.d.j(4.0f);
        this.d.setCallback(this);
    }

    public final void a(float f, float f2, Canvas canvas, Paint paint, RectF rectF) {
        Path path = this.y;
        if (path == null) {
            this.y = new Path();
        } else {
            path.rewind();
        }
        float[] fArr = this.E;
        if (fArr == null) {
            fArr = new float[8];
            this.E = fArr;
        }
        fArr[7] = f;
        fArr[6] = f;
        fArr[1] = f;
        fArr[0] = f;
        fArr[5] = f2;
        fArr[4] = f2;
        fArr[3] = f2;
        fArr[2] = f2;
        this.y.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.y, paint);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.z8));
    }

    public final void b(float f, float f2, boolean z) {
        String M0;
        if (z) {
            M0 = xd6.M0(2131744465, null);
        } else {
            M0 = xd6.M0(2131744471, null);
        }
        this.a.setText(M0);
        if (z) {
            int i = (f > 0.01f ? 1 : (f == 0.01f ? 0 : -1));
            TextView[] textViewArr = this.b;
            if (i < 0) {
                textViewArr[1].setText(xd6.a0(null, null, 2131744461, a71.k0(f)));
            } else {
                textViewArr[1].setText(xd6.a0(null, null, 2131744462, a71.k0(f)));
            }
            c(1);
        } else {
            c(2);
        }
        this.e = Float.valueOf(f);
        this.f = Float.valueOf(f2);
        invalidate();
    }

    public final void c(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (System.currentTimeMillis() - this.F.b0 > 40) {
            z = true;
        } else {
            z = false;
        }
        TextView[] textViewArr = this.b;
        TextView textView = textViewArr[0];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        d(textView, z2, z);
        TextView textView2 = textViewArr[1];
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        d(textView2, z3, z);
        TextView textView3 = textViewArr[2];
        if (i == 2) {
            z4 = true;
        }
        d(textView3, z4, z);
    }

    public final void d(TextView textView, boolean z, boolean z2) {
        if (textView == null) {
            return;
        }
        int i = 0;
        if (textView.getParent() == null) {
            z2 = false;
        }
        Integer num = null;
        textView.animate().setListener(null).cancel();
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z2) {
            if (!z) {
                i = 4;
            }
            textView.setVisibility(i);
            if (z) {
                num = 1;
            }
            textView.setTag(num);
            if (!z) {
                f = 0.0f;
            }
            textView.setAlpha(f);
            if (!z) {
                f2 = hl.M(8.0f);
            }
            textView.setTranslationY(f2);
            invalidate();
        } else if (z) {
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
                textView.setAlpha(0.0f);
                textView.setTranslationY(hl.M(8.0f));
            }
            textView.animate().alpha(1.0f).translationY(0.0f).setInterpolator(v43.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final o61 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r2;
                    o61 o61Var = this.b;
                    switch (b) {
                        case 0:
                            o61Var.invalidate();
                            return;
                        default:
                            o61Var.invalidate();
                            return;
                    }
                }
            }).start();
        } else {
            textView.animate().alpha(0.0f).translationY(hl.M(8.0f)).setListener(new jg4(textView)).setInterpolator(v43.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final o61 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r2;
                    o61 o61Var = this.b;
                    switch (b) {
                        case 0:
                            o61Var.invalidate();
                            return;
                        default:
                            o61Var.invalidate();
                            return;
                    }
                }
            }).start();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float floatValue;
        float floatValue2;
        RectF rectF;
        int i;
        float f2;
        float f3;
        float alpha = 1.0f - this.b[2].getAlpha();
        if (this.e == null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.r.e(false, f);
        Float f4 = this.e;
        if (f4 == null) {
            floatValue = 0.0f;
        } else {
            floatValue = f4.floatValue();
        }
        mm mmVar = this.h;
        float e2 = mmVar.e(false, floatValue);
        Float f5 = this.f;
        if (f5 == null) {
            floatValue2 = 0.0f;
        } else {
            floatValue2 = f5.floatValue();
        }
        float e3 = this.n.e(false, floatValue2);
        int i2 = xrb.z8;
        int w0 = xrb.w0(null, i2, false);
        Paint paint = this.s;
        paint.setColor(w0);
        paint.setAlpha((int) (paint.getAlpha() * alpha));
        RectF rectF2 = hl.P;
        RectF rectF3 = this.c;
        float f6 = 1.0f - e;
        rectF2.set(Math.max((Math.max(hl.M(4.0f), rectF3.width() * e3) * f6) + rectF3.left, (Math.max(hl.M(4.0f), rectF3.width() * e2) * f6) + rectF3.left) + hl.M(1.0f), rectF3.top, rectF3.right, rectF3.bottom);
        if (rectF2.left < rectF2.right && rectF2.width() > hl.M(3.0f)) {
            rectF = rectF3;
            a(hl.M(hl.V1(e, 1, 2)), hl.M(2.0f), canvas, paint, rectF2);
        } else {
            rectF = rectF3;
        }
        dd6 dd6Var = this.d;
        dd6Var.e(rectF);
        dd6Var.setAlpha((int) (255.0f * alpha * e));
        dd6Var.draw(canvas);
        int i3 = xrb.h7;
        int f7 = fn2.f(0.75f, xrb.w0(null, i3, false), xrb.w0(null, i2, false));
        Paint paint2 = this.x;
        paint2.setColor(f7);
        paint2.setAlpha((int) (paint2.getAlpha() * alpha));
        rectF2.set((Math.max(hl.M(4.0f), rectF.width() * e2) * f6) + rectF.left + hl.M(1.0f), rectF.top, (Math.max(hl.M(4.0f), rectF.width() * e3) * f6) + rectF.left, rectF.bottom);
        if (rectF2.width() > hl.M(3.0f)) {
            float M = hl.M(1.0f);
            if (e3 > 0.97f) {
                f3 = 2.0f;
            } else {
                f3 = 1.0f;
            }
            float M2 = hl.M(f3);
            i = i3;
            a(M, M2, canvas, paint2, rectF2);
        } else {
            i = i3;
        }
        int w02 = xrb.w0(null, i, false);
        Paint paint3 = this.w;
        paint3.setColor(w02);
        paint3.setAlpha((int) (paint3.getAlpha() * alpha));
        float f8 = rectF.left;
        rectF2.set(f8, rectF.top, (Math.max(hl.M(4.0f), rectF.width() * e2) * f6) + f8, rectF.bottom);
        float M3 = hl.M(2.0f);
        if (e2 > 0.97f) {
            f2 = 2.0f;
        } else {
            f2 = 1.0f;
        }
        a(M3, hl.M(f2), canvas, paint3, rectF2);
        if (e > 0.0f || mmVar.i) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int min = (int) Math.min(hl.M(174.0f), size * 0.8d);
        measureChildren(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        int M = hl.M(72.0f);
        int i5 = 0;
        int i6 = 0;
        while (true) {
            TextView[] textViewArr = this.b;
            if (i5 < textViewArr.length) {
                int measuredHeight = textViewArr[i5].getMeasuredHeight();
                if (i5 == 2) {
                    i4 = hl.M(16.0f);
                } else {
                    i4 = 0;
                }
                i6 = Math.max(i6, measuredHeight - i4);
                i5++;
            } else {
                setMeasuredDimension(size, M + i6);
                this.c.set((size - min) / 2.0f, i3 - hl.M(30.0f), (size + min) / 2.0f, i3 - hl.M(26.0f));
                return;
            }
        }
    }

    @Override
    public final void updateColors() {
        try {
            dd6 dd6Var = this.d;
            if (dd6Var != null) {
                dd6Var.f(xrb.w0(null, xrb.z8, false), xrb.p1(0.2f, xrb.w0(null, xrb.B6, false)));
                invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
