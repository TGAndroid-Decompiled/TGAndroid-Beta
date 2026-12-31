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
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class i91 extends View implements ka4 {
    public final byte a;
    public Object b;
    public Object c;

    public i91(ug6 ug6Var, Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = getContext().getResources().getDrawable(2131231661).mutate();
        nd0 nd0Var = new nd0((wue) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        nd0Var.p(ug6Var.getUserConfig().f());
        imageReceiver.S(ug6Var.getUserConfig().f(), nd0Var, null);
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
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
        rm0 rm0Var = (rm0) this.b;
        if (rm0Var.t) {
            if ((rm0Var.m == 1.0f || !rm0Var.p) && rm0Var.n && rm0Var.d.getAlpha() == 1.0f && getVisibility() == 0) {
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
                dc5 dc5Var = (dc5) this.c;
                l43 l43Var = dc5Var.g0;
                float measuredWidth = (1.0f - l43Var.g) * dc5Var.h0.getMeasuredWidth();
                canvas.save();
                rq9 rq9Var = (rq9) this.b;
                rq9Var.setBounds(0, 0, pm.M(50.0f) + ((int) ((dc5Var.i0.getMeasuredWidth() * l43Var.g) + measuredWidth)), getMeasuredHeight());
                rq9Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 10:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((fo5) this.b)).o(canvas, 255, 0);
                return;
            case 13:
                Drawable drawable = (Drawable) this.b;
                drawable.setBounds(0, 0, pm.M(62.0f), pm.M(85.0f));
                drawable.draw(canvas);
                ImageReceiver imageReceiver = (ImageReceiver) this.c;
                imageReceiver.o0(pm.M(62.0f));
                imageReceiver.g0(pm.M(6.0f), pm.M(6.0f), pm.M(50.0f), pm.M(50.0f));
                imageReceiver.g(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void drawableStateChanged() {
        switch (this.a) {
            case 8:
                super.drawableStateChanged();
                ((rq9) this.b).setState(getDrawableState());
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
                ((rq9) this.b).jumpToCurrentState();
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
        i91 i91Var;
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
                    canvas2.drawText(((String[]) this.b)[i2], (width / 2.0f) + (i2 * width) + paddingLeft, ((getMeasuredHeight() - pm.M(2.0f)) / 2.0f) + pm.M(5.0f), ((q91) this.c).f);
                    i2++;
                }
                return;
            case 1:
                Paint paint = (Paint) this.b;
                ej1 ej1Var = (ej1) this.c;
                jd0 jd0Var = ej1Var.e;
                if (jd0Var != null && jd0Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (ej1Var.r.getAlpha() * ej1Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                    return;
                }
                return;
            case 2:
                rm0 rm0Var = (rm0) this.b;
                Paint paint2 = rm0Var.x;
                wue wueVar = rm0Var.y;
                Paint paint3 = rm0Var.w;
                boolean z = rm0Var.b;
                View view2 = rm0Var.c;
                i91 i91Var2 = rm0Var.d;
                if (i91Var2 != null) {
                    if (i91Var2.getMeasuredHeight() != 0 || i91Var2.getMeasuredWidth() != 0) {
                        if (z && !rm0Var.t && !rm0Var.p) {
                            rm0Var.a();
                            rm0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = rm0Var.g;
                        if ((bitmapArr2 != null || rm0Var.o) && rm0Var.p) {
                            boolean z2 = rm0Var.n;
                            f = 255.0f;
                            float f3 = rm0Var.m;
                            if (z2) {
                                if (f3 != 1.0f) {
                                    float f4 = f3 + 0.09f;
                                    rm0Var.m = f4;
                                    if (f4 > 1.0f) {
                                        rm0Var.m = 1.0f;
                                    }
                                    i91Var2.invalidate();
                                }
                            } else if (f3 != 0.0f) {
                                float f5 = f3 - 0.09f;
                                rm0Var.m = f5;
                                if (f5 < 0.0f) {
                                    rm0Var.m = 0.0f;
                                }
                                i91Var2.invalidate();
                            }
                        } else {
                            f = 255.0f;
                        }
                        if (rm0Var.p) {
                            f2 = rm0Var.m;
                        } else {
                            f2 = 1.0f;
                        }
                        if (bitmapArr2 == null && rm0Var.o) {
                            paint2.setAlpha((int) (f2 * 50.0f));
                            canvas2.drawPaint(paint2);
                            return;
                        }
                        if (f2 == 1.0f) {
                            canvas2.save();
                            view = view2;
                            i91Var = i91Var2;
                            bitmapArr = bitmapArr2;
                        } else {
                            view = view2;
                            bitmapArr = bitmapArr2;
                            i91Var = i91Var2;
                            canvas.saveLayerAlpha(0.0f, 0.0f, i91Var2.getMeasuredWidth(), i91Var2.getMeasuredHeight(), (int) (f2 * f), 31);
                            canvas2 = canvas;
                        }
                        if (bitmapArr != null) {
                            paint3.setAlpha((int) (f2 * f));
                            if (z) {
                                canvas2.translate(0.0f, rm0Var.u);
                            }
                            canvas2.save();
                            canvas2.scale(i91Var.getMeasuredWidth() / bitmapArr[1].getWidth(), i91Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                            canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                            canvas2.restore();
                            canvas2.save();
                            if (!z) {
                                canvas2.translate(0.0f, rm0Var.u);
                            }
                            canvas2.scale(i91Var.getMeasuredWidth() / bitmapArr[0].getWidth(), rm0Var.s / bitmapArr[0].getHeight());
                            canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                            canvas2.restore();
                            rm0Var.t = true;
                            canvas2.drawColor(436207616);
                        }
                        canvas2.restore();
                        if (rm0Var.n && !rm0Var.k) {
                            if (rm0Var.g == null || rm0Var.l) {
                                rm0Var.k = true;
                                rm0Var.l = false;
                                if (rm0Var.e == null) {
                                    rm0Var.e = new Bitmap[2];
                                    rm0Var.j = new Canvas[2];
                                }
                                int i3 = 0;
                                while (i3 < 2) {
                                    if (rm0Var.e[i3] != null && i91Var.getMeasuredWidth() == rm0Var.r && i91Var.getMeasuredHeight() == rm0Var.q) {
                                        rm0Var.e[i3].eraseColor(0);
                                    } else {
                                        int measuredHeight = i91Var.getMeasuredHeight();
                                        int measuredWidth = i91Var.getMeasuredWidth();
                                        int M = pm.M(200.0f) + pm.m;
                                        rm0Var.s = M;
                                        if (i3 == 0) {
                                            measuredHeight = M;
                                        }
                                        try {
                                            rm0Var.e[i3] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                            rm0Var.j[i3] = new Canvas(rm0Var.e[i3]);
                                        } catch (Exception e) {
                                            qe4.g(e, true);
                                            pm.h3(new mz(rm0Var, (byte) 13));
                                            return;
                                        }
                                    }
                                    if (i3 == 1) {
                                        rm0Var.e[i3].eraseColor(ave.u0(ave.X5, wueVar));
                                    }
                                    rm0Var.j[i3].save();
                                    rm0Var.j[i3].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                    Drawable background = view.getBackground();
                                    if (background == null) {
                                        if (wueVar instanceof uu1) {
                                            background = ((uu1) wueVar).m();
                                        } else {
                                            background = ave.r0();
                                        }
                                    }
                                    View view3 = view;
                                    view3.setTag(67108867, Integer.valueOf(i3));
                                    if (i3 == 0) {
                                        rm0Var.j[i3].translate(0.0f, -rm0Var.u);
                                        view3.draw(rm0Var.j[i3]);
                                    }
                                    if (background != null && i3 == 1) {
                                        Rect bounds = background.getBounds();
                                        background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                        background.draw(rm0Var.j[i3]);
                                        background.setBounds(bounds);
                                        view3.draw(rm0Var.j[i3]);
                                    }
                                    view3.setTag(67108867, null);
                                    rm0Var.j[i3].restore();
                                    i3++;
                                    view = view3;
                                }
                                rm0Var.q = i91Var.getMeasuredHeight();
                                rm0Var.r = i91Var.getMeasuredWidth();
                                rm0Var.v.b = i91Var.getMeasuredWidth();
                                rm0Var.v.c = i91Var.getMeasuredHeight();
                                qm0 qm0Var = rm0Var.v;
                                if (qm0Var.b != 0 && qm0Var.c != 0) {
                                    uq3 uq3Var = rm0Var.a;
                                    if (uq3Var == null) {
                                        uq3Var = new uq3("blur_thread_" + rm0Var, true);
                                        rm0Var.a = uq3Var;
                                    }
                                    uq3Var.postRunnable(rm0Var.v);
                                    return;
                                }
                                rm0Var.k = false;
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
                u92 u92Var = (u92) this.c;
                jd0 jd0Var2 = u92Var.e;
                if (jd0Var2 != null && jd0Var2.getImageReceiver().D()) {
                    paint4.setAlpha((int) (u92Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    return;
                }
                return;
            case 4:
                Paint paint5 = (Paint) this.b;
                go2 go2Var = (go2) this.c;
                wf0 wf0Var = go2Var.x;
                if (wf0Var != null && wf0Var.getImageReceiver().D()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (go2Var.x.getImageReceiver().l1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), pm.M(20.0f), pm.M(20.0f), paint5);
                    return;
                }
                return;
            case 5:
                Paint paint6 = (Paint) this.b;
                nu2 nu2Var = (nu2) this.c;
                wf0 wf0Var2 = nu2Var.e;
                if (wf0Var2 != null && wf0Var2.getImageReceiver().D()) {
                    paint6.setAlpha((int) (nu2Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    return;
                }
                return;
            case 6:
                canvas2.drawColor(855638016);
                yg4 yg4Var = (yg4) this.c;
                FrameLayout frameLayout = yg4Var.a;
                float[] fArr = yg4Var.H;
                yg4.a(frameLayout, (FrameLayout) this.b, fArr);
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
                we5 we5Var = (we5) this.c;
                boolean z3 = we5Var.I;
                float f6 = we5Var.J;
                if (z3) {
                    if (f6 != 1.0f) {
                        float f7 = f6 + 0.064f;
                        we5Var.J = f7;
                        if (f7 > 1.0f) {
                            we5Var.J = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f6 != 0.0f) {
                    float f8 = f6 - 0.064f;
                    we5Var.J = f8;
                    if (f8 < 0.0f) {
                        we5Var.J = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(en2.f(we5Var.J, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - pm.M(25.0f), (pm.M(5.0f) * we5Var.J) + pm.M(35.0f), paint7);
                return;
            case 8:
            case 10:
            case 13:
            case 20:
            default:
                super.onDraw(canvas);
                return;
            case 9:
                Paint paint8 = (Paint) this.b;
                qg5 qg5Var = (qg5) this.c;
                if (qg5Var.d != null && qg5Var.n.getVisibility() == 0 && qg5Var.d.getImageReceiver().D()) {
                    paint8.setAlpha((int) (qg5Var.n.getAlpha() * qg5Var.d.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    return;
                }
                return;
            case 11:
                canvas2.drawColor(855638016);
                w86 w86Var = (w86) this.c;
                FrameLayout frameLayout2 = w86Var.n;
                float[] fArr2 = w86Var.M;
                w86.a(frameLayout2, (FrameLayout) this.b, fArr2);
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
                    canvas2.translate(c50.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), c50.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    return;
                }
                return;
            case 14:
                Paint paint9 = (Paint) this.b;
                gk6 gk6Var = (gk6) this.c;
                bj1 bj1Var = gk6Var.r;
                jd0 jd0Var3 = gk6Var.e;
                if (jd0Var3 != null && bj1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (bj1Var.getAlpha() * jd0Var3.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    return;
                }
                return;
            case 15:
                ge6 ge6Var = (ge6) this.b;
                super.onDraw(canvas);
                un unVar = (un) this.c;
                unVar.a = this;
                unVar.f(false, 0.0f);
                float f9 = unVar.c;
                if (f9 != 0.0f) {
                    if (f9 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (unVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = pm.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    ge6Var.e(rectF);
                    ge6Var.j(24.0f);
                    ge6Var.g(en2.p(-1, 20), en2.p(-1, 50), en2.p(-1, 50), en2.p(-1, 70));
                    ge6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    return;
                }
                return;
            case 16:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(pm.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, pm.M(10.0f), paint10);
                vk8 vk8Var = (vk8) this.c;
                vk8Var.setBounds(0, 0, pm.M(10.0f), pm.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - pm.M(10.0f)) / 2.0f, (getHeight() - pm.M(10.0f)) / 2.0f);
                vk8Var.draw(canvas2);
                canvas2.restore();
                return;
            case 17:
                if (!((q5a) this.c).U0) {
                    dispatchDraw(canvas);
                    return;
                } else {
                    canvas2.drawColor(ave.u0(ave.A8, (wue) this.b));
                    return;
                }
            case 18:
                float width3 = getWidth() / 2.0f;
                float height2 = getHeight() / 2.0f;
                canvas2.drawCircle(width3, height2, pm.M(10.5f), (Paint) this.b);
                float M2 = width3 - pm.M(0.9f);
                float M3 = height2 - pm.M(0.9f);
                float M4 = pm.M(3.1f);
                Paint paint11 = (Paint) this.c;
                canvas2.drawCircle(M2, M3, M4, paint11);
                float f10 = M4 * 0.70710677f;
                canvas2.drawLine(M2 + f10 + pm.M(0.5f), M3 + f10 + pm.M(0.5f), width3 + pm.M(3.6f), height2 + pm.M(3.6f), paint11);
                return;
            case 19:
                kxe kxeVar = (kxe) this.c;
                int currentItem = kxeVar.o0.getCurrentItem();
                Paint paint12 = (Paint) this.b;
                int i4 = ave.mf;
                if (kxeVar.d) {
                    themedColor = ave.D0(i4);
                } else {
                    themedColor = kxeVar.getThemedColor(i4);
                }
                paint12.setColor(themedColor);
                while (i2 < 2) {
                    if (i2 == currentItem) {
                        i = 255;
                    } else {
                        i = 127;
                    }
                    paint12.setAlpha(i);
                    canvas2.drawCircle(pm.M((i2 * 15) + 3), pm.M(4.0f), pm.M(3.0f), paint12);
                    i2++;
                }
                return;
            case 21:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                yzf yzfVar = ((c0g) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (yzfVar != null) {
                    yzfVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(p1g.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        float f;
        int M;
        boolean z;
        int i5;
        switch (this.a) {
            case 13:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(85.0f), 1073741824));
                return;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), 1073741824));
                return;
            case 20:
                HashMap hashMap = (HashMap) this.b;
                l6f l6fVar = (l6f) ((i93) this.c).e;
                int size = View.MeasureSpec.getSize(i);
                int M2 = pm.M(64.0f);
                int i6 = 0;
                int i7 = 0;
                for (int i8 = 0; i8 < l6fVar.b.size(); i8++) {
                    if (l6fVar.b.get(i8) != null && ((g6f) l6fVar.b.get(i8)).c != null) {
                        String str = ((g6f) l6fVar.b.get(i8)).c.title;
                        Boolean bool = (Boolean) hashMap.get(str);
                        if (bool == null) {
                            int i9 = 50;
                            if (!rf6.a0) {
                                if (l6fVar.isInPreviewMode()) {
                                    i5 = 11;
                                } else {
                                    i5 = 50;
                                }
                                f = i5 + 4;
                            } else {
                                f = 18.0f;
                            }
                            int M3 = size - pm.M(f);
                            if (!rf6.a0) {
                                M = pm.M(22.0f);
                            } else {
                                if (l6fVar.isInPreviewMode()) {
                                    i9 = 11;
                                }
                                M = pm.M(i9 + 13);
                            }
                            if (ave.y0[0].measureText(str) <= (M3 - M) - ((int) Math.ceil(ave.F0.measureText("00:00")))) {
                                z = true;
                            } else {
                                z = false;
                            }
                            bool = Boolean.valueOf(z);
                            hashMap.put(str, bool);
                        }
                        if (!bool.booleanValue()) {
                            i4 = 20;
                        } else {
                            i4 = 0;
                        }
                        int M4 = pm.M(i4 + 64);
                        if (((g6f) l6fVar.b.get(i8)).c.id == 1) {
                            M2 = M4;
                        }
                        if (((g6f) l6fVar.b.get(i8)).c.hidden) {
                            i6++;
                        }
                        i7 += M4;
                    }
                }
                if (i6 > 0) {
                    i3 = (((l6fVar.R.getMeasuredHeight() - l6fVar.R.getPaddingTop()) - l6fVar.R.getPaddingBottom()) - i7) + M2;
                } else {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3), 1073741824));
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
                rm0 rm0Var = (rm0) this.b;
                i91 i91Var = rm0Var.d;
                if (rm0Var.g != null && i91Var.getMeasuredHeight() != 0 && i91Var.getMeasuredWidth() != 0) {
                    rm0Var.a();
                    rm0Var.q = i91Var.getMeasuredHeight();
                    rm0Var.r = i91Var.getMeasuredWidth();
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
                View view = ((wu1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 7:
                super.setAlpha(f);
                ((we5) this.c).d.setAlpha(f);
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
                ((we5) this.c).d.setScaleX(f);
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
                ((we5) this.c).d.setScaleY(f);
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
                ((we5) this.c).d.setTranslationY(f);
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
                View view = ((wu1) this.c).fragmentView;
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
                if (((rq9) this.b) == drawable || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 16:
                if (drawable == ((vk8) this.c) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void G0(float f, int i) {
    }

    public i91(Context context, fo5 fo5Var) {
        super(context);
        this.a = (byte) 10;
        this.c = new zn0(0, this, t43.h, 380L, true);
        this.b = fo5Var;
    }

    public i91(Activity activity) {
        super(activity);
        this.a = (byte) 16;
        Paint paint = new Paint(1);
        this.b = paint;
        vk8 vk8Var = new vk8(10);
        this.c = vk8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        vk8Var.setCallback(this);
        vk8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public i91(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public i91(go2 go2Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = go2Var;
        this.b = new Paint(1);
    }

    public i91(Context context, int i) {
        super(context);
        this.a = (byte) 18;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(ave.q1(0.13f, i));
        paint2.setColor(i);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(pm.M(1.33f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    public i91(we5 we5Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = we5Var;
        this.b = new Paint(1);
    }

    public i91(Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = new Paint(2);
    }

    public i91(c0g c0gVar, Context context) {
        super(context);
        this.a = (byte) 21;
        this.c = c0gVar;
    }

    public i91(kxe kxeVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = kxeVar;
        this.b = new Paint(1);
    }

    public i91(i93 i93Var, Activity activity) {
        super(activity);
        this.a = (byte) 20;
        this.c = i93Var;
        this.b = new HashMap();
    }

    public i91(xb8 xb8Var, Context context) {
        super(context);
        this.a = (byte) 15;
        this.b = new ge6();
        this.c = new un(250L, t43.f);
    }

    public i91(wu1 wu1Var, Context context, View view, wue wueVar) {
        super(context);
        this.a = (byte) 2;
        this.c = wu1Var;
        rm0 rm0Var = new rm0(view, this, wueVar);
        this.b = rm0Var;
        rm0Var.p = false;
        rm0Var.n = true;
    }
}
