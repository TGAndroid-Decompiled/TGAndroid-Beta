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
public final class cb1 extends View implements fg4 {
    public final byte a;
    public Object b;
    public Object c;

    public cb1(Context context, int i) {
        super(context);
        this.a = (byte) 17;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(d7c.q1(0.13f, i));
        paint2.setColor(i);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(cn.M(1.33f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    public final boolean a() {
        wn0 wn0Var = (wn0) this.b;
        if (wn0Var.t) {
            if ((wn0Var.m == 1.0f || !wn0Var.p) && wn0Var.n && wn0Var.d.getAlpha() == 1.0f && getVisibility() == 0) {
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
                pj5 pj5Var = (pj5) this.c;
                c93 c93Var = pj5Var.g0;
                float measuredWidth = (1.0f - c93Var.g) * pj5Var.h0.getMeasuredWidth();
                canvas.save();
                k3a k3aVar = (k3a) this.b;
                k3aVar.setBounds(0, 0, cn.M(50.0f) + ((int) ((pj5Var.i0.getMeasuredWidth() * c93Var.g) + measuredWidth)), getMeasuredHeight());
                k3aVar.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 9:
            default:
                super.dispatchDraw(canvas);
                return;
            case 10:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((dx5) this.b)).o(canvas, 255, 0);
                return;
        }
    }

    @Override
    public final void drawableStateChanged() {
        switch (this.a) {
            case 8:
                super.drawableStateChanged();
                ((k3a) this.b).setState(getDrawableState());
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
                ((k3a) this.b).jumpToCurrentState();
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
        cb1 cb1Var;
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
                    canvas2.drawText(((String[]) this.b)[i2], (width / 2.0f) + (i2 * width) + paddingLeft, ((getMeasuredHeight() - cn.M(2.0f)) / 2.0f) + cn.M(5.0f), ((mb1) this.c).f);
                    i2++;
                }
                return;
            case 1:
                Paint paint = (Paint) this.b;
                jl1 jl1Var = (jl1) this.c;
                ge0 ge0Var = jl1Var.e;
                if (ge0Var != null && ge0Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (jl1Var.r.getAlpha() * jl1Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                    return;
                }
                return;
            case 2:
                wn0 wn0Var = (wn0) this.b;
                Paint paint2 = wn0Var.x;
                z6c z6cVar = wn0Var.y;
                Paint paint3 = wn0Var.w;
                boolean z = wn0Var.b;
                View view2 = wn0Var.c;
                cb1 cb1Var2 = wn0Var.d;
                if (cb1Var2 != null) {
                    if (cb1Var2.getMeasuredHeight() != 0 || cb1Var2.getMeasuredWidth() != 0) {
                        if (z && !wn0Var.t && !wn0Var.p) {
                            wn0Var.a();
                            wn0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = wn0Var.g;
                        if ((bitmapArr2 != null || wn0Var.o) && wn0Var.p) {
                            boolean z2 = wn0Var.n;
                            f = 255.0f;
                            float f3 = wn0Var.m;
                            if (z2) {
                                if (f3 != 1.0f) {
                                    float f4 = f3 + 0.09f;
                                    wn0Var.m = f4;
                                    if (f4 > 1.0f) {
                                        wn0Var.m = 1.0f;
                                    }
                                    cb1Var2.invalidate();
                                }
                            } else if (f3 != 0.0f) {
                                float f5 = f3 - 0.09f;
                                wn0Var.m = f5;
                                if (f5 < 0.0f) {
                                    wn0Var.m = 0.0f;
                                }
                                cb1Var2.invalidate();
                            }
                        } else {
                            f = 255.0f;
                        }
                        if (wn0Var.p) {
                            f2 = wn0Var.m;
                        } else {
                            f2 = 1.0f;
                        }
                        if (bitmapArr2 == null && wn0Var.o) {
                            paint2.setAlpha((int) (f2 * 50.0f));
                            canvas2.drawPaint(paint2);
                            return;
                        }
                        if (f2 == 1.0f) {
                            canvas2.save();
                            view = view2;
                            cb1Var = cb1Var2;
                            bitmapArr = bitmapArr2;
                        } else {
                            view = view2;
                            bitmapArr = bitmapArr2;
                            cb1Var = cb1Var2;
                            canvas.saveLayerAlpha(0.0f, 0.0f, cb1Var2.getMeasuredWidth(), cb1Var2.getMeasuredHeight(), (int) (f2 * f), 31);
                            canvas2 = canvas;
                        }
                        if (bitmapArr != null) {
                            paint3.setAlpha((int) (f2 * f));
                            if (z) {
                                canvas2.translate(0.0f, wn0Var.u);
                            }
                            canvas2.save();
                            canvas2.scale(cb1Var.getMeasuredWidth() / bitmapArr[1].getWidth(), cb1Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                            canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                            canvas2.restore();
                            canvas2.save();
                            if (!z) {
                                canvas2.translate(0.0f, wn0Var.u);
                            }
                            canvas2.scale(cb1Var.getMeasuredWidth() / bitmapArr[0].getWidth(), wn0Var.s / bitmapArr[0].getHeight());
                            canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                            canvas2.restore();
                            wn0Var.t = true;
                            canvas2.drawColor(436207616);
                        }
                        canvas2.restore();
                        if (wn0Var.n && !wn0Var.k) {
                            if (wn0Var.g == null || wn0Var.l) {
                                wn0Var.k = true;
                                wn0Var.l = false;
                                if (wn0Var.e == null) {
                                    wn0Var.e = new Bitmap[2];
                                    wn0Var.j = new Canvas[2];
                                }
                                int i3 = 0;
                                while (i3 < 2) {
                                    if (wn0Var.e[i3] != null && cb1Var.getMeasuredWidth() == wn0Var.r && cb1Var.getMeasuredHeight() == wn0Var.q) {
                                        wn0Var.e[i3].eraseColor(0);
                                    } else {
                                        int measuredHeight = cb1Var.getMeasuredHeight();
                                        int measuredWidth = cb1Var.getMeasuredWidth();
                                        int M = cn.M(200.0f) + cn.m;
                                        wn0Var.s = M;
                                        if (i3 == 0) {
                                            measuredHeight = M;
                                        }
                                        try {
                                            wn0Var.e[i3] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                            wn0Var.j[i3] = new Canvas(wn0Var.e[i3]);
                                        } catch (Exception e) {
                                            rk4.g(e, true);
                                            cn.g3(new h00(wn0Var, (byte) 13));
                                            return;
                                        }
                                    }
                                    if (i3 == 1) {
                                        wn0Var.e[i3].eraseColor(d7c.u0(d7c.X5, z6cVar));
                                    }
                                    wn0Var.j[i3].save();
                                    wn0Var.j[i3].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                    Drawable background = view.getBackground();
                                    if (background == null) {
                                        if (z6cVar instanceof ux1) {
                                            background = ((ux1) z6cVar).m();
                                        } else {
                                            background = d7c.r0();
                                        }
                                    }
                                    View view3 = view;
                                    view3.setTag(67108867, Integer.valueOf(i3));
                                    if (i3 == 0) {
                                        wn0Var.j[i3].translate(0.0f, -wn0Var.u);
                                        view3.draw(wn0Var.j[i3]);
                                    }
                                    if (background != null && i3 == 1) {
                                        Rect bounds = background.getBounds();
                                        background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                        background.draw(wn0Var.j[i3]);
                                        background.setBounds(bounds);
                                        view3.draw(wn0Var.j[i3]);
                                    }
                                    view3.setTag(67108867, null);
                                    wn0Var.j[i3].restore();
                                    i3++;
                                    view = view3;
                                }
                                wn0Var.q = cb1Var.getMeasuredHeight();
                                wn0Var.r = cb1Var.getMeasuredWidth();
                                wn0Var.v.b = cb1Var.getMeasuredWidth();
                                wn0Var.v.c = cb1Var.getMeasuredHeight();
                                vn0 vn0Var = wn0Var.v;
                                if (vn0Var.b != 0 && vn0Var.c != 0) {
                                    ov3 ov3Var = wn0Var.a;
                                    if (ov3Var == null) {
                                        ov3Var = new ov3("blur_thread_" + wn0Var, true);
                                        wn0Var.a = ov3Var;
                                    }
                                    ov3Var.postRunnable(wn0Var.v);
                                    return;
                                }
                                wn0Var.k = false;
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
                id2 id2Var = (id2) this.c;
                ge0 ge0Var2 = id2Var.e;
                if (ge0Var2 != null && ge0Var2.getImageReceiver().D()) {
                    paint4.setAlpha((int) (id2Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    return;
                }
                return;
            case 4:
                Paint paint5 = (Paint) this.b;
                os2 os2Var = (os2) this.c;
                yg0 yg0Var = os2Var.x;
                if (yg0Var != null && yg0Var.getImageReceiver().D()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (os2Var.x.getImageReceiver().l1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), cn.M(20.0f), cn.M(20.0f), paint5);
                    return;
                }
                return;
            case 5:
                Paint paint6 = (Paint) this.b;
                zy2 zy2Var = (zy2) this.c;
                yg0 yg0Var2 = zy2Var.e;
                if (yg0Var2 != null && yg0Var2.getImageReceiver().D()) {
                    paint6.setAlpha((int) (zy2Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    return;
                }
                return;
            case 6:
                canvas2.drawColor(855638016);
                zm4 zm4Var = (zm4) this.c;
                FrameLayout frameLayout = zm4Var.a;
                float[] fArr = zm4Var.H;
                tm4.a(frameLayout, (FrameLayout) this.b, fArr);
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
                bn5 bn5Var = (bn5) this.c;
                boolean z3 = bn5Var.I;
                float f6 = bn5Var.J;
                if (z3) {
                    if (f6 != 1.0f) {
                        float f7 = f6 + 0.064f;
                        bn5Var.J = f7;
                        if (f7 > 1.0f) {
                            bn5Var.J = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f6 != 0.0f) {
                    float f8 = f6 - 0.064f;
                    bn5Var.J = f8;
                    if (f8 < 0.0f) {
                        bn5Var.J = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(mr2.f(bn5Var.J, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - cn.M(25.0f), (cn.M(5.0f) * bn5Var.J) + cn.M(35.0f), paint7);
                return;
            case 8:
            case 10:
            default:
                super.onDraw(canvas);
                return;
            case 9:
                Paint paint8 = (Paint) this.b;
                fp5 fp5Var = (fp5) this.c;
                if (fp5Var.d != null && fp5Var.n.getVisibility() == 0 && fp5Var.d.getImageReceiver().D()) {
                    paint8.setAlpha((int) (fp5Var.n.getAlpha() * fp5Var.d.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    return;
                }
                return;
            case 11:
                canvas2.drawColor(855638016);
                ni6 ni6Var = (ni6) this.c;
                FrameLayout frameLayout2 = ni6Var.n;
                float[] fArr2 = ni6Var.M;
                ni6.a(frameLayout2, (FrameLayout) this.b, fArr2);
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
                    canvas2.translate(y50.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), y50.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    return;
                }
                return;
            case 13:
                Paint paint9 = (Paint) this.b;
                nt6 nt6Var = (nt6) this.c;
                gl1 gl1Var = nt6Var.r;
                ge0 ge0Var3 = nt6Var.e;
                if (ge0Var3 != null && gl1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (gl1Var.getAlpha() * ge0Var3.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    return;
                }
                return;
            case 14:
                ao6 ao6Var = (ao6) this.b;
                super.onDraw(canvas);
                io ioVar = (io) this.c;
                ioVar.a = this;
                ioVar.f(false, 0.0f);
                float f9 = ioVar.c;
                if (f9 != 0.0f) {
                    if (f9 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (ioVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = cn.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    ao6Var.f(rectF);
                    ao6Var.k(24.0f);
                    ao6Var.h(mr2.p(-1, 20), mr2.p(-1, 50), mr2.p(-1, 50), mr2.p(-1, 70));
                    ao6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    return;
                }
                return;
            case 15:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(cn.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, cn.M(10.0f), paint10);
                mv8 mv8Var = (mv8) this.c;
                mv8Var.setBounds(0, 0, cn.M(10.0f), cn.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - cn.M(10.0f)) / 2.0f, (getHeight() - cn.M(10.0f)) / 2.0f);
                mv8Var.draw(canvas2);
                canvas2.restore();
                return;
            case 16:
                if (!((xia) this.c).U0) {
                    dispatchDraw(canvas);
                    return;
                } else {
                    canvas2.drawColor(d7c.u0(d7c.A8, (z6c) this.b));
                    return;
                }
            case 17:
                float width3 = getWidth() / 2.0f;
                float height2 = getHeight() / 2.0f;
                canvas2.drawCircle(width3, height2, cn.M(10.5f), (Paint) this.b);
                float M2 = width3 - cn.M(0.9f);
                float M3 = height2 - cn.M(0.9f);
                float M4 = cn.M(3.1f);
                Paint paint11 = (Paint) this.c;
                canvas2.drawCircle(M2, M3, M4, paint11);
                float f10 = M4 * 0.70710677f;
                canvas2.drawLine(M2 + f10 + cn.M(0.5f), M3 + f10 + cn.M(0.5f), width3 + cn.M(3.6f), height2 + cn.M(3.6f), paint11);
                return;
            case 18:
                y9c y9cVar = (y9c) this.c;
                int currentItem = y9cVar.o0.getCurrentItem();
                Paint paint12 = (Paint) this.b;
                int i4 = d7c.mf;
                if (y9cVar.d) {
                    themedColor = d7c.D0(i4);
                } else {
                    themedColor = y9cVar.getThemedColor(i4);
                }
                paint12.setColor(themedColor);
                while (i2 < 2) {
                    if (i2 == currentItem) {
                        i = 255;
                    } else {
                        i = 127;
                    }
                    paint12.setAlpha(i);
                    canvas2.drawCircle(cn.M((i2 * 15) + 3), cn.M(4.0f), cn.M(3.0f), paint12);
                    i2++;
                }
                return;
            case 19:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                add addVar = ((edd) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (addVar != null) {
                    addVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(red.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 15:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824));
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
                wn0 wn0Var = (wn0) this.b;
                cb1 cb1Var = wn0Var.d;
                if (wn0Var.g != null && cb1Var.getMeasuredHeight() != 0 && cb1Var.getMeasuredWidth() != 0) {
                    wn0Var.a();
                    wn0Var.q = cb1Var.getMeasuredHeight();
                    wn0Var.r = cb1Var.getMeasuredWidth();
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
                View view = ((wx1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 7:
                super.setAlpha(f);
                ((bn5) this.c).d.setAlpha(f);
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
                ((bn5) this.c).d.setScaleX(f);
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
                ((bn5) this.c).d.setScaleY(f);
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
                ((bn5) this.c).d.setTranslationY(f);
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
                View view = ((wx1) this.c).fragmentView;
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
                if (((k3a) this.b) == drawable || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 15:
                if (drawable == ((mv8) this.c) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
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
    public final void u0(float f, int i) {
    }

    public cb1(Context context, dx5 dx5Var) {
        super(context);
        this.a = (byte) 10;
        this.c = new ep0(0, this, k93.h, 380L, true);
        this.b = dx5Var;
    }

    public cb1(Activity activity) {
        super(activity);
        this.a = (byte) 15;
        Paint paint = new Paint(1);
        this.b = paint;
        mv8 mv8Var = new mv8(10);
        this.c = mv8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        mv8Var.setCallback(this);
        mv8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public cb1(os2 os2Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = os2Var;
        this.b = new Paint(1);
    }

    public cb1(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public cb1(bn5 bn5Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = bn5Var;
        this.b = new Paint(1);
    }

    public cb1(Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = new Paint(2);
    }

    public cb1(edd eddVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = eddVar;
    }

    public cb1(y9c y9cVar, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = y9cVar;
        this.b = new Paint(1);
    }

    public cb1(jm8 jm8Var, Context context) {
        super(context);
        this.a = (byte) 14;
        this.b = new ao6();
        this.c = new io(250L, k93.f);
    }

    public cb1(wx1 wx1Var, Context context, View view, z6c z6cVar) {
        super(context);
        this.a = (byte) 2;
        this.c = wx1Var;
        wn0 wn0Var = new wn0(view, this, z6cVar);
        this.b = wn0Var;
        wn0Var.p = false;
        wn0Var.n = true;
    }
}
