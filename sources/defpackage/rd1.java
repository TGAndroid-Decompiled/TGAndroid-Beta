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
public final class rd1 extends View {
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
    public qd1 U;
    public String V;
    public String W;
    public final qd1[] a;
    public ubf a0;
    public final Paint b;
    public ubf b0;
    public final TextPaint c;
    public qd1 d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public float y;

    public rd1(Context context) {
        super(context);
        this.a = new qd1[]{new qd1(this, -1), new qd1(this, 1)};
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

    public final void a(android.graphics.Canvas r14, int r15, java.lang.String r16, defpackage.qd1 r17, float r18, float r19, float r20, float r21, float r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd1.a(android.graphics.Canvas, int, java.lang.String, qd1, float, float, float, float, float):void");
    }

    public final void b() {
        qd1[] qd1VarArr;
        float j;
        if (this.U == null) {
            return;
        }
        this.U = null;
        for (qd1 qd1Var : this.a) {
            qd1Var.i = null;
            sn snVar = qd1Var.e;
            mie mieVar = qd1Var.h;
            if (mieVar == null) {
                j = 0.0f;
            } else {
                j = mieVar.j() + nm.M(31.0f) + nm.M(31.0f);
            }
            snVar.f(true, j);
        }
        ubf ubfVar = this.b0;
        if (ubfVar != null) {
            ubfVar.a(Float.valueOf(1.0f));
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
        qd1[] qd1VarArr = this.a;
        qd1 qd1Var = qd1VarArr[0];
        String str = null;
        if (charSequence == null) {
            charSequence3 = null;
        } else {
            charSequence3 = charSequence.toString();
        }
        qd1Var.b(charSequence3);
        qd1 qd1Var2 = qd1VarArr[1];
        if (charSequence2 != null) {
            str = charSequence2.toString();
        }
        qd1Var2.b(str);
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
        qd1[] qd1VarArr;
        qd1 qd1Var;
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
                float interpolation = i63.h.getInterpolation(elapsedRealtime);
                ubf ubfVar = this.b0;
                if (ubfVar != null) {
                    ubfVar.a(Float.valueOf(interpolation));
                }
                invalidate();
                z2 = z;
                f = interpolation;
            }
        } else {
            z2 = z;
            f = 1.0f;
        }
        qd1[] qd1VarArr2 = this.a;
        int length = qd1VarArr2.length;
        int i = 0;
        while (i < length) {
            qd1 qd1Var2 = qd1VarArr2[i];
            sn snVar = qd1Var2.d;
            sn snVar2 = qd1Var2.e;
            Drawable drawable = qd1Var2.b;
            RectF rectF = qd1Var2.f;
            float f9 = f8;
            if (qd1Var2.h != null) {
                z3 = z6;
            } else {
                z3 = false;
            }
            float e = snVar.e(z3);
            mie mieVar = qd1Var2.h;
            if (mieVar == null) {
                j = 0.0f;
            } else {
                j = mieVar.j() + nm.M(31.0f) + nm.M(31.0f);
            }
            if (z2) {
                if (qd1Var2.k) {
                    f7 = qd1Var2.j;
                } else {
                    f7 = j;
                }
                if (qd1Var2.h == null) {
                    j = qd1Var2.j;
                }
                f3 = nm.V1(f7, j, f);
                snVar2.f(z6, f3);
                if (qd1Var2 == this.U) {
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
                f3 = snVar2.f(z4, j);
                f4 = 0.0f;
                f5 = 1.0f;
            }
            if (e > f2 && f3 > f2) {
                float a = qd1Var2.a();
                float f10 = f3 / 2.0f;
                float f11 = f4;
                float i2 = Utilities.i(this.e, (getWidth() - nm.M(8.0f)) - f10, nm.M(8.0f) + f10);
                float M2 = nm.M(30.0f) / 2.0f;
                z5 = z2;
                float f12 = i2 + f10;
                qd1VarArr = qd1VarArr2;
                rectF.set(i2 - f10, a - M2, f12, a + M2);
                float V1 = nm.V1(0.8f, 1.0f, e) * qd1Var2.c.a(0.04f);
                canvas2.save();
                canvas2.scale(V1, V1, i2, a);
                int q1 = yle.q1(e, -1946157056);
                Paint paint = this.b;
                paint.setColor(q1);
                canvas2.drawRoundRect(rectF, M2, M2, paint);
                int M3 = nm.M(14.0f);
                drawable.setAlpha((int) (217.0f * e));
                int i3 = 0;
                while (i3 < 2) {
                    if (i3 == 0) {
                        M = rectF.left + nm.M(10.0f);
                    } else {
                        M = (rectF.right - nm.M(10.0f)) - M3;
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
                canvas2.clipRect(rectF.left + nm.M(24.0f), rectF.top, rectF.right - nm.M(24.0f), rectF.bottom);
                mie mieVar2 = qd1Var2.i;
                if (mieVar2 != null) {
                    if (f11 > 0.0f) {
                        qd1Var = qd1Var2;
                        f6 = 0.0f;
                        mieVar2.c(i2 - (mieVar2.j() / 2.0f), a, e * 0.85f * f11, -1, canvas);
                    } else {
                        qd1Var = qd1Var2;
                        f6 = 0.0f;
                    }
                } else {
                    qd1Var = qd1Var2;
                    f6 = 0.0f;
                }
                mie mieVar3 = qd1Var.h;
                if (mieVar3 != null && f5 > f6) {
                    mieVar3.c(i2 - (mieVar3.j() / 2.0f), a, e * 0.85f * f5, -1, canvas);
                }
                canvas.restore();
                canvas.restore();
            } else {
                z5 = z2;
                qd1VarArr = qd1VarArr2;
                rectF.setEmpty();
            }
            i++;
            canvas2 = canvas;
            z2 = z5;
            qd1VarArr2 = qd1VarArr;
            z6 = true;
            f8 = 1.0f;
        }
        qd1[] qd1VarArr3 = qd1VarArr2;
        if (z2) {
            qd1 qd1Var3 = this.U;
            if (qd1Var3 == qd1VarArr3[0]) {
                c = 1;
            } else {
                c = 0;
            }
            qd1 qd1Var4 = qd1VarArr3[c];
            a(canvas, 0, this.V, qd1Var3, 1.0f - f, this.w, this.x, this.y, c(f, 0.0f, 0.25f));
            a(canvas, 1, this.W, qd1Var4, f, this.N, this.O, this.P, 1.0f - c(f, 0.75f, 1.0f));
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        qd1[] qd1VarArr;
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            for (qd1 qd1Var : this.a) {
                String str = qd1Var.g;
                qd1Var.g = null;
                qd1Var.h = null;
                qd1Var.b(str);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ubf ubfVar;
        qd1[] qd1VarArr;
        if (motionEvent.getAction() == 0) {
            this.d = null;
            for (qd1 qd1Var : this.a) {
                if (qd1Var.h != null && qd1Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.d = qd1Var;
                    qd1Var.c.c(true);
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
                qd1 qd1Var2 = this.d;
                this.d = null;
                qd1Var2.c.c(false);
                if (motionEvent.getAction() == 1 && (ubfVar = this.a0) != null) {
                    ubfVar.a(Integer.valueOf(qd1Var2.a));
                }
            }
            return true;
        }
        return false;
    }

    public void setOnClick(ubf ubfVar) {
        this.a0 = ubfVar;
    }

    public void setOnSwitchProgress(ubf ubfVar) {
        this.b0 = ubfVar;
    }
}
