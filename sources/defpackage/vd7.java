package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class vd7 extends uwa {
    public final int[] a0;
    public final int[] b0;
    public int c0;
    public final int[] d0;
    public final cl2 e0;
    public final Paint f0;
    public final ule g0;
    public final be7 h0;

    public vd7(be7 be7Var, Context context, ule uleVar) {
        super(context, null);
        this.h0 = be7Var;
        this.g0 = uleVar;
        this.a0 = new int[2];
        this.b0 = new int[2];
        this.c0 = 0;
        this.d0 = new int[2];
        this.e0 = new cl2((byte) 17);
        i63 i63Var = i63.f;
        this.f0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        rd7 rd7Var;
        pd2 pd2Var;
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
        be7 be7Var = this.h0;
        int[] iArr2 = be7Var.u0;
        Paint paint = be7Var.W;
        float[] fArr = be7Var.v0;
        Rect rect = be7Var.B0;
        wd7 wd7Var = be7Var.N;
        if (be7Var.w && (pd2Var = be7Var.T) != null && pd2Var.getCurrentPosition() == null) {
            if (be7Var.x) {
                vy1 vy1Var = be7Var.V;
                if (vy1Var != null) {
                    vy1Var.setAlpha(0.0f);
                } else {
                    tm4 tm4Var = be7Var.p0;
                    if (tm4Var != null) {
                        tm4Var.O(true);
                    }
                }
                be7Var.x = false;
            }
            if (be7Var.T.getMessageObject() != null && be7Var.T.getMessageObject().D == 15) {
                textX = be7Var.T.getPhotoImage().O0;
                textY = be7Var.T.getPhotoImage().P0;
            } else {
                textX = be7Var.T.getTextX();
                textY = be7Var.T.getTextY();
            }
            float x = be7Var.T.getX() + wd7Var.getX() + textX;
            float y = be7Var.T.getY() + wd7Var.getY() + textY;
            float f9 = textX;
            if (be7Var.T.getMessageObject() != null) {
                dc7 messageObject = be7Var.T.getMessageObject();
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
                            TextPaint[] textPaintArr = yle.s2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = yle.s2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = yle.s2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = yle.s2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = yle.s2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = yle.s2[5];
                            break;
                    }
                } else {
                    textPaint = yle.i2;
                }
            } else {
                c2 = 3;
                textPaint = yle.i2;
            }
            float textSize = textPaint.getTextSize();
            vy1 vy1Var2 = be7Var.V;
            if (vy1Var2 != null) {
                int[] iArr3 = this.a0;
                vy1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = be7Var.V.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = be7Var.V.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = be7Var.V.getMeasuredHeight() + i6;
                float V1 = nm.V1(paddingLeft, x, be7Var.H);
                float V12 = nm.V1((be7Var.V.getPaddingTop() + i5) - be7Var.V.getScrollY(), y, be7Var.H);
                float V13 = nm.V1(textSize2, textSize, be7Var.H);
                f = textY;
                f3 = V12;
                f4 = f10;
                f5 = V13;
                f2 = V1;
            } else {
                tm4 tm4Var2 = be7Var.p0;
                if (tm4Var2 != null) {
                    float[] fArr2 = (float[]) tm4Var2.c;
                    if (((boolean[]) tm4Var2.d)[0] && tm4Var2.b) {
                        f = textY;
                        i = 4;
                    } else {
                        iof iofVar = (iof) ((cz) tm4Var2.e).d;
                        iofVar.getLocationOnScreen(iofVar.P3);
                        int[] iArr4 = iofVar.P3;
                        f = textY;
                        fArr2[0] = iArr4[0] + iofVar.l3;
                        float f11 = iArr4[1];
                        fArr2[1] = iofVar.m3 + f11;
                        RectF rectF = iofVar.l0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        tm4Var2.b = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((iof) ((cz) be7Var.p0.e).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float V14 = nm.V1(fArr[0], x, be7Var.H);
                    float V15 = nm.V1(fArr[1], y, be7Var.H);
                    height = f12;
                    f2 = V14;
                    f3 = V15;
                    f5 = nm.V1(textSize3, textSize, be7Var.H);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = be7Var.H;
            if (be7Var.y0 != null) {
                f4 = be7Var.z0;
            }
            float V16 = nm.V1(f4, ((1.0f - wd7Var.getScaleY()) * wd7Var.getHeight()) + wd7Var.getY(), be7Var.H);
            if (wd7Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float V17 = nm.V1(0.0f, f6, be7Var.H);
            if (be7Var.y0 != null) {
                height = be7Var.A0;
            }
            float V18 = nm.V1(height, wd7Var.getY() + wd7Var.getHeight(), be7Var.H);
            if (wd7Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float V19 = nm.V1(0.0f, f7, be7Var.H);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, V16 + 1.0f, getWidth(), V18 - 1.0f, 255, 31);
            if (be7Var.V != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-be7Var.V.getX()) - be7Var.V.getPaddingLeft(), ((-be7Var.V.getY()) - be7Var.V.getPaddingTop()) + be7Var.V.getScrollY());
                float alpha = be7Var.V.getAlpha();
                be7Var.V.setAlpha(1.0f);
                if (be7Var.H < 0.001f) {
                    if (be7Var.Y != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, be7Var.V.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(be7Var.V.getX() + be7Var.V.getPaddingLeft(), 0.0f, ((be7Var.V.getX() + be7Var.V.getPaddingLeft()) + be7Var.V.getWidth()) - be7Var.V.getPaddingRight(), be7Var.V.getHeight(), (int) y69.u(be7Var.H, 0.1f, 1.0f, 255.0f), 31);
                        be7Var.Y.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(yle.u0(yle.De, this.g0));
                        paint.setAlpha((int) y69.u(be7Var.H, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(be7Var.V.getPaddingLeft(), be7Var.V.getY(), ((be7Var.V.getX() + be7Var.V.getPaddingLeft()) + be7Var.V.getWidth()) - be7Var.V.getPaddingRight(), be7Var.V.getY() + be7Var.V.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                d dVar = be7Var.X;
                if (dVar != null) {
                    dVar.a(canvas2, new mbf() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            be7 be7Var2 = vd7.this.h0;
                            canvas3.translate(be7Var2.V.getX(), be7Var2.V.getY() - be7Var2.V.getScrollY());
                            float textSize4 = f5 / be7Var2.V.getTextSize();
                            canvas3.scale(textSize4, textSize4, be7Var2.V.getPaddingLeft(), be7Var2.V.getPaddingTop());
                            be7Var2.V.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                be7Var.V.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (be7Var.p0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((iof) ((cz) be7Var.p0.e).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    tm4 tm4Var3 = be7Var.p0;
                    if (!((boolean[]) tm4Var3.d)[0]) {
                        iof iofVar2 = (iof) ((cz) tm4Var3.e).d;
                        StaticLayout staticLayout = iofVar2.S0;
                        TextPaint textPaint2 = iofVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            iofVar2.S0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            be7Var.T.getTransitionParams().y0 = true;
            pd2 pd2Var2 = be7Var.y0;
            if (pd2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float V110 = nm.V1(1.0f, wd7Var.getScaleX(), be7Var.H);
                canvas2.scale(V110, V110, (-be7Var.T.getX()) + wd7Var.getWidth(), (-be7Var.T.getY()) + wd7Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (be7Var.T.M0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, be7Var.T.getPaddingTop());
                    be7Var.T.N0(canvas2, true, false);
                    canvas2.restore();
                }
                be7Var.T.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.b0;
                pd2Var2.getLocationInWindow(iArr5);
                if (be7Var.y0.getParent() instanceof View) {
                    i2 = (int) ((View) be7Var.y0.getParent()).getTranslationY();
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
                float V111 = nm.V1(be7Var.T.getX() + wd7Var.getX(), iArr6[c3], 1.0f - be7Var.H);
                float V112 = nm.V1(be7Var.T.getY() + wd7Var.getY(), iArr6[1], 1.0f - be7Var.H);
                canvas2.save();
                canvas2.translate(V111, V112);
                float V113 = nm.V1(1.0f, wd7Var.getScaleX(), be7Var.H);
                canvas2.scale(V113, V113, (-be7Var.T.getX()) + wd7Var.getWidth(), (-be7Var.T.getY()) + wd7Var.getHeight());
                be7Var.T.getTransitionParams().N1 = 1.0f - be7Var.H;
                be7Var.T.getTransitionParams().h0 = rect.left * be7Var.H;
                be7Var.T.getTransitionParams().k0 = rect.top * be7Var.H;
                be7Var.T.getTransitionParams().i0 = rect.right * be7Var.H;
                wd2 transitionParams = be7Var.T.getTransitionParams();
                float f16 = be7Var.H;
                transitionParams.j0 = rect.bottom * f16;
                be7Var.T.setTimeAlpha(1.0f - f16);
                if (be7Var.T.M0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, be7Var.y0.getWidth(), be7Var.y0.getHeight(), (int) (be7Var.H * 255.0f), 31);
                    canvas2.translate(0.0f, be7Var.T.getPaddingTop());
                    be7Var.T.N0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, be7Var.y0.getWidth(), be7Var.y0.getHeight(), (int) ((1.0f - be7Var.H) * 255.0f), 31);
                    canvas2.translate(0.0f, be7Var.y0.getPaddingTop());
                    be7Var.y0.N0(canvas2, true, false);
                    canvas2.restore();
                }
                be7Var.T.draw(canvas2);
                if (be7Var.T.getTransitionParams().x0) {
                    be7Var.T.j1(canvas2, 1.0f);
                    be7Var.T.D1(1.0f - be7Var.H, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = nm.P;
            rectF2.set(0.0f, V16, getWidth(), nm.M(14.0f) + V16);
            cl2 cl2Var = this.e0;
            cl2Var.l(canvas2, rectF2, 1, V17);
            rectF2.set(0.0f, V18 - nm.M(14.0f), getWidth(), V18);
            cl2Var.l(canvas2, rectF2, 3, V19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (be7Var.w) {
            if (be7Var.y) {
                be7Var.o(r10, 1.0f);
                c = 0;
                be7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = be7Var.a0.getWidth();
            be7Var.a0.getHeight();
            canvas2.translate(nm.V1(nm.M(6.0f) + (i8 - (width - rd7Var.m())), be7Var.a0.getX(), be7Var.H), nm.V1(iArr[r10], be7Var.a0.getY(), be7Var.H));
            if (be7Var.s && be7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, be7Var.a0.getWidth(), be7Var.a0.getHeight(), (int) (be7Var.H * 255.0f), 31);
            }
            be7Var.a0.draw(canvas2);
            if (be7Var.s && be7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (be7Var.o0 != null) {
            if (be7Var.M == null) {
                be7Var.M = new an(nm.M(24.0f), 23, this, false);
            }
            Rect rect2 = nm.Q;
            rect2.set((int) ((be7Var.o0.right - nm.M(12.0f)) - nm.M(24.0f)), (int) ((be7Var.o0.bottom - nm.M(12.0f)) - nm.M(24.0f)), (int) (be7Var.o0.right - nm.M(12.0f)), (int) (be7Var.o0.bottom - nm.M(12.0f)));
            RectF rectF3 = nm.P;
            rectF3.set(rect2);
            rectF3.inset(-nm.M(12.0f), -nm.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.f0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (be7Var.M.e() * 30.0f * be7Var.H));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            be7Var.M.setBounds(rect2);
            an anVar = be7Var.M;
            anVar.w = (int) (be7Var.H * 255.0f);
            anVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        be7 be7Var = this.h0;
        if (be7Var.w) {
            if (view != be7Var.a0) {
                pd2 pd2Var = be7Var.T;
                if (view == pd2Var && pd2Var != null && pd2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
