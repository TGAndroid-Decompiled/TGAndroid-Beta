package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class rt8 extends v8b {
    public float[] M1;
    public float[] N1;
    public float O1;
    public boolean P1;
    public int Q1;
    public RectF R1;
    public TextPaint S1;
    public float T1;
    public float U1;
    public String[] V1;
    public tt8 W1;
    public float X1;
    public int Y1;
    public int Z1;
    public int a2;

    @Override
    public final void A(boolean z, boolean z2, boolean z3) {
        super.A(z, z2, z3);
        sn1 sn1Var = this.l0;
        if (sn1Var != null && ((u8b) sn1Var).b != null) {
            yn1 yn1Var = this.k0;
            N(yn1Var.k, yn1Var.l, z2);
        }
    }

    @Override
    public final void C(int i, int i2) {
        ArrayList arrayList;
        double d;
        double d2;
        RectF rectF = this.R1;
        if (this.l0 != null && !this.P1) {
            RectF rectF2 = this.L0;
            float degrees = (float) (Math.toDegrees(Math.atan2((rectF2.centerY() + cn.M(16.0f)) - i2, rectF2.centerX() - i)) - 90.0d);
            float f = 0.0f;
            if (degrees < 0.0f) {
                degrees = (float) (degrees + 360.0d);
            }
            float f2 = degrees / 360.0f;
            int i3 = 0;
            float f3 = 0.0f;
            int i4 = 0;
            while (true) {
                arrayList = this.d;
                if (i4 < arrayList.size()) {
                    if (((st8) arrayList.get(i4)).n || ((st8) arrayList.get(i4)).o != 0.0f) {
                        if (f2 > f3) {
                            float f4 = this.N1[i4] + f3;
                            if (f2 < f4) {
                                f = f4;
                                break;
                            }
                        }
                        f3 += this.N1[i4];
                    }
                    i4++;
                } else {
                    i4 = -1;
                    f3 = 0.0f;
                    break;
                }
            }
            if (this.Q1 != i4 && i4 >= 0) {
                this.Q1 = i4;
                invalidate();
                this.W1.setVisibility(0);
                sh6 sh6Var = (sh6) arrayList.get(i4);
                tt8 tt8Var = this.W1;
                String str = sh6Var.a.d;
                int i5 = sh6Var.m;
                tt8Var.Q.setText(str);
                TextView textView = tt8Var.R;
                textView.setText(Integer.toString((int) this.M1[this.Q1]));
                textView.setTextColor(i5);
                this.W1.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
                double width = rectF.width() / 2.0f;
                int min = (int) Math.min(rectF.centerX() + (Math.cos(Math.toRadians((f * 360.0f) - 90.0f)) * width), rectF.centerX() + (Math.cos(Math.toRadians((f3 * 360.0f) - 90.0f)) * width));
                if (min >= 0) {
                    i3 = min;
                }
                if (this.W1.getMeasuredWidth() + i3 > getMeasuredWidth() - cn.M(16.0f)) {
                    i3 -= (this.W1.getMeasuredWidth() + i3) - (getMeasuredWidth() - cn.M(16.0f));
                }
                int min2 = ((int) Math.min(rectF.centerY(), (int) Math.min((Math.sin(Math.toRadians(d2)) * width) + rectF.centerY(), (Math.sin(Math.toRadians(d)) * width) + rectF.centerY()))) - cn.M(50.0f);
                this.W1.setTranslationX(i3);
                this.W1.setTranslationY(min2);
                cn.b4(this);
            }
            x((this.K0 * this.k0.k) - ji0.o1);
        }
    }

    @Override
    public final boolean D(sn1 sn1Var) {
        u8b u8bVar = (u8b) sn1Var;
        boolean D = super.D(u8bVar);
        if (u8bVar != null) {
            this.M1 = new float[u8bVar.d.size()];
            this.N1 = new float[u8bVar.d.size()];
            A(false, true, false);
        }
        return D;
    }

    @Override
    public final void J(sn1 sn1Var, long j) {
        float length;
        int length2 = sn1Var.a.length;
        long j2 = j - (j % 86400000);
        int i = 0;
        for (int i2 = 0; i2 < length2; i2++) {
            if (j2 >= sn1Var.a[i2]) {
                i = i2;
            }
        }
        if (sn1Var.b.length < 2) {
            length = 0.5f;
        } else {
            length = 1.0f / sn1Var.a.length;
        }
        yn1 yn1Var = this.k0;
        if (i == 0) {
            yn1Var.k = 0.0f;
            yn1Var.l = length;
        } else if (i >= sn1Var.a.length - 1) {
            yn1Var.k = 1.0f - length;
            yn1Var.l = 1.0f;
        } else {
            float f = i * length;
            yn1Var.k = f;
            float f2 = f + length;
            yn1Var.l = f2;
            if (f2 > 1.0f) {
                yn1Var.l = 1.0f;
            }
            A(true, true, false);
        }
    }

    @Override
    public final w8b L(rn1 rn1Var) {
        return new w8b(rn1Var);
    }

    public final void N(float f, float f2, boolean z) {
        float f3;
        if (this.M1 != null) {
            int length = ((u8b) this.l0).b.length;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            for (int i4 = 0; i4 < length; i4++) {
                float f4 = ((u8b) this.l0).b[i4];
                if (f4 >= f && i3 == -1) {
                    i3 = i4;
                }
                if (f4 <= f2) {
                    i2 = i4;
                }
            }
            if (i2 < i3) {
                i3 = i2;
            }
            if (z || this.a2 != i2 || this.Z1 != i3) {
                this.a2 = i2;
                this.Z1 = i3;
                this.P1 = true;
                this.O1 = 0.0f;
                for (int i5 = 0; i5 < size; i5++) {
                    this.M1[i5] = 0.0f;
                }
                while (i3 <= i2) {
                    for (int i6 = 0; i6 < size; i6++) {
                        float[] fArr = this.M1;
                        fArr[i6] = fArr[i6] + ((float) ((rn1) ((u8b) this.l0).d.get(i6)).a[i3]);
                        this.O1 += (float) ((rn1) ((u8b) this.l0).d.get(i6)).a[i3];
                        if (this.P1 && ((st8) arrayList.get(i6)).n && ((rn1) ((u8b) this.l0).d.get(i6)).a[i3] > 0) {
                            this.P1 = false;
                        }
                    }
                    i3++;
                }
                if (!z) {
                    while (i < size) {
                        st8 st8Var = (st8) arrayList.get(i);
                        ValueAnimator valueAnimator = st8Var.s;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        float f5 = this.O1;
                        if (f5 == 0.0f) {
                            f3 = 0.0f;
                        } else {
                            f3 = this.M1[i] / f5;
                        }
                        ValueAnimator e = ji0.e(st8Var.r, f3, new gm(this, st8Var, (byte) 22));
                        st8Var.s = e;
                        e.start();
                        i++;
                    }
                    return;
                }
                while (i < size) {
                    if (this.O1 == 0.0f) {
                        ((st8) arrayList.get(i)).r = 0.0f;
                    } else {
                        ((st8) arrayList.get(i)).r = this.M1[i] / this.O1;
                    }
                    i++;
                }
            }
        }
    }

    @Override
    public final void a(float f, float f2, boolean z) {
        if (this.l0 == null) {
            return;
        }
        if (z) {
            N(f, f2, false);
            return;
        }
        H();
        invalidate();
    }

    @Override
    public final sf6 g() {
        ?? sf6Var = new sf6(getContext(), null);
        LinearLayout linearLayout = new LinearLayout(sf6Var.getContext());
        linearLayout.setPadding(cn.M(4.0f), cn.M(2.0f), cn.M(4.0f), cn.M(2.0f));
        TextView textView = new TextView(sf6Var.getContext());
        sf6Var.Q = textView;
        linearLayout.addView(textView);
        textView.getLayoutParams().width = cn.M(96.0f);
        TextView textView2 = new TextView(sf6Var.getContext());
        sf6Var.R = textView2;
        linearLayout.addView(textView2);
        sf6Var.addView(linearLayout);
        textView2.setTypeface(Typeface.create("sans-serif-medium", 0));
        sf6Var.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
        sf6Var.f.setVisibility(8);
        sf6Var.J = false;
        this.W1 = sf6Var;
        return sf6Var;
    }

    @Override
    public final sh6 h(rn1 rn1Var) {
        return new w8b(rn1Var);
    }

    @Override
    public final void k(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rt8.k(android.graphics.Canvas):void");
    }

    @Override
    public final void n(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        rt8 rt8Var = this;
        sn1 sn1Var = rt8Var.l0;
        if (sn1Var != null) {
            int length = ((u8b) sn1Var).b.length;
            ArrayList arrayList = rt8Var.d;
            int size = arrayList.size();
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((sh6) arrayList.get(i3)).j = 0;
            }
            float length2 = (1.0f / ((u8b) rt8Var.l0).b.length) * rt8Var.G0;
            int i4 = 0;
            while (i4 < length) {
                float z = pl4.z(rt8Var.G0, length2, ((u8b) rt8Var.l0).b[i4], length2 / 2.0f);
                int i5 = 1;
                int i6 = i2;
                int i7 = i6;
                boolean z2 = true;
                float f4 = 0.0f;
                while (i6 < size) {
                    sh6 sh6Var = (sh6) arrayList.get(i6);
                    boolean z3 = sh6Var.n;
                    if (!z3 && sh6Var.o == 0.0f) {
                        i = i4;
                    } else {
                        i = i4;
                        float f5 = ((float) sh6Var.a.a[i]) * sh6Var.o;
                        f4 += f5;
                        if (f5 > 0.0f) {
                            i7++;
                            if (z3) {
                                z2 = false;
                            }
                        }
                    }
                    i6++;
                    i4 = i;
                }
                int i8 = i4;
                float f6 = 0.0f;
                int i9 = 0;
                while (i9 < size) {
                    sh6 sh6Var2 = (sh6) arrayList.get(i9);
                    if (sh6Var2.n || sh6Var2.o != 0.0f) {
                        long[] jArr = sh6Var2.a.a;
                        if (i7 == i5) {
                            if (jArr[i8] != 0) {
                                f3 = sh6Var2.o;
                                int i10 = rt8Var.F0;
                                float f7 = f3 * i10;
                                float[] fArr = sh6Var2.k;
                                int i11 = sh6Var2.j;
                                int i12 = i11 + 1;
                                sh6Var2.j = i12;
                                fArr[i11] = z;
                                int i13 = i11 + 2;
                                sh6Var2.j = i13;
                                fArr[i12] = (i10 - f7) - f6;
                                int i14 = i11 + 3;
                                sh6Var2.j = i14;
                                fArr[i13] = z;
                                sh6Var2.j = i11 + 4;
                                fArr[i14] = i10 - f6;
                                f6 += f7;
                            }
                            f3 = 0.0f;
                            int i102 = rt8Var.F0;
                            float f72 = f3 * i102;
                            float[] fArr2 = sh6Var2.k;
                            int i112 = sh6Var2.j;
                            int i122 = i112 + 1;
                            sh6Var2.j = i122;
                            fArr2[i112] = z;
                            int i132 = i112 + 2;
                            sh6Var2.j = i132;
                            fArr2[i122] = (i102 - f72) - f6;
                            int i142 = i112 + 3;
                            sh6Var2.j = i142;
                            fArr2[i132] = z;
                            sh6Var2.j = i112 + 4;
                            fArr2[i142] = i102 - f6;
                            f6 += f72;
                        } else {
                            if (f4 != 0.0f) {
                                if (z2) {
                                    f2 = sh6Var2.o;
                                    f = (((float) jArr[i8]) / f4) * f2;
                                } else {
                                    f = ((float) jArr[i8]) / f4;
                                    f2 = sh6Var2.o;
                                }
                                f3 = f * f2;
                                int i1022 = rt8Var.F0;
                                float f722 = f3 * i1022;
                                float[] fArr22 = sh6Var2.k;
                                int i1122 = sh6Var2.j;
                                int i1222 = i1122 + 1;
                                sh6Var2.j = i1222;
                                fArr22[i1122] = z;
                                int i1322 = i1122 + 2;
                                sh6Var2.j = i1322;
                                fArr22[i1222] = (i1022 - f722) - f6;
                                int i1422 = i1122 + 3;
                                sh6Var2.j = i1422;
                                fArr22[i1322] = z;
                                sh6Var2.j = i1122 + 4;
                                fArr22[i1422] = i1022 - f6;
                                f6 += f722;
                            }
                            f3 = 0.0f;
                            int i10222 = rt8Var.F0;
                            float f7222 = f3 * i10222;
                            float[] fArr222 = sh6Var2.k;
                            int i11222 = sh6Var2.j;
                            int i12222 = i11222 + 1;
                            sh6Var2.j = i12222;
                            fArr222[i11222] = z;
                            int i13222 = i11222 + 2;
                            sh6Var2.j = i13222;
                            fArr222[i12222] = (i10222 - f7222) - f6;
                            int i14222 = i11222 + 3;
                            sh6Var2.j = i14222;
                            fArr222[i13222] = z;
                            sh6Var2.j = i11222 + 4;
                            fArr222[i14222] = i10222 - f6;
                            f6 += f7222;
                        }
                    }
                    i9++;
                    i5 = 1;
                    rt8Var = this;
                }
                i4 = i8 + 1;
                rt8Var = this;
                i2 = 0;
            }
            for (int i15 = 0; i15 < size; i15++) {
                sh6 sh6Var3 = (sh6) arrayList.get(i15);
                Paint paint = sh6Var3.c;
                Paint paint2 = sh6Var3.c;
                paint.setStrokeWidth(length2);
                paint2.setAlpha(255);
                paint2.setAntiAlias(false);
                canvas.drawLines(sh6Var3.k, 0, sh6Var3.j, paint2);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.l0 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (i == this.Q1) {
                    if (((st8) arrayList.get(i)).q < 1.0f) {
                        ((st8) arrayList.get(i)).q += 0.1f;
                        if (((st8) arrayList.get(i)).q > 1.0f) {
                            ((st8) arrayList.get(i)).q = 1.0f;
                        }
                        invalidate();
                    }
                } else if (((st8) arrayList.get(i)).q > 0.0f) {
                    ((st8) arrayList.get(i)).q -= 0.1f;
                    if (((st8) arrayList.get(i)).q < 0.0f) {
                        ((st8) arrayList.get(i)).q = 0.0f;
                    }
                    invalidate();
                }
                i++;
            }
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float width;
        super.onMeasure(i, i2);
        if (getMeasuredWidth() != this.Y1) {
            this.Y1 = getMeasuredWidth();
            RectF rectF = this.L0;
            if (rectF.width() > rectF.height()) {
                width = rectF.height();
            } else {
                width = rectF.width();
            }
            int i3 = (int) (width * 0.45f);
            this.T1 = i3 / 13;
            this.U1 = i3 / 7;
        }
    }

    @Override
    public final void q(vmc vmcVar) {
        k(null);
        float f = 0.0f;
        int i = 0;
        while (true) {
            float[] fArr = this.N1;
            if (i < fArr.length) {
                f += fArr[i];
                vmcVar.k[i] = (360.0f * f) - 180.0f;
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void y() {
        this.Q1 = -1;
        this.W1.setVisibility(8);
        invalidate();
    }

    @Override
    public final void i(Canvas canvas) {
    }

    @Override
    public final void j(Canvas canvas) {
    }

    @Override
    public final void o(Canvas canvas) {
    }

    @Override
    public final void l(Canvas canvas, vn1 vn1Var) {
    }

    @Override
    public final void p(Canvas canvas, vn1 vn1Var) {
    }
}
