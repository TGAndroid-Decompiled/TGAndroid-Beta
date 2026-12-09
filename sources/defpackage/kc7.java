package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class kc7 extends hva {
    public final int[] T;
    public final int[] U;
    public int V;
    public final int[] W;
    public final xo3 a0;
    public final Paint b0;
    public final iwb c0;
    public final pc7 d0;

    public kc7(pc7 pc7Var, Context context, iwb iwbVar) {
        super(context, null);
        this.d0 = pc7Var;
        this.c0 = iwbVar;
        this.T = new int[2];
        this.U = new int[2];
        this.V = 0;
        this.W = new int[2];
        this.a0 = new xo3((byte) 8);
        t63 t63Var = t63.f;
        this.b0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        gc7 gc7Var;
        vd2 vd2Var;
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
        pc7 pc7Var = this.d0;
        int[] iArr2 = pc7Var.r0;
        Paint paint = pc7Var.T;
        float[] fArr = pc7Var.s0;
        Rect rect = pc7Var.y0;
        lc7 lc7Var = pc7Var.K;
        if (pc7Var.w && (vd2Var = pc7Var.Q) != null && vd2Var.getCurrentPosition() == null) {
            if (pc7Var.x) {
                ez1 ez1Var = pc7Var.S;
                if (ez1Var != null) {
                    ez1Var.setAlpha(0.0f);
                } else {
                    hl4 hl4Var = pc7Var.m0;
                    if (hl4Var != null) {
                        hl4Var.I(true);
                    }
                }
                pc7Var.x = false;
            }
            if (pc7Var.Q.getMessageObject() != null && pc7Var.Q.getMessageObject().D == 15) {
                textX = pc7Var.Q.getPhotoImage().L0;
                textY = pc7Var.Q.getPhotoImage().M0;
            } else {
                textX = pc7Var.Q.getTextX();
                textY = pc7Var.Q.getTextY();
            }
            float x = pc7Var.Q.getX() + lc7Var.getX() + textX;
            float y = pc7Var.Q.getY() + lc7Var.getY() + textY;
            float f9 = textX;
            if (pc7Var.Q.getMessageObject() != null) {
                pa7 messageObject = pc7Var.Q.getMessageObject();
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
                            TextPaint[] textPaintArr = nwb.y2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = nwb.y2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = nwb.y2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = nwb.y2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = nwb.y2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = nwb.y2[5];
                            break;
                    }
                } else {
                    textPaint = nwb.o2;
                }
            } else {
                c2 = 3;
                textPaint = nwb.o2;
            }
            float textSize = textPaint.getTextSize();
            ez1 ez1Var2 = pc7Var.S;
            if (ez1Var2 != null) {
                int[] iArr3 = this.T;
                ez1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = pc7Var.S.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = pc7Var.S.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = pc7Var.S.getMeasuredHeight() + i6;
                float U1 = bm.U1(paddingLeft, x, pc7Var.E);
                float U12 = bm.U1((pc7Var.S.getPaddingTop() + i5) - pc7Var.S.getScrollY(), y, pc7Var.E);
                float U13 = bm.U1(textSize2, textSize, pc7Var.E);
                f = textY;
                f3 = U12;
                f4 = f10;
                f5 = U13;
                f2 = U1;
            } else {
                hl4 hl4Var2 = pc7Var.m0;
                if (hl4Var2 != null) {
                    float[] fArr2 = (float[]) hl4Var2.b;
                    if (((boolean[]) hl4Var2.c)[0] && hl4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        dwc dwcVar = (dwc) ((oy) hl4Var2.d).d;
                        dwcVar.getLocationOnScreen(dwcVar.I3);
                        int[] iArr4 = dwcVar.I3;
                        f = textY;
                        fArr2[0] = iArr4[0] + dwcVar.e3;
                        float f11 = iArr4[1];
                        fArr2[1] = dwcVar.f3 + f11;
                        RectF rectF = dwcVar.j0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        hl4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((dwc) ((oy) pc7Var.m0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float U14 = bm.U1(fArr[0], x, pc7Var.E);
                    float U15 = bm.U1(fArr[1], y, pc7Var.E);
                    height = f12;
                    f2 = U14;
                    f3 = U15;
                    f5 = bm.U1(textSize3, textSize, pc7Var.E);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = pc7Var.E;
            if (pc7Var.v0 != null) {
                f4 = pc7Var.w0;
            }
            float U16 = bm.U1(f4, ((1.0f - lc7Var.getScaleY()) * lc7Var.getHeight()) + lc7Var.getY(), pc7Var.E);
            if (lc7Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float U17 = bm.U1(0.0f, f6, pc7Var.E);
            if (pc7Var.v0 != null) {
                height = pc7Var.x0;
            }
            float U18 = bm.U1(height, lc7Var.getY() + lc7Var.getHeight(), pc7Var.E);
            if (lc7Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float U19 = bm.U1(0.0f, f7, pc7Var.E);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, U16 + 1.0f, getWidth(), U18 - 1.0f, 255, 31);
            if (pc7Var.S != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-pc7Var.S.getX()) - pc7Var.S.getPaddingLeft(), ((-pc7Var.S.getY()) - pc7Var.S.getPaddingTop()) + pc7Var.S.getScrollY());
                float alpha = pc7Var.S.getAlpha();
                pc7Var.S.setAlpha(1.0f);
                if (pc7Var.E < 0.001f) {
                    if (pc7Var.V != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, pc7Var.S.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(pc7Var.S.getX() + pc7Var.S.getPaddingLeft(), 0.0f, ((pc7Var.S.getX() + pc7Var.S.getPaddingLeft()) + pc7Var.S.getWidth()) - pc7Var.S.getPaddingRight(), pc7Var.S.getHeight(), (int) op9.e(pc7Var.E, 0.1f, 1.0f, 255.0f), 31);
                        pc7Var.V.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(nwb.w0(nwb.Je, this.c0));
                        paint.setAlpha((int) op9.e(pc7Var.E, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(pc7Var.S.getPaddingLeft(), pc7Var.S.getY(), ((pc7Var.S.getX() + pc7Var.S.getPaddingLeft()) + pc7Var.S.getWidth()) - pc7Var.S.getPaddingRight(), pc7Var.S.getY() + pc7Var.S.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = pc7Var.U;
                if (cVar != null) {
                    cVar.a(canvas2, new ykc() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            pc7 pc7Var2 = kc7.this.d0;
                            canvas3.translate(pc7Var2.S.getX(), pc7Var2.S.getY() - pc7Var2.S.getScrollY());
                            float textSize4 = f5 / pc7Var2.S.getTextSize();
                            canvas3.scale(textSize4, textSize4, pc7Var2.S.getPaddingLeft(), pc7Var2.S.getPaddingTop());
                            pc7Var2.S.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                pc7Var.S.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (pc7Var.m0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((dwc) ((oy) pc7Var.m0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    hl4 hl4Var3 = pc7Var.m0;
                    if (!((boolean[]) hl4Var3.c)[0]) {
                        dwc dwcVar2 = (dwc) ((oy) hl4Var3.d).d;
                        StaticLayout staticLayout = dwcVar2.Q0;
                        TextPaint textPaint2 = dwcVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            dwcVar2.Q0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            pc7Var.Q.getTransitionParams().y0 = true;
            vd2 vd2Var2 = pc7Var.v0;
            if (vd2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float U110 = bm.U1(1.0f, lc7Var.getScaleX(), pc7Var.E);
                canvas2.scale(U110, U110, (-pc7Var.Q.getX()) + lc7Var.getWidth(), (-pc7Var.Q.getY()) + lc7Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (pc7Var.Q.K0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, pc7Var.Q.getPaddingTop());
                    pc7Var.Q.L0(canvas2, true, false);
                    canvas2.restore();
                }
                pc7Var.Q.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.U;
                vd2Var2.getLocationInWindow(iArr5);
                if (pc7Var.v0.getParent() instanceof View) {
                    i2 = (int) ((View) pc7Var.v0.getParent()).getTranslationY();
                } else {
                    i2 = 0;
                }
                int i7 = this.V;
                int[] iArr6 = this.W;
                if (i7 > i2 && iArr6[1] - iArr5[1] > i7) {
                    c3 = 0;
                } else {
                    c3 = 0;
                    iArr6[0] = iArr5[0];
                    iArr6[1] = iArr5[1];
                }
                this.V = i2;
                float U111 = bm.U1(pc7Var.Q.getX() + lc7Var.getX(), iArr6[c3], 1.0f - pc7Var.E);
                float U112 = bm.U1(pc7Var.Q.getY() + lc7Var.getY(), iArr6[1], 1.0f - pc7Var.E);
                canvas2.save();
                canvas2.translate(U111, U112);
                float U113 = bm.U1(1.0f, lc7Var.getScaleX(), pc7Var.E);
                canvas2.scale(U113, U113, (-pc7Var.Q.getX()) + lc7Var.getWidth(), (-pc7Var.Q.getY()) + lc7Var.getHeight());
                pc7Var.Q.getTransitionParams().L1 = 1.0f - pc7Var.E;
                pc7Var.Q.getTransitionParams().h0 = rect.left * pc7Var.E;
                pc7Var.Q.getTransitionParams().k0 = rect.top * pc7Var.E;
                pc7Var.Q.getTransitionParams().i0 = rect.right * pc7Var.E;
                ce2 transitionParams = pc7Var.Q.getTransitionParams();
                float f16 = pc7Var.E;
                transitionParams.j0 = rect.bottom * f16;
                pc7Var.Q.setTimeAlpha(1.0f - f16);
                if (pc7Var.Q.K0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, pc7Var.v0.getWidth(), pc7Var.v0.getHeight(), (int) (pc7Var.E * 255.0f), 31);
                    canvas2.translate(0.0f, pc7Var.Q.getPaddingTop());
                    pc7Var.Q.L0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, pc7Var.v0.getWidth(), pc7Var.v0.getHeight(), (int) ((1.0f - pc7Var.E) * 255.0f), 31);
                    canvas2.translate(0.0f, pc7Var.v0.getPaddingTop());
                    pc7Var.v0.L0(canvas2, true, false);
                    canvas2.restore();
                }
                pc7Var.Q.draw(canvas2);
                if (pc7Var.Q.getTransitionParams().x0) {
                    pc7Var.Q.g1(canvas2, 1.0f);
                    pc7Var.Q.z1(1.0f - pc7Var.E, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, U16, getWidth(), bm.M(14.0f) + U16);
            xo3 xo3Var = this.a0;
            xo3Var.r(canvas2, rectF2, 1, U17);
            rectF2.set(0.0f, U18 - bm.M(14.0f), getWidth(), U18);
            xo3Var.r(canvas2, rectF2, 3, U19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (pc7Var.w) {
            if (pc7Var.y) {
                pc7Var.o(r10, 1.0f);
                c = 0;
                pc7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = pc7Var.X.getWidth();
            pc7Var.X.getHeight();
            canvas2.translate(bm.U1(bm.M(6.0f) + (i8 - (width - gc7Var.m())), pc7Var.X.getX(), pc7Var.E), bm.U1(iArr[r10], pc7Var.X.getY(), pc7Var.E));
            if (pc7Var.s && pc7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, pc7Var.X.getWidth(), pc7Var.X.getHeight(), (int) (pc7Var.E * 255.0f), 31);
            }
            pc7Var.X.draw(canvas2);
            if (pc7Var.s && pc7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (pc7Var.l0 != null) {
            if (pc7Var.J == null) {
                pc7Var.J = new om(bm.M(24.0f), 23, this, false);
            }
            Rect rect2 = bm.Q;
            rect2.set((int) ((pc7Var.l0.right - bm.M(12.0f)) - bm.M(24.0f)), (int) ((pc7Var.l0.bottom - bm.M(12.0f)) - bm.M(24.0f)), (int) (pc7Var.l0.right - bm.M(12.0f)), (int) (pc7Var.l0.bottom - bm.M(12.0f)));
            RectF rectF3 = bm.P;
            rectF3.set(rect2);
            rectF3.inset(-bm.M(12.0f), -bm.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.b0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (pc7Var.J.e() * 30.0f * pc7Var.E));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            pc7Var.J.setBounds(rect2);
            om omVar = pc7Var.J;
            omVar.w = (int) (pc7Var.E * 255.0f);
            omVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pc7 pc7Var = this.d0;
        if (pc7Var.w) {
            if (view != pc7Var.X) {
                vd2 vd2Var = pc7Var.Q;
                if (view == vd2Var && vd2Var != null && vd2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
