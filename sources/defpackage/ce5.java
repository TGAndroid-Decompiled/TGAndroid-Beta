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
public final class ce5 extends ksc {
    public float h0;
    public final me2 i0;
    public final if5 j0;
    public final TextPaint k0;
    public final StaticLayout l0;
    public final TextPaint m0;
    public final String n0;
    public final float o0;
    public final StaticLayout p0;
    public final fd5 q0;
    public final String r0;
    public final float s0;
    public final ge5 t0;

    public ce5(ge5 ge5Var, Context context, me2 me2Var, if5 if5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, fd5 fd5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = ge5Var;
        this.i0 = me2Var;
        this.j0 = if5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = fd5Var;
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
        ne2 ne2Var;
        invalidate();
        ge5 ge5Var = this.t0;
        boolean z = ge5Var.s0;
        jsc jscVar = this.d;
        if (!z && jscVar.getAlpha() != 1.0f) {
            jscVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = ge5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (ge5Var.x0.getAlpha() > 1.0f ? 1 : (ge5Var.x0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = ge5Var.x0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new be5(this, (byte) 0)).start();
            } else if (imageView2.getParent() != null) {
                ge5Var.a.removeView(ge5Var.x0);
            }
        }
        int i3 = jscVar.f;
        if (i3 != 0 && (i = jscVar.e) != 0 && (ne2Var = ge5Var.x) != null) {
            ne2Var.a(i, i3, this.i0);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        int h;
        float f5;
        float f6;
        float f7;
        int i2;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        ge5 ge5Var = this.t0;
        c63 c63Var = ge5Var.u0;
        Drawable drawable = ge5Var.v0;
        ce5 ce5Var = ge5Var.a;
        ImageReceiver imageReceiver = ge5Var.l0;
        dy0 dy0Var = ge5Var.O;
        jsc jscVar = this.d;
        boolean z = jscVar.c.P;
        TextPaint textPaint = this.k0;
        me2 me2Var = this.i0;
        if5 if5Var = this.j0;
        if (z && ((jscVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !ge5Var.s0)) {
            f = 255.0f;
        } else {
            float f13 = ge5Var.k0;
            if (f13 != 1.0f) {
                float f14 = f13 + 0.10666667f;
                ge5Var.k0 = f14;
                if (f14 > 1.0f) {
                    ge5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (ge5Var.q0 != null) {
                canvas.save();
                float f15 = this.a0;
                canvas.scale(f15, f15, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (ge5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    ge5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(ge5Var.q0, (getMeasuredWidth() - ge5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - ge5Var.q0.getHeight()) / 2.0f, ge5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(ge5Var.k0);
                imageReceiver.h(canvas, null);
            }
            ne2 ne2Var = ge5Var.x;
            if (ne2Var == me2Var.z) {
                if (ge5Var.b || !if5Var.b) {
                    float M = pl.M(48.0f);
                    textPaint.setAlpha(255);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (pl.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + pl.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (dy0Var.getVisibility() != 4) {
                    dy0Var.setVisibility(4);
                }
            } else if (ne2Var.b && ne2Var.a.self) {
                if (dy0Var.getVisibility() != 0) {
                    dy0Var.setVisibility(0);
                    dy0Var.setScaleX(1.0f);
                    dy0Var.setScaleY(1.0f);
                }
                if (ge5Var.y0) {
                    f3 = f2;
                } else {
                    f3 = if5Var.c;
                }
                int M2 = pl.M(33.0f);
                if (!ge5Var.r && !ge5Var.b) {
                    float f16 = M2;
                    float M3 = pl.M(10.0f);
                    float f17 = 1.0f - if5Var.c;
                    f4 = 400.0f;
                    if (!ge5Var.h && !ge5Var.f) {
                        f9 = f2;
                    } else {
                        f9 = if5Var.n;
                    }
                    h = (int) ((Math.max(f17, f9) * M3) + f16);
                } else {
                    f4 = 400.0f;
                    h = (int) zt2.h(pl.M(39.0f), if5Var.c, pl.M(10.0f), M2);
                }
                int measuredWidth = (getMeasuredWidth() - h) / 2;
                boolean z2 = ge5Var.h;
                if (!z2 && !ge5Var.f) {
                    f5 = f2;
                } else {
                    f5 = if5Var.n;
                }
                if (ge5Var.b) {
                    f6 = f3;
                } else {
                    if (ge5Var.r) {
                        f3 = if5Var.c;
                    } else {
                        f3 = f5;
                    }
                    if (!z2 && !ge5Var.f) {
                        f6 = if5Var.c;
                    } else {
                        f6 = if5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - h) / 2) - pl.M(28.0f);
                float f18 = f3;
                float M4 = pl.M(17.0f);
                float M5 = pl.M(74.0f);
                if (!ge5Var.b && !ge5Var.r) {
                    f7 = f2;
                } else {
                    f7 = if5Var.c;
                }
                int M6 = (int) ((pl.M(17.0f) * f6) + (measuredHeight - (((f7 * M5) + M4) * f18)));
                int i3 = M6 + h;
                drawable.setBounds(measuredWidth, M6, measuredWidth + h, i3);
                drawable.draw(canvas);
                float f19 = if5Var.c;
                if (f19 <= f2 && f5 <= f2) {
                    dy0Var.setAlpha(f2);
                    i2 = i3;
                } else {
                    float max = Math.max(f19, f5) * f18;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!ge5Var.r && !ge5Var.b) {
                        dy0Var.setAlpha(0.0f);
                    } else {
                        dy0Var.setAlpha((1.0f - f5) * max);
                    }
                    i2 = i3;
                    canvas.drawText(this.n0, (h / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), pl.M(32.0f) + i3, textPaint2);
                }
                dy0Var.setTranslationY(((pl.M(72.0f) + i2) + ge5Var.p0) - this.O);
                dy0Var.setTranslationX(((getMeasuredWidth() - dy0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (if5Var.c < 1.0f && f5 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(f8, f5)) * 255.0d));
                    canvas.save();
                    canvas.translate((h / 2.0f) + (measuredWidth - (pl.M(f4) / 2.0f)), pl.M(10.0f) + i2);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (dy0Var.getVisibility() != 4) {
                    dy0Var.setVisibility(4);
                }
                hf1 hf1Var = this.q0.f4;
                Paint paint2 = hf1Var.c;
                Matrix matrix = hf1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = hf1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f20 = (((float) j2) / 500.0f) + hf1Var.g;
                        hf1Var.g = f20;
                        if (f20 > 4.0f) {
                            hf1Var.g = 0.0f;
                            rj8 rj8Var = hf1Var.p;
                            if (rj8Var != null) {
                                rj8Var.run();
                            }
                        }
                        hf1Var.h = currentTimeMillis;
                    }
                } else {
                    hf1Var.h = currentTimeMillis;
                }
                float f21 = hf1Var.g;
                if (f21 <= 1.0f) {
                    int i4 = hf1Var.f;
                    matrix.setTranslate((((i4 + (i << 1)) * f21) - hf1Var.e) - ge5Var.getX(), 0.0f);
                    hf1Var.b.setLocalMatrix(matrix);
                    hf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = pl.P;
                    rectF.set(ce5Var.P, ce5Var.O, ce5Var.getMeasuredWidth() - ce5Var.P, ce5Var.getMeasuredHeight() - ce5Var.O);
                    canvas.drawRect(rectF, hf1Var.a);
                    if (hf1Var.k) {
                        if (hf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f22 = ce5Var.b;
                        canvas.drawRoundRect(rectF, f22, f22, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = ge5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            ge5Var.x0.setScaleX(ce5Var.d.getScaleX());
            ge5Var.x0.setScaleY(ce5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.O) - pl.M(80.0f);
        if (ge5Var.x != me2Var.z) {
            canvas.save();
            if ((ge5Var.b || ge5Var.r) && !fd5.q5 && !fd5.r5) {
                measuredHeight2 = x07.z(1.0f, if5Var.a0, pl.M(90.0f) * if5Var.c, measuredHeight2);
            }
            f10 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(ge5Var.E);
            canvas.restore();
        } else {
            f10 = 0.0f;
        }
        boolean z3 = ge5Var.s0;
        float f23 = ge5Var.t0;
        if (!z3) {
            if (f23 != f10) {
                if (f23 != f10) {
                    float f24 = f23 - 0.064f;
                    ge5Var.t0 = f24;
                    if (f24 < f10) {
                        ge5Var.t0 = f10;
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
                ge5Var.t0 = f25;
                if (f25 > 1.0f) {
                    ge5Var.t0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f26 = ge5Var.t0;
        if (this.c0 != null) {
            float f27 = this.h0;
            float f28 = this.e0;
            f12 = (ge5Var.w0 * f28) + ((f11 - f28) * f27);
        } else {
            f12 = ge5Var.w0;
        }
        float f29 = f26 * f12;
        if (f29 > 0.0f) {
            float M7 = pl.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - M7) / 2.0f;
            if (ge5Var.x == me2Var.z) {
                measuredHeight3 -= M7 / 2.5f;
            }
            RectF rectF2 = pl.P;
            float f30 = measuredHeight3 + M7;
            rectF2.set((int) measuredWidth2, (int) measuredHeight3, (int) (measuredWidth2 + M7), (int) f30);
            if (f29 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f29 * f), 31);
            } else {
                canvas.save();
            }
            c63Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            c63Var.draw(canvas);
            canvas.restore();
            float f31 = f29 * if5Var.c;
            if (f31 > 0.0f && ge5Var.x != me2Var.z) {
                textPaint.setAlpha((int) (f31 * f));
                canvas.drawText(this.r0, (M7 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f30 + pl.M(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ge5 ge5Var = this.t0;
        if (ge5Var.j0 && view == ge5Var.a.d) {
            canvas.save();
            float f = ge5Var.e0;
            canvas.scale(f, f, ge5Var.f0, ge5Var.g0);
            canvas.translate(ge5Var.h0, ge5Var.i0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        ge5 ge5Var = this.t0;
        ce5 ce5Var = ge5Var.a;
        ImageView imageView = ge5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            ge5Var.x0.getLayoutParams().width = ce5Var.d.getMeasuredWidth();
            ge5Var.x0.getLayoutParams().height = ce5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ge5 ge5Var = this.t0;
        ge5Var.Q = true;
        ge5Var.invalidate();
        ge5Var.Q = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ne2 ne2Var;
        ge5 ge5Var = this.t0;
        ce5 ce5Var = ge5Var.a;
        boolean z2 = ge5Var.w;
        jsc jscVar = this.d;
        if (z2 && ge5Var.R && jscVar.f != 0 && jscVar.e != 0) {
            if (ge5Var.h) {
                ce5Var.b0 = (byte) 1;
            } else if (ge5Var.b) {
                ce5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                ce5Var.b0 = (byte) 0;
            } else if (ge5Var.x.b) {
                ce5Var.b0 = (byte) 1;
            } else {
                ce5Var.b0 = (byte) 2;
            }
            ge5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = jscVar.f;
        if (i6 != 0 && (i5 = jscVar.e) != 0 && (ne2Var = ge5Var.x) != null) {
            ne2Var.a(i5, i6, this.i0);
        }
    }

    @Override
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
