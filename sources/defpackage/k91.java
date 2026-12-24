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
public final class k91 extends View implements nb4 {
    public final byte a;
    public Object b;
    public Object c;

    public k91(Context context, int i) {
        super(context);
        this.a = (byte) 17;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(p0c.p1(0.13f, i));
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
            case 8:
                de5 de5Var = (de5) this.c;
                s63 s63Var = de5Var.d0;
                float measuredWidth = (1.0f - s63Var.g) * de5Var.e0.getMeasuredWidth();
                canvas.save();
                tx9 tx9Var = (tx9) this.b;
                tx9Var.setBounds(0, 0, bm.M(50.0f) + ((int) ((de5Var.f0.getMeasuredWidth() * s63Var.g) + measuredWidth)), getMeasuredHeight());
                tx9Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 9:
            default:
                super.dispatchDraw(canvas);
                return;
            case 10:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((tr5) this.b)).n(canvas, 255, 0);
                return;
        }
    }

    @Override
    public final void drawableStateChanged() {
        switch (this.a) {
            case 8:
                super.drawableStateChanged();
                ((tx9) this.b).setState(getDrawableState());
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
                ((tx9) this.b).jumpToCurrentState();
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
        k91 k91Var;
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
                pj1 pj1Var = (pj1) this.c;
                vc0 vc0Var = pj1Var.e;
                if (vc0Var != null && vc0Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (pj1Var.r.getAlpha() * pj1Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                    return;
                }
                return;
            case 2:
                fm0 fm0Var = (fm0) this.b;
                Paint paint2 = fm0Var.x;
                k0c k0cVar = fm0Var.y;
                Paint paint3 = fm0Var.w;
                boolean z = fm0Var.b;
                View view2 = fm0Var.c;
                k91 k91Var2 = fm0Var.d;
                if (k91Var2 != null) {
                    if (k91Var2.getMeasuredHeight() != 0 || k91Var2.getMeasuredWidth() != 0) {
                        if (z && !fm0Var.t && !fm0Var.p) {
                            fm0Var.a();
                            fm0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = fm0Var.g;
                        if ((bitmapArr2 != null || fm0Var.o) && fm0Var.p) {
                            boolean z2 = fm0Var.n;
                            f = 255.0f;
                            float f3 = fm0Var.m;
                            if (z2) {
                                if (f3 != 1.0f) {
                                    float f4 = f3 + 0.09f;
                                    fm0Var.m = f4;
                                    if (f4 > 1.0f) {
                                        fm0Var.m = 1.0f;
                                    }
                                    k91Var2.invalidate();
                                }
                            } else if (f3 != 0.0f) {
                                float f5 = f3 - 0.09f;
                                fm0Var.m = f5;
                                if (f5 < 0.0f) {
                                    fm0Var.m = 0.0f;
                                }
                                k91Var2.invalidate();
                            }
                        } else {
                            f = 255.0f;
                        }
                        if (fm0Var.p) {
                            f2 = fm0Var.m;
                        } else {
                            f2 = 1.0f;
                        }
                        if (bitmapArr2 == null && fm0Var.o) {
                            paint2.setAlpha((int) (f2 * 50.0f));
                            canvas2.drawPaint(paint2);
                            return;
                        }
                        if (f2 == 1.0f) {
                            canvas2.save();
                            view = view2;
                            k91Var = k91Var2;
                            bitmapArr = bitmapArr2;
                        } else {
                            view = view2;
                            bitmapArr = bitmapArr2;
                            k91Var = k91Var2;
                            canvas.saveLayerAlpha(0.0f, 0.0f, k91Var2.getMeasuredWidth(), k91Var2.getMeasuredHeight(), (int) (f2 * f), 31);
                            canvas2 = canvas;
                        }
                        if (bitmapArr != null) {
                            paint3.setAlpha((int) (f2 * f));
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
                                            zf4.g(e, true);
                                            bm.g3(new vz(fm0Var, (byte) 12));
                                            return;
                                        }
                                    }
                                    if (i3 == 1) {
                                        fm0Var.e[i3].eraseColor(p0c.u0(p0c.X5, k0cVar));
                                    }
                                    fm0Var.j[i3].save();
                                    fm0Var.j[i3].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                    Drawable background = view.getBackground();
                                    if (background == null) {
                                        if (k0cVar instanceof xv1) {
                                            background = ((xv1) k0cVar).l();
                                        } else {
                                            background = p0c.r0();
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
                                    xr3 xr3Var = fm0Var.a;
                                    if (xr3Var == null) {
                                        xr3Var = new xr3("blur_thread_" + fm0Var, true);
                                        fm0Var.a = xr3Var;
                                    }
                                    xr3Var.postRunnable(fm0Var.v);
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
            case 3:
                Paint paint4 = (Paint) this.b;
                eb2 eb2Var = (eb2) this.c;
                vc0 vc0Var2 = eb2Var.e;
                if (vc0Var2 != null && vc0Var2.getImageReceiver().D()) {
                    paint4.setAlpha((int) (eb2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    return;
                }
                return;
            case 4:
                Paint paint5 = (Paint) this.b;
                gq2 gq2Var = (gq2) this.c;
                mf0 mf0Var = gq2Var.x;
                if (mf0Var != null && mf0Var.getImageReceiver().D()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (gq2Var.x.getImageReceiver().i1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), bm.M(20.0f), bm.M(20.0f), paint5);
                    return;
                }
                return;
            case 5:
                Paint paint6 = (Paint) this.b;
                qw2 qw2Var = (qw2) this.c;
                mf0 mf0Var2 = qw2Var.e;
                if (mf0Var2 != null && mf0Var2.getImageReceiver().D()) {
                    paint6.setAlpha((int) (qw2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    return;
                }
                return;
            case 6:
                canvas2.drawColor(855638016);
                fi4 fi4Var = (fi4) this.c;
                FrameLayout frameLayout = fi4Var.a;
                float[] fArr = fi4Var.E;
                zh4.a(frameLayout, (FrameLayout) this.b, fArr);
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
                qh5 qh5Var = (qh5) this.c;
                boolean z3 = qh5Var.F;
                float f6 = qh5Var.G;
                if (z3) {
                    if (f6 != 1.0f) {
                        float f7 = f6 + 0.064f;
                        qh5Var.G = f7;
                        if (f7 > 1.0f) {
                            qh5Var.G = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f6 != 0.0f) {
                    float f8 = f6 - 0.064f;
                    qh5Var.G = f8;
                    if (f8 < 0.0f) {
                        qh5Var.G = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(fp2.f(qh5Var.G, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - bm.M(25.0f), (bm.M(5.0f) * qh5Var.G) + bm.M(35.0f), paint7);
                return;
            case 8:
            case 10:
            default:
                super.onDraw(canvas);
                return;
            case 9:
                Paint paint8 = (Paint) this.b;
                uj5 uj5Var = (uj5) this.c;
                if (uj5Var.d != null && uj5Var.n.getVisibility() == 0 && uj5Var.d.getImageReceiver().D()) {
                    paint8.setAlpha((int) (uj5Var.n.getAlpha() * uj5Var.d.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    return;
                }
                return;
            case 11:
                canvas2.drawColor(855638016);
                oc6 oc6Var = (oc6) this.c;
                FrameLayout frameLayout2 = oc6Var.n;
                float[] fArr2 = oc6Var.J;
                oc6.a(frameLayout2, (FrameLayout) this.b, fArr2);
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
                nn6 nn6Var = (nn6) this.c;
                mj1 mj1Var = nn6Var.r;
                vc0 vc0Var3 = nn6Var.e;
                if (vc0Var3 != null && mj1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (mj1Var.getAlpha() * vc0Var3.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    return;
                }
                return;
            case 14:
                ci6 ci6Var = (ci6) this.b;
                super.onDraw(canvas);
                gn gnVar = (gn) this.c;
                gnVar.a = this;
                gnVar.f(false, 0.0f);
                float f9 = gnVar.c;
                if (f9 != 0.0f) {
                    if (f9 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (gnVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = bm.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    ci6Var.f(rectF);
                    ci6Var.k(24.0f);
                    ci6Var.h(fp2.p(-1, 20), fp2.p(-1, 50), fp2.p(-1, 50), fp2.p(-1, 70));
                    ci6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    return;
                }
                return;
            case 15:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(bm.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, bm.M(10.0f), paint10);
                zp8 zp8Var = (zp8) this.c;
                zp8Var.setBounds(0, 0, bm.M(10.0f), bm.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - bm.M(10.0f)) / 2.0f, (getHeight() - bm.M(10.0f)) / 2.0f);
                zp8Var.draw(canvas2);
                canvas2.restore();
                return;
            case 16:
                if (!((jca) this.c).R0) {
                    dispatchDraw(canvas);
                    return;
                } else {
                    canvas2.drawColor(p0c.u0(p0c.A8, (k0c) this.b));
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
                k3c k3cVar = (k3c) this.c;
                int currentItem = k3cVar.l0.getCurrentItem();
                Paint paint12 = (Paint) this.b;
                int i4 = p0c.mf;
                if (k3cVar.d) {
                    themedColor = p0c.D0(i4);
                } else {
                    themedColor = k3cVar.getThemedColor(i4);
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
                u4d u4dVar = ((y4d) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (u4dVar != null) {
                    u4dVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(m6d.a(-16216082, fArr3));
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
            case 2:
                super.setAlpha(f);
                View view = ((zv1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 7:
                super.setAlpha(f);
                ((qh5) this.c).d.setAlpha(f);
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
                ((qh5) this.c).d.setScaleX(f);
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
                ((qh5) this.c).d.setScaleY(f);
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
                ((qh5) this.c).d.setTranslationY(f);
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
            case 8:
                if (((tx9) this.b) == drawable || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 15:
                if (drawable == ((zp8) this.c) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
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
    public final void o0(float f, int i) {
    }

    public k91(Context context, tr5 tr5Var) {
        super(context);
        this.a = (byte) 10;
        this.c = new mn0(0, this, a73.h, 380L, true);
        this.b = tr5Var;
    }

    public k91(Activity activity) {
        super(activity);
        this.a = (byte) 15;
        Paint paint = new Paint(1);
        this.b = paint;
        zp8 zp8Var = new zp8(10);
        this.c = zp8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        zp8Var.setCallback(this);
        zp8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public k91(gq2 gq2Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = gq2Var;
        this.b = new Paint(1);
    }

    public k91(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public k91(qh5 qh5Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = qh5Var;
        this.b = new Paint(1);
    }

    public k91(Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = new Paint(2);
    }

    public k91(y4d y4dVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = y4dVar;
    }

    public k91(k3c k3cVar, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = k3cVar;
        this.b = new Paint(1);
    }

    public k91(vg8 vg8Var, Context context) {
        super(context);
        this.a = (byte) 14;
        this.b = new ci6();
        this.c = new gn(250L, a73.f);
    }

    public k91(zv1 zv1Var, Context context, View view, k0c k0cVar) {
        super(context);
        this.a = (byte) 2;
        this.c = zv1Var;
        fm0 fm0Var = new fm0(view, this, k0cVar);
        this.b = fm0Var;
        fm0Var.p = false;
        fm0Var.n = true;
    }
}
