package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class oa7 extends psa {
    public final int[] q0;
    public final int[] r0;
    public int s0;
    public final int[] t0;
    public final no3 u0;
    public final Paint v0;
    public final stb w0;
    public final ta7 x0;

    public oa7(ta7 ta7Var, Context context, stb stbVar) {
        super(context, null);
        this.x0 = ta7Var;
        this.w0 = stbVar;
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
        ka7 ka7Var;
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
        ta7 ta7Var = this.x0;
        int[] iArr2 = ta7Var.r0;
        Paint paint = ta7Var.T;
        float[] fArr = ta7Var.s0;
        Rect rect = ta7Var.y0;
        pa7 pa7Var = ta7Var.K;
        if (ta7Var.w && (ld2Var = ta7Var.Q) != null && ld2Var.getCurrentPosition() == null) {
            if (ta7Var.x) {
                vy1 vy1Var = ta7Var.S;
                if (vy1Var != null) {
                    vy1Var.setAlpha(0.0f);
                } else {
                    qk4 qk4Var = ta7Var.m0;
                    if (qk4Var != null) {
                        qk4Var.I(true);
                    }
                }
                ta7Var.x = false;
            }
            if (ta7Var.Q.getMessageObject() != null && ta7Var.Q.getMessageObject().D == 15) {
                textX = ta7Var.Q.getPhotoImage().L0;
                textY = ta7Var.Q.getPhotoImage().M0;
            } else {
                textX = ta7Var.Q.getTextX();
                textY = ta7Var.Q.getTextY();
            }
            float x = ta7Var.Q.getX() + pa7Var.getX() + textX;
            float y = ta7Var.Q.getY() + pa7Var.getY() + textY;
            float f9 = textX;
            if (ta7Var.Q.getMessageObject() != null) {
                t87 messageObject = ta7Var.Q.getMessageObject();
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
                            TextPaint[] textPaintArr = xtb.y2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = xtb.y2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = xtb.y2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = xtb.y2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = xtb.y2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = xtb.y2[5];
                            break;
                    }
                } else {
                    textPaint = xtb.o2;
                }
            } else {
                c2 = 3;
                textPaint = xtb.o2;
            }
            float textSize = textPaint.getTextSize();
            vy1 vy1Var2 = ta7Var.S;
            if (vy1Var2 != null) {
                int[] iArr3 = this.q0;
                vy1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = ta7Var.S.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = ta7Var.S.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = ta7Var.S.getMeasuredHeight() + i6;
                float S1 = ol.S1(paddingLeft, x, ta7Var.E);
                float S12 = ol.S1((ta7Var.S.getPaddingTop() + i5) - ta7Var.S.getScrollY(), y, ta7Var.E);
                float S13 = ol.S1(textSize2, textSize, ta7Var.E);
                f = textY;
                f3 = S12;
                f4 = f10;
                f5 = S13;
                f2 = S1;
            } else {
                qk4 qk4Var2 = ta7Var.m0;
                if (qk4Var2 != null) {
                    float[] fArr2 = (float[]) qk4Var2.b;
                    if (((boolean[]) qk4Var2.c)[0] && qk4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        otc otcVar = (otc) ((dy) qk4Var2.d).d;
                        otcVar.getLocationOnScreen(otcVar.I3);
                        int[] iArr4 = otcVar.I3;
                        f = textY;
                        fArr2[0] = iArr4[0] + otcVar.e3;
                        float f11 = iArr4[1];
                        fArr2[1] = otcVar.f3 + f11;
                        RectF rectF = otcVar.j0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        qk4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((otc) ((dy) ta7Var.m0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float S14 = ol.S1(fArr[0], x, ta7Var.E);
                    float S15 = ol.S1(fArr[1], y, ta7Var.E);
                    height = f12;
                    f2 = S14;
                    f3 = S15;
                    f5 = ol.S1(textSize3, textSize, ta7Var.E);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = ta7Var.E;
            if (ta7Var.v0 != null) {
                f4 = ta7Var.w0;
            }
            float S16 = ol.S1(f4, ((1.0f - pa7Var.getScaleY()) * pa7Var.getHeight()) + pa7Var.getY(), ta7Var.E);
            if (pa7Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float S17 = ol.S1(0.0f, f6, ta7Var.E);
            if (ta7Var.v0 != null) {
                height = ta7Var.x0;
            }
            float S18 = ol.S1(height, pa7Var.getY() + pa7Var.getHeight(), ta7Var.E);
            if (pa7Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float S19 = ol.S1(0.0f, f7, ta7Var.E);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, S16 + 1.0f, getWidth(), S18 - 1.0f, 255, 31);
            if (ta7Var.S != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-ta7Var.S.getX()) - ta7Var.S.getPaddingLeft(), ((-ta7Var.S.getY()) - ta7Var.S.getPaddingTop()) + ta7Var.S.getScrollY());
                float alpha = ta7Var.S.getAlpha();
                ta7Var.S.setAlpha(1.0f);
                if (ta7Var.E < 0.001f) {
                    if (ta7Var.V != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, ta7Var.S.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(ta7Var.S.getX() + ta7Var.S.getPaddingLeft(), 0.0f, ((ta7Var.S.getX() + ta7Var.S.getPaddingLeft()) + ta7Var.S.getWidth()) - ta7Var.S.getPaddingRight(), ta7Var.S.getHeight(), (int) dn9.e(ta7Var.E, 0.1f, 1.0f, 255.0f), 31);
                        ta7Var.V.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(xtb.v0(xtb.Je, this.w0));
                        paint.setAlpha((int) dn9.e(ta7Var.E, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(ta7Var.S.getPaddingLeft(), ta7Var.S.getY(), ((ta7Var.S.getX() + ta7Var.S.getPaddingLeft()) + ta7Var.S.getWidth()) - ta7Var.S.getPaddingRight(), ta7Var.S.getY() + ta7Var.S.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = ta7Var.U;
                if (cVar != null) {
                    cVar.a(canvas2, new iic() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            ta7 ta7Var2 = oa7.this.x0;
                            canvas3.translate(ta7Var2.S.getX(), ta7Var2.S.getY() - ta7Var2.S.getScrollY());
                            float textSize4 = f5 / ta7Var2.S.getTextSize();
                            canvas3.scale(textSize4, textSize4, ta7Var2.S.getPaddingLeft(), ta7Var2.S.getPaddingTop());
                            ta7Var2.S.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                ta7Var.S.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (ta7Var.m0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((otc) ((dy) ta7Var.m0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    qk4 qk4Var3 = ta7Var.m0;
                    if (!((boolean[]) qk4Var3.c)[0]) {
                        otc otcVar2 = (otc) ((dy) qk4Var3.d).d;
                        StaticLayout staticLayout = otcVar2.Q0;
                        TextPaint textPaint2 = otcVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            otcVar2.Q0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            ta7Var.Q.getTransitionParams().y0 = true;
            ld2 ld2Var2 = ta7Var.v0;
            if (ld2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float S110 = ol.S1(1.0f, pa7Var.getScaleX(), ta7Var.E);
                canvas2.scale(S110, S110, (-ta7Var.Q.getX()) + pa7Var.getWidth(), (-ta7Var.Q.getY()) + pa7Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (ta7Var.Q.L0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, ta7Var.Q.getPaddingTop());
                    ta7Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                }
                ta7Var.Q.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.r0;
                ld2Var2.getLocationInWindow(iArr5);
                if (ta7Var.v0.getParent() instanceof View) {
                    i2 = (int) ((View) ta7Var.v0.getParent()).getTranslationY();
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
                float S111 = ol.S1(ta7Var.Q.getX() + pa7Var.getX(), iArr6[c3], 1.0f - ta7Var.E);
                float S112 = ol.S1(ta7Var.Q.getY() + pa7Var.getY(), iArr6[1], 1.0f - ta7Var.E);
                canvas2.save();
                canvas2.translate(S111, S112);
                float S113 = ol.S1(1.0f, pa7Var.getScaleX(), ta7Var.E);
                canvas2.scale(S113, S113, (-ta7Var.Q.getX()) + pa7Var.getWidth(), (-ta7Var.Q.getY()) + pa7Var.getHeight());
                ta7Var.Q.getTransitionParams().L1 = 1.0f - ta7Var.E;
                ta7Var.Q.getTransitionParams().h0 = rect.left * ta7Var.E;
                ta7Var.Q.getTransitionParams().k0 = rect.top * ta7Var.E;
                ta7Var.Q.getTransitionParams().i0 = rect.right * ta7Var.E;
                sd2 transitionParams = ta7Var.Q.getTransitionParams();
                float f16 = ta7Var.E;
                transitionParams.j0 = rect.bottom * f16;
                ta7Var.Q.setTimeAlpha(1.0f - f16);
                if (ta7Var.Q.L0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, ta7Var.v0.getWidth(), ta7Var.v0.getHeight(), (int) (ta7Var.E * 255.0f), 31);
                    canvas2.translate(0.0f, ta7Var.Q.getPaddingTop());
                    ta7Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, ta7Var.v0.getWidth(), ta7Var.v0.getHeight(), (int) ((1.0f - ta7Var.E) * 255.0f), 31);
                    canvas2.translate(0.0f, ta7Var.v0.getPaddingTop());
                    ta7Var.v0.M0(canvas2, true, false);
                    canvas2.restore();
                }
                ta7Var.Q.draw(canvas2);
                if (ta7Var.Q.getTransitionParams().x0) {
                    ta7Var.Q.h1(canvas2, 1.0f);
                    ta7Var.Q.A1(1.0f - ta7Var.E, canvas2, true);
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
        if (ta7Var.w) {
            if (ta7Var.y) {
                ta7Var.o(r10, 1.0f);
                c = 0;
                ta7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = ta7Var.X.getWidth();
            ta7Var.X.getHeight();
            canvas2.translate(ol.S1(ol.M(6.0f) + (i8 - (width - ka7Var.m())), ta7Var.X.getX(), ta7Var.E), ol.S1(iArr[r10], ta7Var.X.getY(), ta7Var.E));
            if (ta7Var.s && ta7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, ta7Var.X.getWidth(), ta7Var.X.getHeight(), (int) (ta7Var.E * 255.0f), 31);
            }
            ta7Var.X.draw(canvas2);
            if (ta7Var.s && ta7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (ta7Var.l0 != null) {
            if (ta7Var.J == null) {
                ta7Var.J = new bm(ol.M(24.0f), 23, this, false);
            }
            Rect rect2 = ol.Q;
            rect2.set((int) ((ta7Var.l0.right - ol.M(12.0f)) - ol.M(24.0f)), (int) ((ta7Var.l0.bottom - ol.M(12.0f)) - ol.M(24.0f)), (int) (ta7Var.l0.right - ol.M(12.0f)), (int) (ta7Var.l0.bottom - ol.M(12.0f)));
            RectF rectF3 = ol.P;
            rectF3.set(rect2);
            rectF3.inset(-ol.M(12.0f), -ol.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.v0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (ta7Var.J.e() * 30.0f * ta7Var.E));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            ta7Var.J.setBounds(rect2);
            bm bmVar = ta7Var.J;
            bmVar.w = (int) (ta7Var.E * 255.0f);
            bmVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ta7 ta7Var = this.x0;
        if (ta7Var.w) {
            if (view != ta7Var.X) {
                ld2 ld2Var = ta7Var.Q;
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
