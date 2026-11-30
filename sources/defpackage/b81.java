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
public final class b81 extends View implements b94 {
    public final byte a;
    public Object b;
    public Object c;

    public b81(Activity activity) {
        super(activity);
        this.a = (byte) 16;
        Paint paint = new Paint(1);
        this.b = paint;
        oh8 oh8Var = new oh8(10);
        this.c = oh8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        oh8Var.setCallback(this);
        oh8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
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
                float l7 = cv1Var.l7(this);
                av1 av1Var = cv1Var.Ca;
                if (av1Var != null) {
                    av1Var.b(x, l7, measuredWidth, backgroundSizeY);
                } else {
                    pqb.q(x, l7, measuredWidth, backgroundSizeY);
                }
                canvas.drawRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), cv1Var.getThemedPaint("paintChatActionBackground"));
                av1 av1Var2 = cv1Var.Ca;
                if (av1Var2 == null ? pqb.b1() : av1Var2.g()) {
                    canvas.drawRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), cv1Var.getThemedPaint("paintChatActionBackgroundDarken"));
                }
                super.dispatchDraw(canvas);
                return;
            case 9:
                d85 d85Var = (d85) this.c;
                l43 l43Var = d85Var.d0;
                float measuredWidth2 = (1.0f - l43Var.g) * d85Var.e0.getMeasuredWidth();
                canvas.save();
                hf0 hf0Var = (hf0) this.b;
                hf0Var.setBounds(0, 0, gl.M(50.0f) + ((int) ((d85Var.f0.getMeasuredWidth() * l43Var.g) + measuredWidth2)), getMeasuredHeight());
                hf0Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 11:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((vl5) this.b)).o(canvas, 0);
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
                    canvas2.drawText(((String[]) this.b)[i2], (width / 2.0f) + (i2 * width) + paddingLeft, ((getMeasuredHeight() - gl.M(2.0f)) / 2.0f) + gl.M(5.0f), ((l81) this.c).f);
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
                kqb kqbVar = wk0Var.y;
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
                                        int M = gl.M(200.0f) + gl.m;
                                        wk0Var.s = M;
                                        if (i3 == 0) {
                                            measuredHeight = M;
                                        }
                                        try {
                                            wk0Var.e[i3] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                            wk0Var.j[i3] = new Canvas(wk0Var.e[i3]);
                                        } catch (Exception e) {
                                            yc4.g(e, true);
                                            gl.d3(new oz(wk0Var, (byte) 9));
                                            return;
                                        }
                                    }
                                    if (i3 == 1) {
                                        wk0Var.e[i3].eraseColor(pqb.v0(pqb.d6, kqbVar));
                                    }
                                    wk0Var.j[i3].save();
                                    wk0Var.j[i3].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                    Drawable background = view.getBackground();
                                    if (background == null) {
                                        if (kqbVar instanceof av1) {
                                            background = ((av1) kqbVar).l();
                                        } else {
                                            background = pqb.s0();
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
                                    ep3 ep3Var = wk0Var.a;
                                    if (ep3Var == null) {
                                        ep3Var = new ep3("blur_thread_" + wk0Var, true);
                                        wk0Var.a = ep3Var;
                                    }
                                    ep3Var.postRunnable(wk0Var.v);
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
                m92 m92Var = (m92) this.c;
                mb0 mb0Var2 = m92Var.e;
                if (mb0Var2 != null && mb0Var2.getImageReceiver().E()) {
                    paint4.setAlpha((int) (m92Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    return;
                }
                return;
            case 5:
                Paint paint5 = (Paint) this.b;
                go2 go2Var = (go2) this.c;
                de0 de0Var = go2Var.x;
                if (de0Var != null && de0Var.getImageReceiver().E()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (go2Var.x.getImageReceiver().i1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), gl.M(20.0f), gl.M(20.0f), paint5);
                    return;
                }
                return;
            case 6:
                Paint paint6 = (Paint) this.b;
                lu2 lu2Var = (lu2) this.c;
                de0 de0Var2 = lu2Var.e;
                if (de0Var2 != null && de0Var2.getImageReceiver().E()) {
                    paint6.setAlpha((int) (lu2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    return;
                }
                return;
            case 7:
                canvas2.drawColor(855638016);
                ef4 ef4Var = (ef4) this.c;
                FrameLayout frameLayout = ef4Var.a;
                float[] fArr = ef4Var.E;
                ye4.a(frameLayout, (FrameLayout) this.b, fArr);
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
                pb5 pb5Var = (pb5) this.c;
                boolean z4 = pb5Var.F;
                float f5 = pb5Var.G;
                if (z4) {
                    if (f5 != 1.0f) {
                        float f6 = f5 + 0.064f;
                        pb5Var.G = f6;
                        if (f6 > 1.0f) {
                            pb5Var.G = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f5 != 0.0f) {
                    float f7 = f5 - 0.064f;
                    pb5Var.G = f7;
                    if (f7 < 0.0f) {
                        pb5Var.G = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(en2.f(pb5Var.G, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - gl.M(25.0f), (gl.M(5.0f) * pb5Var.G) + gl.M(35.0f), paint7);
                return;
            case 10:
                Paint paint8 = (Paint) this.b;
                vd5 vd5Var = (vd5) this.c;
                if (vd5Var.d != null && vd5Var.n.getVisibility() == 0 && vd5Var.d.getImageReceiver().E()) {
                    paint8.setAlpha((int) (vd5Var.n.getAlpha() * vd5Var.d.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    return;
                }
                return;
            case 12:
                canvas2.drawColor(855638016);
                l66 l66Var = (l66) this.c;
                FrameLayout frameLayout2 = l66Var.n;
                float[] fArr2 = l66Var.J;
                l66.a(frameLayout2, (FrameLayout) this.b, fArr2);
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
                hh6 hh6Var = (hh6) this.c;
                gi1 gi1Var = hh6Var.r;
                mb0 mb0Var3 = hh6Var.e;
                if (mb0Var3 != null && gi1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (gi1Var.getAlpha() * mb0Var3.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    return;
                }
                return;
            case 15:
                zb6 zb6Var = (zb6) this.b;
                super.onDraw(canvas);
                lm lmVar = (lm) this.c;
                lmVar.a = this;
                lmVar.e(false, 0.0f);
                float f8 = lmVar.c;
                if (f8 != 0.0f) {
                    if (f8 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (lmVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = gl.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    zb6Var.e(rectF);
                    zb6Var.j(24.0f);
                    zb6Var.g(en2.o(-1, 20), en2.o(-1, 50), en2.o(-1, 50), en2.o(-1, 70));
                    zb6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    return;
                }
                return;
            case 16:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(gl.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, gl.M(10.0f), paint10);
                oh8 oh8Var = (oh8) this.c;
                oh8Var.setBounds(0, 0, gl.M(10.0f), gl.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - gl.M(10.0f)) / 2.0f, (getHeight() - gl.M(10.0f)) / 2.0f);
                oh8Var.draw(canvas2);
                canvas2.restore();
                return;
            case 17:
                if (!((y3a) this.c).R0) {
                    dispatchDraw(canvas);
                    return;
                } else {
                    canvas2.drawColor(pqb.v0(pqb.G8, (kqb) this.b));
                    return;
                }
            case 18:
                ftb ftbVar = (ftb) this.c;
                int currentItem = ftbVar.l0.getCurrentItem();
                Paint paint11 = (Paint) this.b;
                int i4 = pqb.sf;
                if (ftbVar.d) {
                    themedColor = pqb.D0(i4);
                } else {
                    themedColor = ftbVar.getThemedColor(i4);
                }
                paint11.setColor(themedColor);
                while (i2 < 2) {
                    if (i2 == currentItem) {
                        i = 255;
                    } else {
                        i = 127;
                    }
                    paint11.setAlpha(i);
                    canvas2.drawCircle(gl.M((i2 * 15) + 3), gl.M(4.0f), gl.M(3.0f), paint11);
                    i2++;
                }
                return;
            case 19:
                Paint paint12 = (Paint) this.b;
                paint12.setColor(pqb.w0(null, pqb.d6, false));
                int measuredHeight2 = getMeasuredHeight() - gl.M(3.0f);
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight2, paint12);
                ((ActionBarLayout) gac.a0((gac) this.c)).o(canvas2, measuredHeight2);
                return;
            case 20:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                qtc qtcVar = ((utc) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (qtcVar != null) {
                    qtcVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(ivc.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), 1073741824));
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
                ((pb5) this.c).d.setAlpha(f);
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
                ((pb5) this.c).d.setScaleX(f);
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
                ((pb5) this.c).d.setScaleY(f);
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
                ((pb5) this.c).d.setTranslationY(f);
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
    public final void t(int i, float f, float f2, c94 c94Var) {
        int i2;
        if (f > 0.0f) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        setVisibility(i2);
        setAlpha(f);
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
                if (drawable == ((oh8) this.c) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void v0(float f, int i) {
    }

    public b81(Context context, vl5 vl5Var) {
        super(context);
        this.a = (byte) 11;
        this.c = new fm0(0, this, t43.h, 380L, true);
        this.b = vl5Var;
    }

    public b81(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public b81(go2 go2Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = go2Var;
        this.b = new Paint(1);
    }

    public b81(pb5 pb5Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = pb5Var;
        this.b = new Paint(1);
    }

    public b81(Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = new Paint(2);
    }

    public b81(utc utcVar, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = utcVar;
    }

    public b81(gac gacVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = gacVar;
        this.b = new Paint();
    }

    public b81(ftb ftbVar, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = ftbVar;
        this.b = new Paint(1);
    }

    public b81(m88 m88Var, Context context) {
        super(context);
        this.a = (byte) 15;
        this.b = new zb6();
        this.c = new lm(250L, t43.f);
    }

    public b81(cv1 cv1Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = cv1Var;
        this.b = new RectF();
    }

    public b81(cv1 cv1Var, Context context, View view, kqb kqbVar) {
        super(context);
        this.a = (byte) 3;
        this.c = cv1Var;
        wk0 wk0Var = new wk0(view, this, kqbVar);
        this.b = wk0Var;
        wk0Var.p = false;
        wk0Var.n = true;
    }
}
