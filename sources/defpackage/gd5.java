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
public final class gd5 extends prc {
    public float h0;
    public final yd2 i0;
    public final me5 j0;
    public final TextPaint k0;
    public final StaticLayout l0;
    public final TextPaint m0;
    public final String n0;
    public final float o0;
    public final StaticLayout p0;
    public final jc5 q0;
    public final String r0;
    public final float s0;
    public final kd5 t0;

    public gd5(kd5 kd5Var, Context context, yd2 yd2Var, me5 me5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, jc5 jc5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = kd5Var;
        this.i0 = yd2Var;
        this.j0 = me5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = jc5Var;
        this.r0 = str2;
        this.s0 = f2;
    }

    @Override
    public final void a() {
        super.a();
        this.h0 = this.t0.w0;
    }

    @Override
    public final void b() {
        int i;
        zd2 zd2Var;
        invalidate();
        kd5 kd5Var = this.t0;
        boolean z = kd5Var.s0;
        orc orcVar = this.d;
        if (!z && orcVar.getAlpha() != 1.0f) {
            orcVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = kd5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (kd5Var.x0.getAlpha() > 1.0f ? 1 : (kd5Var.x0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = kd5Var.x0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new fd5(this, (byte) 0)).start();
            } else if (imageView2.getParent() != null) {
                kd5Var.a.removeView(kd5Var.x0);
            }
        }
        int i3 = orcVar.f;
        if (i3 != 0 && (i = orcVar.e) != 0 && (zd2Var = kd5Var.x) != null) {
            zd2Var.a(i, i3, this.i0);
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
        kd5 kd5Var = this.t0;
        i53 i53Var = kd5Var.u0;
        Drawable drawable = kd5Var.v0;
        gd5 gd5Var = kd5Var.a;
        ImageReceiver imageReceiver = kd5Var.l0;
        qx0 qx0Var = kd5Var.O;
        orc orcVar = this.d;
        boolean z = orcVar.c.P;
        TextPaint textPaint = this.k0;
        yd2 yd2Var = this.i0;
        me5 me5Var = this.j0;
        if (z && ((orcVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !kd5Var.s0)) {
            f = 255.0f;
        } else {
            float f13 = kd5Var.k0;
            if (f13 != 1.0f) {
                float f14 = f13 + 0.10666667f;
                kd5Var.k0 = f14;
                if (f14 > 1.0f) {
                    kd5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (kd5Var.q0 != null) {
                canvas.save();
                float f15 = this.a0;
                canvas.scale(f15, f15, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (kd5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    kd5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(kd5Var.q0, (getMeasuredWidth() - kd5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - kd5Var.q0.getHeight()) / 2.0f, kd5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(kd5Var.k0);
                imageReceiver.h(canvas, null);
            }
            zd2 zd2Var = kd5Var.x;
            if (zd2Var == yd2Var.z) {
                if (kd5Var.b || !me5Var.b) {
                    float M = gl.M(48.0f);
                    textPaint.setAlpha(255);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (gl.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + gl.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (qx0Var.getVisibility() != 4) {
                    qx0Var.setVisibility(4);
                }
            } else if (zd2Var.b && zd2Var.a.self) {
                if (qx0Var.getVisibility() != 0) {
                    qx0Var.setVisibility(0);
                    qx0Var.setScaleX(1.0f);
                    qx0Var.setScaleY(1.0f);
                }
                if (kd5Var.y0) {
                    f3 = f2;
                } else {
                    f3 = me5Var.c;
                }
                int M2 = gl.M(33.0f);
                if (!kd5Var.r && !kd5Var.b) {
                    float f16 = M2;
                    float M3 = gl.M(10.0f);
                    float f17 = 1.0f - me5Var.c;
                    f4 = 400.0f;
                    if (!kd5Var.h && !kd5Var.f) {
                        f9 = f2;
                    } else {
                        f9 = me5Var.n;
                    }
                    i2 = (int) ((Math.max(f17, f9) * M3) + f16);
                } else {
                    f4 = 400.0f;
                    i2 = (int) et2.i(gl.M(39.0f), me5Var.c, gl.M(10.0f), M2);
                }
                int measuredWidth = (getMeasuredWidth() - i2) / 2;
                boolean z2 = kd5Var.h;
                if (!z2 && !kd5Var.f) {
                    f5 = f2;
                } else {
                    f5 = me5Var.n;
                }
                if (kd5Var.b) {
                    f6 = f3;
                } else {
                    if (kd5Var.r) {
                        f3 = me5Var.c;
                    } else {
                        f3 = f5;
                    }
                    if (!z2 && !kd5Var.f) {
                        f6 = me5Var.c;
                    } else {
                        f6 = me5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - i2) / 2) - gl.M(28.0f);
                float f18 = f3;
                float M4 = gl.M(17.0f);
                float M5 = gl.M(74.0f);
                if (!kd5Var.b && !kd5Var.r) {
                    f7 = f2;
                } else {
                    f7 = me5Var.c;
                }
                int M6 = (int) ((gl.M(17.0f) * f6) + (measuredHeight - (((f7 * M5) + M4) * f18)));
                int i4 = M6 + i2;
                drawable.setBounds(measuredWidth, M6, measuredWidth + i2, i4);
                drawable.draw(canvas);
                float f19 = me5Var.c;
                if (f19 <= f2 && f5 <= f2) {
                    qx0Var.setAlpha(f2);
                    i3 = i4;
                } else {
                    float max = Math.max(f19, f5) * f18;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!kd5Var.r && !kd5Var.b) {
                        qx0Var.setAlpha(0.0f);
                    } else {
                        qx0Var.setAlpha((1.0f - f5) * max);
                    }
                    i3 = i4;
                    canvas.drawText(this.n0, (i2 / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), gl.M(32.0f) + i4, textPaint2);
                }
                qx0Var.setTranslationY(((gl.M(72.0f) + i3) + kd5Var.p0) - this.O);
                qx0Var.setTranslationX(((getMeasuredWidth() - qx0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (me5Var.c < 1.0f && f5 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(f8, f5)) * 255.0d));
                    canvas.save();
                    canvas.translate((i2 / 2.0f) + (measuredWidth - (gl.M(f4) / 2.0f)), gl.M(10.0f) + i3);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (qx0Var.getVisibility() != 4) {
                    qx0Var.setVisibility(4);
                }
                te1 te1Var = this.q0.f4;
                Paint paint2 = te1Var.c;
                Matrix matrix = te1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = te1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f20 = (((float) j2) / 500.0f) + te1Var.g;
                        te1Var.g = f20;
                        if (f20 > 4.0f) {
                            te1Var.g = 0.0f;
                            bj8 bj8Var = te1Var.p;
                            if (bj8Var != null) {
                                bj8Var.run();
                            }
                        }
                        te1Var.h = currentTimeMillis;
                    }
                } else {
                    te1Var.h = currentTimeMillis;
                }
                float f21 = te1Var.g;
                if (f21 <= 1.0f) {
                    int i5 = te1Var.f;
                    matrix.setTranslate((((i5 + (i << 1)) * f21) - te1Var.e) - kd5Var.getX(), 0.0f);
                    te1Var.b.setLocalMatrix(matrix);
                    te1Var.d.setLocalMatrix(matrix);
                    RectF rectF = gl.P;
                    rectF.set(gd5Var.P, gd5Var.O, gd5Var.getMeasuredWidth() - gd5Var.P, gd5Var.getMeasuredHeight() - gd5Var.O);
                    canvas.drawRect(rectF, te1Var.a);
                    if (te1Var.k) {
                        if (te1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f22 = gd5Var.b;
                        canvas.drawRoundRect(rectF, f22, f22, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = kd5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            kd5Var.x0.setScaleX(gd5Var.d.getScaleX());
            kd5Var.x0.setScaleY(gd5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.O) - gl.M(80.0f);
        if (kd5Var.x != yd2Var.z) {
            canvas.save();
            if ((kd5Var.b || kd5Var.r) && !jc5.q5 && !jc5.r5) {
                measuredHeight2 = rw6.B(1.0f, me5Var.a0, gl.M(90.0f) * me5Var.c, measuredHeight2);
            }
            f10 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(kd5Var.E);
            canvas.restore();
        } else {
            f10 = 0.0f;
        }
        boolean z3 = kd5Var.s0;
        float f23 = kd5Var.t0;
        if (!z3) {
            if (f23 != f10) {
                if (f23 != f10) {
                    float f24 = f23 - 0.064f;
                    kd5Var.t0 = f24;
                    if (f24 < f10) {
                        kd5Var.t0 = f10;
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
                kd5Var.t0 = f25;
                if (f25 > 1.0f) {
                    kd5Var.t0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f26 = kd5Var.t0;
        if (this.c0 != null) {
            float f27 = this.h0;
            float f28 = this.e0;
            f12 = (kd5Var.w0 * f28) + ((f11 - f28) * f27);
        } else {
            f12 = kd5Var.w0;
        }
        float f29 = f26 * f12;
        if (f29 > 0.0f) {
            float M7 = gl.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - M7) / 2.0f;
            if (kd5Var.x == yd2Var.z) {
                measuredHeight3 -= M7 / 2.5f;
            }
            RectF rectF2 = gl.P;
            float f30 = measuredHeight3 + M7;
            rectF2.set((int) measuredWidth2, (int) measuredHeight3, (int) (measuredWidth2 + M7), (int) f30);
            if (f29 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f29 * f), 31);
            } else {
                canvas.save();
            }
            i53Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            i53Var.draw(canvas);
            canvas.restore();
            float f31 = f29 * me5Var.c;
            if (f31 > 0.0f && kd5Var.x != yd2Var.z) {
                textPaint.setAlpha((int) (f31 * f));
                canvas.drawText(this.r0, (M7 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f30 + gl.M(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        kd5 kd5Var = this.t0;
        if (kd5Var.j0 && view == kd5Var.a.d) {
            canvas.save();
            float f = kd5Var.e0;
            canvas.scale(f, f, kd5Var.f0, kd5Var.g0);
            canvas.translate(kd5Var.h0, kd5Var.i0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        kd5 kd5Var = this.t0;
        gd5 gd5Var = kd5Var.a;
        ImageView imageView = kd5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            kd5Var.x0.getLayoutParams().width = gd5Var.d.getMeasuredWidth();
            kd5Var.x0.getLayoutParams().height = gd5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        kd5 kd5Var = this.t0;
        kd5Var.Q = true;
        kd5Var.invalidate();
        kd5Var.Q = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        zd2 zd2Var;
        kd5 kd5Var = this.t0;
        gd5 gd5Var = kd5Var.a;
        boolean z2 = kd5Var.w;
        orc orcVar = this.d;
        if (z2 && kd5Var.R && orcVar.f != 0 && orcVar.e != 0) {
            if (kd5Var.h) {
                gd5Var.b0 = (byte) 1;
            } else if (kd5Var.b) {
                gd5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                gd5Var.b0 = (byte) 0;
            } else if (kd5Var.x.b) {
                gd5Var.b0 = (byte) 1;
            } else {
                gd5Var.b0 = (byte) 2;
            }
            kd5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = orcVar.f;
        if (i6 != 0 && (i5 = orcVar.e) != 0 && (zd2Var = kd5Var.x) != null) {
            zd2Var.a(i5, i6, this.i0);
        }
    }

    @Override
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
