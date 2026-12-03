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
public final class ae5 extends jsc {
    public float h0;
    public final le2 i0;
    public final gf5 j0;
    public final TextPaint k0;
    public final StaticLayout l0;
    public final TextPaint m0;
    public final String n0;
    public final float o0;
    public final StaticLayout p0;
    public final dd5 q0;
    public final String r0;
    public final float s0;
    public final ee5 t0;

    public ae5(ee5 ee5Var, Context context, le2 le2Var, gf5 gf5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, dd5 dd5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = ee5Var;
        this.i0 = le2Var;
        this.j0 = gf5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = dd5Var;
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
        me2 me2Var;
        invalidate();
        ee5 ee5Var = this.t0;
        boolean z = ee5Var.s0;
        isc iscVar = this.d;
        if (!z && iscVar.getAlpha() != 1.0f) {
            iscVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = ee5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (ee5Var.x0.getAlpha() > 1.0f ? 1 : (ee5Var.x0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = ee5Var.x0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new zd5(this, (byte) 0)).start();
            } else if (imageView2.getParent() != null) {
                ee5Var.a.removeView(ee5Var.x0);
            }
        }
        int i3 = iscVar.f;
        if (i3 != 0 && (i = iscVar.e) != 0 && (me2Var = ee5Var.x) != null) {
            me2Var.a(i, i3, this.i0);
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
        ee5 ee5Var = this.t0;
        b63 b63Var = ee5Var.u0;
        Drawable drawable = ee5Var.v0;
        ae5 ae5Var = ee5Var.a;
        ImageReceiver imageReceiver = ee5Var.l0;
        cy0 cy0Var = ee5Var.O;
        isc iscVar = this.d;
        boolean z = iscVar.c.P;
        TextPaint textPaint = this.k0;
        le2 le2Var = this.i0;
        gf5 gf5Var = this.j0;
        if (z && ((iscVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !ee5Var.s0)) {
            f = 255.0f;
        } else {
            float f13 = ee5Var.k0;
            if (f13 != 1.0f) {
                float f14 = f13 + 0.10666667f;
                ee5Var.k0 = f14;
                if (f14 > 1.0f) {
                    ee5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (ee5Var.q0 != null) {
                canvas.save();
                float f15 = this.a0;
                canvas.scale(f15, f15, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (ee5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    ee5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(ee5Var.q0, (getMeasuredWidth() - ee5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - ee5Var.q0.getHeight()) / 2.0f, ee5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(ee5Var.k0);
                imageReceiver.h(canvas, null);
            }
            me2 me2Var = ee5Var.x;
            if (me2Var == le2Var.z) {
                if (ee5Var.b || !gf5Var.b) {
                    float M = ol.M(48.0f);
                    textPaint.setAlpha(255);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (ol.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + ol.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (cy0Var.getVisibility() != 4) {
                    cy0Var.setVisibility(4);
                }
            } else if (me2Var.b && me2Var.a.self) {
                if (cy0Var.getVisibility() != 0) {
                    cy0Var.setVisibility(0);
                    cy0Var.setScaleX(1.0f);
                    cy0Var.setScaleY(1.0f);
                }
                if (ee5Var.y0) {
                    f3 = f2;
                } else {
                    f3 = gf5Var.c;
                }
                int M2 = ol.M(33.0f);
                if (!ee5Var.r && !ee5Var.b) {
                    float f16 = M2;
                    float M3 = ol.M(10.0f);
                    float f17 = 1.0f - gf5Var.c;
                    f4 = 400.0f;
                    if (!ee5Var.h && !ee5Var.f) {
                        f9 = f2;
                    } else {
                        f9 = gf5Var.n;
                    }
                    i2 = (int) ((Math.max(f17, f9) * M3) + f16);
                } else {
                    f4 = 400.0f;
                    i2 = (int) wt2.i(ol.M(39.0f), gf5Var.c, ol.M(10.0f), M2);
                }
                int measuredWidth = (getMeasuredWidth() - i2) / 2;
                boolean z2 = ee5Var.h;
                if (!z2 && !ee5Var.f) {
                    f5 = f2;
                } else {
                    f5 = gf5Var.n;
                }
                if (ee5Var.b) {
                    f6 = f3;
                } else {
                    if (ee5Var.r) {
                        f3 = gf5Var.c;
                    } else {
                        f3 = f5;
                    }
                    if (!z2 && !ee5Var.f) {
                        f6 = gf5Var.c;
                    } else {
                        f6 = gf5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - i2) / 2) - ol.M(28.0f);
                float f18 = f3;
                float M4 = ol.M(17.0f);
                float M5 = ol.M(74.0f);
                if (!ee5Var.b && !ee5Var.r) {
                    f7 = f2;
                } else {
                    f7 = gf5Var.c;
                }
                int M6 = (int) ((ol.M(17.0f) * f6) + (measuredHeight - (((f7 * M5) + M4) * f18)));
                int i4 = M6 + i2;
                drawable.setBounds(measuredWidth, M6, measuredWidth + i2, i4);
                drawable.draw(canvas);
                float f19 = gf5Var.c;
                if (f19 <= f2 && f5 <= f2) {
                    cy0Var.setAlpha(f2);
                    i3 = i4;
                } else {
                    float max = Math.max(f19, f5) * f18;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!ee5Var.r && !ee5Var.b) {
                        cy0Var.setAlpha(0.0f);
                    } else {
                        cy0Var.setAlpha((1.0f - f5) * max);
                    }
                    i3 = i4;
                    canvas.drawText(this.n0, (i2 / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), ol.M(32.0f) + i4, textPaint2);
                }
                cy0Var.setTranslationY(((ol.M(72.0f) + i3) + ee5Var.p0) - this.O);
                cy0Var.setTranslationX(((getMeasuredWidth() - cy0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (gf5Var.c < 1.0f && f5 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(f8, f5)) * 255.0d));
                    canvas.save();
                    canvas.translate((i2 / 2.0f) + (measuredWidth - (ol.M(f4) / 2.0f)), ol.M(10.0f) + i3);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (cy0Var.getVisibility() != 4) {
                    cy0Var.setVisibility(4);
                }
                gf1 gf1Var = this.q0.f4;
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
                            qj8 qj8Var = gf1Var.p;
                            if (qj8Var != null) {
                                qj8Var.run();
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
                    matrix.setTranslate((((i5 + (i << 1)) * f21) - gf1Var.e) - ee5Var.getX(), 0.0f);
                    gf1Var.b.setLocalMatrix(matrix);
                    gf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = ol.P;
                    rectF.set(ae5Var.P, ae5Var.O, ae5Var.getMeasuredWidth() - ae5Var.P, ae5Var.getMeasuredHeight() - ae5Var.O);
                    canvas.drawRect(rectF, gf1Var.a);
                    if (gf1Var.k) {
                        if (gf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f22 = ae5Var.b;
                        canvas.drawRoundRect(rectF, f22, f22, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = ee5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            ee5Var.x0.setScaleX(ae5Var.d.getScaleX());
            ee5Var.x0.setScaleY(ae5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.O) - ol.M(80.0f);
        if (ee5Var.x != le2Var.z) {
            canvas.save();
            if ((ee5Var.b || ee5Var.r) && !dd5.q5 && !dd5.r5) {
                measuredHeight2 = my6.B(1.0f, gf5Var.a0, ol.M(90.0f) * gf5Var.c, measuredHeight2);
            }
            f10 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(ee5Var.E);
            canvas.restore();
        } else {
            f10 = 0.0f;
        }
        boolean z3 = ee5Var.s0;
        float f23 = ee5Var.t0;
        if (!z3) {
            if (f23 != f10) {
                if (f23 != f10) {
                    float f24 = f23 - 0.064f;
                    ee5Var.t0 = f24;
                    if (f24 < f10) {
                        ee5Var.t0 = f10;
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
                ee5Var.t0 = f25;
                if (f25 > 1.0f) {
                    ee5Var.t0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f26 = ee5Var.t0;
        if (this.c0 != null) {
            float f27 = this.h0;
            float f28 = this.e0;
            f12 = (ee5Var.w0 * f28) + ((f11 - f28) * f27);
        } else {
            f12 = ee5Var.w0;
        }
        float f29 = f26 * f12;
        if (f29 > 0.0f) {
            float M7 = ol.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - M7) / 2.0f;
            if (ee5Var.x == le2Var.z) {
                measuredHeight3 -= M7 / 2.5f;
            }
            RectF rectF2 = ol.P;
            float f30 = measuredHeight3 + M7;
            rectF2.set((int) measuredWidth2, (int) measuredHeight3, (int) (measuredWidth2 + M7), (int) f30);
            if (f29 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f29 * f), 31);
            } else {
                canvas.save();
            }
            b63Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            b63Var.draw(canvas);
            canvas.restore();
            float f31 = f29 * gf5Var.c;
            if (f31 > 0.0f && ee5Var.x != le2Var.z) {
                textPaint.setAlpha((int) (f31 * f));
                canvas.drawText(this.r0, (M7 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f30 + ol.M(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ee5 ee5Var = this.t0;
        if (ee5Var.j0 && view == ee5Var.a.d) {
            canvas.save();
            float f = ee5Var.e0;
            canvas.scale(f, f, ee5Var.f0, ee5Var.g0);
            canvas.translate(ee5Var.h0, ee5Var.i0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        ee5 ee5Var = this.t0;
        ae5 ae5Var = ee5Var.a;
        ImageView imageView = ee5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            ee5Var.x0.getLayoutParams().width = ae5Var.d.getMeasuredWidth();
            ee5Var.x0.getLayoutParams().height = ae5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ee5 ee5Var = this.t0;
        ee5Var.Q = true;
        ee5Var.invalidate();
        ee5Var.Q = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        me2 me2Var;
        ee5 ee5Var = this.t0;
        ae5 ae5Var = ee5Var.a;
        boolean z2 = ee5Var.w;
        isc iscVar = this.d;
        if (z2 && ee5Var.R && iscVar.f != 0 && iscVar.e != 0) {
            if (ee5Var.h) {
                ae5Var.b0 = (byte) 1;
            } else if (ee5Var.b) {
                ae5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                ae5Var.b0 = (byte) 0;
            } else if (ee5Var.x.b) {
                ae5Var.b0 = (byte) 1;
            } else {
                ae5Var.b0 = (byte) 2;
            }
            ee5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = iscVar.f;
        if (i6 != 0 && (i5 = iscVar.e) != 0 && (me2Var = ee5Var.x) != null) {
            me2Var.a(i5, i6, this.i0);
        }
    }

    @Override
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
