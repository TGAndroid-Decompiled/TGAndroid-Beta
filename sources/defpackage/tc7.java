package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class tc7 extends jwa {
    public final int[] U;
    public final int[] V;
    public int W;
    public final int[] a0;
    public final jp3 b0;
    public final Paint c0;
    public final rxb d0;
    public final yc7 e0;

    public tc7(yc7 yc7Var, Context context, rxb rxbVar) {
        super(context, null);
        this.e0 = yc7Var;
        this.d0 = rxbVar;
        this.U = new int[2];
        this.V = new int[2];
        this.W = 0;
        this.a0 = new int[2];
        this.b0 = new jp3((byte) 8);
        f73 f73Var = f73.f;
        this.c0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        pc7 pc7Var;
        yd2 yd2Var;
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
        yc7 yc7Var = this.e0;
        int[] iArr2 = yc7Var.r0;
        Paint paint = yc7Var.T;
        float[] fArr = yc7Var.s0;
        Rect rect = yc7Var.y0;
        uc7 uc7Var = yc7Var.K;
        if (yc7Var.w && (yd2Var = yc7Var.Q) != null && yd2Var.getCurrentPosition() == null) {
            if (yc7Var.x) {
                az1 az1Var = yc7Var.S;
                if (az1Var != null) {
                    az1Var.setAlpha(0.0f);
                } else {
                    tl4 tl4Var = yc7Var.m0;
                    if (tl4Var != null) {
                        tl4Var.I(true);
                    }
                }
                yc7Var.x = false;
            }
            if (yc7Var.Q.getMessageObject() != null && yc7Var.Q.getMessageObject().D == 15) {
                textX = yc7Var.Q.getPhotoImage().L0;
                textY = yc7Var.Q.getPhotoImage().M0;
            } else {
                textX = yc7Var.Q.getTextX();
                textY = yc7Var.Q.getTextY();
            }
            float x = yc7Var.Q.getX() + uc7Var.getX() + textX;
            float y = yc7Var.Q.getY() + uc7Var.getY() + textY;
            float f9 = textX;
            if (yc7Var.Q.getMessageObject() != null) {
                xa7 messageObject = yc7Var.Q.getMessageObject();
                c2 = 3;
                if (messageObject.P1 >= 1 && messageObject.k != null && !messageObject.v2()) {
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
                            TextPaint[] textPaintArr = vxb.s2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = vxb.s2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = vxb.s2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = vxb.s2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = vxb.s2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = vxb.s2[5];
                            break;
                    }
                } else {
                    textPaint = vxb.i2;
                }
            } else {
                c2 = 3;
                textPaint = vxb.i2;
            }
            float textSize = textPaint.getTextSize();
            az1 az1Var2 = yc7Var.S;
            if (az1Var2 != null) {
                int[] iArr3 = this.U;
                az1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = yc7Var.S.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = yc7Var.S.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = yc7Var.S.getMeasuredHeight() + i6;
                float U1 = bm.U1(paddingLeft, x, yc7Var.E);
                float U12 = bm.U1((yc7Var.S.getPaddingTop() + i5) - yc7Var.S.getScrollY(), y, yc7Var.E);
                float U13 = bm.U1(textSize2, textSize, yc7Var.E);
                f = textY;
                f3 = U12;
                f4 = f10;
                f5 = U13;
                f2 = U1;
            } else {
                tl4 tl4Var2 = yc7Var.m0;
                if (tl4Var2 != null) {
                    float[] fArr2 = (float[]) tl4Var2.b;
                    if (((boolean[]) tl4Var2.c)[0] && tl4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        nxc nxcVar = (nxc) ((oy) tl4Var2.d).d;
                        nxcVar.getLocationOnScreen(nxcVar.M3);
                        int[] iArr4 = nxcVar.M3;
                        f = textY;
                        fArr2[0] = iArr4[0] + nxcVar.i3;
                        float f11 = iArr4[1];
                        fArr2[1] = nxcVar.j3 + f11;
                        RectF rectF = nxcVar.i0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        tl4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((nxc) ((oy) yc7Var.m0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float U14 = bm.U1(fArr[0], x, yc7Var.E);
                    float U15 = bm.U1(fArr[1], y, yc7Var.E);
                    height = f12;
                    f2 = U14;
                    f3 = U15;
                    f5 = bm.U1(textSize3, textSize, yc7Var.E);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = yc7Var.E;
            if (yc7Var.v0 != null) {
                f4 = yc7Var.w0;
            }
            float U16 = bm.U1(f4, ((1.0f - uc7Var.getScaleY()) * uc7Var.getHeight()) + uc7Var.getY(), yc7Var.E);
            if (uc7Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float U17 = bm.U1(0.0f, f6, yc7Var.E);
            if (yc7Var.v0 != null) {
                height = yc7Var.x0;
            }
            float U18 = bm.U1(height, uc7Var.getY() + uc7Var.getHeight(), yc7Var.E);
            if (uc7Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float U19 = bm.U1(0.0f, f7, yc7Var.E);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, U16 + 1.0f, getWidth(), U18 - 1.0f, 255, 31);
            if (yc7Var.S != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-yc7Var.S.getX()) - yc7Var.S.getPaddingLeft(), ((-yc7Var.S.getY()) - yc7Var.S.getPaddingTop()) + yc7Var.S.getScrollY());
                float alpha = yc7Var.S.getAlpha();
                yc7Var.S.setAlpha(1.0f);
                if (yc7Var.E < 0.001f) {
                    if (yc7Var.V != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, yc7Var.S.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(yc7Var.S.getX() + yc7Var.S.getPaddingLeft(), 0.0f, ((yc7Var.S.getX() + yc7Var.S.getPaddingLeft()) + yc7Var.S.getWidth()) - yc7Var.S.getPaddingRight(), yc7Var.S.getHeight(), (int) ms9.e(yc7Var.E, 0.1f, 1.0f, 255.0f), 31);
                        yc7Var.V.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(vxb.u0(vxb.De, this.d0));
                        paint.setAlpha((int) ms9.e(yc7Var.E, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(yc7Var.S.getPaddingLeft(), yc7Var.S.getY(), ((yc7Var.S.getX() + yc7Var.S.getPaddingLeft()) + yc7Var.S.getWidth()) - yc7Var.S.getPaddingRight(), yc7Var.S.getY() + yc7Var.S.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = yc7Var.U;
                if (cVar != null) {
                    cVar.a(canvas2, new imc() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            yc7 yc7Var2 = tc7.this.e0;
                            canvas3.translate(yc7Var2.S.getX(), yc7Var2.S.getY() - yc7Var2.S.getScrollY());
                            float textSize4 = f5 / yc7Var2.S.getTextSize();
                            canvas3.scale(textSize4, textSize4, yc7Var2.S.getPaddingLeft(), yc7Var2.S.getPaddingTop());
                            yc7Var2.S.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                yc7Var.S.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (yc7Var.m0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((nxc) ((oy) yc7Var.m0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    tl4 tl4Var3 = yc7Var.m0;
                    if (!((boolean[]) tl4Var3.c)[0]) {
                        nxc nxcVar2 = (nxc) ((oy) tl4Var3.d).d;
                        StaticLayout staticLayout = nxcVar2.P0;
                        TextPaint textPaint2 = nxcVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            nxcVar2.P0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            yc7Var.Q.getTransitionParams().y0 = true;
            yd2 yd2Var2 = yc7Var.v0;
            if (yd2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float U110 = bm.U1(1.0f, uc7Var.getScaleX(), yc7Var.E);
                canvas2.scale(U110, U110, (-yc7Var.Q.getX()) + uc7Var.getWidth(), (-yc7Var.Q.getY()) + uc7Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (yc7Var.Q.K0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, yc7Var.Q.getPaddingTop());
                    yc7Var.Q.L0(canvas2, true, false);
                    canvas2.restore();
                }
                yc7Var.Q.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.V;
                yd2Var2.getLocationInWindow(iArr5);
                if (yc7Var.v0.getParent() instanceof View) {
                    i2 = (int) ((View) yc7Var.v0.getParent()).getTranslationY();
                } else {
                    i2 = 0;
                }
                int i7 = this.W;
                int[] iArr6 = this.a0;
                if (i7 > i2 && iArr6[1] - iArr5[1] > i7) {
                    c3 = 0;
                } else {
                    c3 = 0;
                    iArr6[0] = iArr5[0];
                    iArr6[1] = iArr5[1];
                }
                this.W = i2;
                float U111 = bm.U1(yc7Var.Q.getX() + uc7Var.getX(), iArr6[c3], 1.0f - yc7Var.E);
                float U112 = bm.U1(yc7Var.Q.getY() + uc7Var.getY(), iArr6[1], 1.0f - yc7Var.E);
                canvas2.save();
                canvas2.translate(U111, U112);
                float U113 = bm.U1(1.0f, uc7Var.getScaleX(), yc7Var.E);
                canvas2.scale(U113, U113, (-yc7Var.Q.getX()) + uc7Var.getWidth(), (-yc7Var.Q.getY()) + uc7Var.getHeight());
                yc7Var.Q.getTransitionParams().L1 = 1.0f - yc7Var.E;
                yc7Var.Q.getTransitionParams().h0 = rect.left * yc7Var.E;
                yc7Var.Q.getTransitionParams().k0 = rect.top * yc7Var.E;
                yc7Var.Q.getTransitionParams().i0 = rect.right * yc7Var.E;
                fe2 transitionParams = yc7Var.Q.getTransitionParams();
                float f16 = yc7Var.E;
                transitionParams.j0 = rect.bottom * f16;
                yc7Var.Q.setTimeAlpha(1.0f - f16);
                if (yc7Var.Q.K0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, yc7Var.v0.getWidth(), yc7Var.v0.getHeight(), (int) (yc7Var.E * 255.0f), 31);
                    canvas2.translate(0.0f, yc7Var.Q.getPaddingTop());
                    yc7Var.Q.L0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, yc7Var.v0.getWidth(), yc7Var.v0.getHeight(), (int) ((1.0f - yc7Var.E) * 255.0f), 31);
                    canvas2.translate(0.0f, yc7Var.v0.getPaddingTop());
                    yc7Var.v0.L0(canvas2, true, false);
                    canvas2.restore();
                }
                yc7Var.Q.draw(canvas2);
                if (yc7Var.Q.getTransitionParams().x0) {
                    yc7Var.Q.g1(canvas2, 1.0f);
                    yc7Var.Q.y1(1.0f - yc7Var.E, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, U16, getWidth(), bm.M(14.0f) + U16);
            jp3 jp3Var = this.b0;
            jp3Var.q(canvas2, rectF2, 1, U17);
            rectF2.set(0.0f, U18 - bm.M(14.0f), getWidth(), U18);
            jp3Var.q(canvas2, rectF2, 3, U19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (yc7Var.w) {
            if (yc7Var.y) {
                yc7Var.o(r10, 1.0f);
                c = 0;
                yc7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = yc7Var.X.getWidth();
            yc7Var.X.getHeight();
            canvas2.translate(bm.U1(bm.M(6.0f) + (i8 - (width - pc7Var.m())), yc7Var.X.getX(), yc7Var.E), bm.U1(iArr[r10], yc7Var.X.getY(), yc7Var.E));
            if (yc7Var.s && yc7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, yc7Var.X.getWidth(), yc7Var.X.getHeight(), (int) (yc7Var.E * 255.0f), 31);
            }
            yc7Var.X.draw(canvas2);
            if (yc7Var.s && yc7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (yc7Var.l0 != null) {
            if (yc7Var.J == null) {
                yc7Var.J = new om(bm.M(24.0f), 23, this, false);
            }
            Rect rect2 = bm.Q;
            rect2.set((int) ((yc7Var.l0.right - bm.M(12.0f)) - bm.M(24.0f)), (int) ((yc7Var.l0.bottom - bm.M(12.0f)) - bm.M(24.0f)), (int) (yc7Var.l0.right - bm.M(12.0f)), (int) (yc7Var.l0.bottom - bm.M(12.0f)));
            RectF rectF3 = bm.P;
            rectF3.set(rect2);
            rectF3.inset(-bm.M(12.0f), -bm.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.c0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (yc7Var.J.e() * 30.0f * yc7Var.E));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            yc7Var.J.setBounds(rect2);
            om omVar = yc7Var.J;
            omVar.w = (int) (yc7Var.E * 255.0f);
            omVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yc7 yc7Var = this.e0;
        if (yc7Var.w) {
            if (view != yc7Var.X) {
                yd2 yd2Var = yc7Var.Q;
                if (view == yd2Var && yd2Var != null && yd2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
