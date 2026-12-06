package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class fb7 extends kua {
    public final int[] T;
    public final int[] U;
    public int V;
    public final int[] W;
    public final uo3 a0;
    public final Paint b0;
    public final nvb c0;
    public final kb7 d0;

    public fb7(kb7 kb7Var, Context context, nvb nvbVar) {
        super(context, null);
        this.d0 = kb7Var;
        this.c0 = nvbVar;
        this.T = new int[2];
        this.U = new int[2];
        this.V = 0;
        this.W = new int[2];
        this.a0 = new uo3((byte) 8);
        n63 n63Var = n63.f;
        this.b0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        bb7 bb7Var;
        qd2 qd2Var;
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
        kb7 kb7Var = this.d0;
        int[] iArr2 = kb7Var.r0;
        Paint paint = kb7Var.T;
        float[] fArr = kb7Var.s0;
        Rect rect = kb7Var.y0;
        gb7 gb7Var = kb7Var.K;
        if (kb7Var.w && (qd2Var = kb7Var.Q) != null && qd2Var.getCurrentPosition() == null) {
            if (kb7Var.x) {
                az1 az1Var = kb7Var.S;
                if (az1Var != null) {
                    az1Var.setAlpha(0.0f);
                } else {
                    dl4 dl4Var = kb7Var.m0;
                    if (dl4Var != null) {
                        dl4Var.I(true);
                    }
                }
                kb7Var.x = false;
            }
            if (kb7Var.Q.getMessageObject() != null && kb7Var.Q.getMessageObject().D == 15) {
                textX = kb7Var.Q.getPhotoImage().L0;
                textY = kb7Var.Q.getPhotoImage().M0;
            } else {
                textX = kb7Var.Q.getTextX();
                textY = kb7Var.Q.getTextY();
            }
            float x = kb7Var.Q.getX() + gb7Var.getX() + textX;
            float y = kb7Var.Q.getY() + gb7Var.getY() + textY;
            float f9 = textX;
            if (kb7Var.Q.getMessageObject() != null) {
                k97 messageObject = kb7Var.Q.getMessageObject();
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
                            TextPaint[] textPaintArr = svb.y2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = svb.y2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = svb.y2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = svb.y2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = svb.y2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = svb.y2[5];
                            break;
                    }
                } else {
                    textPaint = svb.o2;
                }
            } else {
                c2 = 3;
                textPaint = svb.o2;
            }
            float textSize = textPaint.getTextSize();
            az1 az1Var2 = kb7Var.S;
            if (az1Var2 != null) {
                int[] iArr3 = this.T;
                az1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = kb7Var.S.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = kb7Var.S.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = kb7Var.S.getMeasuredHeight() + i6;
                float T1 = ul.T1(paddingLeft, x, kb7Var.E);
                float T12 = ul.T1((kb7Var.S.getPaddingTop() + i5) - kb7Var.S.getScrollY(), y, kb7Var.E);
                float T13 = ul.T1(textSize2, textSize, kb7Var.E);
                f = textY;
                f3 = T12;
                f4 = f10;
                f5 = T13;
                f2 = T1;
            } else {
                dl4 dl4Var2 = kb7Var.m0;
                if (dl4Var2 != null) {
                    float[] fArr2 = (float[]) dl4Var2.b;
                    if (((boolean[]) dl4Var2.c)[0] && dl4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        kvc kvcVar = (kvc) ((jy) dl4Var2.d).d;
                        kvcVar.getLocationOnScreen(kvcVar.I3);
                        int[] iArr4 = kvcVar.I3;
                        f = textY;
                        fArr2[0] = iArr4[0] + kvcVar.e3;
                        float f11 = iArr4[1];
                        fArr2[1] = kvcVar.f3 + f11;
                        RectF rectF = kvcVar.j0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        dl4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((kvc) ((jy) kb7Var.m0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float T14 = ul.T1(fArr[0], x, kb7Var.E);
                    float T15 = ul.T1(fArr[1], y, kb7Var.E);
                    height = f12;
                    f2 = T14;
                    f3 = T15;
                    f5 = ul.T1(textSize3, textSize, kb7Var.E);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = kb7Var.E;
            if (kb7Var.v0 != null) {
                f4 = kb7Var.w0;
            }
            float T16 = ul.T1(f4, ((1.0f - gb7Var.getScaleY()) * gb7Var.getHeight()) + gb7Var.getY(), kb7Var.E);
            if (gb7Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float T17 = ul.T1(0.0f, f6, kb7Var.E);
            if (kb7Var.v0 != null) {
                height = kb7Var.x0;
            }
            float T18 = ul.T1(height, gb7Var.getY() + gb7Var.getHeight(), kb7Var.E);
            if (gb7Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float T19 = ul.T1(0.0f, f7, kb7Var.E);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, T16 + 1.0f, getWidth(), T18 - 1.0f, 255, 31);
            if (kb7Var.S != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-kb7Var.S.getX()) - kb7Var.S.getPaddingLeft(), ((-kb7Var.S.getY()) - kb7Var.S.getPaddingTop()) + kb7Var.S.getScrollY());
                float alpha = kb7Var.S.getAlpha();
                kb7Var.S.setAlpha(1.0f);
                if (kb7Var.E < 0.001f) {
                    if (kb7Var.V != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, kb7Var.S.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(kb7Var.S.getX() + kb7Var.S.getPaddingLeft(), 0.0f, ((kb7Var.S.getX() + kb7Var.S.getPaddingLeft()) + kb7Var.S.getWidth()) - kb7Var.S.getPaddingRight(), kb7Var.S.getHeight(), (int) to9.e(kb7Var.E, 0.1f, 1.0f, 255.0f), 31);
                        kb7Var.V.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(svb.w0(svb.Je, this.c0));
                        paint.setAlpha((int) to9.e(kb7Var.E, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(kb7Var.S.getPaddingLeft(), kb7Var.S.getY(), ((kb7Var.S.getX() + kb7Var.S.getPaddingLeft()) + kb7Var.S.getWidth()) - kb7Var.S.getPaddingRight(), kb7Var.S.getY() + kb7Var.S.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = kb7Var.U;
                if (cVar != null) {
                    cVar.a(canvas2, new ekc() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            kb7 kb7Var2 = fb7.this.d0;
                            canvas3.translate(kb7Var2.S.getX(), kb7Var2.S.getY() - kb7Var2.S.getScrollY());
                            float textSize4 = f5 / kb7Var2.S.getTextSize();
                            canvas3.scale(textSize4, textSize4, kb7Var2.S.getPaddingLeft(), kb7Var2.S.getPaddingTop());
                            kb7Var2.S.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                kb7Var.S.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (kb7Var.m0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((kvc) ((jy) kb7Var.m0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    dl4 dl4Var3 = kb7Var.m0;
                    if (!((boolean[]) dl4Var3.c)[0]) {
                        kvc kvcVar2 = (kvc) ((jy) dl4Var3.d).d;
                        StaticLayout staticLayout = kvcVar2.Q0;
                        TextPaint textPaint2 = kvcVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            kvcVar2.Q0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            kb7Var.Q.getTransitionParams().y0 = true;
            qd2 qd2Var2 = kb7Var.v0;
            if (qd2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float T110 = ul.T1(1.0f, gb7Var.getScaleX(), kb7Var.E);
                canvas2.scale(T110, T110, (-kb7Var.Q.getX()) + gb7Var.getWidth(), (-kb7Var.Q.getY()) + gb7Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (kb7Var.Q.K0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, kb7Var.Q.getPaddingTop());
                    kb7Var.Q.L0(canvas2, true, false);
                    canvas2.restore();
                }
                kb7Var.Q.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.U;
                qd2Var2.getLocationInWindow(iArr5);
                if (kb7Var.v0.getParent() instanceof View) {
                    i2 = (int) ((View) kb7Var.v0.getParent()).getTranslationY();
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
                float T111 = ul.T1(kb7Var.Q.getX() + gb7Var.getX(), iArr6[c3], 1.0f - kb7Var.E);
                float T112 = ul.T1(kb7Var.Q.getY() + gb7Var.getY(), iArr6[1], 1.0f - kb7Var.E);
                canvas2.save();
                canvas2.translate(T111, T112);
                float T113 = ul.T1(1.0f, gb7Var.getScaleX(), kb7Var.E);
                canvas2.scale(T113, T113, (-kb7Var.Q.getX()) + gb7Var.getWidth(), (-kb7Var.Q.getY()) + gb7Var.getHeight());
                kb7Var.Q.getTransitionParams().L1 = 1.0f - kb7Var.E;
                kb7Var.Q.getTransitionParams().h0 = rect.left * kb7Var.E;
                kb7Var.Q.getTransitionParams().k0 = rect.top * kb7Var.E;
                kb7Var.Q.getTransitionParams().i0 = rect.right * kb7Var.E;
                xd2 transitionParams = kb7Var.Q.getTransitionParams();
                float f16 = kb7Var.E;
                transitionParams.j0 = rect.bottom * f16;
                kb7Var.Q.setTimeAlpha(1.0f - f16);
                if (kb7Var.Q.K0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, kb7Var.v0.getWidth(), kb7Var.v0.getHeight(), (int) (kb7Var.E * 255.0f), 31);
                    canvas2.translate(0.0f, kb7Var.Q.getPaddingTop());
                    kb7Var.Q.L0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, kb7Var.v0.getWidth(), kb7Var.v0.getHeight(), (int) ((1.0f - kb7Var.E) * 255.0f), 31);
                    canvas2.translate(0.0f, kb7Var.v0.getPaddingTop());
                    kb7Var.v0.L0(canvas2, true, false);
                    canvas2.restore();
                }
                kb7Var.Q.draw(canvas2);
                if (kb7Var.Q.getTransitionParams().x0) {
                    kb7Var.Q.g1(canvas2, 1.0f);
                    kb7Var.Q.z1(1.0f - kb7Var.E, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = ul.P;
            rectF2.set(0.0f, T16, getWidth(), ul.M(14.0f) + T16);
            uo3 uo3Var = this.a0;
            uo3Var.r(canvas2, rectF2, 1, T17);
            rectF2.set(0.0f, T18 - ul.M(14.0f), getWidth(), T18);
            uo3Var.r(canvas2, rectF2, 3, T19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (kb7Var.w) {
            if (kb7Var.y) {
                kb7Var.o(r10, 1.0f);
                c = 0;
                kb7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = kb7Var.X.getWidth();
            kb7Var.X.getHeight();
            canvas2.translate(ul.T1(ul.M(6.0f) + (i8 - (width - bb7Var.m())), kb7Var.X.getX(), kb7Var.E), ul.T1(iArr[r10], kb7Var.X.getY(), kb7Var.E));
            if (kb7Var.s && kb7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, kb7Var.X.getWidth(), kb7Var.X.getHeight(), (int) (kb7Var.E * 255.0f), 31);
            }
            kb7Var.X.draw(canvas2);
            if (kb7Var.s && kb7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (kb7Var.l0 != null) {
            if (kb7Var.J == null) {
                kb7Var.J = new hm(ul.M(24.0f), 23, this, false);
            }
            Rect rect2 = ul.Q;
            rect2.set((int) ((kb7Var.l0.right - ul.M(12.0f)) - ul.M(24.0f)), (int) ((kb7Var.l0.bottom - ul.M(12.0f)) - ul.M(24.0f)), (int) (kb7Var.l0.right - ul.M(12.0f)), (int) (kb7Var.l0.bottom - ul.M(12.0f)));
            RectF rectF3 = ul.P;
            rectF3.set(rect2);
            rectF3.inset(-ul.M(12.0f), -ul.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.b0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (kb7Var.J.e() * 30.0f * kb7Var.E));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            kb7Var.J.setBounds(rect2);
            hm hmVar = kb7Var.J;
            hmVar.w = (int) (kb7Var.E * 255.0f);
            hmVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        kb7 kb7Var = this.d0;
        if (kb7Var.w) {
            if (view != kb7Var.X) {
                qd2 qd2Var = kb7Var.Q;
                if (view == qd2Var && qd2Var != null && qd2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
