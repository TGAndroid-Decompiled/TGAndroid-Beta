package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class r97 extends cqa {
    public final int[] a0;
    public final int[] b0;
    public int c0;
    public final int[] d0;
    public final oh2 e0;
    public final Paint f0;
    public final wue g0;
    public final w97 h0;

    public r97(w97 w97Var, Context context, wue wueVar) {
        super(context, null);
        this.h0 = w97Var;
        this.g0 = wueVar;
        this.a0 = new int[2];
        this.b0 = new int[2];
        this.c0 = 0;
        this.d0 = new int[2];
        this.e0 = new oh2((byte) 20);
        t43 t43Var = t43.f;
        this.f0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        n97 n97Var;
        hc2 hc2Var;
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
        w97 w97Var = this.h0;
        int[] iArr2 = w97Var.u0;
        Paint paint = w97Var.W;
        float[] fArr = w97Var.v0;
        Rect rect = w97Var.B0;
        s97 s97Var = w97Var.N;
        if (w97Var.w && (hc2Var = w97Var.T) != null && hc2Var.getCurrentPosition() == null) {
            if (w97Var.x) {
                ux1 ux1Var = w97Var.V;
                if (ux1Var != null) {
                    ux1Var.setAlpha(0.0f);
                } else {
                    gk4 gk4Var = w97Var.p0;
                    if (gk4Var != null) {
                        gk4Var.W(true);
                    }
                }
                w97Var.x = false;
            }
            if (w97Var.T.getMessageObject() != null && w97Var.T.getMessageObject().D == 15) {
                textX = w97Var.T.getPhotoImage().O0;
                textY = w97Var.T.getPhotoImage().P0;
            } else {
                textX = w97Var.T.getTextX();
                textY = w97Var.T.getTextY();
            }
            float x = w97Var.T.getX() + s97Var.getX() + textX;
            float y = w97Var.T.getY() + s97Var.getY() + textY;
            float f9 = textX;
            if (w97Var.T.getMessageObject() != null) {
                z77 messageObject = w97Var.T.getMessageObject();
                c2 = 3;
                if (messageObject.P1 >= 1 && messageObject.k != null && !messageObject.F2()) {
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
                            TextPaint[] textPaintArr = ave.s2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = ave.s2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = ave.s2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = ave.s2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = ave.s2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = ave.s2[5];
                            break;
                    }
                } else {
                    textPaint = ave.i2;
                }
            } else {
                c2 = 3;
                textPaint = ave.i2;
            }
            float textSize = textPaint.getTextSize();
            ux1 ux1Var2 = w97Var.V;
            if (ux1Var2 != null) {
                int[] iArr3 = this.a0;
                ux1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = w97Var.V.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = w97Var.V.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = w97Var.V.getMeasuredHeight() + i6;
                float V1 = pm.V1(paddingLeft, x, w97Var.H);
                float V12 = pm.V1((w97Var.V.getPaddingTop() + i5) - w97Var.V.getScrollY(), y, w97Var.H);
                float V13 = pm.V1(textSize2, textSize, w97Var.H);
                f = textY;
                f3 = V12;
                f4 = f10;
                f5 = V13;
                f2 = V1;
            } else {
                gk4 gk4Var2 = w97Var.p0;
                if (gk4Var2 != null) {
                    float[] fArr2 = (float[]) gk4Var2.c;
                    if (((boolean[]) gk4Var2.d)[0] && gk4Var2.b) {
                        f = textY;
                        i = 4;
                    } else {
                        lwf lwfVar = (lwf) ((yy) gk4Var2.e).d;
                        lwfVar.getLocationOnScreen(lwfVar.P3);
                        int[] iArr4 = lwfVar.P3;
                        f = textY;
                        fArr2[0] = iArr4[0] + lwfVar.l3;
                        float f11 = iArr4[1];
                        fArr2[1] = lwfVar.m3 + f11;
                        RectF rectF = lwfVar.l0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        gk4Var2.b = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((lwf) ((yy) w97Var.p0.e).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float V14 = pm.V1(fArr[0], x, w97Var.H);
                    float V15 = pm.V1(fArr[1], y, w97Var.H);
                    height = f12;
                    f2 = V14;
                    f3 = V15;
                    f5 = pm.V1(textSize3, textSize, w97Var.H);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = w97Var.H;
            if (w97Var.y0 != null) {
                f4 = w97Var.z0;
            }
            float V16 = pm.V1(f4, ((1.0f - s97Var.getScaleY()) * s97Var.getHeight()) + s97Var.getY(), w97Var.H);
            if (s97Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float V17 = pm.V1(0.0f, f6, w97Var.H);
            if (w97Var.y0 != null) {
                height = w97Var.A0;
            }
            float V18 = pm.V1(height, s97Var.getY() + s97Var.getHeight(), w97Var.H);
            if (s97Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float V19 = pm.V1(0.0f, f7, w97Var.H);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, V16 + 1.0f, getWidth(), V18 - 1.0f, 255, 31);
            if (w97Var.V != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-w97Var.V.getX()) - w97Var.V.getPaddingLeft(), ((-w97Var.V.getY()) - w97Var.V.getPaddingTop()) + w97Var.V.getScrollY());
                float alpha = w97Var.V.getAlpha();
                w97Var.V.setAlpha(1.0f);
                if (w97Var.H < 0.001f) {
                    if (w97Var.Y != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, w97Var.V.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(w97Var.V.getX() + w97Var.V.getPaddingLeft(), 0.0f, ((w97Var.V.getX() + w97Var.V.getPaddingLeft()) + w97Var.V.getWidth()) - w97Var.V.getPaddingRight(), w97Var.V.getHeight(), (int) loa.g(w97Var.H, 0.1f, 1.0f, 255.0f), 31);
                        w97Var.Y.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(ave.u0(ave.De, this.g0));
                        paint.setAlpha((int) loa.g(w97Var.H, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(w97Var.V.getPaddingLeft(), w97Var.V.getY(), ((w97Var.V.getX() + w97Var.V.getPaddingLeft()) + w97Var.V.getWidth()) - w97Var.V.getPaddingRight(), w97Var.V.getY() + w97Var.V.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                d dVar = w97Var.X;
                if (dVar != null) {
                    dVar.a(canvas2, new qjf() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            w97 w97Var2 = r97.this.h0;
                            canvas3.translate(w97Var2.V.getX(), w97Var2.V.getY() - w97Var2.V.getScrollY());
                            float textSize4 = f5 / w97Var2.V.getTextSize();
                            canvas3.scale(textSize4, textSize4, w97Var2.V.getPaddingLeft(), w97Var2.V.getPaddingTop());
                            w97Var2.V.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                w97Var.V.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (w97Var.p0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((lwf) ((yy) w97Var.p0.e).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    gk4 gk4Var3 = w97Var.p0;
                    if (!((boolean[]) gk4Var3.d)[0]) {
                        lwf lwfVar2 = (lwf) ((yy) gk4Var3.e).d;
                        StaticLayout staticLayout = lwfVar2.S0;
                        TextPaint textPaint2 = lwfVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            lwfVar2.S0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            w97Var.T.getTransitionParams().y0 = true;
            hc2 hc2Var2 = w97Var.y0;
            if (hc2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float V110 = pm.V1(1.0f, s97Var.getScaleX(), w97Var.H);
                canvas2.scale(V110, V110, (-w97Var.T.getX()) + s97Var.getWidth(), (-w97Var.T.getY()) + s97Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (w97Var.T.M0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, w97Var.T.getPaddingTop());
                    w97Var.T.N0(canvas2, true, false);
                    canvas2.restore();
                }
                w97Var.T.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.b0;
                hc2Var2.getLocationInWindow(iArr5);
                if (w97Var.y0.getParent() instanceof View) {
                    i2 = (int) ((View) w97Var.y0.getParent()).getTranslationY();
                } else {
                    i2 = 0;
                }
                int i7 = this.c0;
                int[] iArr6 = this.d0;
                if (i7 > i2 && iArr6[1] - iArr5[1] > i7) {
                    c3 = 0;
                } else {
                    c3 = 0;
                    iArr6[0] = iArr5[0];
                    iArr6[1] = iArr5[1];
                }
                this.c0 = i2;
                float V111 = pm.V1(w97Var.T.getX() + s97Var.getX(), iArr6[c3], 1.0f - w97Var.H);
                float V112 = pm.V1(w97Var.T.getY() + s97Var.getY(), iArr6[1], 1.0f - w97Var.H);
                canvas2.save();
                canvas2.translate(V111, V112);
                float V113 = pm.V1(1.0f, s97Var.getScaleX(), w97Var.H);
                canvas2.scale(V113, V113, (-w97Var.T.getX()) + s97Var.getWidth(), (-w97Var.T.getY()) + s97Var.getHeight());
                w97Var.T.getTransitionParams().N1 = 1.0f - w97Var.H;
                w97Var.T.getTransitionParams().h0 = rect.left * w97Var.H;
                w97Var.T.getTransitionParams().k0 = rect.top * w97Var.H;
                w97Var.T.getTransitionParams().i0 = rect.right * w97Var.H;
                nc2 transitionParams = w97Var.T.getTransitionParams();
                float f16 = w97Var.H;
                transitionParams.j0 = rect.bottom * f16;
                w97Var.T.setTimeAlpha(1.0f - f16);
                if (w97Var.T.M0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, w97Var.y0.getWidth(), w97Var.y0.getHeight(), (int) (w97Var.H * 255.0f), 31);
                    canvas2.translate(0.0f, w97Var.T.getPaddingTop());
                    w97Var.T.N0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, w97Var.y0.getWidth(), w97Var.y0.getHeight(), (int) ((1.0f - w97Var.H) * 255.0f), 31);
                    canvas2.translate(0.0f, w97Var.y0.getPaddingTop());
                    w97Var.y0.N0(canvas2, true, false);
                    canvas2.restore();
                }
                w97Var.T.draw(canvas2);
                if (w97Var.T.getTransitionParams().x0) {
                    w97Var.T.j1(canvas2, 1.0f);
                    w97Var.T.D1(1.0f - w97Var.H, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = pm.P;
            rectF2.set(0.0f, V16, getWidth(), pm.M(14.0f) + V16);
            oh2 oh2Var = this.e0;
            oh2Var.l(canvas2, rectF2, 1, V17);
            rectF2.set(0.0f, V18 - pm.M(14.0f), getWidth(), V18);
            oh2Var.l(canvas2, rectF2, 3, V19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (w97Var.w) {
            if (w97Var.y) {
                w97Var.o(r10, 1.0f);
                c = 0;
                w97Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = w97Var.a0.getWidth();
            w97Var.a0.getHeight();
            canvas2.translate(pm.V1(pm.M(6.0f) + (i8 - (width - n97Var.m())), w97Var.a0.getX(), w97Var.H), pm.V1(iArr[r10], w97Var.a0.getY(), w97Var.H));
            if (w97Var.s && w97Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, w97Var.a0.getWidth(), w97Var.a0.getHeight(), (int) (w97Var.H * 255.0f), 31);
            }
            w97Var.a0.draw(canvas2);
            if (w97Var.s && w97Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (w97Var.o0 != null) {
            if (w97Var.M == null) {
                w97Var.M = new cn(pm.M(24.0f), 23, this, false);
            }
            Rect rect2 = pm.Q;
            rect2.set((int) ((w97Var.o0.right - pm.M(12.0f)) - pm.M(24.0f)), (int) ((w97Var.o0.bottom - pm.M(12.0f)) - pm.M(24.0f)), (int) (w97Var.o0.right - pm.M(12.0f)), (int) (w97Var.o0.bottom - pm.M(12.0f)));
            RectF rectF3 = pm.P;
            rectF3.set(rect2);
            rectF3.inset(-pm.M(12.0f), -pm.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.f0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (w97Var.M.e() * 30.0f * w97Var.H));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            w97Var.M.setBounds(rect2);
            cn cnVar = w97Var.M;
            cnVar.w = (int) (w97Var.H * 255.0f);
            cnVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w97 w97Var = this.h0;
        if (w97Var.w) {
            if (view != w97Var.a0) {
                hc2 hc2Var = w97Var.T;
                if (view == hc2Var && hc2Var != null && hc2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
