package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class pa7 extends psa {
    public final int[] q0;
    public final int[] r0;
    public int s0;
    public final int[] t0;
    public final oo3 u0;
    public final Paint v0;
    public final stb w0;
    public final ua7 x0;

    public pa7(ua7 ua7Var, Context context, stb stbVar) {
        super(context, null);
        this.x0 = ua7Var;
        this.w0 = stbVar;
        this.q0 = new int[2];
        this.r0 = new int[2];
        this.s0 = 0;
        this.t0 = new int[2];
        this.u0 = new oo3((byte) 8);
        k63 k63Var = k63.f;
        this.v0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        la7 la7Var;
        md2 md2Var;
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
        ua7 ua7Var = this.x0;
        int[] iArr2 = ua7Var.r0;
        Paint paint = ua7Var.T;
        float[] fArr = ua7Var.s0;
        Rect rect = ua7Var.y0;
        qa7 qa7Var = ua7Var.K;
        if (ua7Var.w && (md2Var = ua7Var.Q) != null && md2Var.getCurrentPosition() == null) {
            if (ua7Var.x) {
                wy1 wy1Var = ua7Var.S;
                if (wy1Var != null) {
                    wy1Var.setAlpha(0.0f);
                } else {
                    qk4 qk4Var = ua7Var.m0;
                    if (qk4Var != null) {
                        qk4Var.I(true);
                    }
                }
                ua7Var.x = false;
            }
            if (ua7Var.Q.getMessageObject() != null && ua7Var.Q.getMessageObject().D == 15) {
                textX = ua7Var.Q.getPhotoImage().L0;
                textY = ua7Var.Q.getPhotoImage().M0;
            } else {
                textX = ua7Var.Q.getTextX();
                textY = ua7Var.Q.getTextY();
            }
            float x = ua7Var.Q.getX() + qa7Var.getX() + textX;
            float y = ua7Var.Q.getY() + qa7Var.getY() + textY;
            float f9 = textX;
            if (ua7Var.Q.getMessageObject() != null) {
                u87 messageObject = ua7Var.Q.getMessageObject();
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
            wy1 wy1Var2 = ua7Var.S;
            if (wy1Var2 != null) {
                int[] iArr3 = this.q0;
                wy1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = ua7Var.S.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = ua7Var.S.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = ua7Var.S.getMeasuredHeight() + i6;
                float T1 = pl.T1(paddingLeft, x, ua7Var.E);
                float T12 = pl.T1((ua7Var.S.getPaddingTop() + i5) - ua7Var.S.getScrollY(), y, ua7Var.E);
                float T13 = pl.T1(textSize2, textSize, ua7Var.E);
                f = textY;
                f3 = T12;
                f4 = f10;
                f5 = T13;
                f2 = T1;
            } else {
                qk4 qk4Var2 = ua7Var.m0;
                if (qk4Var2 != null) {
                    float[] fArr2 = (float[]) qk4Var2.b;
                    if (((boolean[]) qk4Var2.c)[0] && qk4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        otc otcVar = (otc) ((ey) qk4Var2.d).d;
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
                    float textSize3 = ((otc) ((ey) ua7Var.m0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float T14 = pl.T1(fArr[0], x, ua7Var.E);
                    float T15 = pl.T1(fArr[1], y, ua7Var.E);
                    height = f12;
                    f2 = T14;
                    f3 = T15;
                    f5 = pl.T1(textSize3, textSize, ua7Var.E);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = ua7Var.E;
            if (ua7Var.v0 != null) {
                f4 = ua7Var.w0;
            }
            float T16 = pl.T1(f4, ((1.0f - qa7Var.getScaleY()) * qa7Var.getHeight()) + qa7Var.getY(), ua7Var.E);
            if (qa7Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float T17 = pl.T1(0.0f, f6, ua7Var.E);
            if (ua7Var.v0 != null) {
                height = ua7Var.x0;
            }
            float T18 = pl.T1(height, qa7Var.getY() + qa7Var.getHeight(), ua7Var.E);
            if (qa7Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float T19 = pl.T1(0.0f, f7, ua7Var.E);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, T16 + 1.0f, getWidth(), T18 - 1.0f, 255, 31);
            if (ua7Var.S != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-ua7Var.S.getX()) - ua7Var.S.getPaddingLeft(), ((-ua7Var.S.getY()) - ua7Var.S.getPaddingTop()) + ua7Var.S.getScrollY());
                float alpha = ua7Var.S.getAlpha();
                ua7Var.S.setAlpha(1.0f);
                if (ua7Var.E < 0.001f) {
                    if (ua7Var.V != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, ua7Var.S.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(ua7Var.S.getX() + ua7Var.S.getPaddingLeft(), 0.0f, ((ua7Var.S.getX() + ua7Var.S.getPaddingLeft()) + ua7Var.S.getWidth()) - ua7Var.S.getPaddingRight(), ua7Var.S.getHeight(), (int) ep9.e(ua7Var.E, 0.1f, 1.0f, 255.0f), 31);
                        ua7Var.V.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(wtb.v0(wtb.Je, this.w0));
                        paint.setAlpha((int) ep9.e(ua7Var.E, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(ua7Var.S.getPaddingLeft(), ua7Var.S.getY(), ((ua7Var.S.getX() + ua7Var.S.getPaddingLeft()) + ua7Var.S.getWidth()) - ua7Var.S.getPaddingRight(), ua7Var.S.getY() + ua7Var.S.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = ua7Var.U;
                if (cVar != null) {
                    cVar.a(canvas2, new iic() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            ua7 ua7Var2 = pa7.this.x0;
                            canvas3.translate(ua7Var2.S.getX(), ua7Var2.S.getY() - ua7Var2.S.getScrollY());
                            float textSize4 = f5 / ua7Var2.S.getTextSize();
                            canvas3.scale(textSize4, textSize4, ua7Var2.S.getPaddingLeft(), ua7Var2.S.getPaddingTop());
                            ua7Var2.S.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                ua7Var.S.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (ua7Var.m0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((otc) ((ey) ua7Var.m0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    qk4 qk4Var3 = ua7Var.m0;
                    if (!((boolean[]) qk4Var3.c)[0]) {
                        otc otcVar2 = (otc) ((ey) qk4Var3.d).d;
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
            ua7Var.Q.getTransitionParams().y0 = true;
            md2 md2Var2 = ua7Var.v0;
            if (md2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float T110 = pl.T1(1.0f, qa7Var.getScaleX(), ua7Var.E);
                canvas2.scale(T110, T110, (-ua7Var.Q.getX()) + qa7Var.getWidth(), (-ua7Var.Q.getY()) + qa7Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (ua7Var.Q.L0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, ua7Var.Q.getPaddingTop());
                    ua7Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                }
                ua7Var.Q.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.r0;
                md2Var2.getLocationInWindow(iArr5);
                if (ua7Var.v0.getParent() instanceof View) {
                    i2 = (int) ((View) ua7Var.v0.getParent()).getTranslationY();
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
                float T111 = pl.T1(ua7Var.Q.getX() + qa7Var.getX(), iArr6[c3], 1.0f - ua7Var.E);
                float T112 = pl.T1(ua7Var.Q.getY() + qa7Var.getY(), iArr6[1], 1.0f - ua7Var.E);
                canvas2.save();
                canvas2.translate(T111, T112);
                float T113 = pl.T1(1.0f, qa7Var.getScaleX(), ua7Var.E);
                canvas2.scale(T113, T113, (-ua7Var.Q.getX()) + qa7Var.getWidth(), (-ua7Var.Q.getY()) + qa7Var.getHeight());
                ua7Var.Q.getTransitionParams().L1 = 1.0f - ua7Var.E;
                ua7Var.Q.getTransitionParams().h0 = rect.left * ua7Var.E;
                ua7Var.Q.getTransitionParams().k0 = rect.top * ua7Var.E;
                ua7Var.Q.getTransitionParams().i0 = rect.right * ua7Var.E;
                td2 transitionParams = ua7Var.Q.getTransitionParams();
                float f16 = ua7Var.E;
                transitionParams.j0 = rect.bottom * f16;
                ua7Var.Q.setTimeAlpha(1.0f - f16);
                if (ua7Var.Q.L0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, ua7Var.v0.getWidth(), ua7Var.v0.getHeight(), (int) (ua7Var.E * 255.0f), 31);
                    canvas2.translate(0.0f, ua7Var.Q.getPaddingTop());
                    ua7Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, ua7Var.v0.getWidth(), ua7Var.v0.getHeight(), (int) ((1.0f - ua7Var.E) * 255.0f), 31);
                    canvas2.translate(0.0f, ua7Var.v0.getPaddingTop());
                    ua7Var.v0.M0(canvas2, true, false);
                    canvas2.restore();
                }
                ua7Var.Q.draw(canvas2);
                if (ua7Var.Q.getTransitionParams().x0) {
                    ua7Var.Q.h1(canvas2, 1.0f);
                    ua7Var.Q.A1(1.0f - ua7Var.E, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = pl.P;
            rectF2.set(0.0f, T16, getWidth(), pl.M(14.0f) + T16);
            oo3 oo3Var = this.u0;
            oo3Var.r(canvas2, rectF2, 1, T17);
            rectF2.set(0.0f, T18 - pl.M(14.0f), getWidth(), T18);
            oo3Var.r(canvas2, rectF2, 3, T19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (ua7Var.w) {
            if (ua7Var.y) {
                ua7Var.o(r10, 1.0f);
                c = 0;
                ua7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = ua7Var.X.getWidth();
            ua7Var.X.getHeight();
            canvas2.translate(pl.T1(pl.M(6.0f) + (i8 - (width - la7Var.m())), ua7Var.X.getX(), ua7Var.E), pl.T1(iArr[r10], ua7Var.X.getY(), ua7Var.E));
            if (ua7Var.s && ua7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, ua7Var.X.getWidth(), ua7Var.X.getHeight(), (int) (ua7Var.E * 255.0f), 31);
            }
            ua7Var.X.draw(canvas2);
            if (ua7Var.s && ua7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (ua7Var.l0 != null) {
            if (ua7Var.J == null) {
                ua7Var.J = new cm(pl.M(24.0f), 23, this, false);
            }
            Rect rect2 = pl.Q;
            rect2.set((int) ((ua7Var.l0.right - pl.M(12.0f)) - pl.M(24.0f)), (int) ((ua7Var.l0.bottom - pl.M(12.0f)) - pl.M(24.0f)), (int) (ua7Var.l0.right - pl.M(12.0f)), (int) (ua7Var.l0.bottom - pl.M(12.0f)));
            RectF rectF3 = pl.P;
            rectF3.set(rect2);
            rectF3.inset(-pl.M(12.0f), -pl.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.v0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (ua7Var.J.e() * 30.0f * ua7Var.E));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            ua7Var.J.setBounds(rect2);
            cm cmVar = ua7Var.J;
            cmVar.w = (int) (ua7Var.E * 255.0f);
            cmVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ua7 ua7Var = this.x0;
        if (ua7Var.w) {
            if (view != ua7Var.X) {
                md2 md2Var = ua7Var.Q;
                if (view == md2Var && md2Var != null && md2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
