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
public final class b81 extends View implements d94 {
    public final byte a;
    public Object b;
    public Object c;

    public b81(Activity activity) {
        super(activity);
        this.a = (byte) 16;
        Paint paint = new Paint(1);
        this.b = paint;
        wi8 wi8Var = new wi8(10);
        this.c = wi8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        wi8Var.setCallback(this);
        wi8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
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
        wk0 wk0Var = (wk0) this.b;
        if (wk0Var.t) {
            if ((wk0Var.m == 1.0f || !wk0Var.p) && wk0Var.n && wk0Var.d.getAlpha() == 1.0f && getVisibility() == 0) {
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
                cv1 cv1Var = (cv1) this.c;
                int backgroundSizeY = cv1Var.m1.getBackgroundSizeY();
                float x = getX();
                float k7 = cv1Var.k7(this);
                av1 av1Var = cv1Var.Da;
                if (av1Var != null) {
                    av1Var.b(x, k7, measuredWidth, backgroundSizeY);
                } else {
                    xrb.q(x, k7, measuredWidth, backgroundSizeY);
                }
                canvas.drawRoundRect(rectF, hl.M(18.0f), hl.M(18.0f), cv1Var.getThemedPaint("paintChatActionBackground"));
                av1 av1Var2 = cv1Var.Da;
                if (av1Var2 == null ? xrb.b1() : av1Var2.g()) {
                    canvas.drawRoundRect(rectF, hl.M(18.0f), hl.M(18.0f), cv1Var.getThemedPaint("paintChatActionBackgroundDarken"));
                }
                super.dispatchDraw(canvas);
                return;
            case 9:
                h95 h95Var = (h95) this.c;
                n43 n43Var = h95Var.d0;
                float measuredWidth2 = (1.0f - n43Var.g) * h95Var.e0.getMeasuredWidth();
                canvas.save();
                hf0 hf0Var = (hf0) this.b;
                hf0Var.setBounds(0, 0, hl.M(50.0f) + ((int) ((h95Var.f0.getMeasuredWidth() * n43Var.g) + measuredWidth2)), getMeasuredHeight());
                hf0Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 11:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((zm5) this.b)).o(canvas, 0);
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
                ((hf0) this.b).setState(getDrawableState());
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
                ((hf0) this.b).jumpToCurrentState();
                return;
            default:
                super.jumpDrawablesToCurrentState();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        b81 b81Var;
        Bitmap[] bitmapArr;
        boolean z;
        View view;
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
                    canvas2.drawText(((String[]) this.b)[i2], (width / 2.0f) + (i2 * width) + paddingLeft, ((getMeasuredHeight() - hl.M(2.0f)) / 2.0f) + hl.M(5.0f), ((l81) this.c).f);
                    i2++;
                }
                return;
            case 1:
                Paint paint = (Paint) this.b;
                ii1 ii1Var = (ii1) this.c;
                mb0 mb0Var = ii1Var.f;
                if (mb0Var != null && mb0Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (ii1Var.s.getAlpha() * ii1Var.f.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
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
                wk0 wk0Var = (wk0) this.b;
                Paint paint2 = wk0Var.x;
                trb trbVar = wk0Var.y;
                Paint paint3 = wk0Var.w;
                boolean z2 = wk0Var.b;
                View view2 = wk0Var.c;
                b81 b81Var2 = wk0Var.d;
                if (b81Var2 != null) {
                    if (b81Var2.getMeasuredHeight() != 0 || b81Var2.getMeasuredWidth() != 0) {
                        if (z2 && !wk0Var.t && !wk0Var.p) {
                            wk0Var.a();
                            wk0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = wk0Var.g;
                        if ((bitmapArr2 != null || wk0Var.o) && wk0Var.p) {
                            boolean z3 = wk0Var.n;
                            float f2 = wk0Var.m;
                            if (z3) {
                                if (f2 != 1.0f) {
                                    float f3 = f2 + 0.09f;
                                    wk0Var.m = f3;
                                    if (f3 > 1.0f) {
                                        wk0Var.m = 1.0f;
                                    }
                                    b81Var2.invalidate();
                                }
                            } else if (f2 != 0.0f) {
                                float f4 = f2 - 0.09f;
                                wk0Var.m = f4;
                                if (f4 < 0.0f) {
                                    wk0Var.m = 0.0f;
                                }
                                b81Var2.invalidate();
                            }
                        }
                        if (wk0Var.p) {
                            f = wk0Var.m;
                        } else {
                            f = 1.0f;
                        }
                        if (bitmapArr2 == null && wk0Var.o) {
                            paint2.setAlpha((int) (f * 50.0f));
                            canvas2.drawPaint(paint2);
                            return;
                        }
                        if (f == 1.0f) {
                            canvas2.save();
                            z = z2;
                            view = view2;
                            b81Var = b81Var2;
                            bitmapArr = bitmapArr2;
                        } else {
                            b81Var = b81Var2;
                            bitmapArr = bitmapArr2;
                            z = z2;
                            view = view2;
                            canvas.saveLayerAlpha(0.0f, 0.0f, b81Var2.getMeasuredWidth(), b81Var2.getMeasuredHeight(), (int) (f * 255.0f), 31);
                            canvas2 = canvas;
                        }
                        if (bitmapArr != null) {
                            paint3.setAlpha((int) (f * 255.0f));
                            if (z) {
                                canvas2.translate(0.0f, wk0Var.u);
                            }
                            canvas2.save();
                            canvas2.scale(b81Var.getMeasuredWidth() / bitmapArr[1].getWidth(), b81Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                            canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                            canvas2.restore();
                            canvas2.save();
                            if (!z) {
                                canvas2.translate(0.0f, wk0Var.u);
                            }
                            canvas2.scale(b81Var.getMeasuredWidth() / bitmapArr[0].getWidth(), wk0Var.s / bitmapArr[0].getHeight());
                            canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                            canvas2.restore();
                            wk0Var.t = true;
                            canvas2.drawColor(436207616);
                        }
                        canvas2.restore();
                        if (wk0Var.n && !wk0Var.k) {
                            if (wk0Var.g == null || wk0Var.l) {
                                wk0Var.k = true;
                                wk0Var.l = false;
                                if (wk0Var.e == null) {
                                    wk0Var.e = new Bitmap[2];
                                    wk0Var.j = new Canvas[2];
                                }
                                int i3 = 0;
                                while (i3 < 2) {
                                    if (wk0Var.e[i3] != null && b81Var.getMeasuredWidth() == wk0Var.r && b81Var.getMeasuredHeight() == wk0Var.q) {
                                        wk0Var.e[i3].eraseColor(0);
                                    } else {
                                        int measuredHeight = b81Var.getMeasuredHeight();
                                        int measuredWidth = b81Var.getMeasuredWidth();
                                        int M = hl.M(200.0f) + hl.m;
                                        wk0Var.s = M;
                                        if (i3 == 0) {
                                            measuredHeight = M;
                                        }
                                        try {
                                            wk0Var.e[i3] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                            wk0Var.j[i3] = new Canvas(wk0Var.e[i3]);
                                        } catch (Exception e) {
                                            ed4.g(e, true);
                                            hl.d3(new oz(wk0Var, (byte) 9));
                                            return;
                                        }
                                    }
                                    if (i3 == 1) {
                                        wk0Var.e[i3].eraseColor(xrb.v0(xrb.d6, trbVar));
                                    }
                                    wk0Var.j[i3].save();
                                    wk0Var.j[i3].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                    Drawable background = view.getBackground();
                                    if (background == null) {
                                        if (trbVar instanceof av1) {
                                            background = ((av1) trbVar).l();
                                        } else {
                                            background = xrb.s0();
                                        }
                                    }
                                    View view3 = view;
                                    view3.setTag(67108867, Integer.valueOf(i3));
                                    if (i3 == 0) {
                                        wk0Var.j[i3].translate(0.0f, -wk0Var.u);
                                        view3.draw(wk0Var.j[i3]);
                                    }
                                    if (background != null && i3 == 1) {
                                        Rect bounds = background.getBounds();
                                        background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                        background.draw(wk0Var.j[i3]);
                                        background.setBounds(bounds);
                                        view3.draw(wk0Var.j[i3]);
                                    }
                                    view3.setTag(67108867, null);
                                    wk0Var.j[i3].restore();
                                    i3++;
                                    view = view3;
                                }
                                wk0Var.q = b81Var.getMeasuredHeight();
                                wk0Var.r = b81Var.getMeasuredWidth();
                                wk0Var.v.b = b81Var.getMeasuredWidth();
                                wk0Var.v.c = b81Var.getMeasuredHeight();
                                vk0 vk0Var = wk0Var.v;
                                if (vk0Var.b != 0 && vk0Var.c != 0) {
                                    hp3 hp3Var = wk0Var.a;
                                    if (hp3Var == null) {
                                        hp3Var = new hp3("blur_thread_" + wk0Var, true);
                                        wk0Var.a = hp3Var;
                                    }
                                    hp3Var.postRunnable(wk0Var.v);
                                    return;
                                }
                                wk0Var.k = false;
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
                Paint paint4 = (Paint) this.b;
                n92 n92Var = (n92) this.c;
                mb0 mb0Var2 = n92Var.e;
                if (mb0Var2 != null && mb0Var2.getImageReceiver().E()) {
                    paint4.setAlpha((int) (n92Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    return;
                }
                return;
            case 5:
                Paint paint5 = (Paint) this.b;
                ho2 ho2Var = (ho2) this.c;
                de0 de0Var = ho2Var.x;
                if (de0Var != null && de0Var.getImageReceiver().E()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (ho2Var.x.getImageReceiver().i1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), hl.M(20.0f), hl.M(20.0f), paint5);
                    return;
                }
                return;
            case 6:
                Paint paint6 = (Paint) this.b;
                mu2 mu2Var = (mu2) this.c;
                de0 de0Var2 = mu2Var.e;
                if (de0Var2 != null && de0Var2.getImageReceiver().E()) {
                    paint6.setAlpha((int) (mu2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    return;
                }
                return;
            case 7:
                canvas2.drawColor(855638016);
                kf4 kf4Var = (kf4) this.c;
                FrameLayout frameLayout = kf4Var.a;
                float[] fArr = kf4Var.E;
                ef4.a(frameLayout, (FrameLayout) this.b, fArr);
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
                Paint paint7 = (Paint) this.b;
                tc5 tc5Var = (tc5) this.c;
                boolean z4 = tc5Var.F;
                float f5 = tc5Var.G;
                if (z4) {
                    if (f5 != 1.0f) {
                        float f6 = f5 + 0.064f;
                        tc5Var.G = f6;
                        if (f6 > 1.0f) {
                            tc5Var.G = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f5 != 0.0f) {
                    float f7 = f5 - 0.064f;
                    tc5Var.G = f7;
                    if (f7 < 0.0f) {
                        tc5Var.G = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(fn2.f(tc5Var.G, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - hl.M(25.0f), (hl.M(5.0f) * tc5Var.G) + hl.M(35.0f), paint7);
                return;
            case 10:
                Paint paint8 = (Paint) this.b;
                ze5 ze5Var = (ze5) this.c;
                if (ze5Var.d != null && ze5Var.n.getVisibility() == 0 && ze5Var.d.getImageReceiver().E()) {
                    paint8.setAlpha((int) (ze5Var.n.getAlpha() * ze5Var.d.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    return;
                }
                return;
            case 12:
                canvas2.drawColor(855638016);
                p76 p76Var = (p76) this.c;
                FrameLayout frameLayout2 = p76Var.n;
                float[] fArr2 = p76Var.J;
                p76.a(frameLayout2, (FrameLayout) this.b, fArr2);
                canvas2.save();
                float y2 = frameLayout2.getY() + ((View) frameLayout2.getParent()).getY();
                if (y2 < 1.0f) {
                    canvas2.clipRect(0.0f, (fArr2[1] - y2) + 1.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                canvas2.translate(fArr2[0], fArr2[1]);
                frameLayout2.draw(canvas2);
                canvas2.restore();
                return;
            case 13:
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null && !bitmap.isRecycled()) {
                    float width2 = getWidth();
                    float height = getHeight();
                    float max = Math.max(width2 / ((Bitmap) this.c).getWidth(), height / ((Bitmap) this.c).getHeight());
                    canvas2.save();
                    canvas2.translate(b00.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), b00.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    return;
                }
                return;
            case 14:
                Paint paint9 = (Paint) this.b;
                mi6 mi6Var = (mi6) this.c;
                gi1 gi1Var = mi6Var.r;
                mb0 mb0Var3 = mi6Var.e;
                if (mb0Var3 != null && gi1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (gi1Var.getAlpha() * mb0Var3.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    return;
                }
                return;
            case 15:
                dd6 dd6Var = (dd6) this.b;
                super.onDraw(canvas);
                mm mmVar = (mm) this.c;
                mmVar.a = this;
                mmVar.e(false, 0.0f);
                float f8 = mmVar.c;
                if (f8 != 0.0f) {
                    if (f8 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (mmVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = hl.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    dd6Var.e(rectF);
                    dd6Var.j(24.0f);
                    dd6Var.g(fn2.o(-1, 20), fn2.o(-1, 50), fn2.o(-1, 50), fn2.o(-1, 70));
                    dd6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    return;
                }
                return;
            case 16:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(hl.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, hl.M(10.0f), paint10);
                wi8 wi8Var = (wi8) this.c;
                wi8Var.setBounds(0, 0, hl.M(10.0f), hl.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - hl.M(10.0f)) / 2.0f, (getHeight() - hl.M(10.0f)) / 2.0f);
                wi8Var.draw(canvas2);
                canvas2.restore();
                return;
            case 17:
                if (!((f5a) this.c).R0) {
                    dispatchDraw(canvas);
                    return;
                } else {
                    canvas2.drawColor(xrb.v0(xrb.G8, (trb) this.b));
                    return;
                }
            case 18:
                nub nubVar = (nub) this.c;
                int currentItem = nubVar.l0.getCurrentItem();
                Paint paint11 = (Paint) this.b;
                int i4 = xrb.sf;
                if (nubVar.d) {
                    themedColor = xrb.D0(i4);
                } else {
                    themedColor = nubVar.getThemedColor(i4);
                }
                paint11.setColor(themedColor);
                while (i2 < 2) {
                    if (i2 == currentItem) {
                        i = 255;
                    } else {
                        i = 127;
                    }
                    paint11.setAlpha(i);
                    canvas2.drawCircle(hl.M((i2 * 15) + 3), hl.M(4.0f), hl.M(3.0f), paint11);
                    i2++;
                }
                return;
            case 19:
                Paint paint12 = (Paint) this.b;
                paint12.setColor(xrb.w0(null, xrb.d6, false));
                int measuredHeight2 = getMeasuredHeight() - hl.M(3.0f);
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight2, paint12);
                ((ActionBarLayout) nbc.b0((nbc) this.c)).o(canvas2, measuredHeight2);
                return;
            case 20:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                bvc bvcVar = ((fvc) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (bvcVar != null) {
                    bvcVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(swc.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(56.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(56.0f), 1073741824));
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
                wk0 wk0Var = (wk0) this.b;
                b81 b81Var = wk0Var.d;
                if (wk0Var.g != null && b81Var.getMeasuredHeight() != 0 && b81Var.getMeasuredWidth() != 0) {
                    wk0Var.a();
                    wk0Var.q = b81Var.getMeasuredHeight();
                    wk0Var.r = b81Var.getMeasuredWidth();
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
                View view = ((cv1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 8:
                super.setAlpha(f);
                ((tc5) this.c).d.setAlpha(f);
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
                ((tc5) this.c).d.setScaleX(f);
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
                ((tc5) this.c).d.setScaleY(f);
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
                ((tc5) this.c).d.setTranslationY(f);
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
                View view = ((cv1) this.c).fragmentView;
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
                if (((hf0) this.b) == drawable || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 16:
                if (drawable == ((wi8) this.c) || super.verifyDrawable(drawable)) {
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

    public b81(Context context, zm5 zm5Var) {
        super(context);
        this.a = (byte) 11;
        this.c = new fm0(0, this, v43.h, 380L, true);
        this.b = zm5Var;
    }

    public b81(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public b81(ho2 ho2Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = ho2Var;
        this.b = new Paint(1);
    }

    public b81(tc5 tc5Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = tc5Var;
        this.b = new Paint(1);
    }

    public b81(Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = new Paint(2);
    }

    public b81(fvc fvcVar, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = fvcVar;
    }

    public b81(nbc nbcVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = nbcVar;
        this.b = new Paint();
    }

    public b81(nub nubVar, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = nubVar;
        this.b = new Paint(1);
    }

    public b81(t98 t98Var, Context context) {
        super(context);
        this.a = (byte) 15;
        this.b = new dd6();
        this.c = new mm(250L, v43.f);
    }

    public b81(cv1 cv1Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = cv1Var;
        this.b = new RectF();
    }

    public b81(cv1 cv1Var, Context context, View view, trb trbVar) {
        super(context);
        this.a = (byte) 3;
        this.c = cv1Var;
        wk0 wk0Var = new wk0(view, this, trbVar);
        this.b = wk0Var;
        wk0Var.p = false;
        wk0Var.n = true;
    }
}
