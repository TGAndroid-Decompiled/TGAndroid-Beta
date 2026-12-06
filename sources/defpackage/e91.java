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
public final class e91 extends View implements wa4 {
    public final byte a;
    public Object b;
    public Object c;

    public e91(Activity activity) {
        super(activity);
        this.a = (byte) 16;
        Paint paint = new Paint(1);
        this.b = paint;
        gm8 gm8Var = new gm8(10);
        this.c = gm8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        gm8Var.setCallback(this);
        gm8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final boolean a() {
        am0 am0Var = (am0) this.b;
        if (am0Var.t) {
            if ((am0Var.m == 1.0f || !am0Var.p) && am0Var.n && am0Var.d.getAlpha() == 1.0f && getVisibility() == 0) {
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
                gw1 gw1Var = (gw1) this.c;
                int backgroundSizeY = gw1Var.m1.getBackgroundSizeY();
                float x = getX();
                float l7 = gw1Var.l7(this);
                ew1 ew1Var = gw1Var.Da;
                if (ew1Var != null) {
                    ew1Var.c(x, l7, measuredWidth, backgroundSizeY);
                } else {
                    svb.q(x, l7, measuredWidth, backgroundSizeY);
                }
                canvas.drawRoundRect(rectF, ul.M(18.0f), ul.M(18.0f), gw1Var.getThemedPaint("paintChatActionBackground"));
                ew1 ew1Var2 = gw1Var.Da;
                if (ew1Var2 == null ? svb.d1() : ew1Var2.h()) {
                    canvas.drawRoundRect(rectF, ul.M(18.0f), ul.M(18.0f), gw1Var.getThemedPaint("paintChatActionBackgroundDarken"));
                }
                super.dispatchDraw(canvas);
                return;
            case 9:
                ob5 ob5Var = (ob5) this.c;
                f63 f63Var = ob5Var.d0;
                float measuredWidth2 = (1.0f - f63Var.g) * ob5Var.e0.getMeasuredWidth();
                canvas.save();
                kg0 kg0Var = (kg0) this.b;
                kg0Var.setBounds(0, 0, ul.M(50.0f) + ((int) ((ob5Var.f0.getMeasuredWidth() * f63Var.g) + measuredWidth2)), getMeasuredHeight());
                kg0Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 11:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((fp5) this.b)).o(canvas, 0);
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
                ((kg0) this.b).setState(getDrawableState());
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
                ((kg0) this.b).jumpToCurrentState();
                return;
            default:
                super.jumpDrawablesToCurrentState();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        e91 e91Var;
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
                    canvas2.drawText(((String[]) this.b)[i2], (width / 2.0f) + (i2 * width) + paddingLeft, ((getMeasuredHeight() - ul.M(2.0f)) / 2.0f) + ul.M(5.0f), ((p91) this.c).f);
                    i2++;
                }
                return;
            case 1:
                Paint paint = (Paint) this.b;
                nj1 nj1Var = (nj1) this.c;
                pc0 pc0Var = nj1Var.f;
                if (pc0Var != null && pc0Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (nj1Var.s.getAlpha() * nj1Var.f.getImageReceiver().i1 * 85.0f));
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
                am0 am0Var = (am0) this.b;
                Paint paint2 = am0Var.x;
                nvb nvbVar = am0Var.y;
                Paint paint3 = am0Var.w;
                boolean z2 = am0Var.b;
                View view2 = am0Var.c;
                e91 e91Var2 = am0Var.d;
                if (e91Var2 != null) {
                    if (e91Var2.getMeasuredHeight() != 0 || e91Var2.getMeasuredWidth() != 0) {
                        if (z2 && !am0Var.t && !am0Var.p) {
                            am0Var.a();
                            am0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = am0Var.g;
                        if ((bitmapArr2 != null || am0Var.o) && am0Var.p) {
                            boolean z3 = am0Var.n;
                            float f2 = am0Var.m;
                            if (z3) {
                                if (f2 != 1.0f) {
                                    float f3 = f2 + 0.09f;
                                    am0Var.m = f3;
                                    if (f3 > 1.0f) {
                                        am0Var.m = 1.0f;
                                    }
                                    e91Var2.invalidate();
                                }
                            } else if (f2 != 0.0f) {
                                float f4 = f2 - 0.09f;
                                am0Var.m = f4;
                                if (f4 < 0.0f) {
                                    am0Var.m = 0.0f;
                                }
                                e91Var2.invalidate();
                            }
                        }
                        if (am0Var.p) {
                            f = am0Var.m;
                        } else {
                            f = 1.0f;
                        }
                        if (bitmapArr2 == null && am0Var.o) {
                            paint2.setAlpha((int) (f * 50.0f));
                            canvas2.drawPaint(paint2);
                            return;
                        }
                        if (f == 1.0f) {
                            canvas2.save();
                            z = z2;
                            view = view2;
                            e91Var = e91Var2;
                            bitmapArr = bitmapArr2;
                        } else {
                            e91Var = e91Var2;
                            bitmapArr = bitmapArr2;
                            z = z2;
                            view = view2;
                            canvas.saveLayerAlpha(0.0f, 0.0f, e91Var2.getMeasuredWidth(), e91Var2.getMeasuredHeight(), (int) (f * 255.0f), 31);
                            canvas2 = canvas;
                        }
                        if (bitmapArr != null) {
                            paint3.setAlpha((int) (f * 255.0f));
                            if (z) {
                                canvas2.translate(0.0f, am0Var.u);
                            }
                            canvas2.save();
                            canvas2.scale(e91Var.getMeasuredWidth() / bitmapArr[1].getWidth(), e91Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                            canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                            canvas2.restore();
                            canvas2.save();
                            if (!z) {
                                canvas2.translate(0.0f, am0Var.u);
                            }
                            canvas2.scale(e91Var.getMeasuredWidth() / bitmapArr[0].getWidth(), am0Var.s / bitmapArr[0].getHeight());
                            canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                            canvas2.restore();
                            am0Var.t = true;
                            canvas2.drawColor(436207616);
                        }
                        canvas2.restore();
                        if (am0Var.n && !am0Var.k) {
                            if (am0Var.g == null || am0Var.l) {
                                am0Var.k = true;
                                am0Var.l = false;
                                if (am0Var.e == null) {
                                    am0Var.e = new Bitmap[2];
                                    am0Var.j = new Canvas[2];
                                }
                                int i3 = 0;
                                while (i3 < 2) {
                                    if (am0Var.e[i3] != null && e91Var.getMeasuredWidth() == am0Var.r && e91Var.getMeasuredHeight() == am0Var.q) {
                                        am0Var.e[i3].eraseColor(0);
                                    } else {
                                        int measuredHeight = e91Var.getMeasuredHeight();
                                        int measuredWidth = e91Var.getMeasuredWidth();
                                        int M = ul.M(200.0f) + ul.m;
                                        am0Var.s = M;
                                        if (i3 == 0) {
                                            measuredHeight = M;
                                        }
                                        try {
                                            am0Var.e[i3] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                            am0Var.j[i3] = new Canvas(am0Var.e[i3]);
                                        } catch (Exception e) {
                                            if4.g(e, true);
                                            ul.e3(new k00(am0Var, (byte) 11));
                                            return;
                                        }
                                    }
                                    if (i3 == 1) {
                                        am0Var.e[i3].eraseColor(svb.w0(svb.d6, nvbVar));
                                    }
                                    am0Var.j[i3].save();
                                    am0Var.j[i3].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                    Drawable background = view.getBackground();
                                    if (background == null) {
                                        if (nvbVar instanceof ew1) {
                                            background = ((ew1) nvbVar).m();
                                        } else {
                                            background = svb.s0();
                                        }
                                    }
                                    View view3 = view;
                                    view3.setTag(67108867, Integer.valueOf(i3));
                                    if (i3 == 0) {
                                        am0Var.j[i3].translate(0.0f, -am0Var.u);
                                        view3.draw(am0Var.j[i3]);
                                    }
                                    if (background != null && i3 == 1) {
                                        Rect bounds = background.getBounds();
                                        background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                        background.draw(am0Var.j[i3]);
                                        background.setBounds(bounds);
                                        view3.draw(am0Var.j[i3]);
                                    }
                                    view3.setTag(67108867, null);
                                    am0Var.j[i3].restore();
                                    i3++;
                                    view = view3;
                                }
                                am0Var.q = e91Var.getMeasuredHeight();
                                am0Var.r = e91Var.getMeasuredWidth();
                                am0Var.v.b = e91Var.getMeasuredWidth();
                                am0Var.v.c = e91Var.getMeasuredHeight();
                                zl0 zl0Var = am0Var.v;
                                if (zl0Var.b != 0 && zl0Var.c != 0) {
                                    br3 br3Var = am0Var.a;
                                    if (br3Var == null) {
                                        br3Var = new br3("blur_thread_" + am0Var, true);
                                        am0Var.a = br3Var;
                                    }
                                    br3Var.postRunnable(am0Var.v);
                                    return;
                                }
                                am0Var.k = false;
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
                za2 za2Var = (za2) this.c;
                pc0 pc0Var2 = za2Var.e;
                if (pc0Var2 != null && pc0Var2.getImageReceiver().E()) {
                    paint4.setAlpha((int) (za2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    return;
                }
                return;
            case 5:
                Paint paint5 = (Paint) this.b;
                sp2 sp2Var = (sp2) this.c;
                gf0 gf0Var = sp2Var.x;
                if (gf0Var != null && gf0Var.getImageReceiver().E()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (sp2Var.x.getImageReceiver().i1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), ul.M(20.0f), ul.M(20.0f), paint5);
                    return;
                }
                return;
            case 6:
                Paint paint6 = (Paint) this.b;
                dw2 dw2Var = (dw2) this.c;
                gf0 gf0Var2 = dw2Var.e;
                if (gf0Var2 != null && gf0Var2.getImageReceiver().E()) {
                    paint6.setAlpha((int) (dw2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    return;
                }
                return;
            case 7:
                canvas2.drawColor(855638016);
                ph4 ph4Var = (ph4) this.c;
                FrameLayout frameLayout = ph4Var.a;
                float[] fArr = ph4Var.E;
                jh4.a(frameLayout, (FrameLayout) this.b, fArr);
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
                af5 af5Var = (af5) this.c;
                boolean z4 = af5Var.F;
                float f5 = af5Var.G;
                if (z4) {
                    if (f5 != 1.0f) {
                        float f6 = f5 + 0.064f;
                        af5Var.G = f6;
                        if (f6 > 1.0f) {
                            af5Var.G = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f5 != 0.0f) {
                    float f7 = f5 - 0.064f;
                    af5Var.G = f7;
                    if (f7 < 0.0f) {
                        af5Var.G = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(qo2.f(af5Var.G, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - ul.M(25.0f), (ul.M(5.0f) * af5Var.G) + ul.M(35.0f), paint7);
                return;
            case 10:
                Paint paint8 = (Paint) this.b;
                gh5 gh5Var = (gh5) this.c;
                if (gh5Var.d != null && gh5Var.n.getVisibility() == 0 && gh5Var.d.getImageReceiver().E()) {
                    paint8.setAlpha((int) (gh5Var.n.getAlpha() * gh5Var.d.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    return;
                }
                return;
            case 12:
                canvas2.drawColor(855638016);
                w96 w96Var = (w96) this.c;
                FrameLayout frameLayout2 = w96Var.n;
                float[] fArr2 = w96Var.J;
                w96.a(frameLayout2, (FrameLayout) this.b, fArr2);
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
                    canvas2.translate(f10.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), f10.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    return;
                }
                return;
            case 14:
                Paint paint9 = (Paint) this.b;
                uk6 uk6Var = (uk6) this.c;
                lj1 lj1Var = uk6Var.r;
                pc0 pc0Var3 = uk6Var.e;
                if (pc0Var3 != null && lj1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (lj1Var.getAlpha() * pc0Var3.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    return;
                }
                return;
            case 15:
                lf6 lf6Var = (lf6) this.b;
                super.onDraw(canvas);
                zm zmVar = (zm) this.c;
                zmVar.a = this;
                zmVar.e(false, 0.0f);
                float f8 = zmVar.c;
                if (f8 != 0.0f) {
                    if (f8 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (zmVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = ul.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    lf6Var.e(rectF);
                    lf6Var.j(24.0f);
                    lf6Var.g(qo2.o(-1, 20), qo2.o(-1, 50), qo2.o(-1, 50), qo2.o(-1, 70));
                    lf6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    return;
                }
                return;
            case 16:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(ul.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ul.M(10.0f), paint10);
                gm8 gm8Var = (gm8) this.c;
                gm8Var.setBounds(0, 0, ul.M(10.0f), ul.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - ul.M(10.0f)) / 2.0f, (getHeight() - ul.M(10.0f)) / 2.0f);
                gm8Var.draw(canvas2);
                canvas2.restore();
                return;
            case 17:
                if (!((r8a) this.c).R0) {
                    dispatchDraw(canvas);
                    return;
                } else {
                    canvas2.drawColor(svb.w0(svb.G8, (nvb) this.b));
                    return;
                }
            case 18:
                jyb jybVar = (jyb) this.c;
                int currentItem = jybVar.l0.getCurrentItem();
                Paint paint11 = (Paint) this.b;
                int i4 = svb.sf;
                if (jybVar.d) {
                    themedColor = svb.E0(i4);
                } else {
                    themedColor = jybVar.getThemedColor(i4);
                }
                paint11.setColor(themedColor);
                while (i2 < 2) {
                    if (i2 == currentItem) {
                        i = 255;
                    } else {
                        i = 127;
                    }
                    paint11.setAlpha(i);
                    canvas2.drawCircle(ul.M((i2 * 15) + 3), ul.M(4.0f), ul.M(3.0f), paint11);
                    i2++;
                }
                return;
            case 19:
                Paint paint12 = (Paint) this.b;
                paint12.setColor(svb.x0(null, svb.d6, false));
                int measuredHeight2 = getMeasuredHeight() - ul.M(3.0f);
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight2, paint12);
                ((ActionBarLayout) lfc.c0((lfc) this.c)).o(canvas2, measuredHeight2);
                return;
            case 20:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                yyc yycVar = ((dzc) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (yycVar != null) {
                    yycVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(p0d.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), 1073741824));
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
                am0 am0Var = (am0) this.b;
                e91 e91Var = am0Var.d;
                if (am0Var.g != null && e91Var.getMeasuredHeight() != 0 && e91Var.getMeasuredWidth() != 0) {
                    am0Var.a();
                    am0Var.q = e91Var.getMeasuredHeight();
                    am0Var.r = e91Var.getMeasuredWidth();
                    return;
                }
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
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
    public final void setAlpha(float f) {
        switch (this.a) {
            case 3:
                super.setAlpha(f);
                View view = ((gw1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 8:
                super.setAlpha(f);
                ((af5) this.c).d.setAlpha(f);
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
                ((af5) this.c).d.setScaleX(f);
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
                ((af5) this.c).d.setScaleY(f);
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
                ((af5) this.c).d.setTranslationY(f);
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
                View view = ((gw1) this.c).fragmentView;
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
                if (((kg0) this.b) == drawable || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 16:
                if (drawable == ((gm8) this.c) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void J(float f, int i) {
    }

    public e91(Context context, fp5 fp5Var) {
        super(context);
        this.a = (byte) 11;
        this.c = new in0(0, this, n63.h, 380L, true);
        this.b = fp5Var;
    }

    public e91(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public e91(sp2 sp2Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = sp2Var;
        this.b = new Paint(1);
    }

    public e91(af5 af5Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = af5Var;
        this.b = new Paint(1);
    }

    public e91(Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = new Paint(2);
    }

    public e91(dzc dzcVar, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = dzcVar;
    }

    public e91(lfc lfcVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = lfcVar;
        this.b = new Paint();
    }

    public e91(jyb jybVar, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = jybVar;
        this.b = new Paint(1);
    }

    public e91(dd8 dd8Var, Context context) {
        super(context);
        this.a = (byte) 15;
        this.b = new lf6();
        this.c = new zm(250L, n63.f);
    }

    public e91(gw1 gw1Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = gw1Var;
        this.b = new RectF();
    }

    public e91(gw1 gw1Var, Context context, View view, nvb nvbVar) {
        super(context);
        this.a = (byte) 3;
        this.c = gw1Var;
        am0 am0Var = new am0(view, this, nvbVar);
        this.b = am0Var;
        am0Var.p = false;
        am0Var.n = true;
    }
}
