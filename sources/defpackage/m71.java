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
public final class m71 extends FrameLayout implements ptb {
    public float[] E;
    public final y71 F;
    public final vn a;
    public final TextView[] b;
    public final RectF c;
    public final we6 d;
    public Float e;
    public Float f;
    public final um h;
    public final um n;
    public final um r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    private Path y;

    public m71(y71 y71Var, Context context) {
        super(context);
        float f;
        this.F = y71Var;
        this.b = new TextView[3];
        this.c = new RectF();
        this.d = new we6();
        k63 k63Var = k63.h;
        this.h = new um(450L, this, k63Var);
        this.n = new um(450L, this, k63Var);
        this.r = new um(450L, this, k63Var);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        vn vnVar = new vn(context, false, false, false);
        this.a = vnVar;
        vnVar.b(0.35f, 350L, k63Var);
        vnVar.setTypeface(pl.o());
        vnVar.setTextSize(pl.M(20.0f));
        vnVar.setText(qf6.M0(2131744456, null));
        vnVar.setGravity(17);
        uub.U(vnVar, wtb.G6, null);
        addView(vnVar, sye.e(-2, 26, 49));
        for (int i = 0; i < 3; i++) {
            this.b[i] = new TextView(context);
            this.b[i].setTextSize(1, 13.0f);
            this.b[i].setGravity(17);
            this.b[i].setPadding(pl.M(24.0f), 0, pl.M(24.0f), 0);
            if (i == 0) {
                this.b[i].setText(qf6.M0(2131744455, null));
            } else if (i == 1) {
                this.b[i].setAlpha(0.0f);
                this.b[i].setText(qf6.M0(2131744453, null));
                this.b[i].setVisibility(4);
            } else if (i == 2) {
                this.b[i].setText(qf6.M0(2131744461, null));
                this.b[i].setAlpha(0.0f);
                this.b[i].setVisibility(4);
            }
            uub.X(this.b[i], wtb.B6, null);
            View view = this.b[i];
            if (i == 2) {
                f = 12.0f;
            } else {
                f = -6.0f;
            }
            addView(view, sye.d(-2, -2.0f, 17, 0.0f, f, 0.0f, 0.0f));
        }
        this.d.f(wtb.w0(null, wtb.z8, false), wtb.p1(0.2f, wtb.w0(null, wtb.B6, false)));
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
        hashSet.add(Integer.valueOf(wtb.z8));
    }

    public final void b(float f, float f2, boolean z) {
        String M0;
        if (z) {
            M0 = qf6.M0(2131744456, null);
        } else {
            M0 = qf6.M0(2131744462, null);
        }
        this.a.setText(M0);
        if (z) {
            int i = (f > 0.01f ? 1 : (f == 0.01f ? 0 : -1));
            TextView[] textViewArr = this.b;
            if (i < 0) {
                textViewArr[1].setText(qf6.a0(null, null, 2131744452, y71.l0(f)));
            } else {
                textViewArr[1].setText(qf6.a0(null, null, 2131744453, y71.l0(f)));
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
                f2 = pl.M(8.0f);
            }
            textView.setTranslationY(f2);
            invalidate();
        } else if (z) {
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
                textView.setAlpha(0.0f);
                textView.setTranslationY(pl.M(8.0f));
            }
            textView.animate().alpha(1.0f).translationY(0.0f).setInterpolator(k63.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final m71 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r2;
                    m71 m71Var = this.b;
                    switch (b) {
                        case 0:
                            m71Var.invalidate();
                            return;
                        default:
                            m71Var.invalidate();
                            return;
                    }
                }
            }).start();
        } else {
            textView.animate().alpha(0.0f).translationY(pl.M(8.0f)).setListener(new ai4(textView)).setInterpolator(k63.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final m71 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r2;
                    m71 m71Var = this.b;
                    switch (b) {
                        case 0:
                            m71Var.invalidate();
                            return;
                        default:
                            m71Var.invalidate();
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
        um umVar = this.h;
        float e2 = umVar.e(false, floatValue);
        Float f5 = this.f;
        if (f5 == null) {
            floatValue2 = 0.0f;
        } else {
            floatValue2 = f5.floatValue();
        }
        float e3 = this.n.e(false, floatValue2);
        int i2 = wtb.z8;
        int w0 = wtb.w0(null, i2, false);
        Paint paint = this.s;
        paint.setColor(w0);
        paint.setAlpha((int) (paint.getAlpha() * alpha));
        RectF rectF2 = pl.P;
        RectF rectF3 = this.c;
        float f6 = 1.0f - e;
        rectF2.set(Math.max((Math.max(pl.M(4.0f), rectF3.width() * e3) * f6) + rectF3.left, (Math.max(pl.M(4.0f), rectF3.width() * e2) * f6) + rectF3.left) + pl.M(1.0f), rectF3.top, rectF3.right, rectF3.bottom);
        if (rectF2.left < rectF2.right && rectF2.width() > pl.M(3.0f)) {
            rectF = rectF3;
            a(pl.M(pl.W1(e, 1, 2)), pl.M(2.0f), canvas, paint, rectF2);
        } else {
            rectF = rectF3;
        }
        we6 we6Var = this.d;
        we6Var.e(rectF);
        we6Var.setAlpha((int) (255.0f * alpha * e));
        we6Var.draw(canvas);
        int i3 = wtb.h7;
        int f7 = mo2.f(0.75f, wtb.w0(null, i3, false), wtb.w0(null, i2, false));
        Paint paint2 = this.x;
        paint2.setColor(f7);
        paint2.setAlpha((int) (paint2.getAlpha() * alpha));
        rectF2.set((Math.max(pl.M(4.0f), rectF.width() * e2) * f6) + rectF.left + pl.M(1.0f), rectF.top, (Math.max(pl.M(4.0f), rectF.width() * e3) * f6) + rectF.left, rectF.bottom);
        if (rectF2.width() > pl.M(3.0f)) {
            float M = pl.M(1.0f);
            if (e3 > 0.97f) {
                f3 = 2.0f;
            } else {
                f3 = 1.0f;
            }
            float M2 = pl.M(f3);
            i = i3;
            a(M, M2, canvas, paint2, rectF2);
        } else {
            i = i3;
        }
        int w02 = wtb.w0(null, i, false);
        Paint paint3 = this.w;
        paint3.setColor(w02);
        paint3.setAlpha((int) (paint3.getAlpha() * alpha));
        float f8 = rectF.left;
        rectF2.set(f8, rectF.top, (Math.max(pl.M(4.0f), rectF.width() * e2) * f6) + f8, rectF.bottom);
        float M3 = pl.M(2.0f);
        if (e2 > 0.97f) {
            f2 = 2.0f;
        } else {
            f2 = 1.0f;
        }
        a(M3, pl.M(f2), canvas, paint3, rectF2);
        if (e > 0.0f || umVar.i) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int min = (int) Math.min(pl.M(174.0f), size * 0.8d);
        measureChildren(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        int M = pl.M(72.0f);
        int i5 = 0;
        int i6 = 0;
        while (true) {
            TextView[] textViewArr = this.b;
            if (i5 < textViewArr.length) {
                int measuredHeight = textViewArr[i5].getMeasuredHeight();
                if (i5 == 2) {
                    i4 = pl.M(16.0f);
                } else {
                    i4 = 0;
                }
                i6 = Math.max(i6, measuredHeight - i4);
                i5++;
            } else {
                setMeasuredDimension(size, M + i6);
                this.c.set((size - min) / 2.0f, i3 - pl.M(30.0f), (size + min) / 2.0f, i3 - pl.M(26.0f));
                return;
            }
        }
    }

    @Override
    public final void updateColors() {
        try {
            we6 we6Var = this.d;
            if (we6Var != null) {
                we6Var.f(wtb.w0(null, wtb.z8, false), wtb.p1(0.2f, wtb.w0(null, wtb.B6, false)));
                invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
