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
public final class um5 extends r9d {
    public float k0;
    public final fh2 l0;
    public final zn5 m0;
    public final TextPaint n0;
    public final StaticLayout o0;
    public final TextPaint p0;
    public final String q0;
    public final float r0;
    public final StaticLayout s0;
    public final yl5 t0;
    public final String u0;
    public final float v0;
    public final ym5 w0;

    public um5(ym5 ym5Var, Context context, fh2 fh2Var, zn5 zn5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, yl5 yl5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.w0 = ym5Var;
        this.l0 = fh2Var;
        this.m0 = zn5Var;
        this.n0 = textPaint;
        this.o0 = staticLayout;
        this.p0 = textPaint2;
        this.q0 = str;
        this.r0 = f;
        this.s0 = staticLayout2;
        this.t0 = yl5Var;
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
        gh2 gh2Var;
        invalidate();
        ym5 ym5Var = this.w0;
        boolean z = ym5Var.v0;
        p9d p9dVar = this.d;
        if (!z && p9dVar.getAlpha() != 1.0f) {
            p9dVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = ym5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (ym5Var.A0.getAlpha() > 1.0f ? 1 : (ym5Var.A0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = ym5Var.A0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new so4(this, (byte) 10)).start();
            } else if (imageView2.getParent() != null) {
                ym5Var.a.removeView(ym5Var.A0);
            }
        }
        int i3 = p9dVar.f;
        if (i3 != 0 && (i = p9dVar.e) != 0 && (gh2Var = ym5Var.x) != null) {
            gh2Var.a(i, i3, this.l0);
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
        ym5 ym5Var = this.w0;
        e93 e93Var = ym5Var.x0;
        Drawable drawable = ym5Var.y0;
        um5 um5Var = ym5Var.a;
        ImageReceiver imageReceiver = ym5Var.o0;
        a01 a01Var = ym5Var.R;
        p9d p9dVar = this.d;
        boolean z = p9dVar.c.S;
        TextPaint textPaint = this.n0;
        fh2 fh2Var = this.l0;
        zn5 zn5Var = this.m0;
        if (z && ((p9dVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !ym5Var.v0)) {
            f = 255.0f;
        } else {
            float f13 = ym5Var.n0;
            if (f13 != 1.0f) {
                float f14 = f13 + 0.10666667f;
                ym5Var.n0 = f14;
                if (f14 > 1.0f) {
                    ym5Var.n0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (ym5Var.t0 != null) {
                canvas.save();
                float f15 = this.d0;
                canvas.scale(f15, f15, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (ym5Var.u0 == null) {
                    Paint paint = new Paint(1);
                    ym5Var.u0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(ym5Var.t0, (getMeasuredWidth() - ym5Var.t0.getWidth()) / 2.0f, (getMeasuredHeight() - ym5Var.t0.getHeight()) / 2.0f, ym5Var.u0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.h0(this.S, this.R, getMeasuredWidth() - (this.S * 2.0f), getMeasuredHeight() - (this.R * 2.0f));
                imageReceiver.setAlpha(ym5Var.n0);
                imageReceiver.g(canvas);
            }
            gh2 gh2Var = ym5Var.x;
            if (gh2Var == fh2Var.z) {
                if (ym5Var.b || !zn5Var.b) {
                    float M = cn.M(48.0f);
                    textPaint.setAlpha(255);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (cn.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + cn.M(10.0f));
                    this.o0.draw(canvas);
                    canvas.restore();
                }
                if (a01Var.getVisibility() != 4) {
                    a01Var.setVisibility(4);
                }
            } else if (gh2Var.b && gh2Var.a.self) {
                if (a01Var.getVisibility() != 0) {
                    a01Var.setVisibility(0);
                    a01Var.setScaleX(1.0f);
                    a01Var.setScaleY(1.0f);
                }
                if (ym5Var.B0) {
                    f3 = f2;
                } else {
                    f3 = zn5Var.c;
                }
                int M2 = cn.M(33.0f);
                if (!ym5Var.r && !ym5Var.b) {
                    float f16 = M2;
                    float M3 = cn.M(10.0f);
                    float f17 = 1.0f - zn5Var.c;
                    f4 = 400.0f;
                    if (!ym5Var.h && !ym5Var.f) {
                        f9 = f2;
                    } else {
                        f9 = zn5Var.n;
                    }
                    i2 = (int) ((Math.max(f17, f9) * M3) + f16);
                } else {
                    f4 = 400.0f;
                    i2 = (int) ax2.i(cn.M(39.0f), zn5Var.c, cn.M(10.0f), M2);
                }
                int measuredWidth = (getMeasuredWidth() - i2) / 2;
                boolean z2 = ym5Var.h;
                if (!z2 && !ym5Var.f) {
                    f5 = f2;
                } else {
                    f5 = zn5Var.n;
                }
                if (ym5Var.b) {
                    f6 = f3;
                } else {
                    if (ym5Var.r) {
                        f3 = zn5Var.c;
                    } else {
                        f3 = f5;
                    }
                    if (!z2 && !ym5Var.f) {
                        f6 = zn5Var.c;
                    } else {
                        f6 = zn5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - i2) / 2) - cn.M(28.0f);
                float f18 = f3;
                float M4 = cn.M(17.0f);
                float M5 = cn.M(74.0f);
                if (!ym5Var.b && !ym5Var.r) {
                    f7 = f2;
                } else {
                    f7 = zn5Var.c;
                }
                int M6 = (int) ((cn.M(17.0f) * f6) + (measuredHeight - (((f7 * M5) + M4) * f18)));
                int i4 = M6 + i2;
                drawable.setBounds(measuredWidth, M6, measuredWidth + i2, i4);
                drawable.draw(canvas);
                float f19 = zn5Var.c;
                if (f19 <= f2 && f5 <= f2) {
                    a01Var.setAlpha(f2);
                    i3 = i4;
                } else {
                    float max = Math.max(f19, f5) * f18;
                    TextPaint textPaint2 = this.p0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!ym5Var.r && !ym5Var.b) {
                        a01Var.setAlpha(0.0f);
                    } else {
                        a01Var.setAlpha((1.0f - f5) * max);
                    }
                    i3 = i4;
                    canvas.drawText(this.q0, (i2 / 2.0f) + (measuredWidth - (this.r0 / 2.0f)), cn.M(32.0f) + i4, textPaint2);
                }
                a01Var.setTranslationY(((cn.M(72.0f) + i3) + ym5Var.s0) - this.R);
                a01Var.setTranslationX(((getMeasuredWidth() - a01Var.getMeasuredWidth()) / 2.0f) - this.S);
                if (zn5Var.c < 1.0f && f5 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(f8, f5)) * 255.0d));
                    canvas.save();
                    canvas.translate((i2 / 2.0f) + (measuredWidth - (cn.M(f4) / 2.0f)), cn.M(10.0f) + i3);
                    this.s0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (a01Var.getVisibility() != 4) {
                    a01Var.setVisibility(4);
                }
                jh1 jh1Var = this.t0.i4;
                Paint paint2 = jh1Var.c;
                Matrix matrix = jh1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = jh1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f20 = (((float) j2) / 500.0f) + jh1Var.g;
                        jh1Var.g = f20;
                        if (f20 > 4.0f) {
                            jh1Var.g = 0.0f;
                            n19 n19Var = jh1Var.p;
                            if (n19Var != null) {
                                n19Var.run();
                            }
                        }
                        jh1Var.h = currentTimeMillis;
                    }
                } else {
                    jh1Var.h = currentTimeMillis;
                }
                float f21 = jh1Var.g;
                if (f21 <= 1.0f) {
                    int i5 = jh1Var.f;
                    matrix.setTranslate((((i5 + (i << 1)) * f21) - jh1Var.e) - ym5Var.getX(), 0.0f);
                    jh1Var.b.setLocalMatrix(matrix);
                    jh1Var.d.setLocalMatrix(matrix);
                    RectF rectF = cn.P;
                    rectF.set(um5Var.S, um5Var.R, um5Var.getMeasuredWidth() - um5Var.S, um5Var.getMeasuredHeight() - um5Var.R);
                    canvas.drawRect(rectF, jh1Var.a);
                    if (jh1Var.k) {
                        if (jh1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f22 = um5Var.b;
                        canvas.drawRoundRect(rectF, f22, f22, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = ym5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            ym5Var.A0.setScaleX(um5Var.d.getScaleX());
            ym5Var.A0.setScaleY(um5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.R) - cn.M(80.0f);
        if (ym5Var.x != fh2Var.z) {
            canvas.save();
            if ((ym5Var.b || ym5Var.r) && !yl5.t5 && !yl5.u5) {
                measuredHeight2 = dg9.d(1.0f, zn5Var.d0, cn.M(90.0f) * zn5Var.c, measuredHeight2);
            }
            f10 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(ym5Var.H);
            canvas.restore();
        } else {
            f10 = 0.0f;
        }
        boolean z3 = ym5Var.v0;
        float f23 = ym5Var.w0;
        if (!z3) {
            if (f23 != f10) {
                if (f23 != f10) {
                    float f24 = f23 - 0.064f;
                    ym5Var.w0 = f24;
                    if (f24 < f10) {
                        ym5Var.w0 = f10;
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
                ym5Var.w0 = f25;
                if (f25 > 1.0f) {
                    ym5Var.w0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f26 = ym5Var.w0;
        if (this.f0 != null) {
            float f27 = this.k0;
            float f28 = this.h0;
            f12 = (ym5Var.z0 * f28) + ((f11 - f28) * f27);
        } else {
            f12 = ym5Var.z0;
        }
        float f29 = f26 * f12;
        if (f29 > 0.0f) {
            float M7 = cn.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - M7) / 2.0f;
            if (ym5Var.x == fh2Var.z) {
                measuredHeight3 -= M7 / 2.5f;
            }
            RectF rectF2 = cn.P;
            float f30 = measuredHeight3 + M7;
            rectF2.set((int) measuredWidth2, (int) measuredHeight3, (int) (measuredWidth2 + M7), (int) f30);
            if (f29 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f29 * f), 31);
            } else {
                canvas.save();
            }
            e93Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            e93Var.draw(canvas);
            canvas.restore();
            float f31 = f29 * zn5Var.c;
            if (f31 > 0.0f && ym5Var.x != fh2Var.z) {
                textPaint.setAlpha((int) (f31 * f));
                canvas.drawText(this.u0, (M7 / 2.0f) + (measuredWidth2 - (this.v0 / 2.0f)), f30 + cn.M(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ym5 ym5Var = this.w0;
        if (ym5Var.m0 && view == ym5Var.a.d) {
            canvas.save();
            float f = ym5Var.h0;
            canvas.scale(f, f, ym5Var.i0, ym5Var.j0);
            canvas.translate(ym5Var.k0, ym5Var.l0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        ym5 ym5Var = this.w0;
        um5 um5Var = ym5Var.a;
        ImageView imageView = ym5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            ym5Var.A0.getLayoutParams().width = um5Var.d.getMeasuredWidth();
            ym5Var.A0.getLayoutParams().height = um5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ym5 ym5Var = this.w0;
        ym5Var.T = true;
        ym5Var.invalidate();
        ym5Var.T = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        gh2 gh2Var;
        ym5 ym5Var = this.w0;
        um5 um5Var = ym5Var.a;
        boolean z2 = ym5Var.w;
        p9d p9dVar = this.d;
        if (z2 && ym5Var.U && p9dVar.f != 0 && p9dVar.e != 0) {
            if (ym5Var.h) {
                um5Var.e0 = (byte) 1;
            } else if (ym5Var.b) {
                um5Var.e0 = (byte) 1;
            } else if (this.m0.b) {
                um5Var.e0 = (byte) 0;
            } else if (ym5Var.x.b) {
                um5Var.e0 = (byte) 1;
            } else {
                um5Var.e0 = (byte) 2;
            }
            ym5Var.U = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = p9dVar.f;
        if (i6 != 0 && (i5 = p9dVar.e) != 0 && (gh2Var = ym5Var.x) != null) {
            gh2Var.a(i5, i6, this.l0);
        }
    }

    @Override
    public final void requestLayout() {
        this.w0.requestLayout();
        super.requestLayout();
    }
}
