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
public final class m5c extends FrameLayout implements tqb {
    private final Path E;
    public final GradientDrawable F;
    public float G;
    public float H;
    public qsa I;
    public final lxc J;
    public long K;
    public ValueAnimator L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public TL_wallet.walletTransaction S;
    public final LinearLayout T;
    public final df0 U;
    public Drawable V;
    public final TextView W;
    public final int a;
    public final TextView a0;
    public final wqb b;
    public boolean b0;
    public final rc0 c;
    public boolean c0;
    public final ImageView d;
    public boolean d0;
    public final df0 e;
    public boolean e0;
    public final TextView f;
    public ShapeDrawable f0;
    public boolean g0;
    public final TextView h;
    public boolean h0;
    public final TextView n;
    public final TextView r;
    public final Drawable s;
    public final Drawable w;
    public final cyc x;
    public final Paint y;

    public m5c(int i, wqb wqbVar, Context context) {
        super(context);
        this.c = new rc0((wqb) null);
        this.y = new Paint(1);
        this.E = new Path();
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.F = gradientDrawable;
        this.J = new lxc();
        this.a = i;
        this.b = wqbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, dve.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        df0 df0Var = new df0(context);
        this.e = df0Var;
        df0Var.setRoundRadius(hm.L(23.0f));
        addView(df0Var, dve.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, dve.d(-1, -1.0f, 119, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, dve.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(hm.n1("fonts/rmedium.ttf"));
        textView.setMaxWidth(hm.L(120.0f));
        TextView m = um8.m(linearLayout2, textView, dve.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.h = m;
        m.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m.setEllipsize(truncateAt);
        m.setIncludeFontPadding(false);
        m.setGravity(16);
        m.setTextSize(1, 13.0f);
        TextView m2 = um8.m(linearLayout2, m, dve.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.n = m2;
        m2.setSingleLine(true);
        m2.setEllipsize(truncateAt);
        m2.setIncludeFontPadding(false);
        m2.setGravity(16);
        m2.setTextSize(1, 13.0f);
        linearLayout2.addView(m2, dve.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.T = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, dve.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        df0 df0Var2 = new df0(context);
        this.U = df0Var2;
        df0Var2.setRoundRadius(hm.L(8.0f));
        linearLayout3.addView(df0Var2, dve.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, dve.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.W = textView2;
        um8.v(textView2, 1, 14.0f);
        TextView m3 = um8.m(linearLayout4, textView2, dve.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.a0 = m3;
        m3.setTextSize(1, 14.0f);
        linearLayout4.addView(m3, dve.t(-1, -2, 55, 0, 0, 0, 0));
        cyc cycVar = new cyc(context);
        this.x = cycVar;
        this.r = cycVar.a;
        Drawable e = b10.e(context, 2131232844);
        this.s = e;
        e.setBounds(0, 0, hm.L(16.0f), hm.L(16.0f));
        Drawable e2 = b10.e(context, 2131232860);
        this.w = e2;
        e2.setBounds(0, 0, hm.L(16.0f), hm.L(16.0f));
        linearLayout.addView(cycVar, dve.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable.setCornerRadius(hm.L(16.0f));
        setBackground(gradientDrawable);
        updateColors();
    }

    private void setDateBelowNft(boolean z) {
        boolean z2;
        float f;
        float f2;
        View view = this.n;
        LinearLayout linearLayout = (LinearLayout) view.getParent();
        if (linearLayout != null) {
            int indexOfChild = linearLayout.indexOfChild(view);
            View view2 = this.T;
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
                layoutParams2.topMargin = hm.L(f);
                if (z) {
                    f2 = 2.0f;
                } else {
                    f2 = 8.0f;
                }
                layoutParams2.bottomMargin = hm.L(f2);
                layoutParams.topMargin = hm.L(2.0f);
                layoutParams.bottomMargin = hm.L(10.0f);
            }
        }
    }

    private void setIconColor(in5 in5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new h5c(in5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.G = f;
        this.F.setColor(brb.p1(this.G, brb.v0(brb.d6, this.b)));
        c();
        setElevation(hm.L(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.N) {
            f = 0.0f;
        }
        cyc cycVar = this.x;
        cycVar.d = f;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i > 0 && cycVar.c == null) {
            evc evcVar = new evc(40, cycVar.getContext(), true);
            cycVar.c = evcVar;
            evcVar.setContinuousRotation(300.0f);
            cycVar.addView(cycVar.c, dve.c(40.0f, 40));
        }
        evc evcVar2 = cycVar.c;
        if (evcVar2 != null && i == 0) {
            evcVar2.setPaused(true);
            cycVar.removeView(cycVar.c);
            cycVar.c = null;
        }
        cycVar.a();
        cycVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(l5c l5cVar, String str) {
        int indexOf;
        String a = l5cVar.a(str);
        Typeface typeface = ztc.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new ztc(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.d6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.a7));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        evc pendingDiamond;
        boolean z2;
        float e;
        float e2;
        int i;
        if (!z || this.L == null || this.M != f) {
            this.M = f;
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            if (z && f == 0.0f && this.G > 0.0f && !isAttachedToWindow()) {
                return;
            }
            if (z) {
                float f2 = this.G;
                if (f2 != f) {
                    if (f == 0.0f && f2 > 0.0f && (wallettransaction = this.S) != null && !wallettransaction.failed && (pendingDiamond = getPendingDiamond()) != null) {
                        RectF a = vxc.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        lxc lxcVar = this.J;
                        lxcVar.getClass();
                        float f3 = hm.p;
                        for (int i2 = 0; i2 < 56; i2++) {
                            int i3 = i2 % 10;
                            if (i3 <= 6) {
                                e = lxcVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = lxcVar.e(140.0f, 560.0f);
                            } else if (i3 <= 8) {
                                if (lxcVar.b.nextBoolean()) {
                                    i = 1;
                                } else {
                                    i = -1;
                                }
                                e = (lxcVar.e(0.5f, 1.4f) * i) + 3.1415927f;
                                e2 = lxcVar.e(60.0f, 240.0f);
                            } else {
                                e = lxcVar.e(0.0f, 6.2831855f);
                                e2 = lxcVar.e(40.0f, 160.0f);
                            }
                            lxcVar.a(centerX, centerY, e, e2 * f3, lxcVar.e(2.2f, 6.5f) * f3, lxcVar.e(0.8f, 1.4f), 2.4f);
                        }
                        if (!this.Q && this.N) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.R = z2;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G, f);
                    this.L = ofFloat;
                    ofFloat.setDuration(260L);
                    this.L.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.L.addUpdateListener(new w1c(this, (byte) 4));
                    this.L.addListener(new ocb(this, (byte) 10));
                    this.L.start();
                    return;
                }
            }
            setPendingProgress(f);
        }
    }

    public final void c() {
        float f = (this.G * 0.035f) + 1.0f;
        setScaleX(((this.H * 0.012f) + 1.0f) * f);
        setScaleY((1.0f - (this.H * 0.04f)) * f);
        setTranslationY(hm.L(4.0f) * this.H);
        float f2 = this.H;
        cyc cycVar = this.x;
        cycVar.e = f2;
        cycVar.a();
    }

    public final void d() {
        qsa qsaVar = this.I;
        if (qsaVar != null) {
            qsaVar.d();
            this.I = null;
        }
        this.H = 0.0f;
        c();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        evc pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.R && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.R = false;
            this.Q = true;
            RectF a = vxc.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.a0(a.centerX(), a.centerY(), 1.5f);
        }
        lxc lxcVar = this.J;
        lxcVar.c(canvas);
        if (lxcVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.G;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.K;
            int i = brb.Fi;
            wqb wqbVar = this.b;
            int v0 = brb.v0(i, wqbVar);
            Paint paint = this.y;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(brb.v0(brb.d6, wqbVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(hm.L(52.0f), hm.L(51.0f), hm.L(8.0f) * f, paint);
            paint.setColor(v0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(hm.L(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(hm.L(52.0f), hm.L(51.0f), hm.L(7.0f) * f, paint);
            e(canvas, ((float) (uptimeMillis % 1000)) * 0.36f, hm.L(4.6f) * f);
            e(canvas, (((float) (uptimeMillis % 6000)) * 0.06f) + 120.0f, hm.L(3.2f) * f);
            float f3 = ((float) (uptimeMillis % 1600)) / 1600.0f;
            float width = getWidth() * 0.5f;
            float g = bq1.g(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = g - f4;
            float f6 = g + f4;
            int i2 = 16777215 & v0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i2, v0, -7346433, i2}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(hm.L(1.5f));
            canvas.drawRoundRect(hm.L(1.0f), hm.L(1.0f), getWidth() - hm.L(1.0f), getHeight() - hm.L(1.0f), hm.L(16.0f), hm.L(16.0f), paint);
            paint.setShader(null);
            if (isAttachedToWindow() && isShown() && getWindowVisibility() == 0) {
                postInvalidateOnAnimation();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.G > 0.0f && (view == this.e || view == this.d)) {
            int save = canvas.save();
            this.E.rewind();
            this.E.addCircle(hm.L(52.0f), hm.L(51.0f), hm.L(10.0f) * this.G, Path.Direction.CW);
            canvas.clipPath(this.E, Region.Op.DIFFERENCE);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restoreToCount(save);
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(hm.L(52.0f), hm.L(51.0f), (((float) Math.cos(radians)) * f2) + hm.L(52.0f), (((float) Math.sin(radians)) * f2) + hm.L(51.0f), this.y);
    }

    public final void f(boolean z) {
        float f;
        this.P = z;
        cyc cycVar = this.x;
        cycVar.f = z;
        cycVar.a();
        if (!this.O && !z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        b(!z, f);
    }

    public final void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public evc getPendingDiamond() {
        return this.x.c;
    }

    public final void h(org.telegram.tgnet.tl.TL_wallet.walletTransaction r28, defpackage.l5c r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m5c.h(org.telegram.tgnet.tl.TL_wallet$walletTransaction, l5c, boolean):void");
    }

    @Override
    public final void onAttachedToWindow() {
        float f;
        super.onAttachedToWindow();
        if (!this.O && !this.P) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        b(true, f);
    }

    @Override
    public final void onDetachedFromWindow() {
        d();
        this.J.a.clear();
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.L = null;
        }
        this.P = false;
        cyc cycVar = this.x;
        cycVar.f = false;
        cycVar.a();
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float L;
        int i;
        super.onDraw(canvas);
        if (this.b0 && this.G < 1.0f) {
            Paint.Style style = Paint.Style.FILL;
            Paint paint = this.y;
            paint.setStyle(style);
            paint.setColor(brb.j0.getColor());
            paint.setAlpha(Math.round((1.0f - this.G) * brb.j0.getAlpha()));
            if (nd6.a0) {
                L = 0.0f;
            } else {
                L = hm.L(71.0f);
            }
            float f = L;
            float height = getHeight() - 1;
            int width = getWidth();
            if (nd6.a0) {
                i = hm.L(71.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f, height, width - i, getHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.h0;
        LinearLayout linearLayout = this.T;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            cyc cycVar = this.x;
            if (cycVar.getVisibility() == 0) {
                cycVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE), 0);
                i3 = -(hm.L(8.0f) + cycVar.getMeasuredWidth());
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
        int i = brb.d6;
        wqb wqbVar = this.b;
        this.F.setColor(brb.p1(this.G, brb.v0(i, wqbVar)));
        int i2 = brb.G6;
        this.f.setTextColor(brb.v0(i2, wqbVar));
        this.h.setTextColor(brb.v0(i2, wqbVar));
        int i3 = brb.z6;
        this.n.setTextColor(brb.v0(i3, wqbVar));
        if (this.c0 && !this.O) {
            v0 = brb.v0(i3, wqbVar);
        } else if (this.d0) {
            v0 = brb.v0(brb.lk, wqbVar);
        } else {
            v0 = brb.v0(i2, wqbVar);
        }
        this.x.a.setTextColor(v0);
        this.w.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        int v02 = brb.v0(brb.a7, wqbVar);
        LinearLayout linearLayout = this.T;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != v02) {
                shapeDrawable.getPaint().setColor(v02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(brb.b0(hm.L(10.0f), v02));
        }
        this.W.setTextColor(brb.v0(i2, wqbVar));
        if (!this.g0) {
            i2 = i3;
        }
        this.a0.setTextColor(brb.v0(i2, wqbVar));
    }
}
