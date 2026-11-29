package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class m87 extends rpa {
    public final int[] m0;
    public final int[] n0;
    public int o0;
    public final int[] p0;
    public final wn3 q0;
    public final Paint r0;
    public final wqb s0;
    public final r87 t0;

    public m87(r87 r87Var, Context context, wqb wqbVar) {
        super(context, null);
        this.t0 = r87Var;
        this.s0 = wqbVar;
        this.m0 = new int[2];
        this.n0 = new int[2];
        this.o0 = 0;
        this.p0 = new int[2];
        this.q0 = new wn3((byte) 8);
        r53 r53Var = r53.f;
        this.r0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        i87 i87Var;
        bd2 bd2Var;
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
        r87 r87Var = this.t0;
        int[] iArr2 = r87Var.r0;
        Paint paint = r87Var.T;
        float[] fArr = r87Var.s0;
        Rect rect = r87Var.y0;
        n87 n87Var = r87Var.K;
        if (r87Var.w && (bd2Var = r87Var.Q) != null && bd2Var.getCurrentPosition() == null) {
            if (r87Var.x) {
                ty1 ty1Var = r87Var.S;
                if (ty1Var != null) {
                    ty1Var.setAlpha(0.0f);
                } else {
                    bj4 bj4Var = r87Var.m0;
                    if (bj4Var != null) {
                        bj4Var.I(true);
                    }
                }
                r87Var.x = false;
            }
            if (r87Var.Q.getMessageObject() != null && r87Var.Q.getMessageObject().D == 15) {
                textX = r87Var.Q.getPhotoImage().L0;
                textY = r87Var.Q.getPhotoImage().M0;
            } else {
                textX = r87Var.Q.getTextX();
                textY = r87Var.Q.getTextY();
            }
            float x = r87Var.Q.getX() + n87Var.getX() + textX;
            float y = r87Var.Q.getY() + n87Var.getY() + textY;
            float f9 = textX;
            if (r87Var.Q.getMessageObject() != null) {
                s67 messageObject = r87Var.Q.getMessageObject();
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
                            TextPaint[] textPaintArr = brb.y2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = brb.y2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = brb.y2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = brb.y2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = brb.y2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = brb.y2[5];
                            break;
                    }
                } else {
                    textPaint = brb.o2;
                }
            } else {
                c2 = 3;
                textPaint = brb.o2;
            }
            float textSize = textPaint.getTextSize();
            ty1 ty1Var2 = r87Var.S;
            if (ty1Var2 != null) {
                int[] iArr3 = this.m0;
                ty1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = r87Var.S.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = r87Var.S.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = r87Var.S.getMeasuredHeight() + i6;
                float R1 = hm.R1(paddingLeft, x, r87Var.E);
                float R12 = hm.R1((r87Var.S.getPaddingTop() + i5) - r87Var.S.getScrollY(), y, r87Var.E);
                float R13 = hm.R1(textSize2, textSize, r87Var.E);
                f = textY;
                f3 = R12;
                f4 = f10;
                f5 = R13;
                f2 = R1;
            } else {
                bj4 bj4Var2 = r87Var.m0;
                if (bj4Var2 != null) {
                    float[] fArr2 = (float[]) bj4Var2.b;
                    if (((boolean[]) bj4Var2.c)[0] && bj4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        oqc oqcVar = (oqc) ((ry) bj4Var2.d).d;
                        oqcVar.getLocationOnScreen(oqcVar.I3);
                        int[] iArr4 = oqcVar.I3;
                        f = textY;
                        fArr2[0] = iArr4[0] + oqcVar.e3;
                        float f11 = iArr4[1];
                        fArr2[1] = oqcVar.f3 + f11;
                        RectF rectF = oqcVar.j0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        bj4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((oqc) ((ry) r87Var.m0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float R14 = hm.R1(fArr[0], x, r87Var.E);
                    float R15 = hm.R1(fArr[1], y, r87Var.E);
                    height = f12;
                    f2 = R14;
                    f3 = R15;
                    f5 = hm.R1(textSize3, textSize, r87Var.E);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = r87Var.E;
            if (r87Var.v0 != null) {
                f4 = r87Var.w0;
            }
            float R16 = hm.R1(f4, ((1.0f - n87Var.getScaleY()) * n87Var.getHeight()) + n87Var.getY(), r87Var.E);
            if (n87Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float R17 = hm.R1(0.0f, f6, r87Var.E);
            if (r87Var.v0 != null) {
                height = r87Var.x0;
            }
            float R18 = hm.R1(height, n87Var.getY() + n87Var.getHeight(), r87Var.E);
            if (n87Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float R19 = hm.R1(0.0f, f7, r87Var.E);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, R16 + 1.0f, getWidth(), R18 - 1.0f, 255, 31);
            if (r87Var.S != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-r87Var.S.getX()) - r87Var.S.getPaddingLeft(), ((-r87Var.S.getY()) - r87Var.S.getPaddingTop()) + r87Var.S.getScrollY());
                float alpha = r87Var.S.getAlpha();
                r87Var.S.setAlpha(1.0f);
                if (r87Var.E < 0.001f) {
                    if (r87Var.V != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, r87Var.S.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(r87Var.S.getX() + r87Var.S.getPaddingLeft(), 0.0f, ((r87Var.S.getX() + r87Var.S.getPaddingLeft()) + r87Var.S.getWidth()) - r87Var.S.getPaddingRight(), r87Var.S.getHeight(), (int) mk9.e(r87Var.E, 0.1f, 1.0f, 255.0f), 31);
                        r87Var.V.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(brb.v0(brb.Je, this.s0));
                        paint.setAlpha((int) mk9.e(r87Var.E, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(r87Var.S.getPaddingLeft(), r87Var.S.getY(), ((r87Var.S.getX() + r87Var.S.getPaddingLeft()) + r87Var.S.getWidth()) - r87Var.S.getPaddingRight(), r87Var.S.getY() + r87Var.S.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = r87Var.U;
                if (cVar != null) {
                    cVar.a(canvas2, new jfc() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            r87 r87Var2 = m87.this.t0;
                            canvas3.translate(r87Var2.S.getX(), r87Var2.S.getY() - r87Var2.S.getScrollY());
                            float textSize4 = f5 / r87Var2.S.getTextSize();
                            canvas3.scale(textSize4, textSize4, r87Var2.S.getPaddingLeft(), r87Var2.S.getPaddingTop());
                            r87Var2.S.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                r87Var.S.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (r87Var.m0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((oqc) ((ry) r87Var.m0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    bj4 bj4Var3 = r87Var.m0;
                    if (!((boolean[]) bj4Var3.c)[0]) {
                        oqc oqcVar2 = (oqc) ((ry) bj4Var3.d).d;
                        StaticLayout staticLayout = oqcVar2.Q0;
                        TextPaint textPaint2 = oqcVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            oqcVar2.Q0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            r87Var.Q.getTransitionParams().y0 = true;
            bd2 bd2Var2 = r87Var.v0;
            if (bd2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float R110 = hm.R1(1.0f, n87Var.getScaleX(), r87Var.E);
                canvas2.scale(R110, R110, (-r87Var.Q.getX()) + n87Var.getWidth(), (-r87Var.Q.getY()) + n87Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (r87Var.Q.L0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, r87Var.Q.getPaddingTop());
                    r87Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                }
                r87Var.Q.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.n0;
                bd2Var2.getLocationInWindow(iArr5);
                if (r87Var.v0.getParent() instanceof View) {
                    i2 = (int) ((View) r87Var.v0.getParent()).getTranslationY();
                } else {
                    i2 = 0;
                }
                int i7 = this.o0;
                int[] iArr6 = this.p0;
                if (i7 > i2 && iArr6[1] - iArr5[1] > i7) {
                    c3 = 0;
                } else {
                    c3 = 0;
                    iArr6[0] = iArr5[0];
                    iArr6[1] = iArr5[1];
                }
                this.o0 = i2;
                float R111 = hm.R1(r87Var.Q.getX() + n87Var.getX(), iArr6[c3], 1.0f - r87Var.E);
                float R112 = hm.R1(r87Var.Q.getY() + n87Var.getY(), iArr6[1], 1.0f - r87Var.E);
                canvas2.save();
                canvas2.translate(R111, R112);
                float R113 = hm.R1(1.0f, n87Var.getScaleX(), r87Var.E);
                canvas2.scale(R113, R113, (-r87Var.Q.getX()) + n87Var.getWidth(), (-r87Var.Q.getY()) + n87Var.getHeight());
                r87Var.Q.getTransitionParams().L1 = 1.0f - r87Var.E;
                r87Var.Q.getTransitionParams().h0 = rect.left * r87Var.E;
                r87Var.Q.getTransitionParams().k0 = rect.top * r87Var.E;
                r87Var.Q.getTransitionParams().i0 = rect.right * r87Var.E;
                id2 transitionParams = r87Var.Q.getTransitionParams();
                float f16 = r87Var.E;
                transitionParams.j0 = rect.bottom * f16;
                r87Var.Q.setTimeAlpha(1.0f - f16);
                if (r87Var.Q.L0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, r87Var.v0.getWidth(), r87Var.v0.getHeight(), (int) (r87Var.E * 255.0f), 31);
                    canvas2.translate(0.0f, r87Var.Q.getPaddingTop());
                    r87Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, r87Var.v0.getWidth(), r87Var.v0.getHeight(), (int) ((1.0f - r87Var.E) * 255.0f), 31);
                    canvas2.translate(0.0f, r87Var.v0.getPaddingTop());
                    r87Var.v0.M0(canvas2, true, false);
                    canvas2.restore();
                }
                r87Var.Q.draw(canvas2);
                if (r87Var.Q.getTransitionParams().x0) {
                    r87Var.Q.h1(canvas2, 1.0f);
                    r87Var.Q.A1(1.0f - r87Var.E, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = hm.P;
            rectF2.set(0.0f, R16, getWidth(), hm.L(14.0f) + R16);
            wn3 wn3Var = this.q0;
            wn3Var.r(canvas2, rectF2, 1, R17);
            rectF2.set(0.0f, R18 - hm.L(14.0f), getWidth(), R18);
            wn3Var.r(canvas2, rectF2, 3, R19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (r87Var.w) {
            if (r87Var.y) {
                r87Var.o(r10, 1.0f);
                c = 0;
                r87Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = r87Var.X.getWidth();
            r87Var.X.getHeight();
            canvas2.translate(hm.R1(hm.L(6.0f) + (i8 - (width - i87Var.m())), r87Var.X.getX(), r87Var.E), hm.R1(iArr[r10], r87Var.X.getY(), r87Var.E));
            if (r87Var.s && r87Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, r87Var.X.getWidth(), r87Var.X.getHeight(), (int) (r87Var.E * 255.0f), 31);
            }
            r87Var.X.draw(canvas2);
            if (r87Var.s && r87Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (r87Var.l0 != null) {
            if (r87Var.J == null) {
                r87Var.J = new um(hm.L(24.0f), 23, this, false);
            }
            Rect rect2 = hm.Q;
            rect2.set((int) ((r87Var.l0.right - hm.L(12.0f)) - hm.L(24.0f)), (int) ((r87Var.l0.bottom - hm.L(12.0f)) - hm.L(24.0f)), (int) (r87Var.l0.right - hm.L(12.0f)), (int) (r87Var.l0.bottom - hm.L(12.0f)));
            RectF rectF3 = hm.P;
            rectF3.set(rect2);
            rectF3.inset(-hm.L(12.0f), -hm.L(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.r0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (r87Var.J.e() * 30.0f * r87Var.E));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            r87Var.J.setBounds(rect2);
            um umVar = r87Var.J;
            umVar.w = (int) (r87Var.E * 255.0f);
            umVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        r87 r87Var = this.t0;
        if (r87Var.w) {
            if (view != r87Var.X) {
                bd2 bd2Var = r87Var.Q;
                if (view == bd2Var && bd2Var != null && bd2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
