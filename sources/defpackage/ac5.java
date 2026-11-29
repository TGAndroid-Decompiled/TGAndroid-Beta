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
public final class ac5 extends kpc {
    public float h0;
    public final be2 i0;
    public final gd5 j0;
    public final TextPaint k0;
    public final StaticLayout l0;
    public final TextPaint m0;
    public final String n0;
    public final float o0;
    public final StaticLayout p0;
    public final db5 q0;
    public final String r0;
    public final float s0;
    public final ec5 t0;

    public ac5(ec5 ec5Var, Context context, be2 be2Var, gd5 gd5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, db5 db5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = ec5Var;
        this.i0 = be2Var;
        this.j0 = gd5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = db5Var;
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
        ce2 ce2Var;
        invalidate();
        ec5 ec5Var = this.t0;
        boolean z = ec5Var.s0;
        jpc jpcVar = this.d;
        if (!z && jpcVar.getAlpha() != 1.0f) {
            jpcVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = ec5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            int i2 = (ec5Var.x0.getAlpha() > 1.0f ? 1 : (ec5Var.x0.getAlpha() == 1.0f ? 0 : -1));
            ImageView imageView2 = ec5Var.x0;
            if (i2 == 0) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new zb5(this, (byte) 0)).start();
            } else if (imageView2.getParent() != null) {
                ec5Var.a.removeView(ec5Var.x0);
            }
        }
        int i3 = jpcVar.f;
        if (i3 != 0 && (i = jpcVar.e) != 0 && (ce2Var = ec5Var.x) != null) {
            ce2Var.a(i, i3, this.i0);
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
        ec5 ec5Var = this.t0;
        j53 j53Var = ec5Var.u0;
        Drawable drawable = ec5Var.v0;
        ac5 ac5Var = ec5Var.a;
        ImageReceiver imageReceiver = ec5Var.l0;
        ey0 ey0Var = ec5Var.O;
        jpc jpcVar = this.d;
        boolean z = jpcVar.c.P;
        TextPaint textPaint = this.k0;
        be2 be2Var = this.i0;
        gd5 gd5Var = this.j0;
        if (z && ((jpcVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) && !ec5Var.s0)) {
            f = 255.0f;
        } else {
            float f13 = ec5Var.k0;
            if (f13 != 1.0f) {
                float f14 = f13 + 0.10666667f;
                ec5Var.k0 = f14;
                if (f14 > 1.0f) {
                    ec5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (ec5Var.q0 != null) {
                canvas.save();
                float f15 = this.a0;
                canvas.scale(f15, f15, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (ec5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    ec5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(ec5Var.q0, (getMeasuredWidth() - ec5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - ec5Var.q0.getHeight()) / 2.0f, ec5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(ec5Var.k0);
                imageReceiver.h(canvas, null);
            }
            ce2 ce2Var = ec5Var.x;
            if (ce2Var == be2Var.z) {
                if (ec5Var.b || !gd5Var.b) {
                    float L = hm.L(48.0f);
                    textPaint.setAlpha(255);
                    canvas.save();
                    canvas.translate((L / 2.0f) + (((getMeasuredWidth() - L) / 2.0f) - (hm.L(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - L) + L + hm.L(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (ey0Var.getVisibility() != 4) {
                    ey0Var.setVisibility(4);
                }
            } else if (ce2Var.b && ce2Var.a.self) {
                if (ey0Var.getVisibility() != 0) {
                    ey0Var.setVisibility(0);
                    ey0Var.setScaleX(1.0f);
                    ey0Var.setScaleY(1.0f);
                }
                if (ec5Var.y0) {
                    f3 = f2;
                } else {
                    f3 = gd5Var.c;
                }
                int L2 = hm.L(33.0f);
                if (!ec5Var.r && !ec5Var.b) {
                    float f16 = L2;
                    float L3 = hm.L(10.0f);
                    float f17 = 1.0f - gd5Var.c;
                    f4 = 400.0f;
                    if (!ec5Var.h && !ec5Var.f) {
                        f9 = f2;
                    } else {
                        f9 = gd5Var.n;
                    }
                    i2 = (int) ((Math.max(f17, f9) * L3) + f16);
                } else {
                    f4 = 400.0f;
                    i2 = (int) ht2.i(hm.L(39.0f), gd5Var.c, hm.L(10.0f), L2);
                }
                int measuredWidth = (getMeasuredWidth() - i2) / 2;
                boolean z2 = ec5Var.h;
                if (!z2 && !ec5Var.f) {
                    f5 = f2;
                } else {
                    f5 = gd5Var.n;
                }
                if (ec5Var.b) {
                    f6 = f3;
                } else {
                    if (ec5Var.r) {
                        f3 = gd5Var.c;
                    } else {
                        f3 = f5;
                    }
                    if (!z2 && !ec5Var.f) {
                        f6 = gd5Var.c;
                    } else {
                        f6 = gd5Var.n;
                    }
                }
                float measuredHeight = ((getMeasuredHeight() - i2) / 2) - hm.L(28.0f);
                float f18 = f3;
                float L4 = hm.L(17.0f);
                float L5 = hm.L(74.0f);
                if (!ec5Var.b && !ec5Var.r) {
                    f7 = f2;
                } else {
                    f7 = gd5Var.c;
                }
                int L6 = (int) ((hm.L(17.0f) * f6) + (measuredHeight - (((f7 * L5) + L4) * f18)));
                int i4 = L6 + i2;
                drawable.setBounds(measuredWidth, L6, measuredWidth + i2, i4);
                drawable.draw(canvas);
                float f19 = gd5Var.c;
                if (f19 <= f2 && f5 <= f2) {
                    ey0Var.setAlpha(f2);
                    i3 = i4;
                } else {
                    float max = Math.max(f19, f5) * f18;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (!ec5Var.r && !ec5Var.b) {
                        ey0Var.setAlpha(0.0f);
                    } else {
                        ey0Var.setAlpha((1.0f - f5) * max);
                    }
                    i3 = i4;
                    canvas.drawText(this.n0, (i2 / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), hm.L(32.0f) + i4, textPaint2);
                }
                ey0Var.setTranslationY(((hm.L(72.0f) + i3) + ec5Var.p0) - this.O);
                ey0Var.setTranslationX(((getMeasuredWidth() - ey0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (gd5Var.c < 1.0f && f5 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(f8, f5)) * 255.0d));
                    canvas.save();
                    canvas.translate((i2 / 2.0f) + (measuredWidth - (hm.L(f4) / 2.0f)), hm.L(10.0f) + i3);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (ey0Var.getVisibility() != 4) {
                    ey0Var.setVisibility(4);
                }
                ff1 ff1Var = this.q0.j4;
                Paint paint2 = ff1Var.c;
                Matrix matrix = ff1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = ff1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f20 = (((float) j2) / 500.0f) + ff1Var.g;
                        ff1Var.g = f20;
                        if (f20 > 4.0f) {
                            ff1Var.g = 0.0f;
                            aj8 aj8Var = ff1Var.p;
                            if (aj8Var != null) {
                                aj8Var.run();
                            }
                        }
                        ff1Var.h = currentTimeMillis;
                    }
                } else {
                    ff1Var.h = currentTimeMillis;
                }
                float f21 = ff1Var.g;
                if (f21 <= 1.0f) {
                    int i5 = ff1Var.f;
                    matrix.setTranslate((((i5 + (i << 1)) * f21) - ff1Var.e) - ec5Var.getX(), 0.0f);
                    ff1Var.b.setLocalMatrix(matrix);
                    ff1Var.d.setLocalMatrix(matrix);
                    RectF rectF = hm.P;
                    rectF.set(ac5Var.P, ac5Var.O, ac5Var.getMeasuredWidth() - ac5Var.P, ac5Var.getMeasuredHeight() - ac5Var.O);
                    canvas.drawRect(rectF, ff1Var.a);
                    if (ff1Var.k) {
                        if (ff1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f22 = ac5Var.b;
                        canvas.drawRoundRect(rectF, f22, f22, paint2);
                    }
                }
            }
            invalidate();
        }
        ImageView imageView = ec5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            ec5Var.x0.setScaleX(ac5Var.d.getScaleX());
            ec5Var.x0.setScaleY(ac5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight2 = (getMeasuredHeight() - this.O) - hm.L(80.0f);
        if (ec5Var.x != be2Var.z) {
            canvas.save();
            if ((ec5Var.b || ec5Var.r) && !db5.u5 && !db5.v5) {
                measuredHeight2 = ow6.B(1.0f, gd5Var.a0, hm.L(90.0f) * gd5Var.c, measuredHeight2);
            }
            f10 = 0.0f;
            canvas.translate(0.0f, measuredHeight2);
            canvas.drawPaint(ec5Var.E);
            canvas.restore();
        } else {
            f10 = 0.0f;
        }
        boolean z3 = ec5Var.s0;
        float f23 = ec5Var.t0;
        if (!z3) {
            if (f23 != f10) {
                if (f23 != f10) {
                    float f24 = f23 - 0.064f;
                    ec5Var.t0 = f24;
                    if (f24 < f10) {
                        ec5Var.t0 = f10;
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
                ec5Var.t0 = f25;
                if (f25 > 1.0f) {
                    ec5Var.t0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        }
        float f26 = ec5Var.t0;
        if (this.c0 != null) {
            float f27 = this.h0;
            float f28 = this.e0;
            f12 = (ec5Var.w0 * f28) + ((f11 - f28) * f27);
        } else {
            f12 = ec5Var.w0;
        }
        float f29 = f26 * f12;
        if (f29 > 0.0f) {
            float L7 = hm.L(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - L7) / 2.0f;
            float measuredHeight3 = (getMeasuredHeight() - L7) / 2.0f;
            if (ec5Var.x == be2Var.z) {
                measuredHeight3 -= L7 / 2.5f;
            }
            RectF rectF2 = hm.P;
            float f30 = measuredHeight3 + L7;
            rectF2.set((int) measuredWidth2, (int) measuredHeight3, (int) (measuredWidth2 + L7), (int) f30);
            if (f29 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f29 * f), 31);
            } else {
                canvas.save();
            }
            j53Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            j53Var.draw(canvas);
            canvas.restore();
            float f31 = f29 * gd5Var.c;
            if (f31 > 0.0f && ec5Var.x != be2Var.z) {
                textPaint.setAlpha((int) (f31 * f));
                canvas.drawText(this.r0, (L7 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f30 + hm.L(16.0f), textPaint);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ec5 ec5Var = this.t0;
        if (ec5Var.j0 && view == ec5Var.a.d) {
            canvas.save();
            float f = ec5Var.e0;
            canvas.scale(f, f, ec5Var.f0, ec5Var.g0);
            canvas.translate(ec5Var.h0, ec5Var.i0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e() {
        super.e();
        ec5 ec5Var = this.t0;
        ac5 ac5Var = ec5Var.a;
        ImageView imageView = ec5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            ec5Var.x0.getLayoutParams().width = ac5Var.d.getMeasuredWidth();
            ec5Var.x0.getLayoutParams().height = ac5Var.d.getMeasuredHeight();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ec5 ec5Var = this.t0;
        ec5Var.Q = true;
        ec5Var.invalidate();
        ec5Var.Q = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ce2 ce2Var;
        ec5 ec5Var = this.t0;
        ac5 ac5Var = ec5Var.a;
        boolean z2 = ec5Var.w;
        jpc jpcVar = this.d;
        if (z2 && ec5Var.R && jpcVar.f != 0 && jpcVar.e != 0) {
            if (ec5Var.h) {
                ac5Var.b0 = (byte) 1;
            } else if (ec5Var.b) {
                ac5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                ac5Var.b0 = (byte) 0;
            } else if (ec5Var.x.b) {
                ac5Var.b0 = (byte) 1;
            } else {
                ac5Var.b0 = (byte) 2;
            }
            ec5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = jpcVar.f;
        if (i6 != 0 && (i5 = jpcVar.e) != 0 && (ce2Var = ec5Var.x) != null) {
            ce2Var.a(i5, i6, this.i0);
        }
    }

    @Override
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
