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
public final class k91 extends FrameLayout implements hrd {
    public float[] H;
    public final x91 I;
    public final ip a;
    public final TextView[] b;
    public final RectF c;
    public final wn6 d;
    public Float e;
    public Float f;
    public final go h;
    public final go n;
    public final go r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    private Path y;

    public k91(x91 x91Var, Context context) {
        super(context);
        float f;
        this.I = x91Var;
        this.b = new TextView[3];
        this.c = new RectF();
        this.d = new wn6();
        d93 d93Var = d93.h;
        this.h = new go(450L, this, d93Var);
        this.n = new go(450L, this, d93Var);
        this.r = new go(450L, this, d93Var);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        ip ipVar = new ip(context, false, false, false);
        this.a = ipVar;
        ipVar.b(0.35f, 350L, d93Var);
        ipVar.setTypeface(an.o());
        ipVar.setTextSize(an.M(20.0f));
        ipVar.setText(qo6.M0(2131744269, null));
        ipVar.setGravity(17);
        qsd.U(ipVar, ord.A6, null);
        addView(ipVar, tzg.e(-2, 26, 49));
        for (int i = 0; i < 3; i++) {
            this.b[i] = new TextView(context);
            this.b[i].setTextSize(1, 13.0f);
            this.b[i].setGravity(17);
            this.b[i].setPadding(an.M(24.0f), 0, an.M(24.0f), 0);
            if (i == 0) {
                this.b[i].setText(qo6.M0(2131744268, null));
            } else if (i == 1) {
                this.b[i].setAlpha(0.0f);
                this.b[i].setText(qo6.M0(2131744266, null));
                this.b[i].setVisibility(4);
            } else if (i == 2) {
                this.b[i].setText(qo6.M0(2131744274, null));
                this.b[i].setAlpha(0.0f);
                this.b[i].setVisibility(4);
            }
            qsd.X(this.b[i], ord.v6, null);
            View view = this.b[i];
            if (i == 2) {
                f = 12.0f;
            } else {
                f = -6.0f;
            }
            addView(view, tzg.d(-2, -2.0f, 17, 0.0f, f, 0.0f, 0.0f));
        }
        this.d.g(ord.v0(null, ord.t8, false), ord.q1(0.2f, ord.v0(null, ord.v6, false)));
        this.d.k(4.0f);
        this.d.setCallback(this);
    }

    public final void a(float f, float f2, Canvas canvas, Paint paint, RectF rectF) {
        Path path = this.y;
        if (path == null) {
            this.y = new Path();
        } else {
            path.rewind();
        }
        float[] fArr = this.H;
        if (fArr == null) {
            fArr = new float[8];
            this.H = fArr;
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
        hashSet.add(Integer.valueOf(ord.t8));
    }

    public final void b(float f, float f2, boolean z) {
        String M0;
        if (z) {
            M0 = qo6.M0(2131744269, null);
        } else {
            M0 = qo6.M0(2131744275, null);
        }
        this.a.setText(M0);
        if (z) {
            int i = (f > 0.01f ? 1 : (f == 0.01f ? 0 : -1));
            TextView[] textViewArr = this.b;
            if (i < 0) {
                textViewArr[1].setText(qo6.a0(null, null, 2131744265, x91.t0(f)));
            } else {
                textViewArr[1].setText(qo6.a0(null, null, 2131744266, x91.t0(f)));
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
        if (System.currentTimeMillis() - this.I.e0 > 40) {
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
                f2 = an.M(8.0f);
            }
            textView.setTranslationY(f2);
            invalidate();
        } else if (z) {
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
                textView.setAlpha(0.0f);
                textView.setTranslationY(an.M(8.0f));
            }
            textView.animate().alpha(1.0f).translationY(0.0f).setInterpolator(d93.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final k91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r2;
                    k91 k91Var = this.b;
                    switch (b) {
                        case 0:
                            k91Var.invalidate();
                            return;
                        default:
                            k91Var.invalidate();
                            return;
                    }
                }
            }).start();
        } else {
            textView.animate().alpha(0.0f).translationY(an.M(8.0f)).setListener(new pp4(textView)).setInterpolator(d93.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final k91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r2;
                    k91 k91Var = this.b;
                    switch (b) {
                        case 0:
                            k91Var.invalidate();
                            return;
                        default:
                            k91Var.invalidate();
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
        float f4 = this.r.f(false, f);
        Float f5 = this.e;
        if (f5 == null) {
            floatValue = 0.0f;
        } else {
            floatValue = f5.floatValue();
        }
        go goVar = this.h;
        float f6 = goVar.f(false, floatValue);
        Float f7 = this.f;
        if (f7 == null) {
            floatValue2 = 0.0f;
        } else {
            floatValue2 = f7.floatValue();
        }
        float f8 = this.n.f(false, floatValue2);
        int i2 = ord.t8;
        int v0 = ord.v0(null, i2, false);
        Paint paint = this.s;
        paint.setColor(v0);
        paint.setAlpha((int) (paint.getAlpha() * alpha));
        RectF rectF2 = an.P;
        RectF rectF3 = this.c;
        float f9 = 1.0f - f4;
        rectF2.set(Math.max((Math.max(an.M(4.0f), rectF3.width() * f8) * f9) + rectF3.left, (Math.max(an.M(4.0f), rectF3.width() * f6) * f9) + rectF3.left) + an.M(1.0f), rectF3.top, rectF3.right, rectF3.bottom);
        if (rectF2.left < rectF2.right && rectF2.width() > an.M(3.0f)) {
            rectF = rectF3;
            a(an.M(an.Y1(f4, 1, 2)), an.M(2.0f), canvas, paint, rectF2);
        } else {
            rectF = rectF3;
        }
        wn6 wn6Var = this.d;
        wn6Var.f(rectF);
        wn6Var.setAlpha((int) (255.0f * alpha * f4));
        wn6Var.draw(canvas);
        int i3 = ord.b7;
        int f10 = gr2.f(0.75f, ord.v0(null, i3, false), ord.v0(null, i2, false));
        Paint paint2 = this.x;
        paint2.setColor(f10);
        paint2.setAlpha((int) (paint2.getAlpha() * alpha));
        rectF2.set((Math.max(an.M(4.0f), rectF.width() * f6) * f9) + rectF.left + an.M(1.0f), rectF.top, (Math.max(an.M(4.0f), rectF.width() * f8) * f9) + rectF.left, rectF.bottom);
        if (rectF2.width() > an.M(3.0f)) {
            float M = an.M(1.0f);
            if (f8 > 0.97f) {
                f3 = 2.0f;
            } else {
                f3 = 1.0f;
            }
            float M2 = an.M(f3);
            i = i3;
            a(M, M2, canvas, paint2, rectF2);
        } else {
            i = i3;
        }
        int v02 = ord.v0(null, i, false);
        Paint paint3 = this.w;
        paint3.setColor(v02);
        paint3.setAlpha((int) (paint3.getAlpha() * alpha));
        float f11 = rectF.left;
        rectF2.set(f11, rectF.top, (Math.max(an.M(4.0f), rectF.width() * f6) * f9) + f11, rectF.bottom);
        float M3 = an.M(2.0f);
        if (f6 > 0.97f) {
            f2 = 2.0f;
        } else {
            f2 = 1.0f;
        }
        a(M3, an.M(f2), canvas, paint3, rectF2);
        if (f4 > 0.0f || goVar.i) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int min = (int) Math.min(an.M(174.0f), size * 0.8d);
        measureChildren(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        int M = an.M(72.0f);
        int i5 = 0;
        int i6 = 0;
        while (true) {
            TextView[] textViewArr = this.b;
            if (i5 < textViewArr.length) {
                int measuredHeight = textViewArr[i5].getMeasuredHeight();
                if (i5 == 2) {
                    i4 = an.M(16.0f);
                } else {
                    i4 = 0;
                }
                i6 = Math.max(i6, measuredHeight - i4);
                i5++;
            } else {
                setMeasuredDimension(size, M + i6);
                this.c.set((size - min) / 2.0f, i3 - an.M(30.0f), (size + min) / 2.0f, i3 - an.M(26.0f));
                return;
            }
        }
    }

    @Override
    public final void updateColors() {
        try {
            wn6 wn6Var = this.d;
            if (wn6Var != null) {
                wn6Var.g(ord.v0(null, ord.t8, false), ord.q1(0.2f, ord.v0(null, ord.v6, false)));
                invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
