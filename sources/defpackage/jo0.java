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
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PhotoViewer;
public final class jo0 extends FrameLayout {
    public final byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public jo0(k91 k91Var, Context context, ul4 ul4Var) {
        super(context);
        addView(ul4Var, rwe.c(-1.0f, -1));
        this.d = ul4Var;
        ?? imageView = new ImageView(context);
        this.e = imageView;
        imageView.f(2131624314, 110, 110, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, rwe.d(110, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        imageView.setOnClickListener(new t81(this, (byte) 1));
        TextView textView = new TextView(context);
        this.b = textView;
        tn8.x(textView, xrb.G6, null, null, 2131748445);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        addView(textView, rwe.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = xd6.a0(null, null, 2131748444, Integer.valueOf(k91Var.getMessagesController().l4.F3.f()));
        if (hl.P1() && !hl.O1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        vsb.X(textView2, xrb.c7, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(hl.M(2.0f), 1.0f);
        addView(textView2, rwe.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        ul4Var.setAlpha(0.0f);
        imageView.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new p8((byte) 20));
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
        boolean z2 = xd6.a0;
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
        textView.setLayoutParams(rwe.d(-1, -2.0f, 55, f, 14.0f, f2, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((s59) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((ul4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        s59 s59Var = (s59) this.e;
        s59Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((ul4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        s59Var.d();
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
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 4:
                trb trbVar = (trb) obj3;
                Paint paint = (Paint) obj;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (limitPreviewView.Q) {
                    if (!limitPreviewView.d0 && !limitPreviewView.S) {
                        paint.setColor(xrb.v0(xrb.e7, trbVar));
                    } else {
                        paint.setColor(xrb.v0(xrb.i6, trbVar));
                    }
                } else {
                    paint.setColor(xrb.v0(xrb.a7, trbVar));
                }
                RectF rectF = hl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), ((lo0) ((tg0) limitPreviewView.f0).b).u0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), paint);
                }
                canvas.save();
                if (!limitPreviewView.Q) {
                    canvas.clipRect(limitPreviewView.n, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                if (limitPreviewView.S) {
                    e = limitPreviewView.L;
                } else if (limitPreviewView.e()) {
                    e = (Paint) obj2;
                } else {
                    e = mo8.d().e();
                }
                ViewGroup viewGroup = limitPreviewView.E;
                if (viewGroup != null) {
                    lo8 lo8Var = limitPreviewView.F;
                    if (lo8Var != null) {
                        e = lo8Var.f;
                        lo8Var.a();
                        Matrix matrix = lo8Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, limitPreviewView.c / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, -limitPreviewView.G);
                        lo8Var.d.setLocalMatrix(matrix);
                    } else {
                        float f = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f += view.getY();
                        }
                        mo8 d = mo8.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f, measuredWidth, measuredHeight);
                    }
                } else {
                    mo8 d2 = mo8.d();
                    int measuredWidth2 = limitPreviewView.getMeasuredWidth();
                    int measuredHeight2 = limitPreviewView.getMeasuredHeight();
                    globalXOffset = limitPreviewView.getGlobalXOffset();
                    d2.f(globalXOffset - getLeft(), -getTop(), measuredWidth2, measuredHeight2);
                }
                int alpha = e.getAlpha();
                if (limitPreviewView.W && (valueAnimator2 = limitPreviewView.j0) != null) {
                    e.setAlpha((int) ((1.0f - ((Float) valueAnimator2.getAnimatedValue()).floatValue()) * alpha));
                } else if (limitPreviewView.V && (valueAnimator = limitPreviewView.j0) != null) {
                    e.setAlpha((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * alpha));
                }
                if (limitPreviewView.Q) {
                    if (!limitPreviewView.M && !limitPreviewView.N) {
                        hl.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    } else {
                        hl.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(hl.P, hl.M(6.0f), hl.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.F == null && limitPreviewView.e0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(xrb.v0(xrb.zj, (trb) obj3));
                xpa xpaVar = ((n66) this.e).d;
                canvas.drawLine(hl.M(18.0f), getHeight() / 2.0f, xpaVar.getLeft() - hl.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(hl.M(20.0f) + xpaVar.getRight(), getHeight() / 2.0f, getWidth() - hl.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = hl.P;
                int top = xpaVar.getTop();
                rectF2.set(xpaVar.getLeft() - hl.M(15.0f), ((xpaVar.getBottom() + top) - hl.M(30.0f)) / 2.0f, hl.M(15.0f) + xpaVar.getRight(), (hl.M(30.0f) + (xpaVar.getBottom() + xpaVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                lo8 lo8Var2 = (lo8) obj;
                lo8Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, hl.M(15.0f), hl.M(15.0f), lo8Var2.f);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 6:
                LinearGradient linearGradient = (LinearGradient) obj2;
                Matrix matrix2 = (Matrix) obj3;
                Paint paint3 = (Paint) obj;
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (!photoViewer.R4) {
                    if (photoViewer.o0.getVisibility() == 0) {
                        i = getMeasuredHeight() - hl.M(48.0f);
                    }
                    int i2 = photoViewer.d2;
                    if (i2 != 0 && i2 != 2 && i2 != -1) {
                        paint3.setShader(null);
                        paint3.setColor(2130706432);
                    } else {
                        matrix2.reset();
                        matrix2.postTranslate(0.0f, i);
                        matrix2.postScale(1.0f, Math.min(hl.M(40.0f), getMeasuredHeight() - i) / 16.0f);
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
                Paint paint5 = (Paint) obj2;
                RectF rectF3 = hl.P;
                rectF3.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float M = hl.M(8.0f);
                Paint paint6 = (Paint) obj;
                paint6.setColor(0);
                float O = hl.O(1.0f);
                float O2 = hl.O(0.33f);
                nub nubVar = (nub) this.e;
                paint6.setShadowLayer(O, 0.0f, O2, fn2.o(-16777216, (int) (nubVar.T1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF3, M, M, paint6);
                dub dubVar = nubVar.z0;
                otb otbVar = nubVar.a;
                xrb.s(this, dubVar, otbVar);
                Paint d3 = otbVar.d("paintChatActionBackground");
                int alpha2 = d3.getAlpha();
                d3.setAlpha((int) (nubVar.T1.getAlpha() * alpha2));
                canvas.drawRoundRect(rectF3, M, M, d3);
                d3.setAlpha(alpha2);
                if (nubVar.O1) {
                    float f2 = nubVar.p1;
                    if (f2 > 0.0f) {
                        paint4.setColor(fn2.o(-16777216, (int) (f2 * 255.0f * nubVar.q1)));
                        canvas.drawRoundRect(rectF3, M, M, paint4);
                    }
                }
                paint5.setColor(520093695);
                paint5.setAlpha((int) (nubVar.T1.getAlpha() * 30.0f));
                canvas.drawRoundRect(rectF3, M, M, paint5);
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.drawRoundRect(rectF, hl.M(10.0f), hl.M(10.0f), ((lo0) this.e).u0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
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
                trb trbVar = (trb) this.d;
                f35 f35Var = (f35) this.b;
                f35 f35Var2 = (f35) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                cz2 cz2Var = (cz2) this.e;
                int i = (int) cz2Var.S1.f;
                if (view == cz2Var.c2 && i > 0) {
                    f35Var2.setBounds(0, hl.M(40.0f), getWidth(), hl.M(48.0f));
                    int i2 = xrb.h5;
                    f35Var2.b(xrb.v0(i2, trbVar));
                    f35Var2.draw(canvas);
                    int M = hl.M(48.0f) + i;
                    f35Var.setBounds(0, M - hl.M(8.0f), getWidth(), M);
                    f35Var.b(xrb.v0(i2, trbVar));
                    f35Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = xrb.G6;
        ih4 ih4Var = (ih4) this.e;
        int v0 = xrb.v0(i, ih4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(v0);
        int i2 = xrb.y6;
        trb trbVar = ih4Var.a;
        ((TextView) this.d).setTextColor(xrb.v0(i2, trbVar));
        setBackground(xrb.f0(xrb.v0(xrb.i6, trbVar), 2, -1));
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
                if (photoViewer.I0.getVisibility() != 8) {
                    if (photoViewer.T0.getVisibility() == 0) {
                        i5 = hl.M(63.0f);
                    }
                    int measuredWidth2 = (((i3 - i) - i5) - photoViewer.I0.getMeasuredWidth()) / 2;
                    lsb lsbVar = photoViewer.I0;
                    lsbVar.layout(measuredWidth2, lsbVar.getTop(), photoViewer.I0.getMeasuredWidth() + measuredWidth2, photoViewer.I0.getMeasuredHeight() + photoViewer.I0.getTop());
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
                in inVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                rj3 rj3Var = limitPreviewView.h0;
                rj3 rj3Var2 = limitPreviewView.g0;
                if (getChildCount() == 2) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    rj3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    int measuredWidth2 = rj3Var2.getMeasuredWidth();
                    int measuredWidth3 = limitPreviewView.O.getMeasuredWidth() + hl.M(24.0f);
                    if (textView.getVisibility() == 0) {
                        i3 = textView.getMeasuredWidth() + hl.M(24.0f);
                    } else {
                        i3 = 0;
                    }
                    int max = Math.max(measuredWidth2, measuredWidth3 + i3);
                    rj3Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    if (limitPreviewView.Q) {
                        float f = limitPreviewView.a;
                        float f2 = 0.0f;
                        if (f == 0.0f) {
                            limitPreviewView.n = 0;
                            if (!limitPreviewView.V && !limitPreviewView.W) {
                                if (!limitPreviewView.M && !limitPreviewView.e()) {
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
                            if (limitPreviewView.M) {
                                measuredWidth = 0.0f;
                            } else {
                                measuredWidth = rj3Var2.getMeasuredWidth() - hl.M(8.0f);
                            }
                            if (!limitPreviewView.M) {
                                f2 = rj3Var.getMeasuredWidth() - hl.M(8.0f);
                            }
                            limitPreviewView.n = (int) ((((size - measuredWidth) - f2) * limitPreviewView.a) + measuredWidth);
                            if (!limitPreviewView.V && !limitPreviewView.W) {
                                if (limitPreviewView.M || limitPreviewView.e()) {
                                    z2 = true;
                                }
                                limitPreviewView.setPremiumCountColor(z2);
                                limitPreviewView.setDefaultTextColor(true);
                            }
                        } else {
                            limitPreviewView.n = size;
                            if (!limitPreviewView.V && !limitPreviewView.W) {
                                limitPreviewView.setPremiumCountColor(true);
                                limitPreviewView.setDefaultTextColor(true);
                            }
                        }
                    } else {
                        int measuredWidth4 = rj3Var.getMeasuredWidth();
                        int measuredWidth5 = limitPreviewView.P.getMeasuredWidth() + hl.M(24.0f);
                        if (inVar.getVisibility() == 0) {
                            i4 = hl.M(24.0f) + inVar.getMeasuredWidth();
                        }
                        int i6 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(measuredWidth4, measuredWidth5 + i4), max);
                        limitPreviewView.n = i6;
                        rj3Var2.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                        rj3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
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
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) photoViewer.I0.getLayoutParams();
                if (photoViewer.T0.getVisibility() == 0) {
                    i5 = hl.M(63.0f);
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
                FrameLayout frameLayout = photoViewer.X7;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.X7.setAlpha(f);
                }
                we8 we8Var = photoViewer.V1;
                if (we8Var != null && we8Var.getVisibility() != 8) {
                    photoViewer.V1.setAlpha(photoViewer.E7[0] * f);
                }
                xe8 xe8Var = photoViewer.W1;
                if (xe8Var != null && xe8Var.getVisibility() != 8) {
                    photoViewer.W1.setAlpha(f * photoViewer.F7[0]);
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
                FrameLayout frameLayout = photoViewer.X7;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.X7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                i46 i46Var = photoViewer.Y1;
                if (i46Var != null) {
                    i46Var.setTranslationY(f);
                }
                TextView textView = photoViewer.Z7;
                if (textView != null && textView.getVisibility() != 8) {
                    photoViewer.Z7.setTranslationY(f);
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
                FrameLayout frameLayout = photoViewer.X7;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    FrameLayout frameLayout2 = photoViewer.X7;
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

    public jo0(LimitPreviewView limitPreviewView, Context context, trb trbVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = trbVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public jo0(Activity activity, jnc jncVar) {
        super(activity);
        this.d = new e69[5];
        setWillNotDraw(false);
        st stVar = new st(activity, jncVar);
        this.c = stVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        stVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((e69[]) this.d)[i] = new e69(activity);
            ((e69[]) this.d)[i].setAllStarsProvider(new o28(this, (byte) 25));
            e69 e69Var = ((e69[]) this.d)[i];
            e69Var.d = new rb8(this, activity, (byte) 19);
            e69Var.f = i;
            ((FrameLayout) this.b).addView(e69Var, rwe.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((st) this.c, rwe.d(300, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, rwe.d(201, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    public jo0(cz2 cz2Var, trb trbVar, Context context) {
        super(context);
        this.e = cz2Var;
        this.d = trbVar;
        this.c = new f35(2);
        this.b = new f35(8);
    }

    public jo0(Context context, trb trbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        tn8.v(textView, 1, 20.0f);
        textView.setGravity(xd6.a0 ? 5 : 3);
        vsb.X(textView, xrb.j5, trbVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        gd0 gd0Var = new gd0(false);
        this.d = gd0Var;
        imageView.setImageDrawable(gd0Var);
        gd0Var.a(-1);
        addView(imageView, rwe.d(24, 24.0f, (xd6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new cr8(this, (byte) 7));
        a(true);
        setMinimumHeight(hl.M(56.0f));
    }

    public jo0(lo0 lo0Var, Context context) {
        super(context);
        this.e = lo0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, rwe.e(-2, -2, 1));
        addView(textView, rwe.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        setMinimumWidth(hl.M(100.0f));
        int M = hl.M(10.0f);
        int o = fn2.o(-16777216, 80);
        setBackground(xrb.i0(M, M, M, M, 0, o, o));
    }

    public jo0(ih4 ih4Var, Context context) {
        super(context);
        this.e = ih4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232224);
        addView(imageView, rwe.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(hl.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(xd6.M0(2131750658, null));
        linearLayout.addView(textView, rwe.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(xd6.M0(2131750651, null));
        linearLayout.addView(textView2, rwe.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, rwe.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(xd6.M0(2131750658, null) + ", " + xd6.M0(2131750651, null));
        setOnClickListener(new yh3(this, (byte) 15));
        e();
    }

    public jo0(nub nubVar, Activity activity) {
        super(activity);
        this.e = nubVar;
        this.c = new Paint(1);
        this.b = new Paint(1);
        this.d = new Paint(1);
    }

    public jo0(n66 n66Var, Context context, trb trbVar) {
        super(context);
        this.e = n66Var;
        this.d = trbVar;
        this.c = new lo8(xrb.Ck, xrb.Dk, -1, -1, trbVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    public jo0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
