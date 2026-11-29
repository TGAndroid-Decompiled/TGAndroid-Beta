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
public final class jp0 extends FrameLayout {
    public final byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public jp0(ka1 ka1Var, Context context, xl4 xl4Var) {
        super(context);
        addView(xl4Var, dve.c(-1.0f, -1));
        this.d = xl4Var;
        ?? imageView = new ImageView(context);
        this.e = imageView;
        imageView.f(2131624312, 110, 110, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, dve.d(110, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        imageView.setOnClickListener(new l81(this, (byte) 2));
        TextView textView = new TextView(context);
        this.b = textView;
        um8.x(textView, brb.G6, null, null, 2131748421);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        addView(textView, dve.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = nd6.a0(null, null, 2131748420, Integer.valueOf(ka1Var.getMessagesController().m4.E3.f()));
        if (hm.O1() && !hm.N1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        asb.X(textView2, brb.c7, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(hm.L(2.0f), 1.0f);
        addView(textView2, dve.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        xl4Var.setAlpha(0.0f);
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
        boolean z2 = nd6.a0;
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
        textView.setLayoutParams(dve.d(-1, -2.0f, 55, f, 14.0f, f2, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((t49) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((xl4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        t49 t49Var = (t49) this.e;
        t49Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((xl4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        t49Var.d();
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
                wqb wqbVar = (wqb) obj3;
                Paint paint = (Paint) obj;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (limitPreviewView.Q) {
                    if (!limitPreviewView.d0 && !limitPreviewView.S) {
                        paint.setColor(brb.v0(brb.e7, wqbVar));
                    } else {
                        paint.setColor(brb.v0(brb.i6, wqbVar));
                    }
                } else {
                    paint.setColor(brb.v0(brb.a7, wqbVar));
                }
                RectF rectF = hm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), ((lp0) ((zg0) limitPreviewView.f0).b).v0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), paint);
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
                    e = nn8.d().e();
                }
                ViewGroup viewGroup = limitPreviewView.E;
                if (viewGroup != null) {
                    mn8 mn8Var = limitPreviewView.F;
                    if (mn8Var != null) {
                        e = mn8Var.f;
                        mn8Var.a();
                        Matrix matrix = mn8Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, limitPreviewView.c / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, -limitPreviewView.G);
                        mn8Var.d.setLocalMatrix(matrix);
                    } else {
                        float f = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f += view.getY();
                        }
                        nn8 d = nn8.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f, measuredWidth, measuredHeight);
                    }
                } else {
                    nn8 d2 = nn8.d();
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
                        hm.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    } else {
                        hm.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(hm.P, hm.L(6.0f), hm.L(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.F == null && limitPreviewView.e0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(brb.v0(brb.zj, (wqb) obj3));
                yoa yoaVar = ((e66) this.e).d;
                canvas.drawLine(hm.L(18.0f), getHeight() / 2.0f, yoaVar.getLeft() - hm.L(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(hm.L(20.0f) + yoaVar.getRight(), getHeight() / 2.0f, getWidth() - hm.L(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = hm.P;
                int top = yoaVar.getTop();
                rectF2.set(yoaVar.getLeft() - hm.L(15.0f), ((yoaVar.getBottom() + top) - hm.L(30.0f)) / 2.0f, hm.L(15.0f) + yoaVar.getRight(), (hm.L(30.0f) + (yoaVar.getBottom() + yoaVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                mn8 mn8Var2 = (mn8) obj;
                mn8Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, hm.L(15.0f), hm.L(15.0f), mn8Var2.f);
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
                        i = getMeasuredHeight() - hm.L(48.0f);
                    }
                    int i2 = photoViewer.d2;
                    if (i2 != 0 && i2 != 2 && i2 != -1) {
                        paint3.setShader(null);
                        paint3.setColor(2130706432);
                    } else {
                        matrix2.reset();
                        matrix2.postTranslate(0.0f, i);
                        matrix2.postScale(1.0f, Math.min(hm.L(40.0f), getMeasuredHeight() - i) / 16.0f);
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
                RectF rectF3 = hm.P;
                rectF3.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float L = hm.L(8.0f);
                Paint paint6 = (Paint) obj;
                paint6.setColor(0);
                float N = hm.N(1.0f);
                float N2 = hm.N(0.33f);
                stb stbVar = (stb) this.e;
                paint6.setShadowLayer(N, 0.0f, N2, co2.p(-16777216, (int) (stbVar.T1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF3, L, L, paint6);
                itb itbVar = stbVar.z0;
                tsb tsbVar = stbVar.a;
                brb.s(this, itbVar, tsbVar);
                Paint d3 = tsbVar.d("paintChatActionBackground");
                int alpha2 = d3.getAlpha();
                d3.setAlpha((int) (stbVar.T1.getAlpha() * alpha2));
                canvas.drawRoundRect(rectF3, L, L, d3);
                d3.setAlpha(alpha2);
                if (stbVar.O1) {
                    float f2 = stbVar.p1;
                    if (f2 > 0.0f) {
                        paint4.setColor(co2.p(-16777216, (int) (f2 * 255.0f * stbVar.q1)));
                        canvas.drawRoundRect(rectF3, L, L, paint4);
                    }
                }
                paint5.setColor(520093695);
                paint5.setAlpha((int) (stbVar.T1.getAlpha() * 30.0f));
                canvas.drawRoundRect(rectF3, L, L, paint5);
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
                canvas.drawRoundRect(rectF, hm.L(10.0f), hm.L(10.0f), ((lp0) this.e).v0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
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
                wqb wqbVar = (wqb) this.d;
                f35 f35Var = (f35) this.b;
                f35 f35Var2 = (f35) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                xz2 xz2Var = (xz2) this.e;
                int i = (int) xz2Var.S1.f;
                if (view == xz2Var.c2 && i > 0) {
                    f35Var2.setBounds(0, hm.L(40.0f), getWidth(), hm.L(48.0f));
                    int i2 = brb.h5;
                    f35Var2.b(brb.v0(i2, wqbVar));
                    f35Var2.draw(canvas);
                    int L = hm.L(48.0f) + i;
                    f35Var.setBounds(0, L - hm.L(8.0f), getWidth(), L);
                    f35Var.b(brb.v0(i2, wqbVar));
                    f35Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = brb.G6;
        kh4 kh4Var = (kh4) this.e;
        int v0 = brb.v0(i, kh4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(v0);
        int i2 = brb.y6;
        wqb wqbVar = kh4Var.a;
        ((TextView) this.d).setTextColor(brb.v0(i2, wqbVar));
        setBackground(brb.f0(brb.v0(brb.i6, wqbVar), 2, -1));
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
                        i5 = hm.L(63.0f);
                    }
                    int measuredWidth2 = (((i3 - i) - i5) - photoViewer.I0.getMeasuredWidth()) / 2;
                    qrb qrbVar = photoViewer.I0;
                    qrbVar.layout(measuredWidth2, qrbVar.getTop(), photoViewer.I0.getMeasuredWidth() + measuredWidth2, photoViewer.I0.getMeasuredHeight() + photoViewer.I0.getTop());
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
                jo joVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                mk3 mk3Var = limitPreviewView.h0;
                mk3 mk3Var2 = limitPreviewView.g0;
                if (getChildCount() == 2) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    mk3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    int measuredWidth2 = mk3Var2.getMeasuredWidth();
                    int measuredWidth3 = limitPreviewView.O.getMeasuredWidth() + hm.L(24.0f);
                    if (textView.getVisibility() == 0) {
                        i3 = textView.getMeasuredWidth() + hm.L(24.0f);
                    } else {
                        i3 = 0;
                    }
                    int max = Math.max(measuredWidth2, measuredWidth3 + i3);
                    mk3Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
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
                                measuredWidth = mk3Var2.getMeasuredWidth() - hm.L(8.0f);
                            }
                            if (!limitPreviewView.M) {
                                f2 = mk3Var.getMeasuredWidth() - hm.L(8.0f);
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
                        int measuredWidth4 = mk3Var.getMeasuredWidth();
                        int measuredWidth5 = limitPreviewView.P.getMeasuredWidth() + hm.L(24.0f);
                        if (joVar.getVisibility() == 0) {
                            i4 = hm.L(24.0f) + joVar.getMeasuredWidth();
                        }
                        int i6 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(measuredWidth4, measuredWidth5 + i4), max);
                        limitPreviewView.n = i6;
                        mk3Var2.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                        mk3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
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
                    i5 = hm.L(63.0f);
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
                yd8 yd8Var = photoViewer.V1;
                if (yd8Var != null && yd8Var.getVisibility() != 8) {
                    photoViewer.V1.setAlpha(photoViewer.E7[0] * f);
                }
                zd8 zd8Var = photoViewer.W1;
                if (zd8Var != null && zd8Var.getVisibility() != 8) {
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
                    photoViewer.X7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                a46 a46Var = photoViewer.Y1;
                if (a46Var != null) {
                    a46Var.setTranslationY(f);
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

    public jp0(LimitPreviewView limitPreviewView, Context context, wqb wqbVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = wqbVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public jp0(Activity activity, mmc mmcVar) {
        super(activity);
        this.d = new f59[5];
        setWillNotDraw(false);
        su suVar = new su(activity, mmcVar);
        this.c = suVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        suVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((f59[]) this.d)[i] = new f59(activity);
            ((f59[]) this.d)[i].setAllStarsProvider(new ez7(this, (byte) 28));
            f59 f59Var = ((f59[]) this.d)[i];
            f59Var.d = new va8(this, activity, (byte) 19);
            f59Var.f = i;
            ((FrameLayout) this.b).addView(f59Var, dve.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((su) this.c, dve.d(300, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, dve.d(201, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    public jp0(xz2 xz2Var, wqb wqbVar, Context context) {
        super(context);
        this.e = xz2Var;
        this.d = wqbVar;
        this.c = new f35(2);
        this.b = new f35(8);
    }

    public jp0(Context context, wqb wqbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        um8.v(textView, 1, 20.0f);
        textView.setGravity(nd6.a0 ? 5 : 3);
        asb.X(textView, brb.j5, wqbVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ge0 ge0Var = new ge0(false);
        this.d = ge0Var;
        imageView.setImageDrawable(ge0Var);
        ge0Var.a(-1);
        addView(imageView, dve.d(24, 24.0f, (nd6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new uo8(this, (byte) 9));
        a(true);
        setMinimumHeight(hm.L(56.0f));
    }

    public jp0(lp0 lp0Var, Context context) {
        super(context);
        this.e = lp0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, dve.e(-2, -2, 1));
        addView(textView, dve.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        setMinimumWidth(hm.L(100.0f));
        int L = hm.L(10.0f);
        int p = co2.p(-16777216, 80);
        setBackground(brb.i0(L, L, L, L, 0, p, p));
    }

    public jp0(kh4 kh4Var, Context context) {
        super(context);
        this.e = kh4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232222);
        addView(imageView, dve.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(hm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(nd6.M0(2131750634, null));
        linearLayout.addView(textView, dve.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(nd6.M0(2131750627, null));
        linearLayout.addView(textView2, dve.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, dve.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(nd6.M0(2131750634, null) + ", " + nd6.M0(2131750627, null));
        setOnClickListener(new jg3(this, (byte) 16));
        e();
    }

    public jp0(stb stbVar, Activity activity) {
        super(activity);
        this.e = stbVar;
        this.c = new Paint(1);
        this.b = new Paint(1);
        this.d = new Paint(1);
    }

    public jp0(e66 e66Var, Context context, wqb wqbVar) {
        super(context);
        this.e = e66Var;
        this.d = wqbVar;
        this.c = new mn8(brb.Ck, brb.Dk, -1, -1, wqbVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    public jp0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
