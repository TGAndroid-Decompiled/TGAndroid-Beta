package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class lj7 extends j5b {
    public final int[] a0;
    public final int[] b0;
    public int c0;
    public final int[] d0;
    public final z63 e0;
    public final Paint f0;
    public final z6c g0;
    public final qj7 h0;

    public lj7(qj7 qj7Var, Context context, z6c z6cVar) {
        super(context, null);
        this.h0 = qj7Var;
        this.g0 = z6cVar;
        this.a0 = new int[2];
        this.b0 = new int[2];
        this.c0 = 0;
        this.d0 = new int[2];
        this.e0 = new z63((byte) 13);
        k93 k93Var = k93.f;
        this.f0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        hj7 hj7Var;
        dg2 dg2Var;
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
        qj7 qj7Var = this.h0;
        int[] iArr2 = qj7Var.u0;
        Paint paint = qj7Var.W;
        float[] fArr = qj7Var.v0;
        Rect rect = qj7Var.B0;
        mj7 mj7Var = qj7Var.N;
        if (qj7Var.w && (dg2Var = qj7Var.T) != null && dg2Var.getCurrentPosition() == null) {
            if (qj7Var.x) {
                u02 u02Var = qj7Var.V;
                if (u02Var != null) {
                    u02Var.setAlpha(0.0f);
                } else {
                    tq4 tq4Var = qj7Var.p0;
                    if (tq4Var != null) {
                        tq4Var.F(true);
                    }
                }
                qj7Var.x = false;
            }
            if (qj7Var.T.getMessageObject() != null && qj7Var.T.getMessageObject().D == 15) {
                textX = qj7Var.T.getPhotoImage().O0;
                textY = qj7Var.T.getPhotoImage().P0;
            } else {
                textX = qj7Var.T.getTextX();
                textY = qj7Var.T.getTextY();
            }
            float x = qj7Var.T.getX() + mj7Var.getX() + textX;
            float y = qj7Var.T.getY() + mj7Var.getY() + textY;
            float f9 = textX;
            if (qj7Var.T.getMessageObject() != null) {
                qh7 messageObject = qj7Var.T.getMessageObject();
                c2 = 3;
                if (messageObject.P1 >= 1 && messageObject.k != null && !messageObject.D2()) {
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
                            TextPaint[] textPaintArr = d7c.s2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = d7c.s2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = d7c.s2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = d7c.s2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = d7c.s2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = d7c.s2[5];
                            break;
                    }
                } else {
                    textPaint = d7c.i2;
                }
            } else {
                c2 = 3;
                textPaint = d7c.i2;
            }
            float textSize = textPaint.getTextSize();
            u02 u02Var2 = qj7Var.V;
            if (u02Var2 != null) {
                int[] iArr3 = this.a0;
                u02Var2.getLocationOnScreen(iArr3);
                float paddingLeft = qj7Var.V.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = qj7Var.V.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = qj7Var.V.getMeasuredHeight() + i6;
                float V1 = cn.V1(paddingLeft, x, qj7Var.H);
                float V12 = cn.V1((qj7Var.V.getPaddingTop() + i5) - qj7Var.V.getScrollY(), y, qj7Var.H);
                float V13 = cn.V1(textSize2, textSize, qj7Var.H);
                f = textY;
                f3 = V12;
                f4 = f10;
                f5 = V13;
                f2 = V1;
            } else {
                tq4 tq4Var2 = qj7Var.p0;
                if (tq4Var2 != null) {
                    float[] fArr2 = (float[]) tq4Var2.b;
                    if (((boolean[]) tq4Var2.c)[0] && tq4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        j9d j9dVar = (j9d) ((tz) tq4Var2.d).d;
                        j9dVar.getLocationOnScreen(j9dVar.P3);
                        int[] iArr4 = j9dVar.P3;
                        f = textY;
                        fArr2[0] = iArr4[0] + j9dVar.l3;
                        float f11 = iArr4[1];
                        fArr2[1] = j9dVar.m3 + f11;
                        RectF rectF = j9dVar.l0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        tq4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((j9d) ((tz) qj7Var.p0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float V14 = cn.V1(fArr[0], x, qj7Var.H);
                    float V15 = cn.V1(fArr[1], y, qj7Var.H);
                    height = f12;
                    f2 = V14;
                    f3 = V15;
                    f5 = cn.V1(textSize3, textSize, qj7Var.H);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = qj7Var.H;
            if (qj7Var.y0 != null) {
                f4 = qj7Var.z0;
            }
            float V16 = cn.V1(f4, ((1.0f - mj7Var.getScaleY()) * mj7Var.getHeight()) + mj7Var.getY(), qj7Var.H);
            if (mj7Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float V17 = cn.V1(0.0f, f6, qj7Var.H);
            if (qj7Var.y0 != null) {
                height = qj7Var.A0;
            }
            float V18 = cn.V1(height, mj7Var.getY() + mj7Var.getHeight(), qj7Var.H);
            if (mj7Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float V19 = cn.V1(0.0f, f7, qj7Var.H);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, V16 + 1.0f, getWidth(), V18 - 1.0f, 255, 31);
            if (qj7Var.V != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-qj7Var.V.getX()) - qj7Var.V.getPaddingLeft(), ((-qj7Var.V.getY()) - qj7Var.V.getPaddingTop()) + qj7Var.V.getScrollY());
                float alpha = qj7Var.V.getAlpha();
                qj7Var.V.setAlpha(1.0f);
                if (qj7Var.H < 0.001f) {
                    if (qj7Var.Y != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, qj7Var.V.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(qj7Var.V.getX() + qj7Var.V.getPaddingLeft(), 0.0f, ((qj7Var.V.getX() + qj7Var.V.getPaddingLeft()) + qj7Var.V.getWidth()) - qj7Var.V.getPaddingRight(), qj7Var.V.getHeight(), (int) hd9.u(qj7Var.H, 0.1f, 1.0f, 255.0f), 31);
                        qj7Var.Y.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(d7c.u0(d7c.De, this.g0));
                        paint.setAlpha((int) hd9.u(qj7Var.H, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(qj7Var.V.getPaddingLeft(), qj7Var.V.getY(), ((qj7Var.V.getX() + qj7Var.V.getPaddingLeft()) + qj7Var.V.getWidth()) - qj7Var.V.getPaddingRight(), qj7Var.V.getY() + qj7Var.V.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = qj7Var.X;
                if (cVar != null) {
                    cVar.a(canvas2, new uwc() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            qj7 qj7Var2 = lj7.this.h0;
                            canvas3.translate(qj7Var2.V.getX(), qj7Var2.V.getY() - qj7Var2.V.getScrollY());
                            float textSize4 = f5 / qj7Var2.V.getTextSize();
                            canvas3.scale(textSize4, textSize4, qj7Var2.V.getPaddingLeft(), qj7Var2.V.getPaddingTop());
                            qj7Var2.V.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                qj7Var.V.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (qj7Var.p0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((j9d) ((tz) qj7Var.p0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    tq4 tq4Var3 = qj7Var.p0;
                    if (!((boolean[]) tq4Var3.c)[0]) {
                        j9d j9dVar2 = (j9d) ((tz) tq4Var3.d).d;
                        StaticLayout staticLayout = j9dVar2.S0;
                        TextPaint textPaint2 = j9dVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            j9dVar2.S0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            qj7Var.T.getTransitionParams().y0 = true;
            dg2 dg2Var2 = qj7Var.y0;
            if (dg2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float V110 = cn.V1(1.0f, mj7Var.getScaleX(), qj7Var.H);
                canvas2.scale(V110, V110, (-qj7Var.T.getX()) + mj7Var.getWidth(), (-qj7Var.T.getY()) + mj7Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (qj7Var.T.M0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, qj7Var.T.getPaddingTop());
                    qj7Var.T.N0(canvas2, true, false);
                    canvas2.restore();
                }
                qj7Var.T.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.b0;
                dg2Var2.getLocationInWindow(iArr5);
                if (qj7Var.y0.getParent() instanceof View) {
                    i2 = (int) ((View) qj7Var.y0.getParent()).getTranslationY();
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
                float V111 = cn.V1(qj7Var.T.getX() + mj7Var.getX(), iArr6[c3], 1.0f - qj7Var.H);
                float V112 = cn.V1(qj7Var.T.getY() + mj7Var.getY(), iArr6[1], 1.0f - qj7Var.H);
                canvas2.save();
                canvas2.translate(V111, V112);
                float V113 = cn.V1(1.0f, mj7Var.getScaleX(), qj7Var.H);
                canvas2.scale(V113, V113, (-qj7Var.T.getX()) + mj7Var.getWidth(), (-qj7Var.T.getY()) + mj7Var.getHeight());
                qj7Var.T.getTransitionParams().N1 = 1.0f - qj7Var.H;
                qj7Var.T.getTransitionParams().h0 = rect.left * qj7Var.H;
                qj7Var.T.getTransitionParams().k0 = rect.top * qj7Var.H;
                qj7Var.T.getTransitionParams().i0 = rect.right * qj7Var.H;
                kg2 transitionParams = qj7Var.T.getTransitionParams();
                float f16 = qj7Var.H;
                transitionParams.j0 = rect.bottom * f16;
                qj7Var.T.setTimeAlpha(1.0f - f16);
                if (qj7Var.T.M0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, qj7Var.y0.getWidth(), qj7Var.y0.getHeight(), (int) (qj7Var.H * 255.0f), 31);
                    canvas2.translate(0.0f, qj7Var.T.getPaddingTop());
                    qj7Var.T.N0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, qj7Var.y0.getWidth(), qj7Var.y0.getHeight(), (int) ((1.0f - qj7Var.H) * 255.0f), 31);
                    canvas2.translate(0.0f, qj7Var.y0.getPaddingTop());
                    qj7Var.y0.N0(canvas2, true, false);
                    canvas2.restore();
                }
                qj7Var.T.draw(canvas2);
                if (qj7Var.T.getTransitionParams().x0) {
                    qj7Var.T.i1(canvas2, 1.0f);
                    qj7Var.T.B1(1.0f - qj7Var.H, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = cn.P;
            rectF2.set(0.0f, V16, getWidth(), cn.M(14.0f) + V16);
            z63 z63Var = this.e0;
            z63Var.l(canvas2, rectF2, 1, V17);
            rectF2.set(0.0f, V18 - cn.M(14.0f), getWidth(), V18);
            z63Var.l(canvas2, rectF2, 3, V19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (qj7Var.w) {
            if (qj7Var.y) {
                qj7Var.o(r10, 1.0f);
                c = 0;
                qj7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = qj7Var.a0.getWidth();
            qj7Var.a0.getHeight();
            canvas2.translate(cn.V1(cn.M(6.0f) + (i8 - (width - hj7Var.m())), qj7Var.a0.getX(), qj7Var.H), cn.V1(iArr[r10], qj7Var.a0.getY(), qj7Var.H));
            if (qj7Var.s && qj7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, qj7Var.a0.getWidth(), qj7Var.a0.getHeight(), (int) (qj7Var.H * 255.0f), 31);
            }
            qj7Var.a0.draw(canvas2);
            if (qj7Var.s && qj7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (qj7Var.o0 != null) {
            if (qj7Var.M == null) {
                qj7Var.M = new pn(cn.M(24.0f), 23, this, false);
            }
            Rect rect2 = cn.Q;
            rect2.set((int) ((qj7Var.o0.right - cn.M(12.0f)) - cn.M(24.0f)), (int) ((qj7Var.o0.bottom - cn.M(12.0f)) - cn.M(24.0f)), (int) (qj7Var.o0.right - cn.M(12.0f)), (int) (qj7Var.o0.bottom - cn.M(12.0f)));
            RectF rectF3 = cn.P;
            rectF3.set(rect2);
            rectF3.inset(-cn.M(12.0f), -cn.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.f0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (qj7Var.M.e() * 30.0f * qj7Var.H));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            qj7Var.M.setBounds(rect2);
            pn pnVar = qj7Var.M;
            pnVar.w = (int) (qj7Var.H * 255.0f);
            pnVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qj7 qj7Var = this.h0;
        if (qj7Var.w) {
            if (view != qj7Var.a0) {
                dg2 dg2Var = qj7Var.T;
                if (view == dg2Var && dg2Var != null && dg2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
