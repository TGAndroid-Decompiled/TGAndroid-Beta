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
public final class qm5 extends f8d {
    public float k0;
    public final dh2 l0;
    public final vn5 m0;
    public final TextPaint n0;
    public final StaticLayout o0;
    public final TextPaint p0;
    public final String q0;
    public final float r0;
    public final StaticLayout s0;
    public final ul5 t0;
    public final String u0;
    public final float v0;
    public final um5 w0;

    public qm5(um5 um5Var, Context context, dh2 dh2Var, vn5 vn5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, ul5 ul5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.w0 = um5Var;
        this.l0 = dh2Var;
        this.m0 = vn5Var;
        this.n0 = textPaint;
        this.o0 = staticLayout;
        this.p0 = textPaint2;
        this.q0 = str;
        this.r0 = f;
        this.s0 = staticLayout2;
        this.t0 = ul5Var;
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
        eh2 eh2Var;
        invalidate();
        um5 um5Var = this.w0;
        boolean z = um5Var.v0;
        d8d d8dVar = this.d;
        if (!z && d8dVar.getAlpha() != 1.0f) {
            d8dVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = um5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (um5Var.A0.getAlpha() > 1.0f ? 1 : (um5Var.A0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = um5Var.A0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new qo4(this, (byte) 10)).start();
            } else if (imageView2.getParent() != null) {
                um5Var.a.removeView(um5Var.A0);
            }
        }
        int i3 = d8dVar.f;
        if (i3 != 0 && (i = d8dVar.e) != 0 && (eh2Var = um5Var.x) != null) {
            eh2Var.a(i, i3, this.l0);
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
        um5 um5Var = this.w0;
        c93 c93Var = um5Var.x0;
        Drawable drawable = um5Var.y0;
        qm5 qm5Var = um5Var.a;
        ImageReceiver imageReceiver = um5Var.o0;
        zz0 zz0Var = um5Var.R;
        d8d d8dVar = this.d;
        boolean z = d8dVar.c.S;
        TextPaint textPaint = this.n0;
        dh2 dh2Var = this.l0;
        vn5 vn5Var = this.m0;
        if (z && ((d8dVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !um5Var.v0)) {
            f = 255.0f;
        } else {
            float f13 = um5Var.n0;
            if (f13 != 1.0f) {
                float f14 = f13 + 0.10666667f;
                um5Var.n0 = f14;
                if (f14 > 1.0f) {
                    um5Var.n0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (um5Var.t0 != null) {
                canvas.save();
                float f15 = this.d0;
                canvas.scale(f15, f15, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (um5Var.u0 == null) {
                    Paint paint = new Paint(1);
                    um5Var.u0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(um5Var.t0, (getMeasuredWidth() - um5Var.t0.getWidth()) / 2.0f, (getMeasuredHeight() - um5Var.t0.getHeight()) / 2.0f, um5Var.u0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.h0(this.S, this.R, getMeasuredWidth() - (this.S * 2.0f), getMeasuredHeight() - (this.R * 2.0f));
                imageReceiver.setAlpha(um5Var.n0);
                imageReceiver.g(canvas);
            }
            eh2 eh2Var = um5Var.x;
            if (eh2Var == dh2Var.z) {
                if (um5Var.b || !vn5Var.b) {
                    float M = cn.M(48.0f);
                    textPaint.setAlpha(255);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (cn.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + cn.M(10.0f));
                    this.o0.draw(canvas);
                    canvas.restore();
                }
                if (zz0Var.getVisibility() != 4) {
                    zz0Var.setVisibility(4);
                }
            } else if (eh2Var.b && eh2Var.a.self) {
                if (zz0Var.getVisibility() != 0) {
                    zz0Var.setVisibility(0);
                    zz0Var.setScaleX(1.0f);
                    zz0Var.setScaleY(1.0f);
                }
                if (um5Var.B0) {
                    f3 = f2;
                } else {
                    f3 = vn5Var.c;
                }
                int M2 = cn.M(33.0f);
                if (!um5Var.r && !um5Var.b) {
                    float f16 = M2;
                    float M3 = cn.M(10.0f);
                    float f17 = 1.0f - vn5Var.c;
                    f4 = 400.0f;
                    if (!um5Var.h && !um5Var.f) {
                        f9 = f2;
                    } else {
                        f9 = vn5Var.n;
                    }
                    i2 = (int) ((Math.max(f17, f9) * M3) + f16);
                } else {
                    f4 = 400.0f;
                    i2 = (int) yw2.i(cn.M(39.0f), vn5Var.c, cn.M(10.0f), M2);
                }
                int measuredWidth = (getMeasuredWidth() - i2) / 2;
                boolean z2 = um5Var.h;
                if (!z2 && !um5Var.f) {
                    f5 = f2;
                } else {
                    f5 = vn5Var.n;
                }
                if (um5Var.b) {
                    f6 = f3;
                } else {
                    if (um5Var.r) {
                        f3 = vn5Var.c;
                    } else {
                        f3 = f5;
                    }
                    if (!z2 && !um5Var.f) {
                        f6 = vn5Var.c;
                    } else {
                        f6 = vn5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - i2) / 2) - cn.M(28.0f);
                float f18 = f3;
                float M4 = cn.M(17.0f);
                float M5 = cn.M(74.0f);
                if (!um5Var.b && !um5Var.r) {
                    f7 = f2;
                } else {
                    f7 = vn5Var.c;
                }
                int M6 = (int) ((cn.M(17.0f) * f6) + (measuredHeight - (((f7 * M5) + M4) * f18)));
                int i4 = M6 + i2;
                drawable.setBounds(measuredWidth, M6, measuredWidth + i2, i4);
                drawable.draw(canvas);
                float f19 = vn5Var.c;
                if (f19 <= f2 && f5 <= f2) {
                    zz0Var.setAlpha(f2);
                    i3 = i4;
                } else {
                    float max = Math.max(f19, f5) * f18;
                    TextPaint textPaint2 = this.p0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!um5Var.r && !um5Var.b) {
                        zz0Var.setAlpha(0.0f);
                    } else {
                        zz0Var.setAlpha((1.0f - f5) * max);
                    }
                    i3 = i4;
                    canvas.drawText(this.q0, (i2 / 2.0f) + (measuredWidth - (this.r0 / 2.0f)), cn.M(32.0f) + i4, textPaint2);
                }
                zz0Var.setTranslationY(((cn.M(72.0f) + i3) + um5Var.s0) - this.R);
                zz0Var.setTranslationX(((getMeasuredWidth() - zz0Var.getMeasuredWidth()) / 2.0f) - this.S);
                if (vn5Var.c < 1.0f && f5 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(f8, f5)) * 255.0d));
                    canvas.save();
                    canvas.translate((i2 / 2.0f) + (measuredWidth - (cn.M(f4) / 2.0f)), cn.M(10.0f) + i3);
                    this.s0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (zz0Var.getVisibility() != 4) {
                    zz0Var.setVisibility(4);
                }
                hh1 hh1Var = this.t0.i4;
                Paint paint2 = hh1Var.c;
                Matrix matrix = hh1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = hh1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f20 = (((float) j2) / 500.0f) + hh1Var.g;
                        hh1Var.g = f20;
                        if (f20 > 4.0f) {
                            hh1Var.g = 0.0f;
                            o09 o09Var = hh1Var.p;
                            if (o09Var != null) {
                                o09Var.run();
                            }
                        }
                        hh1Var.h = currentTimeMillis;
                    }
                } else {
                    hh1Var.h = currentTimeMillis;
                }
                float f21 = hh1Var.g;
                if (f21 <= 1.0f) {
                    int i5 = hh1Var.f;
                    matrix.setTranslate((((i5 + (i << 1)) * f21) - hh1Var.e) - um5Var.getX(), 0.0f);
                    hh1Var.b.setLocalMatrix(matrix);
                    hh1Var.d.setLocalMatrix(matrix);
                    RectF rectF = cn.P;
                    rectF.set(qm5Var.S, qm5Var.R, qm5Var.getMeasuredWidth() - qm5Var.S, qm5Var.getMeasuredHeight() - qm5Var.R);
                    canvas.drawRect(rectF, hh1Var.a);
                    if (hh1Var.k) {
                        if (hh1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f22 = qm5Var.b;
                        canvas.drawRoundRect(rectF, f22, f22, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = um5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            um5Var.A0.setScaleX(qm5Var.d.getScaleX());
            um5Var.A0.setScaleY(qm5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.R) - cn.M(80.0f);
        if (um5Var.x != dh2Var.z) {
            canvas.save();
            if ((um5Var.b || um5Var.r) && !ul5.t5 && !ul5.u5) {
                measuredHeight2 = hd9.d(1.0f, vn5Var.d0, cn.M(90.0f) * vn5Var.c, measuredHeight2);
            }
            f10 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(um5Var.H);
            canvas.restore();
        } else {
            f10 = 0.0f;
        }
        boolean z3 = um5Var.v0;
        float f23 = um5Var.w0;
        if (!z3) {
            if (f23 != f10) {
                if (f23 != f10) {
                    float f24 = f23 - 0.064f;
                    um5Var.w0 = f24;
                    if (f24 < f10) {
                        um5Var.w0 = f10;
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
                um5Var.w0 = f25;
                if (f25 > 1.0f) {
                    um5Var.w0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f26 = um5Var.w0;
        if (this.f0 != null) {
            float f27 = this.k0;
            float f28 = this.h0;
            f12 = (um5Var.z0 * f28) + ((f11 - f28) * f27);
        } else {
            f12 = um5Var.z0;
        }
        float f29 = f26 * f12;
        if (f29 > 0.0f) {
            float M7 = cn.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - M7) / 2.0f;
            if (um5Var.x == dh2Var.z) {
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
            c93Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            c93Var.draw(canvas);
            canvas.restore();
            float f31 = f29 * vn5Var.c;
            if (f31 > 0.0f && um5Var.x != dh2Var.z) {
                textPaint.setAlpha((int) (f31 * f));
                canvas.drawText(this.u0, (M7 / 2.0f) + (measuredWidth2 - (this.v0 / 2.0f)), f30 + cn.M(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        um5 um5Var = this.w0;
        if (um5Var.m0 && view == um5Var.a.d) {
            canvas.save();
            float f = um5Var.h0;
            canvas.scale(f, f, um5Var.i0, um5Var.j0);
            canvas.translate(um5Var.k0, um5Var.l0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        um5 um5Var = this.w0;
        qm5 qm5Var = um5Var.a;
        ImageView imageView = um5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            um5Var.A0.getLayoutParams().width = qm5Var.d.getMeasuredWidth();
            um5Var.A0.getLayoutParams().height = qm5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        um5 um5Var = this.w0;
        um5Var.T = true;
        um5Var.invalidate();
        um5Var.T = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        eh2 eh2Var;
        um5 um5Var = this.w0;
        qm5 qm5Var = um5Var.a;
        boolean z2 = um5Var.w;
        d8d d8dVar = this.d;
        if (z2 && um5Var.U && d8dVar.f != 0 && d8dVar.e != 0) {
            if (um5Var.h) {
                qm5Var.e0 = (byte) 1;
            } else if (um5Var.b) {
                qm5Var.e0 = (byte) 1;
            } else if (this.m0.b) {
                qm5Var.e0 = (byte) 0;
            } else if (um5Var.x.b) {
                qm5Var.e0 = (byte) 1;
            } else {
                qm5Var.e0 = (byte) 2;
            }
            um5Var.U = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = d8dVar.f;
        if (i6 != 0 && (i5 = d8dVar.e) != 0 && (eh2Var = um5Var.x) != null) {
            eh2Var.a(i5, i6, this.l0);
        }
    }

    @Override
    public final void requestLayout() {
        this.w0.requestLayout();
        super.requestLayout();
    }
}
