package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class pi7 extends l4b {
    public final int[] a0;
    public final int[] b0;
    public int c0;
    public final int[] d0;
    public final re3 e0;
    public final Paint f0;
    public final f6c g0;
    public final ui7 h0;

    public pi7(ui7 ui7Var, Context context, f6c f6cVar) {
        super(context, null);
        this.h0 = ui7Var;
        this.g0 = f6cVar;
        this.a0 = new int[2];
        this.b0 = new int[2];
        this.c0 = 0;
        this.d0 = new int[2];
        this.e0 = new re3((byte) 12);
        i83 i83Var = i83.f;
        this.f0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        li7 li7Var;
        bf2 bf2Var;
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
        ui7 ui7Var = this.h0;
        int[] iArr2 = ui7Var.u0;
        Paint paint = ui7Var.W;
        float[] fArr = ui7Var.v0;
        Rect rect = ui7Var.B0;
        qi7 qi7Var = ui7Var.N;
        if (ui7Var.w && (bf2Var = ui7Var.T) != null && bf2Var.getCurrentPosition() == null) {
            if (ui7Var.x) {
                yz1 yz1Var = ui7Var.V;
                if (yz1Var != null) {
                    yz1Var.setAlpha(0.0f);
                } else {
                    pp4 pp4Var = ui7Var.p0;
                    if (pp4Var != null) {
                        pp4Var.F(true);
                    }
                }
                ui7Var.x = false;
            }
            if (ui7Var.T.getMessageObject() != null && ui7Var.T.getMessageObject().D == 15) {
                textX = ui7Var.T.getPhotoImage().O0;
                textY = ui7Var.T.getPhotoImage().P0;
            } else {
                textX = ui7Var.T.getTextX();
                textY = ui7Var.T.getTextY();
            }
            float x = ui7Var.T.getX() + qi7Var.getX() + textX;
            float y = ui7Var.T.getY() + qi7Var.getY() + textY;
            float f9 = textX;
            if (ui7Var.T.getMessageObject() != null) {
                ug7 messageObject = ui7Var.T.getMessageObject();
                c2 = 3;
                if (messageObject.P1 >= 1 && messageObject.k != null && !messageObject.y2()) {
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
                            TextPaint[] textPaintArr = j6c.s2;
                            if (z) {
                                textPaint = textPaintArr[0];
                                break;
                            } else {
                                textPaint = textPaintArr[2];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = j6c.s2;
                            if (z) {
                                textPaint = textPaintArr2[1];
                                break;
                            } else {
                                textPaint = textPaintArr2[3];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = j6c.s2;
                            if (z) {
                                textPaint = textPaintArr3[2];
                                break;
                            } else {
                                textPaint = textPaintArr3[4];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = j6c.s2;
                            if (z) {
                                textPaint = textPaintArr4[3];
                                break;
                            } else {
                                textPaint = textPaintArr4[5];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = j6c.s2;
                            if (z) {
                                textPaint = textPaintArr5[4];
                                break;
                            } else {
                                textPaint = textPaintArr5[5];
                                break;
                            }
                        default:
                            textPaint = j6c.s2[5];
                            break;
                    }
                } else {
                    textPaint = j6c.i2;
                }
            } else {
                c2 = 3;
                textPaint = j6c.i2;
            }
            float textSize = textPaint.getTextSize();
            yz1 yz1Var2 = ui7Var.V;
            if (yz1Var2 != null) {
                int[] iArr3 = this.a0;
                yz1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = ui7Var.V.getPaddingLeft() + iArr3[0];
                int i5 = iArr3[1];
                float textSize2 = ui7Var.V.getTextSize();
                int i6 = iArr3[1];
                float f10 = i6;
                height = ui7Var.V.getMeasuredHeight() + i6;
                float U1 = cm.U1(paddingLeft, x, ui7Var.H);
                float U12 = cm.U1((ui7Var.V.getPaddingTop() + i5) - ui7Var.V.getScrollY(), y, ui7Var.H);
                float U13 = cm.U1(textSize2, textSize, ui7Var.H);
                f = textY;
                f3 = U12;
                f4 = f10;
                f5 = U13;
                f2 = U1;
            } else {
                pp4 pp4Var2 = ui7Var.p0;
                if (pp4Var2 != null) {
                    float[] fArr2 = (float[]) pp4Var2.b;
                    if (((boolean[]) pp4Var2.c)[0] && pp4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        j8d j8dVar = (j8d) ((ty) pp4Var2.d).d;
                        j8dVar.getLocationOnScreen(j8dVar.P3);
                        int[] iArr4 = j8dVar.P3;
                        f = textY;
                        fArr2[0] = iArr4[0] + j8dVar.l3;
                        float f11 = iArr4[1];
                        fArr2[1] = j8dVar.m3 + f11;
                        RectF rectF = j8dVar.l0;
                        fArr2[2] = rectF.top + f11;
                        fArr2[c2] = f11 + rectF.bottom;
                        pp4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((j8d) ((ty) ui7Var.p0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f12 = fArr[c2];
                    float U14 = cm.U1(fArr[0], x, ui7Var.H);
                    float U15 = cm.U1(fArr[1], y, ui7Var.H);
                    height = f12;
                    f2 = U14;
                    f3 = U15;
                    f5 = cm.U1(textSize3, textSize, ui7Var.H);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f13 = ui7Var.H;
            if (ui7Var.y0 != null) {
                f4 = ui7Var.z0;
            }
            float U16 = cm.U1(f4, ((1.0f - qi7Var.getScaleY()) * qi7Var.getHeight()) + qi7Var.getY(), ui7Var.H);
            if (qi7Var.canScrollVertically(-1)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            float U17 = cm.U1(0.0f, f6, ui7Var.H);
            if (ui7Var.y0 != null) {
                height = ui7Var.A0;
            }
            float U18 = cm.U1(height, qi7Var.getY() + qi7Var.getHeight(), ui7Var.H);
            if (qi7Var.canScrollVertically(1)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            float U19 = cm.U1(0.0f, f7, ui7Var.H);
            iArr = iArr2;
            float f14 = f;
            canvas.saveLayerAlpha(0.0f, U16 + 1.0f, getWidth(), U18 - 1.0f, 255, 31);
            if (ui7Var.V != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-ui7Var.V.getX()) - ui7Var.V.getPaddingLeft(), ((-ui7Var.V.getY()) - ui7Var.V.getPaddingTop()) + ui7Var.V.getScrollY());
                float alpha = ui7Var.V.getAlpha();
                ui7Var.V.setAlpha(1.0f);
                if (ui7Var.H < 0.001f) {
                    if (ui7Var.Y != null) {
                        canvas2.save();
                        canvas2.translate(0.0f, ui7Var.V.getY());
                        f8 = alpha;
                        canvas2.saveLayerAlpha(ui7Var.V.getX() + ui7Var.V.getPaddingLeft(), 0.0f, ((ui7Var.V.getX() + ui7Var.V.getPaddingLeft()) + ui7Var.V.getWidth()) - ui7Var.V.getPaddingRight(), ui7Var.V.getHeight(), (int) le9.v(ui7Var.H, 0.1f, 1.0f, 255.0f), 31);
                        ui7Var.Y.a(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    } else {
                        f8 = alpha;
                        paint.setColor(j6c.u0(j6c.De, this.g0));
                        paint.setAlpha((int) le9.v(ui7Var.H, 0.1f, 1.0f, paint.getAlpha()));
                        canvas2.drawRect(ui7Var.V.getPaddingLeft(), ui7Var.V.getY(), ((ui7Var.V.getX() + ui7Var.V.getPaddingLeft()) + ui7Var.V.getWidth()) - ui7Var.V.getPaddingRight(), ui7Var.V.getY() + ui7Var.V.getHeight(), paint);
                    }
                } else {
                    f8 = alpha;
                }
                c cVar = ui7Var.X;
                if (cVar != null) {
                    cVar.a(canvas2, new qvc() {
                        @Override
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            ui7 ui7Var2 = pi7.this.h0;
                            canvas3.translate(ui7Var2.V.getX(), ui7Var2.V.getY() - ui7Var2.V.getScrollY());
                            float textSize4 = f5 / ui7Var2.V.getTextSize();
                            canvas3.scale(textSize4, textSize4, ui7Var2.V.getPaddingLeft(), ui7Var2.V.getPaddingTop());
                            ui7Var2.V.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                ui7Var.V.setAlpha(f8);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (ui7Var.p0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f13) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((j8d) ((ty) ui7Var.p0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    pp4 pp4Var3 = ui7Var.p0;
                    if (!((boolean[]) pp4Var3.c)[0]) {
                        j8d j8dVar2 = (j8d) ((ty) pp4Var3.d).d;
                        StaticLayout staticLayout = j8dVar2.S0;
                        TextPaint textPaint2 = j8dVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(255);
                            j8dVar2.S0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            ui7Var.T.getTransitionParams().y0 = true;
            bf2 bf2Var2 = ui7Var.y0;
            if (bf2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f13 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f9, -f14);
                float U110 = cm.U1(1.0f, qi7Var.getScaleX(), ui7Var.H);
                canvas2.scale(U110, U110, (-ui7Var.T.getX()) + qi7Var.getWidth(), (-ui7Var.T.getY()) + qi7Var.getHeight());
                float f15 = f5 / textSize;
                canvas2.scale(f15, f15, f9, f14);
                if (ui7Var.T.K0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, ui7Var.T.getPaddingTop());
                    ui7Var.T.L0(canvas2, true, false);
                    canvas2.restore();
                }
                ui7Var.T.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.b0;
                bf2Var2.getLocationInWindow(iArr5);
                if (ui7Var.y0.getParent() instanceof View) {
                    i2 = (int) ((View) ui7Var.y0.getParent()).getTranslationY();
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
                float U111 = cm.U1(ui7Var.T.getX() + qi7Var.getX(), iArr6[c3], 1.0f - ui7Var.H);
                float U112 = cm.U1(ui7Var.T.getY() + qi7Var.getY(), iArr6[1], 1.0f - ui7Var.H);
                canvas2.save();
                canvas2.translate(U111, U112);
                float U113 = cm.U1(1.0f, qi7Var.getScaleX(), ui7Var.H);
                canvas2.scale(U113, U113, (-ui7Var.T.getX()) + qi7Var.getWidth(), (-ui7Var.T.getY()) + qi7Var.getHeight());
                ui7Var.T.getTransitionParams().L1 = 1.0f - ui7Var.H;
                ui7Var.T.getTransitionParams().h0 = rect.left * ui7Var.H;
                ui7Var.T.getTransitionParams().k0 = rect.top * ui7Var.H;
                ui7Var.T.getTransitionParams().i0 = rect.right * ui7Var.H;
                if2 transitionParams = ui7Var.T.getTransitionParams();
                float f16 = ui7Var.H;
                transitionParams.j0 = rect.bottom * f16;
                ui7Var.T.setTimeAlpha(1.0f - f16);
                if (ui7Var.T.K0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, ui7Var.y0.getWidth(), ui7Var.y0.getHeight(), (int) (ui7Var.H * 255.0f), 31);
                    canvas2.translate(0.0f, ui7Var.T.getPaddingTop());
                    ui7Var.T.L0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, ui7Var.y0.getWidth(), ui7Var.y0.getHeight(), (int) ((1.0f - ui7Var.H) * 255.0f), 31);
                    canvas2.translate(0.0f, ui7Var.y0.getPaddingTop());
                    ui7Var.y0.L0(canvas2, true, false);
                    canvas2.restore();
                }
                ui7Var.T.draw(canvas2);
                if (ui7Var.T.getTransitionParams().x0) {
                    ui7Var.T.g1(canvas2, 1.0f);
                    ui7Var.T.z1(1.0f - ui7Var.H, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = cm.P;
            rectF2.set(0.0f, U16, getWidth(), cm.M(14.0f) + U16);
            re3 re3Var = this.e0;
            re3Var.n(canvas2, rectF2, 1, U17);
            rectF2.set(0.0f, U18 - cm.M(14.0f), getWidth(), U18);
            re3Var.n(canvas2, rectF2, 3, U19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (ui7Var.w) {
            if (ui7Var.y) {
                ui7Var.o(r10, 1.0f);
                c = 0;
                ui7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i8 = iArr[c];
            int width = ui7Var.a0.getWidth();
            ui7Var.a0.getHeight();
            canvas2.translate(cm.U1(cm.M(6.0f) + (i8 - (width - li7Var.m())), ui7Var.a0.getX(), ui7Var.H), cm.U1(iArr[r10], ui7Var.a0.getY(), ui7Var.H));
            if (ui7Var.s && ui7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, ui7Var.a0.getWidth(), ui7Var.a0.getHeight(), (int) (ui7Var.H * 255.0f), 31);
            }
            ui7Var.a0.draw(canvas2);
            if (ui7Var.s && ui7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (ui7Var.o0 != null) {
            if (ui7Var.M == null) {
                ui7Var.M = new pm(cm.M(24.0f), 23, this, false);
            }
            Rect rect2 = cm.Q;
            rect2.set((int) ((ui7Var.o0.right - cm.M(12.0f)) - cm.M(24.0f)), (int) ((ui7Var.o0.bottom - cm.M(12.0f)) - cm.M(24.0f)), (int) (ui7Var.o0.right - cm.M(12.0f)), (int) (ui7Var.o0.bottom - cm.M(12.0f)));
            RectF rectF3 = cm.P;
            rectF3.set(rect2);
            rectF3.inset(-cm.M(12.0f), -cm.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.f0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (ui7Var.M.e() * 30.0f * ui7Var.H));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            ui7Var.M.setBounds(rect2);
            pm pmVar = ui7Var.M;
            pmVar.w = (int) (ui7Var.H * 255.0f);
            pmVar.draw(canvas2);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ui7 ui7Var = this.h0;
        if (ui7Var.w) {
            if (view != ui7Var.a0) {
                bf2 bf2Var = ui7Var.T;
                if (view == bf2Var && bf2Var != null && bf2Var.getCurrentPosition() == null) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
