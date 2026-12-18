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
public final class ea1 extends View implements df4 {
    public final byte a;
    public Object b;
    public Object c;

    public ea1(Context context, int i) {
        super(context);
        this.a = (byte) 17;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(j6c.p1(0.13f, i));
        paint2.setColor(i);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(cm.M(1.33f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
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
        wm0 wm0Var = (wm0) this.b;
        if (wm0Var.t) {
            if ((wm0Var.m == 1.0f || !wm0Var.p) && wm0Var.n && wm0Var.d.getAlpha() == 1.0f && getVisibility() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                mi5 mi5Var = (mi5) this.c;
                a83 a83Var = mi5Var.g0;
                float measuredWidth = (1.0f - a83Var.g) * mi5Var.h0.getMeasuredWidth();
                canvas.save();
                w2a w2aVar = (w2a) this.b;
                w2aVar.setBounds(0, 0, cm.M(50.0f) + ((int) ((mi5Var.i0.getMeasuredWidth() * a83Var.g) + measuredWidth)), getMeasuredHeight());
                w2aVar.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 9:
            default:
                super.dispatchDraw(canvas);
                return;
            case 10:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((aw5) this.b)).n(canvas, 255, 0);
                return;
        }
    }

    @Override
    public final void drawableStateChanged() {
        switch (this.a) {
            case 8:
                super.drawableStateChanged();
                ((w2a) this.b).setState(getDrawableState());
                return;
            default:
                super.drawableStateChanged();
                return;
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        switch (this.a) {
            case 8:
                super.jumpDrawablesToCurrentState();
                ((w2a) this.b).jumpToCurrentState();
                return;
            default:
                super.jumpDrawablesToCurrentState();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        View view;
        Bitmap[] bitmapArr;
        ea1 ea1Var;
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
                    canvas2.drawText(((String[]) this.b)[i2], (width / 2.0f) + (i2 * width) + paddingLeft, ((getMeasuredHeight() - cm.M(2.0f)) / 2.0f) + cm.M(5.0f), ((pa1) this.c).f);
                    i2++;
                }
                return;
            case 1:
                Paint paint = (Paint) this.b;
                mk1 mk1Var = (mk1) this.c;
                gd0 gd0Var = mk1Var.e;
                if (gd0Var != null && gd0Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (mk1Var.r.getAlpha() * mk1Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                    return;
                }
                return;
            case 2:
                wm0 wm0Var = (wm0) this.b;
                Paint paint2 = wm0Var.x;
                f6c f6cVar = wm0Var.y;
                Paint paint3 = wm0Var.w;
                boolean z = wm0Var.b;
                View view2 = wm0Var.c;
                ea1 ea1Var2 = wm0Var.d;
                if (ea1Var2 != null) {
                    if (ea1Var2.getMeasuredHeight() != 0 || ea1Var2.getMeasuredWidth() != 0) {
                        if (z && !wm0Var.t && !wm0Var.p) {
                            wm0Var.a();
                            wm0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = wm0Var.g;
                        if ((bitmapArr2 != null || wm0Var.o) && wm0Var.p) {
                            boolean z2 = wm0Var.n;
                            f = 255.0f;
                            float f3 = wm0Var.m;
                            if (z2) {
                                if (f3 != 1.0f) {
                                    float f4 = f3 + 0.09f;
                                    wm0Var.m = f4;
                                    if (f4 > 1.0f) {
                                        wm0Var.m = 1.0f;
                                    }
                                    ea1Var2.invalidate();
                                }
                            } else if (f3 != 0.0f) {
                                float f5 = f3 - 0.09f;
                                wm0Var.m = f5;
                                if (f5 < 0.0f) {
                                    wm0Var.m = 0.0f;
                                }
                                ea1Var2.invalidate();
                            }
                        } else {
                            f = 255.0f;
                        }
                        if (wm0Var.p) {
                            f2 = wm0Var.m;
                        } else {
                            f2 = 1.0f;
                        }
                        if (bitmapArr2 == null && wm0Var.o) {
                            paint2.setAlpha((int) (f2 * 50.0f));
                            canvas2.drawPaint(paint2);
                            return;
                        }
                        if (f2 == 1.0f) {
                            canvas2.save();
                            view = view2;
                            ea1Var = ea1Var2;
                            bitmapArr = bitmapArr2;
                        } else {
                            view = view2;
                            bitmapArr = bitmapArr2;
                            ea1Var = ea1Var2;
                            canvas.saveLayerAlpha(0.0f, 0.0f, ea1Var2.getMeasuredWidth(), ea1Var2.getMeasuredHeight(), (int) (f2 * f), 31);
                            canvas2 = canvas;
                        }
                        if (bitmapArr != null) {
                            paint3.setAlpha((int) (f2 * f));
                            if (z) {
                                canvas2.translate(0.0f, wm0Var.u);
                            }
                            canvas2.save();
                            canvas2.scale(ea1Var.getMeasuredWidth() / bitmapArr[1].getWidth(), ea1Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                            canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                            canvas2.restore();
                            canvas2.save();
                            if (!z) {
                                canvas2.translate(0.0f, wm0Var.u);
                            }
                            canvas2.scale(ea1Var.getMeasuredWidth() / bitmapArr[0].getWidth(), wm0Var.s / bitmapArr[0].getHeight());
                            canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                            canvas2.restore();
                            wm0Var.t = true;
                            canvas2.drawColor(436207616);
                        }
                        canvas2.restore();
                        if (wm0Var.n && !wm0Var.k) {
                            if (wm0Var.g == null || wm0Var.l) {
                                wm0Var.k = true;
                                wm0Var.l = false;
                                if (wm0Var.e == null) {
                                    wm0Var.e = new Bitmap[2];
                                    wm0Var.j = new Canvas[2];
                                }
                                int i3 = 0;
                                while (i3 < 2) {
                                    if (wm0Var.e[i3] != null && ea1Var.getMeasuredWidth() == wm0Var.r && ea1Var.getMeasuredHeight() == wm0Var.q) {
                                        wm0Var.e[i3].eraseColor(0);
                                    } else {
                                        int measuredHeight = ea1Var.getMeasuredHeight();
                                        int measuredWidth = ea1Var.getMeasuredWidth();
                                        int M = cm.M(200.0f) + cm.m;
                                        wm0Var.s = M;
                                        if (i3 == 0) {
                                            measuredHeight = M;
                                        }
                                        try {
                                            wm0Var.e[i3] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                            wm0Var.j[i3] = new Canvas(wm0Var.e[i3]);
                                        } catch (Exception e) {
                                            pj4.g(e, true);
                                            cm.f3(new a00(wm0Var, (byte) 11));
                                            return;
                                        }
                                    }
                                    if (i3 == 1) {
                                        wm0Var.e[i3].eraseColor(j6c.u0(j6c.X5, f6cVar));
                                    }
                                    wm0Var.j[i3].save();
                                    wm0Var.j[i3].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                    Drawable background = view.getBackground();
                                    if (background == null) {
                                        if (f6cVar instanceof xw1) {
                                            background = ((xw1) f6cVar).m();
                                        } else {
                                            background = j6c.q0();
                                        }
                                    }
                                    View view3 = view;
                                    view3.setTag(67108867, Integer.valueOf(i3));
                                    if (i3 == 0) {
                                        wm0Var.j[i3].translate(0.0f, -wm0Var.u);
                                        view3.draw(wm0Var.j[i3]);
                                    }
                                    if (background != null && i3 == 1) {
                                        Rect bounds = background.getBounds();
                                        background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                        background.draw(wm0Var.j[i3]);
                                        background.setBounds(bounds);
                                        view3.draw(wm0Var.j[i3]);
                                    }
                                    view3.setTag(67108867, null);
                                    wm0Var.j[i3].restore();
                                    i3++;
                                    view = view3;
                                }
                                wm0Var.q = ea1Var.getMeasuredHeight();
                                wm0Var.r = ea1Var.getMeasuredWidth();
                                wm0Var.v.b = ea1Var.getMeasuredWidth();
                                wm0Var.v.c = ea1Var.getMeasuredHeight();
                                vm0 vm0Var = wm0Var.v;
                                if (vm0Var.b != 0 && vm0Var.c != 0) {
                                    ju3 ju3Var = wm0Var.a;
                                    if (ju3Var == null) {
                                        ju3Var = new ju3("blur_thread_" + wm0Var, true);
                                        wm0Var.a = ju3Var;
                                    }
                                    ju3Var.postRunnable(wm0Var.v);
                                    return;
                                }
                                wm0Var.k = false;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                Paint paint4 = (Paint) this.b;
                ic2 ic2Var = (ic2) this.c;
                gd0 gd0Var2 = ic2Var.e;
                if (gd0Var2 != null && gd0Var2.getImageReceiver().D()) {
                    paint4.setAlpha((int) (ic2Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    return;
                }
                return;
            case 4:
                Paint paint5 = (Paint) this.b;
                nr2 nr2Var = (nr2) this.c;
                xf0 xf0Var = nr2Var.x;
                if (xf0Var != null && xf0Var.getImageReceiver().D()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (nr2Var.x.getImageReceiver().l1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), cm.M(20.0f), cm.M(20.0f), paint5);
                    return;
                }
                return;
            case 5:
                Paint paint6 = (Paint) this.b;
                yx2 yx2Var = (yx2) this.c;
                xf0 xf0Var2 = yx2Var.e;
                if (xf0Var2 != null && xf0Var2.getImageReceiver().D()) {
                    paint6.setAlpha((int) (yx2Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    return;
                }
                return;
            case 6:
                canvas2.drawColor(855638016);
                xl4 xl4Var = (xl4) this.c;
                FrameLayout frameLayout = xl4Var.a;
                float[] fArr = xl4Var.H;
                rl4.a(frameLayout, (FrameLayout) this.b, fArr);
                canvas2.save();
                float y = frameLayout.getY() + ((View) frameLayout.getParent()).getY();
                if (y < 1.0f) {
                    canvas2.clipRect(0.0f, (fArr[1] - y) + 1.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                canvas2.translate(fArr[0], fArr[1]);
                frameLayout.draw(canvas2);
                canvas2.restore();
                return;
            case 7:
                Paint paint7 = (Paint) this.b;
                yl5 yl5Var = (yl5) this.c;
                boolean z3 = yl5Var.I;
                float f6 = yl5Var.J;
                if (z3) {
                    if (f6 != 1.0f) {
                        float f7 = f6 + 0.064f;
                        yl5Var.J = f7;
                        if (f7 > 1.0f) {
                            yl5Var.J = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f6 != 0.0f) {
                    float f8 = f6 - 0.064f;
                    yl5Var.J = f8;
                    if (f8 < 0.0f) {
                        yl5Var.J = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(lq2.f(yl5Var.J, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - cm.M(25.0f), (cm.M(5.0f) * yl5Var.J) + cm.M(35.0f), paint7);
                return;
            case 8:
            case 10:
            default:
                super.onDraw(canvas);
                return;
            case 9:
                Paint paint8 = (Paint) this.b;
                co5 co5Var = (co5) this.c;
                if (co5Var.d != null && co5Var.n.getVisibility() == 0 && co5Var.d.getImageReceiver().D()) {
                    paint8.setAlpha((int) (co5Var.n.getAlpha() * co5Var.d.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    return;
                }
                return;
            case 11:
                canvas2.drawColor(855638016);
                gh6 gh6Var = (gh6) this.c;
                FrameLayout frameLayout2 = gh6Var.n;
                float[] fArr2 = gh6Var.M;
                gh6.a(frameLayout2, (FrameLayout) this.b, fArr2);
                canvas2.save();
                float y2 = frameLayout2.getY() + ((View) frameLayout2.getParent()).getY();
                if (y2 < 1.0f) {
                    canvas2.clipRect(0.0f, (fArr2[1] - y2) + 1.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                canvas2.translate(fArr2[0], fArr2[1]);
                frameLayout2.draw(canvas2);
                canvas2.restore();
                return;
            case 12:
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null && !bitmap.isRecycled()) {
                    float width2 = getWidth();
                    float height = getHeight();
                    float max = Math.max(width2 / ((Bitmap) this.c).getWidth(), height / ((Bitmap) this.c).getHeight());
                    canvas2.save();
                    canvas2.translate(y40.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), y40.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    return;
                }
                return;
            case 13:
                Paint paint9 = (Paint) this.b;
                fs6 fs6Var = (fs6) this.c;
                jk1 jk1Var = fs6Var.r;
                gd0 gd0Var3 = fs6Var.e;
                if (gd0Var3 != null && jk1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (jk1Var.getAlpha() * gd0Var3.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    return;
                }
                return;
            case 14:
                um6 um6Var = (um6) this.b;
                super.onDraw(canvas);
                hn hnVar = (hn) this.c;
                hnVar.a = this;
                hnVar.e(false, 0.0f);
                float f9 = hnVar.c;
                if (f9 != 0.0f) {
                    if (f9 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (hnVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = cm.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    um6Var.f(rectF);
                    um6Var.k(24.0f);
                    um6Var.h(lq2.o(-1, 20), lq2.o(-1, 50), lq2.o(-1, 50), lq2.o(-1, 70));
                    um6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    return;
                }
                return;
            case 15:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(cm.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, cm.M(10.0f), paint10);
                zu8 zu8Var = (zu8) this.c;
                zu8Var.setBounds(0, 0, cm.M(10.0f), cm.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - cm.M(10.0f)) / 2.0f, (getHeight() - cm.M(10.0f)) / 2.0f);
                zu8Var.draw(canvas2);
                canvas2.restore();
                return;
            case 16:
                if (!((iia) this.c).U0) {
                    dispatchDraw(canvas);
                    return;
                } else {
                    canvas2.drawColor(j6c.u0(j6c.A8, (f6c) this.b));
                    return;
                }
            case 17:
                float width3 = getWidth() / 2.0f;
                float height2 = getHeight() / 2.0f;
                canvas2.drawCircle(width3, height2, cm.M(10.5f), (Paint) this.b);
                float M2 = width3 - cm.M(0.9f);
                float M3 = height2 - cm.M(0.9f);
                float M4 = cm.M(3.1f);
                Paint paint11 = (Paint) this.c;
                canvas2.drawCircle(M2, M3, M4, paint11);
                float f10 = M4 * 0.70710677f;
                canvas2.drawLine(M2 + f10 + cm.M(0.5f), M3 + f10 + cm.M(0.5f), width3 + cm.M(3.6f), height2 + cm.M(3.6f), paint11);
                return;
            case 18:
                f9c f9cVar = (f9c) this.c;
                int currentItem = f9cVar.o0.getCurrentItem();
                Paint paint12 = (Paint) this.b;
                int i4 = j6c.mf;
                if (f9cVar.d) {
                    themedColor = j6c.C0(i4);
                } else {
                    themedColor = f9cVar.getThemedColor(i4);
                }
                paint12.setColor(themedColor);
                while (i2 < 2) {
                    if (i2 == currentItem) {
                        i = 255;
                    } else {
                        i = 127;
                    }
                    paint12.setAlpha(i);
                    canvas2.drawCircle(cm.M((i2 * 15) + 3), cm.M(4.0f), cm.M(3.0f), paint12);
                    i2++;
                }
                return;
            case 19:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                xbd xbdVar = ((bcd) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (xbdVar != null) {
                    xbdVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(ndd.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 15:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 2:
                super.onSizeChanged(i, i2, i3, i4);
                wm0 wm0Var = (wm0) this.b;
                ea1 ea1Var = wm0Var.d;
                if (wm0Var.g != null && ea1Var.getMeasuredHeight() != 0 && ea1Var.getMeasuredWidth() != 0) {
                    wm0Var.a();
                    wm0Var.q = ea1Var.getMeasuredHeight();
                    wm0Var.r = ea1Var.getMeasuredWidth();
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
            case 2:
                super.setAlpha(f);
                View view = ((zw1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 7:
                super.setAlpha(f);
                ((yl5) this.c).d.setAlpha(f);
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setScaleX(float f) {
        switch (this.a) {
            case 7:
                super.setScaleX(f);
                ((yl5) this.c).d.setScaleX(f);
                return;
            default:
                super.setScaleX(f);
                return;
        }
    }

    @Override
    public final void setScaleY(float f) {
        switch (this.a) {
            case 7:
                super.setScaleY(f);
                ((yl5) this.c).d.setScaleY(f);
                return;
            default:
                super.setScaleY(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 7:
                super.setTranslationY(f);
                ((yl5) this.c).d.setTranslationY(f);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 2:
                super.setVisibility(i);
                View view = ((zw1) this.c).fragmentView;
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
            case 8:
                if (((w2a) this.b) == drawable || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 15:
                if (drawable == ((zu8) this.c) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void z0(float f, int i) {
    }

    public ea1(Context context, aw5 aw5Var) {
        super(context);
        this.a = (byte) 10;
        this.c = new fo0(0, this, i83.h, 380L, true);
        this.b = aw5Var;
    }

    public ea1(Activity activity) {
        super(activity);
        this.a = (byte) 15;
        Paint paint = new Paint(1);
        this.b = paint;
        zu8 zu8Var = new zu8(10);
        this.c = zu8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        zu8Var.setCallback(this);
        zu8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public ea1(nr2 nr2Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = nr2Var;
        this.b = new Paint(1);
    }

    public ea1(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ea1(yl5 yl5Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = yl5Var;
        this.b = new Paint(1);
    }

    public ea1(Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = new Paint(2);
    }

    public ea1(bcd bcdVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = bcdVar;
    }

    public ea1(f9c f9cVar, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = f9cVar;
        this.b = new Paint(1);
    }

    public ea1(xl8 xl8Var, Context context) {
        super(context);
        this.a = (byte) 14;
        this.b = new um6();
        this.c = new hn(250L, i83.f);
    }

    public ea1(zw1 zw1Var, Context context, View view, f6c f6cVar) {
        super(context);
        this.a = (byte) 2;
        this.c = zw1Var;
        wm0 wm0Var = new wm0(view, this, f6cVar);
        this.b = wm0Var;
        wm0Var.p = false;
        wm0Var.n = true;
    }
}
