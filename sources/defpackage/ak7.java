package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class ak7 extends i6b {
    public final int[] a0;
    public final int[] b0;
    public int c0;
    public final int[] d0;
    public final b73 e0;
    public final Paint f0;
    public final h8c g0;
    public final fk7 h0;

    public ak7(fk7 fk7Var, Context context, h8c h8cVar) {
        super(context, null);
        this.h0 = fk7Var;
        this.g0 = h8cVar;
        this.a0 = new int[2];
        this.b0 = new int[2];
        this.c0 = 0;
        this.d0 = new int[2];
        this.e0 = new b73((byte) 13);
        m93 m93Var = m93.f;
        this.f0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        wj7 wj7Var;
        eg2 eg2Var;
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
        fk7 fk7Var = this.h0;
        int[] iArr2 = fk7Var.u0;
        Paint paint = fk7Var.W;
        float[] fArr = fk7Var.v0;
        Rect rect = fk7Var.B0;
        bk7 bk7Var = fk7Var.N;
        if (fk7Var.w && (eg2Var = fk7Var.T) != null && eg2Var.getCurrentPosition() == null) {
            if (fk7Var.x) {
                w02 w02Var = fk7Var.V;
                if (w02Var != null) {
                    w02Var.setAlpha(0.0f);
                } else {
                    vq4 vq4Var = fk7Var.p0;
                    if (vq4Var != null) {
                        vq4Var.F(true);
                    }
                }
                fk7Var.x = false;
            }
            if (fk7Var.T.getMessageObject() != null && fk7Var.T.getMessageObject().D == 15) {
                textX = fk7Var.T.getPhotoImage().O0;
                textY = fk7Var.T.getPhotoImage().P0;
            } else {
                textX = fk7Var.T.getTextX();
                textY = fk7Var.T.getTextY();
            }
            float x = fk7Var.T.getX() + bk7Var.getX() + textX;
            float y = fk7Var.T.getY() + bk7Var.getY() + textY;
            float f9 = textX;
            if (fk7Var.T.getMessageObject() != null) {
                fi7 messageObject = fk7Var.T.getMessageObject();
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
                            TextPaint[] textPaintArr = l8c.s2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = l8c.s2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = l8c.s2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = l8c.s2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = l8c.s2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = l8c.s2[5];
                            break;
                    }
                } else {
                    textPaint = l8c.i2;
                }
            } else {
                c2 = 3;
                textPaint = l8c.i2;
            }
            float textSize = textPaint.getTextSize();
            w02 w02Var2 = fk7Var.V;
            if (w02Var2 != null) {
                int[] iArr3 = this.a0;
                w02Var2.getLocationOnScreen(iArr3);
                float paddingLeft = fk7Var.V.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = fk7Var.V.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = fk7Var.V.getMeasuredHeight() + i6;
                float V1 = cn.V1(paddingLeft, x, fk7Var.H);
                float V12 = cn.V1((fk7Var.V.getPaddingTop() + i5) - fk7Var.V.getScrollY(), y, fk7Var.H);
                float V13 = cn.V1(textSize2, textSize, fk7Var.H);
                f = textY;
                f3 = V12;
                f4 = f10;
                f5 = V13;
                f2 = V1;
            } else {
                vq4 vq4Var2 = fk7Var.p0;
                if (vq4Var2 != null) {
                    float[] fArr2 = (float[]) vq4Var2.b;
                    if (((boolean[]) vq4Var2.c)[0] && vq4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        vad vadVar = (vad) ((tz) vq4Var2.d).d;
                        vadVar.getLocationOnScreen(vadVar.P3);
                        int[] iArr4 = vadVar.P3;
                        f = textY;
                        fArr2[0] = iArr4[0] + vadVar.l3;
                        float f11 = iArr4[1];
                        fArr2[1] = vadVar.m3 + f11;
                        RectF rectF = vadVar.l0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        vq4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((vad) ((tz) fk7Var.p0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float V14 = cn.V1(fArr[0], x, fk7Var.H);
                    float V15 = cn.V1(fArr[1], y, fk7Var.H);
                    height = f12;
                    f2 = V14;
                    f3 = V15;
                    f5 = cn.V1(textSize3, textSize, fk7Var.H);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = fk7Var.H;
            if (fk7Var.y0 != null) {
                f4 = fk7Var.z0;
            }
            float V16 = cn.V1(f4, ((1.0f - bk7Var.getScaleY()) * bk7Var.getHeight()) + bk7Var.getY(), fk7Var.H);
            if (bk7Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float V17 = cn.V1(0.0f, f6, fk7Var.H);
            if (fk7Var.y0 != null) {
                height = fk7Var.A0;
            }
            float V18 = cn.V1(height, bk7Var.getY() + bk7Var.getHeight(), fk7Var.H);
            if (bk7Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float V19 = cn.V1(0.0f, f7, fk7Var.H);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, V16 + 1.0f, getWidth(), V18 - 1.0f, 255, 31);
            if (fk7Var.V != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-fk7Var.V.getX()) - fk7Var.V.getPaddingLeft(), ((-fk7Var.V.getY()) - fk7Var.V.getPaddingTop()) + fk7Var.V.getScrollY());
                float alpha = fk7Var.V.getAlpha();
                fk7Var.V.setAlpha(1.0f);
                if (fk7Var.H < 0.001f) {
                    if (fk7Var.Y != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, fk7Var.V.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(fk7Var.V.getX() + fk7Var.V.getPaddingLeft(), 0.0f, ((fk7Var.V.getX() + fk7Var.V.getPaddingLeft()) + fk7Var.V.getWidth()) - fk7Var.V.getPaddingRight(), fk7Var.V.getHeight(), (int) dg9.v(fk7Var.H, 0.1f, 1.0f, 255.0f), 31);
                        fk7Var.Y.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(l8c.u0(l8c.De, this.g0));
                        paint.setAlpha((int) dg9.v(fk7Var.H, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(fk7Var.V.getPaddingLeft(), fk7Var.V.getY(), ((fk7Var.V.getX() + fk7Var.V.getPaddingLeft()) + fk7Var.V.getWidth()) - fk7Var.V.getPaddingRight(), fk7Var.V.getY() + fk7Var.V.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = fk7Var.X;
                if (cVar != null) {
                    cVar.a(canvas2, new cyc() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            fk7 fk7Var2 = ak7.this.h0;
                            canvas3.translate(fk7Var2.V.getX(), fk7Var2.V.getY() - fk7Var2.V.getScrollY());
                            float textSize4 = f5 / fk7Var2.V.getTextSize();
                            canvas3.scale(textSize4, textSize4, fk7Var2.V.getPaddingLeft(), fk7Var2.V.getPaddingTop());
                            fk7Var2.V.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                fk7Var.V.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (fk7Var.p0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((vad) ((tz) fk7Var.p0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    vq4 vq4Var3 = fk7Var.p0;
                    if (!((boolean[]) vq4Var3.c)[0]) {
                        vad vadVar2 = (vad) ((tz) vq4Var3.d).d;
                        StaticLayout staticLayout = vadVar2.S0;
                        TextPaint textPaint2 = vadVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            vadVar2.S0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            fk7Var.T.getTransitionParams().y0 = true;
            eg2 eg2Var2 = fk7Var.y0;
            if (eg2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float V110 = cn.V1(1.0f, bk7Var.getScaleX(), fk7Var.H);
                canvas2.scale(V110, V110, (-fk7Var.T.getX()) + bk7Var.getWidth(), (-fk7Var.T.getY()) + bk7Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (fk7Var.T.M0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, fk7Var.T.getPaddingTop());
                    fk7Var.T.N0(canvas2, true, false);
                    canvas2.restore();
                }
                fk7Var.T.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.b0;
                eg2Var2.getLocationInWindow(iArr5);
                if (fk7Var.y0.getParent() instanceof View) {
                    i2 = (int) ((View) fk7Var.y0.getParent()).getTranslationY();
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
                float V111 = cn.V1(fk7Var.T.getX() + bk7Var.getX(), iArr6[c3], 1.0f - fk7Var.H);
                float V112 = cn.V1(fk7Var.T.getY() + bk7Var.getY(), iArr6[1], 1.0f - fk7Var.H);
                canvas2.save();
                canvas2.translate(V111, V112);
                float V113 = cn.V1(1.0f, bk7Var.getScaleX(), fk7Var.H);
                canvas2.scale(V113, V113, (-fk7Var.T.getX()) + bk7Var.getWidth(), (-fk7Var.T.getY()) + bk7Var.getHeight());
                fk7Var.T.getTransitionParams().N1 = 1.0f - fk7Var.H;
                fk7Var.T.getTransitionParams().h0 = rect.left * fk7Var.H;
                fk7Var.T.getTransitionParams().k0 = rect.top * fk7Var.H;
                fk7Var.T.getTransitionParams().i0 = rect.right * fk7Var.H;
                lg2 transitionParams = fk7Var.T.getTransitionParams();
                float f16 = fk7Var.H;
                transitionParams.j0 = rect.bottom * f16;
                fk7Var.T.setTimeAlpha(1.0f - f16);
                if (fk7Var.T.M0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, fk7Var.y0.getWidth(), fk7Var.y0.getHeight(), (int) (fk7Var.H * 255.0f), 31);
                    canvas2.translate(0.0f, fk7Var.T.getPaddingTop());
                    fk7Var.T.N0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, fk7Var.y0.getWidth(), fk7Var.y0.getHeight(), (int) ((1.0f - fk7Var.H) * 255.0f), 31);
                    canvas2.translate(0.0f, fk7Var.y0.getPaddingTop());
                    fk7Var.y0.N0(canvas2, true, false);
                    canvas2.restore();
                }
                fk7Var.T.draw(canvas2);
                if (fk7Var.T.getTransitionParams().x0) {
                    fk7Var.T.i1(canvas2, 1.0f);
                    fk7Var.T.B1(1.0f - fk7Var.H, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = cn.P;
            rectF2.set(0.0f, V16, getWidth(), cn.M(14.0f) + V16);
            b73 b73Var = this.e0;
            b73Var.l(canvas2, rectF2, 1, V17);
            rectF2.set(0.0f, V18 - cn.M(14.0f), getWidth(), V18);
            b73Var.l(canvas2, rectF2, 3, V19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (fk7Var.w) {
            if (fk7Var.y) {
                fk7Var.o(r10, 1.0f);
                c = 0;
                fk7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = fk7Var.a0.getWidth();
            fk7Var.a0.getHeight();
            canvas2.translate(cn.V1(cn.M(6.0f) + (i8 - (width - wj7Var.m())), fk7Var.a0.getX(), fk7Var.H), cn.V1(iArr[r10], fk7Var.a0.getY(), fk7Var.H));
            if (fk7Var.s && fk7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, fk7Var.a0.getWidth(), fk7Var.a0.getHeight(), (int) (fk7Var.H * 255.0f), 31);
            }
            fk7Var.a0.draw(canvas2);
            if (fk7Var.s && fk7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (fk7Var.o0 != null) {
            if (fk7Var.M == null) {
                fk7Var.M = new pn(cn.M(24.0f), 23, this, false);
            }
            Rect rect2 = cn.Q;
            rect2.set((int) ((fk7Var.o0.right - cn.M(12.0f)) - cn.M(24.0f)), (int) ((fk7Var.o0.bottom - cn.M(12.0f)) - cn.M(24.0f)), (int) (fk7Var.o0.right - cn.M(12.0f)), (int) (fk7Var.o0.bottom - cn.M(12.0f)));
            RectF rectF3 = cn.P;
            rectF3.set(rect2);
            rectF3.inset(-cn.M(12.0f), -cn.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.f0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (fk7Var.M.e() * 30.0f * fk7Var.H));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            fk7Var.M.setBounds(rect2);
            pn pnVar = fk7Var.M;
            pnVar.w = (int) (fk7Var.H * 255.0f);
            pnVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fk7 fk7Var = this.h0;
        if (fk7Var.w) {
            if (view != fk7Var.a0) {
                eg2 eg2Var = fk7Var.T;
                if (view == eg2Var && eg2Var != null && eg2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
