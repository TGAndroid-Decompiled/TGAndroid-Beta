package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class lm5 extends xse {
    public float k0;
    public final wg2 l0;
    public final qn5 m0;
    public final TextPaint n0;
    public final StaticLayout o0;
    public final TextPaint p0;
    public final String q0;
    public final float r0;
    public final StaticLayout s0;
    public final pl5 t0;
    public final String u0;
    public final float v0;
    public final pm5 w0;

    public lm5(pm5 pm5Var, Context context, wg2 wg2Var, qn5 qn5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, pl5 pl5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.w0 = pm5Var;
        this.l0 = wg2Var;
        this.m0 = qn5Var;
        this.n0 = textPaint;
        this.o0 = staticLayout;
        this.p0 = textPaint2;
        this.q0 = str;
        this.r0 = f;
        this.s0 = staticLayout2;
        this.t0 = pl5Var;
        this.u0 = str2;
        this.v0 = f2;
    }

    @Override
    public final void a() {
        super.a();
        this.k0 = this.w0.z0;
    }

    @Override
    public final void b() {
        int i;
        xg2 xg2Var;
        invalidate();
        pm5 pm5Var = this.w0;
        boolean z = pm5Var.v0;
        wse wseVar = this.d;
        if (!z && wseVar.getAlpha() != 1.0f) {
            wseVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = pm5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (pm5Var.A0.getAlpha() > 1.0f ? 1 : (pm5Var.A0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = pm5Var.A0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new jo4(this, (byte) 10)).start();
            } else if (imageView2.getParent() != null) {
                pm5Var.a.removeView(pm5Var.A0);
            }
        }
        int i3 = wseVar.f;
        if (i3 != 0 && (i = wseVar.e) != 0 && (xg2Var = pm5Var.x) != null) {
            xg2Var.a(i, i3, this.l0);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        int i2;
        float f5;
        float f6;
        float f7;
        int i3;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        pm5 pm5Var = this.w0;
        v83 v83Var = pm5Var.x0;
        Drawable drawable = pm5Var.y0;
        lm5 lm5Var = pm5Var.a;
        ImageReceiver imageReceiver = pm5Var.o0;
        vz0 vz0Var = pm5Var.R;
        wse wseVar = this.d;
        boolean z = wseVar.c.S;
        TextPaint textPaint = this.n0;
        wg2 wg2Var = this.l0;
        qn5 qn5Var = this.m0;
        if (z && ((wseVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !pm5Var.v0)) {
            f = 255.0f;
        } else {
            float f13 = pm5Var.n0;
            if (f13 != 1.0f) {
                float f14 = f13 + 0.10666667f;
                pm5Var.n0 = f14;
                if (f14 > 1.0f) {
                    pm5Var.n0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (pm5Var.t0 != null) {
                canvas.save();
                float f15 = this.d0;
                canvas.scale(f15, f15, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (pm5Var.u0 == null) {
                    Paint paint = new Paint(1);
                    pm5Var.u0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(pm5Var.t0, (getMeasuredWidth() - pm5Var.t0.getWidth()) / 2.0f, (getMeasuredHeight() - pm5Var.t0.getHeight()) / 2.0f, pm5Var.u0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.h0(this.S, this.R, getMeasuredWidth() - (this.S * 2.0f), getMeasuredHeight() - (this.R * 2.0f));
                imageReceiver.setAlpha(pm5Var.n0);
                imageReceiver.g(canvas);
            }
            xg2 xg2Var = pm5Var.x;
            if (xg2Var == wg2Var.z) {
                if (pm5Var.b || !qn5Var.b) {
                    float M = an.M(48.0f);
                    textPaint.setAlpha(255);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (an.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + an.M(10.0f));
                    this.o0.draw(canvas);
                    canvas.restore();
                }
                if (vz0Var.getVisibility() != 4) {
                    vz0Var.setVisibility(4);
                }
            } else if (xg2Var.b && xg2Var.a.self) {
                if (vz0Var.getVisibility() != 0) {
                    vz0Var.setVisibility(0);
                    vz0Var.setScaleX(1.0f);
                    vz0Var.setScaleY(1.0f);
                }
                if (pm5Var.B0) {
                    f3 = f2;
                } else {
                    f3 = qn5Var.c;
                }
                int M2 = an.M(33.0f);
                if (!pm5Var.r && !pm5Var.b) {
                    float f16 = M2;
                    float M3 = an.M(10.0f);
                    float f17 = 1.0f - qn5Var.c;
                    f4 = 400.0f;
                    if (!pm5Var.h && !pm5Var.f) {
                        f9 = f2;
                    } else {
                        f9 = qn5Var.n;
                    }
                    i2 = (int) ((Math.max(f17, f9) * M3) + f16);
                } else {
                    f4 = 400.0f;
                    i2 = (int) sw2.i(an.M(39.0f), qn5Var.c, an.M(10.0f), M2);
                }
                int measuredWidth = (getMeasuredWidth() - i2) / 2;
                boolean z2 = pm5Var.h;
                if (!z2 && !pm5Var.f) {
                    f5 = f2;
                } else {
                    f5 = qn5Var.n;
                }
                if (pm5Var.b) {
                    f6 = f3;
                } else {
                    if (pm5Var.r) {
                        f3 = qn5Var.c;
                    } else {
                        f3 = f5;
                    }
                    if (!z2 && !pm5Var.f) {
                        f6 = qn5Var.c;
                    } else {
                        f6 = qn5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - i2) / 2) - an.M(28.0f);
                float f18 = f3;
                float M4 = an.M(17.0f);
                float M5 = an.M(74.0f);
                if (!pm5Var.b && !pm5Var.r) {
                    f7 = f2;
                } else {
                    f7 = qn5Var.c;
                }
                int M6 = (int) ((an.M(17.0f) * f6) + (measuredHeight - (((f7 * M5) + M4) * f18)));
                int i4 = M6 + i2;
                drawable.setBounds(measuredWidth, M6, measuredWidth + i2, i4);
                drawable.draw(canvas);
                float f19 = qn5Var.c;
                if (f19 <= f2 && f5 <= f2) {
                    vz0Var.setAlpha(f2);
                    i3 = i4;
                } else {
                    float max = Math.max(f19, f5) * f18;
                    TextPaint textPaint2 = this.p0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!pm5Var.r && !pm5Var.b) {
                        vz0Var.setAlpha(0.0f);
                    } else {
                        vz0Var.setAlpha((1.0f - f5) * max);
                    }
                    i3 = i4;
                    canvas.drawText(this.q0, (i2 / 2.0f) + (measuredWidth - (this.r0 / 2.0f)), an.M(32.0f) + i4, textPaint2);
                }
                vz0Var.setTranslationY(((an.M(72.0f) + i3) + pm5Var.s0) - this.R);
                vz0Var.setTranslationX(((getMeasuredWidth() - vz0Var.getMeasuredWidth()) / 2.0f) - this.S);
                if (qn5Var.c < 1.0f && f5 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(f8, f5)) * 255.0d));
                    canvas.save();
                    canvas.translate((i2 / 2.0f) + (measuredWidth - (an.M(f4) / 2.0f)), an.M(10.0f) + i3);
                    this.s0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (vz0Var.getVisibility() != 4) {
                    vz0Var.setVisibility(4);
                }
                dh1 dh1Var = this.t0.i4;
                Paint paint2 = dh1Var.c;
                Matrix matrix = dh1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = dh1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f20 = (((float) j2) / 500.0f) + dh1Var.g;
                        dh1Var.g = f20;
                        if (f20 > 4.0f) {
                            dh1Var.g = 0.0f;
                            k19 k19Var = dh1Var.p;
                            if (k19Var != null) {
                                k19Var.run();
                            }
                        }
                        dh1Var.h = currentTimeMillis;
                    }
                } else {
                    dh1Var.h = currentTimeMillis;
                }
                float f21 = dh1Var.g;
                if (f21 <= 1.0f) {
                    int i5 = dh1Var.f;
                    matrix.setTranslate((((i5 + (i << 1)) * f21) - dh1Var.e) - pm5Var.getX(), 0.0f);
                    dh1Var.b.setLocalMatrix(matrix);
                    dh1Var.d.setLocalMatrix(matrix);
                    RectF rectF = an.P;
                    rectF.set(lm5Var.S, lm5Var.R, lm5Var.getMeasuredWidth() - lm5Var.S, lm5Var.getMeasuredHeight() - lm5Var.R);
                    canvas.drawRect(rectF, dh1Var.a);
                    if (dh1Var.k) {
                        if (dh1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f22 = lm5Var.b;
                        canvas.drawRoundRect(rectF, f22, f22, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = pm5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            pm5Var.A0.setScaleX(lm5Var.d.getScaleX());
            pm5Var.A0.setScaleY(lm5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.R) - an.M(80.0f);
        if (pm5Var.x != wg2Var.z) {
            canvas.save();
            if ((pm5Var.b || pm5Var.r) && !pl5.t5 && !pl5.u5) {
                measuredHeight2 = de9.d(1.0f, qn5Var.d0, an.M(90.0f) * qn5Var.c, measuredHeight2);
            }
            f10 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(pm5Var.H);
            canvas.restore();
        } else {
            f10 = 0.0f;
        }
        boolean z3 = pm5Var.v0;
        float f23 = pm5Var.w0;
        if (!z3) {
            if (f23 != f10) {
                if (f23 != f10) {
                    float f24 = f23 - 0.064f;
                    pm5Var.w0 = f24;
                    if (f24 < f10) {
                        pm5Var.w0 = f10;
                    } else {
                        invalidate();
                    }
                }
                f11 = 1.0f;
            } else {
                return;
            }
        } else {
            f11 = 1.0f;
            if (f23 != 1.0f) {
                float f25 = f23 + 0.064f;
                pm5Var.w0 = f25;
                if (f25 > 1.0f) {
                    pm5Var.w0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f26 = pm5Var.w0;
        if (this.f0 != null) {
            float f27 = this.k0;
            float f28 = this.h0;
            f12 = (pm5Var.z0 * f28) + ((f11 - f28) * f27);
        } else {
            f12 = pm5Var.z0;
        }
        float f29 = f26 * f12;
        if (f29 > 0.0f) {
            float M7 = an.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - M7) / 2.0f;
            if (pm5Var.x == wg2Var.z) {
                measuredHeight3 -= M7 / 2.5f;
            }
            RectF rectF2 = an.P;
            float f30 = measuredHeight3 + M7;
            rectF2.set((int) measuredWidth2, (int) measuredHeight3, (int) (measuredWidth2 + M7), (int) f30);
            if (f29 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f29 * f), 31);
            } else {
                canvas.save();
            }
            v83Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            v83Var.draw(canvas);
            canvas.restore();
            float f31 = f29 * qn5Var.c;
            if (f31 > 0.0f && pm5Var.x != wg2Var.z) {
                textPaint.setAlpha((int) (f31 * f));
                canvas.drawText(this.u0, (M7 / 2.0f) + (measuredWidth2 - (this.v0 / 2.0f)), f30 + an.M(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pm5 pm5Var = this.w0;
        if (pm5Var.m0 && view == pm5Var.a.d) {
            canvas.save();
            float f = pm5Var.h0;
            canvas.scale(f, f, pm5Var.i0, pm5Var.j0);
            canvas.translate(pm5Var.k0, pm5Var.l0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        pm5 pm5Var = this.w0;
        lm5 lm5Var = pm5Var.a;
        ImageView imageView = pm5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            pm5Var.A0.getLayoutParams().width = lm5Var.d.getMeasuredWidth();
            pm5Var.A0.getLayoutParams().height = lm5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        pm5 pm5Var = this.w0;
        pm5Var.T = true;
        pm5Var.invalidate();
        pm5Var.T = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        xg2 xg2Var;
        pm5 pm5Var = this.w0;
        lm5 lm5Var = pm5Var.a;
        boolean z2 = pm5Var.w;
        wse wseVar = this.d;
        if (z2 && pm5Var.U && wseVar.f != 0 && wseVar.e != 0) {
            if (pm5Var.h) {
                lm5Var.e0 = (byte) 1;
            } else if (pm5Var.b) {
                lm5Var.e0 = (byte) 1;
            } else if (this.m0.b) {
                lm5Var.e0 = (byte) 0;
            } else if (pm5Var.x.b) {
                lm5Var.e0 = (byte) 1;
            } else {
                lm5Var.e0 = (byte) 2;
            }
            pm5Var.U = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = wseVar.f;
        if (i6 != 0 && (i5 = wseVar.e) != 0 && (xg2Var = pm5Var.x) != null) {
            xg2Var.a(i5, i6, this.l0);
        }
    }

    @Override
    public final void requestLayout() {
        this.w0.requestLayout();
        super.requestLayout();
    }
}
