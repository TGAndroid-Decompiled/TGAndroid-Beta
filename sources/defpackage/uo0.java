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
public final class uo0 extends FrameLayout {
    public final byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public uo0(w91 w91Var, Context context, sm4 sm4Var) {
        super(context);
        addView(sm4Var, uxe.c(-1.0f, -1));
        this.d = sm4Var;
        ?? imageView = new ImageView(context);
        this.e = imageView;
        imageView.f(2131624314, 110, 110, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, uxe.d(110, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        imageView.setOnClickListener(new f91(this, (byte) 1));
        TextView textView = new TextView(context);
        this.b = textView;
        yo8.x(textView, ctb.G6, null, null, 2131748445);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        addView(textView, uxe.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = ve6.a0(null, null, 2131748444, Integer.valueOf(w91Var.getMessagesController().l4.F3.f()));
        if (gl.P1() && !gl.O1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        aub.X(textView2, ctb.c7, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView2, uxe.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        sm4Var.setAlpha(0.0f);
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
        boolean z2 = ve6.a0;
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
        textView.setLayoutParams(uxe.d(-1, -2.0f, 55, f, 14.0f, f2, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((u69) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((sm4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        u69 u69Var = (u69) this.e;
        u69Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((sm4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        u69Var.d();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint e;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        byte b = this.a;
        int i = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 4:
                ysb ysbVar = (ysb) obj3;
                Paint paint = (Paint) obj;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (limitPreviewView.Q) {
                    if (!limitPreviewView.d0 && !limitPreviewView.S) {
                        paint.setColor(ctb.v0(ctb.e7, ysbVar));
                    } else {
                        paint.setColor(ctb.v0(ctb.i6, ysbVar));
                    }
                } else {
                    paint.setColor(ctb.v0(ctb.a7, ysbVar));
                }
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), ((wo0) ((ng0) limitPreviewView.f0).b).u0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint);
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
                    e = rp8.d().e();
                }
                ViewGroup viewGroup = limitPreviewView.E;
                if (viewGroup != null) {
                    qp8 qp8Var = limitPreviewView.F;
                    if (qp8Var != null) {
                        e = qp8Var.f;
                        qp8Var.a();
                        Matrix matrix = qp8Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, limitPreviewView.c / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, -limitPreviewView.G);
                        qp8Var.d.setLocalMatrix(matrix);
                    } else {
                        float f = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f += view.getY();
                        }
                        rp8.d().f(limitPreviewView.getGlobalXOffset() - getLeft(), -f, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
                    }
                } else {
                    rp8.d().f(limitPreviewView.getGlobalXOffset() - getLeft(), -getTop(), limitPreviewView.getMeasuredWidth(), limitPreviewView.getMeasuredHeight());
                }
                int alpha = e.getAlpha();
                if (limitPreviewView.W && (valueAnimator2 = limitPreviewView.j0) != null) {
                    e.setAlpha((int) ((1.0f - ((Float) valueAnimator2.getAnimatedValue()).floatValue()) * alpha));
                } else if (limitPreviewView.V && (valueAnimator = limitPreviewView.j0) != null) {
                    e.setAlpha((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * alpha));
                }
                if (limitPreviewView.Q) {
                    if (!limitPreviewView.M && !limitPreviewView.N) {
                        gl.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    } else {
                        gl.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(gl.P, gl.M(6.0f), gl.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.F == null && limitPreviewView.e0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(ctb.v0(ctb.zj, (ysb) obj3));
                dra draVar = ((k76) this.e).d;
                canvas.drawLine(gl.M(18.0f), getHeight() / 2.0f, draVar.getLeft() - gl.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(gl.M(20.0f) + draVar.getRight(), getHeight() / 2.0f, getWidth() - gl.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = gl.P;
                int top = draVar.getTop();
                rectF2.set(draVar.getLeft() - gl.M(15.0f), ((draVar.getBottom() + top) - gl.M(30.0f)) / 2.0f, gl.M(15.0f) + draVar.getRight(), (gl.M(30.0f) + (draVar.getBottom() + draVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                qp8 qp8Var2 = (qp8) obj;
                qp8Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, gl.M(15.0f), gl.M(15.0f), qp8Var2.f);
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
                        i = getMeasuredHeight() - gl.M(48.0f);
                    }
                    int i2 = photoViewer.d2;
                    if (i2 != 0 && i2 != 2 && i2 != -1) {
                        paint3.setShader(null);
                        paint3.setColor(2130706432);
                    } else {
                        matrix2.reset();
                        matrix2.postTranslate(0.0f, i);
                        matrix2.postScale(1.0f, Math.min(gl.M(40.0f), getMeasuredHeight() - i) / 16.0f);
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
                RectF rectF3 = gl.P;
                rectF3.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float M = gl.M(8.0f);
                Paint paint6 = (Paint) obj;
                paint6.setColor(0);
                float O = gl.O(1.0f);
                float O2 = gl.O(0.33f);
                svb svbVar = (svb) this.e;
                paint6.setShadowLayer(O, 0.0f, O2, yn2.o(-16777216, (int) (svbVar.T1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF3, M, M, paint6);
                ivb ivbVar = svbVar.z0;
                tub tubVar = svbVar.a;
                ctb.s(this, ivbVar, tubVar);
                Paint e2 = tubVar.e("paintChatActionBackground");
                int alpha2 = e2.getAlpha();
                e2.setAlpha((int) (svbVar.T1.getAlpha() * alpha2));
                canvas.drawRoundRect(rectF3, M, M, e2);
                e2.setAlpha(alpha2);
                if (svbVar.O1) {
                    float f2 = svbVar.p1;
                    if (f2 > 0.0f) {
                        paint4.setColor(yn2.o(-16777216, (int) (f2 * 255.0f * svbVar.q1)));
                        canvas.drawRoundRect(rectF3, M, M, paint4);
                    }
                }
                paint5.setColor(520093695);
                paint5.setAlpha((int) (svbVar.T1.getAlpha() * 30.0f));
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
                canvas.drawRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), ((wo0) this.e).u0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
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
                ysb ysbVar = (ysb) this.d;
                d45 d45Var = (d45) this.b;
                d45 d45Var2 = (d45) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                vz2 vz2Var = (vz2) this.e;
                int i = (int) vz2Var.O1.f;
                if (view == vz2Var.Y1 && i > 0) {
                    d45Var2.setBounds(0, gl.M(40.0f), getWidth(), gl.M(48.0f));
                    int i2 = ctb.h5;
                    d45Var2.b(ctb.v0(i2, ysbVar));
                    d45Var2.draw(canvas);
                    int M = gl.M(48.0f) + i;
                    d45Var.setBounds(0, M - gl.M(8.0f), getWidth(), M);
                    d45Var.b(ctb.v0(i2, ysbVar));
                    d45Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = ctb.G6;
        gi4 gi4Var = (gi4) this.e;
        int v0 = ctb.v0(i, gi4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(v0);
        int i2 = ctb.y6;
        ysb ysbVar = gi4Var.a;
        ((TextView) this.d).setTextColor(ctb.v0(i2, ysbVar));
        setBackground(ctb.f0(ctb.v0(ctb.i6, ysbVar), 2, -1));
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
                        i5 = gl.M(63.0f);
                    }
                    int measuredWidth2 = (((i3 - i) - i5) - photoViewer.I0.getMeasuredWidth()) / 2;
                    qtb qtbVar = photoViewer.I0;
                    qtbVar.layout(measuredWidth2, qtbVar.getTop(), photoViewer.I0.getMeasuredWidth() + measuredWidth2, photoViewer.I0.getMeasuredHeight() + photoViewer.I0.getTop());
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
                hn hnVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                kk3 kk3Var = limitPreviewView.h0;
                kk3 kk3Var2 = limitPreviewView.g0;
                if (getChildCount() == 2) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    kk3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    int measuredWidth2 = kk3Var2.getMeasuredWidth();
                    int measuredWidth3 = limitPreviewView.O.getMeasuredWidth() + gl.M(24.0f);
                    if (textView.getVisibility() == 0) {
                        i3 = textView.getMeasuredWidth() + gl.M(24.0f);
                    } else {
                        i3 = 0;
                    }
                    int max = Math.max(measuredWidth2, measuredWidth3 + i3);
                    kk3Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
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
                                measuredWidth = kk3Var2.getMeasuredWidth() - gl.M(8.0f);
                            }
                            if (!limitPreviewView.M) {
                                f2 = kk3Var.getMeasuredWidth() - gl.M(8.0f);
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
                        int measuredWidth4 = kk3Var.getMeasuredWidth();
                        int measuredWidth5 = limitPreviewView.P.getMeasuredWidth() + gl.M(24.0f);
                        if (hnVar.getVisibility() == 0) {
                            i4 = gl.M(24.0f) + hnVar.getMeasuredWidth();
                        }
                        int i6 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(measuredWidth4, measuredWidth5 + i4), max);
                        limitPreviewView.n = i6;
                        kk3Var2.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                        kk3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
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
                    i5 = gl.M(63.0f);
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
                ag8 ag8Var = photoViewer.V1;
                if (ag8Var != null && ag8Var.getVisibility() != 8) {
                    photoViewer.V1.setAlpha(photoViewer.E7[0] * f);
                }
                bg8 bg8Var = photoViewer.W1;
                if (bg8Var != null && bg8Var.getVisibility() != 8) {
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
                    photoViewer.X7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * m00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                g56 g56Var = photoViewer.Y1;
                if (g56Var != null) {
                    g56Var.setTranslationY(f);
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

    public uo0(LimitPreviewView limitPreviewView, Context context, ysb ysbVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = ysbVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public uo0(Activity activity, noc nocVar) {
        super(activity);
        this.d = new g79[5];
        setWillNotDraw(false);
        rt rtVar = new rt(activity, nocVar);
        this.c = rtVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        rtVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((g79[]) this.d)[i] = new g79(activity);
            ((g79[]) this.d)[i].setAllStarsProvider(new d38(this, (byte) 26));
            g79 g79Var = ((g79[]) this.d)[i];
            g79Var.d = new vc8(this, activity, (byte) 19);
            g79Var.f = i;
            ((FrameLayout) this.b).addView(g79Var, uxe.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((rt) this.c, uxe.d(300, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, uxe.d(201, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    public uo0(vz2 vz2Var, ysb ysbVar, Context context) {
        super(context);
        this.e = vz2Var;
        this.d = ysbVar;
        this.c = new d45(2);
        this.b = new d45(8);
    }

    public uo0(Context context, ysb ysbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        yo8.v(textView, 1, 20.0f);
        textView.setGravity(ve6.a0 ? 5 : 3);
        aub.X(textView, ctb.j5, ysbVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        qd0 qd0Var = new qd0(false);
        this.d = qd0Var;
        imageView.setImageDrawable(qd0Var);
        qd0Var.a(-1);
        addView(imageView, uxe.d(24, 24.0f, (ve6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new gs8(this, (byte) 7));
        a(true);
        setMinimumHeight(gl.M(56.0f));
    }

    public uo0(wo0 wo0Var, Context context) {
        super(context);
        this.e = wo0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, uxe.e(-2, -2, 1));
        addView(textView, uxe.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        setMinimumWidth(gl.M(100.0f));
        int M = gl.M(10.0f);
        int o = yn2.o(-16777216, 80);
        setBackground(ctb.i0(M, M, M, M, 0, o, o));
    }

    public uo0(gi4 gi4Var, Context context) {
        super(context);
        this.e = gi4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232224);
        addView(imageView, uxe.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(ve6.M0(2131750658, null));
        linearLayout.addView(textView, uxe.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(ve6.M0(2131750651, null));
        linearLayout.addView(textView2, uxe.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, uxe.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(ve6.M0(2131750658, null) + ", " + ve6.M0(2131750651, null));
        setOnClickListener(new ri3(this, (byte) 15));
        e();
    }

    public uo0(svb svbVar, Activity activity) {
        super(activity);
        this.e = svbVar;
        this.c = new Paint(1);
        this.b = new Paint(1);
        this.d = new Paint(1);
    }

    public uo0(k76 k76Var, Context context, ysb ysbVar) {
        super(context);
        this.e = k76Var;
        this.d = ysbVar;
        this.c = new qp8(ctb.Ck, ctb.Dk, -1, -1, ysbVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    public uo0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
