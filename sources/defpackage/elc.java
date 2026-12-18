package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.LaunchActivity;
public final class elc extends FrameLayout implements c6c {
    public final Drawable H;
    public final Drawable I;
    public final fgd J;
    public final Paint K;
    private final Path L;
    public final GradientDrawable M;
    public float N;
    public float O;
    public j7b P;
    public final hfd Q;
    public long R;
    public ValueAnimator S;
    public float T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final f6c b;
    public boolean b0;
    public final ld0 c;
    public TL_wallet.walletTransaction c0;
    public final ImageView d;
    public final LinearLayout d0;
    public final xf0 e;
    public final xf0 e0;
    public final ImageView f;
    public Drawable f0;
    public final TextView g0;
    public final GradientDrawable h;
    public final TextView h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public ShapeDrawable m0;
    public boolean n;
    public boolean n0;
    public boolean o0;
    public final stb r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public elc(int i, f6c f6cVar, Context context) {
        super(context);
        this.c = new ld0((f6c) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new stb(this, (byte) 25);
        this.K = new Paint(1);
        this.L = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.M = gradientDrawable2;
        this.Q = new hfd();
        this.a = i;
        this.b = f6cVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, zdf.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        xf0 xf0Var = new xf0(context);
        this.e = xf0Var;
        xf0Var.setRoundRadius(cm.M(23.0f));
        addView(xf0Var, zdf.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232246);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, zdf.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, zdf.d(-1, -1.0f, 119, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, zdf.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cm.q1("fonts/rmedium.ttf"));
        textView.setMaxWidth(cm.M(120.0f));
        TextView m = wz8.m(linearLayout2, textView, zdf.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = m;
        m.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m.setEllipsize(truncateAt);
        m.setIncludeFontPadding(false);
        m.setGravity(16);
        m.setTextSize(1, 13.0f);
        TextView m2 = wz8.m(linearLayout2, m, zdf.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = m2;
        m2.setSingleLine(true);
        m2.setEllipsize(truncateAt);
        m2.setIncludeFontPadding(false);
        m2.setGravity(16);
        m2.setTextSize(1, 13.0f);
        linearLayout2.addView(m2, zdf.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.d0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, zdf.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        xf0 xf0Var2 = new xf0(context);
        this.e0 = xf0Var2;
        xf0Var2.setRoundRadius(cm.M(8.0f));
        linearLayout3.addView(xf0Var2, zdf.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, zdf.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        wz8.w(textView2, 1, 14.0f);
        TextView m3 = wz8.m(linearLayout4, textView2, zdf.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.h0 = m3;
        m3.setTextSize(1, 14.0f);
        linearLayout4.addView(m3, zdf.t(-1, -2, 55, 0, 0, 0, 0));
        fgd fgdVar = new fgd(context);
        this.J = fgdVar;
        this.y = fgdVar.a;
        Drawable e = y40.e(context, 2131232858);
        this.H = e;
        e.setBounds(0, 0, cm.M(16.0f), cm.M(16.0f));
        Drawable e2 = y40.e(context, 2131232874);
        this.I = e2;
        e2.setBounds(0, 0, cm.M(16.0f), cm.M(16.0f));
        linearLayout.addView(fgdVar, zdf.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable2.setCornerRadius(cm.M(16.0f));
        setBackground(gradientDrawable2);
        updateColors();
    }

    private void setDateBelowNft(boolean z) {
        boolean z2;
        float f;
        float f2;
        View view = this.x;
        LinearLayout linearLayout = (LinearLayout) view.getParent();
        if (linearLayout != null) {
            int indexOfChild = linearLayout.indexOfChild(view);
            View view2 = this.d0;
            if (indexOfChild > linearLayout.indexOfChild(view2)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 != z) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                linearLayout.removeView(view);
                linearLayout.addView(view, linearLayout.indexOfChild(view2) + (z ? 1 : 0), layoutParams);
                if (z) {
                    f = 4.0f;
                } else {
                    f = -2.0f;
                }
                layoutParams2.topMargin = cm.M(f);
                if (z) {
                    f2 = 2.0f;
                } else {
                    f2 = 8.0f;
                }
                layoutParams2.bottomMargin = cm.M(f2);
                layoutParams.topMargin = cm.M(2.0f);
                layoutParams.bottomMargin = cm.M(10.0f);
            }
        }
    }

    private void setIconColor(tw5 tw5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new zkc(tw5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.N = f;
        this.M.setColor(j6c.p1(this.N, j6c.u0(j6c.X5, this.b)));
        c();
        setElevation(cm.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.U) {
            f = 0.0f;
        }
        fgd fgdVar = this.J;
        fgdVar.d = f;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i > 0 && fgdVar.c == null) {
            add addVar = new add(40, fgdVar.getContext(), true);
            fgdVar.c = addVar;
            addVar.setContinuousRotation(300.0f);
            fgdVar.addView(fgdVar.c, zdf.c(40.0f, 40));
        }
        add addVar2 = fgdVar.c;
        if (addVar2 != null && i == 0) {
            addVar2.setPaused(true);
            fgdVar.removeView(fgdVar.c);
            fgdVar.c = null;
        }
        fgdVar.a();
        fgdVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(dlc dlcVar, String str) {
        int indexOf;
        String a = dlcVar.a(str);
        Typeface typeface = wbd.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new wbd(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.X5));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.U6));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        add pendingDiamond;
        boolean z2;
        float e;
        float e2;
        int i;
        if (!z || this.S == null || this.T != f) {
            this.T = f;
            ValueAnimator valueAnimator = this.S;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.S = null;
            }
            if (z && f == 0.0f && this.N > 0.0f && !isAttachedToWindow()) {
                return;
            }
            if (z) {
                float f2 = this.N;
                if (f2 != f) {
                    if (f == 0.0f && f2 > 0.0f && (wallettransaction = this.c0) != null && !wallettransaction.failed && (pendingDiamond = getPendingDiamond()) != null) {
                        RectF a = rfd.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        hfd hfdVar = this.Q;
                        hfdVar.getClass();
                        float f3 = cm.p;
                        for (int i2 = 0; i2 < 56; i2++) {
                            int i3 = i2 % 10;
                            if (i3 <= 6) {
                                e = hfdVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = hfdVar.e(140.0f, 560.0f);
                            } else if (i3 <= 8) {
                                if (hfdVar.b.nextBoolean()) {
                                    i = 1;
                                } else {
                                    i = -1;
                                }
                                e = (hfdVar.e(0.5f, 1.4f) * i) + 3.1415927f;
                                e2 = hfdVar.e(60.0f, 240.0f);
                            } else {
                                e = hfdVar.e(0.0f, 6.2831855f);
                                e2 = hfdVar.e(40.0f, 160.0f);
                            }
                            hfdVar.a(centerX, centerY, e, e2 * f3, hfdVar.e(2.2f, 6.5f) * f3, hfdVar.e(0.8f, 1.4f), 2.4f);
                        }
                        if (!this.a0 && this.U) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.b0 = z2;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N, f);
                    this.S = ofFloat;
                    ofFloat.setDuration(260L);
                    this.S.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.S.addUpdateListener(new grb(this, (byte) 15));
                    this.S.addListener(new ckb(this, (byte) 18));
                    this.S.start();
                    return;
                }
            }
            setPendingProgress(f);
        }
    }

    public final void c() {
        float f = (this.N * 0.035f) + 1.0f;
        setScaleX(((this.O * 0.012f) + 1.0f) * f);
        setScaleY((1.0f - (this.O * 0.04f)) * f);
        setTranslationY(cm.M(4.0f) * this.O);
        float f2 = this.O;
        fgd fgdVar = this.J;
        fgdVar.e = f2;
        fgdVar.a();
    }

    public final void d() {
        j7b j7bVar = this.P;
        if (j7bVar != null) {
            j7bVar.d();
            this.P = null;
        }
        this.O = 0.0f;
        c();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        add pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.b0 && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.b0 = false;
            this.a0 = true;
            RectF a = rfd.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.a0(a.centerX(), a.centerY(), 1.5f);
        }
        hfd hfdVar = this.Q;
        hfdVar.c(canvas);
        if (hfdVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.N;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.R;
            int i = j6c.xi;
            f6c f6cVar = this.b;
            int u0 = j6c.u0(i, f6cVar);
            Paint paint = this.K;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(j6c.u0(j6c.X5, f6cVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(cm.M(52.0f), cm.M(51.0f), cm.M(8.0f) * f, paint);
            paint.setColor(u0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(cm.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(cm.M(52.0f), cm.M(51.0f), cm.M(7.0f) * f, paint);
            e(canvas, ((float) (uptimeMillis % 1000)) * 0.36f, cm.M(4.6f) * f);
            e(canvas, (((float) (uptimeMillis % 6000)) * 0.06f) + 120.0f, cm.M(3.2f) * f);
            float f3 = ((float) (uptimeMillis % 1600)) / 1600.0f;
            float width = getWidth() * 0.5f;
            float g = fr1.g(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = g - f4;
            float f6 = g + f4;
            int i2 = 16777215 & u0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i2, u0, -7346433, i2}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(cm.M(1.5f));
            canvas.drawRoundRect(cm.M(1.0f), cm.M(1.0f), getWidth() - cm.M(1.0f), getHeight() - cm.M(1.0f), cm.M(16.0f), cm.M(16.0f), paint);
            paint.setShader(null);
            if (isAttachedToWindow() && isShown() && getWindowVisibility() == 0) {
                postInvalidateOnAnimation();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.N > 0.0f && (view == this.e || view == this.d)) {
            int save = canvas.save();
            this.L.rewind();
            this.L.addCircle(cm.M(52.0f), cm.M(51.0f), cm.M(10.0f) * this.N, Path.Direction.CW);
            canvas.clipPath(this.L, Region.Op.DIFFERENCE);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restoreToCount(save);
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(cm.M(52.0f), cm.M(51.0f), (((float) Math.cos(radians)) * f2) + cm.M(52.0f), (((float) Math.sin(radians)) * f2) + cm.M(51.0f), this.K);
    }

    public final void f(boolean z) {
        float f;
        this.W = z;
        fgd fgdVar = this.J;
        fgdVar.f = z;
        fgdVar.a();
        if (!this.V && !z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        b(!z, f);
    }

    public final void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public add getPendingDiamond() {
        return this.J.c;
    }

    public final void h(org.telegram.tgnet.tl.TL_wallet.walletTransaction r28, defpackage.dlc r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.elc.h(org.telegram.tgnet.tl.TL_wallet$walletTransaction, dlc, boolean):void");
    }

    public final void i() {
        String M0;
        stb stbVar = this.r;
        removeCallbacks(stbVar);
        if (this.n) {
            int k = ce5.c(this.a).k();
            if (k > 0) {
                M0 = on6.a0(null, null, 2131742467, ce5.a(k));
            } else {
                M0 = on6.M0(2131742466, null);
            }
            this.x.setText(M0);
            if (k > 0 && isAttachedToWindow()) {
                postDelayed(stbVar, 1000L);
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        float f;
        super.onAttachedToWindow();
        if (!this.V && !this.W) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        b(true, f);
        if (this.n) {
            i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        removeCallbacks(this.r);
        d();
        this.Q.a.clear();
        ValueAnimator valueAnimator = this.S;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.S = null;
        }
        this.W = false;
        fgd fgdVar = this.J;
        fgdVar.f = false;
        fgdVar.a();
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.i0 && this.N < 1.0f) {
            Paint.Style style = Paint.Style.FILL;
            Paint paint = this.K;
            paint.setStyle(style);
            paint.setColor(j6c.h0.getColor());
            paint.setAlpha(Math.round((1.0f - this.N) * j6c.h0.getAlpha()));
            if (on6.a0) {
                M = 0.0f;
            } else {
                M = cm.M(71.0f);
            }
            float f = M;
            float height = getHeight() - 1;
            int width = getWidth();
            if (on6.a0) {
                i = cm.M(71.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f, height, width - i, getHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.o0;
        LinearLayout linearLayout = this.d0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            fgd fgdVar = this.J;
            if (fgdVar.getVisibility() == 0) {
                fgdVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE), 0);
                i3 = -(cm.M(8.0f) + fgdVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int u0;
        int i = j6c.X5;
        f6c f6cVar = this.b;
        this.M.setColor(j6c.p1(this.N, j6c.u0(i, f6cVar)));
        this.h.setStroke(cm.M(2.0f), j6c.u0(i, f6cVar));
        int i2 = j6c.A6;
        this.s.setTextColor(j6c.u0(i2, f6cVar));
        this.w.setTextColor(j6c.u0(i2, f6cVar));
        int i3 = j6c.t6;
        this.x.setTextColor(j6c.u0(i3, f6cVar));
        if (this.j0 && !this.V) {
            u0 = j6c.u0(i3, f6cVar);
        } else if (this.k0) {
            u0 = j6c.u0(j6c.dk, f6cVar);
        } else {
            u0 = j6c.u0(i2, f6cVar);
        }
        this.J.a.setTextColor(u0);
        this.I.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        int u02 = j6c.u0(j6c.U6, f6cVar);
        LinearLayout linearLayout = this.d0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != u02) {
                shapeDrawable.getPaint().setColor(u02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(j6c.Y(cm.M(10.0f), u02));
        }
        this.g0.setTextColor(j6c.u0(i2, f6cVar));
        if (!this.n0) {
            i2 = i3;
        }
        this.h0.setTextColor(j6c.u0(i2, f6cVar));
    }
}
