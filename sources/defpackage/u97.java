package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class u97 extends wra {
    public final int[] m0;
    public final int[] n0;
    public int o0;
    public final int[] p0;
    public final un3 q0;
    public final Paint r0;
    public final atb s0;
    public final z97 t0;

    public u97(z97 z97Var, Context context, atb atbVar) {
        super(context, null);
        this.t0 = z97Var;
        this.s0 = atbVar;
        this.m0 = new int[2];
        this.n0 = new int[2];
        this.o0 = 0;
        this.p0 = new int[2];
        this.q0 = new un3((byte) 8);
        q53 q53Var = q53.f;
        this.r0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        q97 q97Var;
        yc2 yc2Var;
        float textX;
        float textY;
        char c2;
        TextPaint textPaint;
        float f;
        float height;
        float f2;
        float f3;
        float f4;
        final float f5;
        int i;
        float f6;
        float f7;
        int i2;
        char c3;
        float f8;
        boolean z;
        z97 z97Var = this.t0;
        int[] iArr2 = z97Var.r0;
        Paint paint = z97Var.T;
        float[] fArr = z97Var.s0;
        Rect rect = z97Var.y0;
        v97 v97Var = z97Var.K;
        if (z97Var.w && (yc2Var = z97Var.Q) != null && yc2Var.getCurrentPosition() == null) {
            if (z97Var.x) {
                iy1 iy1Var = z97Var.S;
                if (iy1Var != null) {
                    iy1Var.setAlpha(0.0f);
                } else {
                    wj4 wj4Var = z97Var.m0;
                    if (wj4Var != null) {
                        wj4Var.I(true);
                    }
                }
                z97Var.x = false;
            }
            if (z97Var.Q.getMessageObject() != null && z97Var.Q.getMessageObject().D == 15) {
                textX = z97Var.Q.getPhotoImage().L0;
                textY = z97Var.Q.getPhotoImage().M0;
            } else {
                textX = z97Var.Q.getTextX();
                textY = z97Var.Q.getTextY();
            }
            float x = z97Var.Q.getX() + v97Var.getX() + textX;
            float y = z97Var.Q.getY() + v97Var.getY() + textY;
            float f9 = textX;
            if (z97Var.Q.getMessageObject() != null) {
                z77 messageObject = z97Var.Q.getMessageObject();
                c2 = 3;
                if (messageObject.P1 >= 1 && messageObject.k != null && !messageObject.u2()) {
                    int i3 = messageObject.P1;
                    int i4 = messageObject.Q1;
                    if (i3 == i4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    switch (Math.max(i3, i4)) {
                        case 0:
                        case 1:
                        case 2:
                            TextPaint[] textPaintArr = etb.y2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = etb.y2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = etb.y2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = etb.y2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = etb.y2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = etb.y2[5];
                            break;
                    }
                } else {
                    textPaint = etb.o2;
                }
            } else {
                c2 = 3;
                textPaint = etb.o2;
            }
            float textSize = textPaint.getTextSize();
            iy1 iy1Var2 = z97Var.S;
            if (iy1Var2 != null) {
                int[] iArr3 = this.m0;
                iy1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = z97Var.S.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = z97Var.S.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = z97Var.S.getMeasuredHeight() + i6;
                float S1 = gl.S1(paddingLeft, x, z97Var.E);
                float S12 = gl.S1((z97Var.S.getPaddingTop() + i5) - z97Var.S.getScrollY(), y, z97Var.E);
                float S13 = gl.S1(textSize2, textSize, z97Var.E);
                f = textY;
                f3 = S12;
                f4 = f10;
                f5 = S13;
                f2 = S1;
            } else {
                wj4 wj4Var2 = z97Var.m0;
                if (wj4Var2 != null) {
                    float[] fArr2 = (float[]) wj4Var2.b;
                    if (((boolean[]) wj4Var2.c)[0] && wj4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        tsc tscVar = (tsc) ((px) wj4Var2.d).d;
                        tscVar.getLocationOnScreen(tscVar.I3);
                        int[] iArr4 = tscVar.I3;
                        f = textY;
                        fArr2[0] = iArr4[0] + tscVar.e3;
                        float f11 = iArr4[1];
                        fArr2[1] = tscVar.f3 + f11;
                        RectF rectF = tscVar.j0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        wj4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((tsc) ((px) z97Var.m0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float S14 = gl.S1(fArr[0], x, z97Var.E);
                    float S15 = gl.S1(fArr[1], y, z97Var.E);
                    height = f12;
                    f2 = S14;
                    f3 = S15;
                    f5 = gl.S1(textSize3, textSize, z97Var.E);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = z97Var.E;
            if (z97Var.v0 != null) {
                f4 = z97Var.w0;
            }
            float S16 = gl.S1(f4, ((1.0f - v97Var.getScaleY()) * v97Var.getHeight()) + v97Var.getY(), z97Var.E);
            if (v97Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float S17 = gl.S1(0.0f, f6, z97Var.E);
            if (z97Var.v0 != null) {
                height = z97Var.x0;
            }
            float S18 = gl.S1(height, v97Var.getY() + v97Var.getHeight(), z97Var.E);
            if (v97Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float S19 = gl.S1(0.0f, f7, z97Var.E);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, S16 + 1.0f, getWidth(), S18 - 1.0f, 255, 31);
            if (z97Var.S != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-z97Var.S.getX()) - z97Var.S.getPaddingLeft(), ((-z97Var.S.getY()) - z97Var.S.getPaddingTop()) + z97Var.S.getScrollY());
                float alpha = z97Var.S.getAlpha();
                z97Var.S.setAlpha(1.0f);
                if (z97Var.E < 0.001f) {
                    if (z97Var.V != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, z97Var.S.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(z97Var.S.getX() + z97Var.S.getPaddingLeft(), 0.0f, ((z97Var.S.getX() + z97Var.S.getPaddingLeft()) + z97Var.S.getWidth()) - z97Var.S.getPaddingRight(), z97Var.S.getHeight(), (int) nm9.e(z97Var.E, 0.1f, 1.0f, 255.0f), 31);
                        z97Var.V.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(etb.v0(etb.Je, this.s0));
                        paint.setAlpha((int) nm9.e(z97Var.E, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(z97Var.S.getPaddingLeft(), z97Var.S.getY(), ((z97Var.S.getX() + z97Var.S.getPaddingLeft()) + z97Var.S.getWidth()) - z97Var.S.getPaddingRight(), z97Var.S.getY() + z97Var.S.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = z97Var.U;
                if (cVar != null) {
                    cVar.a(canvas2, new nhc() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            z97 z97Var2 = u97.this.t0;
                            canvas3.translate(z97Var2.S.getX(), z97Var2.S.getY() - z97Var2.S.getScrollY());
                            float textSize4 = f5 / z97Var2.S.getTextSize();
                            canvas3.scale(textSize4, textSize4, z97Var2.S.getPaddingLeft(), z97Var2.S.getPaddingTop());
                            z97Var2.S.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                z97Var.S.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (z97Var.m0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((tsc) ((px) z97Var.m0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    wj4 wj4Var3 = z97Var.m0;
                    if (!((boolean[]) wj4Var3.c)[0]) {
                        tsc tscVar2 = (tsc) ((px) wj4Var3.d).d;
                        StaticLayout staticLayout = tscVar2.Q0;
                        TextPaint textPaint2 = tscVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            tscVar2.Q0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            z97Var.Q.getTransitionParams().y0 = true;
            yc2 yc2Var2 = z97Var.v0;
            if (yc2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float S110 = gl.S1(1.0f, v97Var.getScaleX(), z97Var.E);
                canvas2.scale(S110, S110, (-z97Var.Q.getX()) + v97Var.getWidth(), (-z97Var.Q.getY()) + v97Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (z97Var.Q.L0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, z97Var.Q.getPaddingTop());
                    z97Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                }
                z97Var.Q.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.n0;
                yc2Var2.getLocationInWindow(iArr5);
                if (z97Var.v0.getParent() instanceof View) {
                    i2 = (int) ((View) z97Var.v0.getParent()).getTranslationY();
                } else {
                    i2 = 0;
                }
                int i7 = this.o0;
                int[] iArr6 = this.p0;
                if (i7 > i2 && iArr6[1] - iArr5[1] > i7) {
                    c3 = 0;
                } else {
                    c3 = 0;
                    iArr6[0] = iArr5[0];
                    iArr6[1] = iArr5[1];
                }
                this.o0 = i2;
                float S111 = gl.S1(z97Var.Q.getX() + v97Var.getX(), iArr6[c3], 1.0f - z97Var.E);
                float S112 = gl.S1(z97Var.Q.getY() + v97Var.getY(), iArr6[1], 1.0f - z97Var.E);
                canvas2.save();
                canvas2.translate(S111, S112);
                float S113 = gl.S1(1.0f, v97Var.getScaleX(), z97Var.E);
                canvas2.scale(S113, S113, (-z97Var.Q.getX()) + v97Var.getWidth(), (-z97Var.Q.getY()) + v97Var.getHeight());
                z97Var.Q.getTransitionParams().L1 = 1.0f - z97Var.E;
                z97Var.Q.getTransitionParams().h0 = rect.left * z97Var.E;
                z97Var.Q.getTransitionParams().k0 = rect.top * z97Var.E;
                z97Var.Q.getTransitionParams().i0 = rect.right * z97Var.E;
                fd2 transitionParams = z97Var.Q.getTransitionParams();
                float f16 = z97Var.E;
                transitionParams.j0 = rect.bottom * f16;
                z97Var.Q.setTimeAlpha(1.0f - f16);
                if (z97Var.Q.L0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, z97Var.v0.getWidth(), z97Var.v0.getHeight(), (int) (z97Var.E * 255.0f), 31);
                    canvas2.translate(0.0f, z97Var.Q.getPaddingTop());
                    z97Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, z97Var.v0.getWidth(), z97Var.v0.getHeight(), (int) ((1.0f - z97Var.E) * 255.0f), 31);
                    canvas2.translate(0.0f, z97Var.v0.getPaddingTop());
                    z97Var.v0.M0(canvas2, true, false);
                    canvas2.restore();
                }
                z97Var.Q.draw(canvas2);
                if (z97Var.Q.getTransitionParams().x0) {
                    z97Var.Q.h1(canvas2, 1.0f);
                    z97Var.Q.A1(1.0f - z97Var.E, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = gl.P;
            rectF2.set(0.0f, S16, getWidth(), gl.M(14.0f) + S16);
            un3 un3Var = this.q0;
            un3Var.s(canvas2, rectF2, 1, S17);
            rectF2.set(0.0f, S18 - gl.M(14.0f), getWidth(), S18);
            un3Var.s(canvas2, rectF2, 3, S19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (z97Var.w) {
            if (z97Var.y) {
                z97Var.o(r10, 1.0f);
                c = 0;
                z97Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = z97Var.X.getWidth();
            z97Var.X.getHeight();
            canvas2.translate(gl.S1(gl.M(6.0f) + (i8 - (width - q97Var.m())), z97Var.X.getX(), z97Var.E), gl.S1(iArr[r10], z97Var.X.getY(), z97Var.E));
            if (z97Var.s && z97Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, z97Var.X.getWidth(), z97Var.X.getHeight(), (int) (z97Var.E * 255.0f), 31);
            }
            z97Var.X.draw(canvas2);
            if (z97Var.s && z97Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (z97Var.l0 != null) {
            if (z97Var.J == null) {
                z97Var.J = new tl(gl.M(24.0f), 23, this, false);
            }
            Rect rect2 = gl.Q;
            rect2.set((int) ((z97Var.l0.right - gl.M(12.0f)) - gl.M(24.0f)), (int) ((z97Var.l0.bottom - gl.M(12.0f)) - gl.M(24.0f)), (int) (z97Var.l0.right - gl.M(12.0f)), (int) (z97Var.l0.bottom - gl.M(12.0f)));
            RectF rectF3 = gl.P;
            rectF3.set(rect2);
            rectF3.inset(-gl.M(12.0f), -gl.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.r0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (z97Var.J.e() * 30.0f * z97Var.E));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            z97Var.J.setBounds(rect2);
            tl tlVar = z97Var.J;
            tlVar.w = (int) (z97Var.E * 255.0f);
            tlVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        z97 z97Var = this.t0;
        if (z97Var.w) {
            if (view != z97Var.X) {
                yc2 yc2Var = z97Var.Q;
                if (view == yc2Var && yc2Var != null && yc2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
