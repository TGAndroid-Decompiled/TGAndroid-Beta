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
public final class ld1 extends View {
    public Layout.Alignment E;
    public int F;
    public float G;
    public float H;
    public float I;
    public int J;
    public float K;
    public float L;
    public float M;
    public final StaticLayout[] N;
    public final String[] O;
    public final float[] P;
    public long Q;
    public kd1 R;
    public String S;
    public String T;
    public cqc U;
    public cqc V;
    public final kd1[] a;
    public final Paint b;
    public final TextPaint c;
    public kd1 d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public float y;

    public ld1(Context context) {
        super(context);
        this.a = new kd1[]{new kd1(this, -1), new kd1(this, 1)};
        this.b = new Paint(1);
        this.c = new TextPaint(1);
        this.s = 1.0f;
        this.E = Layout.Alignment.ALIGN_CENTER;
        this.F = -1;
        this.N = new StaticLayout[2];
        this.O = new String[2];
        this.P = new float[4];
    }

    public static float c(float f, float f2, float f3) {
        return Utilities.i((f - f2) / (f3 - f2), 1.0f, 0.0f);
    }

    public final void a(android.graphics.Canvas r14, int r15, java.lang.String r16, defpackage.kd1 r17, float r18, float r19, float r20, float r21, float r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld1.a(android.graphics.Canvas, int, java.lang.String, kd1, float, float, float, float, float):void");
    }

    public final void b() {
        kd1[] kd1VarArr;
        float j;
        if (this.R == null) {
            return;
        }
        this.R = null;
        for (kd1 kd1Var : this.a) {
            kd1Var.i = null;
            gn gnVar = kd1Var.e;
            dxb dxbVar = kd1Var.h;
            if (dxbVar == null) {
                j = 0.0f;
            } else {
                j = dxbVar.j() + bm.M(31.0f) + bm.M(31.0f);
            }
            gnVar.f(true, j);
        }
        cqc cqcVar = this.V;
        if (cqcVar != null) {
            cqcVar.a(Float.valueOf(1.0f));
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
        if (alignment != null && alignment != this.E) {
            this.E = alignment;
            StaticLayout[] staticLayoutArr = this.N;
            staticLayoutArr[1] = null;
            staticLayoutArr[0] = null;
        }
        this.F = i;
        TextPaint textPaint2 = this.c;
        textPaint2.set(textPaint);
        textPaint2.setTextAlign(Paint.Align.LEFT);
        if (Build.VERSION.SDK_INT >= 29) {
            this.G = textPaint.getShadowLayerRadius();
            this.H = textPaint.getShadowLayerDx();
            this.I = textPaint.getShadowLayerDy();
            this.J = textPaint.getShadowLayerColor();
        } else {
            this.G = 0.0f;
        }
        if (!z && this.R == null) {
            return;
        }
        invalidate();
    }

    public final void e(CharSequence charSequence, CharSequence charSequence2) {
        String charSequence3;
        if (this.R != null) {
            return;
        }
        kd1[] kd1VarArr = this.a;
        kd1 kd1Var = kd1VarArr[0];
        String str = null;
        if (charSequence == null) {
            charSequence3 = null;
        } else {
            charSequence3 = charSequence.toString();
        }
        kd1Var.b(charSequence3);
        kd1 kd1Var2 = kd1VarArr[1];
        if (charSequence2 != null) {
            str = charSequence2.toString();
        }
        kd1Var2.b(str);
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
        kd1[] kd1VarArr;
        kd1 kd1Var;
        float f6;
        float M;
        float f7;
        float c2;
        Canvas canvas2 = canvas;
        boolean z6 = true;
        if (this.R != null) {
            z = true;
        } else {
            z = false;
        }
        float f8 = 1.0f;
        if (z) {
            float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - this.Q)) / 320.0f;
            if (elapsedRealtime >= 1.0f) {
                b();
                f = 1.0f;
                z2 = false;
            } else {
                float interpolation = a73.h.getInterpolation(elapsedRealtime);
                cqc cqcVar = this.V;
                if (cqcVar != null) {
                    cqcVar.a(Float.valueOf(interpolation));
                }
                invalidate();
                z2 = z;
                f = interpolation;
            }
        } else {
            z2 = z;
            f = 1.0f;
        }
        kd1[] kd1VarArr2 = this.a;
        int length = kd1VarArr2.length;
        int i = 0;
        while (i < length) {
            kd1 kd1Var2 = kd1VarArr2[i];
            gn gnVar = kd1Var2.d;
            gn gnVar2 = kd1Var2.e;
            Drawable drawable = kd1Var2.b;
            RectF rectF = kd1Var2.f;
            float f9 = f8;
            if (kd1Var2.h != null) {
                z3 = z6;
            } else {
                z3 = false;
            }
            float e = gnVar.e(z3);
            dxb dxbVar = kd1Var2.h;
            if (dxbVar == null) {
                j = 0.0f;
            } else {
                j = dxbVar.j() + bm.M(31.0f) + bm.M(31.0f);
            }
            if (z2) {
                if (kd1Var2.k) {
                    f7 = kd1Var2.j;
                } else {
                    f7 = j;
                }
                if (kd1Var2.h == null) {
                    j = kd1Var2.j;
                }
                f3 = bm.V1(f7, j, f);
                gnVar2.f(z6, f3);
                if (kd1Var2 == this.R) {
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
                f3 = gnVar2.f(z4, j);
                f4 = 0.0f;
                f5 = 1.0f;
            }
            if (e > f2 && f3 > f2) {
                float a = kd1Var2.a();
                float f10 = f3 / 2.0f;
                float f11 = f4;
                float i2 = Utilities.i(this.e, (getWidth() - bm.M(8.0f)) - f10, bm.M(8.0f) + f10);
                float M2 = bm.M(30.0f) / 2.0f;
                z5 = z2;
                float f12 = i2 + f10;
                kd1VarArr = kd1VarArr2;
                rectF.set(i2 - f10, a - M2, f12, a + M2);
                float V1 = bm.V1(0.8f, 1.0f, e) * kd1Var2.c.a(0.04f);
                canvas2.save();
                canvas2.scale(V1, V1, i2, a);
                int p1 = p0c.p1(e, -1946157056);
                Paint paint = this.b;
                paint.setColor(p1);
                canvas2.drawRoundRect(rectF, M2, M2, paint);
                int M3 = bm.M(14.0f);
                drawable.setAlpha((int) (217.0f * e));
                int i3 = 0;
                while (i3 < 2) {
                    if (i3 == 0) {
                        M = rectF.left + bm.M(10.0f);
                    } else {
                        M = (rectF.right - bm.M(10.0f)) - M3;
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
                canvas2.clipRect(rectF.left + bm.M(24.0f), rectF.top, rectF.right - bm.M(24.0f), rectF.bottom);
                dxb dxbVar2 = kd1Var2.i;
                if (dxbVar2 != null) {
                    if (f11 > 0.0f) {
                        kd1Var = kd1Var2;
                        f6 = 0.0f;
                        dxbVar2.c(i2 - (dxbVar2.j() / 2.0f), a, e * 0.85f * f11, -1, canvas);
                    } else {
                        kd1Var = kd1Var2;
                        f6 = 0.0f;
                    }
                } else {
                    kd1Var = kd1Var2;
                    f6 = 0.0f;
                }
                dxb dxbVar3 = kd1Var.h;
                if (dxbVar3 != null && f5 > f6) {
                    dxbVar3.c(i2 - (dxbVar3.j() / 2.0f), a, e * 0.85f * f5, -1, canvas);
                }
                canvas.restore();
                canvas.restore();
            } else {
                z5 = z2;
                kd1VarArr = kd1VarArr2;
                rectF.setEmpty();
            }
            i++;
            canvas2 = canvas;
            z2 = z5;
            kd1VarArr2 = kd1VarArr;
            z6 = true;
            f8 = 1.0f;
        }
        kd1[] kd1VarArr3 = kd1VarArr2;
        if (z2) {
            kd1 kd1Var3 = this.R;
            if (kd1Var3 == kd1VarArr3[0]) {
                c = 1;
            } else {
                c = 0;
            }
            kd1 kd1Var4 = kd1VarArr3[c];
            a(canvas, 0, this.S, kd1Var3, 1.0f - f, this.w, this.x, this.y, c(f, 0.0f, 0.25f));
            a(canvas, 1, this.T, kd1Var4, f, this.K, this.L, this.M, 1.0f - c(f, 0.75f, 1.0f));
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        kd1[] kd1VarArr;
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            for (kd1 kd1Var : this.a) {
                String str = kd1Var.g;
                kd1Var.g = null;
                kd1Var.h = null;
                kd1Var.b(str);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cqc cqcVar;
        kd1[] kd1VarArr;
        if (motionEvent.getAction() == 0) {
            this.d = null;
            for (kd1 kd1Var : this.a) {
                if (kd1Var.h != null && kd1Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.d = kd1Var;
                    kd1Var.c.c(true);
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
                kd1 kd1Var2 = this.d;
                this.d = null;
                kd1Var2.c.c(false);
                if (motionEvent.getAction() == 1 && (cqcVar = this.U) != null) {
                    cqcVar.a(Integer.valueOf(kd1Var2.a));
                }
            }
            return true;
        }
        return false;
    }

    public void setOnClick(cqc cqcVar) {
        this.U = cqcVar;
    }

    public void setOnSwitchProgress(cqc cqcVar) {
        this.V = cqcVar;
    }
}
