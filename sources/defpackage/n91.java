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
public final class n91 extends View implements pb4 {
    public final byte a;
    public Object b;
    public Object c;

    public n91(Context context, int i) {
        super(context);
        this.a = (byte) 17;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(cyb.p1(0.13f, i));
        paint2.setColor(i);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(bm.M(1.33f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    public final boolean a() {
        gm0 gm0Var = (gm0) this.b;
        if (gm0Var.t) {
            if ((gm0Var.m == 1.0f || !gm0Var.p) && gm0Var.n && gm0Var.d.getAlpha() == 1.0f && getVisibility() == 0) {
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
                qd5 qd5Var = (qd5) this.c;
                x63 x63Var = qd5Var.d0;
                float measuredWidth = (1.0f - x63Var.g) * qd5Var.e0.getMeasuredWidth();
                canvas.save();
                wv9 wv9Var = (wv9) this.b;
                wv9Var.setBounds(0, 0, bm.M(50.0f) + ((int) ((qd5Var.f0.getMeasuredWidth() * x63Var.g) + measuredWidth)), getMeasuredHeight());
                wv9Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 9:
            default:
                super.dispatchDraw(canvas);
                return;
            case 10:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((fr5) this.b)).n(canvas, 255, 0);
                return;
        }
    }

    @Override
    public final void drawableStateChanged() {
        switch (this.a) {
            case 8:
                super.drawableStateChanged();
                ((wv9) this.b).setState(getDrawableState());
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
                ((wv9) this.b).jumpToCurrentState();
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
        n91 n91Var;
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
                    canvas2.drawText(((String[]) this.b)[i2], (width / 2.0f) + (i2 * width) + paddingLeft, ((getMeasuredHeight() - bm.M(2.0f)) / 2.0f) + bm.M(5.0f), ((y91) this.c).f);
                    i2++;
                }
                return;
            case 1:
                Paint paint = (Paint) this.b;
                sj1 sj1Var = (sj1) this.c;
                vc0 vc0Var = sj1Var.e;
                if (vc0Var != null && vc0Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (sj1Var.r.getAlpha() * sj1Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                    return;
                }
                return;
            case 2:
                gm0 gm0Var = (gm0) this.b;
                Paint paint2 = gm0Var.x;
                yxb yxbVar = gm0Var.y;
                Paint paint3 = gm0Var.w;
                boolean z = gm0Var.b;
                View view2 = gm0Var.c;
                n91 n91Var2 = gm0Var.d;
                if (n91Var2 != null) {
                    if (n91Var2.getMeasuredHeight() != 0 || n91Var2.getMeasuredWidth() != 0) {
                        if (z && !gm0Var.t && !gm0Var.p) {
                            gm0Var.a();
                            gm0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = gm0Var.g;
                        if ((bitmapArr2 != null || gm0Var.o) && gm0Var.p) {
                            boolean z2 = gm0Var.n;
                            f = 255.0f;
                            float f3 = gm0Var.m;
                            if (z2) {
                                if (f3 != 1.0f) {
                                    float f4 = f3 + 0.09f;
                                    gm0Var.m = f4;
                                    if (f4 > 1.0f) {
                                        gm0Var.m = 1.0f;
                                    }
                                    n91Var2.invalidate();
                                }
                            } else if (f3 != 0.0f) {
                                float f5 = f3 - 0.09f;
                                gm0Var.m = f5;
                                if (f5 < 0.0f) {
                                    gm0Var.m = 0.0f;
                                }
                                n91Var2.invalidate();
                            }
                        } else {
                            f = 255.0f;
                        }
                        if (gm0Var.p) {
                            f2 = gm0Var.m;
                        } else {
                            f2 = 1.0f;
                        }
                        if (bitmapArr2 == null && gm0Var.o) {
                            paint2.setAlpha((int) (f2 * 50.0f));
                            canvas2.drawPaint(paint2);
                            return;
                        }
                        if (f2 == 1.0f) {
                            canvas2.save();
                            view = view2;
                            n91Var = n91Var2;
                            bitmapArr = bitmapArr2;
                        } else {
                            view = view2;
                            bitmapArr = bitmapArr2;
                            n91Var = n91Var2;
                            canvas.saveLayerAlpha(0.0f, 0.0f, n91Var2.getMeasuredWidth(), n91Var2.getMeasuredHeight(), (int) (f2 * f), 31);
                            canvas2 = canvas;
                        }
                        if (bitmapArr != null) {
                            paint3.setAlpha((int) (f2 * f));
                            if (z) {
                                canvas2.translate(0.0f, gm0Var.u);
                            }
                            canvas2.save();
                            canvas2.scale(n91Var.getMeasuredWidth() / bitmapArr[1].getWidth(), n91Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                            canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                            canvas2.restore();
                            canvas2.save();
                            if (!z) {
                                canvas2.translate(0.0f, gm0Var.u);
                            }
                            canvas2.scale(n91Var.getMeasuredWidth() / bitmapArr[0].getWidth(), gm0Var.s / bitmapArr[0].getHeight());
                            canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                            canvas2.restore();
                            gm0Var.t = true;
                            canvas2.drawColor(436207616);
                        }
                        canvas2.restore();
                        if (gm0Var.n && !gm0Var.k) {
                            if (gm0Var.g == null || gm0Var.l) {
                                gm0Var.k = true;
                                gm0Var.l = false;
                                if (gm0Var.e == null) {
                                    gm0Var.e = new Bitmap[2];
                                    gm0Var.j = new Canvas[2];
                                }
                                int i3 = 0;
                                while (i3 < 2) {
                                    if (gm0Var.e[i3] != null && n91Var.getMeasuredWidth() == gm0Var.r && n91Var.getMeasuredHeight() == gm0Var.q) {
                                        gm0Var.e[i3].eraseColor(0);
                                    } else {
                                        int measuredHeight = n91Var.getMeasuredHeight();
                                        int measuredWidth = n91Var.getMeasuredWidth();
                                        int M = bm.M(200.0f) + bm.m;
                                        gm0Var.s = M;
                                        if (i3 == 0) {
                                            measuredHeight = M;
                                        }
                                        try {
                                            gm0Var.e[i3] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                            gm0Var.j[i3] = new Canvas(gm0Var.e[i3]);
                                        } catch (Exception e) {
                                            bg4.g(e, true);
                                            bm.f3(new uz(gm0Var, (byte) 12));
                                            return;
                                        }
                                    }
                                    if (i3 == 1) {
                                        gm0Var.e[i3].eraseColor(cyb.u0(cyb.X5, yxbVar));
                                    }
                                    gm0Var.j[i3].save();
                                    gm0Var.j[i3].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                    Drawable background = view.getBackground();
                                    if (background == null) {
                                        if (yxbVar instanceof ew1) {
                                            background = ((ew1) yxbVar).m();
                                        } else {
                                            background = cyb.q0();
                                        }
                                    }
                                    View view3 = view;
                                    view3.setTag(67108867, Integer.valueOf(i3));
                                    if (i3 == 0) {
                                        gm0Var.j[i3].translate(0.0f, -gm0Var.u);
                                        view3.draw(gm0Var.j[i3]);
                                    }
                                    if (background != null && i3 == 1) {
                                        Rect bounds = background.getBounds();
                                        background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                        background.draw(gm0Var.j[i3]);
                                        background.setBounds(bounds);
                                        view3.draw(gm0Var.j[i3]);
                                    }
                                    view3.setTag(67108867, null);
                                    gm0Var.j[i3].restore();
                                    i3++;
                                    view = view3;
                                }
                                gm0Var.q = n91Var.getMeasuredHeight();
                                gm0Var.r = n91Var.getMeasuredWidth();
                                gm0Var.v.b = n91Var.getMeasuredWidth();
                                gm0Var.v.c = n91Var.getMeasuredHeight();
                                fm0 fm0Var = gm0Var.v;
                                if (fm0Var.b != 0 && fm0Var.c != 0) {
                                    tr3 tr3Var = gm0Var.a;
                                    if (tr3Var == null) {
                                        tr3Var = new tr3("blur_thread_" + gm0Var, true);
                                        gm0Var.a = tr3Var;
                                    }
                                    tr3Var.postRunnable(gm0Var.v);
                                    return;
                                }
                                gm0Var.k = false;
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
                fb2 fb2Var = (fb2) this.c;
                vc0 vc0Var2 = fb2Var.e;
                if (vc0Var2 != null && vc0Var2.getImageReceiver().E()) {
                    paint4.setAlpha((int) (fb2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    return;
                }
                return;
            case 4:
                Paint paint5 = (Paint) this.b;
                iq2 iq2Var = (iq2) this.c;
                mf0 mf0Var = iq2Var.x;
                if (mf0Var != null && mf0Var.getImageReceiver().E()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (iq2Var.x.getImageReceiver().i1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), bm.M(20.0f), bm.M(20.0f), paint5);
                    return;
                }
                return;
            case 5:
                Paint paint6 = (Paint) this.b;
                tw2 tw2Var = (tw2) this.c;
                mf0 mf0Var2 = tw2Var.e;
                if (mf0Var2 != null && mf0Var2.getImageReceiver().E()) {
                    paint6.setAlpha((int) (tw2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    return;
                }
                return;
            case 6:
                canvas2.drawColor(855638016);
                hi4 hi4Var = (hi4) this.c;
                FrameLayout frameLayout = hi4Var.a;
                float[] fArr = hi4Var.E;
                bi4.a(frameLayout, (FrameLayout) this.b, fArr);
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
                ch5 ch5Var = (ch5) this.c;
                boolean z3 = ch5Var.F;
                float f6 = ch5Var.G;
                if (z3) {
                    if (f6 != 1.0f) {
                        float f7 = f6 + 0.064f;
                        ch5Var.G = f7;
                        if (f7 > 1.0f) {
                            ch5Var.G = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f6 != 0.0f) {
                    float f8 = f6 - 0.064f;
                    ch5Var.G = f8;
                    if (f8 < 0.0f) {
                        ch5Var.G = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(hp2.f(ch5Var.G, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - bm.M(25.0f), (bm.M(5.0f) * ch5Var.G) + bm.M(35.0f), paint7);
                return;
            case 8:
            case 10:
            default:
                super.onDraw(canvas);
                return;
            case 9:
                Paint paint8 = (Paint) this.b;
                gj5 gj5Var = (gj5) this.c;
                if (gj5Var.d != null && gj5Var.n.getVisibility() == 0 && gj5Var.d.getImageReceiver().E()) {
                    paint8.setAlpha((int) (gj5Var.n.getAlpha() * gj5Var.d.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    return;
                }
                return;
            case 11:
                canvas2.drawColor(855638016);
                zb6 zb6Var = (zb6) this.c;
                FrameLayout frameLayout2 = zb6Var.n;
                float[] fArr2 = zb6Var.J;
                zb6.a(frameLayout2, (FrameLayout) this.b, fArr2);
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
                    canvas2.translate(o40.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), o40.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    return;
                }
                return;
            case 13:
                Paint paint9 = (Paint) this.b;
                xm6 xm6Var = (xm6) this.c;
                pj1 pj1Var = xm6Var.r;
                vc0 vc0Var3 = xm6Var.e;
                if (vc0Var3 != null && pj1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (pj1Var.getAlpha() * vc0Var3.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    return;
                }
                return;
            case 14:
                nh6 nh6Var = (nh6) this.b;
                super.onDraw(canvas);
                gn gnVar = (gn) this.c;
                gnVar.a = this;
                gnVar.e(false, 0.0f);
                float f9 = gnVar.c;
                if (f9 != 0.0f) {
                    if (f9 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (gnVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = bm.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    nh6Var.f(rectF);
                    nh6Var.k(24.0f);
                    nh6Var.h(hp2.o(-1, 20), hp2.o(-1, 50), hp2.o(-1, 50), hp2.o(-1, 70));
                    nh6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    return;
                }
                return;
            case 15:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(bm.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, bm.M(10.0f), paint10);
                go8 go8Var = (go8) this.c;
                go8Var.setBounds(0, 0, bm.M(10.0f), bm.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - bm.M(10.0f)) / 2.0f, (getHeight() - bm.M(10.0f)) / 2.0f);
                go8Var.draw(canvas2);
                canvas2.restore();
                return;
            case 16:
                if (!((maa) this.c).R0) {
                    dispatchDraw(canvas);
                    return;
                } else {
                    canvas2.drawColor(cyb.u0(cyb.A8, (yxb) this.b));
                    return;
                }
            case 17:
                float width3 = getWidth() / 2.0f;
                float height2 = getHeight() / 2.0f;
                canvas2.drawCircle(width3, height2, bm.M(10.5f), (Paint) this.b);
                float M2 = width3 - bm.M(0.9f);
                float M3 = height2 - bm.M(0.9f);
                float M4 = bm.M(3.1f);
                Paint paint11 = (Paint) this.c;
                canvas2.drawCircle(M2, M3, M4, paint11);
                float f10 = M4 * 0.70710677f;
                canvas2.drawLine(M2 + f10 + bm.M(0.5f), M3 + f10 + bm.M(0.5f), width3 + bm.M(3.6f), height2 + bm.M(3.6f), paint11);
                return;
            case 18:
                w0c w0cVar = (w0c) this.c;
                int currentItem = w0cVar.l0.getCurrentItem();
                Paint paint12 = (Paint) this.b;
                int i4 = cyb.mf;
                if (w0cVar.d) {
                    themedColor = cyb.C0(i4);
                } else {
                    themedColor = w0cVar.getThemedColor(i4);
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
            case 19:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                k1d k1dVar = ((o1d) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (k1dVar != null) {
                    k1dVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(c3d.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 15:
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
            case 2:
                super.onSizeChanged(i, i2, i3, i4);
                gm0 gm0Var = (gm0) this.b;
                n91 n91Var = gm0Var.d;
                if (gm0Var.g != null && n91Var.getMeasuredHeight() != 0 && n91Var.getMeasuredWidth() != 0) {
                    gm0Var.a();
                    gm0Var.q = n91Var.getMeasuredHeight();
                    gm0Var.r = n91Var.getMeasuredWidth();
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
                View view = ((gw1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 7:
                super.setAlpha(f);
                ((ch5) this.c).d.setAlpha(f);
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
                ((ch5) this.c).d.setScaleX(f);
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
                ((ch5) this.c).d.setScaleY(f);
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
                ((ch5) this.c).d.setTranslationY(f);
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
    public final void u(int i, float f, float f2, qb4 qb4Var) {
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
            case 8:
                if (((wv9) this.b) == drawable || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 15:
                if (drawable == ((go8) this.c) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void E(float f, int i) {
    }

    public n91(Context context, fr5 fr5Var) {
        super(context);
        this.a = (byte) 10;
        this.c = new on0(0, this, f73.h, 380L, true);
        this.b = fr5Var;
    }

    public n91(Activity activity) {
        super(activity);
        this.a = (byte) 15;
        Paint paint = new Paint(1);
        this.b = paint;
        go8 go8Var = new go8(10);
        this.c = go8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        go8Var.setCallback(this);
        go8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public n91(iq2 iq2Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = iq2Var;
        this.b = new Paint(1);
    }

    public n91(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public n91(ch5 ch5Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = ch5Var;
        this.b = new Paint(1);
    }

    public n91(Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = new Paint(2);
    }

    public n91(o1d o1dVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = o1dVar;
    }

    public n91(w0c w0cVar, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = w0cVar;
        this.b = new Paint(1);
    }

    public n91(ef8 ef8Var, Context context) {
        super(context);
        this.a = (byte) 14;
        this.b = new nh6();
        this.c = new gn(250L, f73.f);
    }

    public n91(gw1 gw1Var, Context context, View view, yxb yxbVar) {
        super(context);
        this.a = (byte) 2;
        this.c = gw1Var;
        gm0 gm0Var = new gm0(view, this, yxbVar);
        this.b = gm0Var;
        gm0Var.p = false;
        gm0Var.n = true;
    }
}
