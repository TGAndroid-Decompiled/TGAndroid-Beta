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
public final class jh5 extends enf {
    public float k0;
    public final oe2 l0;
    public final hi5 m0;
    public final TextPaint n0;
    public final StaticLayout o0;
    public final TextPaint p0;
    public final String q0;
    public final float r0;
    public final StaticLayout s0;
    public final og5 t0;
    public final String u0;
    public final float v0;
    public final nh5 w0;

    public jh5(nh5 nh5Var, Context context, oe2 oe2Var, hi5 hi5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, og5 og5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.w0 = nh5Var;
        this.l0 = oe2Var;
        this.m0 = hi5Var;
        this.n0 = textPaint;
        this.o0 = staticLayout;
        this.p0 = textPaint2;
        this.q0 = str;
        this.r0 = f;
        this.s0 = staticLayout2;
        this.t0 = og5Var;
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
        pe2 pe2Var;
        invalidate();
        nh5 nh5Var = this.w0;
        boolean z = nh5Var.v0;
        dnf dnfVar = this.d;
        if (!z && dnfVar.getAlpha() != 1.0f) {
            dnfVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = nh5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (nh5Var.A0.getAlpha() > 1.0f ? 1 : (nh5Var.A0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = nh5Var.A0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new ui4(this, (byte) 11)).start();
            } else if (imageView2.getParent() != null) {
                nh5Var.a.removeView(nh5Var.A0);
            }
        }
        int i3 = dnfVar.f;
        if (i3 != 0 && (i = dnfVar.e) != 0 && (pe2Var = nh5Var.x) != null) {
            pe2Var.a(i, i3, this.l0);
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
        nh5 nh5Var = this.w0;
        a63 a63Var = nh5Var.x0;
        Drawable drawable = nh5Var.y0;
        jh5 jh5Var = nh5Var.a;
        ImageReceiver imageReceiver = nh5Var.o0;
        vy0 vy0Var = nh5Var.R;
        dnf dnfVar = this.d;
        boolean z = dnfVar.c.S;
        TextPaint textPaint = this.n0;
        oe2 oe2Var = this.l0;
        hi5 hi5Var = this.m0;
        if (z && ((dnfVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !nh5Var.v0)) {
            f = 255.0f;
        } else {
            float f13 = nh5Var.n0;
            if (f13 != 1.0f) {
                float f14 = f13 + 0.10666667f;
                nh5Var.n0 = f14;
                if (f14 > 1.0f) {
                    nh5Var.n0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (nh5Var.t0 != null) {
                canvas.save();
                float f15 = this.d0;
                canvas.scale(f15, f15, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (nh5Var.u0 == null) {
                    Paint paint = new Paint(1);
                    nh5Var.u0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(nh5Var.t0, (getMeasuredWidth() - nh5Var.t0.getWidth()) / 2.0f, (getMeasuredHeight() - nh5Var.t0.getHeight()) / 2.0f, nh5Var.u0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.g0(this.S, this.R, getMeasuredWidth() - (this.S * 2.0f), getMeasuredHeight() - (this.R * 2.0f));
                imageReceiver.setAlpha(nh5Var.n0);
                imageReceiver.g(canvas);
            }
            pe2 pe2Var = nh5Var.x;
            if (pe2Var == oe2Var.z) {
                if (nh5Var.b || !hi5Var.b) {
                    float M = nm.M(48.0f);
                    textPaint.setAlpha(255);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (nm.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + nm.M(10.0f));
                    this.o0.draw(canvas);
                    canvas.restore();
                }
                if (vy0Var.getVisibility() != 4) {
                    vy0Var.setVisibility(4);
                }
            } else if (pe2Var.b && pe2Var.a.self) {
                if (vy0Var.getVisibility() != 0) {
                    vy0Var.setVisibility(0);
                    vy0Var.setScaleX(1.0f);
                    vy0Var.setScaleY(1.0f);
                }
                if (nh5Var.B0) {
                    f3 = f2;
                } else {
                    f3 = hi5Var.c;
                }
                int M2 = nm.M(33.0f);
                if (!nh5Var.r && !nh5Var.b) {
                    float f16 = M2;
                    float M3 = nm.M(10.0f);
                    float f17 = 1.0f - hi5Var.c;
                    f4 = 400.0f;
                    if (!nh5Var.h && !nh5Var.f) {
                        f9 = f2;
                    } else {
                        f9 = hi5Var.n;
                    }
                    i2 = (int) ((Math.max(f17, f9) * M3) + f16);
                } else {
                    f4 = 400.0f;
                    i2 = (int) eu2.i(nm.M(39.0f), hi5Var.c, nm.M(10.0f), M2);
                }
                int measuredWidth = (getMeasuredWidth() - i2) / 2;
                boolean z2 = nh5Var.h;
                if (!z2 && !nh5Var.f) {
                    f5 = f2;
                } else {
                    f5 = hi5Var.n;
                }
                if (nh5Var.b) {
                    f6 = f3;
                } else {
                    if (nh5Var.r) {
                        f3 = hi5Var.c;
                    } else {
                        f3 = f5;
                    }
                    if (!z2 && !nh5Var.f) {
                        f6 = hi5Var.c;
                    } else {
                        f6 = hi5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - i2) / 2) - nm.M(28.0f);
                float f18 = f3;
                float M4 = nm.M(17.0f);
                float M5 = nm.M(74.0f);
                if (!nh5Var.b && !nh5Var.r) {
                    f7 = f2;
                } else {
                    f7 = hi5Var.c;
                }
                int M6 = (int) ((nm.M(17.0f) * f6) + (measuredHeight - (((f7 * M5) + M4) * f18)));
                int i4 = M6 + i2;
                drawable.setBounds(measuredWidth, M6, measuredWidth + i2, i4);
                drawable.draw(canvas);
                float f19 = hi5Var.c;
                if (f19 <= f2 && f5 <= f2) {
                    vy0Var.setAlpha(f2);
                    i3 = i4;
                } else {
                    float max = Math.max(f19, f5) * f18;
                    TextPaint textPaint2 = this.p0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!nh5Var.r && !nh5Var.b) {
                        vy0Var.setAlpha(0.0f);
                    } else {
                        vy0Var.setAlpha((1.0f - f5) * max);
                    }
                    i3 = i4;
                    canvas.drawText(this.q0, (i2 / 2.0f) + (measuredWidth - (this.r0 / 2.0f)), nm.M(32.0f) + i4, textPaint2);
                }
                vy0Var.setTranslationY(((nm.M(72.0f) + i3) + nh5Var.s0) - this.R);
                vy0Var.setTranslationX(((getMeasuredWidth() - vy0Var.getMeasuredWidth()) / 2.0f) - this.S);
                if (hi5Var.c < 1.0f && f5 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(f8, f5)) * 255.0d));
                    canvas.save();
                    canvas.translate((i2 / 2.0f) + (measuredWidth - (nm.M(f4) / 2.0f)), nm.M(10.0f) + i3);
                    this.s0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (vy0Var.getVisibility() != 4) {
                    vy0Var.setVisibility(4);
                }
                vf1 vf1Var = this.t0.i4;
                Paint paint2 = vf1Var.c;
                Matrix matrix = vf1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = vf1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f20 = (((float) j2) / 500.0f) + vf1Var.g;
                        vf1Var.g = f20;
                        if (f20 > 4.0f) {
                            vf1Var.g = 0.0f;
                            ru8 ru8Var = vf1Var.p;
                            if (ru8Var != null) {
                                ru8Var.run();
                            }
                        }
                        vf1Var.h = currentTimeMillis;
                    }
                } else {
                    vf1Var.h = currentTimeMillis;
                }
                float f21 = vf1Var.g;
                if (f21 <= 1.0f) {
                    int i5 = vf1Var.f;
                    matrix.setTranslate((((i5 + (i << 1)) * f21) - vf1Var.e) - nh5Var.getX(), 0.0f);
                    vf1Var.b.setLocalMatrix(matrix);
                    vf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = nm.P;
                    rectF.set(jh5Var.S, jh5Var.R, jh5Var.getMeasuredWidth() - jh5Var.S, jh5Var.getMeasuredHeight() - jh5Var.R);
                    canvas.drawRect(rectF, vf1Var.a);
                    if (vf1Var.k) {
                        if (vf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f22 = jh5Var.b;
                        canvas.drawRoundRect(rectF, f22, f22, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = nh5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            nh5Var.A0.setScaleX(jh5Var.d.getScaleX());
            nh5Var.A0.setScaleY(jh5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.R) - nm.M(80.0f);
        if (nh5Var.x != oe2Var.z) {
            canvas.save();
            if ((nh5Var.b || nh5Var.r) && !og5.t5 && !og5.u5) {
                measuredHeight2 = y69.d(1.0f, hi5Var.d0, nm.M(90.0f) * hi5Var.c, measuredHeight2);
            }
            f10 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(nh5Var.H);
            canvas.restore();
        } else {
            f10 = 0.0f;
        }
        boolean z3 = nh5Var.v0;
        float f23 = nh5Var.w0;
        if (!z3) {
            if (f23 != f10) {
                if (f23 != f10) {
                    float f24 = f23 - 0.064f;
                    nh5Var.w0 = f24;
                    if (f24 < f10) {
                        nh5Var.w0 = f10;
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
                nh5Var.w0 = f25;
                if (f25 > 1.0f) {
                    nh5Var.w0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f26 = nh5Var.w0;
        if (this.f0 != null) {
            float f27 = this.k0;
            float f28 = this.h0;
            f12 = (nh5Var.z0 * f28) + ((f11 - f28) * f27);
        } else {
            f12 = nh5Var.z0;
        }
        float f29 = f26 * f12;
        if (f29 > 0.0f) {
            float M7 = nm.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - M7) / 2.0f;
            if (nh5Var.x == oe2Var.z) {
                measuredHeight3 -= M7 / 2.5f;
            }
            RectF rectF2 = nm.P;
            float f30 = measuredHeight3 + M7;
            rectF2.set((int) measuredWidth2, (int) measuredHeight3, (int) (measuredWidth2 + M7), (int) f30);
            if (f29 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f29 * f), 31);
            } else {
                canvas.save();
            }
            a63Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            a63Var.draw(canvas);
            canvas.restore();
            float f31 = f29 * hi5Var.c;
            if (f31 > 0.0f && nh5Var.x != oe2Var.z) {
                textPaint.setAlpha((int) (f31 * f));
                canvas.drawText(this.u0, (M7 / 2.0f) + (measuredWidth2 - (this.v0 / 2.0f)), f30 + nm.M(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nh5 nh5Var = this.w0;
        if (nh5Var.m0 && view == nh5Var.a.d) {
            canvas.save();
            float f = nh5Var.h0;
            canvas.scale(f, f, nh5Var.i0, nh5Var.j0);
            canvas.translate(nh5Var.k0, nh5Var.l0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        nh5 nh5Var = this.w0;
        jh5 jh5Var = nh5Var.a;
        ImageView imageView = nh5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            nh5Var.A0.getLayoutParams().width = jh5Var.d.getMeasuredWidth();
            nh5Var.A0.getLayoutParams().height = jh5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        nh5 nh5Var = this.w0;
        nh5Var.T = true;
        nh5Var.invalidate();
        nh5Var.T = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        pe2 pe2Var;
        nh5 nh5Var = this.w0;
        jh5 jh5Var = nh5Var.a;
        boolean z2 = nh5Var.w;
        dnf dnfVar = this.d;
        if (z2 && nh5Var.U && dnfVar.f != 0 && dnfVar.e != 0) {
            if (nh5Var.h) {
                jh5Var.e0 = (byte) 1;
            } else if (nh5Var.b) {
                jh5Var.e0 = (byte) 1;
            } else if (this.m0.b) {
                jh5Var.e0 = (byte) 0;
            } else if (nh5Var.x.b) {
                jh5Var.e0 = (byte) 1;
            } else {
                jh5Var.e0 = (byte) 2;
            }
            nh5Var.U = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = dnfVar.f;
        if (i6 != 0 && (i5 = dnfVar.e) != 0 && (pe2Var = nh5Var.x) != null) {
            pe2Var.a(i5, i6, this.l0);
        }
    }

    @Override
    public final void requestLayout() {
        this.w0.requestLayout();
        super.requestLayout();
    }
}
