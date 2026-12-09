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
public final class k91 extends View implements ab4 {
    public final byte a;
    public Object b;
    public Object c;

    public k91(Context context, int i) {
        super(context);
        this.a = (byte) 18;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(nwb.r1(0.13f, i));
        paint2.setColor(i);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(bm.M(1.33f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    public final boolean a() {
        fm0 fm0Var = (fm0) this.b;
        if (fm0Var.t) {
            if ((fm0Var.m == 1.0f || !fm0Var.p) && fm0Var.n && fm0Var.d.getAlpha() == 1.0f && getVisibility() == 0) {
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
                kw1 kw1Var = (kw1) this.c;
                int backgroundSizeY = kw1Var.m1.getBackgroundSizeY();
                float x = getX();
                float l7 = kw1Var.l7(this);
                iw1 iw1Var = kw1Var.Da;
                if (iw1Var != null) {
                    iw1Var.c(x, l7, measuredWidth, backgroundSizeY);
                } else {
                    nwb.q(x, l7, measuredWidth, backgroundSizeY);
                }
                canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), kw1Var.getThemedPaint("paintChatActionBackground"));
                iw1 iw1Var2 = kw1Var.Da;
                if (iw1Var2 == null ? nwb.d1() : iw1Var2.h()) {
                    canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), kw1Var.getThemedPaint("paintChatActionBackgroundDarken"));
                }
                super.dispatchDraw(canvas);
                return;
            case 9:
                tc5 tc5Var = (tc5) this.c;
                l63 l63Var = tc5Var.d0;
                float measuredWidth2 = (1.0f - l63Var.g) * tc5Var.e0.getMeasuredWidth();
                canvas.save();
                pg0 pg0Var = (pg0) this.b;
                pg0Var.setBounds(0, 0, bm.M(50.0f) + ((int) ((tc5Var.f0.getMeasuredWidth() * l63Var.g) + measuredWidth2)), getMeasuredHeight());
                pg0Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 11:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((jq5) this.b)).o(canvas, 0);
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
                ((pg0) this.b).setState(getDrawableState());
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
                ((pg0) this.b).jumpToCurrentState();
                return;
            default:
                super.jumpDrawablesToCurrentState();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        k91 k91Var;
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
                    canvas2.drawText(((String[]) this.b)[i2], (width / 2.0f) + (i2 * width) + paddingLeft, ((getMeasuredHeight() - bm.M(2.0f)) / 2.0f) + bm.M(5.0f), ((v91) this.c).f);
                    i2++;
                }
                return;
            case 1:
                Paint paint = (Paint) this.b;
                rj1 rj1Var = (rj1) this.c;
                uc0 uc0Var = rj1Var.f;
                if (uc0Var != null && uc0Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (rj1Var.s.getAlpha() * rj1Var.f.getImageReceiver().i1 * 85.0f));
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
                fm0 fm0Var = (fm0) this.b;
                Paint paint2 = fm0Var.x;
                iwb iwbVar = fm0Var.y;
                Paint paint3 = fm0Var.w;
                boolean z2 = fm0Var.b;
                View view2 = fm0Var.c;
                k91 k91Var2 = fm0Var.d;
                if (k91Var2 != null) {
                    if (k91Var2.getMeasuredHeight() != 0 || k91Var2.getMeasuredWidth() != 0) {
                        if (z2 && !fm0Var.t && !fm0Var.p) {
                            fm0Var.a();
                            fm0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = fm0Var.g;
                        if ((bitmapArr2 != null || fm0Var.o) && fm0Var.p) {
                            boolean z3 = fm0Var.n;
                            float f2 = fm0Var.m;
                            if (z3) {
                                if (f2 != 1.0f) {
                                    float f3 = f2 + 0.09f;
                                    fm0Var.m = f3;
                                    if (f3 > 1.0f) {
                                        fm0Var.m = 1.0f;
                                    }
                                    k91Var2.invalidate();
                                }
                            } else if (f2 != 0.0f) {
                                float f4 = f2 - 0.09f;
                                fm0Var.m = f4;
                                if (f4 < 0.0f) {
                                    fm0Var.m = 0.0f;
                                }
                                k91Var2.invalidate();
                            }
                        }
                        if (fm0Var.p) {
                            f = fm0Var.m;
                        } else {
                            f = 1.0f;
                        }
                        if (bitmapArr2 == null && fm0Var.o) {
                            paint2.setAlpha((int) (f * 50.0f));
                            canvas2.drawPaint(paint2);
                            return;
                        }
                        if (f == 1.0f) {
                            canvas2.save();
                            z = z2;
                            view = view2;
                            k91Var = k91Var2;
                            bitmapArr = bitmapArr2;
                        } else {
                            k91Var = k91Var2;
                            bitmapArr = bitmapArr2;
                            z = z2;
                            view = view2;
                            canvas.saveLayerAlpha(0.0f, 0.0f, k91Var2.getMeasuredWidth(), k91Var2.getMeasuredHeight(), (int) (f * 255.0f), 31);
                            canvas2 = canvas;
                        }
                        if (bitmapArr != null) {
                            paint3.setAlpha((int) (f * 255.0f));
                            if (z) {
                                canvas2.translate(0.0f, fm0Var.u);
                            }
                            canvas2.save();
                            canvas2.scale(k91Var.getMeasuredWidth() / bitmapArr[1].getWidth(), k91Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                            canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                            canvas2.restore();
                            canvas2.save();
                            if (!z) {
                                canvas2.translate(0.0f, fm0Var.u);
                            }
                            canvas2.scale(k91Var.getMeasuredWidth() / bitmapArr[0].getWidth(), fm0Var.s / bitmapArr[0].getHeight());
                            canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                            canvas2.restore();
                            fm0Var.t = true;
                            canvas2.drawColor(436207616);
                        }
                        canvas2.restore();
                        if (fm0Var.n && !fm0Var.k) {
                            if (fm0Var.g == null || fm0Var.l) {
                                fm0Var.k = true;
                                fm0Var.l = false;
                                if (fm0Var.e == null) {
                                    fm0Var.e = new Bitmap[2];
                                    fm0Var.j = new Canvas[2];
                                }
                                int i3 = 0;
                                while (i3 < 2) {
                                    if (fm0Var.e[i3] != null && k91Var.getMeasuredWidth() == fm0Var.r && k91Var.getMeasuredHeight() == fm0Var.q) {
                                        fm0Var.e[i3].eraseColor(0);
                                    } else {
                                        int measuredHeight = k91Var.getMeasuredHeight();
                                        int measuredWidth = k91Var.getMeasuredWidth();
                                        int M = bm.M(200.0f) + bm.m;
                                        fm0Var.s = M;
                                        if (i3 == 0) {
                                            measuredHeight = M;
                                        }
                                        try {
                                            fm0Var.e[i3] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                            fm0Var.j[i3] = new Canvas(fm0Var.e[i3]);
                                        } catch (Exception e) {
                                            mf4.g(e, true);
                                            bm.f3(new bz(fm0Var, (byte) 13));
                                            return;
                                        }
                                    }
                                    if (i3 == 1) {
                                        fm0Var.e[i3].eraseColor(nwb.w0(nwb.d6, iwbVar));
                                    }
                                    fm0Var.j[i3].save();
                                    fm0Var.j[i3].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                    Drawable background = view.getBackground();
                                    if (background == null) {
                                        if (iwbVar instanceof iw1) {
                                            background = ((iw1) iwbVar).m();
                                        } else {
                                            background = nwb.s0();
                                        }
                                    }
                                    View view3 = view;
                                    view3.setTag(67108867, Integer.valueOf(i3));
                                    if (i3 == 0) {
                                        fm0Var.j[i3].translate(0.0f, -fm0Var.u);
                                        view3.draw(fm0Var.j[i3]);
                                    }
                                    if (background != null && i3 == 1) {
                                        Rect bounds = background.getBounds();
                                        background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                        background.draw(fm0Var.j[i3]);
                                        background.setBounds(bounds);
                                        view3.draw(fm0Var.j[i3]);
                                    }
                                    view3.setTag(67108867, null);
                                    fm0Var.j[i3].restore();
                                    i3++;
                                    view = view3;
                                }
                                fm0Var.q = k91Var.getMeasuredHeight();
                                fm0Var.r = k91Var.getMeasuredWidth();
                                fm0Var.v.b = k91Var.getMeasuredWidth();
                                fm0Var.v.c = k91Var.getMeasuredHeight();
                                em0 em0Var = fm0Var.v;
                                if (em0Var.b != 0 && em0Var.c != 0) {
                                    er3 er3Var = fm0Var.a;
                                    if (er3Var == null) {
                                        er3Var = new er3("blur_thread_" + fm0Var, true);
                                        fm0Var.a = er3Var;
                                    }
                                    er3Var.postRunnable(fm0Var.v);
                                    return;
                                }
                                fm0Var.k = false;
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
                eb2 eb2Var = (eb2) this.c;
                uc0 uc0Var2 = eb2Var.e;
                if (uc0Var2 != null && uc0Var2.getImageReceiver().E()) {
                    paint4.setAlpha((int) (eb2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    return;
                }
                return;
            case 5:
                Paint paint5 = (Paint) this.b;
                xp2 xp2Var = (xp2) this.c;
                lf0 lf0Var = xp2Var.x;
                if (lf0Var != null && lf0Var.getImageReceiver().E()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (xp2Var.x.getImageReceiver().i1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), bm.M(20.0f), bm.M(20.0f), paint5);
                    return;
                }
                return;
            case 6:
                Paint paint6 = (Paint) this.b;
                iw2 iw2Var = (iw2) this.c;
                lf0 lf0Var2 = iw2Var.e;
                if (lf0Var2 != null && lf0Var2.getImageReceiver().E()) {
                    paint6.setAlpha((int) (iw2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    return;
                }
                return;
            case 7:
                canvas2.drawColor(855638016);
                th4 th4Var = (th4) this.c;
                FrameLayout frameLayout = th4Var.a;
                float[] fArr = th4Var.E;
                nh4.a(frameLayout, (FrameLayout) this.b, fArr);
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
                fg5 fg5Var = (fg5) this.c;
                boolean z4 = fg5Var.F;
                float f5 = fg5Var.G;
                if (z4) {
                    if (f5 != 1.0f) {
                        float f6 = f5 + 0.064f;
                        fg5Var.G = f6;
                        if (f6 > 1.0f) {
                            fg5Var.G = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f5 != 0.0f) {
                    float f7 = f5 - 0.064f;
                    fg5Var.G = f7;
                    if (f7 < 0.0f) {
                        fg5Var.G = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(vo2.f(fg5Var.G, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - bm.M(25.0f), (bm.M(5.0f) * fg5Var.G) + bm.M(35.0f), paint7);
                return;
            case 10:
                Paint paint8 = (Paint) this.b;
                ki5 ki5Var = (ki5) this.c;
                if (ki5Var.d != null && ki5Var.n.getVisibility() == 0 && ki5Var.d.getImageReceiver().E()) {
                    paint8.setAlpha((int) (ki5Var.n.getAlpha() * ki5Var.d.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    return;
                }
                return;
            case 12:
                canvas2.drawColor(855638016);
                cb6 cb6Var = (cb6) this.c;
                FrameLayout frameLayout2 = cb6Var.n;
                float[] fArr2 = cb6Var.J;
                cb6.a(frameLayout2, (FrameLayout) this.b, fArr2);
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
                    canvas2.translate(k10.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), k10.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    return;
                }
                return;
            case 14:
                Paint paint9 = (Paint) this.b;
                am6 am6Var = (am6) this.c;
                pj1 pj1Var = am6Var.r;
                uc0 uc0Var3 = am6Var.e;
                if (uc0Var3 != null && pj1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (pj1Var.getAlpha() * uc0Var3.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    return;
                }
                return;
            case 15:
                qg6 qg6Var = (qg6) this.b;
                super.onDraw(canvas);
                gn gnVar = (gn) this.c;
                gnVar.a = this;
                gnVar.e(false, 0.0f);
                float f8 = gnVar.c;
                if (f8 != 0.0f) {
                    if (f8 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (gnVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = bm.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    qg6Var.e(rectF);
                    qg6Var.j(24.0f);
                    qg6Var.g(vo2.o(-1, 20), vo2.o(-1, 50), vo2.o(-1, 50), vo2.o(-1, 70));
                    qg6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    return;
                }
                return;
            case 16:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(bm.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, bm.M(10.0f), paint10);
                nn8 nn8Var = (nn8) this.c;
                nn8Var.setBounds(0, 0, bm.M(10.0f), bm.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - bm.M(10.0f)) / 2.0f, (getHeight() - bm.M(10.0f)) / 2.0f);
                nn8Var.draw(canvas2);
                canvas2.restore();
                return;
            case 17:
                if (!((m9a) this.c).R0) {
                    dispatchDraw(canvas);
                    return;
                } else {
                    canvas2.drawColor(nwb.w0(nwb.G8, (iwb) this.b));
                    return;
                }
            case 18:
                float width3 = getWidth() / 2.0f;
                float height2 = getHeight() / 2.0f;
                canvas2.drawCircle(width3, height2, bm.M(10.5f), (Paint) this.b);
                float M2 = width3 - bm.M(0.9f);
                float M3 = height2 - bm.M(0.9f);
                float M4 = bm.M(3.1f);
                Paint paint11 = (Paint) this.c;
                canvas2.drawCircle(M2, M3, M4, paint11);
                float f9 = M4 * 0.70710677f;
                canvas2.drawLine(M2 + f9 + bm.M(0.5f), M3 + f9 + bm.M(0.5f), width3 + bm.M(3.6f), height2 + bm.M(3.6f), paint11);
                return;
            case 19:
                dzb dzbVar = (dzb) this.c;
                int currentItem = dzbVar.l0.getCurrentItem();
                Paint paint12 = (Paint) this.b;
                int i4 = nwb.sf;
                if (dzbVar.d) {
                    themedColor = nwb.E0(i4);
                } else {
                    themedColor = dzbVar.getThemedColor(i4);
                }
                paint12.setColor(themedColor);
                while (i2 < 2) {
                    if (i2 == currentItem) {
                        i = 255;
                    } else {
                        i = 127;
                    }
                    paint12.setAlpha(i);
                    canvas2.drawCircle(bm.M((i2 * 15) + 3), bm.M(4.0f), bm.M(3.0f), paint12);
                    i2++;
                }
                return;
            case 20:
                Paint paint13 = (Paint) this.b;
                paint13.setColor(nwb.x0(null, nwb.d6, false));
                int measuredHeight2 = getMeasuredHeight() - bm.M(3.0f);
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight2, paint13);
                ((ActionBarLayout) fgc.c0((fgc) this.c)).o(canvas2, measuredHeight2);
                return;
            case 21:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                qzc qzcVar = ((vzc) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (qzcVar != null) {
                    qzcVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(i1d.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824));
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
                fm0 fm0Var = (fm0) this.b;
                k91 k91Var = fm0Var.d;
                if (fm0Var.g != null && k91Var.getMeasuredHeight() != 0 && k91Var.getMeasuredWidth() != 0) {
                    fm0Var.a();
                    fm0Var.q = k91Var.getMeasuredHeight();
                    fm0Var.r = k91Var.getMeasuredWidth();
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
                View view = ((kw1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 8:
                super.setAlpha(f);
                ((fg5) this.c).d.setAlpha(f);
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
                ((fg5) this.c).d.setScaleX(f);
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
                ((fg5) this.c).d.setScaleY(f);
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
                ((fg5) this.c).d.setTranslationY(f);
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
                View view = ((kw1) this.c).fragmentView;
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
    public final void t(int i, float f, float f2, bb4 bb4Var) {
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
                if (((pg0) this.b) == drawable || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 16:
                if (drawable == ((nn8) this.c) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void D(float f, int i) {
    }

    public k91(Context context, jq5 jq5Var) {
        super(context);
        this.a = (byte) 11;
        this.c = new nn0(0, this, t63.h, 380L, true);
        this.b = jq5Var;
    }

    public k91(Activity activity) {
        super(activity);
        this.a = (byte) 16;
        Paint paint = new Paint(1);
        this.b = paint;
        nn8 nn8Var = new nn8(10);
        this.c = nn8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        nn8Var.setCallback(this);
        nn8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public k91(xp2 xp2Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = xp2Var;
        this.b = new Paint(1);
    }

    public k91(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public k91(fg5 fg5Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = fg5Var;
        this.b = new Paint(1);
    }

    public k91(Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = new Paint(2);
    }

    public k91(vzc vzcVar, Context context) {
        super(context);
        this.a = (byte) 21;
        this.c = vzcVar;
    }

    public k91(fgc fgcVar, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = fgcVar;
        this.b = new Paint();
    }

    public k91(dzb dzbVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = dzbVar;
        this.b = new Paint(1);
    }

    public k91(ie8 ie8Var, Context context) {
        super(context);
        this.a = (byte) 15;
        this.b = new qg6();
        this.c = new gn(250L, t63.f);
    }

    public k91(kw1 kw1Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = kw1Var;
        this.b = new RectF();
    }

    public k91(kw1 kw1Var, Context context, View view, iwb iwbVar) {
        super(context);
        this.a = (byte) 3;
        this.c = kw1Var;
        fm0 fm0Var = new fm0(view, this, iwbVar);
        this.b = fm0Var;
        fm0Var.p = false;
        fm0Var.n = true;
    }
}
