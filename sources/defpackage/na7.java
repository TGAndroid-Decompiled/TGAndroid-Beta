package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class na7 extends osa {
    public final int[] q0;
    public final int[] r0;
    public int s0;
    public final int[] t0;
    public final no3 u0;
    public final Paint v0;
    public final rtb w0;
    public final sa7 x0;

    public na7(sa7 sa7Var, Context context, rtb rtbVar) {
        super(context, null);
        this.x0 = sa7Var;
        this.w0 = rtbVar;
        this.q0 = new int[2];
        this.r0 = new int[2];
        this.s0 = 0;
        this.t0 = new int[2];
        this.u0 = new no3((byte) 8);
        j63 j63Var = j63.f;
        this.v0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        ja7 ja7Var;
        ld2 ld2Var;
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
        sa7 sa7Var = this.x0;
        int[] iArr2 = sa7Var.r0;
        Paint paint = sa7Var.T;
        float[] fArr = sa7Var.s0;
        Rect rect = sa7Var.y0;
        oa7 oa7Var = sa7Var.K;
        if (sa7Var.w && (ld2Var = sa7Var.Q) != null && ld2Var.getCurrentPosition() == null) {
            if (sa7Var.x) {
                vy1 vy1Var = sa7Var.S;
                if (vy1Var != null) {
                    vy1Var.setAlpha(0.0f);
                } else {
                    pk4 pk4Var = sa7Var.m0;
                    if (pk4Var != null) {
                        pk4Var.I(true);
                    }
                }
                sa7Var.x = false;
            }
            if (sa7Var.Q.getMessageObject() != null && sa7Var.Q.getMessageObject().D == 15) {
                textX = sa7Var.Q.getPhotoImage().L0;
                textY = sa7Var.Q.getPhotoImage().M0;
            } else {
                textX = sa7Var.Q.getTextX();
                textY = sa7Var.Q.getTextY();
            }
            float x = sa7Var.Q.getX() + oa7Var.getX() + textX;
            float y = sa7Var.Q.getY() + oa7Var.getY() + textY;
            float f9 = textX;
            if (sa7Var.Q.getMessageObject() != null) {
                s87 messageObject = sa7Var.Q.getMessageObject();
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
                            TextPaint[] textPaintArr = wtb.y2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = wtb.y2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = wtb.y2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = wtb.y2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = wtb.y2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = wtb.y2[5];
                            break;
                    }
                } else {
                    textPaint = wtb.o2;
                }
            } else {
                c2 = 3;
                textPaint = wtb.o2;
            }
            float textSize = textPaint.getTextSize();
            vy1 vy1Var2 = sa7Var.S;
            if (vy1Var2 != null) {
                int[] iArr3 = this.q0;
                vy1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = sa7Var.S.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = sa7Var.S.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = sa7Var.S.getMeasuredHeight() + i6;
                float S1 = ol.S1(paddingLeft, x, sa7Var.E);
                float S12 = ol.S1((sa7Var.S.getPaddingTop() + i5) - sa7Var.S.getScrollY(), y, sa7Var.E);
                float S13 = ol.S1(textSize2, textSize, sa7Var.E);
                f = textY;
                f3 = S12;
                f4 = f10;
                f5 = S13;
                f2 = S1;
            } else {
                pk4 pk4Var2 = sa7Var.m0;
                if (pk4Var2 != null) {
                    float[] fArr2 = (float[]) pk4Var2.b;
                    if (((boolean[]) pk4Var2.c)[0] && pk4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        ntc ntcVar = (ntc) ((dy) pk4Var2.d).d;
                        ntcVar.getLocationOnScreen(ntcVar.I3);
                        int[] iArr4 = ntcVar.I3;
                        f = textY;
                        fArr2[0] = iArr4[0] + ntcVar.e3;
                        float f11 = iArr4[1];
                        fArr2[1] = ntcVar.f3 + f11;
                        RectF rectF = ntcVar.j0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        pk4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((ntc) ((dy) sa7Var.m0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float S14 = ol.S1(fArr[0], x, sa7Var.E);
                    float S15 = ol.S1(fArr[1], y, sa7Var.E);
                    height = f12;
                    f2 = S14;
                    f3 = S15;
                    f5 = ol.S1(textSize3, textSize, sa7Var.E);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = sa7Var.E;
            if (sa7Var.v0 != null) {
                f4 = sa7Var.w0;
            }
            float S16 = ol.S1(f4, ((1.0f - oa7Var.getScaleY()) * oa7Var.getHeight()) + oa7Var.getY(), sa7Var.E);
            if (oa7Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float S17 = ol.S1(0.0f, f6, sa7Var.E);
            if (sa7Var.v0 != null) {
                height = sa7Var.x0;
            }
            float S18 = ol.S1(height, oa7Var.getY() + oa7Var.getHeight(), sa7Var.E);
            if (oa7Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float S19 = ol.S1(0.0f, f7, sa7Var.E);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, S16 + 1.0f, getWidth(), S18 - 1.0f, 255, 31);
            if (sa7Var.S != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-sa7Var.S.getX()) - sa7Var.S.getPaddingLeft(), ((-sa7Var.S.getY()) - sa7Var.S.getPaddingTop()) + sa7Var.S.getScrollY());
                float alpha = sa7Var.S.getAlpha();
                sa7Var.S.setAlpha(1.0f);
                if (sa7Var.E < 0.001f) {
                    if (sa7Var.V != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, sa7Var.S.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(sa7Var.S.getX() + sa7Var.S.getPaddingLeft(), 0.0f, ((sa7Var.S.getX() + sa7Var.S.getPaddingLeft()) + sa7Var.S.getWidth()) - sa7Var.S.getPaddingRight(), sa7Var.S.getHeight(), (int) cn9.e(sa7Var.E, 0.1f, 1.0f, 255.0f), 31);
                        sa7Var.V.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(wtb.v0(wtb.Je, this.w0));
                        paint.setAlpha((int) cn9.e(sa7Var.E, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(sa7Var.S.getPaddingLeft(), sa7Var.S.getY(), ((sa7Var.S.getX() + sa7Var.S.getPaddingLeft()) + sa7Var.S.getWidth()) - sa7Var.S.getPaddingRight(), sa7Var.S.getY() + sa7Var.S.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = sa7Var.U;
                if (cVar != null) {
                    cVar.a(canvas2, new hic() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            sa7 sa7Var2 = na7.this.x0;
                            canvas3.translate(sa7Var2.S.getX(), sa7Var2.S.getY() - sa7Var2.S.getScrollY());
                            float textSize4 = f5 / sa7Var2.S.getTextSize();
                            canvas3.scale(textSize4, textSize4, sa7Var2.S.getPaddingLeft(), sa7Var2.S.getPaddingTop());
                            sa7Var2.S.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                sa7Var.S.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (sa7Var.m0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((ntc) ((dy) sa7Var.m0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    pk4 pk4Var3 = sa7Var.m0;
                    if (!((boolean[]) pk4Var3.c)[0]) {
                        ntc ntcVar2 = (ntc) ((dy) pk4Var3.d).d;
                        StaticLayout staticLayout = ntcVar2.Q0;
                        TextPaint textPaint2 = ntcVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            ntcVar2.Q0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            sa7Var.Q.getTransitionParams().y0 = true;
            ld2 ld2Var2 = sa7Var.v0;
            if (ld2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float S110 = ol.S1(1.0f, oa7Var.getScaleX(), sa7Var.E);
                canvas2.scale(S110, S110, (-sa7Var.Q.getX()) + oa7Var.getWidth(), (-sa7Var.Q.getY()) + oa7Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (sa7Var.Q.L0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, sa7Var.Q.getPaddingTop());
                    sa7Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                }
                sa7Var.Q.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.r0;
                ld2Var2.getLocationInWindow(iArr5);
                if (sa7Var.v0.getParent() instanceof View) {
                    i2 = (int) ((View) sa7Var.v0.getParent()).getTranslationY();
                } else {
                    i2 = 0;
                }
                int i7 = this.s0;
                int[] iArr6 = this.t0;
                if (i7 > i2 && iArr6[1] - iArr5[1] > i7) {
                    c3 = 0;
                } else {
                    c3 = 0;
                    iArr6[0] = iArr5[0];
                    iArr6[1] = iArr5[1];
                }
                this.s0 = i2;
                float S111 = ol.S1(sa7Var.Q.getX() + oa7Var.getX(), iArr6[c3], 1.0f - sa7Var.E);
                float S112 = ol.S1(sa7Var.Q.getY() + oa7Var.getY(), iArr6[1], 1.0f - sa7Var.E);
                canvas2.save();
                canvas2.translate(S111, S112);
                float S113 = ol.S1(1.0f, oa7Var.getScaleX(), sa7Var.E);
                canvas2.scale(S113, S113, (-sa7Var.Q.getX()) + oa7Var.getWidth(), (-sa7Var.Q.getY()) + oa7Var.getHeight());
                sa7Var.Q.getTransitionParams().L1 = 1.0f - sa7Var.E;
                sa7Var.Q.getTransitionParams().h0 = rect.left * sa7Var.E;
                sa7Var.Q.getTransitionParams().k0 = rect.top * sa7Var.E;
                sa7Var.Q.getTransitionParams().i0 = rect.right * sa7Var.E;
                sd2 transitionParams = sa7Var.Q.getTransitionParams();
                float f16 = sa7Var.E;
                transitionParams.j0 = rect.bottom * f16;
                sa7Var.Q.setTimeAlpha(1.0f - f16);
                if (sa7Var.Q.L0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, sa7Var.v0.getWidth(), sa7Var.v0.getHeight(), (int) (sa7Var.E * 255.0f), 31);
                    canvas2.translate(0.0f, sa7Var.Q.getPaddingTop());
                    sa7Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, sa7Var.v0.getWidth(), sa7Var.v0.getHeight(), (int) ((1.0f - sa7Var.E) * 255.0f), 31);
                    canvas2.translate(0.0f, sa7Var.v0.getPaddingTop());
                    sa7Var.v0.M0(canvas2, true, false);
                    canvas2.restore();
                }
                sa7Var.Q.draw(canvas2);
                if (sa7Var.Q.getTransitionParams().x0) {
                    sa7Var.Q.h1(canvas2, 1.0f);
                    sa7Var.Q.A1(1.0f - sa7Var.E, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = ol.P;
            rectF2.set(0.0f, S16, getWidth(), ol.M(14.0f) + S16);
            no3 no3Var = this.u0;
            no3Var.r(canvas2, rectF2, 1, S17);
            rectF2.set(0.0f, S18 - ol.M(14.0f), getWidth(), S18);
            no3Var.r(canvas2, rectF2, 3, S19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (sa7Var.w) {
            if (sa7Var.y) {
                sa7Var.o(r10, 1.0f);
                c = 0;
                sa7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = sa7Var.X.getWidth();
            sa7Var.X.getHeight();
            canvas2.translate(ol.S1(ol.M(6.0f) + (i8 - (width - ja7Var.m())), sa7Var.X.getX(), sa7Var.E), ol.S1(iArr[r10], sa7Var.X.getY(), sa7Var.E));
            if (sa7Var.s && sa7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, sa7Var.X.getWidth(), sa7Var.X.getHeight(), (int) (sa7Var.E * 255.0f), 31);
            }
            sa7Var.X.draw(canvas2);
            if (sa7Var.s && sa7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (sa7Var.l0 != null) {
            if (sa7Var.J == null) {
                sa7Var.J = new bm(ol.M(24.0f), 23, this, false);
            }
            Rect rect2 = ol.Q;
            rect2.set((int) ((sa7Var.l0.right - ol.M(12.0f)) - ol.M(24.0f)), (int) ((sa7Var.l0.bottom - ol.M(12.0f)) - ol.M(24.0f)), (int) (sa7Var.l0.right - ol.M(12.0f)), (int) (sa7Var.l0.bottom - ol.M(12.0f)));
            RectF rectF3 = ol.P;
            rectF3.set(rect2);
            rectF3.inset(-ol.M(12.0f), -ol.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.v0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (sa7Var.J.e() * 30.0f * sa7Var.E));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            sa7Var.J.setBounds(rect2);
            bm bmVar = sa7Var.J;
            bmVar.w = (int) (sa7Var.E * 255.0f);
            bmVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        sa7 sa7Var = this.x0;
        if (sa7Var.w) {
            if (view != sa7Var.X) {
                ld2 ld2Var = sa7Var.Q;
                if (view == ld2Var && ld2Var != null && ld2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
