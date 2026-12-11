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
public final class uf5 extends puc {
    public float h0;
    public final te2 i0;
    public final zg5 j0;
    public final TextPaint k0;
    public final StaticLayout l0;
    public final TextPaint m0;
    public final String n0;
    public final float o0;
    public final StaticLayout p0;
    public final xe5 q0;
    public final String r0;
    public final float s0;
    public final yf5 t0;

    public uf5(yf5 yf5Var, Context context, te2 te2Var, zg5 zg5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, xe5 xe5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = yf5Var;
        this.i0 = te2Var;
        this.j0 = zg5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = xe5Var;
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
        ue2 ue2Var;
        invalidate();
        yf5 yf5Var = this.t0;
        boolean z = yf5Var.s0;
        ouc oucVar = this.d;
        if (!z && oucVar.getAlpha() != 1.0f) {
            oucVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = yf5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (yf5Var.x0.getAlpha() > 1.0f ? 1 : (yf5Var.x0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = yf5Var.x0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new ax4(this, (byte) 6)).start();
            } else if (imageView2.getParent() != null) {
                yf5Var.a.removeView(yf5Var.x0);
            }
        }
        int i3 = oucVar.f;
        if (i3 != 0 && (i = oucVar.e) != 0 && (ue2Var = yf5Var.x) != null) {
            ue2Var.a(i, i3, this.i0);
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
        yf5 yf5Var = this.t0;
        j63 j63Var = yf5Var.u0;
        Drawable drawable = yf5Var.v0;
        uf5 uf5Var = yf5Var.a;
        ImageReceiver imageReceiver = yf5Var.l0;
        ny0 ny0Var = yf5Var.O;
        ouc oucVar = this.d;
        boolean z = oucVar.c.P;
        TextPaint textPaint = this.k0;
        te2 te2Var = this.i0;
        zg5 zg5Var = this.j0;
        if (z && ((oucVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !yf5Var.s0)) {
            f = 255.0f;
        } else {
            float f13 = yf5Var.k0;
            if (f13 != 1.0f) {
                float f14 = f13 + 0.10666667f;
                yf5Var.k0 = f14;
                if (f14 > 1.0f) {
                    yf5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (yf5Var.q0 != null) {
                canvas.save();
                float f15 = this.a0;
                canvas.scale(f15, f15, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (yf5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    yf5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(yf5Var.q0, (getMeasuredWidth() - yf5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - yf5Var.q0.getHeight()) / 2.0f, yf5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(yf5Var.k0);
                imageReceiver.h(canvas, null);
            }
            ue2 ue2Var = yf5Var.x;
            if (ue2Var == te2Var.z) {
                if (yf5Var.b || !zg5Var.b) {
                    float M = am.M(48.0f);
                    textPaint.setAlpha(255);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (am.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + am.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (ny0Var.getVisibility() != 4) {
                    ny0Var.setVisibility(4);
                }
            } else if (ue2Var.b && ue2Var.a.self) {
                if (ny0Var.getVisibility() != 0) {
                    ny0Var.setVisibility(0);
                    ny0Var.setScaleX(1.0f);
                    ny0Var.setScaleY(1.0f);
                }
                if (yf5Var.y0) {
                    f3 = f2;
                } else {
                    f3 = zg5Var.c;
                }
                int M2 = am.M(33.0f);
                if (!yf5Var.r && !yf5Var.b) {
                    float f16 = M2;
                    float M3 = am.M(10.0f);
                    float f17 = 1.0f - zg5Var.c;
                    f4 = 400.0f;
                    if (!yf5Var.h && !yf5Var.f) {
                        f9 = f2;
                    } else {
                        f9 = zg5Var.n;
                    }
                    g = (int) ((Math.max(f17, f9) * M3) + f16);
                } else {
                    f4 = 400.0f;
                    g = (int) ku2.g(am.M(39.0f), zg5Var.c, am.M(10.0f), M2);
                }
                int measuredWidth = (getMeasuredWidth() - g) / 2;
                boolean z2 = yf5Var.h;
                if (!z2 && !yf5Var.f) {
                    f5 = f2;
                } else {
                    f5 = zg5Var.n;
                }
                if (yf5Var.b) {
                    f6 = f3;
                } else {
                    if (yf5Var.r) {
                        f3 = zg5Var.c;
                    } else {
                        f3 = f5;
                    }
                    if (!z2 && !yf5Var.f) {
                        f6 = zg5Var.c;
                    } else {
                        f6 = zg5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - g) / 2) - am.M(28.0f);
                float f18 = f3;
                float M4 = am.M(17.0f);
                float M5 = am.M(74.0f);
                if (!yf5Var.b && !yf5Var.r) {
                    f7 = f2;
                } else {
                    f7 = zg5Var.c;
                }
                int M6 = (int) ((am.M(17.0f) * f6) + (measuredHeight - (((f7 * M5) + M4) * f18)));
                int i3 = M6 + g;
                drawable.setBounds(measuredWidth, M6, measuredWidth + g, i3);
                drawable.draw(canvas);
                float f19 = zg5Var.c;
                if (f19 <= f2 && f5 <= f2) {
                    ny0Var.setAlpha(f2);
                    i2 = i3;
                } else {
                    float max = Math.max(f19, f5) * f18;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!yf5Var.r && !yf5Var.b) {
                        ny0Var.setAlpha(0.0f);
                    } else {
                        ny0Var.setAlpha((1.0f - f5) * max);
                    }
                    i2 = i3;
                    canvas.drawText(this.n0, (g / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), am.M(32.0f) + i3, textPaint2);
                }
                ny0Var.setTranslationY(((am.M(72.0f) + i2) + yf5Var.p0) - this.O);
                ny0Var.setTranslationX(((getMeasuredWidth() - ny0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (zg5Var.c < 1.0f && f5 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(f8, f5)) * 255.0d));
                    canvas.save();
                    canvas.translate((g / 2.0f) + (measuredWidth - (am.M(f4) / 2.0f)), am.M(10.0f) + i2);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (ny0Var.getVisibility() != 4) {
                    ny0Var.setVisibility(4);
                }
                pf1 pf1Var = this.q0.f4;
                Paint paint2 = pf1Var.c;
                Matrix matrix = pf1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = pf1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f20 = (((float) j2) / 500.0f) + pf1Var.g;
                        pf1Var.g = f20;
                        if (f20 > 4.0f) {
                            pf1Var.g = 0.0f;
                            ok8 ok8Var = pf1Var.p;
                            if (ok8Var != null) {
                                ok8Var.run();
                            }
                        }
                        pf1Var.h = currentTimeMillis;
                    }
                } else {
                    pf1Var.h = currentTimeMillis;
                }
                float f21 = pf1Var.g;
                if (f21 <= 1.0f) {
                    int i4 = pf1Var.f;
                    matrix.setTranslate((((i4 + (i << 1)) * f21) - pf1Var.e) - yf5Var.getX(), 0.0f);
                    pf1Var.b.setLocalMatrix(matrix);
                    pf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = am.P;
                    rectF.set(uf5Var.P, uf5Var.O, uf5Var.getMeasuredWidth() - uf5Var.P, uf5Var.getMeasuredHeight() - uf5Var.O);
                    canvas.drawRect(rectF, pf1Var.a);
                    if (pf1Var.k) {
                        if (pf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f22 = uf5Var.b;
                        canvas.drawRoundRect(rectF, f22, f22, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = yf5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            yf5Var.x0.setScaleX(uf5Var.d.getScaleX());
            yf5Var.x0.setScaleY(uf5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.O) - am.M(80.0f);
        if (yf5Var.x != te2Var.z) {
            canvas.save();
            if ((yf5Var.b || yf5Var.r) && !xe5.q5 && !xe5.r5) {
                measuredHeight2 = xz6.B(1.0f, zg5Var.a0, am.M(90.0f) * zg5Var.c, measuredHeight2);
            }
            f10 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(yf5Var.E);
            canvas.restore();
        } else {
            f10 = 0.0f;
        }
        boolean z3 = yf5Var.s0;
        float f23 = yf5Var.t0;
        if (!z3) {
            if (f23 != f10) {
                if (f23 != f10) {
                    float f24 = f23 - 0.064f;
                    yf5Var.t0 = f24;
                    if (f24 < f10) {
                        yf5Var.t0 = f10;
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
                yf5Var.t0 = f25;
                if (f25 > 1.0f) {
                    yf5Var.t0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f26 = yf5Var.t0;
        if (this.c0 != null) {
            float f27 = this.h0;
            float f28 = this.e0;
            f12 = (yf5Var.w0 * f28) + ((f11 - f28) * f27);
        } else {
            f12 = yf5Var.w0;
        }
        float f29 = f26 * f12;
        if (f29 > 0.0f) {
            float M7 = am.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - M7) / 2.0f;
            if (yf5Var.x == te2Var.z) {
                measuredHeight3 -= M7 / 2.5f;
            }
            RectF rectF2 = am.P;
            float f30 = measuredHeight3 + M7;
            rectF2.set((int) measuredWidth2, (int) measuredHeight3, (int) (measuredWidth2 + M7), (int) f30);
            if (f29 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f29 * f), 31);
            } else {
                canvas.save();
            }
            j63Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            j63Var.draw(canvas);
            canvas.restore();
            float f31 = f29 * zg5Var.c;
            if (f31 > 0.0f && yf5Var.x != te2Var.z) {
                textPaint.setAlpha((int) (f31 * f));
                canvas.drawText(this.r0, (M7 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f30 + am.M(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yf5 yf5Var = this.t0;
        if (yf5Var.j0 && view == yf5Var.a.d) {
            canvas.save();
            float f = yf5Var.e0;
            canvas.scale(f, f, yf5Var.f0, yf5Var.g0);
            canvas.translate(yf5Var.h0, yf5Var.i0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        yf5 yf5Var = this.t0;
        uf5 uf5Var = yf5Var.a;
        ImageView imageView = yf5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            yf5Var.x0.getLayoutParams().width = uf5Var.d.getMeasuredWidth();
            yf5Var.x0.getLayoutParams().height = uf5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        yf5 yf5Var = this.t0;
        yf5Var.Q = true;
        yf5Var.invalidate();
        yf5Var.Q = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ue2 ue2Var;
        yf5 yf5Var = this.t0;
        uf5 uf5Var = yf5Var.a;
        boolean z2 = yf5Var.w;
        ouc oucVar = this.d;
        if (z2 && yf5Var.R && oucVar.f != 0 && oucVar.e != 0) {
            if (yf5Var.h) {
                uf5Var.b0 = (byte) 1;
            } else if (yf5Var.b) {
                uf5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                uf5Var.b0 = (byte) 0;
            } else if (yf5Var.x.b) {
                uf5Var.b0 = (byte) 1;
            } else {
                uf5Var.b0 = (byte) 2;
            }
            yf5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = oucVar.f;
        if (i6 != 0 && (i5 = oucVar.e) != 0 && (ue2Var = yf5Var.x) != null) {
            ue2Var.a(i5, i6, this.i0);
        }
    }

    @Override
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
