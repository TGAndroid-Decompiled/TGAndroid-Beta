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
public final class dac extends FrameLayout implements kvb {
    public final Drawable E;
    public final Drawable F;
    public final f3d G;
    public final Paint H;
    private final Path I;
    public final GradientDrawable J;
    public float K;
    public float L;
    public jxa M;
    public final g2d N;
    public long O;
    public ValueAnimator P;
    public float Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public TL_wallet.walletTransaction W;
    public final int a;
    public final LinearLayout a0;
    public final nvb b;
    public final gf0 b0;
    public final uc0 c;
    public Drawable c0;
    public final ImageView d;
    public final TextView d0;
    public final gf0 e;
    public final TextView e0;
    public final ImageView f;
    public boolean f0;
    public boolean g0;
    public final GradientDrawable h;
    public boolean h0;
    public boolean i0;
    public ShapeDrawable j0;
    public boolean k0;
    public boolean l0;
    public boolean n;
    public final wub r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public dac(int i, nvb nvbVar, Context context) {
        super(context);
        this.c = new uc0((nvb) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new wub(this, (byte) 12);
        this.H = new Paint(1);
        this.I = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.J = gradientDrawable2;
        this.N = new g2d();
        this.a = i;
        this.b = nvbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, n0f.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        gf0 gf0Var = new gf0(context);
        this.e = gf0Var;
        gf0Var.setRoundRadius(ul.M(23.0f));
        addView(gf0Var, n0f.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232240);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, n0f.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, n0f.d(-1, -1.0f, 119, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, n0f.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(ul.p1("fonts/rmedium.ttf"));
        textView.setMaxWidth(ul.M(120.0f));
        TextView m = er8.m(linearLayout2, textView, n0f.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = m;
        m.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m.setEllipsize(truncateAt);
        m.setIncludeFontPadding(false);
        m.setGravity(16);
        m.setTextSize(1, 13.0f);
        TextView m2 = er8.m(linearLayout2, m, n0f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = m2;
        m2.setSingleLine(true);
        m2.setEllipsize(truncateAt);
        m2.setIncludeFontPadding(false);
        m2.setGravity(16);
        m2.setTextSize(1, 13.0f);
        linearLayout2.addView(m2, n0f.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.a0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, n0f.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        gf0 gf0Var2 = new gf0(context);
        this.b0 = gf0Var2;
        gf0Var2.setRoundRadius(ul.M(8.0f));
        linearLayout3.addView(gf0Var2, n0f.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, n0f.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        er8.v(textView2, 1, 14.0f);
        TextView m3 = er8.m(linearLayout4, textView2, n0f.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.e0 = m3;
        m3.setTextSize(1, 14.0f);
        linearLayout4.addView(m3, n0f.t(-1, -2, 55, 0, 0, 0, 0));
        f3d f3dVar = new f3d(context);
        this.G = f3dVar;
        this.y = f3dVar.a;
        Drawable e = f10.e(context, 2131232851);
        this.E = e;
        e.setBounds(0, 0, ul.M(16.0f), ul.M(16.0f));
        Drawable e2 = f10.e(context, 2131232867);
        this.F = e2;
        e2.setBounds(0, 0, ul.M(16.0f), ul.M(16.0f));
        linearLayout.addView(f3dVar, n0f.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable2.setCornerRadius(ul.M(16.0f));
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
            View view2 = this.a0;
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
                layoutParams2.topMargin = ul.M(f);
                if (z) {
                    f2 = 2.0f;
                } else {
                    f2 = 8.0f;
                }
                layoutParams2.bottomMargin = ul.M(f2);
                layoutParams.topMargin = ul.M(2.0f);
                layoutParams.bottomMargin = ul.M(10.0f);
            }
        }
    }

    private void setIconColor(yp5 yp5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new y9c(yp5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.K = f;
        this.J.setColor(svb.r1(this.K, svb.w0(svb.d6, this.b)));
        c();
        setElevation(ul.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.R) {
            f = 0.0f;
        }
        f3d f3dVar = this.G;
        f3dVar.d = f;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i > 0 && f3dVar.c == null) {
            c0d c0dVar = new c0d(40, f3dVar.getContext(), true);
            f3dVar.c = c0dVar;
            c0dVar.setContinuousRotation(300.0f);
            f3dVar.addView(f3dVar.c, n0f.c(40.0f, 40));
        }
        c0d c0dVar2 = f3dVar.c;
        if (c0dVar2 != null && i == 0) {
            c0dVar2.setPaused(true);
            f3dVar.removeView(f3dVar.c);
            f3dVar.c = null;
        }
        f3dVar.a();
        f3dVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(cac cacVar, String str) {
        int indexOf;
        String a = cacVar.a(str);
        Typeface typeface = xyc.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new xyc(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.d6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.a7));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        c0d pendingDiamond;
        boolean z2;
        float e;
        float e2;
        int i;
        if (!z || this.P == null || this.Q != f) {
            this.Q = f;
            ValueAnimator valueAnimator = this.P;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.P = null;
            }
            if (z && f == 0.0f && this.K > 0.0f && !isAttachedToWindow()) {
                return;
            }
            if (z) {
                float f2 = this.K;
                if (f2 != f) {
                    if (f == 0.0f && f2 > 0.0f && (wallettransaction = this.W) != null && !wallettransaction.failed && (pendingDiamond = getPendingDiamond()) != null) {
                        RectF a = q2d.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        g2d g2dVar = this.N;
                        g2dVar.getClass();
                        float f3 = ul.p;
                        for (int i2 = 0; i2 < 56; i2++) {
                            int i3 = i2 % 10;
                            if (i3 <= 6) {
                                e = g2dVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = g2dVar.e(140.0f, 560.0f);
                            } else if (i3 <= 8) {
                                if (g2dVar.b.nextBoolean()) {
                                    i = 1;
                                } else {
                                    i = -1;
                                }
                                e = (g2dVar.e(0.5f, 1.4f) * i) + 3.1415927f;
                                e2 = g2dVar.e(60.0f, 240.0f);
                            } else {
                                e = g2dVar.e(0.0f, 6.2831855f);
                                e2 = g2dVar.e(40.0f, 160.0f);
                            }
                            g2dVar.a(centerX, centerY, e, e2 * f3, g2dVar.e(2.2f, 6.5f) * f3, g2dVar.e(0.8f, 1.4f), 2.4f);
                        }
                        if (!this.U && this.R) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.V = z2;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.K, f);
                    this.P = ofFloat;
                    ofFloat.setDuration(260L);
                    this.P.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.P.addUpdateListener(new dxb(this, (byte) 10));
                    this.P.addListener(new tcb(this, (byte) 14));
                    this.P.start();
                    return;
                }
            }
            setPendingProgress(f);
        }
    }

    public final void c() {
        float f = (this.K * 0.035f) + 1.0f;
        setScaleX(((this.L * 0.012f) + 1.0f) * f);
        setScaleY((1.0f - (this.L * 0.04f)) * f);
        setTranslationY(ul.M(4.0f) * this.L);
        float f2 = this.L;
        f3d f3dVar = this.G;
        f3dVar.e = f2;
        f3dVar.a();
    }

    public final void d() {
        jxa jxaVar = this.M;
        if (jxaVar != null) {
            jxaVar.d();
            this.M = null;
        }
        this.L = 0.0f;
        c();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        c0d pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.V && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.V = false;
            this.U = true;
            RectF a = q2d.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.a0(a.centerX(), a.centerY(), 1.5f);
        }
        g2d g2dVar = this.N;
        g2dVar.c(canvas);
        if (g2dVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.K;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.O;
            int i = svb.Di;
            nvb nvbVar = this.b;
            int w0 = svb.w0(i, nvbVar);
            Paint paint = this.H;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(svb.w0(svb.d6, nvbVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(ul.M(52.0f), ul.M(51.0f), ul.M(8.0f) * f, paint);
            paint.setColor(w0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(ul.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(ul.M(52.0f), ul.M(51.0f), ul.M(7.0f) * f, paint);
            e(canvas, ((float) (uptimeMillis % 1000)) * 0.36f, ul.M(4.6f) * f);
            e(canvas, (((float) (uptimeMillis % 6000)) * 0.06f) + 120.0f, ul.M(3.2f) * f);
            float f3 = ((float) (uptimeMillis % 1600)) / 1600.0f;
            float width = getWidth() * 0.5f;
            float i2 = iq1.i(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = i2 - f4;
            float f6 = i2 + f4;
            int i3 = 16777215 & w0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i3, w0, -7346433, i3}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(ul.M(1.5f));
            canvas.drawRoundRect(ul.M(1.0f), ul.M(1.0f), getWidth() - ul.M(1.0f), getHeight() - ul.M(1.0f), ul.M(16.0f), ul.M(16.0f), paint);
            paint.setShader(null);
            if (isAttachedToWindow() && isShown() && getWindowVisibility() == 0) {
                postInvalidateOnAnimation();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.K > 0.0f && (view == this.e || view == this.d)) {
            int save = canvas.save();
            this.I.rewind();
            this.I.addCircle(ul.M(52.0f), ul.M(51.0f), ul.M(10.0f) * this.K, Path.Direction.CW);
            canvas.clipPath(this.I, Region.Op.DIFFERENCE);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restoreToCount(save);
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(ul.M(52.0f), ul.M(51.0f), (((float) Math.cos(radians)) * f2) + ul.M(52.0f), (((float) Math.sin(radians)) * f2) + ul.M(51.0f), this.H);
    }

    public final void f(boolean z) {
        float f;
        this.T = z;
        f3d f3dVar = this.G;
        f3dVar.f = z;
        f3dVar.a();
        if (!this.S && !z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        b(!z, f);
    }

    public final void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public c0d getPendingDiamond() {
        return this.G.c;
    }

    public final void h(org.telegram.tgnet.tl.TL_wallet.walletTransaction r28, defpackage.cac r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dac.h(org.telegram.tgnet.tl.TL_wallet$walletTransaction, cac, boolean):void");
    }

    public final void i() {
        String M0;
        wub wubVar = this.r;
        removeCallbacks(wubVar);
        if (this.n) {
            int k = o75.c(this.a).k();
            if (k > 0) {
                M0 = fg6.a0(null, null, 2131742545, o75.a(k));
            } else {
                M0 = fg6.M0(2131742544, null);
            }
            this.x.setText(M0);
            if (k > 0 && isAttachedToWindow()) {
                postDelayed(wubVar, 1000L);
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        float f;
        super.onAttachedToWindow();
        if (!this.S && !this.T) {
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
        this.N.a.clear();
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.P = null;
        }
        this.T = false;
        f3d f3dVar = this.G;
        f3dVar.f = false;
        f3dVar.a();
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.f0 && this.K < 1.0f) {
            Paint.Style style = Paint.Style.FILL;
            Paint paint = this.H;
            paint.setStyle(style);
            paint.setColor(svb.j0.getColor());
            paint.setAlpha(Math.round((1.0f - this.K) * svb.j0.getAlpha()));
            if (fg6.a0) {
                M = 0.0f;
            } else {
                M = ul.M(71.0f);
            }
            float f = M;
            float height = getHeight() - 1;
            int width = getWidth();
            if (fg6.a0) {
                i = ul.M(71.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f, height, width - i, getHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.l0;
        LinearLayout linearLayout = this.a0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            f3d f3dVar = this.G;
            if (f3dVar.getVisibility() == 0) {
                f3dVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE), 0);
                i3 = -(ul.M(8.0f) + f3dVar.getMeasuredWidth());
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
        int w0;
        int i = svb.d6;
        nvb nvbVar = this.b;
        this.J.setColor(svb.r1(this.K, svb.w0(i, nvbVar)));
        this.h.setStroke(ul.M(2.0f), svb.w0(i, nvbVar));
        int i2 = svb.G6;
        this.s.setTextColor(svb.w0(i2, nvbVar));
        this.w.setTextColor(svb.w0(i2, nvbVar));
        int i3 = svb.z6;
        this.x.setTextColor(svb.w0(i3, nvbVar));
        if (this.g0 && !this.S) {
            w0 = svb.w0(i3, nvbVar);
        } else if (this.h0) {
            w0 = svb.w0(svb.jk, nvbVar);
        } else {
            w0 = svb.w0(i2, nvbVar);
        }
        this.G.a.setTextColor(w0);
        this.F.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        int w02 = svb.w0(svb.a7, nvbVar);
        LinearLayout linearLayout = this.a0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != w02) {
                shapeDrawable.getPaint().setColor(w02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(svb.b0(ul.M(10.0f), w02));
        }
        this.d0.setTextColor(svb.w0(i2, nvbVar));
        if (!this.k0) {
            i2 = i3;
        }
        this.e0.setTextColor(svb.w0(i2, nvbVar));
    }
}
