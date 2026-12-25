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
public final class hr0 extends FrameLayout {
    public final byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public hr0(kc1 kc1Var, Context context, nt4 nt4Var) {
        super(context);
        addView(nt4Var, eff.c(-1.0f, -1));
        this.d = nt4Var;
        ?? imageView = new ImageView(context);
        this.e = imageView;
        imageView.f(2131624329, 110, 110, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, eff.d(110, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        imageView.setOnClickListener(new x91(this, (byte) 3));
        TextView textView = new TextView(context);
        this.b = textView;
        k09.y(textView, d7c.A6, null, null, 2131748338);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        addView(textView, eff.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = uo6.a0(null, null, 2131748337, Integer.valueOf(kc1Var.getMessagesController().r4.L3.f()));
        if (cn.S1() && !cn.R1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        f8c.X(textView2, d7c.W6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView2, eff.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        nt4Var.setAlpha(0.0f);
        imageView.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new s8((byte) 19));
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
        boolean z2 = uo6.a0;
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
        textView.setLayoutParams(eff.d(-1, -2.0f, 55, f, 14.0f, f2, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((yi9) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((nt4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        yi9 yi9Var = (yi9) this.e;
        yi9Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((nt4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        yi9Var.d();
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
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 4:
                z6c z6cVar = (z6c) obj2;
                Paint paint = (Paint) obj;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (limitPreviewView.T) {
                    if (!limitPreviewView.g0 && !limitPreviewView.V) {
                        paint.setColor(d7c.u0(d7c.Y6, z6cVar));
                    } else {
                        paint.setColor(d7c.u0(d7c.c6, z6cVar));
                    }
                } else {
                    paint.setColor(d7c.u0(d7c.U6, z6cVar));
                }
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), ((jr0) ((wg0) limitPreviewView.i0).b).D0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint);
                }
                canvas.save();
                if (!limitPreviewView.T) {
                    canvas.clipRect(limitPreviewView.n, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                if (limitPreviewView.V) {
                    e = limitPreviewView.O;
                } else if (limitPreviewView.e()) {
                    e = (Paint) obj3;
                } else {
                    e = e19.d().e();
                }
                ViewGroup viewGroup = limitPreviewView.H;
                if (viewGroup != null) {
                    d19 d19Var = limitPreviewView.I;
                    if (d19Var != null) {
                        e = d19Var.f;
                        d19Var.a();
                        Matrix matrix = d19Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, limitPreviewView.c / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, -limitPreviewView.J);
                        d19Var.d.setLocalMatrix(matrix);
                    } else {
                        float f = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f += view.getY();
                        }
                        e19 d = e19.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f, measuredWidth, measuredHeight);
                    }
                } else {
                    e19 d2 = e19.d();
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
                        cn.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    } else {
                        cn.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(cn.P, cn.M(6.0f), cn.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.I == null && limitPreviewView.h0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                Paint paint2 = (Paint) obj3;
                paint2.setColor(d7c.u0(d7c.rj, (z6c) obj2));
                q4b q4bVar = ((kh6) this.e).d;
                canvas.drawLine(cn.M(18.0f), getHeight() / 2.0f, q4bVar.getLeft() - cn.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(cn.M(20.0f) + q4bVar.getRight(), getHeight() / 2.0f, getWidth() - cn.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = cn.P;
                int top = q4bVar.getTop();
                rectF2.set(q4bVar.getLeft() - cn.M(15.0f), ((q4bVar.getBottom() + top) - cn.M(30.0f)) / 2.0f, cn.M(15.0f) + q4bVar.getRight(), (cn.M(30.0f) + (q4bVar.getBottom() + q4bVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                d19 d19Var2 = (d19) obj;
                d19Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, cn.M(15.0f), cn.M(15.0f), d19Var2.f);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 6:
                LinearGradient linearGradient = (LinearGradient) obj3;
                Matrix matrix2 = (Matrix) obj2;
                Paint paint3 = (Paint) obj;
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (!photoViewer.U4) {
                    if (photoViewer.r0.getVisibility() == 0) {
                        i = getMeasuredHeight() - cn.M(48.0f);
                    }
                    int i2 = photoViewer.g2;
                    if (i2 != 0 && i2 != 2 && i2 != -1) {
                        paint3.setShader(null);
                        paint3.setColor(2130706432);
                    } else {
                        matrix2.reset();
                        matrix2.postTranslate(0.0f, i);
                        matrix2.postScale(1.0f, Math.min(cn.M(40.0f), getMeasuredHeight() - i) / 16.0f);
                        linearGradient.setLocalMatrix(matrix2);
                        paint3.setShader(linearGradient);
                    }
                    canvas.drawRect(0.0f, i, getMeasuredWidth(), getMeasuredHeight(), paint3);
                }
                super.dispatchDraw(canvas);
                return;
            default:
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
                canvas.drawRoundRect(rectF, cn.M(10.0f), cn.M(10.0f), ((jr0) this.e).D0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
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
                z6c z6cVar = (z6c) this.d;
                fd5 fd5Var = (fd5) this.b;
                fd5 fd5Var2 = (fd5) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                n33 n33Var = (n33) this.e;
                int i = (int) n33Var.R1.f;
                if (view == n33Var.b2 && i > 0) {
                    fd5Var2.setBounds(0, cn.M(40.0f), getWidth(), cn.M(48.0f));
                    int i2 = d7c.b5;
                    fd5Var2.b(d7c.u0(i2, z6cVar));
                    fd5Var2.draw(canvas);
                    int M = cn.M(48.0f) + i;
                    fd5Var.setBounds(0, M - cn.M(8.0f), getWidth(), M);
                    fd5Var.b(d7c.u0(i2, z6cVar));
                    fd5Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = d7c.A6;
        ap4 ap4Var = (ap4) this.e;
        int u0 = d7c.u0(i, ap4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(u0);
        int i2 = d7c.s6;
        z6c z6cVar = ap4Var.a;
        ((TextView) this.d).setTextColor(d7c.u0(i2, z6cVar));
        setBackground(d7c.d0(d7c.u0(d7c.c6, z6cVar), 2, -1));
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
                        i5 = cn.M(63.0f);
                    }
                    int measuredWidth2 = (((i3 - i) - i5) - photoViewer.L0.getMeasuredWidth()) / 2;
                    r7c r7cVar = photoViewer.L0;
                    r7cVar.layout(measuredWidth2, r7cVar.getTop(), photoViewer.L0.getMeasuredWidth() + measuredWidth2, photoViewer.L0.getMeasuredHeight() + photoViewer.L0.getTop());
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
                kp kpVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                qp3 qp3Var = limitPreviewView.k0;
                qp3 qp3Var2 = limitPreviewView.j0;
                if (getChildCount() == 2) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    qp3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    int measuredWidth2 = qp3Var2.getMeasuredWidth();
                    int measuredWidth3 = limitPreviewView.R.getMeasuredWidth() + cn.M(24.0f);
                    if (textView.getVisibility() == 0) {
                        i3 = textView.getMeasuredWidth() + cn.M(24.0f);
                    } else {
                        i3 = 0;
                    }
                    int max = Math.max(measuredWidth2, measuredWidth3 + i3);
                    qp3Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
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
                                measuredWidth = qp3Var2.getMeasuredWidth() - cn.M(8.0f);
                            }
                            if (!limitPreviewView.P) {
                                f2 = qp3Var.getMeasuredWidth() - cn.M(8.0f);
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
                        int measuredWidth4 = qp3Var.getMeasuredWidth();
                        int measuredWidth5 = limitPreviewView.S.getMeasuredWidth() + cn.M(24.0f);
                        if (kpVar.getVisibility() == 0) {
                            i4 = cn.M(24.0f) + kpVar.getMeasuredWidth();
                        }
                        int i6 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(measuredWidth4, measuredWidth5 + i4), max);
                        limitPreviewView.n = i6;
                        qp3Var2.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                        qp3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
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
                    i5 = cn.M(63.0f);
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
                FrameLayout frameLayout = photoViewer.b8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.b8.setAlpha(f);
                }
                mr8 mr8Var = photoViewer.Y1;
                if (mr8Var != null && mr8Var.getVisibility() != 8) {
                    photoViewer.Y1.setAlpha(photoViewer.I7[0] * f);
                }
                nr8 nr8Var = photoViewer.Z1;
                if (nr8Var != null && nr8Var.getVisibility() != 8) {
                    photoViewer.Z1.setAlpha(f * photoViewer.J7[0]);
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
                FrameLayout frameLayout = photoViewer.b8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.b8.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                }
                ff6 ff6Var = photoViewer.b2;
                if (ff6Var != null) {
                    ff6Var.setTranslationY(f);
                }
                TextView textView = photoViewer.d8;
                if (textView != null && textView.getVisibility() != 8) {
                    photoViewer.d8.setTranslationY(f);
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
                FrameLayout frameLayout = photoViewer.b8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    FrameLayout frameLayout2 = photoViewer.b8;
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

    public hr0(LimitPreviewView limitPreviewView, Context context, z6c z6cVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = z6cVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public hr0(Activity activity, d5d d5dVar) {
        super(activity);
        this.d = new lj9[5];
        setWillNotDraw(false);
        xfa xfaVar = new xfa(activity, d5dVar);
        this.c = xfaVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        xfaVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((lj9[]) this.d)[i] = new lj9(activity);
            ((lj9[]) this.d)[i].setAllStarsProvider(new dc8(this, (byte) 29));
            lj9 lj9Var = ((lj9[]) this.d)[i];
            lj9Var.d = new nk8(this, activity, (byte) 22);
            lj9Var.f = i;
            ((FrameLayout) this.b).addView(lj9Var, eff.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((xfa) this.c, eff.d(300, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, eff.d(201, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    public hr0(n33 n33Var, z6c z6cVar, Context context) {
        super(context);
        this.e = n33Var;
        this.d = z6cVar;
        this.c = new fd5(2);
        this.b = new fd5(8);
    }

    public hr0(Context context, z6c z6cVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        k09.w(textView, 1, 20.0f);
        textView.setGravity(uo6.a0 ? 5 : 3);
        f8c.X(textView, d7c.d5, z6cVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ag0 ag0Var = new ag0(false);
        this.d = ag0Var;
        imageView.setImageDrawable(ag0Var);
        ag0Var.a(-1);
        addView(imageView, eff.d(24, 24.0f, (uo6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new uy8(this, (byte) 14));
        a(true);
        setMinimumHeight(cn.M(56.0f));
    }

    public hr0(jr0 jr0Var, Context context) {
        super(context);
        this.e = jr0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, eff.e(-2, -2, 1));
        addView(textView, eff.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        setMinimumWidth(cn.M(100.0f));
        int M = cn.M(10.0f);
        int p = mr2.p(-16777216, 80);
        setBackground(d7c.h0(M, M, M, M, 0, p, p));
    }

    public hr0(ap4 ap4Var, Context context) {
        super(context);
        this.e = ap4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232231);
        addView(imageView, eff.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cn.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(uo6.M0(2131750624, null));
        linearLayout.addView(textView, eff.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(uo6.M0(2131750617, null));
        linearLayout.addView(textView2, eff.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, eff.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(uo6.M0(2131750624, null) + ", " + uo6.M0(2131750617, null));
        setOnClickListener(new vk3(this, (byte) 17));
        e();
    }

    public hr0(kh6 kh6Var, Context context, z6c z6cVar) {
        super(context);
        this.e = kh6Var;
        this.d = z6cVar;
        this.c = new d19(d7c.uk, d7c.vk, -1, -1, z6cVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    public hr0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
