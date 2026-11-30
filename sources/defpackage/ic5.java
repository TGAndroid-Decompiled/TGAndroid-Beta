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
public final class ic5 extends kqc {
    public float h0;
    public final ed2 i0;
    public final od5 j0;
    public final TextPaint k0;
    public final StaticLayout l0;
    public final TextPaint m0;
    public final String n0;
    public final float o0;
    public final StaticLayout p0;
    public final lb5 q0;
    public final String r0;
    public final float s0;
    public final mc5 t0;

    public ic5(mc5 mc5Var, Context context, ed2 ed2Var, od5 od5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, lb5 lb5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = mc5Var;
        this.i0 = ed2Var;
        this.j0 = od5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = lb5Var;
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
        fd2 fd2Var;
        invalidate();
        mc5 mc5Var = this.t0;
        boolean z = mc5Var.s0;
        jqc jqcVar = this.d;
        if (!z && jqcVar.getAlpha() != 1.0f) {
            jqcVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = mc5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (mc5Var.x0.getAlpha() > 1.0f ? 1 : (mc5Var.x0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = mc5Var.x0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new mn2(this, (byte) 28)).start();
            } else if (imageView2.getParent() != null) {
                mc5Var.a.removeView(mc5Var.x0);
            }
        }
        int i3 = jqcVar.f;
        if (i3 != 0 && (i = jqcVar.e) != 0 && (fd2Var = mc5Var.x) != null) {
            fd2Var.a(i, i3, this.i0);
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
        mc5 mc5Var = this.t0;
        n43 n43Var = mc5Var.u0;
        Drawable drawable = mc5Var.v0;
        ic5 ic5Var = mc5Var.a;
        ImageReceiver imageReceiver = mc5Var.l0;
        fx0 fx0Var = mc5Var.O;
        jqc jqcVar = this.d;
        boolean z = jqcVar.c.P;
        TextPaint textPaint = this.k0;
        ed2 ed2Var = this.i0;
        od5 od5Var = this.j0;
        if (z && ((jqcVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !mc5Var.s0)) {
            f = 255.0f;
        } else {
            float f13 = mc5Var.k0;
            if (f13 != 1.0f) {
                float f14 = f13 + 0.10666667f;
                mc5Var.k0 = f14;
                if (f14 > 1.0f) {
                    mc5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (mc5Var.q0 != null) {
                canvas.save();
                float f15 = this.a0;
                canvas.scale(f15, f15, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (mc5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    mc5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(mc5Var.q0, (getMeasuredWidth() - mc5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - mc5Var.q0.getHeight()) / 2.0f, mc5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(mc5Var.k0);
                imageReceiver.h(canvas, null);
            }
            fd2 fd2Var = mc5Var.x;
            if (fd2Var == ed2Var.z) {
                if (mc5Var.b || !od5Var.b) {
                    float M = hl.M(48.0f);
                    textPaint.setAlpha(255);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (hl.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + hl.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (fx0Var.getVisibility() != 4) {
                    fx0Var.setVisibility(4);
                }
            } else if (fd2Var.b && fd2Var.a.self) {
                if (fx0Var.getVisibility() != 0) {
                    fx0Var.setVisibility(0);
                    fx0Var.setScaleX(1.0f);
                    fx0Var.setScaleY(1.0f);
                }
                if (mc5Var.y0) {
                    f3 = f2;
                } else {
                    f3 = od5Var.c;
                }
                int M2 = hl.M(33.0f);
                if (!mc5Var.r && !mc5Var.b) {
                    float f16 = M2;
                    float M3 = hl.M(10.0f);
                    float f17 = 1.0f - od5Var.c;
                    f4 = 400.0f;
                    if (!mc5Var.h && !mc5Var.f) {
                        f9 = f2;
                    } else {
                        f9 = od5Var.n;
                    }
                    i2 = (int) ((Math.max(f17, f9) * M3) + f16);
                } else {
                    f4 = 400.0f;
                    i2 = (int) ls2.i(hl.M(39.0f), od5Var.c, hl.M(10.0f), M2);
                }
                int measuredWidth = (getMeasuredWidth() - i2) / 2;
                boolean z2 = mc5Var.h;
                if (!z2 && !mc5Var.f) {
                    f5 = f2;
                } else {
                    f5 = od5Var.n;
                }
                if (mc5Var.b) {
                    f6 = f3;
                } else {
                    if (mc5Var.r) {
                        f3 = od5Var.c;
                    } else {
                        f3 = f5;
                    }
                    if (!z2 && !mc5Var.f) {
                        f6 = od5Var.c;
                    } else {
                        f6 = od5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - i2) / 2) - hl.M(28.0f);
                float f18 = f3;
                float M4 = hl.M(17.0f);
                float M5 = hl.M(74.0f);
                if (!mc5Var.b && !mc5Var.r) {
                    f7 = f2;
                } else {
                    f7 = od5Var.c;
                }
                int M6 = (int) ((hl.M(17.0f) * f6) + (measuredHeight - (((f7 * M5) + M4) * f18)));
                int i4 = M6 + i2;
                drawable.setBounds(measuredWidth, M6, measuredWidth + i2, i4);
                drawable.draw(canvas);
                float f19 = od5Var.c;
                if (f19 <= f2 && f5 <= f2) {
                    fx0Var.setAlpha(f2);
                    i3 = i4;
                } else {
                    float max = Math.max(f19, f5) * f18;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!mc5Var.r && !mc5Var.b) {
                        fx0Var.setAlpha(0.0f);
                    } else {
                        fx0Var.setAlpha((1.0f - f5) * max);
                    }
                    i3 = i4;
                    canvas.drawText(this.n0, (i2 / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), hl.M(32.0f) + i4, textPaint2);
                }
                fx0Var.setTranslationY(((hl.M(72.0f) + i3) + mc5Var.p0) - this.O);
                fx0Var.setTranslationX(((getMeasuredWidth() - fx0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (od5Var.c < 1.0f && f5 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(f8, f5)) * 255.0d));
                    canvas.save();
                    canvas.translate((i2 / 2.0f) + (measuredWidth - (hl.M(f4) / 2.0f)), hl.M(10.0f) + i3);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (fx0Var.getVisibility() != 4) {
                    fx0Var.setVisibility(4);
                }
                he1 he1Var = this.q0.j4;
                Paint paint2 = he1Var.c;
                Matrix matrix = he1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = he1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f20 = (((float) j2) / 500.0f) + he1Var.g;
                        he1Var.g = f20;
                        if (f20 > 4.0f) {
                            he1Var.g = 0.0f;
                            hk8 hk8Var = he1Var.p;
                            if (hk8Var != null) {
                                hk8Var.run();
                            }
                        }
                        he1Var.h = currentTimeMillis;
                    }
                } else {
                    he1Var.h = currentTimeMillis;
                }
                float f21 = he1Var.g;
                if (f21 <= 1.0f) {
                    int i5 = he1Var.f;
                    matrix.setTranslate((((i5 + (i << 1)) * f21) - he1Var.e) - mc5Var.getX(), 0.0f);
                    he1Var.b.setLocalMatrix(matrix);
                    he1Var.d.setLocalMatrix(matrix);
                    RectF rectF = hl.P;
                    rectF.set(ic5Var.P, ic5Var.O, ic5Var.getMeasuredWidth() - ic5Var.P, ic5Var.getMeasuredHeight() - ic5Var.O);
                    canvas.drawRect(rectF, he1Var.a);
                    if (he1Var.k) {
                        if (he1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f22 = ic5Var.b;
                        canvas.drawRoundRect(rectF, f22, f22, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = mc5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            mc5Var.x0.setScaleX(ic5Var.d.getScaleX());
            mc5Var.x0.setScaleY(ic5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.O) - hl.M(80.0f);
        if (mc5Var.x != ed2Var.z) {
            canvas.save();
            if ((mc5Var.b || mc5Var.r) && !lb5.u5 && !lb5.v5) {
                measuredHeight2 = uv6.B(1.0f, od5Var.a0, hl.M(90.0f) * od5Var.c, measuredHeight2);
            }
            f10 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(mc5Var.E);
            canvas.restore();
        } else {
            f10 = 0.0f;
        }
        boolean z3 = mc5Var.s0;
        float f23 = mc5Var.t0;
        if (!z3) {
            if (f23 != f10) {
                if (f23 != f10) {
                    float f24 = f23 - 0.064f;
                    mc5Var.t0 = f24;
                    if (f24 < f10) {
                        mc5Var.t0 = f10;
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
                mc5Var.t0 = f25;
                if (f25 > 1.0f) {
                    mc5Var.t0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f26 = mc5Var.t0;
        if (this.c0 != null) {
            float f27 = this.h0;
            float f28 = this.e0;
            f12 = (mc5Var.w0 * f28) + ((f11 - f28) * f27);
        } else {
            f12 = mc5Var.w0;
        }
        float f29 = f26 * f12;
        if (f29 > 0.0f) {
            float M7 = hl.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - M7) / 2.0f;
            if (mc5Var.x == ed2Var.z) {
                measuredHeight3 -= M7 / 2.5f;
            }
            RectF rectF2 = hl.P;
            float f30 = measuredHeight3 + M7;
            rectF2.set((int) measuredWidth2, (int) measuredHeight3, (int) (measuredWidth2 + M7), (int) f30);
            if (f29 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f29 * f), 31);
            } else {
                canvas.save();
            }
            n43Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            n43Var.draw(canvas);
            canvas.restore();
            float f31 = f29 * od5Var.c;
            if (f31 > 0.0f && mc5Var.x != ed2Var.z) {
                textPaint.setAlpha((int) (f31 * f));
                canvas.drawText(this.r0, (M7 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f30 + hl.M(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        mc5 mc5Var = this.t0;
        if (mc5Var.j0 && view == mc5Var.a.d) {
            canvas.save();
            float f = mc5Var.e0;
            canvas.scale(f, f, mc5Var.f0, mc5Var.g0);
            canvas.translate(mc5Var.h0, mc5Var.i0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        mc5 mc5Var = this.t0;
        ic5 ic5Var = mc5Var.a;
        ImageView imageView = mc5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            mc5Var.x0.getLayoutParams().width = ic5Var.d.getMeasuredWidth();
            mc5Var.x0.getLayoutParams().height = ic5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        mc5 mc5Var = this.t0;
        mc5Var.Q = true;
        mc5Var.invalidate();
        mc5Var.Q = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        fd2 fd2Var;
        mc5 mc5Var = this.t0;
        ic5 ic5Var = mc5Var.a;
        boolean z2 = mc5Var.w;
        jqc jqcVar = this.d;
        if (z2 && mc5Var.R && jqcVar.f != 0 && jqcVar.e != 0) {
            if (mc5Var.h) {
                ic5Var.b0 = (byte) 1;
            } else if (mc5Var.b) {
                ic5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                ic5Var.b0 = (byte) 0;
            } else if (mc5Var.x.b) {
                ic5Var.b0 = (byte) 1;
            } else {
                ic5Var.b0 = (byte) 2;
            }
            mc5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = jqcVar.f;
        if (i6 != 0 && (i5 = jqcVar.e) != 0 && (fd2Var = mc5Var.x) != null) {
            fd2Var.a(i5, i6, this.i0);
        }
    }

    @Override
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
