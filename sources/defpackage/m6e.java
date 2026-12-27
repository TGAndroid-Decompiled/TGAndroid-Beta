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
public final class m6e extends FrameLayout implements hrd {
    public final Drawable H;
    public final Drawable I;
    public final b2f J;
    public final Paint K;
    private final Path L;
    public final GradientDrawable M;
    public float N;
    public float O;
    public z8b P;
    public final e1f Q;
    public long R;
    public ValueAnimator S;
    public float T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final krd b;
    public boolean b0;
    public final je0 c;
    public TL_wallet.walletTransaction c0;
    public final ImageView d;
    public final LinearLayout d0;
    public final vg0 e;
    public final vg0 e0;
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
    public final oub r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public m6e(int i, krd krdVar, Context context) {
        super(context);
        this.c = new je0((krd) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new oub(this, (byte) 28);
        this.K = new Paint(1);
        this.L = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.M = gradientDrawable2;
        this.Q = new e1f();
        this.a = i;
        this.b = krdVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, tzg.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        vg0 vg0Var = new vg0(context);
        this.e = vg0Var;
        vg0Var.setRoundRadius(an.M(23.0f));
        addView(vg0Var, tzg.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232247);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, tzg.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, tzg.d(-1, -1.0f, 119, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, tzg.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(an.r1("fonts/rmedium.ttf"));
        textView.setMaxWidth(an.M(120.0f));
        TextView l = de9.l(linearLayout2, textView, tzg.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = l;
        l.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        l.setEllipsize(truncateAt);
        l.setIncludeFontPadding(false);
        l.setGravity(16);
        l.setTextSize(1, 13.0f);
        TextView l2 = de9.l(linearLayout2, l, tzg.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = l2;
        l2.setSingleLine(true);
        l2.setEllipsize(truncateAt);
        l2.setIncludeFontPadding(false);
        l2.setGravity(16);
        l2.setTextSize(1, 13.0f);
        linearLayout2.addView(l2, tzg.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.d0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, tzg.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        vg0 vg0Var2 = new vg0(context);
        this.e0 = vg0Var2;
        vg0Var2.setRoundRadius(an.M(8.0f));
        linearLayout3.addView(vg0Var2, tzg.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, tzg.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        g19.w(textView2, 1, 14.0f);
        TextView l3 = de9.l(linearLayout4, textView2, tzg.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.h0 = l3;
        l3.setTextSize(1, 14.0f);
        linearLayout4.addView(l3, tzg.t(-1, -2, 55, 0, 0, 0, 0));
        b2f b2fVar = new b2f(context);
        this.J = b2fVar;
        this.y = b2fVar.a;
        Drawable e = w50.e(context, 2131232859);
        this.H = e;
        e.setBounds(0, 0, an.M(16.0f), an.M(16.0f));
        Drawable e2 = w50.e(context, 2131232875);
        this.I = e2;
        e2.setBounds(0, 0, an.M(16.0f), an.M(16.0f));
        linearLayout.addView(b2fVar, tzg.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable2.setCornerRadius(an.M(16.0f));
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
                layoutParams2.topMargin = an.M(f);
                if (z) {
                    f2 = 2.0f;
                } else {
                    f2 = 8.0f;
                }
                layoutParams2.bottomMargin = an.M(f2);
                layoutParams.topMargin = an.M(2.0f);
                layoutParams.bottomMargin = an.M(10.0f);
            }
        }
    }

    private void setIconColor(rx5 rx5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new h6e(rx5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.N = f;
        this.M.setColor(ord.q1(this.N, ord.u0(ord.X5, this.b)));
        c();
        setElevation(an.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.U) {
            f = 0.0f;
        }
        b2f b2fVar = this.J;
        b2fVar.d = f;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i > 0 && b2fVar.c == null) {
            vye vyeVar = new vye(40, b2fVar.getContext(), true);
            b2fVar.c = vyeVar;
            vyeVar.setContinuousRotation(300.0f);
            b2fVar.addView(b2fVar.c, tzg.c(40.0f, 40));
        }
        vye vyeVar2 = b2fVar.c;
        if (vyeVar2 != null && i == 0) {
            vyeVar2.setPaused(true);
            b2fVar.removeView(b2fVar.c);
            b2fVar.c = null;
        }
        b2fVar.a();
        b2fVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(l6e l6eVar, String str) {
        int indexOf;
        String a = l6eVar.a(str);
        Typeface typeface = qxe.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new qxe(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.X5));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.U6));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        vye pendingDiamond;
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
                        RectF a = o1f.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        e1f e1fVar = this.Q;
                        e1fVar.getClass();
                        float f3 = an.p;
                        for (int i2 = 0; i2 < 56; i2++) {
                            int i3 = i2 % 10;
                            if (i3 <= 6) {
                                e = e1fVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = e1fVar.e(140.0f, 560.0f);
                            } else if (i3 <= 8) {
                                if (e1fVar.b.nextBoolean()) {
                                    i = 1;
                                } else {
                                    i = -1;
                                }
                                e = (e1fVar.e(0.5f, 1.4f) * i) + 3.1415927f;
                                e2 = e1fVar.e(60.0f, 240.0f);
                            } else {
                                e = e1fVar.e(0.0f, 6.2831855f);
                                e2 = e1fVar.e(40.0f, 160.0f);
                            }
                            e1fVar.a(centerX, centerY, e, e2 * f3, e1fVar.e(2.2f, 6.5f) * f3, e1fVar.e(0.8f, 1.4f), 2.4f);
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
                    this.S.addUpdateListener(new yrb(this, (byte) 17));
                    this.S.addListener(new wcb(this, (byte) 21));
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
        setTranslationY(an.M(4.0f) * this.O);
        float f2 = this.O;
        b2f b2fVar = this.J;
        b2fVar.e = f2;
        b2fVar.a();
    }

    public final void d() {
        z8b z8bVar = this.P;
        if (z8bVar != null) {
            z8bVar.d();
            this.P = null;
        }
        this.O = 0.0f;
        c();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        vye pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.b0 && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.b0 = false;
            this.a0 = true;
            RectF a = o1f.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.b0(a.centerX(), a.centerY(), 1.5f);
        }
        e1f e1fVar = this.Q;
        e1fVar.c(canvas);
        if (e1fVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.N;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.R;
            int i = ord.xi;
            krd krdVar = this.b;
            int u0 = ord.u0(i, krdVar);
            Paint paint = this.K;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(ord.u0(ord.X5, krdVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(an.M(52.0f), an.M(51.0f), an.M(8.0f) * f, paint);
            paint.setColor(u0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(an.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(an.M(52.0f), an.M(51.0f), an.M(7.0f) * f, paint);
            e(canvas, ((float) (uptimeMillis % 1000)) * 0.36f, an.M(4.6f) * f);
            e(canvas, (((float) (uptimeMillis % 6000)) * 0.06f) + 120.0f, an.M(3.2f) * f);
            float f3 = ((float) (uptimeMillis % 1600)) / 1600.0f;
            float width = getWidth() * 0.5f;
            float g = xr1.g(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = g - f4;
            float f6 = g + f4;
            int i2 = 16777215 & u0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i2, u0, -7346433, i2}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(an.M(1.5f));
            canvas.drawRoundRect(an.M(1.0f), an.M(1.0f), getWidth() - an.M(1.0f), getHeight() - an.M(1.0f), an.M(16.0f), an.M(16.0f), paint);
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
            this.L.addCircle(an.M(52.0f), an.M(51.0f), an.M(10.0f) * this.N, Path.Direction.CW);
            canvas.clipPath(this.L, Region.Op.DIFFERENCE);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restoreToCount(save);
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(an.M(52.0f), an.M(51.0f), (((float) Math.cos(radians)) * f2) + an.M(52.0f), (((float) Math.sin(radians)) * f2) + an.M(51.0f), this.K);
    }

    public final void f(boolean z) {
        float f;
        this.W = z;
        b2f b2fVar = this.J;
        b2fVar.f = z;
        b2fVar.a();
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

    public vye getPendingDiamond() {
        return this.J.c;
    }

    public final void h(org.telegram.tgnet.tl.TL_wallet.walletTransaction r28, defpackage.l6e r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m6e.h(org.telegram.tgnet.tl.TL_wallet$walletTransaction, l6e, boolean):void");
    }

    public final void i() {
        String M0;
        oub oubVar = this.r;
        removeCallbacks(oubVar);
        if (this.n) {
            int o = df5.e(this.a).o();
            if (o > 0) {
                M0 = qo6.a0(null, null, 2131742394, df5.c(o));
            } else {
                M0 = qo6.M0(2131742393, null);
            }
            this.x.setText(M0);
            if (o > 0 && isAttachedToWindow()) {
                postDelayed(oubVar, 1000L);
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
        b2f b2fVar = this.J;
        b2fVar.f = false;
        b2fVar.a();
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
            paint.setColor(ord.h0.getColor());
            paint.setAlpha(Math.round((1.0f - this.N) * ord.h0.getAlpha()));
            if (qo6.a0) {
                M = 0.0f;
            } else {
                M = an.M(71.0f);
            }
            float f = M;
            float height = getHeight() - 1;
            int width = getWidth();
            if (qo6.a0) {
                i = an.M(71.0f);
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
            b2f b2fVar = this.J;
            if (b2fVar.getVisibility() == 0) {
                b2fVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE), 0);
                i3 = -(an.M(8.0f) + b2fVar.getMeasuredWidth());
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
        int i = ord.X5;
        krd krdVar = this.b;
        this.M.setColor(ord.q1(this.N, ord.u0(i, krdVar)));
        this.h.setStroke(an.M(2.0f), ord.u0(i, krdVar));
        int i2 = ord.A6;
        this.s.setTextColor(ord.u0(i2, krdVar));
        this.w.setTextColor(ord.u0(i2, krdVar));
        int i3 = ord.t6;
        this.x.setTextColor(ord.u0(i3, krdVar));
        if (this.j0 && !this.V) {
            u0 = ord.u0(i3, krdVar);
        } else if (this.k0) {
            u0 = ord.u0(ord.dk, krdVar);
        } else {
            u0 = ord.u0(i2, krdVar);
        }
        this.J.a.setTextColor(u0);
        this.I.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        int u02 = ord.u0(ord.U6, krdVar);
        LinearLayout linearLayout = this.d0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != u02) {
                shapeDrawable.getPaint().setColor(u02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(ord.Z(an.M(10.0f), u02));
        }
        this.g0.setTextColor(ord.u0(i2, krdVar));
        if (!this.n0) {
            i2 = i3;
        }
        this.h0.setTextColor(ord.u0(i2, krdVar));
    }
}
