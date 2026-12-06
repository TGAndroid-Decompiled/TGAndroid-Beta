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
public final class gd1 extends View {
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
    public fd1 R;
    public String S;
    public String T;
    public mkc U;
    public mkc V;
    public final fd1[] a;
    public final Paint b;
    public final TextPaint c;
    public fd1 d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public float y;

    public gd1(Context context) {
        super(context);
        this.a = new fd1[]{new fd1(this, -1), new fd1(this, 1)};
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

    public final void a(android.graphics.Canvas r14, int r15, java.lang.String r16, defpackage.fd1 r17, float r18, float r19, float r20, float r21, float r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd1.a(android.graphics.Canvas, int, java.lang.String, fd1, float, float, float, float, float):void");
    }

    public final void b() {
        fd1[] fd1VarArr;
        float j;
        if (this.R == null) {
            return;
        }
        this.R = null;
        for (fd1 fd1Var : this.a) {
            fd1Var.i = null;
            zm zmVar = fd1Var.e;
            hsb hsbVar = fd1Var.h;
            if (hsbVar == null) {
                j = 0.0f;
            } else {
                j = hsbVar.j() + ul.M(31.0f) + ul.M(31.0f);
            }
            zmVar.e(true, j);
        }
        mkc mkcVar = this.V;
        if (mkcVar != null) {
            mkcVar.a(Float.valueOf(1.0f));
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
        fd1[] fd1VarArr = this.a;
        fd1 fd1Var = fd1VarArr[0];
        String str = null;
        if (charSequence == null) {
            charSequence3 = null;
        } else {
            charSequence3 = charSequence.toString();
        }
        fd1Var.b(charSequence3);
        fd1 fd1Var2 = fd1VarArr[1];
        if (charSequence2 != null) {
            str = charSequence2.toString();
        }
        fd1Var2.b(str);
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
        fd1[] fd1VarArr;
        fd1 fd1Var;
        float f5;
        float M;
        float f6;
        float c2;
        Canvas canvas2 = canvas;
        boolean z6 = true;
        if (this.R != null) {
            z = true;
        } else {
            z = false;
        }
        float f7 = 1.0f;
        if (z) {
            float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - this.Q)) / 320.0f;
            if (elapsedRealtime >= 1.0f) {
                b();
                f = 1.0f;
                z2 = false;
            } else {
                float interpolation = n63.h.getInterpolation(elapsedRealtime);
                mkc mkcVar = this.V;
                if (mkcVar != null) {
                    mkcVar.a(Float.valueOf(interpolation));
                }
                invalidate();
                z2 = z;
                f = interpolation;
            }
        } else {
            z2 = z;
            f = 1.0f;
        }
        fd1[] fd1VarArr2 = this.a;
        int length = fd1VarArr2.length;
        int i = 0;
        while (i < length) {
            fd1 fd1Var2 = fd1VarArr2[i];
            zm zmVar = fd1Var2.d;
            zm zmVar2 = fd1Var2.e;
            Drawable drawable = fd1Var2.b;
            RectF rectF = fd1Var2.f;
            float f8 = f7;
            if (fd1Var2.h != null) {
                z3 = z6;
            } else {
                z3 = false;
            }
            float d = zmVar.d(z3);
            hsb hsbVar = fd1Var2.h;
            if (hsbVar == null) {
                j = 0.0f;
            } else {
                j = hsbVar.j() + ul.M(31.0f) + ul.M(31.0f);
            }
            if (z2) {
                if (fd1Var2.k) {
                    f6 = fd1Var2.j;
                } else {
                    f6 = j;
                }
                if (fd1Var2.h == null) {
                    j = fd1Var2.j;
                }
                e = ul.T1(f6, j, f);
                zmVar2.e(z6, e);
                if (fd1Var2 == this.R) {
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
                e = zmVar2.e(z4, j);
                f3 = 0.0f;
                f4 = 1.0f;
            }
            if (d > f2 && e > f2) {
                float a = fd1Var2.a();
                float f9 = e / 2.0f;
                float f10 = f3;
                float i2 = Utilities.i(this.e, (getWidth() - ul.M(8.0f)) - f9, ul.M(8.0f) + f9);
                float M2 = ul.M(30.0f) / 2.0f;
                z5 = z2;
                float f11 = i2 + f9;
                fd1VarArr = fd1VarArr2;
                rectF.set(i2 - f9, a - M2, f11, a + M2);
                float T1 = ul.T1(0.8f, 1.0f, d) * fd1Var2.c.a(0.04f);
                canvas2.save();
                canvas2.scale(T1, T1, i2, a);
                int r1 = svb.r1(d, -1946157056);
                Paint paint = this.b;
                paint.setColor(r1);
                canvas2.drawRoundRect(rectF, M2, M2, paint);
                int M3 = ul.M(14.0f);
                drawable.setAlpha((int) (217.0f * d));
                int i3 = 0;
                while (i3 < 2) {
                    if (i3 == 0) {
                        M = rectF.left + ul.M(10.0f);
                    } else {
                        M = (rectF.right - ul.M(10.0f)) - M3;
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
                canvas2.clipRect(rectF.left + ul.M(24.0f), rectF.top, rectF.right - ul.M(24.0f), rectF.bottom);
                hsb hsbVar2 = fd1Var2.i;
                if (hsbVar2 != null) {
                    if (f10 > 0.0f) {
                        fd1Var = fd1Var2;
                        f5 = 0.0f;
                        hsbVar2.c(i2 - (hsbVar2.j() / 2.0f), a, d * 0.85f * f10, -1, canvas);
                    } else {
                        fd1Var = fd1Var2;
                        f5 = 0.0f;
                    }
                } else {
                    fd1Var = fd1Var2;
                    f5 = 0.0f;
                }
                hsb hsbVar3 = fd1Var.h;
                if (hsbVar3 != null && f4 > f5) {
                    hsbVar3.c(i2 - (hsbVar3.j() / 2.0f), a, d * 0.85f * f4, -1, canvas);
                }
                canvas.restore();
                canvas.restore();
            } else {
                z5 = z2;
                fd1VarArr = fd1VarArr2;
                rectF.setEmpty();
            }
            i++;
            canvas2 = canvas;
            z2 = z5;
            fd1VarArr2 = fd1VarArr;
            z6 = true;
            f7 = 1.0f;
        }
        fd1[] fd1VarArr3 = fd1VarArr2;
        if (z2) {
            fd1 fd1Var3 = this.R;
            if (fd1Var3 == fd1VarArr3[0]) {
                c = 1;
            } else {
                c = 0;
            }
            fd1 fd1Var4 = fd1VarArr3[c];
            a(canvas, 0, this.S, fd1Var3, 1.0f - f, this.w, this.x, this.y, c(f, 0.0f, 0.25f));
            a(canvas, 1, this.T, fd1Var4, f, this.K, this.L, this.M, 1.0f - c(f, 0.75f, 1.0f));
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        fd1[] fd1VarArr;
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            for (fd1 fd1Var : this.a) {
                String str = fd1Var.g;
                fd1Var.g = null;
                fd1Var.h = null;
                fd1Var.b(str);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mkc mkcVar;
        fd1[] fd1VarArr;
        if (motionEvent.getAction() == 0) {
            this.d = null;
            for (fd1 fd1Var : this.a) {
                if (fd1Var.h != null && fd1Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.d = fd1Var;
                    fd1Var.c.c(true);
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
                fd1 fd1Var2 = this.d;
                this.d = null;
                fd1Var2.c.c(false);
                if (motionEvent.getAction() == 1 && (mkcVar = this.U) != null) {
                    mkcVar.a(Integer.valueOf(fd1Var2.a));
                }
            }
            return true;
        }
        return false;
    }

    public void setOnClick(mkc mkcVar) {
        this.U = mkcVar;
    }

    public void setOnSwitchProgress(mkc mkcVar) {
        this.V = mkcVar;
    }
}
