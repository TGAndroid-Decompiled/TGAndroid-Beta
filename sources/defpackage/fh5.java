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
public final class fh5 extends c0d {
    public float h0;
    public final ze2 i0;
    public final ki5 j0;
    public final TextPaint k0;
    public final StaticLayout l0;
    public final TextPaint m0;
    public final String n0;
    public final float o0;
    public final StaticLayout p0;
    public final jg5 q0;
    public final String r0;
    public final float s0;
    public final jh5 t0;

    public fh5(jh5 jh5Var, Context context, ze2 ze2Var, ki5 ki5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, jg5 jg5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = jh5Var;
        this.i0 = ze2Var;
        this.j0 = ki5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = jg5Var;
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
        jh5 jh5Var = this.t0;
        boolean z = jh5Var.s0;
        b0d b0dVar = this.d;
        if (!z && b0dVar.getAlpha() != 1.0f) {
            b0dVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = jh5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (jh5Var.x0.getAlpha() > 1.0f ? 1 : (jh5Var.x0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = jh5Var.x0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new xx4(this, (byte) 7)).start();
            } else if (imageView2.getParent() != null) {
                jh5Var.a.removeView(jh5Var.x0);
            }
        }
        int i3 = b0dVar.f;
        if (i3 != 0 && (i = b0dVar.e) != 0 && (af2Var = jh5Var.x) != null) {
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
        jh5 jh5Var = this.t0;
        s63 s63Var = jh5Var.u0;
        Drawable drawable = jh5Var.v0;
        fh5 fh5Var = jh5Var.a;
        ImageReceiver imageReceiver = jh5Var.l0;
        jy0 jy0Var = jh5Var.O;
        b0d b0dVar = this.d;
        boolean z = b0dVar.c.P;
        TextPaint textPaint = this.k0;
        ze2 ze2Var = this.i0;
        ki5 ki5Var = this.j0;
        if (z && ((b0dVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !jh5Var.s0)) {
            f = 255.0f;
        } else {
            float f14 = jh5Var.k0;
            if (f14 != 1.0f) {
                float f15 = f14 + 0.10666667f;
                jh5Var.k0 = f15;
                if (f15 > 1.0f) {
                    jh5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (jh5Var.q0 != null) {
                canvas.save();
                float f16 = this.a0;
                canvas.scale(f16, f16, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (jh5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    jh5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(jh5Var.q0, (getMeasuredWidth() - jh5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - jh5Var.q0.getHeight()) / 2.0f, jh5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.g0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(jh5Var.k0);
                imageReceiver.g(canvas);
            }
            af2 af2Var = jh5Var.x;
            if (af2Var == ze2Var.z) {
                if (jh5Var.b || !ki5Var.b) {
                    float M = bm.M(48.0f);
                    textPaint.setAlpha(255);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (bm.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + bm.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (jy0Var.getVisibility() != 4) {
                    jy0Var.setVisibility(4);
                }
            } else if (af2Var.b && af2Var.a.self) {
                if (jy0Var.getVisibility() != 0) {
                    jy0Var.setVisibility(0);
                    jy0Var.setScaleX(1.0f);
                    jy0Var.setScaleY(1.0f);
                }
                if (jh5Var.y0) {
                    f3 = f2;
                } else {
                    f3 = ki5Var.c;
                }
                int M2 = bm.M(33.0f);
                if (!jh5Var.r && !jh5Var.b) {
                    float f17 = M2;
                    float M3 = bm.M(10.0f);
                    float f18 = 1.0f - ki5Var.c;
                    f4 = 400.0f;
                    if (!jh5Var.h && !jh5Var.f) {
                        f10 = f2;
                    } else {
                        f10 = ki5Var.n;
                    }
                    f5 = (int) ((Math.max(f18, f10) * M3) + f17);
                } else {
                    f4 = 400.0f;
                    f5 = (int) xu2.f(bm.M(39.0f), ki5Var.c, bm.M(10.0f), M2);
                }
                int measuredWidth = (getMeasuredWidth() - f5) / 2;
                boolean z2 = jh5Var.h;
                if (!z2 && !jh5Var.f) {
                    f6 = f2;
                } else {
                    f6 = ki5Var.n;
                }
                if (jh5Var.b) {
                    f7 = f3;
                } else {
                    if (jh5Var.r) {
                        f3 = ki5Var.c;
                    } else {
                        f3 = f6;
                    }
                    if (!z2 && !jh5Var.f) {
                        f7 = ki5Var.c;
                    } else {
                        f7 = ki5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - f5) / 2) - bm.M(28.0f);
                float f19 = f3;
                float M4 = bm.M(17.0f);
                float M5 = bm.M(74.0f);
                if (!jh5Var.b && !jh5Var.r) {
                    f8 = f2;
                } else {
                    f8 = ki5Var.c;
                }
                int M6 = (int) ((bm.M(17.0f) * f7) + (measuredHeight - (((f8 * M5) + M4) * f19)));
                int i3 = M6 + f5;
                drawable.setBounds(measuredWidth, M6, measuredWidth + f5, i3);
                drawable.draw(canvas);
                float f20 = ki5Var.c;
                if (f20 <= f2 && f6 <= f2) {
                    jy0Var.setAlpha(f2);
                    i2 = i3;
                } else {
                    float max = Math.max(f20, f6) * f19;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!jh5Var.r && !jh5Var.b) {
                        jy0Var.setAlpha(0.0f);
                    } else {
                        jy0Var.setAlpha((1.0f - f6) * max);
                    }
                    i2 = i3;
                    canvas.drawText(this.n0, (f5 / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), bm.M(32.0f) + i3, textPaint2);
                }
                jy0Var.setTranslationY(((bm.M(72.0f) + i2) + jh5Var.p0) - this.O);
                jy0Var.setTranslationX(((getMeasuredWidth() - jy0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (ki5Var.c < 1.0f && f6 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(f9, f6)) * 255.0d));
                    canvas.save();
                    canvas.translate((f5 / 2.0f) + (measuredWidth - (bm.M(f4) / 2.0f)), bm.M(10.0f) + i2);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (jy0Var.getVisibility() != 4) {
                    jy0Var.setVisibility(4);
                }
                qf1 qf1Var = this.q0.f4;
                Paint paint2 = qf1Var.c;
                Matrix matrix = qf1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = qf1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f21 = (((float) j2) / 500.0f) + qf1Var.g;
                        qf1Var.g = f21;
                        if (f21 > 4.0f) {
                            qf1Var.g = 0.0f;
                            zu8 zu8Var = qf1Var.p;
                            if (zu8Var != null) {
                                zu8Var.run();
                            }
                        }
                        qf1Var.h = currentTimeMillis;
                    }
                } else {
                    qf1Var.h = currentTimeMillis;
                }
                float f22 = qf1Var.g;
                if (f22 <= 1.0f) {
                    int i4 = qf1Var.f;
                    matrix.setTranslate((((i4 + (i << 1)) * f22) - qf1Var.e) - jh5Var.getX(), 0.0f);
                    qf1Var.b.setLocalMatrix(matrix);
                    qf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = bm.P;
                    rectF.set(fh5Var.P, fh5Var.O, fh5Var.getMeasuredWidth() - fh5Var.P, fh5Var.getMeasuredHeight() - fh5Var.O);
                    canvas.drawRect(rectF, qf1Var.a);
                    if (qf1Var.k) {
                        if (qf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f23 = fh5Var.b;
                        canvas.drawRoundRect(rectF, f23, f23, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = jh5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            jh5Var.x0.setScaleX(fh5Var.d.getScaleX());
            jh5Var.x0.setScaleY(fh5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.O) - bm.M(80.0f);
        if (jh5Var.x != ze2Var.z) {
            canvas.save();
            if ((jh5Var.b || jh5Var.r) && !jg5.q5 && !jg5.r5) {
                measuredHeight2 = j47.z(1.0f, ki5Var.a0, bm.M(90.0f) * ki5Var.c, measuredHeight2);
            }
            f11 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(jh5Var.E);
            canvas.restore();
        } else {
            f11 = 0.0f;
        }
        boolean z3 = jh5Var.s0;
        float f24 = jh5Var.t0;
        if (!z3) {
            if (f24 != f11) {
                if (f24 != f11) {
                    float f25 = f24 - 0.064f;
                    jh5Var.t0 = f25;
                    if (f25 < f11) {
                        jh5Var.t0 = f11;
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
                jh5Var.t0 = f26;
                if (f26 > 1.0f) {
                    jh5Var.t0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f27 = jh5Var.t0;
        if (this.c0 != null) {
            float f28 = this.h0;
            float f29 = this.e0;
            f13 = (jh5Var.w0 * f29) + ((f12 - f29) * f28);
        } else {
            f13 = jh5Var.w0;
        }
        float f30 = f27 * f13;
        if (f30 > 0.0f) {
            float M7 = bm.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - M7) / 2.0f;
            if (jh5Var.x == ze2Var.z) {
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
            s63Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            s63Var.draw(canvas);
            canvas.restore();
            float f32 = f30 * ki5Var.c;
            if (f32 > 0.0f && jh5Var.x != ze2Var.z) {
                textPaint.setAlpha((int) (f32 * f));
                canvas.drawText(this.r0, (M7 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f31 + bm.M(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jh5 jh5Var = this.t0;
        if (jh5Var.j0 && view == jh5Var.a.d) {
            canvas.save();
            float f = jh5Var.e0;
            canvas.scale(f, f, jh5Var.f0, jh5Var.g0);
            canvas.translate(jh5Var.h0, jh5Var.i0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        jh5 jh5Var = this.t0;
        fh5 fh5Var = jh5Var.a;
        ImageView imageView = jh5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            jh5Var.x0.getLayoutParams().width = fh5Var.d.getMeasuredWidth();
            jh5Var.x0.getLayoutParams().height = fh5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        jh5 jh5Var = this.t0;
        jh5Var.Q = true;
        jh5Var.invalidate();
        jh5Var.Q = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        af2 af2Var;
        jh5 jh5Var = this.t0;
        fh5 fh5Var = jh5Var.a;
        boolean z2 = jh5Var.w;
        b0d b0dVar = this.d;
        if (z2 && jh5Var.R && b0dVar.f != 0 && b0dVar.e != 0) {
            if (jh5Var.h) {
                fh5Var.b0 = (byte) 1;
            } else if (jh5Var.b) {
                fh5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                fh5Var.b0 = (byte) 0;
            } else if (jh5Var.x.b) {
                fh5Var.b0 = (byte) 1;
            } else {
                fh5Var.b0 = (byte) 2;
            }
            jh5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = b0dVar.f;
        if (i6 != 0 && (i5 = b0dVar.e) != 0 && (af2Var = jh5Var.x) != null) {
            af2Var.a(i5, i6, this.i0);
        }
    }

    @Override
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
