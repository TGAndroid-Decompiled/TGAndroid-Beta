package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class ae7 extends oya {
    public final int[] U;
    public final int[] V;
    public int W;
    public final int[] a0;
    public final ue3 b0;
    public final Paint c0;
    public final k0c d0;
    public final fe7 e0;

    public ae7(fe7 fe7Var, Context context, k0c k0cVar) {
        super(context, null);
        this.e0 = fe7Var;
        this.d0 = k0cVar;
        this.U = new int[2];
        this.V = new int[2];
        this.W = 0;
        this.a0 = new int[2];
        this.b0 = new ue3((byte) 9);
        a73 a73Var = a73.f;
        this.c0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        wd7 wd7Var;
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
        fe7 fe7Var = this.e0;
        int[] iArr2 = fe7Var.r0;
        Paint paint = fe7Var.T;
        float[] fArr = fe7Var.s0;
        Rect rect = fe7Var.y0;
        be7 be7Var = fe7Var.K;
        if (fe7Var.w && (yd2Var = fe7Var.Q) != null && yd2Var.getCurrentPosition() == null) {
            if (fe7Var.x) {
                ty1 ty1Var = fe7Var.S;
                if (ty1Var != null) {
                    ty1Var.setAlpha(0.0f);
                } else {
                    sl4 sl4Var = fe7Var.m0;
                    if (sl4Var != null) {
                        sl4Var.H(true);
                    }
                }
                fe7Var.x = false;
            }
            if (fe7Var.Q.getMessageObject() != null && fe7Var.Q.getMessageObject().D == 15) {
                textX = fe7Var.Q.getPhotoImage().L0;
                textY = fe7Var.Q.getPhotoImage().M0;
            } else {
                textX = fe7Var.Q.getTextX();
                textY = fe7Var.Q.getTextY();
            }
            float x = fe7Var.Q.getX() + be7Var.getX() + textX;
            float y = fe7Var.Q.getY() + be7Var.getY() + textY;
            float f9 = textX;
            if (fe7Var.Q.getMessageObject() != null) {
                fc7 messageObject = fe7Var.Q.getMessageObject();
                c2 = 3;
                if (messageObject.P1 >= 1 && messageObject.k != null && !messageObject.z2()) {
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
                            TextPaint[] textPaintArr = p0c.s2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = p0c.s2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = p0c.s2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = p0c.s2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = p0c.s2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = p0c.s2[5];
                            break;
                    }
                } else {
                    textPaint = p0c.i2;
                }
            } else {
                c2 = 3;
                textPaint = p0c.i2;
            }
            float textSize = textPaint.getTextSize();
            ty1 ty1Var2 = fe7Var.S;
            if (ty1Var2 != null) {
                int[] iArr3 = this.U;
                ty1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = fe7Var.S.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = fe7Var.S.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = fe7Var.S.getMeasuredHeight() + i6;
                float V1 = bm.V1(paddingLeft, x, fe7Var.E);
                float V12 = bm.V1((fe7Var.S.getPaddingTop() + i5) - fe7Var.S.getScrollY(), y, fe7Var.E);
                float V13 = bm.V1(textSize2, textSize, fe7Var.E);
                f = textY;
                f3 = V12;
                f4 = f10;
                f5 = V13;
                f2 = V1;
            } else {
                sl4 sl4Var2 = fe7Var.m0;
                if (sl4Var2 != null) {
                    float[] fArr2 = (float[]) sl4Var2.b;
                    if (((boolean[]) sl4Var2.c)[0] && sl4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        h1d h1dVar = (h1d) ((oy) sl4Var2.d).d;
                        h1dVar.getLocationOnScreen(h1dVar.M3);
                        int[] iArr4 = h1dVar.M3;
                        f = textY;
                        fArr2[0] = iArr4[0] + h1dVar.i3;
                        float f11 = iArr4[1];
                        fArr2[1] = h1dVar.j3 + f11;
                        RectF rectF = h1dVar.i0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        sl4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((h1d) ((oy) fe7Var.m0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float V14 = bm.V1(fArr[0], x, fe7Var.E);
                    float V15 = bm.V1(fArr[1], y, fe7Var.E);
                    height = f12;
                    f2 = V14;
                    f3 = V15;
                    f5 = bm.V1(textSize3, textSize, fe7Var.E);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = fe7Var.E;
            if (fe7Var.v0 != null) {
                f4 = fe7Var.w0;
            }
            float V16 = bm.V1(f4, ((1.0f - be7Var.getScaleY()) * be7Var.getHeight()) + be7Var.getY(), fe7Var.E);
            if (be7Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float V17 = bm.V1(0.0f, f6, fe7Var.E);
            if (fe7Var.v0 != null) {
                height = fe7Var.x0;
            }
            float V18 = bm.V1(height, be7Var.getY() + be7Var.getHeight(), fe7Var.E);
            if (be7Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float V19 = bm.V1(0.0f, f7, fe7Var.E);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, V16 + 1.0f, getWidth(), V18 - 1.0f, 255, 31);
            if (fe7Var.S != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-fe7Var.S.getX()) - fe7Var.S.getPaddingLeft(), ((-fe7Var.S.getY()) - fe7Var.S.getPaddingTop()) + fe7Var.S.getScrollY());
                float alpha = fe7Var.S.getAlpha();
                fe7Var.S.setAlpha(1.0f);
                if (fe7Var.E < 0.001f) {
                    if (fe7Var.V != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, fe7Var.S.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(fe7Var.S.getX() + fe7Var.S.getPaddingLeft(), 0.0f, ((fe7Var.S.getX() + fe7Var.S.getPaddingLeft()) + fe7Var.S.getWidth()) - fe7Var.S.getPaddingRight(), fe7Var.S.getHeight(), (int) nu9.e(fe7Var.E, 0.1f, 1.0f, 255.0f), 31);
                        fe7Var.V.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(p0c.u0(p0c.De, this.d0));
                        paint.setAlpha((int) nu9.e(fe7Var.E, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(fe7Var.S.getPaddingLeft(), fe7Var.S.getY(), ((fe7Var.S.getX() + fe7Var.S.getPaddingLeft()) + fe7Var.S.getWidth()) - fe7Var.S.getPaddingRight(), fe7Var.S.getY() + fe7Var.S.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = fe7Var.U;
                if (cVar != null) {
                    cVar.a(canvas2, new upc() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            fe7 fe7Var2 = ae7.this.e0;
                            canvas3.translate(fe7Var2.S.getX(), fe7Var2.S.getY() - fe7Var2.S.getScrollY());
                            float textSize4 = f5 / fe7Var2.S.getTextSize();
                            canvas3.scale(textSize4, textSize4, fe7Var2.S.getPaddingLeft(), fe7Var2.S.getPaddingTop());
                            fe7Var2.S.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                fe7Var.S.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (fe7Var.m0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((h1d) ((oy) fe7Var.m0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    sl4 sl4Var3 = fe7Var.m0;
                    if (!((boolean[]) sl4Var3.c)[0]) {
                        h1d h1dVar2 = (h1d) ((oy) sl4Var3.d).d;
                        StaticLayout staticLayout = h1dVar2.P0;
                        TextPaint textPaint2 = h1dVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            h1dVar2.P0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            fe7Var.Q.getTransitionParams().y0 = true;
            yd2 yd2Var2 = fe7Var.v0;
            if (yd2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float V110 = bm.V1(1.0f, be7Var.getScaleX(), fe7Var.E);
                canvas2.scale(V110, V110, (-fe7Var.Q.getX()) + be7Var.getWidth(), (-fe7Var.Q.getY()) + be7Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (fe7Var.Q.L0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, fe7Var.Q.getPaddingTop());
                    fe7Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                }
                fe7Var.Q.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.V;
                yd2Var2.getLocationInWindow(iArr5);
                if (fe7Var.v0.getParent() instanceof View) {
                    i2 = (int) ((View) fe7Var.v0.getParent()).getTranslationY();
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
                float V111 = bm.V1(fe7Var.Q.getX() + be7Var.getX(), iArr6[c3], 1.0f - fe7Var.E);
                float V112 = bm.V1(fe7Var.Q.getY() + be7Var.getY(), iArr6[1], 1.0f - fe7Var.E);
                canvas2.save();
                canvas2.translate(V111, V112);
                float V113 = bm.V1(1.0f, be7Var.getScaleX(), fe7Var.E);
                canvas2.scale(V113, V113, (-fe7Var.Q.getX()) + be7Var.getWidth(), (-fe7Var.Q.getY()) + be7Var.getHeight());
                fe7Var.Q.getTransitionParams().L1 = 1.0f - fe7Var.E;
                fe7Var.Q.getTransitionParams().h0 = rect.left * fe7Var.E;
                fe7Var.Q.getTransitionParams().k0 = rect.top * fe7Var.E;
                fe7Var.Q.getTransitionParams().i0 = rect.right * fe7Var.E;
                fe2 transitionParams = fe7Var.Q.getTransitionParams();
                float f16 = fe7Var.E;
                transitionParams.j0 = rect.bottom * f16;
                fe7Var.Q.setTimeAlpha(1.0f - f16);
                if (fe7Var.Q.L0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, fe7Var.v0.getWidth(), fe7Var.v0.getHeight(), (int) (fe7Var.E * 255.0f), 31);
                    canvas2.translate(0.0f, fe7Var.Q.getPaddingTop());
                    fe7Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, fe7Var.v0.getWidth(), fe7Var.v0.getHeight(), (int) ((1.0f - fe7Var.E) * 255.0f), 31);
                    canvas2.translate(0.0f, fe7Var.v0.getPaddingTop());
                    fe7Var.v0.M0(canvas2, true, false);
                    canvas2.restore();
                }
                fe7Var.Q.draw(canvas2);
                if (fe7Var.Q.getTransitionParams().x0) {
                    fe7Var.Q.h1(canvas2, 1.0f);
                    fe7Var.Q.z1(1.0f - fe7Var.E, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, V16, getWidth(), bm.M(14.0f) + V16);
            ue3 ue3Var = this.b0;
            ue3Var.q(canvas2, rectF2, 1, V17);
            rectF2.set(0.0f, V18 - bm.M(14.0f), getWidth(), V18);
            ue3Var.q(canvas2, rectF2, 3, V19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (fe7Var.w) {
            if (fe7Var.y) {
                fe7Var.o(r10, 1.0f);
                c = 0;
                fe7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = fe7Var.X.getWidth();
            fe7Var.X.getHeight();
            canvas2.translate(bm.V1(bm.M(6.0f) + (i8 - (width - wd7Var.m())), fe7Var.X.getX(), fe7Var.E), bm.V1(iArr[r10], fe7Var.X.getY(), fe7Var.E));
            if (fe7Var.s && fe7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, fe7Var.X.getWidth(), fe7Var.X.getHeight(), (int) (fe7Var.E * 255.0f), 31);
            }
            fe7Var.X.draw(canvas2);
            if (fe7Var.s && fe7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (fe7Var.l0 != null) {
            if (fe7Var.J == null) {
                fe7Var.J = new om(bm.M(24.0f), 23, this, false);
            }
            Rect rect2 = bm.Q;
            rect2.set((int) ((fe7Var.l0.right - bm.M(12.0f)) - bm.M(24.0f)), (int) ((fe7Var.l0.bottom - bm.M(12.0f)) - bm.M(24.0f)), (int) (fe7Var.l0.right - bm.M(12.0f)), (int) (fe7Var.l0.bottom - bm.M(12.0f)));
            RectF rectF3 = bm.P;
            rectF3.set(rect2);
            rectF3.inset(-bm.M(12.0f), -bm.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.c0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (fe7Var.J.e() * 30.0f * fe7Var.E));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            fe7Var.J.setBounds(rect2);
            om omVar = fe7Var.J;
            omVar.w = (int) (fe7Var.E * 255.0f);
            omVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fe7 fe7Var = this.e0;
        if (fe7Var.w) {
            if (view != fe7Var.X) {
                yd2 yd2Var = fe7Var.Q;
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
