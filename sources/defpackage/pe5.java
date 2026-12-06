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
public final class pe5 extends guc {
    public float h0;
    public final qe2 i0;
    public final vf5 j0;
    public final TextPaint k0;
    public final StaticLayout l0;
    public final TextPaint m0;
    public final String n0;
    public final float o0;
    public final StaticLayout p0;
    public final td5 q0;
    public final String r0;
    public final float s0;
    public final te5 t0;

    public pe5(te5 te5Var, Context context, qe2 qe2Var, vf5 vf5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, td5 td5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = te5Var;
        this.i0 = qe2Var;
        this.j0 = vf5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = td5Var;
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
        re2 re2Var;
        invalidate();
        te5 te5Var = this.t0;
        boolean z = te5Var.s0;
        fuc fucVar = this.d;
        if (!z && fucVar.getAlpha() != 1.0f) {
            fucVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = te5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (te5Var.x0.getAlpha() > 1.0f ? 1 : (te5Var.x0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = te5Var.x0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new xw4(this, (byte) 4)).start();
            } else if (imageView2.getParent() != null) {
                te5Var.a.removeView(te5Var.x0);
            }
        }
        int i3 = fucVar.f;
        if (i3 != 0 && (i = fucVar.e) != 0 && (re2Var = te5Var.x) != null) {
            re2Var.a(i, i3, this.i0);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        int g;
        float f5;
        float f6;
        float f7;
        int i2;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        te5 te5Var = this.t0;
        f63 f63Var = te5Var.u0;
        Drawable drawable = te5Var.v0;
        pe5 pe5Var = te5Var.a;
        ImageReceiver imageReceiver = te5Var.l0;
        iy0 iy0Var = te5Var.O;
        fuc fucVar = this.d;
        boolean z = fucVar.c.P;
        TextPaint textPaint = this.k0;
        qe2 qe2Var = this.i0;
        vf5 vf5Var = this.j0;
        if (z && ((fucVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !te5Var.s0)) {
            f = 255.0f;
        } else {
            float f13 = te5Var.k0;
            if (f13 != 1.0f) {
                float f14 = f13 + 0.10666667f;
                te5Var.k0 = f14;
                if (f14 > 1.0f) {
                    te5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (te5Var.q0 != null) {
                canvas.save();
                float f15 = this.a0;
                canvas.scale(f15, f15, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (te5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    te5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(te5Var.q0, (getMeasuredWidth() - te5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - te5Var.q0.getHeight()) / 2.0f, te5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(te5Var.k0);
                imageReceiver.h(canvas, null);
            }
            re2 re2Var = te5Var.x;
            if (re2Var == qe2Var.z) {
                if (te5Var.b || !vf5Var.b) {
                    float M = ul.M(48.0f);
                    textPaint.setAlpha(255);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (ul.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + ul.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (iy0Var.getVisibility() != 4) {
                    iy0Var.setVisibility(4);
                }
            } else if (re2Var.b && re2Var.a.self) {
                if (iy0Var.getVisibility() != 0) {
                    iy0Var.setVisibility(0);
                    iy0Var.setScaleX(1.0f);
                    iy0Var.setScaleY(1.0f);
                }
                if (te5Var.y0) {
                    f3 = f2;
                } else {
                    f3 = vf5Var.c;
                }
                int M2 = ul.M(33.0f);
                if (!te5Var.r && !te5Var.b) {
                    float f16 = M2;
                    float M3 = ul.M(10.0f);
                    float f17 = 1.0f - vf5Var.c;
                    f4 = 400.0f;
                    if (!te5Var.h && !te5Var.f) {
                        f9 = f2;
                    } else {
                        f9 = vf5Var.n;
                    }
                    g = (int) ((Math.max(f17, f9) * M3) + f16);
                } else {
                    f4 = 400.0f;
                    g = (int) gu2.g(ul.M(39.0f), vf5Var.c, ul.M(10.0f), M2);
                }
                int measuredWidth = (getMeasuredWidth() - g) / 2;
                boolean z2 = te5Var.h;
                if (!z2 && !te5Var.f) {
                    f5 = f2;
                } else {
                    f5 = vf5Var.n;
                }
                if (te5Var.b) {
                    f6 = f3;
                } else {
                    if (te5Var.r) {
                        f3 = vf5Var.c;
                    } else {
                        f3 = f5;
                    }
                    if (!z2 && !te5Var.f) {
                        f6 = vf5Var.c;
                    } else {
                        f6 = vf5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - g) / 2) - ul.M(28.0f);
                float f18 = f3;
                float M4 = ul.M(17.0f);
                float M5 = ul.M(74.0f);
                if (!te5Var.b && !te5Var.r) {
                    f7 = f2;
                } else {
                    f7 = vf5Var.c;
                }
                int M6 = (int) ((ul.M(17.0f) * f6) + (measuredHeight - (((f7 * M5) + M4) * f18)));
                int i3 = M6 + g;
                drawable.setBounds(measuredWidth, M6, measuredWidth + g, i3);
                drawable.draw(canvas);
                float f19 = vf5Var.c;
                if (f19 <= f2 && f5 <= f2) {
                    iy0Var.setAlpha(f2);
                    i2 = i3;
                } else {
                    float max = Math.max(f19, f5) * f18;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!te5Var.r && !te5Var.b) {
                        iy0Var.setAlpha(0.0f);
                    } else {
                        iy0Var.setAlpha((1.0f - f5) * max);
                    }
                    i2 = i3;
                    canvas.drawText(this.n0, (g / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), ul.M(32.0f) + i3, textPaint2);
                }
                iy0Var.setTranslationY(((ul.M(72.0f) + i2) + te5Var.p0) - this.O);
                iy0Var.setTranslationX(((getMeasuredWidth() - iy0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (vf5Var.c < 1.0f && f5 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(f8, f5)) * 255.0d));
                    canvas.save();
                    canvas.translate((g / 2.0f) + (measuredWidth - (ul.M(f4) / 2.0f)), ul.M(10.0f) + i2);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (iy0Var.getVisibility() != 4) {
                    iy0Var.setVisibility(4);
                }
                mf1 mf1Var = this.q0.f4;
                Paint paint2 = mf1Var.c;
                Matrix matrix = mf1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = mf1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f20 = (((float) j2) / 500.0f) + mf1Var.g;
                        mf1Var.g = f20;
                        if (f20 > 4.0f) {
                            mf1Var.g = 0.0f;
                            dk8 dk8Var = mf1Var.p;
                            if (dk8Var != null) {
                                dk8Var.run();
                            }
                        }
                        mf1Var.h = currentTimeMillis;
                    }
                } else {
                    mf1Var.h = currentTimeMillis;
                }
                float f21 = mf1Var.g;
                if (f21 <= 1.0f) {
                    int i4 = mf1Var.f;
                    matrix.setTranslate((((i4 + (i << 1)) * f21) - mf1Var.e) - te5Var.getX(), 0.0f);
                    mf1Var.b.setLocalMatrix(matrix);
                    mf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = ul.P;
                    rectF.set(pe5Var.P, pe5Var.O, pe5Var.getMeasuredWidth() - pe5Var.P, pe5Var.getMeasuredHeight() - pe5Var.O);
                    canvas.drawRect(rectF, mf1Var.a);
                    if (mf1Var.k) {
                        if (mf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f22 = pe5Var.b;
                        canvas.drawRoundRect(rectF, f22, f22, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = te5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            te5Var.x0.setScaleX(pe5Var.d.getScaleX());
            te5Var.x0.setScaleY(pe5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.O) - ul.M(80.0f);
        if (te5Var.x != qe2Var.z) {
            canvas.save();
            if ((te5Var.b || te5Var.r) && !td5.q5 && !td5.r5) {
                measuredHeight2 = ez6.B(1.0f, vf5Var.a0, ul.M(90.0f) * vf5Var.c, measuredHeight2);
            }
            f10 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(te5Var.E);
            canvas.restore();
        } else {
            f10 = 0.0f;
        }
        boolean z3 = te5Var.s0;
        float f23 = te5Var.t0;
        if (!z3) {
            if (f23 != f10) {
                if (f23 != f10) {
                    float f24 = f23 - 0.064f;
                    te5Var.t0 = f24;
                    if (f24 < f10) {
                        te5Var.t0 = f10;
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
                te5Var.t0 = f25;
                if (f25 > 1.0f) {
                    te5Var.t0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f26 = te5Var.t0;
        if (this.c0 != null) {
            float f27 = this.h0;
            float f28 = this.e0;
            f12 = (te5Var.w0 * f28) + ((f11 - f28) * f27);
        } else {
            f12 = te5Var.w0;
        }
        float f29 = f26 * f12;
        if (f29 > 0.0f) {
            float M7 = ul.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - M7) / 2.0f;
            if (te5Var.x == qe2Var.z) {
                measuredHeight3 -= M7 / 2.5f;
            }
            RectF rectF2 = ul.P;
            float f30 = measuredHeight3 + M7;
            rectF2.set((int) measuredWidth2, (int) measuredHeight3, (int) (measuredWidth2 + M7), (int) f30);
            if (f29 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f29 * f), 31);
            } else {
                canvas.save();
            }
            f63Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            f63Var.draw(canvas);
            canvas.restore();
            float f31 = f29 * vf5Var.c;
            if (f31 > 0.0f && te5Var.x != qe2Var.z) {
                textPaint.setAlpha((int) (f31 * f));
                canvas.drawText(this.r0, (M7 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f30 + ul.M(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        te5 te5Var = this.t0;
        if (te5Var.j0 && view == te5Var.a.d) {
            canvas.save();
            float f = te5Var.e0;
            canvas.scale(f, f, te5Var.f0, te5Var.g0);
            canvas.translate(te5Var.h0, te5Var.i0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        te5 te5Var = this.t0;
        pe5 pe5Var = te5Var.a;
        ImageView imageView = te5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            te5Var.x0.getLayoutParams().width = pe5Var.d.getMeasuredWidth();
            te5Var.x0.getLayoutParams().height = pe5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        te5 te5Var = this.t0;
        te5Var.Q = true;
        te5Var.invalidate();
        te5Var.Q = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        re2 re2Var;
        te5 te5Var = this.t0;
        pe5 pe5Var = te5Var.a;
        boolean z2 = te5Var.w;
        fuc fucVar = this.d;
        if (z2 && te5Var.R && fucVar.f != 0 && fucVar.e != 0) {
            if (te5Var.h) {
                pe5Var.b0 = (byte) 1;
            } else if (te5Var.b) {
                pe5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                pe5Var.b0 = (byte) 0;
            } else if (te5Var.x.b) {
                pe5Var.b0 = (byte) 1;
            } else {
                pe5Var.b0 = (byte) 2;
            }
            te5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = fucVar.f;
        if (i6 != 0 && (i5 = fucVar.e) != 0 && (re2Var = te5Var.x) != null) {
            re2Var.a(i5, i6, this.i0);
        }
    }

    @Override
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
