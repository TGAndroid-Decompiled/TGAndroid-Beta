package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class v97 extends vra {
    public final int[] m0;
    public final int[] n0;
    public int o0;
    public final int[] p0;
    public final vn3 q0;
    public final Paint r0;
    public final ysb s0;
    public final aa7 t0;

    public v97(aa7 aa7Var, Context context, ysb ysbVar) {
        super(context, null);
        this.t0 = aa7Var;
        this.s0 = ysbVar;
        this.m0 = new int[2];
        this.n0 = new int[2];
        this.o0 = 0;
        this.p0 = new int[2];
        this.q0 = new vn3((byte) 8);
        q53 q53Var = q53.f;
        this.r0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        r97 r97Var;
        yc2 yc2Var;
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
        aa7 aa7Var = this.t0;
        int[] iArr2 = aa7Var.r0;
        Paint paint = aa7Var.T;
        float[] fArr = aa7Var.s0;
        Rect rect = aa7Var.y0;
        w97 w97Var = aa7Var.K;
        if (aa7Var.w && (yc2Var = aa7Var.Q) != null && yc2Var.getCurrentPosition() == null) {
            if (aa7Var.x) {
                iy1 iy1Var = aa7Var.S;
                if (iy1Var != null) {
                    iy1Var.setAlpha(0.0f);
                } else {
                    wj4 wj4Var = aa7Var.m0;
                    if (wj4Var != null) {
                        wj4Var.I(true);
                    }
                }
                aa7Var.x = false;
            }
            if (aa7Var.Q.getMessageObject() != null && aa7Var.Q.getMessageObject().D == 15) {
                textX = aa7Var.Q.getPhotoImage().L0;
                textY = aa7Var.Q.getPhotoImage().M0;
            } else {
                textX = aa7Var.Q.getTextX();
                textY = aa7Var.Q.getTextY();
            }
            float x = aa7Var.Q.getX() + w97Var.getX() + textX;
            float y = aa7Var.Q.getY() + w97Var.getY() + textY;
            float f9 = textX;
            if (aa7Var.Q.getMessageObject() != null) {
                a87 messageObject = aa7Var.Q.getMessageObject();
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
                            TextPaint[] textPaintArr = ctb.y2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = ctb.y2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = ctb.y2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = ctb.y2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = ctb.y2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = ctb.y2[5];
                            break;
                    }
                } else {
                    textPaint = ctb.o2;
                }
            } else {
                c2 = 3;
                textPaint = ctb.o2;
            }
            float textSize = textPaint.getTextSize();
            iy1 iy1Var2 = aa7Var.S;
            if (iy1Var2 != null) {
                int[] iArr3 = this.m0;
                iy1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = aa7Var.S.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = aa7Var.S.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = aa7Var.S.getMeasuredHeight() + i6;
                float S1 = gl.S1(paddingLeft, x, aa7Var.E);
                float S12 = gl.S1((aa7Var.S.getPaddingTop() + i5) - aa7Var.S.getScrollY(), y, aa7Var.E);
                float S13 = gl.S1(textSize2, textSize, aa7Var.E);
                f = textY;
                f3 = S12;
                f4 = f10;
                f5 = S13;
                f2 = S1;
            } else {
                wj4 wj4Var2 = aa7Var.m0;
                if (wj4Var2 != null) {
                    float[] fArr2 = (float[]) wj4Var2.b;
                    if (((boolean[]) wj4Var2.c)[0] && wj4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        rsc rscVar = (rsc) ((px) wj4Var2.d).d;
                        rscVar.getLocationOnScreen(rscVar.I3);
                        int[] iArr4 = rscVar.I3;
                        f = textY;
                        fArr2[0] = iArr4[0] + rscVar.e3;
                        float f11 = iArr4[1];
                        fArr2[1] = rscVar.f3 + f11;
                        RectF rectF = rscVar.j0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        wj4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((rsc) ((px) aa7Var.m0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float S14 = gl.S1(fArr[0], x, aa7Var.E);
                    float S15 = gl.S1(fArr[1], y, aa7Var.E);
                    height = f12;
                    f2 = S14;
                    f3 = S15;
                    f5 = gl.S1(textSize3, textSize, aa7Var.E);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = aa7Var.E;
            if (aa7Var.v0 != null) {
                f4 = aa7Var.w0;
            }
            float S16 = gl.S1(f4, ((1.0f - w97Var.getScaleY()) * w97Var.getHeight()) + w97Var.getY(), aa7Var.E);
            if (w97Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float S17 = gl.S1(0.0f, f6, aa7Var.E);
            if (aa7Var.v0 != null) {
                height = aa7Var.x0;
            }
            float S18 = gl.S1(height, w97Var.getY() + w97Var.getHeight(), aa7Var.E);
            if (w97Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float S19 = gl.S1(0.0f, f7, aa7Var.E);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, S16 + 1.0f, getWidth(), S18 - 1.0f, 255, 31);
            if (aa7Var.S != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-aa7Var.S.getX()) - aa7Var.S.getPaddingLeft(), ((-aa7Var.S.getY()) - aa7Var.S.getPaddingTop()) + aa7Var.S.getScrollY());
                float alpha = aa7Var.S.getAlpha();
                aa7Var.S.setAlpha(1.0f);
                if (aa7Var.E < 0.001f) {
                    if (aa7Var.V != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, aa7Var.S.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(aa7Var.S.getX() + aa7Var.S.getPaddingLeft(), 0.0f, ((aa7Var.S.getX() + aa7Var.S.getPaddingLeft()) + aa7Var.S.getWidth()) - aa7Var.S.getPaddingRight(), aa7Var.S.getHeight(), (int) mm9.e(aa7Var.E, 0.1f, 1.0f, 255.0f), 31);
                        aa7Var.V.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(ctb.v0(ctb.Je, this.s0));
                        paint.setAlpha((int) mm9.e(aa7Var.E, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(aa7Var.S.getPaddingLeft(), aa7Var.S.getY(), ((aa7Var.S.getX() + aa7Var.S.getPaddingLeft()) + aa7Var.S.getWidth()) - aa7Var.S.getPaddingRight(), aa7Var.S.getY() + aa7Var.S.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = aa7Var.U;
                if (cVar != null) {
                    cVar.a(canvas2, new khc() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            aa7 aa7Var2 = v97.this.t0;
                            canvas3.translate(aa7Var2.S.getX(), aa7Var2.S.getY() - aa7Var2.S.getScrollY());
                            float textSize4 = f5 / aa7Var2.S.getTextSize();
                            canvas3.scale(textSize4, textSize4, aa7Var2.S.getPaddingLeft(), aa7Var2.S.getPaddingTop());
                            aa7Var2.S.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                aa7Var.S.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (aa7Var.m0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((rsc) ((px) aa7Var.m0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    wj4 wj4Var3 = aa7Var.m0;
                    if (!((boolean[]) wj4Var3.c)[0]) {
                        rsc rscVar2 = (rsc) ((px) wj4Var3.d).d;
                        StaticLayout staticLayout = rscVar2.Q0;
                        TextPaint textPaint2 = rscVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            rscVar2.Q0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            aa7Var.Q.getTransitionParams().y0 = true;
            yc2 yc2Var2 = aa7Var.v0;
            if (yc2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float S110 = gl.S1(1.0f, w97Var.getScaleX(), aa7Var.E);
                canvas2.scale(S110, S110, (-aa7Var.Q.getX()) + w97Var.getWidth(), (-aa7Var.Q.getY()) + w97Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (aa7Var.Q.L0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, aa7Var.Q.getPaddingTop());
                    aa7Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                }
                aa7Var.Q.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.n0;
                yc2Var2.getLocationInWindow(iArr5);
                if (aa7Var.v0.getParent() instanceof View) {
                    i2 = (int) ((View) aa7Var.v0.getParent()).getTranslationY();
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
                float S111 = gl.S1(aa7Var.Q.getX() + w97Var.getX(), iArr6[c3], 1.0f - aa7Var.E);
                float S112 = gl.S1(aa7Var.Q.getY() + w97Var.getY(), iArr6[1], 1.0f - aa7Var.E);
                canvas2.save();
                canvas2.translate(S111, S112);
                float S113 = gl.S1(1.0f, w97Var.getScaleX(), aa7Var.E);
                canvas2.scale(S113, S113, (-aa7Var.Q.getX()) + w97Var.getWidth(), (-aa7Var.Q.getY()) + w97Var.getHeight());
                aa7Var.Q.getTransitionParams().L1 = 1.0f - aa7Var.E;
                aa7Var.Q.getTransitionParams().h0 = rect.left * aa7Var.E;
                aa7Var.Q.getTransitionParams().k0 = rect.top * aa7Var.E;
                aa7Var.Q.getTransitionParams().i0 = rect.right * aa7Var.E;
                fd2 transitionParams = aa7Var.Q.getTransitionParams();
                float f16 = aa7Var.E;
                transitionParams.j0 = rect.bottom * f16;
                aa7Var.Q.setTimeAlpha(1.0f - f16);
                if (aa7Var.Q.L0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, aa7Var.v0.getWidth(), aa7Var.v0.getHeight(), (int) (aa7Var.E * 255.0f), 31);
                    canvas2.translate(0.0f, aa7Var.Q.getPaddingTop());
                    aa7Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, aa7Var.v0.getWidth(), aa7Var.v0.getHeight(), (int) ((1.0f - aa7Var.E) * 255.0f), 31);
                    canvas2.translate(0.0f, aa7Var.v0.getPaddingTop());
                    aa7Var.v0.M0(canvas2, true, false);
                    canvas2.restore();
                }
                aa7Var.Q.draw(canvas2);
                if (aa7Var.Q.getTransitionParams().x0) {
                    aa7Var.Q.h1(canvas2, 1.0f);
                    aa7Var.Q.A1(1.0f - aa7Var.E, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = gl.P;
            rectF2.set(0.0f, S16, getWidth(), gl.M(14.0f) + S16);
            vn3 vn3Var = this.q0;
            vn3Var.s(canvas2, rectF2, 1, S17);
            rectF2.set(0.0f, S18 - gl.M(14.0f), getWidth(), S18);
            vn3Var.s(canvas2, rectF2, 3, S19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (aa7Var.w) {
            if (aa7Var.y) {
                aa7Var.o(r10, 1.0f);
                c = 0;
                aa7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = aa7Var.X.getWidth();
            aa7Var.X.getHeight();
            canvas2.translate(gl.S1(gl.M(6.0f) + (i8 - (width - r97Var.m())), aa7Var.X.getX(), aa7Var.E), gl.S1(iArr[r10], aa7Var.X.getY(), aa7Var.E));
            if (aa7Var.s && aa7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, aa7Var.X.getWidth(), aa7Var.X.getHeight(), (int) (aa7Var.E * 255.0f), 31);
            }
            aa7Var.X.draw(canvas2);
            if (aa7Var.s && aa7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (aa7Var.l0 != null) {
            if (aa7Var.J == null) {
                aa7Var.J = new tl(gl.M(24.0f), 23, this, false);
            }
            Rect rect2 = gl.Q;
            rect2.set((int) ((aa7Var.l0.right - gl.M(12.0f)) - gl.M(24.0f)), (int) ((aa7Var.l0.bottom - gl.M(12.0f)) - gl.M(24.0f)), (int) (aa7Var.l0.right - gl.M(12.0f)), (int) (aa7Var.l0.bottom - gl.M(12.0f)));
            RectF rectF3 = gl.P;
            rectF3.set(rect2);
            rectF3.inset(-gl.M(12.0f), -gl.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.r0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (aa7Var.J.e() * 30.0f * aa7Var.E));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            aa7Var.J.setBounds(rect2);
            tl tlVar = aa7Var.J;
            tlVar.w = (int) (aa7Var.E * 255.0f);
            tlVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        aa7 aa7Var = this.t0;
        if (aa7Var.w) {
            if (view != aa7Var.X) {
                yc2 yc2Var = aa7Var.Q;
                if (view == yc2Var && yc2Var != null && yc2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
