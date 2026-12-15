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
public final class sg5 extends twc {
    public float h0;
    public final ze2 i0;
    public final xh5 j0;
    public final TextPaint k0;
    public final StaticLayout l0;
    public final TextPaint m0;
    public final String n0;
    public final float o0;
    public final StaticLayout p0;
    public final vf5 q0;
    public final String r0;
    public final float s0;
    public final wg5 t0;

    public sg5(wg5 wg5Var, Context context, ze2 ze2Var, xh5 xh5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, vf5 vf5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = wg5Var;
        this.i0 = ze2Var;
        this.j0 = xh5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = vf5Var;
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
        af2 af2Var;
        invalidate();
        wg5 wg5Var = this.t0;
        boolean z = wg5Var.s0;
        swc swcVar = this.d;
        if (!z && swcVar.getAlpha() != 1.0f) {
            swcVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = wg5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (wg5Var.x0.getAlpha() > 1.0f ? 1 : (wg5Var.x0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = wg5Var.x0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new qx4(this, (byte) 7)).start();
            } else if (imageView2.getParent() != null) {
                wg5Var.a.removeView(wg5Var.x0);
            }
        }
        int i3 = swcVar.f;
        if (i3 != 0 && (i = swcVar.e) != 0 && (af2Var = wg5Var.x) != null) {
            af2Var.a(i, i3, this.i0);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        int f5;
        float f6;
        float f7;
        float f8;
        int i2;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        wg5 wg5Var = this.t0;
        x63 x63Var = wg5Var.u0;
        Drawable drawable = wg5Var.v0;
        sg5 sg5Var = wg5Var.a;
        ImageReceiver imageReceiver = wg5Var.l0;
        ny0 ny0Var = wg5Var.O;
        swc swcVar = this.d;
        boolean z = swcVar.c.P;
        TextPaint textPaint = this.k0;
        ze2 ze2Var = this.i0;
        xh5 xh5Var = this.j0;
        if (z && ((swcVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !wg5Var.s0)) {
            f = 255.0f;
        } else {
            float f14 = wg5Var.k0;
            if (f14 != 1.0f) {
                float f15 = f14 + 0.10666667f;
                wg5Var.k0 = f15;
                if (f15 > 1.0f) {
                    wg5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (wg5Var.q0 != null) {
                canvas.save();
                float f16 = this.a0;
                canvas.scale(f16, f16, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (wg5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    wg5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(wg5Var.q0, (getMeasuredWidth() - wg5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - wg5Var.q0.getHeight()) / 2.0f, wg5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(wg5Var.k0);
                imageReceiver.h(canvas, null);
            }
            af2 af2Var = wg5Var.x;
            if (af2Var == ze2Var.z) {
                if (wg5Var.b || !xh5Var.b) {
                    float M = bm.M(48.0f);
                    textPaint.setAlpha(255);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (bm.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + bm.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (ny0Var.getVisibility() != 4) {
                    ny0Var.setVisibility(4);
                }
            } else if (af2Var.b && af2Var.a.self) {
                if (ny0Var.getVisibility() != 0) {
                    ny0Var.setVisibility(0);
                    ny0Var.setScaleX(1.0f);
                    ny0Var.setScaleY(1.0f);
                }
                if (wg5Var.y0) {
                    f3 = f2;
                } else {
                    f3 = xh5Var.c;
                }
                int M2 = bm.M(33.0f);
                if (!wg5Var.r && !wg5Var.b) {
                    float f17 = M2;
                    float M3 = bm.M(10.0f);
                    float f18 = 1.0f - xh5Var.c;
                    f4 = 400.0f;
                    if (!wg5Var.h && !wg5Var.f) {
                        f10 = f2;
                    } else {
                        f10 = xh5Var.n;
                    }
                    f5 = (int) ((Math.max(f18, f10) * M3) + f17);
                } else {
                    f4 = 400.0f;
                    f5 = (int) zu2.f(bm.M(39.0f), xh5Var.c, bm.M(10.0f), M2);
                }
                int measuredWidth = (getMeasuredWidth() - f5) / 2;
                boolean z2 = wg5Var.h;
                if (!z2 && !wg5Var.f) {
                    f6 = f2;
                } else {
                    f6 = xh5Var.n;
                }
                if (wg5Var.b) {
                    f7 = f3;
                } else {
                    if (wg5Var.r) {
                        f3 = xh5Var.c;
                    } else {
                        f3 = f6;
                    }
                    if (!z2 && !wg5Var.f) {
                        f7 = xh5Var.c;
                    } else {
                        f7 = xh5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - f5) / 2) - bm.M(28.0f);
                float f19 = f3;
                float M4 = bm.M(17.0f);
                float M5 = bm.M(74.0f);
                if (!wg5Var.b && !wg5Var.r) {
                    f8 = f2;
                } else {
                    f8 = xh5Var.c;
                }
                int M6 = (int) ((bm.M(17.0f) * f7) + (measuredHeight - (((f8 * M5) + M4) * f19)));
                int i3 = M6 + f5;
                drawable.setBounds(measuredWidth, M6, measuredWidth + f5, i3);
                drawable.draw(canvas);
                float f20 = xh5Var.c;
                if (f20 <= f2 && f6 <= f2) {
                    ny0Var.setAlpha(f2);
                    i2 = i3;
                } else {
                    float max = Math.max(f20, f6) * f19;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!wg5Var.r && !wg5Var.b) {
                        ny0Var.setAlpha(0.0f);
                    } else {
                        ny0Var.setAlpha((1.0f - f6) * max);
                    }
                    i2 = i3;
                    canvas.drawText(this.n0, (f5 / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), bm.M(32.0f) + i3, textPaint2);
                }
                ny0Var.setTranslationY(((bm.M(72.0f) + i2) + wg5Var.p0) - this.O);
                ny0Var.setTranslationX(((getMeasuredWidth() - ny0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (xh5Var.c < 1.0f && f6 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(f9, f6)) * 255.0d));
                    canvas.save();
                    canvas.translate((f5 / 2.0f) + (measuredWidth - (bm.M(f4) / 2.0f)), bm.M(10.0f) + i2);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (ny0Var.getVisibility() != 4) {
                    ny0Var.setVisibility(4);
                }
                tf1 tf1Var = this.q0.f4;
                Paint paint2 = tf1Var.c;
                Matrix matrix = tf1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = tf1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f21 = (((float) j2) / 500.0f) + tf1Var.g;
                        tf1Var.g = f21;
                        if (f21 > 4.0f) {
                            tf1Var.g = 0.0f;
                            hl8 hl8Var = tf1Var.p;
                            if (hl8Var != null) {
                                hl8Var.run();
                            }
                        }
                        tf1Var.h = currentTimeMillis;
                    }
                } else {
                    tf1Var.h = currentTimeMillis;
                }
                float f22 = tf1Var.g;
                if (f22 <= 1.0f) {
                    int i4 = tf1Var.f;
                    matrix.setTranslate((((i4 + (i << 1)) * f22) - tf1Var.e) - wg5Var.getX(), 0.0f);
                    tf1Var.b.setLocalMatrix(matrix);
                    tf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = bm.P;
                    rectF.set(sg5Var.P, sg5Var.O, sg5Var.getMeasuredWidth() - sg5Var.P, sg5Var.getMeasuredHeight() - sg5Var.O);
                    canvas.drawRect(rectF, tf1Var.a);
                    if (tf1Var.k) {
                        if (tf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f23 = sg5Var.b;
                        canvas.drawRoundRect(rectF, f23, f23, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = wg5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            wg5Var.x0.setScaleX(sg5Var.d.getScaleX());
            wg5Var.x0.setScaleY(sg5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.O) - bm.M(80.0f);
        if (wg5Var.x != ze2Var.z) {
            canvas.save();
            if ((wg5Var.b || wg5Var.r) && !vf5.q5 && !vf5.r5) {
                measuredHeight2 = e37.z(1.0f, xh5Var.a0, bm.M(90.0f) * xh5Var.c, measuredHeight2);
            }
            f11 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(wg5Var.E);
            canvas.restore();
        } else {
            f11 = 0.0f;
        }
        boolean z3 = wg5Var.s0;
        float f24 = wg5Var.t0;
        if (!z3) {
            if (f24 != f11) {
                if (f24 != f11) {
                    float f25 = f24 - 0.064f;
                    wg5Var.t0 = f25;
                    if (f25 < f11) {
                        wg5Var.t0 = f11;
                    } else {
                        invalidate();
                    }
                }
                f12 = 1.0f;
            } else {
                return;
            }
        } else {
            f12 = 1.0f;
            if (f24 != 1.0f) {
                float f26 = f24 + 0.064f;
                wg5Var.t0 = f26;
                if (f26 > 1.0f) {
                    wg5Var.t0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f27 = wg5Var.t0;
        if (this.c0 != null) {
            float f28 = this.h0;
            float f29 = this.e0;
            f13 = (wg5Var.w0 * f29) + ((f12 - f29) * f28);
        } else {
            f13 = wg5Var.w0;
        }
        float f30 = f27 * f13;
        if (f30 > 0.0f) {
            float M7 = bm.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - M7) / 2.0f;
            if (wg5Var.x == ze2Var.z) {
                measuredHeight3 -= M7 / 2.5f;
            }
            RectF rectF2 = bm.P;
            float f31 = measuredHeight3 + M7;
            rectF2.set((int) measuredWidth2, (int) measuredHeight3, (int) (measuredWidth2 + M7), (int) f31);
            if (f30 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f30 * f), 31);
            } else {
                canvas.save();
            }
            x63Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            x63Var.draw(canvas);
            canvas.restore();
            float f32 = f30 * xh5Var.c;
            if (f32 > 0.0f && wg5Var.x != ze2Var.z) {
                textPaint.setAlpha((int) (f32 * f));
                canvas.drawText(this.r0, (M7 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f31 + bm.M(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wg5 wg5Var = this.t0;
        if (wg5Var.j0 && view == wg5Var.a.d) {
            canvas.save();
            float f = wg5Var.e0;
            canvas.scale(f, f, wg5Var.f0, wg5Var.g0);
            canvas.translate(wg5Var.h0, wg5Var.i0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        wg5 wg5Var = this.t0;
        sg5 sg5Var = wg5Var.a;
        ImageView imageView = wg5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            wg5Var.x0.getLayoutParams().width = sg5Var.d.getMeasuredWidth();
            wg5Var.x0.getLayoutParams().height = sg5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        wg5 wg5Var = this.t0;
        wg5Var.Q = true;
        wg5Var.invalidate();
        wg5Var.Q = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        af2 af2Var;
        wg5 wg5Var = this.t0;
        sg5 sg5Var = wg5Var.a;
        boolean z2 = wg5Var.w;
        swc swcVar = this.d;
        if (z2 && wg5Var.R && swcVar.f != 0 && swcVar.e != 0) {
            if (wg5Var.h) {
                sg5Var.b0 = (byte) 1;
            } else if (wg5Var.b) {
                sg5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                sg5Var.b0 = (byte) 0;
            } else if (wg5Var.x.b) {
                sg5Var.b0 = (byte) 1;
            } else {
                sg5Var.b0 = (byte) 2;
            }
            wg5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = swcVar.f;
        if (i6 != 0 && (i5 = swcVar.e) != 0 && (af2Var = wg5Var.x) != null) {
            af2Var.a(i5, i6, this.i0);
        }
    }

    @Override
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
