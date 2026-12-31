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
public final class me5 extends hvf {
    public float k0;
    public final ed2 l0;
    public final jf5 m0;
    public final TextPaint n0;
    public final StaticLayout o0;
    public final TextPaint p0;
    public final String q0;
    public final float r0;
    public final StaticLayout s0;
    public final rd5 t0;
    public final String u0;
    public final float v0;
    public final qe5 w0;

    public me5(qe5 qe5Var, Context context, ed2 ed2Var, jf5 jf5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, rd5 rd5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.w0 = qe5Var;
        this.l0 = ed2Var;
        this.m0 = jf5Var;
        this.n0 = textPaint;
        this.o0 = staticLayout;
        this.p0 = textPaint2;
        this.q0 = str;
        this.r0 = f;
        this.s0 = staticLayout2;
        this.t0 = rd5Var;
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
        fd2 fd2Var;
        invalidate();
        qe5 qe5Var = this.w0;
        boolean z = qe5Var.v0;
        gvf gvfVar = this.d;
        if (!z && gvfVar.getAlpha() != 1.0f) {
            gvfVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = qe5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (qe5Var.A0.getAlpha() > 1.0f ? 1 : (qe5Var.A0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = qe5Var.A0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new qg4(this, (byte) 11)).start();
            } else if (imageView2.getParent() != null) {
                qe5Var.a.removeView(qe5Var.A0);
            }
        }
        int i3 = gvfVar.f;
        if (i3 != 0 && (i = gvfVar.e) != 0 && (fd2Var = qe5Var.x) != null) {
            fd2Var.a(i, i3, this.l0);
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
        qe5 qe5Var = this.w0;
        l43 l43Var = qe5Var.x0;
        Drawable drawable = qe5Var.y0;
        me5 me5Var = qe5Var.a;
        ImageReceiver imageReceiver = qe5Var.o0;
        ky0 ky0Var = qe5Var.R;
        gvf gvfVar = this.d;
        boolean z = gvfVar.c.S;
        TextPaint textPaint = this.n0;
        ed2 ed2Var = this.l0;
        jf5 jf5Var = this.m0;
        if (z && ((gvfVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !qe5Var.v0)) {
            f = 255.0f;
        } else {
            float f13 = qe5Var.n0;
            if (f13 != 1.0f) {
                float f14 = f13 + 0.10666667f;
                qe5Var.n0 = f14;
                if (f14 > 1.0f) {
                    qe5Var.n0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (qe5Var.t0 != null) {
                canvas.save();
                float f15 = this.d0;
                canvas.scale(f15, f15, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (qe5Var.u0 == null) {
                    Paint paint = new Paint(1);
                    qe5Var.u0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(qe5Var.t0, (getMeasuredWidth() - qe5Var.t0.getWidth()) / 2.0f, (getMeasuredHeight() - qe5Var.t0.getHeight()) / 2.0f, qe5Var.u0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.g0(this.S, this.R, getMeasuredWidth() - (this.S * 2.0f), getMeasuredHeight() - (this.R * 2.0f));
                imageReceiver.setAlpha(qe5Var.n0);
                imageReceiver.g(canvas);
            }
            fd2 fd2Var = qe5Var.x;
            if (fd2Var == ed2Var.z) {
                if (qe5Var.b || !jf5Var.b) {
                    float M = pm.M(48.0f);
                    textPaint.setAlpha(255);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (pm.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + pm.M(10.0f));
                    this.o0.draw(canvas);
                    canvas.restore();
                }
                if (ky0Var.getVisibility() != 4) {
                    ky0Var.setVisibility(4);
                }
            } else if (fd2Var.b && fd2Var.a.self) {
                if (ky0Var.getVisibility() != 0) {
                    ky0Var.setVisibility(0);
                    ky0Var.setScaleX(1.0f);
                    ky0Var.setScaleY(1.0f);
                }
                if (qe5Var.B0) {
                    f3 = f2;
                } else {
                    f3 = jf5Var.c;
                }
                int M2 = pm.M(33.0f);
                if (!qe5Var.r && !qe5Var.b) {
                    float f16 = M2;
                    float M3 = pm.M(10.0f);
                    float f17 = 1.0f - jf5Var.c;
                    f4 = 400.0f;
                    if (!qe5Var.h && !qe5Var.f) {
                        f9 = f2;
                    } else {
                        f9 = jf5Var.n;
                    }
                    i2 = (int) ((Math.max(f17, f9) * M3) + f16);
                } else {
                    f4 = 400.0f;
                    i2 = (int) os2.i(pm.M(39.0f), jf5Var.c, pm.M(10.0f), M2);
                }
                int measuredWidth = (getMeasuredWidth() - i2) / 2;
                boolean z2 = qe5Var.h;
                if (!z2 && !qe5Var.f) {
                    f5 = f2;
                } else {
                    f5 = jf5Var.n;
                }
                if (qe5Var.b) {
                    f6 = f3;
                } else {
                    if (qe5Var.r) {
                        f3 = jf5Var.c;
                    } else {
                        f3 = f5;
                    }
                    if (!z2 && !qe5Var.f) {
                        f6 = jf5Var.c;
                    } else {
                        f6 = jf5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - i2) / 2) - pm.M(28.0f);
                float f18 = f3;
                float M4 = pm.M(17.0f);
                float M5 = pm.M(74.0f);
                if (!qe5Var.b && !qe5Var.r) {
                    f7 = f2;
                } else {
                    f7 = jf5Var.c;
                }
                int M6 = (int) ((pm.M(17.0f) * f6) + (measuredHeight - (((f7 * M5) + M4) * f18)));
                int i4 = M6 + i2;
                drawable.setBounds(measuredWidth, M6, measuredWidth + i2, i4);
                drawable.draw(canvas);
                float f19 = jf5Var.c;
                if (f19 <= f2 && f5 <= f2) {
                    ky0Var.setAlpha(f2);
                    i3 = i4;
                } else {
                    float max = Math.max(f19, f5) * f18;
                    TextPaint textPaint2 = this.p0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!qe5Var.r && !qe5Var.b) {
                        ky0Var.setAlpha(0.0f);
                    } else {
                        ky0Var.setAlpha((1.0f - f5) * max);
                    }
                    i3 = i4;
                    canvas.drawText(this.q0, (i2 / 2.0f) + (measuredWidth - (this.r0 / 2.0f)), pm.M(32.0f) + i4, textPaint2);
                }
                ky0Var.setTranslationY(((pm.M(72.0f) + i3) + qe5Var.s0) - this.R);
                ky0Var.setTranslationX(((getMeasuredWidth() - ky0Var.getMeasuredWidth()) / 2.0f) - this.S);
                if (jf5Var.c < 1.0f && f5 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(f8, f5)) * 255.0d));
                    canvas.save();
                    canvas.translate((i2 / 2.0f) + (measuredWidth - (pm.M(f4) / 2.0f)), pm.M(10.0f) + i3);
                    this.s0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (ky0Var.getVisibility() != 4) {
                    ky0Var.setVisibility(4);
                }
                gf1 gf1Var = this.t0.i4;
                Paint paint2 = gf1Var.c;
                Matrix matrix = gf1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = gf1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f20 = (((float) j2) / 500.0f) + gf1Var.g;
                        gf1Var.g = f20;
                        if (f20 > 4.0f) {
                            gf1Var.g = 0.0f;
                            up8 up8Var = gf1Var.p;
                            if (up8Var != null) {
                                up8Var.run();
                            }
                        }
                        gf1Var.h = currentTimeMillis;
                    }
                } else {
                    gf1Var.h = currentTimeMillis;
                }
                float f21 = gf1Var.g;
                if (f21 <= 1.0f) {
                    int i5 = gf1Var.f;
                    matrix.setTranslate((((i5 + (i << 1)) * f21) - gf1Var.e) - qe5Var.getX(), 0.0f);
                    gf1Var.b.setLocalMatrix(matrix);
                    gf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = pm.P;
                    rectF.set(me5Var.S, me5Var.R, me5Var.getMeasuredWidth() - me5Var.S, me5Var.getMeasuredHeight() - me5Var.R);
                    canvas.drawRect(rectF, gf1Var.a);
                    if (gf1Var.k) {
                        if (gf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f22 = me5Var.b;
                        canvas.drawRoundRect(rectF, f22, f22, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = qe5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            qe5Var.A0.setScaleX(me5Var.d.getScaleX());
            qe5Var.A0.setScaleY(me5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.R) - pm.M(80.0f);
        if (qe5Var.x != ed2Var.z) {
            canvas.save();
            if ((qe5Var.b || qe5Var.r) && !rd5.t5 && !rd5.u5) {
                measuredHeight2 = dd8.u(1.0f, jf5Var.d0, pm.M(90.0f) * jf5Var.c, measuredHeight2);
            }
            f10 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(qe5Var.H);
            canvas.restore();
        } else {
            f10 = 0.0f;
        }
        boolean z3 = qe5Var.v0;
        float f23 = qe5Var.w0;
        if (!z3) {
            if (f23 != f10) {
                if (f23 != f10) {
                    float f24 = f23 - 0.064f;
                    qe5Var.w0 = f24;
                    if (f24 < f10) {
                        qe5Var.w0 = f10;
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
                qe5Var.w0 = f25;
                if (f25 > 1.0f) {
                    qe5Var.w0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f26 = qe5Var.w0;
        if (this.f0 != null) {
            float f27 = this.k0;
            float f28 = this.h0;
            f12 = (qe5Var.z0 * f28) + ((f11 - f28) * f27);
        } else {
            f12 = qe5Var.z0;
        }
        float f29 = f26 * f12;
        if (f29 > 0.0f) {
            float M7 = pm.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - M7) / 2.0f;
            if (qe5Var.x == ed2Var.z) {
                measuredHeight3 -= M7 / 2.5f;
            }
            RectF rectF2 = pm.P;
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
            float f31 = f29 * jf5Var.c;
            if (f31 > 0.0f && qe5Var.x != ed2Var.z) {
                textPaint.setAlpha((int) (f31 * f));
                canvas.drawText(this.u0, (M7 / 2.0f) + (measuredWidth2 - (this.v0 / 2.0f)), f30 + pm.M(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qe5 qe5Var = this.w0;
        if (qe5Var.m0 && view == qe5Var.a.d) {
            canvas.save();
            float f = qe5Var.h0;
            canvas.scale(f, f, qe5Var.i0, qe5Var.j0);
            canvas.translate(qe5Var.k0, qe5Var.l0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        qe5 qe5Var = this.w0;
        me5 me5Var = qe5Var.a;
        ImageView imageView = qe5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            qe5Var.A0.getLayoutParams().width = me5Var.d.getMeasuredWidth();
            qe5Var.A0.getLayoutParams().height = me5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        qe5 qe5Var = this.w0;
        qe5Var.T = true;
        qe5Var.invalidate();
        qe5Var.T = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        fd2 fd2Var;
        qe5 qe5Var = this.w0;
        me5 me5Var = qe5Var.a;
        boolean z2 = qe5Var.w;
        gvf gvfVar = this.d;
        if (z2 && qe5Var.U && gvfVar.f != 0 && gvfVar.e != 0) {
            if (qe5Var.h) {
                me5Var.e0 = (byte) 1;
            } else if (qe5Var.b) {
                me5Var.e0 = (byte) 1;
            } else if (this.m0.b) {
                me5Var.e0 = (byte) 0;
            } else if (qe5Var.x.b) {
                me5Var.e0 = (byte) 1;
            } else {
                me5Var.e0 = (byte) 2;
            }
            qe5Var.U = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = gvfVar.f;
        if (i6 != 0 && (i5 = gvfVar.e) != 0 && (fd2Var = qe5Var.x) != null) {
            fd2Var.a(i5, i6, this.l0);
        }
    }

    @Override
    public final void requestLayout() {
        this.w0.requestLayout();
        super.requestLayout();
    }
}
