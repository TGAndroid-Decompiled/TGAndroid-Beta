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
public final class o7c extends FrameLayout implements vsb {
    public final Drawable E;
    public final Drawable F;
    public final n0d G;
    public final Paint H;
    private final Path I;
    public final GradientDrawable J;
    public float K;
    public float L;
    public tua M;
    public final pzc N;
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
    public final ysb b;
    public final ne0 b0;
    public final bc0 c;
    public Drawable c0;
    public final ImageView d;
    public final TextView d0;
    public final ne0 e;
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
    public final ixb r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public o7c(int i, ysb ysbVar, Context context) {
        super(context);
        this.c = new bc0((ysb) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new ixb(this, (byte) 6);
        this.H = new Paint(1);
        this.I = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.J = gradientDrawable2;
        this.N = new pzc();
        this.a = i;
        this.b = ysbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, uxe.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ne0 ne0Var = new ne0(context);
        this.e = ne0Var;
        ne0Var.setRoundRadius(gl.M(23.0f));
        addView(ne0Var, uxe.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232240);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, uxe.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, uxe.d(-1, -1.0f, 119, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, uxe.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o1("fonts/rmedium.ttf"));
        textView.setMaxWidth(gl.M(120.0f));
        TextView m = yo8.m(linearLayout2, textView, uxe.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = m;
        m.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m.setEllipsize(truncateAt);
        m.setIncludeFontPadding(false);
        m.setGravity(16);
        m.setTextSize(1, 13.0f);
        TextView m2 = yo8.m(linearLayout2, m, uxe.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = m2;
        m2.setSingleLine(true);
        m2.setEllipsize(truncateAt);
        m2.setIncludeFontPadding(false);
        m2.setGravity(16);
        m2.setTextSize(1, 13.0f);
        linearLayout2.addView(m2, uxe.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.a0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, uxe.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        ne0 ne0Var2 = new ne0(context);
        this.b0 = ne0Var2;
        ne0Var2.setRoundRadius(gl.M(8.0f));
        linearLayout3.addView(ne0Var2, uxe.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, uxe.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        yo8.v(textView2, 1, 14.0f);
        TextView m3 = yo8.m(linearLayout4, textView2, uxe.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.e0 = m3;
        m3.setTextSize(1, 14.0f);
        linearLayout4.addView(m3, uxe.t(-1, -2, 55, 0, 0, 0, 0));
        n0d n0dVar = new n0d(context);
        this.G = n0dVar;
        this.y = n0dVar.a;
        Drawable e = m00.e(context, 2131232846);
        this.E = e;
        e.setBounds(0, 0, gl.M(16.0f), gl.M(16.0f));
        Drawable e2 = m00.e(context, 2131232862);
        this.F = e2;
        e2.setBounds(0, 0, gl.M(16.0f), gl.M(16.0f));
        linearLayout.addView(n0dVar, uxe.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable2.setCornerRadius(gl.M(16.0f));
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
                layoutParams2.topMargin = gl.M(f);
                if (z) {
                    f2 = 2.0f;
                } else {
                    f2 = 8.0f;
                }
                layoutParams2.bottomMargin = gl.M(f2);
                layoutParams.topMargin = gl.M(2.0f);
                layoutParams.bottomMargin = gl.M(10.0f);
            }
        }
    }

    private void setIconColor(po5 po5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new j7c(po5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.K = f;
        this.J.setColor(ctb.p1(this.K, ctb.v0(ctb.d6, this.b)));
        c();
        setElevation(gl.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.R) {
            f = 0.0f;
        }
        n0d n0dVar = this.G;
        n0dVar.d = f;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i > 0 && n0dVar.c == null) {
            ixc ixcVar = new ixc(40, n0dVar.getContext(), true);
            n0dVar.c = ixcVar;
            ixcVar.setContinuousRotation(300.0f);
            n0dVar.addView(n0dVar.c, uxe.c(40.0f, 40));
        }
        ixc ixcVar2 = n0dVar.c;
        if (ixcVar2 != null && i == 0) {
            ixcVar2.setPaused(true);
            n0dVar.removeView(n0dVar.c);
            n0dVar.c = null;
        }
        n0dVar.a();
        n0dVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(n7c n7cVar, String str) {
        int indexOf;
        String a = n7cVar.a(str);
        Typeface typeface = dwc.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new dwc(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.d6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.a7));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        ixc pendingDiamond;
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
                        RectF a = a0d.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        pzc pzcVar = this.N;
                        pzcVar.getClass();
                        float f3 = gl.p;
                        for (int i2 = 0; i2 < 56; i2++) {
                            int i3 = i2 % 10;
                            if (i3 <= 6) {
                                e = pzcVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = pzcVar.e(140.0f, 560.0f);
                            } else if (i3 <= 8) {
                                if (pzcVar.b.nextBoolean()) {
                                    i = 1;
                                } else {
                                    i = -1;
                                }
                                e = (pzcVar.e(0.5f, 1.4f) * i) + 3.1415927f;
                                e2 = pzcVar.e(60.0f, 240.0f);
                            } else {
                                e = pzcVar.e(0.0f, 6.2831855f);
                                e2 = pzcVar.e(40.0f, 160.0f);
                            }
                            pzcVar.a(centerX, centerY, e, e2 * f3, pzcVar.e(2.2f, 6.5f) * f3, pzcVar.e(0.8f, 1.4f), 2.4f);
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
                    this.P.addUpdateListener(new y1c(this, (byte) 6));
                    this.P.addListener(new qeb(this, (byte) 10));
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
        setTranslationY(gl.M(4.0f) * this.L);
        float f2 = this.L;
        n0d n0dVar = this.G;
        n0dVar.e = f2;
        n0dVar.a();
    }

    public final void d() {
        tua tuaVar = this.M;
        if (tuaVar != null) {
            tuaVar.d();
            this.M = null;
        }
        this.L = 0.0f;
        c();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ixc pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.V && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.V = false;
            this.U = true;
            RectF a = a0d.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.a0(a.centerX(), a.centerY(), 1.5f);
        }
        pzc pzcVar = this.N;
        pzcVar.c(canvas);
        if (pzcVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.K;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.O;
            int i = ctb.Fi;
            ysb ysbVar = this.b;
            int v0 = ctb.v0(i, ysbVar);
            Paint paint = this.H;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(ctb.v0(ctb.d6, ysbVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(gl.M(52.0f), gl.M(51.0f), gl.M(8.0f) * f, paint);
            paint.setColor(v0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(gl.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(gl.M(52.0f), gl.M(51.0f), gl.M(7.0f) * f, paint);
            e(canvas, ((float) (uptimeMillis % 1000)) * 0.36f, gl.M(4.6f) * f);
            e(canvas, (((float) (uptimeMillis % 6000)) * 0.06f) + 120.0f, gl.M(3.2f) * f);
            float f3 = ((float) (uptimeMillis % 1600)) / 1600.0f;
            float width = getWidth() * 0.5f;
            float g = pp1.g(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = g - f4;
            float f6 = g + f4;
            int i2 = 16777215 & v0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i2, v0, -7346433, i2}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(gl.M(1.5f));
            canvas.drawRoundRect(gl.M(1.0f), gl.M(1.0f), getWidth() - gl.M(1.0f), getHeight() - gl.M(1.0f), gl.M(16.0f), gl.M(16.0f), paint);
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
            this.I.addCircle(gl.M(52.0f), gl.M(51.0f), gl.M(10.0f) * this.K, Path.Direction.CW);
            canvas.clipPath(this.I, Region.Op.DIFFERENCE);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restoreToCount(save);
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(gl.M(52.0f), gl.M(51.0f), (((float) Math.cos(radians)) * f2) + gl.M(52.0f), (((float) Math.sin(radians)) * f2) + gl.M(51.0f), this.H);
    }

    public final void f(boolean z) {
        float f;
        this.T = z;
        n0d n0dVar = this.G;
        n0dVar.f = z;
        n0dVar.a();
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

    public ixc getPendingDiamond() {
        return this.G.c;
    }

    public final void h(org.telegram.tgnet.tl.TL_wallet.walletTransaction r28, defpackage.n7c r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o7c.h(org.telegram.tgnet.tl.TL_wallet$walletTransaction, n7c, boolean):void");
    }

    public final void i() {
        String M0;
        ixb ixbVar = this.r;
        removeCallbacks(ixbVar);
        if (this.n) {
            int k = f65.c(this.a).k();
            if (k > 0) {
                M0 = ve6.a0(null, null, 2131742595, f65.a(k));
            } else {
                M0 = ve6.M0(2131742594, null);
            }
            this.x.setText(M0);
            if (k > 0 && isAttachedToWindow()) {
                postDelayed(ixbVar, 1000L);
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
        n0d n0dVar = this.G;
        n0dVar.f = false;
        n0dVar.a();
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
            paint.setColor(ctb.j0.getColor());
            paint.setAlpha(Math.round((1.0f - this.K) * ctb.j0.getAlpha()));
            if (ve6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(71.0f);
            }
            float f = M;
            float height = getHeight() - 1;
            int width = getWidth();
            if (ve6.a0) {
                i = gl.M(71.0f);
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
            n0d n0dVar = this.G;
            if (n0dVar.getVisibility() == 0) {
                n0dVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE), 0);
                i3 = -(gl.M(8.0f) + n0dVar.getMeasuredWidth());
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
        int v0;
        int i = ctb.d6;
        ysb ysbVar = this.b;
        this.J.setColor(ctb.p1(this.K, ctb.v0(i, ysbVar)));
        this.h.setStroke(gl.M(2.0f), ctb.v0(i, ysbVar));
        int i2 = ctb.G6;
        this.s.setTextColor(ctb.v0(i2, ysbVar));
        this.w.setTextColor(ctb.v0(i2, ysbVar));
        int i3 = ctb.z6;
        this.x.setTextColor(ctb.v0(i3, ysbVar));
        if (this.g0 && !this.S) {
            v0 = ctb.v0(i3, ysbVar);
        } else if (this.h0) {
            v0 = ctb.v0(ctb.lk, ysbVar);
        } else {
            v0 = ctb.v0(i2, ysbVar);
        }
        this.G.a.setTextColor(v0);
        this.F.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        int v02 = ctb.v0(ctb.a7, ysbVar);
        LinearLayout linearLayout = this.a0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != v02) {
                shapeDrawable.getPaint().setColor(v02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(ctb.b0(gl.M(10.0f), v02));
        }
        this.d0.setTextColor(ctb.v0(i2, ysbVar));
        if (!this.k0) {
            i2 = i3;
        }
        this.e0.setTextColor(ctb.v0(i2, ysbVar));
    }
}
