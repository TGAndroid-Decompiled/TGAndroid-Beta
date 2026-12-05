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
public final class hp0 extends FrameLayout {
    public final byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public hp0(ja1 ja1Var, Context context, vn4 vn4Var) {
        super(context);
        addView(vn4Var, j0f.c(-1.0f, -1));
        this.d = vn4Var;
        ?? imageView = new ImageView(context);
        this.e = imageView;
        imageView.f(2131624314, 110, 110, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, j0f.d(110, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        imageView.setOnClickListener(new s91(this, (byte) 1));
        TextView textView = new TextView(context);
        this.b = textView;
        xq8.x(textView, lvb.G6, null, null, 2131748442);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        addView(textView, j0f.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = ag6.a0(null, null, 2131748441, Integer.valueOf(ja1Var.getMessagesController().n4.H3.f()));
        if (pl.Q1() && !pl.P1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        jwb.X(textView2, lvb.c7, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(pl.M(2.0f), 1.0f);
        addView(textView2, j0f.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        vn4Var.setAlpha(0.0f);
        imageView.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new q8((byte) 20));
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
        boolean z2 = ag6.a0;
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
        textView.setLayoutParams(j0f.d(-1, -2.0f, 55, f, 14.0f, f2, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((x89) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((vn4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        x89 x89Var = (x89) this.e;
        x89Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((vn4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        x89Var.d();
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
                hvb hvbVar = (hvb) obj3;
                Paint paint = (Paint) obj;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (limitPreviewView.Q) {
                    if (!limitPreviewView.d0 && !limitPreviewView.S) {
                        paint.setColor(lvb.v0(lvb.e7, hvbVar));
                    } else {
                        paint.setColor(lvb.v0(lvb.i6, hvbVar));
                    }
                } else {
                    paint.setColor(lvb.v0(lvb.a7, hvbVar));
                }
                RectF rectF = pl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), ((jp0) ((bh0) limitPreviewView.f0).b).v0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint);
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
                    e = qr8.d().e();
                }
                ViewGroup viewGroup = limitPreviewView.E;
                if (viewGroup != null) {
                    pr8 pr8Var = limitPreviewView.F;
                    if (pr8Var != null) {
                        e = pr8Var.f;
                        pr8Var.a();
                        Matrix matrix = pr8Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, limitPreviewView.c / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, -limitPreviewView.G);
                        pr8Var.d.setLocalMatrix(matrix);
                    } else {
                        float f = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f += view.getY();
                        }
                        qr8 d = qr8.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f, measuredWidth, measuredHeight);
                    }
                } else {
                    qr8 d2 = qr8.d();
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
                        pl.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    } else {
                        pl.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(pl.P, pl.M(6.0f), pl.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.F == null && limitPreviewView.e0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(lvb.v0(lvb.zj, (hvb) obj3));
                gta gtaVar = ((p86) this.e).d;
                canvas.drawLine(pl.M(18.0f), getHeight() / 2.0f, gtaVar.getLeft() - pl.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(pl.M(20.0f) + gtaVar.getRight(), getHeight() / 2.0f, getWidth() - pl.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = pl.P;
                int top = gtaVar.getTop();
                rectF2.set(gtaVar.getLeft() - pl.M(15.0f), ((gtaVar.getBottom() + top) - pl.M(30.0f)) / 2.0f, pl.M(15.0f) + gtaVar.getRight(), (pl.M(30.0f) + (gtaVar.getBottom() + gtaVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                pr8 pr8Var2 = (pr8) obj;
                pr8Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, pl.M(15.0f), pl.M(15.0f), pr8Var2.f);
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
                        i = getMeasuredHeight() - pl.M(48.0f);
                    }
                    int i2 = photoViewer.d2;
                    if (i2 != 0 && i2 != 2 && i2 != -1) {
                        paint3.setShader(null);
                        paint3.setColor(2130706432);
                    } else {
                        matrix2.reset();
                        matrix2.postTranslate(0.0f, i);
                        matrix2.postScale(1.0f, Math.min(pl.M(40.0f), getMeasuredHeight() - i) / 16.0f);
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
                RectF rectF3 = pl.P;
                rectF3.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float M = pl.M(8.0f);
                Paint paint6 = (Paint) obj;
                paint6.setColor(0);
                float O = pl.O(1.0f);
                float O2 = pl.O(0.33f);
                cyb cybVar = (cyb) this.e;
                paint6.setShadowLayer(O, 0.0f, O2, mo2.o(-16777216, (int) (cybVar.T1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF3, M, M, paint6);
                sxb sxbVar = cybVar.z0;
                dxb dxbVar = cybVar.a;
                lvb.s(this, sxbVar, dxbVar);
                Paint e2 = dxbVar.e("paintChatActionBackground");
                int alpha2 = e2.getAlpha();
                e2.setAlpha((int) (cybVar.T1.getAlpha() * alpha2));
                canvas.drawRoundRect(rectF3, M, M, e2);
                e2.setAlpha(alpha2);
                if (cybVar.O1) {
                    float f2 = cybVar.p1;
                    if (f2 > 0.0f) {
                        paint4.setColor(mo2.o(-16777216, (int) (f2 * 255.0f * cybVar.q1)));
                        canvas.drawRoundRect(rectF3, M, M, paint4);
                    }
                }
                paint5.setColor(520093695);
                paint5.setAlpha((int) (cybVar.T1.getAlpha() * 30.0f));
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
                canvas.drawRoundRect(rectF, pl.M(10.0f), pl.M(10.0f), ((jp0) this.e).v0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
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
                hvb hvbVar = (hvb) this.d;
                g55 g55Var = (g55) this.b;
                g55 g55Var2 = (g55) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                o03 o03Var = (o03) this.e;
                int i = (int) o03Var.O1.f;
                if (view == o03Var.Y1 && i > 0) {
                    g55Var2.setBounds(0, pl.M(40.0f), getWidth(), pl.M(48.0f));
                    int i2 = lvb.h5;
                    g55Var2.b(lvb.v0(i2, hvbVar));
                    g55Var2.draw(canvas);
                    int M = pl.M(48.0f) + i;
                    g55Var.setBounds(0, M - pl.M(8.0f), getWidth(), M);
                    g55Var.b(lvb.v0(i2, hvbVar));
                    g55Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = lvb.G6;
        kj4 kj4Var = (kj4) this.e;
        int v0 = lvb.v0(i, kj4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(v0);
        int i2 = lvb.y6;
        hvb hvbVar = kj4Var.a;
        ((TextView) this.d).setTextColor(lvb.v0(i2, hvbVar));
        setBackground(lvb.f0(lvb.v0(lvb.i6, hvbVar), 2, -1));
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
                        i5 = pl.M(63.0f);
                    }
                    int measuredWidth2 = (((i3 - i) - i5) - photoViewer.I0.getMeasuredWidth()) / 2;
                    zvb zvbVar = photoViewer.I0;
                    zvbVar.layout(measuredWidth2, zvbVar.getTop(), photoViewer.I0.getMeasuredWidth() + measuredWidth2, photoViewer.I0.getMeasuredHeight() + photoViewer.I0.getTop());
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
                vn vnVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                dl3 dl3Var = limitPreviewView.h0;
                dl3 dl3Var2 = limitPreviewView.g0;
                if (getChildCount() == 2) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    dl3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                    int measuredWidth2 = dl3Var2.getMeasuredWidth();
                    int measuredWidth3 = limitPreviewView.O.getMeasuredWidth() + pl.M(24.0f);
                    if (textView.getVisibility() == 0) {
                        i3 = textView.getMeasuredWidth() + pl.M(24.0f);
                    } else {
                        i3 = 0;
                    }
                    int max = Math.max(measuredWidth2, measuredWidth3 + i3);
                    dl3Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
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
                                measuredWidth = dl3Var2.getMeasuredWidth() - pl.M(8.0f);
                            }
                            if (!limitPreviewView.M) {
                                f2 = dl3Var.getMeasuredWidth() - pl.M(8.0f);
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
                        int measuredWidth4 = dl3Var.getMeasuredWidth();
                        int measuredWidth5 = limitPreviewView.P.getMeasuredWidth() + pl.M(24.0f);
                        if (vnVar.getVisibility() == 0) {
                            i4 = pl.M(24.0f) + vnVar.getMeasuredWidth();
                        }
                        int i6 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(measuredWidth4, measuredWidth5 + i4), max);
                        limitPreviewView.n = i6;
                        dl3Var2.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                        dl3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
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
                    i5 = pl.M(63.0f);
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
                yh8 yh8Var = photoViewer.V1;
                if (yh8Var != null && yh8Var.getVisibility() != 8) {
                    photoViewer.V1.setAlpha(photoViewer.E7[0] * f);
                }
                zh8 zh8Var = photoViewer.W1;
                if (zh8Var != null && zh8Var.getVisibility() != 8) {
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
                    photoViewer.X7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * a10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                k66 k66Var = photoViewer.Y1;
                if (k66Var != null) {
                    k66Var.setTranslationY(f);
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

    public hp0(LimitPreviewView limitPreviewView, Context context, hvb hvbVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = hvbVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    public hp0(Activity activity, brc brcVar) {
        super(activity);
        this.d = new j99[5];
        setWillNotDraw(false);
        fu fuVar = new fu(activity, brcVar);
        this.c = fuVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        fuVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((j99[]) this.d)[i] = new j99(activity);
            ((j99[]) this.d)[i].setAllStarsProvider(new r58(this, (byte) 25));
            j99 j99Var = ((j99[]) this.d)[i];
            j99Var.d = new ue8(this, activity, (byte) 19);
            j99Var.f = i;
            ((FrameLayout) this.b).addView(j99Var, j0f.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((fu) this.c, j0f.d(300, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, j0f.d(201, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    public hp0(o03 o03Var, hvb hvbVar, Context context) {
        super(context);
        this.e = o03Var;
        this.d = hvbVar;
        this.c = new g55(2);
        this.b = new g55(8);
    }

    public hp0(Context context, hvb hvbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        xq8.v(textView, 1, 20.0f);
        textView.setGravity(ag6.a0 ? 5 : 3);
        jwb.X(textView, lvb.j5, hvbVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ee0 ee0Var = new ee0(false);
        this.d = ee0Var;
        imageView.setImageDrawable(ee0Var);
        ee0Var.a(-1);
        addView(imageView, j0f.d(24, 24.0f, (ag6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new au8(this, (byte) 8));
        a(true);
        setMinimumHeight(pl.M(56.0f));
    }

    public hp0(jp0 jp0Var, Context context) {
        super(context);
        this.e = jp0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, j0f.e(-2, -2, 1));
        addView(textView, j0f.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        setMinimumWidth(pl.M(100.0f));
        int M = pl.M(10.0f);
        int o = mo2.o(-16777216, 80);
        setBackground(lvb.i0(M, M, M, M, 0, o, o));
    }

    public hp0(kj4 kj4Var, Context context) {
        super(context);
        this.e = kj4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232224);
        addView(imageView, j0f.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pl.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(ag6.M0(2131750658, null));
        linearLayout.addView(textView, j0f.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(ag6.M0(2131750651, null));
        linearLayout.addView(textView2, j0f.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, j0f.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(ag6.M0(2131750658, null) + ", " + ag6.M0(2131750651, null));
        setOnClickListener(new kj3(this, (byte) 15));
        e();
    }

    public hp0(cyb cybVar, Activity activity) {
        super(activity);
        this.e = cybVar;
        this.c = new Paint(1);
        this.b = new Paint(1);
        this.d = new Paint(1);
    }

    public hp0(p86 p86Var, Context context, hvb hvbVar) {
        super(context);
        this.e = p86Var;
        this.d = hvbVar;
        this.c = new pr8(lvb.Ck, lvb.Dk, -1, -1, hvbVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    public hp0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
