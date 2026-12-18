package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class fe1 extends View {
    public Layout.Alignment H;
    public int I;
    public float J;
    public float K;
    public float L;
    public int M;
    public float N;
    public float O;
    public float P;
    public final StaticLayout[] Q;
    public final String[] R;
    public final float[] S;
    public long T;
    public ee1 U;
    public String V;
    public String W;
    public final ee1[] a;
    public yvc a0;
    public final Paint b;
    public yvc b0;
    public final TextPaint c;
    public ee1 d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public float y;

    public fe1(Context context) {
        super(context);
        this.a = new ee1[]{new ee1(this, -1), new ee1(this, 1)};
        this.b = new Paint(1);
        this.c = new TextPaint(1);
        this.s = 1.0f;
        this.H = Layout.Alignment.ALIGN_CENTER;
        this.I = -1;
        this.Q = new StaticLayout[2];
        this.R = new String[2];
        this.S = new float[4];
    }

    public static float c(float f, float f2, float f3) {
        return Utilities.i((f - f2) / (f3 - f2), 1.0f, 0.0f);
    }

    public final void a(android.graphics.Canvas r14, int r15, java.lang.String r16, defpackage.ee1 r17, float r18, float r19, float r20, float r21, float r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe1.a(android.graphics.Canvas, int, java.lang.String, ee1, float, float, float, float, float):void");
    }

    public final void b() {
        ee1[] ee1VarArr;
        float j;
        if (this.U == null) {
            return;
        }
        this.U = null;
        for (ee1 ee1Var : this.a) {
            ee1Var.i = null;
            hn hnVar = ee1Var.e;
            y2c y2cVar = ee1Var.h;
            if (y2cVar == null) {
                j = 0.0f;
            } else {
                j = y2cVar.j() + cm.M(31.0f) + cm.M(31.0f);
            }
            hnVar.e(true, j);
        }
        yvc yvcVar = this.b0;
        if (yvcVar != null) {
            yvcVar.a(Float.valueOf(1.0f));
        }
        invalidate();
    }

    public final void d(float f, float f2, float f3, float f4, float f5, float f6, TextPaint textPaint, int i, float f7, float f8, float f9, Layout.Alignment alignment) {
        boolean z;
        if (this.e == f && this.f == f2 && this.h == f3 && this.n == f4) {
            z = false;
        } else {
            z = true;
        }
        this.e = f;
        this.f = f2;
        this.h = f3;
        this.n = f4;
        this.r = f5;
        this.s = f6;
        this.w = f7;
        this.x = f8;
        this.y = f9;
        if (alignment != null && alignment != this.H) {
            this.H = alignment;
            StaticLayout[] staticLayoutArr = this.Q;
            staticLayoutArr[1] = null;
            staticLayoutArr[0] = null;
        }
        this.I = i;
        TextPaint textPaint2 = this.c;
        textPaint2.set(textPaint);
        textPaint2.setTextAlign(Paint.Align.LEFT);
        if (Build.VERSION.SDK_INT >= 29) {
            this.J = textPaint.getShadowLayerRadius();
            this.K = textPaint.getShadowLayerDx();
            this.L = textPaint.getShadowLayerDy();
            this.M = textPaint.getShadowLayerColor();
        } else {
            this.J = 0.0f;
        }
        if (!z && this.U == null) {
            return;
        }
        invalidate();
    }

    public final void e(CharSequence charSequence, CharSequence charSequence2) {
        String charSequence3;
        if (this.U != null) {
            return;
        }
        ee1[] ee1VarArr = this.a;
        ee1 ee1Var = ee1VarArr[0];
        String str = null;
        if (charSequence == null) {
            charSequence3 = null;
        } else {
            charSequence3 = charSequence.toString();
        }
        ee1Var.b(charSequence3);
        ee1 ee1Var2 = ee1VarArr[1];
        if (charSequence2 != null) {
            str = charSequence2.toString();
        }
        ee1Var2.b(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        float f;
        char c;
        boolean z3;
        float j;
        float f2;
        boolean z4;
        float e;
        float f3;
        float f4;
        boolean z5;
        ee1[] ee1VarArr;
        ee1 ee1Var;
        float f5;
        float M;
        float f6;
        float c2;
        Canvas canvas2 = canvas;
        boolean z6 = true;
        if (this.U != null) {
            z = true;
        } else {
            z = false;
        }
        float f7 = 1.0f;
        if (z) {
            float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - this.T)) / 320.0f;
            if (elapsedRealtime >= 1.0f) {
                b();
                f = 1.0f;
                z2 = false;
            } else {
                float interpolation = i83.h.getInterpolation(elapsedRealtime);
                yvc yvcVar = this.b0;
                if (yvcVar != null) {
                    yvcVar.a(Float.valueOf(interpolation));
                }
                invalidate();
                z2 = z;
                f = interpolation;
            }
        } else {
            z2 = z;
            f = 1.0f;
        }
        ee1[] ee1VarArr2 = this.a;
        int length = ee1VarArr2.length;
        int i = 0;
        while (i < length) {
            ee1 ee1Var2 = ee1VarArr2[i];
            hn hnVar = ee1Var2.d;
            hn hnVar2 = ee1Var2.e;
            Drawable drawable = ee1Var2.b;
            RectF rectF = ee1Var2.f;
            float f8 = f7;
            if (ee1Var2.h != null) {
                z3 = z6;
            } else {
                z3 = false;
            }
            float d = hnVar.d(z3);
            y2c y2cVar = ee1Var2.h;
            if (y2cVar == null) {
                j = 0.0f;
            } else {
                j = y2cVar.j() + cm.M(31.0f) + cm.M(31.0f);
            }
            if (z2) {
                if (ee1Var2.k) {
                    f6 = ee1Var2.j;
                } else {
                    f6 = j;
                }
                if (ee1Var2.h == null) {
                    j = ee1Var2.j;
                }
                e = cm.U1(f6, j, f);
                hnVar2.e(z6, e);
                if (ee1Var2 == this.U) {
                    f2 = 0.0f;
                    c2 = f8 - c(f, 0.0f, 0.25f);
                    f4 = c(f, 0.5f, f8);
                } else {
                    f2 = 0.0f;
                    c2 = f8 - c(f, 0.0f, 0.4f);
                    f4 = c(f, 0.75f, f8);
                }
                f3 = c2;
            } else {
                f2 = 0.0f;
                if (d <= 0.0f) {
                    z4 = z6;
                } else {
                    z4 = false;
                }
                e = hnVar2.e(z4, j);
                f3 = 0.0f;
                f4 = 1.0f;
            }
            if (d > f2 && e > f2) {
                float a = ee1Var2.a();
                float f9 = e / 2.0f;
                float f10 = f3;
                float i2 = Utilities.i(this.e, (getWidth() - cm.M(8.0f)) - f9, cm.M(8.0f) + f9);
                float M2 = cm.M(30.0f) / 2.0f;
                z5 = z2;
                float f11 = i2 + f9;
                ee1VarArr = ee1VarArr2;
                rectF.set(i2 - f9, a - M2, f11, a + M2);
                float U1 = cm.U1(0.8f, 1.0f, d) * ee1Var2.c.a(0.04f);
                canvas2.save();
                canvas2.scale(U1, U1, i2, a);
                int p1 = j6c.p1(d, -1946157056);
                Paint paint = this.b;
                paint.setColor(p1);
                canvas2.drawRoundRect(rectF, M2, M2, paint);
                int M3 = cm.M(14.0f);
                drawable.setAlpha((int) (217.0f * d));
                int i3 = 0;
                while (i3 < 2) {
                    if (i3 == 0) {
                        M = rectF.left + cm.M(10.0f);
                    } else {
                        M = (rectF.right - cm.M(10.0f)) - M3;
                    }
                    int i4 = (int) M;
                    int i5 = (int) (a - (M3 / 2.0f));
                    int i6 = M3;
                    drawable.setBounds(i4, i5, i4 + M3, i5 + i6);
                    drawable.draw(canvas2);
                    i3++;
                    M3 = i6;
                }
                canvas2.save();
                canvas2.clipRect(rectF.left + cm.M(24.0f), rectF.top, rectF.right - cm.M(24.0f), rectF.bottom);
                y2c y2cVar2 = ee1Var2.i;
                if (y2cVar2 != null) {
                    if (f10 > 0.0f) {
                        ee1Var = ee1Var2;
                        f5 = 0.0f;
                        y2cVar2.c(i2 - (y2cVar2.j() / 2.0f), a, d * 0.85f * f10, -1, canvas);
                    } else {
                        ee1Var = ee1Var2;
                        f5 = 0.0f;
                    }
                } else {
                    ee1Var = ee1Var2;
                    f5 = 0.0f;
                }
                y2c y2cVar3 = ee1Var.h;
                if (y2cVar3 != null && f4 > f5) {
                    y2cVar3.c(i2 - (y2cVar3.j() / 2.0f), a, d * 0.85f * f4, -1, canvas);
                }
                canvas.restore();
                canvas.restore();
            } else {
                z5 = z2;
                ee1VarArr = ee1VarArr2;
                rectF.setEmpty();
            }
            i++;
            canvas2 = canvas;
            z2 = z5;
            ee1VarArr2 = ee1VarArr;
            z6 = true;
            f7 = 1.0f;
        }
        ee1[] ee1VarArr3 = ee1VarArr2;
        if (z2) {
            ee1 ee1Var3 = this.U;
            if (ee1Var3 == ee1VarArr3[0]) {
                c = 1;
            } else {
                c = 0;
            }
            ee1 ee1Var4 = ee1VarArr3[c];
            a(canvas, 0, this.V, ee1Var3, 1.0f - f, this.w, this.x, this.y, c(f, 0.0f, 0.25f));
            a(canvas, 1, this.W, ee1Var4, f, this.N, this.O, this.P, 1.0f - c(f, 0.75f, 1.0f));
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        ee1[] ee1VarArr;
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            for (ee1 ee1Var : this.a) {
                String str = ee1Var.g;
                ee1Var.g = null;
                ee1Var.h = null;
                ee1Var.b(str);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yvc yvcVar;
        ee1[] ee1VarArr;
        if (motionEvent.getAction() == 0) {
            this.d = null;
            for (ee1 ee1Var : this.a) {
                if (ee1Var.h != null && ee1Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.d = ee1Var;
                    ee1Var.c.c(true);
                    return true;
                }
            }
        } else if (this.d != null) {
            if (motionEvent.getAction() == 2) {
                if (!this.d.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.d.c.c(false);
                    this.d = null;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                ee1 ee1Var2 = this.d;
                this.d = null;
                ee1Var2.c.c(false);
                if (motionEvent.getAction() == 1 && (yvcVar = this.a0) != null) {
                    yvcVar.a(Integer.valueOf(ee1Var2.a));
                }
            }
            return true;
        }
        return false;
    }

    public void setOnClick(yvc yvcVar) {
        this.a0 = yvcVar;
    }

    public void setOnSwitchProgress(yvc yvcVar) {
        this.b0 = yvcVar;
    }
}
