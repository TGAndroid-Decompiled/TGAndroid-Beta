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
public final class db5 extends apc {
    public float h0;
    public final dd2 i0;
    public final kc5 j0;
    public final TextPaint k0;
    public final StaticLayout l0;
    public final TextPaint m0;
    public final String n0;
    public final float o0;
    public final StaticLayout p0;
    public final ha5 q0;
    public final String r0;
    public final float s0;
    public final hb5 t0;

    public db5(hb5 hb5Var, Context context, dd2 dd2Var, kc5 kc5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, ha5 ha5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = hb5Var;
        this.i0 = dd2Var;
        this.j0 = kc5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = ha5Var;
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
        ed2 ed2Var;
        invalidate();
        hb5 hb5Var = this.t0;
        boolean z = hb5Var.s0;
        zoc zocVar = this.d;
        if (!z && zocVar.getAlpha() != 1.0f) {
            zocVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = hb5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (hb5Var.x0.getAlpha() > 1.0f ? 1 : (hb5Var.x0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = hb5Var.x0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new ln2(this, (byte) 28)).start();
            } else if (imageView2.getParent() != null) {
                hb5Var.a.removeView(hb5Var.x0);
            }
        }
        int i3 = zocVar.f;
        if (i3 != 0 && (i = zocVar.e) != 0 && (ed2Var = hb5Var.x) != null) {
            ed2Var.a(i, i3, this.i0);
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
        hb5 hb5Var = this.t0;
        l43 l43Var = hb5Var.u0;
        Drawable drawable = hb5Var.v0;
        db5 db5Var = hb5Var.a;
        ImageReceiver imageReceiver = hb5Var.l0;
        fx0 fx0Var = hb5Var.O;
        zoc zocVar = this.d;
        boolean z = zocVar.c.P;
        TextPaint textPaint = this.k0;
        dd2 dd2Var = this.i0;
        kc5 kc5Var = this.j0;
        if (z && ((zocVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !hb5Var.s0)) {
            f = 255.0f;
        } else {
            float f13 = hb5Var.k0;
            if (f13 != 1.0f) {
                float f14 = f13 + 0.10666667f;
                hb5Var.k0 = f14;
                if (f14 > 1.0f) {
                    hb5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (hb5Var.q0 != null) {
                canvas.save();
                float f15 = this.a0;
                canvas.scale(f15, f15, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (hb5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    hb5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(hb5Var.q0, (getMeasuredWidth() - hb5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - hb5Var.q0.getHeight()) / 2.0f, hb5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(hb5Var.k0);
                imageReceiver.h(canvas, null);
            }
            ed2 ed2Var = hb5Var.x;
            if (ed2Var == dd2Var.z) {
                if (hb5Var.b || !kc5Var.b) {
                    float M = gl.M(48.0f);
                    textPaint.setAlpha(255);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (gl.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + gl.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (fx0Var.getVisibility() != 4) {
                    fx0Var.setVisibility(4);
                }
            } else if (ed2Var.b && ed2Var.a.self) {
                if (fx0Var.getVisibility() != 0) {
                    fx0Var.setVisibility(0);
                    fx0Var.setScaleX(1.0f);
                    fx0Var.setScaleY(1.0f);
                }
                if (hb5Var.y0) {
                    f3 = f2;
                } else {
                    f3 = kc5Var.c;
                }
                int M2 = gl.M(33.0f);
                if (!hb5Var.r && !hb5Var.b) {
                    float f16 = M2;
                    float M3 = gl.M(10.0f);
                    float f17 = 1.0f - kc5Var.c;
                    f4 = 400.0f;
                    if (!hb5Var.h && !hb5Var.f) {
                        f9 = f2;
                    } else {
                        f9 = kc5Var.n;
                    }
                    i2 = (int) ((Math.max(f17, f9) * M3) + f16);
                } else {
                    f4 = 400.0f;
                    i2 = (int) ks2.i(gl.M(39.0f), kc5Var.c, gl.M(10.0f), M2);
                }
                int measuredWidth = (getMeasuredWidth() - i2) / 2;
                boolean z2 = hb5Var.h;
                if (!z2 && !hb5Var.f) {
                    f5 = f2;
                } else {
                    f5 = kc5Var.n;
                }
                if (hb5Var.b) {
                    f6 = f3;
                } else {
                    if (hb5Var.r) {
                        f3 = kc5Var.c;
                    } else {
                        f3 = f5;
                    }
                    if (!z2 && !hb5Var.f) {
                        f6 = kc5Var.c;
                    } else {
                        f6 = kc5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - i2) / 2) - gl.M(28.0f);
                float f18 = f3;
                float M4 = gl.M(17.0f);
                float M5 = gl.M(74.0f);
                if (!hb5Var.b && !hb5Var.r) {
                    f7 = f2;
                } else {
                    f7 = kc5Var.c;
                }
                int M6 = (int) ((gl.M(17.0f) * f6) + (measuredHeight - (((f7 * M5) + M4) * f18)));
                int i4 = M6 + i2;
                drawable.setBounds(measuredWidth, M6, measuredWidth + i2, i4);
                drawable.draw(canvas);
                float f19 = kc5Var.c;
                if (f19 <= f2 && f5 <= f2) {
                    fx0Var.setAlpha(f2);
                    i3 = i4;
                } else {
                    float max = Math.max(f19, f5) * f18;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!hb5Var.r && !hb5Var.b) {
                        fx0Var.setAlpha(0.0f);
                    } else {
                        fx0Var.setAlpha((1.0f - f5) * max);
                    }
                    i3 = i4;
                    canvas.drawText(this.n0, (i2 / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), gl.M(32.0f) + i4, textPaint2);
                }
                fx0Var.setTranslationY(((gl.M(72.0f) + i3) + hb5Var.p0) - this.O);
                fx0Var.setTranslationX(((getMeasuredWidth() - fx0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (kc5Var.c < 1.0f && f5 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(f8, f5)) * 255.0d));
                    canvas.save();
                    canvas.translate((i2 / 2.0f) + (measuredWidth - (gl.M(f4) / 2.0f)), gl.M(10.0f) + i3);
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
                            om8 om8Var = he1Var.p;
                            if (om8Var != null) {
                                om8Var.run();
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
                    matrix.setTranslate((((i5 + (i << 1)) * f21) - he1Var.e) - hb5Var.getX(), 0.0f);
                    he1Var.b.setLocalMatrix(matrix);
                    he1Var.d.setLocalMatrix(matrix);
                    RectF rectF = gl.P;
                    rectF.set(db5Var.P, db5Var.O, db5Var.getMeasuredWidth() - db5Var.P, db5Var.getMeasuredHeight() - db5Var.O);
                    canvas.drawRect(rectF, he1Var.a);
                    if (he1Var.k) {
                        if (he1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f22 = db5Var.b;
                        canvas.drawRoundRect(rectF, f22, f22, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = hb5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            hb5Var.x0.setScaleX(db5Var.d.getScaleX());
            hb5Var.x0.setScaleY(db5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.O) - gl.M(80.0f);
        if (hb5Var.x != dd2Var.z) {
            canvas.save();
            if ((hb5Var.b || hb5Var.r) && !ha5.u5 && !ha5.v5) {
                measuredHeight2 = uv6.B(1.0f, kc5Var.a0, gl.M(90.0f) * kc5Var.c, measuredHeight2);
            }
            f10 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(hb5Var.E);
            canvas.restore();
        } else {
            f10 = 0.0f;
        }
        boolean z3 = hb5Var.s0;
        float f23 = hb5Var.t0;
        if (!z3) {
            if (f23 != f10) {
                if (f23 != f10) {
                    float f24 = f23 - 0.064f;
                    hb5Var.t0 = f24;
                    if (f24 < f10) {
                        hb5Var.t0 = f10;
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
                hb5Var.t0 = f25;
                if (f25 > 1.0f) {
                    hb5Var.t0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f26 = hb5Var.t0;
        if (this.c0 != null) {
            float f27 = this.h0;
            float f28 = this.e0;
            f12 = (hb5Var.w0 * f28) + ((f11 - f28) * f27);
        } else {
            f12 = hb5Var.w0;
        }
        float f29 = f26 * f12;
        if (f29 > 0.0f) {
            float M7 = gl.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - M7) / 2.0f;
            if (hb5Var.x == dd2Var.z) {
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
            l43Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            l43Var.draw(canvas);
            canvas.restore();
            float f31 = f29 * kc5Var.c;
            if (f31 > 0.0f && hb5Var.x != dd2Var.z) {
                textPaint.setAlpha((int) (f31 * f));
                canvas.drawText(this.r0, (M7 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f30 + gl.M(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hb5 hb5Var = this.t0;
        if (hb5Var.j0 && view == hb5Var.a.d) {
            canvas.save();
            float f = hb5Var.e0;
            canvas.scale(f, f, hb5Var.f0, hb5Var.g0);
            canvas.translate(hb5Var.h0, hb5Var.i0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        hb5 hb5Var = this.t0;
        db5 db5Var = hb5Var.a;
        ImageView imageView = hb5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            hb5Var.x0.getLayoutParams().width = db5Var.d.getMeasuredWidth();
            hb5Var.x0.getLayoutParams().height = db5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        hb5 hb5Var = this.t0;
        hb5Var.Q = true;
        hb5Var.invalidate();
        hb5Var.Q = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ed2 ed2Var;
        hb5 hb5Var = this.t0;
        db5 db5Var = hb5Var.a;
        boolean z2 = hb5Var.w;
        zoc zocVar = this.d;
        if (z2 && hb5Var.R && zocVar.f != 0 && zocVar.e != 0) {
            if (hb5Var.h) {
                db5Var.b0 = (byte) 1;
            } else if (hb5Var.b) {
                db5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                db5Var.b0 = (byte) 0;
            } else if (hb5Var.x.b) {
                db5Var.b0 = (byte) 1;
            } else {
                db5Var.b0 = (byte) 2;
            }
            hb5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = zocVar.f;
        if (i6 != 0 && (i5 = zocVar.e) != 0 && (ed2Var = hb5Var.x) != null) {
            ed2Var.a(i5, i6, this.i0);
        }
    }

    @Override
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
