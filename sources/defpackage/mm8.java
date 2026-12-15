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
public final class mm8 extends a0b {
    public float[] J1;
    public float[] K1;
    public float L1;
    public boolean M1;
    public int N1;
    public RectF O1;
    public TextPaint P1;
    public float Q1;
    public float R1;
    public String[] S1;
    public om8 T1;
    public float U1;
    public int V1;
    public int W1;
    public int X1;

    @Override
    public final void A(boolean z, boolean z2, boolean z3) {
        super.A(z, z2, z3);
        am1 am1Var = this.i0;
        if (am1Var != null && ((zza) am1Var).b != null) {
            gm1 gm1Var = this.h0;
            N(gm1Var.k, gm1Var.l, z2);
        }
    }

    @Override
    public final void C(int i, int i2) {
        ArrayList arrayList;
        double d;
        double d2;
        RectF rectF = this.O1;
        if (this.i0 != null && !this.M1) {
            RectF rectF2 = this.I0;
            float degrees = (float) (Math.toDegrees(Math.atan2((rectF2.centerY() + bm.M(16.0f)) - i2, rectF2.centerX() - i)) - 90.0d);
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
                    if (((nm8) arrayList.get(i4)).n || ((nm8) arrayList.get(i4)).o != 0.0f) {
                        if (f2 > f3) {
                            float f4 = this.K1[i4] + f3;
                            if (f2 < f4) {
                                f = f4;
                                break;
                            }
                        }
                        f3 += this.K1[i4];
                    }
                    i4++;
                } else {
                    i4 = -1;
                    f3 = 0.0f;
                    break;
                }
            }
            if (this.N1 != i4 && i4 >= 0) {
                this.N1 = i4;
                invalidate();
                this.T1.setVisibility(0);
                eb6 eb6Var = (eb6) arrayList.get(i4);
                om8 om8Var = this.T1;
                String str = eb6Var.a.d;
                int i5 = eb6Var.m;
                om8Var.N.setText(str);
                TextView textView = om8Var.O;
                textView.setText(Integer.toString((int) this.J1[this.N1]));
                textView.setTextColor(i5);
                this.T1.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
                double width = rectF.width() / 2.0f;
                int min = (int) Math.min(rectF.centerX() + (Math.cos(Math.toRadians((f * 360.0f) - 90.0f)) * width), rectF.centerX() + (Math.cos(Math.toRadians((f3 * 360.0f) - 90.0f)) * width));
                if (min >= 0) {
                    i3 = min;
                }
                if (this.T1.getMeasuredWidth() + i3 > getMeasuredWidth() - bm.M(16.0f)) {
                    i3 -= (this.T1.getMeasuredWidth() + i3) - (getMeasuredWidth() - bm.M(16.0f));
                }
                int min2 = ((int) Math.min(rectF.centerY(), (int) Math.min((Math.sin(Math.toRadians(d2)) * width) + rectF.centerY(), (Math.sin(Math.toRadians(d)) * width) + rectF.centerY()))) - bm.M(50.0f);
                this.T1.setTranslationX(i3);
                this.T1.setTranslationY(min2);
                bm.Z3(this);
            }
            x((this.H0 * this.h0.k) - xg0.l1);
        }
    }

    @Override
    public final boolean D(am1 am1Var) {
        zza zzaVar = (zza) am1Var;
        boolean D = super.D(zzaVar);
        if (zzaVar != null) {
            this.J1 = new float[zzaVar.d.size()];
            this.K1 = new float[zzaVar.d.size()];
            A(false, true, false);
        }
        return D;
    }

    @Override
    public final void J(am1 am1Var, long j) {
        float length;
        int length2 = am1Var.a.length;
        long j2 = j - (j % 86400000);
        int i = 0;
        for (int i2 = 0; i2 < length2; i2++) {
            if (j2 >= am1Var.a[i2]) {
                i = i2;
            }
        }
        if (am1Var.b.length < 2) {
            length = 0.5f;
        } else {
            length = 1.0f / am1Var.a.length;
        }
        gm1 gm1Var = this.h0;
        if (i == 0) {
            gm1Var.k = 0.0f;
            gm1Var.l = length;
        } else if (i >= am1Var.a.length - 1) {
            gm1Var.k = 1.0f - length;
            gm1Var.l = 1.0f;
        } else {
            float f = i * length;
            gm1Var.k = f;
            float f2 = f + length;
            gm1Var.l = f2;
            if (f2 > 1.0f) {
                gm1Var.l = 1.0f;
            }
            A(true, true, false);
        }
    }

    @Override
    public final b0b L(zl1 zl1Var) {
        return new b0b(zl1Var);
    }

    public final void N(float f, float f2, boolean z) {
        float f3;
        if (this.J1 != null) {
            int length = ((zza) this.i0).b.length;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            for (int i4 = 0; i4 < length; i4++) {
                float f4 = ((zza) this.i0).b[i4];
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
            if (z || this.X1 != i2 || this.W1 != i3) {
                this.X1 = i2;
                this.W1 = i3;
                this.M1 = true;
                this.L1 = 0.0f;
                for (int i5 = 0; i5 < size; i5++) {
                    this.J1[i5] = 0.0f;
                }
                while (i3 <= i2) {
                    for (int i6 = 0; i6 < size; i6++) {
                        float[] fArr = this.J1;
                        fArr[i6] = fArr[i6] + ((float) ((zl1) ((zza) this.i0).d.get(i6)).a[i3]);
                        this.L1 += (float) ((zl1) ((zza) this.i0).d.get(i6)).a[i3];
                        if (this.M1 && ((nm8) arrayList.get(i6)).n && ((zl1) ((zza) this.i0).d.get(i6)).a[i3] > 0) {
                            this.M1 = false;
                        }
                    }
                    i3++;
                }
                if (!z) {
                    while (i < size) {
                        nm8 nm8Var = (nm8) arrayList.get(i);
                        ValueAnimator valueAnimator = nm8Var.s;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        float f5 = this.L1;
                        if (f5 == 0.0f) {
                            f3 = 0.0f;
                        } else {
                            f3 = this.J1[i] / f5;
                        }
                        ValueAnimator e = xg0.e(nm8Var.r, f3, new fl(this, nm8Var, (byte) 22));
                        nm8Var.s = e;
                        e.start();
                        i++;
                    }
                    return;
                }
                while (i < size) {
                    if (this.L1 == 0.0f) {
                        ((nm8) arrayList.get(i)).r = 0.0f;
                    } else {
                        ((nm8) arrayList.get(i)).r = this.J1[i] / this.L1;
                    }
                    i++;
                }
            }
        }
    }

    @Override
    public final void a(float f, float f2, boolean z) {
        if (this.i0 == null) {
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
    public final f96 g() {
        ?? f96Var = new f96(getContext(), null);
        LinearLayout linearLayout = new LinearLayout(f96Var.getContext());
        linearLayout.setPadding(bm.M(4.0f), bm.M(2.0f), bm.M(4.0f), bm.M(2.0f));
        TextView textView = new TextView(f96Var.getContext());
        f96Var.N = textView;
        linearLayout.addView(textView);
        textView.getLayoutParams().width = bm.M(96.0f);
        TextView textView2 = new TextView(f96Var.getContext());
        f96Var.O = textView2;
        linearLayout.addView(textView2);
        f96Var.addView(linearLayout);
        textView2.setTypeface(Typeface.create("sans-serif-medium", 0));
        f96Var.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        f96Var.f.setVisibility(8);
        f96Var.G = false;
        this.T1 = f96Var;
        return f96Var;
    }

    @Override
    public final eb6 h(zl1 zl1Var) {
        return new b0b(zl1Var);
    }

    @Override
    public final void k(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm8.k(android.graphics.Canvas):void");
    }

    @Override
    public final void n(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        mm8 mm8Var = this;
        am1 am1Var = mm8Var.i0;
        if (am1Var != null) {
            int length = ((zza) am1Var).b.length;
            ArrayList arrayList = mm8Var.d;
            int size = arrayList.size();
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((eb6) arrayList.get(i3)).j = 0;
            }
            float length2 = (1.0f / ((zza) mm8Var.i0).b.length) * mm8Var.D0;
            int i4 = 0;
            while (i4 < length) {
                float z = io4.z(mm8Var.D0, length2, ((zza) mm8Var.i0).b[i4], length2 / 2.0f);
                int i5 = 1;
                int i6 = i2;
                int i7 = i6;
                boolean z2 = true;
                float f4 = 0.0f;
                while (i6 < size) {
                    eb6 eb6Var = (eb6) arrayList.get(i6);
                    boolean z3 = eb6Var.n;
                    if (!z3 && eb6Var.o == 0.0f) {
                        i = i4;
                    } else {
                        i = i4;
                        float f5 = ((float) eb6Var.a.a[i]) * eb6Var.o;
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
                    eb6 eb6Var2 = (eb6) arrayList.get(i9);
                    if (eb6Var2.n || eb6Var2.o != 0.0f) {
                        long[] jArr = eb6Var2.a.a;
                        if (i7 == i5) {
                            if (jArr[i8] != 0) {
                                f3 = eb6Var2.o;
                                int i10 = mm8Var.C0;
                                float f7 = f3 * i10;
                                float[] fArr = eb6Var2.k;
                                int i11 = eb6Var2.j;
                                int i12 = i11 + 1;
                                eb6Var2.j = i12;
                                fArr[i11] = z;
                                int i13 = i11 + 2;
                                eb6Var2.j = i13;
                                fArr[i12] = (i10 - f7) - f6;
                                int i14 = i11 + 3;
                                eb6Var2.j = i14;
                                fArr[i13] = z;
                                eb6Var2.j = i11 + 4;
                                fArr[i14] = i10 - f6;
                                f6 += f7;
                            }
                            f3 = 0.0f;
                            int i102 = mm8Var.C0;
                            float f72 = f3 * i102;
                            float[] fArr2 = eb6Var2.k;
                            int i112 = eb6Var2.j;
                            int i122 = i112 + 1;
                            eb6Var2.j = i122;
                            fArr2[i112] = z;
                            int i132 = i112 + 2;
                            eb6Var2.j = i132;
                            fArr2[i122] = (i102 - f72) - f6;
                            int i142 = i112 + 3;
                            eb6Var2.j = i142;
                            fArr2[i132] = z;
                            eb6Var2.j = i112 + 4;
                            fArr2[i142] = i102 - f6;
                            f6 += f72;
                        } else {
                            if (f4 != 0.0f) {
                                if (z2) {
                                    f2 = eb6Var2.o;
                                    f = (((float) jArr[i8]) / f4) * f2;
                                } else {
                                    f = ((float) jArr[i8]) / f4;
                                    f2 = eb6Var2.o;
                                }
                                f3 = f * f2;
                                int i1022 = mm8Var.C0;
                                float f722 = f3 * i1022;
                                float[] fArr22 = eb6Var2.k;
                                int i1122 = eb6Var2.j;
                                int i1222 = i1122 + 1;
                                eb6Var2.j = i1222;
                                fArr22[i1122] = z;
                                int i1322 = i1122 + 2;
                                eb6Var2.j = i1322;
                                fArr22[i1222] = (i1022 - f722) - f6;
                                int i1422 = i1122 + 3;
                                eb6Var2.j = i1422;
                                fArr22[i1322] = z;
                                eb6Var2.j = i1122 + 4;
                                fArr22[i1422] = i1022 - f6;
                                f6 += f722;
                            }
                            f3 = 0.0f;
                            int i10222 = mm8Var.C0;
                            float f7222 = f3 * i10222;
                            float[] fArr222 = eb6Var2.k;
                            int i11222 = eb6Var2.j;
                            int i12222 = i11222 + 1;
                            eb6Var2.j = i12222;
                            fArr222[i11222] = z;
                            int i13222 = i11222 + 2;
                            eb6Var2.j = i13222;
                            fArr222[i12222] = (i10222 - f7222) - f6;
                            int i14222 = i11222 + 3;
                            eb6Var2.j = i14222;
                            fArr222[i13222] = z;
                            eb6Var2.j = i11222 + 4;
                            fArr222[i14222] = i10222 - f6;
                            f6 += f7222;
                        }
                    }
                    i9++;
                    i5 = 1;
                    mm8Var = this;
                }
                i4 = i8 + 1;
                mm8Var = this;
                i2 = 0;
            }
            for (int i15 = 0; i15 < size; i15++) {
                eb6 eb6Var3 = (eb6) arrayList.get(i15);
                Paint paint = eb6Var3.c;
                Paint paint2 = eb6Var3.c;
                paint.setStrokeWidth(length2);
                paint2.setAlpha(255);
                paint2.setAntiAlias(false);
                canvas.drawLines(eb6Var3.k, 0, eb6Var3.j, paint2);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.i0 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (i == this.N1) {
                    if (((nm8) arrayList.get(i)).q < 1.0f) {
                        ((nm8) arrayList.get(i)).q += 0.1f;
                        if (((nm8) arrayList.get(i)).q > 1.0f) {
                            ((nm8) arrayList.get(i)).q = 1.0f;
                        }
                        invalidate();
                    }
                } else if (((nm8) arrayList.get(i)).q > 0.0f) {
                    ((nm8) arrayList.get(i)).q -= 0.1f;
                    if (((nm8) arrayList.get(i)).q < 0.0f) {
                        ((nm8) arrayList.get(i)).q = 0.0f;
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
        if (getMeasuredWidth() != this.V1) {
            this.V1 = getMeasuredWidth();
            RectF rectF = this.I0;
            if (rectF.width() > rectF.height()) {
                width = rectF.height();
            } else {
                width = rectF.width();
            }
            int i3 = (int) (width * 0.45f);
            this.Q1 = i3 / 13;
            this.R1 = i3 / 7;
        }
    }

    @Override
    public final void q(fdc fdcVar) {
        k(null);
        float f = 0.0f;
        int i = 0;
        while (true) {
            float[] fArr = this.K1;
            if (i < fArr.length) {
                f += fArr[i];
                fdcVar.k[i] = (360.0f * f) - 180.0f;
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void y() {
        this.N1 = -1;
        this.T1.setVisibility(8);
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
    public final void l(Canvas canvas, dm1 dm1Var) {
    }

    @Override
    public final void p(Canvas canvas, dm1 dm1Var) {
    }
}
