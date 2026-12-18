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
public final class nl5 extends e7d {
    public float k0;
    public final bg2 l0;
    public final sm5 m0;
    public final TextPaint n0;
    public final StaticLayout o0;
    public final TextPaint p0;
    public final String q0;
    public final float r0;
    public final StaticLayout s0;
    public final rk5 t0;
    public final String u0;
    public final float v0;
    public final rl5 w0;

    public nl5(rl5 rl5Var, Context context, bg2 bg2Var, sm5 sm5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, rk5 rk5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.w0 = rl5Var;
        this.l0 = bg2Var;
        this.m0 = sm5Var;
        this.n0 = textPaint;
        this.o0 = staticLayout;
        this.p0 = textPaint2;
        this.q0 = str;
        this.r0 = f;
        this.s0 = staticLayout2;
        this.t0 = rk5Var;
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
        cg2 cg2Var;
        invalidate();
        rl5 rl5Var = this.w0;
        boolean z = rl5Var.v0;
        d7d d7dVar = this.d;
        if (!z && d7dVar.getAlpha() != 1.0f) {
            d7dVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = rl5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (rl5Var.A0.getAlpha() > 1.0f ? 1 : (rl5Var.A0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = rl5Var.A0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new g15(this, (byte) 8)).start();
            } else if (imageView2.getParent() != null) {
                rl5Var.a.removeView(rl5Var.A0);
            }
        }
        int i3 = d7dVar.f;
        if (i3 != 0 && (i = d7dVar.e) != 0 && (cg2Var = rl5Var.x) != null) {
            cg2Var.a(i, i3, this.l0);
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
        rl5 rl5Var = this.w0;
        a83 a83Var = rl5Var.x0;
        Drawable drawable = rl5Var.y0;
        nl5 nl5Var = rl5Var.a;
        ImageReceiver imageReceiver = rl5Var.o0;
        bz0 bz0Var = rl5Var.R;
        d7d d7dVar = this.d;
        boolean z = d7dVar.c.S;
        TextPaint textPaint = this.n0;
        bg2 bg2Var = this.l0;
        sm5 sm5Var = this.m0;
        if (z && ((d7dVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !rl5Var.v0)) {
            f = 255.0f;
        } else {
            float f13 = rl5Var.n0;
            if (f13 != 1.0f) {
                float f14 = f13 + 0.10666667f;
                rl5Var.n0 = f14;
                if (f14 > 1.0f) {
                    rl5Var.n0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (rl5Var.t0 != null) {
                canvas.save();
                float f15 = this.d0;
                canvas.scale(f15, f15, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (rl5Var.u0 == null) {
                    Paint paint = new Paint(1);
                    rl5Var.u0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(rl5Var.t0, (getMeasuredWidth() - rl5Var.t0.getWidth()) / 2.0f, (getMeasuredHeight() - rl5Var.t0.getHeight()) / 2.0f, rl5Var.u0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.h0(this.S, this.R, getMeasuredWidth() - (this.S * 2.0f), getMeasuredHeight() - (this.R * 2.0f));
                imageReceiver.setAlpha(rl5Var.n0);
                imageReceiver.g(canvas);
            }
            cg2 cg2Var = rl5Var.x;
            if (cg2Var == bg2Var.z) {
                if (rl5Var.b || !sm5Var.b) {
                    float M = cm.M(48.0f);
                    textPaint.setAlpha(255);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (cm.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + cm.M(10.0f));
                    this.o0.draw(canvas);
                    canvas.restore();
                }
                if (bz0Var.getVisibility() != 4) {
                    bz0Var.setVisibility(4);
                }
            } else if (cg2Var.b && cg2Var.a.self) {
                if (bz0Var.getVisibility() != 0) {
                    bz0Var.setVisibility(0);
                    bz0Var.setScaleX(1.0f);
                    bz0Var.setScaleY(1.0f);
                }
                if (rl5Var.B0) {
                    f3 = f2;
                } else {
                    f3 = sm5Var.c;
                }
                int M2 = cm.M(33.0f);
                if (!rl5Var.r && !rl5Var.b) {
                    float f16 = M2;
                    float M3 = cm.M(10.0f);
                    float f17 = 1.0f - sm5Var.c;
                    f4 = 400.0f;
                    if (!rl5Var.h && !rl5Var.f) {
                        f9 = f2;
                    } else {
                        f9 = sm5Var.n;
                    }
                    i2 = (int) ((Math.max(f17, f9) * M3) + f16);
                } else {
                    f4 = 400.0f;
                    i2 = (int) xv2.i(cm.M(39.0f), sm5Var.c, cm.M(10.0f), M2);
                }
                int measuredWidth = (getMeasuredWidth() - i2) / 2;
                boolean z2 = rl5Var.h;
                if (!z2 && !rl5Var.f) {
                    f5 = f2;
                } else {
                    f5 = sm5Var.n;
                }
                if (rl5Var.b) {
                    f6 = f3;
                } else {
                    if (rl5Var.r) {
                        f3 = sm5Var.c;
                    } else {
                        f3 = f5;
                    }
                    if (!z2 && !rl5Var.f) {
                        f6 = sm5Var.c;
                    } else {
                        f6 = sm5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - i2) / 2) - cm.M(28.0f);
                float f18 = f3;
                float M4 = cm.M(17.0f);
                float M5 = cm.M(74.0f);
                if (!rl5Var.b && !rl5Var.r) {
                    f7 = f2;
                } else {
                    f7 = sm5Var.c;
                }
                int M6 = (int) ((cm.M(17.0f) * f6) + (measuredHeight - (((f7 * M5) + M4) * f18)));
                int i4 = M6 + i2;
                drawable.setBounds(measuredWidth, M6, measuredWidth + i2, i4);
                drawable.draw(canvas);
                float f19 = sm5Var.c;
                if (f19 <= f2 && f5 <= f2) {
                    bz0Var.setAlpha(f2);
                    i3 = i4;
                } else {
                    float max = Math.max(f19, f5) * f18;
                    TextPaint textPaint2 = this.p0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!rl5Var.r && !rl5Var.b) {
                        bz0Var.setAlpha(0.0f);
                    } else {
                        bz0Var.setAlpha((1.0f - f5) * max);
                    }
                    i3 = i4;
                    canvas.drawText(this.q0, (i2 / 2.0f) + (measuredWidth - (this.r0 / 2.0f)), cm.M(32.0f) + i4, textPaint2);
                }
                bz0Var.setTranslationY(((cm.M(72.0f) + i3) + rl5Var.s0) - this.R);
                bz0Var.setTranslationX(((getMeasuredWidth() - bz0Var.getMeasuredWidth()) / 2.0f) - this.S);
                if (sm5Var.c < 1.0f && f5 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(f8, f5)) * 255.0d));
                    canvas.save();
                    canvas.translate((i2 / 2.0f) + (measuredWidth - (cm.M(f4) / 2.0f)), cm.M(10.0f) + i3);
                    this.s0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (bz0Var.getVisibility() != 4) {
                    bz0Var.setVisibility(4);
                }
                lg1 lg1Var = this.t0.i4;
                Paint paint2 = lg1Var.c;
                Matrix matrix = lg1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = lg1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f20 = (((float) j2) / 500.0f) + lg1Var.g;
                        lg1Var.g = f20;
                        if (f20 > 4.0f) {
                            lg1Var.g = 0.0f;
                            a09 a09Var = lg1Var.p;
                            if (a09Var != null) {
                                a09Var.run();
                            }
                        }
                        lg1Var.h = currentTimeMillis;
                    }
                } else {
                    lg1Var.h = currentTimeMillis;
                }
                float f21 = lg1Var.g;
                if (f21 <= 1.0f) {
                    int i5 = lg1Var.f;
                    matrix.setTranslate((((i5 + (i << 1)) * f21) - lg1Var.e) - rl5Var.getX(), 0.0f);
                    lg1Var.b.setLocalMatrix(matrix);
                    lg1Var.d.setLocalMatrix(matrix);
                    RectF rectF = cm.P;
                    rectF.set(nl5Var.S, nl5Var.R, nl5Var.getMeasuredWidth() - nl5Var.S, nl5Var.getMeasuredHeight() - nl5Var.R);
                    canvas.drawRect(rectF, lg1Var.a);
                    if (lg1Var.k) {
                        if (lg1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f22 = nl5Var.b;
                        canvas.drawRoundRect(rectF, f22, f22, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = rl5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            rl5Var.A0.setScaleX(nl5Var.d.getScaleX());
            rl5Var.A0.setScaleY(nl5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.R) - cm.M(80.0f);
        if (rl5Var.x != bg2Var.z) {
            canvas.save();
            if ((rl5Var.b || rl5Var.r) && !rk5.t5 && !rk5.u5) {
                measuredHeight2 = le9.e(1.0f, sm5Var.d0, cm.M(90.0f) * sm5Var.c, measuredHeight2);
            }
            f10 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(rl5Var.H);
            canvas.restore();
        } else {
            f10 = 0.0f;
        }
        boolean z3 = rl5Var.v0;
        float f23 = rl5Var.w0;
        if (!z3) {
            if (f23 != f10) {
                if (f23 != f10) {
                    float f24 = f23 - 0.064f;
                    rl5Var.w0 = f24;
                    if (f24 < f10) {
                        rl5Var.w0 = f10;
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
                rl5Var.w0 = f25;
                if (f25 > 1.0f) {
                    rl5Var.w0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f26 = rl5Var.w0;
        if (this.f0 != null) {
            float f27 = this.k0;
            float f28 = this.h0;
            f12 = (rl5Var.z0 * f28) + ((f11 - f28) * f27);
        } else {
            f12 = rl5Var.z0;
        }
        float f29 = f26 * f12;
        if (f29 > 0.0f) {
            float M7 = cm.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - M7) / 2.0f;
            if (rl5Var.x == bg2Var.z) {
                measuredHeight3 -= M7 / 2.5f;
            }
            RectF rectF2 = cm.P;
            float f30 = measuredHeight3 + M7;
            rectF2.set((int) measuredWidth2, (int) measuredHeight3, (int) (measuredWidth2 + M7), (int) f30);
            if (f29 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f29 * f), 31);
            } else {
                canvas.save();
            }
            a83Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            a83Var.draw(canvas);
            canvas.restore();
            float f31 = f29 * sm5Var.c;
            if (f31 > 0.0f && rl5Var.x != bg2Var.z) {
                textPaint.setAlpha((int) (f31 * f));
                canvas.drawText(this.u0, (M7 / 2.0f) + (measuredWidth2 - (this.v0 / 2.0f)), f30 + cm.M(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rl5 rl5Var = this.w0;
        if (rl5Var.m0 && view == rl5Var.a.d) {
            canvas.save();
            float f = rl5Var.h0;
            canvas.scale(f, f, rl5Var.i0, rl5Var.j0);
            canvas.translate(rl5Var.k0, rl5Var.l0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        rl5 rl5Var = this.w0;
        nl5 nl5Var = rl5Var.a;
        ImageView imageView = rl5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            rl5Var.A0.getLayoutParams().width = nl5Var.d.getMeasuredWidth();
            rl5Var.A0.getLayoutParams().height = nl5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        rl5 rl5Var = this.w0;
        rl5Var.T = true;
        rl5Var.invalidate();
        rl5Var.T = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        cg2 cg2Var;
        rl5 rl5Var = this.w0;
        nl5 nl5Var = rl5Var.a;
        boolean z2 = rl5Var.w;
        d7d d7dVar = this.d;
        if (z2 && rl5Var.U && d7dVar.f != 0 && d7dVar.e != 0) {
            if (rl5Var.h) {
                nl5Var.e0 = (byte) 1;
            } else if (rl5Var.b) {
                nl5Var.e0 = (byte) 1;
            } else if (this.m0.b) {
                nl5Var.e0 = (byte) 0;
            } else if (rl5Var.x.b) {
                nl5Var.e0 = (byte) 1;
            } else {
                nl5Var.e0 = (byte) 2;
            }
            rl5Var.U = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = d7dVar.f;
        if (i6 != 0 && (i5 = d7dVar.e) != 0 && (cg2Var = rl5Var.x) != null) {
            cg2Var.a(i5, i6, this.l0);
        }
    }

    @Override
    public final void requestLayout() {
        this.w0.requestLayout();
        super.requestLayout();
    }
}
