package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class b91 extends View implements v94 {
    public final byte a;
    public Object b;
    public Object c;

    public b91(Activity activity) {
        super(activity);
        this.a = (byte) 17;
        Paint paint = new Paint(1);
        this.b = paint;
        xh8 xh8Var = new xh8(10);
        this.c = xh8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        xh8Var.setCallback(this);
        xh8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        int i2;
        if (f > 0.0f) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        setVisibility(i2);
        setAlpha(f);
    }

    public final boolean a() {
        wl0 wl0Var = (wl0) this.b;
        if (wl0Var.t) {
            if ((wl0Var.m == 1.0f || !wl0Var.p) && wl0Var.n && wl0Var.d.getAlpha() == 1.0f && getVisibility() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                int measuredWidth = getMeasuredWidth();
                zv1 zv1Var = (zv1) this.c;
                int backgroundSizeY = zv1Var.m1.getBackgroundSizeY();
                float x = getX();
                float m7 = zv1Var.m7(this);
                xv1 xv1Var = zv1Var.Ca;
                if (xv1Var != null) {
                    xv1Var.b(x, m7, measuredWidth, backgroundSizeY);
                } else {
                    brb.q(x, m7, measuredWidth, backgroundSizeY);
                }
                canvas.drawRoundRect(rectF, hm.L(18.0f), hm.L(18.0f), zv1Var.getThemedPaint("paintChatActionBackground"));
                xv1 xv1Var2 = zv1Var.Ca;
                if (xv1Var2 == null ? brb.b1() : xv1Var2.g()) {
                    canvas.drawRoundRect(rectF, hm.L(18.0f), hm.L(18.0f), zv1Var.getThemedPaint("paintChatActionBackgroundDarken"));
                }
                super.dispatchDraw(canvas);
                return;
            case 9:
                y85 y85Var = (y85) this.c;
                j53 j53Var = y85Var.d0;
                float measuredWidth2 = (1.0f - j53Var.g) * y85Var.e0.getMeasuredWidth();
                canvas.save();
                hg0 hg0Var = (hg0) this.b;
                hg0Var.setBounds(0, 0, hm.L(50.0f) + ((int) ((y85Var.f0.getMeasuredWidth() * j53Var.g) + measuredWidth2)), getMeasuredHeight());
                hg0Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 11:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((qm5) this.b)).o(canvas, 0);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void drawableStateChanged() {
        switch (this.a) {
            case 9:
                super.drawableStateChanged();
                ((hg0) this.b).setState(getDrawableState());
                return;
            default:
                super.drawableStateChanged();
                return;
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        switch (this.a) {
            case 9:
                super.jumpDrawablesToCurrentState();
                ((hg0) this.b).jumpToCurrentState();
                return;
            default:
                super.jumpDrawablesToCurrentState();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        View view;
        Paint paint;
        Bitmap[] bitmapArr;
        b91 b91Var;
        boolean z;
        int themedColor;
        int i;
        Canvas canvas2 = canvas;
        int i2 = 0;
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                int paddingLeft = getPaddingLeft();
                float width = ((getWidth() - paddingLeft) - getPaddingRight()) / 7.0f;
                while (i2 < 7) {
                    canvas2.drawText(((String[]) this.b)[i2], (width / 2.0f) + (i2 * width) + paddingLeft, ((getMeasuredHeight() - hm.L(2.0f)) / 2.0f) + hm.L(5.0f), ((m91) this.c).f);
                    i2++;
                }
                return;
            case 1:
                Paint paint2 = (Paint) this.b;
                gj1 gj1Var = (gj1) this.c;
                mc0 mc0Var = gj1Var.f;
                if (mc0Var != null && mc0Var.getImageReceiver().E()) {
                    paint2.setAlpha((int) (gj1Var.s.getAlpha() * gj1Var.f.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint2);
                    return;
                }
                return;
            case 2:
            case 9:
            case 11:
            default:
                super.onDraw(canvas);
                return;
            case 3:
                wl0 wl0Var = (wl0) this.b;
                Paint paint3 = wl0Var.x;
                wqb wqbVar = wl0Var.y;
                Paint paint4 = wl0Var.w;
                boolean z2 = wl0Var.b;
                View view2 = wl0Var.c;
                b91 b91Var2 = wl0Var.d;
                if (b91Var2 != null) {
                    if (b91Var2.getMeasuredHeight() != 0 || b91Var2.getMeasuredWidth() != 0) {
                        if (z2 && !wl0Var.t && !wl0Var.p) {
                            wl0Var.a();
                            wl0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = wl0Var.g;
                        if ((bitmapArr2 != null || wl0Var.o) && wl0Var.p) {
                            boolean z3 = wl0Var.n;
                            float f2 = wl0Var.m;
                            if (z3) {
                                if (f2 != 1.0f) {
                                    float f3 = f2 + 0.09f;
                                    wl0Var.m = f3;
                                    if (f3 > 1.0f) {
                                        wl0Var.m = 1.0f;
                                    }
                                    b91Var2.invalidate();
                                }
                            } else if (f2 != 0.0f) {
                                float f4 = f2 - 0.09f;
                                wl0Var.m = f4;
                                if (f4 < 0.0f) {
                                    wl0Var.m = 0.0f;
                                }
                                b91Var2.invalidate();
                            }
                        }
                        if (wl0Var.p) {
                            f = wl0Var.m;
                        } else {
                            f = 1.0f;
                        }
                        if (bitmapArr2 == null && wl0Var.o) {
                            paint3.setAlpha((int) (f * 50.0f));
                            canvas2.drawPaint(paint3);
                            return;
                        }
                        if (f == 1.0f) {
                            canvas2.save();
                            paint = paint4;
                            z = z2;
                            view = view2;
                            b91Var = b91Var2;
                            bitmapArr = bitmapArr2;
                        } else {
                            view = view2;
                            paint = paint4;
                            bitmapArr = bitmapArr2;
                            b91Var = b91Var2;
                            z = z2;
                            canvas.saveLayerAlpha(0.0f, 0.0f, b91Var2.getMeasuredWidth(), b91Var2.getMeasuredHeight(), (int) (f * 255.0f), 31);
                            canvas2 = canvas;
                        }
                        if (bitmapArr != null) {
                            paint.setAlpha((int) (f * 255.0f));
                            if (z) {
                                canvas2.translate(0.0f, wl0Var.u);
                            }
                            canvas2.save();
                            canvas2.scale(b91Var.getMeasuredWidth() / bitmapArr[1].getWidth(), b91Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                            canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint);
                            canvas2.restore();
                            canvas2.save();
                            if (!z) {
                                canvas2.translate(0.0f, wl0Var.u);
                            }
                            canvas2.scale(b91Var.getMeasuredWidth() / bitmapArr[0].getWidth(), wl0Var.s / bitmapArr[0].getHeight());
                            canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint);
                            canvas2.restore();
                            wl0Var.t = true;
                            canvas2.drawColor(436207616);
                        }
                        canvas2.restore();
                        if (wl0Var.n && !wl0Var.k) {
                            if (wl0Var.g == null || wl0Var.l) {
                                wl0Var.k = true;
                                wl0Var.l = false;
                                if (wl0Var.e == null) {
                                    wl0Var.e = new Bitmap[2];
                                    wl0Var.j = new Canvas[2];
                                }
                                int i3 = 0;
                                while (i3 < 2) {
                                    if (wl0Var.e[i3] != null && b91Var.getMeasuredWidth() == wl0Var.r && b91Var.getMeasuredHeight() == wl0Var.q) {
                                        wl0Var.e[i3].eraseColor(0);
                                    } else {
                                        int measuredHeight = b91Var.getMeasuredHeight();
                                        int measuredWidth = b91Var.getMeasuredWidth();
                                        int L = hm.L(200.0f) + hm.m;
                                        wl0Var.s = L;
                                        if (i3 == 0) {
                                            measuredHeight = L;
                                        }
                                        try {
                                            wl0Var.e[i3] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                            wl0Var.j[i3] = new Canvas(wl0Var.e[i3]);
                                        } catch (Exception e) {
                                            fd4.g(e, true);
                                            hm.c3(new f00(wl0Var, (byte) 11));
                                            return;
                                        }
                                    }
                                    if (i3 == 1) {
                                        wl0Var.e[i3].eraseColor(brb.v0(brb.d6, wqbVar));
                                    }
                                    wl0Var.j[i3].save();
                                    wl0Var.j[i3].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                    Drawable background = view.getBackground();
                                    if (background == null) {
                                        if (wqbVar instanceof xv1) {
                                            background = ((xv1) wqbVar).l();
                                        } else {
                                            background = brb.s0();
                                        }
                                    }
                                    View view3 = view;
                                    view3.setTag(67108867, Integer.valueOf(i3));
                                    if (i3 == 0) {
                                        wl0Var.j[i3].translate(0.0f, -wl0Var.u);
                                        view3.draw(wl0Var.j[i3]);
                                    }
                                    if (background != null && i3 == 1) {
                                        Rect bounds = background.getBounds();
                                        background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                        background.draw(wl0Var.j[i3]);
                                        background.setBounds(bounds);
                                        view3.draw(wl0Var.j[i3]);
                                    }
                                    view3.setTag(67108867, null);
                                    wl0Var.j[i3].restore();
                                    i3++;
                                    view = view3;
                                }
                                wl0Var.q = b91Var.getMeasuredHeight();
                                wl0Var.r = b91Var.getMeasuredWidth();
                                wl0Var.v.b = b91Var.getMeasuredWidth();
                                wl0Var.v.c = b91Var.getMeasuredHeight();
                                vl0 vl0Var = wl0Var.v;
                                if (vl0Var.b != 0 && vl0Var.c != 0) {
                                    bq3 bq3Var = wl0Var.a;
                                    if (bq3Var == null) {
                                        bq3Var = new bq3("blur_thread_" + wl0Var, true);
                                        wl0Var.a = bq3Var;
                                    }
                                    bq3Var.postRunnable(wl0Var.v);
                                    return;
                                }
                                wl0Var.k = false;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                Paint paint5 = (Paint) this.b;
                ja2 ja2Var = (ja2) this.c;
                mc0 mc0Var2 = ja2Var.e;
                if (mc0Var2 != null && mc0Var2.getImageReceiver().E()) {
                    paint5.setAlpha((int) (ja2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint5);
                    return;
                }
                return;
            case 5:
                Paint paint6 = (Paint) this.b;
                dp2 dp2Var = (dp2) this.c;
                df0 df0Var = dp2Var.x;
                if (df0Var != null && df0Var.getImageReceiver().E()) {
                    paint6.setColor(1426063360);
                    paint6.setAlpha((int) (dp2Var.x.getImageReceiver().i1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), hm.L(20.0f), hm.L(20.0f), paint6);
                    return;
                }
                return;
            case 6:
                Paint paint7 = (Paint) this.b;
                hv2 hv2Var = (hv2) this.c;
                df0 df0Var2 = hv2Var.e;
                if (df0Var2 != null && df0Var2.getImageReceiver().E()) {
                    paint7.setAlpha((int) (hv2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint7);
                    return;
                }
                return;
            case 7:
                canvas2.drawColor(855638016);
                lf4 lf4Var = (lf4) this.c;
                FrameLayout frameLayout = lf4Var.a;
                float[] fArr = lf4Var.E;
                ff4.a(frameLayout, (FrameLayout) this.b, fArr);
                canvas2.save();
                float y = frameLayout.getY() + ((View) frameLayout.getParent()).getY();
                if (y < 1.0f) {
                    canvas2.clipRect(0.0f, (fArr[1] - y) + 1.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                canvas2.translate(fArr[0], fArr[1]);
                frameLayout.draw(canvas2);
                canvas2.restore();
                return;
            case 8:
                Paint paint8 = (Paint) this.b;
                mc5 mc5Var = (mc5) this.c;
                boolean z4 = mc5Var.F;
                float f5 = mc5Var.G;
                if (z4) {
                    if (f5 != 1.0f) {
                        float f6 = f5 + 0.064f;
                        mc5Var.G = f6;
                        if (f6 > 1.0f) {
                            mc5Var.G = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f5 != 0.0f) {
                    float f7 = f5 - 0.064f;
                    mc5Var.G = f7;
                    if (f7 < 0.0f) {
                        mc5Var.G = 0.0f;
                    }
                    invalidate();
                }
                paint8.setColor(co2.f(mc5Var.G, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - hm.L(25.0f), (hm.L(5.0f) * mc5Var.G) + hm.L(35.0f), paint8);
                return;
            case 10:
                Paint paint9 = (Paint) this.b;
                re5 re5Var = (re5) this.c;
                if (re5Var.d != null && re5Var.n.getVisibility() == 0 && re5Var.d.getImageReceiver().E()) {
                    paint9.setAlpha((int) (re5Var.n.getAlpha() * re5Var.d.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    return;
                }
                return;
            case 12:
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                canvas2.drawCircle(measuredWidth2, measuredHeight2, getMeasuredWidth() / 2.0f, (Paint) this.b);
                nn8.d().f(-hm.L(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas2.drawCircle(measuredWidth2, measuredHeight2, (getMeasuredWidth() / 2.0f) - hm.L(2.0f), nn8.d().e());
                float L2 = hm.L(18.0f) / 2.0f;
                Drawable drawable = (Drawable) this.c;
                drawable.setBounds((int) (measuredWidth2 - L2), (int) (measuredHeight2 - L2), (int) (measuredWidth2 + L2), (int) (measuredHeight2 + L2));
                drawable.draw(canvas2);
                return;
            case 13:
                canvas2.drawColor(855638016);
                g76 g76Var = (g76) this.c;
                FrameLayout frameLayout2 = g76Var.n;
                float[] fArr2 = g76Var.J;
                g76.a(frameLayout2, (FrameLayout) this.b, fArr2);
                canvas2.save();
                float y2 = frameLayout2.getY() + ((View) frameLayout2.getParent()).getY();
                if (y2 < 1.0f) {
                    canvas2.clipRect(0.0f, (fArr2[1] - y2) + 1.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                canvas2.translate(fArr2[0], fArr2[1]);
                frameLayout2.draw(canvas2);
                canvas2.restore();
                return;
            case 14:
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null && !bitmap.isRecycled()) {
                    float width2 = getWidth();
                    float height = getHeight();
                    float max = Math.max(width2 / ((Bitmap) this.c).getWidth(), height / ((Bitmap) this.c).getHeight());
                    canvas2.save();
                    canvas2.translate(b10.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), b10.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    return;
                }
                return;
            case 15:
                Paint paint10 = (Paint) this.b;
                di6 di6Var = (di6) this.c;
                ej1 ej1Var = di6Var.r;
                mc0 mc0Var3 = di6Var.e;
                if (mc0Var3 != null && ej1Var.getVisibility() == 0) {
                    paint10.setAlpha((int) (ej1Var.getAlpha() * mc0Var3.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint10);
                    return;
                }
                return;
            case 16:
                uc6 uc6Var = (uc6) this.b;
                super.onDraw(canvas);
                mn mnVar = (mn) this.c;
                mnVar.a = this;
                mnVar.e(false, 0.0f);
                float f8 = mnVar.c;
                if (f8 != 0.0f) {
                    if (f8 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (mnVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = hm.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    uc6Var.e(rectF);
                    uc6Var.j(24.0f);
                    uc6Var.g(co2.p(-1, 20), co2.p(-1, 50), co2.p(-1, 50), co2.p(-1, 70));
                    uc6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    return;
                }
                return;
            case 17:
                Paint paint11 = (Paint) this.b;
                paint11.setStrokeWidth(hm.N(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, hm.L(10.0f), paint11);
                xh8 xh8Var = (xh8) this.c;
                xh8Var.setBounds(0, 0, hm.L(10.0f), hm.L(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - hm.L(10.0f)) / 2.0f, (getHeight() - hm.L(10.0f)) / 2.0f);
                xh8Var.draw(canvas2);
                canvas2.restore();
                return;
            case 18:
                if (!((g4a) this.c).R0) {
                    dispatchDraw(canvas);
                    return;
                } else {
                    canvas2.drawColor(brb.v0(brb.G8, (wqb) this.b));
                    return;
                }
            case 19:
                stb stbVar = (stb) this.c;
                int currentItem = stbVar.l0.getCurrentItem();
                Paint paint12 = (Paint) this.b;
                int i4 = brb.sf;
                if (stbVar.d) {
                    themedColor = brb.D0(i4);
                } else {
                    themedColor = stbVar.getThemedColor(i4);
                }
                paint12.setColor(themedColor);
                while (i2 < 2) {
                    if (i2 == currentItem) {
                        i = 255;
                    } else {
                        i = 127;
                    }
                    paint12.setAlpha(i);
                    canvas2.drawCircle(hm.L((i2 * 15) + 3), hm.L(4.0f), hm.L(3.0f), paint12);
                    i2++;
                }
                return;
            case 20:
                Paint paint13 = (Paint) this.b;
                paint13.setColor(brb.w0(null, brb.d6, false));
                int measuredHeight3 = getMeasuredHeight() - hm.L(3.0f);
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight3, paint13);
                ((ActionBarLayout) rac.c0((rac) this.c)).o(canvas2, measuredHeight3);
                return;
            case 21:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                auc aucVar = ((euc) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (aucVar != null) {
                    aucVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(rvc.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 17:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                super.onSizeChanged(i, i2, i3, i4);
                wl0 wl0Var = (wl0) this.b;
                b91 b91Var = wl0Var.d;
                if (wl0Var.g != null && b91Var.getMeasuredHeight() != 0 && b91Var.getMeasuredWidth() != 0) {
                    wl0Var.a();
                    wl0Var.q = b91Var.getMeasuredHeight();
                    wl0Var.r = b91Var.getMeasuredWidth();
                    return;
                }
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 3:
                super.setAlpha(f);
                View view = ((zv1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 8:
                super.setAlpha(f);
                ((mc5) this.c).d.setAlpha(f);
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setScaleX(float f) {
        switch (this.a) {
            case 8:
                super.setScaleX(f);
                ((mc5) this.c).d.setScaleX(f);
                return;
            default:
                super.setScaleX(f);
                return;
        }
    }

    @Override
    public final void setScaleY(float f) {
        switch (this.a) {
            case 8:
                super.setScaleY(f);
                ((mc5) this.c).d.setScaleY(f);
                return;
            default:
                super.setScaleY(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 8:
                super.setTranslationY(f);
                ((mc5) this.c).d.setTranslationY(f);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 3:
                super.setVisibility(i);
                View view = ((zv1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 9:
                if (((hg0) this.b) == drawable || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 17:
                if (drawable == ((xh8) this.c) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void X(float f, int i) {
    }

    public b91(Context context, qm5 qm5Var) {
        super(context);
        this.a = (byte) 11;
        this.c = new fn0(0, this, r53.h, 380L, true);
        this.b = qm5Var;
    }

    public b91(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public b91(dp2 dp2Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = dp2Var;
        this.b = new Paint(1);
    }

    public b91(mc5 mc5Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = mc5Var;
        this.b = new Paint(1);
    }

    public b91(Context context, Paint paint, Drawable drawable) {
        super(context);
        this.a = (byte) 12;
        this.b = paint;
        this.c = drawable;
    }

    public b91(Context context) {
        super(context);
        this.a = (byte) 14;
        this.b = new Paint(2);
    }

    public b91(euc eucVar, Context context) {
        super(context);
        this.a = (byte) 21;
        this.c = eucVar;
    }

    public b91(rac racVar, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = racVar;
        this.b = new Paint();
    }

    public b91(stb stbVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = stbVar;
        this.b = new Paint(1);
    }

    public b91(x88 x88Var, Context context) {
        super(context);
        this.a = (byte) 16;
        this.b = new uc6();
        this.c = new mn(250L, r53.f);
    }

    public b91(zv1 zv1Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = zv1Var;
        this.b = new RectF();
    }

    public b91(zv1 zv1Var, Context context, View view, wqb wqbVar) {
        super(context);
        this.a = (byte) 3;
        this.c = zv1Var;
        wl0 wl0Var = new wl0(view, this, wqbVar);
        this.b = wl0Var;
        wl0Var.p = false;
        wl0Var.n = true;
    }
}
