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
public final class mp0 extends FrameLayout {
    public final byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public mp0(oa1 oa1Var, Context context, wn4 wn4Var) {
        super(context);
        addView(wn4Var, n0f.c(-1.0f, -1));
        this.d = wn4Var;
        ?? imageView = new ImageView(context);
        this.e = imageView;
        imageView.f(2131624315, 110, 110, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, n0f.d(110, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        imageView.setOnClickListener(new x91(this, (byte) 1));
        TextView textView = new TextView(context);
        this.b = textView;
        er8.x(textView, svb.G6, null, null, 2131748443);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        addView(textView, n0f.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = fg6.a0(null, null, 2131748442, Integer.valueOf(oa1Var.getMessagesController().n4.H3.f()));
        if (ul.Q1() && !ul.P1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        qwb.X(textView2, svb.c7, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(ul.M(2.0f), 1.0f);
        addView(textView2, n0f.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        wn4Var.setAlpha(0.0f);
        imageView.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new r8((byte) 20));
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
        boolean z2 = fg6.a0;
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
        textView.setLayoutParams(n0f.d(-1, -2.0f, 55, f, 14.0f, f2, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((g99) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((wn4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        g99 g99Var = (g99) this.e;
        g99Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((wn4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        g99Var.d();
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
                nvb nvbVar = (nvb) obj3;
                Paint paint = (Paint) obj;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (limitPreviewView.Q) {
                    if (!limitPreviewView.d0 && !limitPreviewView.S) {
                        paint.setColor(svb.w0(svb.e7, nvbVar));
                    } else {
                        paint.setColor(svb.w0(svb.i6, nvbVar));
                    }
                } else {
                    paint.setColor(svb.w0(svb.a7, nvbVar));
                }
                RectF rectF = ul.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), ((op0) ((wh0) limitPreviewView.f0).b).v0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), paint);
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
                    e = xr8.d().e();
                }
                ViewGroup viewGroup = limitPreviewView.E;
                if (viewGroup != null) {
                    wr8 wr8Var = limitPreviewView.F;
                    if (wr8Var != null) {
                        e = wr8Var.f;
                        wr8Var.a();
                        Matrix matrix = wr8Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, limitPreviewView.c / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, -limitPreviewView.G);
                        wr8Var.d.setLocalMatrix(matrix);
                    } else {
                        float f = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f += view.getY();
                        }
                        xr8 d = xr8.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f, measuredWidth, measuredHeight);
                    }
                } else {
                    xr8 d2 = xr8.d();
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
                        ul.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    } else {
                        ul.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(ul.P, ul.M(6.0f), ul.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.F == null && limitPreviewView.e0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(svb.w0(svb.xj, (nvb) obj3));
                tta ttaVar = ((u86) this.e).d;
                canvas.drawLine(ul.M(18.0f), getHeight() / 2.0f, ttaVar.getLeft() - ul.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(ul.M(20.0f) + ttaVar.getRight(), getHeight() / 2.0f, getWidth() - ul.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = ul.P;
                int top = ttaVar.getTop();
                rectF2.set(ttaVar.getLeft() - ul.M(15.0f), ((ttaVar.getBottom() + top) - ul.M(30.0f)) / 2.0f, ul.M(15.0f) + ttaVar.getRight(), (ul.M(30.0f) + (ttaVar.getBottom() + ttaVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                wr8 wr8Var2 = (wr8) obj;
                wr8Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, ul.M(15.0f), ul.M(15.0f), wr8Var2.f);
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
                        i = getMeasuredHeight() - ul.M(48.0f);
                    }
                    int i2 = photoViewer.d2;
                    if (i2 != 0 && i2 != 2 && i2 != -1) {
                        paint3.setShader(null);
                        paint3.setColor(2130706432);
                    } else {
                        matrix2.reset();
                        matrix2.postTranslate(0.0f, i);
                        matrix2.postScale(1.0f, Math.min(ul.M(40.0f), getMeasuredHeight() - i) / 16.0f);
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
                RectF rectF3 = ul.P;
                rectF3.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float M = ul.M(8.0f);
                Paint paint6 = (Paint) obj;
                paint6.setColor(0);
                float O = ul.O(1.0f);
                float O2 = ul.O(0.33f);
                jyb jybVar = (jyb) this.e;
                paint6.setShadowLayer(O, 0.0f, O2, qo2.o(-16777216, (int) (jybVar.T1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF3, M, M, paint6);
                zxb zxbVar = jybVar.z0;
                kxb kxbVar = jybVar.a;
                svb.s(this, zxbVar, kxbVar);
                Paint e2 = kxbVar.e("paintChatActionBackground");
                int alpha2 = e2.getAlpha();
                e2.setAlpha((int) (jybVar.T1.getAlpha() * alpha2));
                canvas.drawRoundRect(rectF3, M, M, e2);
                e2.setAlpha(alpha2);
                if (jybVar.O1) {
                    float f2 = jybVar.p1;
                    if (f2 > 0.0f) {
                        paint4.setColor(qo2.o(-16777216, (int) (f2 * 255.0f * jybVar.q1)));
                        canvas.drawRoundRect(rectF3, M, M, paint4);
                    }
                }
                paint5.setColor(520093695);
                paint5.setAlpha((int) (jybVar.T1.getAlpha() * 30.0f));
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
                canvas.drawRoundRect(rectF, ul.M(10.0f), ul.M(10.0f), ((op0) this.e).v0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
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
                nvb nvbVar = (nvb) this.d;
                m55 m55Var = (m55) this.b;
                m55 m55Var2 = (m55) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                t03 t03Var = (t03) this.e;
                int i = (int) t03Var.O1.f;
                if (view == t03Var.Y1 && i > 0) {
                    m55Var2.setBounds(0, ul.M(40.0f), getWidth(), ul.M(48.0f));
                    int i2 = svb.h5;
                    m55Var2.b(svb.w0(i2, nvbVar));
                    m55Var2.draw(canvas);
                    int M = ul.M(48.0f) + i;
                    m55Var.setBounds(0, M - ul.M(8.0f), getWidth(), M);
                    m55Var.b(svb.w0(i2, nvbVar));
                    m55Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = svb.G6;
        nj4 nj4Var = (nj4) this.e;
        int w0 = svb.w0(i, nj4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(w0);
        int i2 = svb.y6;
        nvb nvbVar = nj4Var.a;
        ((TextView) this.d).setTextColor(svb.w0(i2, nvbVar));
        setBackground(svb.f0(svb.w0(svb.i6, nvbVar), 2, -1));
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
                        i5 = ul.M(63.0f);
                    }
                    int measuredWidth2 = (((i3 - i) - i5) - photoViewer.I0.getMeasuredWidth()) / 2;
                    gwb gwbVar = photoViewer.I0;
                    gwbVar.layout(measuredWidth2, gwbVar.getTop(), photoViewer.I0.getMeasuredWidth() + measuredWidth2, photoViewer.I0.getMeasuredHeight() + photoViewer.I0.getTop());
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
                ao aoVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                jl3 jl3Var = limitPreviewView.h0;
                jl3 jl3Var2 = limitPreviewView.g0;
                if (getChildCount() == 2) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    jl3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    int measuredWidth2 = jl3Var2.getMeasuredWidth();
                    int measuredWidth3 = limitPreviewView.O.getMeasuredWidth() + ul.M(24.0f);
                    if (textView.getVisibility() == 0) {
                        i3 = textView.getMeasuredWidth() + ul.M(24.0f);
                    } else {
                        i3 = 0;
                    }
                    int max = Math.max(measuredWidth2, measuredWidth3 + i3);
                    jl3Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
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
                                measuredWidth = jl3Var2.getMeasuredWidth() - ul.M(8.0f);
                            }
                            if (!limitPreviewView.M) {
                                f2 = jl3Var.getMeasuredWidth() - ul.M(8.0f);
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
                        int measuredWidth4 = jl3Var.getMeasuredWidth();
                        int measuredWidth5 = limitPreviewView.P.getMeasuredWidth() + ul.M(24.0f);
                        if (aoVar.getVisibility() == 0) {
                            i4 = ul.M(24.0f) + aoVar.getMeasuredWidth();
                        }
                        int i6 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(measuredWidth4, measuredWidth5 + i4), max);
                        limitPreviewView.n = i6;
                        jl3Var2.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                        jl3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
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
                    i5 = ul.M(63.0f);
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
                fi8 fi8Var = photoViewer.V1;
                if (fi8Var != null && fi8Var.getVisibility() != 8) {
                    photoViewer.V1.setAlpha(photoViewer.E7[0] * f);
                }
                gi8 gi8Var = photoViewer.W1;
                if (gi8Var != null && gi8Var.getVisibility() != 8) {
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
                    photoViewer.X7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * f10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                p66 p66Var = photoViewer.Y1;
                if (p66Var != null) {
                    p66Var.setTranslationY(f);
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

    public mp0(LimitPreviewView limitPreviewView, Context context, nvb nvbVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = nvbVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public mp0(Activity activity, irc ircVar) {
        super(activity);
        this.d = new s99[5];
        setWillNotDraw(false);
        ku kuVar = new ku(activity, ircVar);
        this.c = kuVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        kuVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((s99[]) this.d)[i] = new s99(activity);
            ((s99[]) this.d)[i].setAllStarsProvider(new z58(this, (byte) 25));
            s99 s99Var = ((s99[]) this.d)[i];
            s99Var.d = new bf8(this, activity, (byte) 18);
            s99Var.f = i;
            ((FrameLayout) this.b).addView(s99Var, n0f.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((ku) this.c, n0f.d(300, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, n0f.d(201, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    public mp0(t03 t03Var, nvb nvbVar, Context context) {
        super(context);
        this.e = t03Var;
        this.d = nvbVar;
        this.c = new m55(2);
        this.b = new m55(8);
    }

    public mp0(Context context, nvb nvbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        er8.v(textView, 1, 20.0f);
        textView.setGravity(fg6.a0 ? 5 : 3);
        qwb.X(textView, svb.j5, nvbVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        je0 je0Var = new je0(false);
        this.d = je0Var;
        imageView.setImageDrawable(je0Var);
        je0Var.a(-1);
        addView(imageView, n0f.d(24, 24.0f, (fg6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new gu8(this, (byte) 8));
        a(true);
        setMinimumHeight(ul.M(56.0f));
    }

    public mp0(op0 op0Var, Context context) {
        super(context);
        this.e = op0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, n0f.e(-2, -2, 1));
        addView(textView, n0f.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        setMinimumWidth(ul.M(100.0f));
        int M = ul.M(10.0f);
        int o = qo2.o(-16777216, 80);
        setBackground(svb.i0(M, M, M, M, 0, o, o));
    }

    public mp0(nj4 nj4Var, Context context) {
        super(context);
        this.e = nj4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232224);
        addView(imageView, n0f.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(ul.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(fg6.M0(2131750659, null));
        linearLayout.addView(textView, n0f.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(fg6.M0(2131750652, null));
        linearLayout.addView(textView2, n0f.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, n0f.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(fg6.M0(2131750659, null) + ", " + fg6.M0(2131750652, null));
        setOnClickListener(new qj3(this, (byte) 15));
        e();
    }

    public mp0(jyb jybVar, Activity activity) {
        super(activity);
        this.e = jybVar;
        this.c = new Paint(1);
        this.b = new Paint(1);
        this.d = new Paint(1);
    }

    public mp0(u86 u86Var, Context context, nvb nvbVar) {
        super(context);
        this.e = u86Var;
        this.d = nvbVar;
        this.c = new wr8(svb.Ak, svb.Bk, -1, -1, nvbVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    public mp0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
