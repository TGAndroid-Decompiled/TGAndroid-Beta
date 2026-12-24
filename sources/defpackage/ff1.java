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
public final class ff1 extends View {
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
    public ef1 U;
    public String V;
    public String W;
    public final ef1[] a;
    public kyc a0;
    public final Paint b;
    public kyc b0;
    public final TextPaint c;
    public ef1 d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public float y;

    public ff1(Context context) {
        super(context);
        this.a = new ef1[]{new ef1(this, -1), new ef1(this, 1)};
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

    public final void a(android.graphics.Canvas r14, int r15, java.lang.String r16, defpackage.ef1 r17, float r18, float r19, float r20, float r21, float r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff1.a(android.graphics.Canvas, int, java.lang.String, ef1, float, float, float, float, float):void");
    }

    public final void b() {
        ef1[] ef1VarArr;
        float j;
        if (this.U == null) {
            return;
        }
        this.U = null;
        for (ef1 ef1Var : this.a) {
            ef1Var.i = null;
            io ioVar = ef1Var.e;
            z4c z4cVar = ef1Var.h;
            if (z4cVar == null) {
                j = 0.0f;
            } else {
                j = z4cVar.j() + cn.M(31.0f) + cn.M(31.0f);
            }
            ioVar.f(true, j);
        }
        kyc kycVar = this.b0;
        if (kycVar != null) {
            kycVar.a(Float.valueOf(1.0f));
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
        ef1[] ef1VarArr = this.a;
        ef1 ef1Var = ef1VarArr[0];
        String str = null;
        if (charSequence == null) {
            charSequence3 = null;
        } else {
            charSequence3 = charSequence.toString();
        }
        ef1Var.b(charSequence3);
        ef1 ef1Var2 = ef1VarArr[1];
        if (charSequence2 != null) {
            str = charSequence2.toString();
        }
        ef1Var2.b(str);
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
        float f3;
        float f4;
        float f5;
        boolean z5;
        ef1[] ef1VarArr;
        ef1 ef1Var;
        float f6;
        float M;
        float f7;
        float c2;
        Canvas canvas2 = canvas;
        boolean z6 = true;
        if (this.U != null) {
            z = true;
        } else {
            z = false;
        }
        float f8 = 1.0f;
        if (z) {
            float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - this.T)) / 320.0f;
            if (elapsedRealtime >= 1.0f) {
                b();
                f = 1.0f;
                z2 = false;
            } else {
                float interpolation = m93.h.getInterpolation(elapsedRealtime);
                kyc kycVar = this.b0;
                if (kycVar != null) {
                    kycVar.a(Float.valueOf(interpolation));
                }
                invalidate();
                z2 = z;
                f = interpolation;
            }
        } else {
            z2 = z;
            f = 1.0f;
        }
        ef1[] ef1VarArr2 = this.a;
        int length = ef1VarArr2.length;
        int i = 0;
        while (i < length) {
            ef1 ef1Var2 = ef1VarArr2[i];
            io ioVar = ef1Var2.d;
            io ioVar2 = ef1Var2.e;
            Drawable drawable = ef1Var2.b;
            RectF rectF = ef1Var2.f;
            float f9 = f8;
            if (ef1Var2.h != null) {
                z3 = z6;
            } else {
                z3 = false;
            }
            float e = ioVar.e(z3);
            z4c z4cVar = ef1Var2.h;
            if (z4cVar == null) {
                j = 0.0f;
            } else {
                j = z4cVar.j() + cn.M(31.0f) + cn.M(31.0f);
            }
            if (z2) {
                if (ef1Var2.k) {
                    f7 = ef1Var2.j;
                } else {
                    f7 = j;
                }
                if (ef1Var2.h == null) {
                    j = ef1Var2.j;
                }
                f3 = cn.V1(f7, j, f);
                ioVar2.f(z6, f3);
                if (ef1Var2 == this.U) {
                    f2 = 0.0f;
                    c2 = f9 - c(f, 0.0f, 0.25f);
                    f5 = c(f, 0.5f, f9);
                } else {
                    f2 = 0.0f;
                    c2 = f9 - c(f, 0.0f, 0.4f);
                    f5 = c(f, 0.75f, f9);
                }
                f4 = c2;
            } else {
                f2 = 0.0f;
                if (e <= 0.0f) {
                    z4 = z6;
                } else {
                    z4 = false;
                }
                f3 = ioVar2.f(z4, j);
                f4 = 0.0f;
                f5 = 1.0f;
            }
            if (e > f2 && f3 > f2) {
                float a = ef1Var2.a();
                float f10 = f3 / 2.0f;
                float f11 = f4;
                float i2 = Utilities.i(this.e, (getWidth() - cn.M(8.0f)) - f10, cn.M(8.0f) + f10);
                float M2 = cn.M(30.0f) / 2.0f;
                z5 = z2;
                float f12 = i2 + f10;
                ef1VarArr = ef1VarArr2;
                rectF.set(i2 - f10, a - M2, f12, a + M2);
                float V1 = cn.V1(0.8f, 1.0f, e) * ef1Var2.c.a(0.04f);
                canvas2.save();
                canvas2.scale(V1, V1, i2, a);
                int q1 = l8c.q1(e, -1946157056);
                Paint paint = this.b;
                paint.setColor(q1);
                canvas2.drawRoundRect(rectF, M2, M2, paint);
                int M3 = cn.M(14.0f);
                drawable.setAlpha((int) (217.0f * e));
                int i3 = 0;
                while (i3 < 2) {
                    if (i3 == 0) {
                        M = rectF.left + cn.M(10.0f);
                    } else {
                        M = (rectF.right - cn.M(10.0f)) - M3;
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
                canvas2.clipRect(rectF.left + cn.M(24.0f), rectF.top, rectF.right - cn.M(24.0f), rectF.bottom);
                z4c z4cVar2 = ef1Var2.i;
                if (z4cVar2 != null) {
                    if (f11 > 0.0f) {
                        ef1Var = ef1Var2;
                        f6 = 0.0f;
                        z4cVar2.c(i2 - (z4cVar2.j() / 2.0f), a, e * 0.85f * f11, -1, canvas);
                    } else {
                        ef1Var = ef1Var2;
                        f6 = 0.0f;
                    }
                } else {
                    ef1Var = ef1Var2;
                    f6 = 0.0f;
                }
                z4c z4cVar3 = ef1Var.h;
                if (z4cVar3 != null && f5 > f6) {
                    z4cVar3.c(i2 - (z4cVar3.j() / 2.0f), a, e * 0.85f * f5, -1, canvas);
                }
                canvas.restore();
                canvas.restore();
            } else {
                z5 = z2;
                ef1VarArr = ef1VarArr2;
                rectF.setEmpty();
            }
            i++;
            canvas2 = canvas;
            z2 = z5;
            ef1VarArr2 = ef1VarArr;
            z6 = true;
            f8 = 1.0f;
        }
        ef1[] ef1VarArr3 = ef1VarArr2;
        if (z2) {
            ef1 ef1Var3 = this.U;
            if (ef1Var3 == ef1VarArr3[0]) {
                c = 1;
            } else {
                c = 0;
            }
            ef1 ef1Var4 = ef1VarArr3[c];
            a(canvas, 0, this.V, ef1Var3, 1.0f - f, this.w, this.x, this.y, c(f, 0.0f, 0.25f));
            a(canvas, 1, this.W, ef1Var4, f, this.N, this.O, this.P, 1.0f - c(f, 0.75f, 1.0f));
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        ef1[] ef1VarArr;
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            for (ef1 ef1Var : this.a) {
                String str = ef1Var.g;
                ef1Var.g = null;
                ef1Var.h = null;
                ef1Var.b(str);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kyc kycVar;
        ef1[] ef1VarArr;
        if (motionEvent.getAction() == 0) {
            this.d = null;
            for (ef1 ef1Var : this.a) {
                if (ef1Var.h != null && ef1Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.d = ef1Var;
                    ef1Var.c.c(true);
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
                ef1 ef1Var2 = this.d;
                this.d = null;
                ef1Var2.c.c(false);
                if (motionEvent.getAction() == 1 && (kycVar = this.a0) != null) {
                    kycVar.a(Integer.valueOf(ef1Var2.a));
                }
            }
            return true;
        }
        return false;
    }

    public void setOnClick(kyc kycVar) {
        this.a0 = kycVar;
    }

    public void setOnSwitchProgress(kyc kycVar) {
        this.b0 = kycVar;
    }
}
