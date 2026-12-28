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
public final class hh5 extends jjf {
    public float k0;
    public final ne2 l0;
    public final fi5 m0;
    public final TextPaint n0;
    public final StaticLayout o0;
    public final TextPaint p0;
    public final String q0;
    public final float r0;
    public final StaticLayout s0;
    public final mg5 t0;
    public final String u0;
    public final float v0;
    public final lh5 w0;

    public hh5(lh5 lh5Var, Context context, ne2 ne2Var, fi5 fi5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, mg5 mg5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.w0 = lh5Var;
        this.l0 = ne2Var;
        this.m0 = fi5Var;
        this.n0 = textPaint;
        this.o0 = staticLayout;
        this.p0 = textPaint2;
        this.q0 = str;
        this.r0 = f;
        this.s0 = staticLayout2;
        this.t0 = mg5Var;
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
        oe2 oe2Var;
        invalidate();
        lh5 lh5Var = this.w0;
        boolean z = lh5Var.v0;
        ijf ijfVar = this.d;
        if (!z && ijfVar.getAlpha() != 1.0f) {
            ijfVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = lh5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (lh5Var.A0.getAlpha() > 1.0f ? 1 : (lh5Var.A0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = lh5Var.A0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new ti4(this, (byte) 11)).start();
            } else if (imageView2.getParent() != null) {
                lh5Var.a.removeView(lh5Var.A0);
            }
        }
        int i3 = ijfVar.f;
        if (i3 != 0 && (i = ijfVar.e) != 0 && (oe2Var = lh5Var.x) != null) {
            oe2Var.a(i, i3, this.l0);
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
        lh5 lh5Var = this.w0;
        z53 z53Var = lh5Var.x0;
        Drawable drawable = lh5Var.y0;
        hh5 hh5Var = lh5Var.a;
        ImageReceiver imageReceiver = lh5Var.o0;
        vy0 vy0Var = lh5Var.R;
        ijf ijfVar = this.d;
        boolean z = ijfVar.c.S;
        TextPaint textPaint = this.n0;
        ne2 ne2Var = this.l0;
        fi5 fi5Var = this.m0;
        if (z && ((ijfVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !lh5Var.v0)) {
            f = 255.0f;
        } else {
            float f13 = lh5Var.n0;
            if (f13 != 1.0f) {
                float f14 = f13 + 0.10666667f;
                lh5Var.n0 = f14;
                if (f14 > 1.0f) {
                    lh5Var.n0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (lh5Var.t0 != null) {
                canvas.save();
                float f15 = this.d0;
                canvas.scale(f15, f15, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (lh5Var.u0 == null) {
                    Paint paint = new Paint(1);
                    lh5Var.u0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(lh5Var.t0, (getMeasuredWidth() - lh5Var.t0.getWidth()) / 2.0f, (getMeasuredHeight() - lh5Var.t0.getHeight()) / 2.0f, lh5Var.u0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.g0(this.S, this.R, getMeasuredWidth() - (this.S * 2.0f), getMeasuredHeight() - (this.R * 2.0f));
                imageReceiver.setAlpha(lh5Var.n0);
                imageReceiver.g(canvas);
            }
            oe2 oe2Var = lh5Var.x;
            if (oe2Var == ne2Var.z) {
                if (lh5Var.b || !fi5Var.b) {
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
            } else if (oe2Var.b && oe2Var.a.self) {
                if (vy0Var.getVisibility() != 0) {
                    vy0Var.setVisibility(0);
                    vy0Var.setScaleX(1.0f);
                    vy0Var.setScaleY(1.0f);
                }
                if (lh5Var.B0) {
                    f3 = f2;
                } else {
                    f3 = fi5Var.c;
                }
                int M2 = nm.M(33.0f);
                if (!lh5Var.r && !lh5Var.b) {
                    float f16 = M2;
                    float M3 = nm.M(10.0f);
                    float f17 = 1.0f - fi5Var.c;
                    f4 = 400.0f;
                    if (!lh5Var.h && !lh5Var.f) {
                        f9 = f2;
                    } else {
                        f9 = fi5Var.n;
                    }
                    i2 = (int) ((Math.max(f17, f9) * M3) + f16);
                } else {
                    f4 = 400.0f;
                    i2 = (int) du2.i(nm.M(39.0f), fi5Var.c, nm.M(10.0f), M2);
                }
                int measuredWidth = (getMeasuredWidth() - i2) / 2;
                boolean z2 = lh5Var.h;
                if (!z2 && !lh5Var.f) {
                    f5 = f2;
                } else {
                    f5 = fi5Var.n;
                }
                if (lh5Var.b) {
                    f6 = f3;
                } else {
                    if (lh5Var.r) {
                        f3 = fi5Var.c;
                    } else {
                        f3 = f5;
                    }
                    if (!z2 && !lh5Var.f) {
                        f6 = fi5Var.c;
                    } else {
                        f6 = fi5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - i2) / 2) - nm.M(28.0f);
                float f18 = f3;
                float M4 = nm.M(17.0f);
                float M5 = nm.M(74.0f);
                if (!lh5Var.b && !lh5Var.r) {
                    f7 = f2;
                } else {
                    f7 = fi5Var.c;
                }
                int M6 = (int) ((nm.M(17.0f) * f6) + (measuredHeight - (((f7 * M5) + M4) * f18)));
                int i4 = M6 + i2;
                drawable.setBounds(measuredWidth, M6, measuredWidth + i2, i4);
                drawable.draw(canvas);
                float f19 = fi5Var.c;
                if (f19 <= f2 && f5 <= f2) {
                    vy0Var.setAlpha(f2);
                    i3 = i4;
                } else {
                    float max = Math.max(f19, f5) * f18;
                    TextPaint textPaint2 = this.p0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!lh5Var.r && !lh5Var.b) {
                        vy0Var.setAlpha(0.0f);
                    } else {
                        vy0Var.setAlpha((1.0f - f5) * max);
                    }
                    i3 = i4;
                    canvas.drawText(this.q0, (i2 / 2.0f) + (measuredWidth - (this.r0 / 2.0f)), nm.M(32.0f) + i4, textPaint2);
                }
                vy0Var.setTranslationY(((nm.M(72.0f) + i3) + lh5Var.s0) - this.R);
                vy0Var.setTranslationX(((getMeasuredWidth() - vy0Var.getMeasuredWidth()) / 2.0f) - this.S);
                if (fi5Var.c < 1.0f && f5 < 1.0f) {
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
                uf1 uf1Var = this.t0.i4;
                Paint paint2 = uf1Var.c;
                Matrix matrix = uf1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = uf1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f20 = (((float) j2) / 500.0f) + uf1Var.g;
                        uf1Var.g = f20;
                        if (f20 > 4.0f) {
                            uf1Var.g = 0.0f;
                            zs8 zs8Var = uf1Var.p;
                            if (zs8Var != null) {
                                zs8Var.run();
                            }
                        }
                        uf1Var.h = currentTimeMillis;
                    }
                } else {
                    uf1Var.h = currentTimeMillis;
                }
                float f21 = uf1Var.g;
                if (f21 <= 1.0f) {
                    int i5 = uf1Var.f;
                    matrix.setTranslate((((i5 + (i << 1)) * f21) - uf1Var.e) - lh5Var.getX(), 0.0f);
                    uf1Var.b.setLocalMatrix(matrix);
                    uf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = nm.P;
                    rectF.set(hh5Var.S, hh5Var.R, hh5Var.getMeasuredWidth() - hh5Var.S, hh5Var.getMeasuredHeight() - hh5Var.R);
                    canvas.drawRect(rectF, uf1Var.a);
                    if (uf1Var.k) {
                        if (uf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f22 = hh5Var.b;
                        canvas.drawRoundRect(rectF, f22, f22, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = lh5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            lh5Var.A0.setScaleX(hh5Var.d.getScaleX());
            lh5Var.A0.setScaleY(hh5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.R) - nm.M(80.0f);
        if (lh5Var.x != ne2Var.z) {
            canvas.save();
            if ((lh5Var.b || lh5Var.r) && !mg5.t5 && !mg5.u5) {
                measuredHeight2 = g59.d(1.0f, fi5Var.d0, nm.M(90.0f) * fi5Var.c, measuredHeight2);
            }
            f10 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(lh5Var.H);
            canvas.restore();
        } else {
            f10 = 0.0f;
        }
        boolean z3 = lh5Var.v0;
        float f23 = lh5Var.w0;
        if (!z3) {
            if (f23 != f10) {
                if (f23 != f10) {
                    float f24 = f23 - 0.064f;
                    lh5Var.w0 = f24;
                    if (f24 < f10) {
                        lh5Var.w0 = f10;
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
                lh5Var.w0 = f25;
                if (f25 > 1.0f) {
                    lh5Var.w0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f26 = lh5Var.w0;
        if (this.f0 != null) {
            float f27 = this.k0;
            float f28 = this.h0;
            f12 = (lh5Var.z0 * f28) + ((f11 - f28) * f27);
        } else {
            f12 = lh5Var.z0;
        }
        float f29 = f26 * f12;
        if (f29 > 0.0f) {
            float M7 = nm.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - M7) / 2.0f;
            if (lh5Var.x == ne2Var.z) {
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
            z53Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            z53Var.draw(canvas);
            canvas.restore();
            float f31 = f29 * fi5Var.c;
            if (f31 > 0.0f && lh5Var.x != ne2Var.z) {
                textPaint.setAlpha((int) (f31 * f));
                canvas.drawText(this.u0, (M7 / 2.0f) + (measuredWidth2 - (this.v0 / 2.0f)), f30 + nm.M(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lh5 lh5Var = this.w0;
        if (lh5Var.m0 && view == lh5Var.a.d) {
            canvas.save();
            float f = lh5Var.h0;
            canvas.scale(f, f, lh5Var.i0, lh5Var.j0);
            canvas.translate(lh5Var.k0, lh5Var.l0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        lh5 lh5Var = this.w0;
        hh5 hh5Var = lh5Var.a;
        ImageView imageView = lh5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            lh5Var.A0.getLayoutParams().width = hh5Var.d.getMeasuredWidth();
            lh5Var.A0.getLayoutParams().height = hh5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        lh5 lh5Var = this.w0;
        lh5Var.T = true;
        lh5Var.invalidate();
        lh5Var.T = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        oe2 oe2Var;
        lh5 lh5Var = this.w0;
        hh5 hh5Var = lh5Var.a;
        boolean z2 = lh5Var.w;
        ijf ijfVar = this.d;
        if (z2 && lh5Var.U && ijfVar.f != 0 && ijfVar.e != 0) {
            if (lh5Var.h) {
                hh5Var.e0 = (byte) 1;
            } else if (lh5Var.b) {
                hh5Var.e0 = (byte) 1;
            } else if (this.m0.b) {
                hh5Var.e0 = (byte) 0;
            } else if (lh5Var.x.b) {
                hh5Var.e0 = (byte) 1;
            } else {
                hh5Var.e0 = (byte) 2;
            }
            lh5Var.U = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = ijfVar.f;
        if (i6 != 0 && (i5 = ijfVar.e) != 0 && (oe2Var = lh5Var.x) != null) {
            oe2Var.a(i5, i6, this.l0);
        }
    }

    @Override
    public final void requestLayout() {
        this.w0.requestLayout();
        super.requestLayout();
    }
}
