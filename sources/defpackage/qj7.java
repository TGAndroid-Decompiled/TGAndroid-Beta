package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class qj7 extends b6b {
    public final int[] a0;
    public final int[] b0;
    public int c0;
    public final int[] d0;
    public final t63 e0;
    public final Paint f0;
    public final krd g0;
    public final vj7 h0;

    public qj7(vj7 vj7Var, Context context, krd krdVar) {
        super(context, null);
        this.h0 = vj7Var;
        this.g0 = krdVar;
        this.a0 = new int[2];
        this.b0 = new int[2];
        this.c0 = 0;
        this.d0 = new int[2];
        this.e0 = new t63((byte) 13);
        d93 d93Var = d93.f;
        this.f0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        mj7 mj7Var;
        wf2 wf2Var;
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
        vj7 vj7Var = this.h0;
        int[] iArr2 = vj7Var.u0;
        Paint paint = vj7Var.W;
        float[] fArr = vj7Var.v0;
        Rect rect = vj7Var.B0;
        rj7 rj7Var = vj7Var.N;
        if (vj7Var.w && (wf2Var = vj7Var.T) != null && wf2Var.getCurrentPosition() == null) {
            if (vj7Var.x) {
                p02 p02Var = vj7Var.V;
                if (p02Var != null) {
                    p02Var.setAlpha(0.0f);
                } else {
                    mq4 mq4Var = vj7Var.p0;
                    if (mq4Var != null) {
                        mq4Var.G(true);
                    }
                }
                vj7Var.x = false;
            }
            if (vj7Var.T.getMessageObject() != null && vj7Var.T.getMessageObject().D == 15) {
                textX = vj7Var.T.getPhotoImage().O0;
                textY = vj7Var.T.getPhotoImage().P0;
            } else {
                textX = vj7Var.T.getTextX();
                textY = vj7Var.T.getTextY();
            }
            float x = vj7Var.T.getX() + rj7Var.getX() + textX;
            float y = vj7Var.T.getY() + rj7Var.getY() + textY;
            float f9 = textX;
            if (vj7Var.T.getMessageObject() != null) {
                vh7 messageObject = vj7Var.T.getMessageObject();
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
                            TextPaint[] textPaintArr = ord.s2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = ord.s2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = ord.s2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = ord.s2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = ord.s2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = ord.s2[5];
                            break;
                    }
                } else {
                    textPaint = ord.i2;
                }
            } else {
                c2 = 3;
                textPaint = ord.i2;
            }
            float textSize = textPaint.getTextSize();
            p02 p02Var2 = vj7Var.V;
            if (p02Var2 != null) {
                int[] iArr3 = this.a0;
                p02Var2.getLocationOnScreen(iArr3);
                float paddingLeft = vj7Var.V.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = vj7Var.V.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = vj7Var.V.getMeasuredHeight() + i6;
                float V1 = an.V1(paddingLeft, x, vj7Var.H);
                float V12 = an.V1((vj7Var.V.getPaddingTop() + i5) - vj7Var.V.getScrollY(), y, vj7Var.H);
                float V13 = an.V1(textSize2, textSize, vj7Var.H);
                f = textY;
                f3 = V12;
                f4 = f10;
                f5 = V13;
                f2 = V1;
            } else {
                mq4 mq4Var2 = vj7Var.p0;
                if (mq4Var2 != null) {
                    float[] fArr2 = (float[]) mq4Var2.b;
                    if (((boolean[]) mq4Var2.c)[0] && mq4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        bue bueVar = (bue) ((rz) mq4Var2.d).d;
                        bueVar.getLocationOnScreen(bueVar.P3);
                        int[] iArr4 = bueVar.P3;
                        f = textY;
                        fArr2[0] = iArr4[0] + bueVar.l3;
                        float f11 = iArr4[1];
                        fArr2[1] = bueVar.m3 + f11;
                        RectF rectF = bueVar.l0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        mq4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((bue) ((rz) vj7Var.p0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float V14 = an.V1(fArr[0], x, vj7Var.H);
                    float V15 = an.V1(fArr[1], y, vj7Var.H);
                    height = f12;
                    f2 = V14;
                    f3 = V15;
                    f5 = an.V1(textSize3, textSize, vj7Var.H);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = vj7Var.H;
            if (vj7Var.y0 != null) {
                f4 = vj7Var.z0;
            }
            float V16 = an.V1(f4, ((1.0f - rj7Var.getScaleY()) * rj7Var.getHeight()) + rj7Var.getY(), vj7Var.H);
            if (rj7Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float V17 = an.V1(0.0f, f6, vj7Var.H);
            if (vj7Var.y0 != null) {
                height = vj7Var.A0;
            }
            float V18 = an.V1(height, rj7Var.getY() + rj7Var.getHeight(), vj7Var.H);
            if (rj7Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float V19 = an.V1(0.0f, f7, vj7Var.H);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, V16 + 1.0f, getWidth(), V18 - 1.0f, 255, 31);
            if (vj7Var.V != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-vj7Var.V.getX()) - vj7Var.V.getPaddingLeft(), ((-vj7Var.V.getY()) - vj7Var.V.getPaddingTop()) + vj7Var.V.getScrollY());
                float alpha = vj7Var.V.getAlpha();
                vj7Var.V.setAlpha(1.0f);
                if (vj7Var.H < 0.001f) {
                    if (vj7Var.Y != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, vj7Var.V.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(vj7Var.V.getX() + vj7Var.V.getPaddingLeft(), 0.0f, ((vj7Var.V.getX() + vj7Var.V.getPaddingLeft()) + vj7Var.V.getWidth()) - vj7Var.V.getPaddingRight(), vj7Var.V.getHeight(), (int) de9.u(vj7Var.H, 0.1f, 1.0f, 255.0f), 31);
                        vj7Var.Y.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(ord.u0(ord.De, this.g0));
                        paint.setAlpha((int) de9.u(vj7Var.H, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(vj7Var.V.getPaddingLeft(), vj7Var.V.getY(), ((vj7Var.V.getX() + vj7Var.V.getPaddingLeft()) + vj7Var.V.getWidth()) - vj7Var.V.getPaddingRight(), vj7Var.V.getY() + vj7Var.V.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                d dVar = vj7Var.X;
                if (dVar != null) {
                    dVar.a(canvas2, new ihe() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            vj7 vj7Var2 = qj7.this.h0;
                            canvas3.translate(vj7Var2.V.getX(), vj7Var2.V.getY() - vj7Var2.V.getScrollY());
                            float textSize4 = f5 / vj7Var2.V.getTextSize();
                            canvas3.scale(textSize4, textSize4, vj7Var2.V.getPaddingLeft(), vj7Var2.V.getPaddingTop());
                            vj7Var2.V.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                vj7Var.V.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (vj7Var.p0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((bue) ((rz) vj7Var.p0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    mq4 mq4Var3 = vj7Var.p0;
                    if (!((boolean[]) mq4Var3.c)[0]) {
                        bue bueVar2 = (bue) ((rz) mq4Var3.d).d;
                        StaticLayout staticLayout = bueVar2.S0;
                        TextPaint textPaint2 = bueVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            bueVar2.S0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            vj7Var.T.getTransitionParams().y0 = true;
            wf2 wf2Var2 = vj7Var.y0;
            if (wf2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float V110 = an.V1(1.0f, rj7Var.getScaleX(), vj7Var.H);
                canvas2.scale(V110, V110, (-vj7Var.T.getX()) + rj7Var.getWidth(), (-vj7Var.T.getY()) + rj7Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (vj7Var.T.M0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, vj7Var.T.getPaddingTop());
                    vj7Var.T.N0(canvas2, true, false);
                    canvas2.restore();
                }
                vj7Var.T.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.b0;
                wf2Var2.getLocationInWindow(iArr5);
                if (vj7Var.y0.getParent() instanceof View) {
                    i2 = (int) ((View) vj7Var.y0.getParent()).getTranslationY();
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
                float V111 = an.V1(vj7Var.T.getX() + rj7Var.getX(), iArr6[c3], 1.0f - vj7Var.H);
                float V112 = an.V1(vj7Var.T.getY() + rj7Var.getY(), iArr6[1], 1.0f - vj7Var.H);
                canvas2.save();
                canvas2.translate(V111, V112);
                float V113 = an.V1(1.0f, rj7Var.getScaleX(), vj7Var.H);
                canvas2.scale(V113, V113, (-vj7Var.T.getX()) + rj7Var.getWidth(), (-vj7Var.T.getY()) + rj7Var.getHeight());
                vj7Var.T.getTransitionParams().N1 = 1.0f - vj7Var.H;
                vj7Var.T.getTransitionParams().h0 = rect.left * vj7Var.H;
                vj7Var.T.getTransitionParams().k0 = rect.top * vj7Var.H;
                vj7Var.T.getTransitionParams().i0 = rect.right * vj7Var.H;
                dg2 transitionParams = vj7Var.T.getTransitionParams();
                float f16 = vj7Var.H;
                transitionParams.j0 = rect.bottom * f16;
                vj7Var.T.setTimeAlpha(1.0f - f16);
                if (vj7Var.T.M0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, vj7Var.y0.getWidth(), vj7Var.y0.getHeight(), (int) (vj7Var.H * 255.0f), 31);
                    canvas2.translate(0.0f, vj7Var.T.getPaddingTop());
                    vj7Var.T.N0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, vj7Var.y0.getWidth(), vj7Var.y0.getHeight(), (int) ((1.0f - vj7Var.H) * 255.0f), 31);
                    canvas2.translate(0.0f, vj7Var.y0.getPaddingTop());
                    vj7Var.y0.N0(canvas2, true, false);
                    canvas2.restore();
                }
                vj7Var.T.draw(canvas2);
                if (vj7Var.T.getTransitionParams().x0) {
                    vj7Var.T.j1(canvas2, 1.0f);
                    vj7Var.T.C1(1.0f - vj7Var.H, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = an.P;
            rectF2.set(0.0f, V16, getWidth(), an.M(14.0f) + V16);
            t63 t63Var = this.e0;
            t63Var.l(canvas2, rectF2, 1, V17);
            rectF2.set(0.0f, V18 - an.M(14.0f), getWidth(), V18);
            t63Var.l(canvas2, rectF2, 3, V19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (vj7Var.w) {
            if (vj7Var.y) {
                vj7Var.o(r10, 1.0f);
                c = 0;
                vj7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = vj7Var.a0.getWidth();
            vj7Var.a0.getHeight();
            canvas2.translate(an.V1(an.M(6.0f) + (i8 - (width - mj7Var.m())), vj7Var.a0.getX(), vj7Var.H), an.V1(iArr[r10], vj7Var.a0.getY(), vj7Var.H));
            if (vj7Var.s && vj7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, vj7Var.a0.getWidth(), vj7Var.a0.getHeight(), (int) (vj7Var.H * 255.0f), 31);
            }
            vj7Var.a0.draw(canvas2);
            if (vj7Var.s && vj7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (vj7Var.o0 != null) {
            if (vj7Var.M == null) {
                vj7Var.M = new nn(an.M(24.0f), 23, this, false);
            }
            Rect rect2 = an.Q;
            rect2.set((int) ((vj7Var.o0.right - an.M(12.0f)) - an.M(24.0f)), (int) ((vj7Var.o0.bottom - an.M(12.0f)) - an.M(24.0f)), (int) (vj7Var.o0.right - an.M(12.0f)), (int) (vj7Var.o0.bottom - an.M(12.0f)));
            RectF rectF3 = an.P;
            rectF3.set(rect2);
            rectF3.inset(-an.M(12.0f), -an.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.f0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (vj7Var.M.e() * 30.0f * vj7Var.H));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            vj7Var.M.setBounds(rect2);
            nn nnVar = vj7Var.M;
            nnVar.w = (int) (vj7Var.H * 255.0f);
            nnVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vj7 vj7Var = this.h0;
        if (vj7Var.w) {
            if (view != vj7Var.a0) {
                wf2 wf2Var = vj7Var.T;
                if (view == wf2Var && wf2Var != null && wf2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
