package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PhotoViewer;
public final class fq0 extends FrameLayout {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public fq0(ab1 ab1Var, Context context, lp4 lp4Var) {
        super(context);
        addView(lp4Var, euh.c(-1.0f, -1));
        this.d = lp4Var;
        ?? imageView = new ImageView(context);
        this.e = imageView;
        imageView.f(2131624329, 110, 110, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, euh.d(110, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        imageView.setOnClickListener(new p81(this, (byte) 3));
        TextView textView = new TextView(context);
        this.b = textView;
        nu8.y(textView, yle.A6, null, null, 2131748305);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        addView(textView, euh.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = fj6.a0(null, null, 2131748304, Integer.valueOf(ab1Var.getMessagesController().r4.O3.f()));
        if (nm.S1() && !nm.R1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        ane.X(textView2, yle.W6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView2, euh.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        lp4Var.setAlpha(0.0f);
        imageView.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new q8((byte) 19));
    }

    public final void a(boolean z) {
        int i;
        float f;
        float f2;
        ImageView imageView = (ImageView) this.c;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        TextView textView = (TextView) this.b;
        boolean z2 = fj6.a0;
        if (!z2 && z) {
            f = 53.0f;
        } else {
            f = 22.0f;
        }
        if (z2 && z) {
            f2 = 53.0f;
        } else {
            f2 = 22.0f;
        }
        textView.setLayoutParams(euh.d(-1, -2.0f, 55, f, 14.0f, f2, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((lc9) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((lp4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        lc9 lc9Var = (lc9) this.e;
        lc9Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((lp4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        lc9Var.d();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint e;
        float globalXOffset;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        float globalXOffset2;
        byte b = this.a;
        int i = 0;
        boolean z = false;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                ule uleVar = (ule) obj2;
                Paint paint = (Paint) obj3;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (limitPreviewView.T) {
                    if (!limitPreviewView.g0 && !limitPreviewView.V) {
                        paint.setColor(yle.u0(yle.Y6, uleVar));
                    } else {
                        paint.setColor(yle.u0(yle.c6, uleVar));
                    }
                } else {
                    paint.setColor(yle.u0(yle.U6, uleVar));
                }
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), ((hq0) ((ag0) limitPreviewView.i0).b).D0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint);
                }
                canvas.save();
                if (!limitPreviewView.T) {
                    canvas.clipRect(limitPreviewView.n, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                if (limitPreviewView.V) {
                    e = limitPreviewView.O;
                } else if (limitPreviewView.e()) {
                    e = (Paint) obj;
                } else {
                    e = hv8.d().e();
                }
                ViewGroup viewGroup = limitPreviewView.H;
                if (viewGroup != null) {
                    gv8 gv8Var = limitPreviewView.I;
                    if (gv8Var != null) {
                        e = gv8Var.f;
                        gv8Var.a();
                        Matrix matrix = gv8Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, limitPreviewView.c / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, -limitPreviewView.J);
                        gv8Var.d.setLocalMatrix(matrix);
                    } else {
                        float f = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f += view.getY();
                        }
                        hv8 d = hv8.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f, measuredWidth, measuredHeight);
                    }
                } else {
                    hv8 d2 = hv8.d();
                    int measuredWidth2 = limitPreviewView.getMeasuredWidth();
                    int measuredHeight2 = limitPreviewView.getMeasuredHeight();
                    globalXOffset = limitPreviewView.getGlobalXOffset();
                    d2.f(globalXOffset - getLeft(), -getTop(), measuredWidth2, measuredHeight2);
                }
                int alpha = e.getAlpha();
                if (limitPreviewView.c0 && (valueAnimator2 = limitPreviewView.m0) != null) {
                    e.setAlpha((int) ((1.0f - ((Float) valueAnimator2.getAnimatedValue()).floatValue()) * alpha));
                } else if (limitPreviewView.b0 && (valueAnimator = limitPreviewView.m0) != null) {
                    e.setAlpha((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * alpha));
                }
                if (limitPreviewView.T) {
                    if (!limitPreviewView.P && !limitPreviewView.Q) {
                        nm.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    } else {
                        nm.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(nm.P, nm.M(6.0f), nm.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.I == null && limitPreviewView.h0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                Paint paint2 = (Paint) obj;
                paint2.setColor(yle.u0(yle.rj, (ule) obj2));
                bwa bwaVar = ((fb6) this.e).d;
                canvas.drawLine(nm.M(18.0f), getHeight() / 2.0f, bwaVar.getLeft() - nm.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(nm.M(20.0f) + bwaVar.getRight(), getHeight() / 2.0f, getWidth() - nm.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = nm.P;
                int top = bwaVar.getTop();
                rectF2.set(bwaVar.getLeft() - nm.M(15.0f), ((bwaVar.getBottom() + top) - nm.M(30.0f)) / 2.0f, nm.M(15.0f) + bwaVar.getRight(), (nm.M(30.0f) + (bwaVar.getBottom() + bwaVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                gv8 gv8Var2 = (gv8) obj3;
                gv8Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, nm.M(15.0f), nm.M(15.0f), gv8Var2.f);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 6:
                LinearGradient linearGradient = (LinearGradient) obj;
                Matrix matrix2 = (Matrix) obj2;
                Paint paint3 = (Paint) obj3;
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (!photoViewer.U4) {
                    if (photoViewer.r0.getVisibility() == 0) {
                        i = getMeasuredHeight() - nm.M(48.0f);
                    }
                    int i2 = photoViewer.g2;
                    if (i2 != 0 && i2 != 2 && i2 != -1) {
                        paint3.setShader(null);
                        paint3.setColor(2130706432);
                    } else {
                        matrix2.reset();
                        matrix2.postTranslate(0.0f, i);
                        matrix2.postScale(1.0f, Math.min(nm.M(40.0f), getMeasuredHeight() - i) / 16.0f);
                        linearGradient.setLocalMatrix(matrix2);
                        paint3.setShader(linearGradient);
                    }
                    canvas.drawRect(0.0f, i, getMeasuredWidth(), getMeasuredHeight(), paint3);
                }
                super.dispatchDraw(canvas);
                return;
            case 7:
            case 8:
            default:
                super.dispatchDraw(canvas);
                return;
            case 9:
                Paint paint4 = (Paint) obj3;
                paint4.setColor(yle.u0(yle.b5, (ule) obj2));
                ejb ejbVar = (ejb) this.e;
                float max = Math.max(0.0f, ejbVar.z0());
                sn snVar = (sn) obj;
                if (max < nm.m) {
                    z = true;
                }
                float V1 = nm.V1(max, 0.0f, snVar.e(z));
                RectF rectF3 = nm.P;
                rectF3.set(ejbVar.v0, V1, getWidth() - ejbVar.v0, nm.M(14.0f) + getHeight());
                float M = (1.0f - snVar.c) * nm.M(14.0f);
                canvas.drawRoundRect(rectF3, M, M, paint4);
                ejbVar.p1.setTranslationY(Math.max(nm.M(8.0f) + nm.m, nm.M(14.0f) + V1));
                canvas.save();
                canvas.clipRect(ejbVar.v0, nm.M(14.0f) + nm.m, getWidth() - ejbVar.v0, getHeight());
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 9:
                float y = motionEvent.getY();
                ejb ejbVar = (ejb) this.e;
                if (y < ejbVar.z0()) {
                    ejbVar.dismiss();
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.drawRoundRect(rectF, nm.M(10.0f), nm.M(10.0f), ((hq0) this.e).D0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
                invalidate();
                super.draw(canvas);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 2:
                ule uleVar = (ule) this.d;
                a95 a95Var = (a95) this.b;
                a95 a95Var2 = (a95) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                o03 o03Var = (o03) this.e;
                int i = (int) o03Var.R1.f;
                if (view == o03Var.b2 && i > 0) {
                    a95Var2.setBounds(0, nm.M(40.0f), getWidth(), nm.M(48.0f));
                    int i2 = yle.b5;
                    a95Var2.b(yle.u0(i2, uleVar));
                    a95Var2.draw(canvas);
                    int M = nm.M(48.0f) + i;
                    a95Var.setBounds(0, M - nm.M(8.0f), getWidth(), M);
                    a95Var.b(yle.u0(i2, uleVar));
                    a95Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = yle.A6;
        cl4 cl4Var = (cl4) this.e;
        int u0 = yle.u0(i, cl4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(u0);
        int i2 = yle.s6;
        ule uleVar = cl4Var.a;
        ((TextView) this.d).setTextColor(yle.u0(i2, uleVar));
        setBackground(yle.d0(yle.u0(yle.c6, uleVar), 2, -1));
    }

    @Override
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 1:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = 0;
        switch (this.a) {
            case 4:
                if (getChildCount() == 2) {
                    View childAt = getChildAt(0);
                    View childAt2 = getChildAt(1);
                    int measuredWidth = childAt.getMeasuredWidth();
                    int i6 = i4 - i2;
                    childAt.layout(0, 0, measuredWidth, i6);
                    childAt2.layout(measuredWidth, 0, i3 - i, i6);
                    return;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 6:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (photoViewer.L0.getVisibility() != 8) {
                    if (photoViewer.W0.getVisibility() == 0) {
                        i5 = nm.M(63.0f);
                    }
                    int measuredWidth2 = (((i3 - i) - i5) - photoViewer.L0.getMeasuredWidth()) / 2;
                    mme mmeVar = photoViewer.L0;
                    mmeVar.layout(measuredWidth2, mmeVar.getTop(), photoViewer.L0.getMeasuredWidth() + measuredWidth2, photoViewer.L0.getMeasuredHeight() + photoViewer.L0.getTop());
                    return;
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float measuredWidth;
        boolean z;
        int i4 = 0;
        int i5 = 0;
        boolean z2 = false;
        switch (this.a) {
            case 4:
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                vo voVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                mm3 mm3Var = limitPreviewView.k0;
                mm3 mm3Var2 = limitPreviewView.j0;
                if (getChildCount() == 2) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    mm3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    int measuredWidth2 = mm3Var2.getMeasuredWidth();
                    int measuredWidth3 = limitPreviewView.R.getMeasuredWidth() + nm.M(24.0f);
                    if (textView.getVisibility() == 0) {
                        i3 = textView.getMeasuredWidth() + nm.M(24.0f);
                    } else {
                        i3 = 0;
                    }
                    int max = Math.max(measuredWidth2, measuredWidth3 + i3);
                    mm3Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    if (limitPreviewView.T) {
                        float f = limitPreviewView.a;
                        float f2 = 0.0f;
                        if (f == 0.0f) {
                            limitPreviewView.n = 0;
                            if (!limitPreviewView.b0 && !limitPreviewView.c0) {
                                if (!limitPreviewView.P && !limitPreviewView.e()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                limitPreviewView.setPremiumCountColor(z);
                                if (limitPreviewView.e()) {
                                    limitPreviewView.setDefaultTextColor(true);
                                } else {
                                    limitPreviewView.setDefaultTextColor(false);
                                }
                            }
                        } else if (f < 1.0f) {
                            if (limitPreviewView.P) {
                                measuredWidth = 0.0f;
                            } else {
                                measuredWidth = mm3Var2.getMeasuredWidth() - nm.M(8.0f);
                            }
                            if (!limitPreviewView.P) {
                                f2 = mm3Var.getMeasuredWidth() - nm.M(8.0f);
                            }
                            limitPreviewView.n = (int) ((((size - measuredWidth) - f2) * limitPreviewView.a) + measuredWidth);
                            if (!limitPreviewView.b0 && !limitPreviewView.c0) {
                                if (limitPreviewView.P || limitPreviewView.e()) {
                                    z2 = true;
                                }
                                limitPreviewView.setPremiumCountColor(z2);
                                limitPreviewView.setDefaultTextColor(true);
                            }
                        } else {
                            limitPreviewView.n = size;
                            if (!limitPreviewView.b0 && !limitPreviewView.c0) {
                                limitPreviewView.setPremiumCountColor(true);
                                limitPreviewView.setDefaultTextColor(true);
                            }
                        }
                    } else {
                        int measuredWidth4 = mm3Var.getMeasuredWidth();
                        int measuredWidth5 = limitPreviewView.S.getMeasuredWidth() + nm.M(24.0f);
                        if (voVar.getVisibility() == 0) {
                            i4 = nm.M(24.0f) + voVar.getMeasuredWidth();
                        }
                        int i6 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(measuredWidth4, measuredWidth5 + i4), max);
                        limitPreviewView.n = i6;
                        mm3Var2.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                        mm3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    }
                    setMeasuredDimension(size, size2);
                    return;
                }
                super.onMeasure(i, i2);
                return;
            case 5:
            case 7:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) photoViewer.L0.getLayoutParams();
                if (photoViewer.W0.getVisibility() == 0) {
                    i5 = nm.M(63.0f);
                }
                layoutParams.rightMargin = i5;
                super.onMeasure(i, i2);
                return;
            case 8:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 6:
                super.setAlpha(f);
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                FrameLayout frameLayout = photoViewer.f8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.f8.setAlpha(f);
                }
                ql8 ql8Var = photoViewer.Y1;
                if (ql8Var != null && ql8Var.getVisibility() != 8) {
                    photoViewer.Y1.setAlpha(photoViewer.M7[0] * f);
                }
                rl8 rl8Var = photoViewer.Z1;
                if (rl8Var != null && rl8Var.getVisibility() != 8) {
                    photoViewer.Z1.setAlpha(f * photoViewer.N7[0]);
                    return;
                }
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 6:
                super.setTranslationY(f);
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                FrameLayout frameLayout = photoViewer.f8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.f8.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                }
                tx5 tx5Var = photoViewer.b2;
                if (tx5Var != null) {
                    tx5Var.setTranslationY(f);
                }
                TextView textView = photoViewer.h8;
                if (textView != null && textView.getVisibility() != 8) {
                    photoViewer.h8.setTranslationY(f);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        int i2;
        switch (this.a) {
            case 6:
                super.setVisibility(i);
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                FrameLayout frameLayout = photoViewer.f8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    FrameLayout frameLayout2 = photoViewer.f8;
                    if (i == 0) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    frameLayout2.setVisibility(i2);
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public fq0(LimitPreviewView limitPreviewView, Context context, ule uleVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = uleVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public fq0(Activity activity, gkf gkfVar) {
        super(activity);
        this.d = new yc9[5];
        setWillNotDraw(false);
        p8a p8aVar = new p8a(activity, gkfVar);
        this.c = p8aVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        p8aVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((yc9[]) this.d)[i] = new yc9(activity);
            ((yc9[]) this.d)[i].setAllStarsProvider(new o79(this, (byte) 3));
            yc9 yc9Var = ((yc9[]) this.d)[i];
            yc9Var.d = new ve8(this, activity, (byte) 24);
            yc9Var.f = i;
            ((FrameLayout) this.b).addView(yc9Var, euh.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((p8a) this.c, euh.d(300, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, euh.d(201, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    public fq0(o03 o03Var, ule uleVar, Context context) {
        super(context);
        this.e = o03Var;
        this.d = uleVar;
        this.c = new a95(2);
        this.b = new a95(8);
    }

    public fq0(Context context, ule uleVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        nu8.w(textView, 1, 20.0f);
        textView.setGravity(fj6.a0 ? 5 : 3);
        ane.X(textView, yle.d5, uleVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ff0 ff0Var = new ff0(false);
        this.d = ff0Var;
        imageView.setImageDrawable(ff0Var);
        ff0Var.a(-1);
        addView(imageView, euh.d(24, 24.0f, (fj6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new xs8(this, (byte) 14));
        a(true);
        setMinimumHeight(nm.M(56.0f));
    }

    public fq0(hq0 hq0Var, Context context) {
        super(context);
        this.e = hq0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, euh.e(-2, -2, 1));
        addView(textView, euh.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        setMinimumWidth(nm.M(100.0f));
        int M = nm.M(10.0f);
        int p = so2.p(-16777216, 80);
        setBackground(yle.h0(M, M, M, M, 0, p, p));
    }

    public fq0(cl4 cl4Var, Context context) {
        super(context);
        this.e = cl4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232231);
        addView(imageView, euh.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(nm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(fj6.M0(2131750624, null));
        linearLayout.addView(textView, euh.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(fj6.M0(2131750617, null));
        linearLayout.addView(textView2, euh.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, euh.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(fj6.M0(2131750624, null) + ", " + fj6.M0(2131750617, null));
        setOnClickListener(new uh3(this, (byte) 17));
        e();
    }

    public fq0(fb6 fb6Var, Context context, ule uleVar) {
        super(context);
        this.e = fb6Var;
        this.d = uleVar;
        this.c = new gv8(yle.uk, yle.vk, -1, -1, uleVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    public fq0(ejb ejbVar, Context context, ule uleVar) {
        super(context);
        this.e = ejbVar;
        this.d = uleVar;
        this.c = new Paint(1);
        this.b = new sn(this, 0L, 350L, i63.h);
    }

    public fq0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
