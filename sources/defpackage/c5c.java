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
public final class c5c extends FrameLayout implements hqb {
    private final Path E;
    public final GradientDrawable F;
    public float G;
    public float H;
    public hsa I;
    public final bxc J;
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
    public final de0 U;
    public Drawable V;
    public final TextView W;
    public final int a;
    public final TextView a0;
    public final kqb b;
    public boolean b0;
    public final rb0 c;
    public boolean c0;
    public final ImageView d;
    public boolean d0;
    public final de0 e;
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
    public final sxc x;
    public final Paint y;

    public c5c(int i, kqb kqbVar, Context context) {
        super(context);
        this.c = new rb0((kqb) null);
        this.y = new Paint(1);
        this.E = new Path();
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.F = gradientDrawable;
        this.J = new bxc();
        this.a = i;
        this.b = kqbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, que.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        de0 de0Var = new de0(context);
        this.e = de0Var;
        de0Var.setRoundRadius(gl.M(23.0f));
        addView(de0Var, que.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, que.d(-1, -1.0f, 119, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, que.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o1("fonts/rmedium.ttf"));
        textView.setMaxWidth(gl.M(120.0f));
        TextView m = km8.m(linearLayout2, textView, que.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.h = m;
        m.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m.setEllipsize(truncateAt);
        m.setIncludeFontPadding(false);
        m.setGravity(16);
        m.setTextSize(1, 13.0f);
        TextView m2 = km8.m(linearLayout2, m, que.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.n = m2;
        m2.setSingleLine(true);
        m2.setEllipsize(truncateAt);
        m2.setIncludeFontPadding(false);
        m2.setGravity(16);
        m2.setTextSize(1, 13.0f);
        linearLayout2.addView(m2, que.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.T = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, que.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        de0 de0Var2 = new de0(context);
        this.U = de0Var2;
        de0Var2.setRoundRadius(gl.M(8.0f));
        linearLayout3.addView(de0Var2, que.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, que.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.W = textView2;
        km8.v(textView2, 1, 14.0f);
        TextView m3 = km8.m(linearLayout4, textView2, que.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.a0 = m3;
        m3.setTextSize(1, 14.0f);
        linearLayout4.addView(m3, que.t(-1, -2, 55, 0, 0, 0, 0));
        sxc sxcVar = new sxc(context);
        this.x = sxcVar;
        this.r = sxcVar.a;
        Drawable e = b00.e(context, 2131232846);
        this.s = e;
        e.setBounds(0, 0, gl.M(16.0f), gl.M(16.0f));
        Drawable e2 = b00.e(context, 2131232862);
        this.w = e2;
        e2.setBounds(0, 0, gl.M(16.0f), gl.M(16.0f));
        linearLayout.addView(sxcVar, que.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable.setCornerRadius(gl.M(16.0f));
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

    private void setIconColor(nm5 nm5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new x4c(nm5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.G = f;
        this.F.setColor(pqb.p1(this.G, pqb.v0(pqb.d6, this.b)));
        c();
        setElevation(gl.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.N) {
            f = 0.0f;
        }
        sxc sxcVar = this.x;
        sxcVar.d = f;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i > 0 && sxcVar.c == null) {
            uuc uucVar = new uuc(40, sxcVar.getContext(), true);
            sxcVar.c = uucVar;
            uucVar.setContinuousRotation(300.0f);
            sxcVar.addView(sxcVar.c, que.c(40.0f, 40));
        }
        uuc uucVar2 = sxcVar.c;
        if (uucVar2 != null && i == 0) {
            uucVar2.setPaused(true);
            sxcVar.removeView(sxcVar.c);
            sxcVar.c = null;
        }
        sxcVar.a();
        sxcVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(b5c b5cVar, String str) {
        int indexOf;
        String a = b5cVar.a(str);
        Typeface typeface = ptc.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new ptc(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.d6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.a7));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        uuc pendingDiamond;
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
                        RectF a = lxc.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        bxc bxcVar = this.J;
                        bxcVar.getClass();
                        float f3 = gl.p;
                        for (int i2 = 0; i2 < 56; i2++) {
                            int i3 = i2 % 10;
                            if (i3 <= 6) {
                                e = bxcVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = bxcVar.e(140.0f, 560.0f);
                            } else if (i3 <= 8) {
                                if (bxcVar.b.nextBoolean()) {
                                    i = 1;
                                } else {
                                    i = -1;
                                }
                                e = (bxcVar.e(0.5f, 1.4f) * i) + 3.1415927f;
                                e2 = bxcVar.e(60.0f, 240.0f);
                            } else {
                                e = bxcVar.e(0.0f, 6.2831855f);
                                e2 = bxcVar.e(40.0f, 160.0f);
                            }
                            bxcVar.a(centerX, centerY, e, e2 * f3, bxcVar.e(2.2f, 6.5f) * f3, bxcVar.e(0.8f, 1.4f), 2.4f);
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
                    this.L.addUpdateListener(new h2c(this, (byte) 2));
                    this.L.addListener(new epb(this, (byte) 8));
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
        setTranslationY(gl.M(4.0f) * this.H);
        float f2 = this.H;
        sxc sxcVar = this.x;
        sxcVar.e = f2;
        sxcVar.a();
    }

    public final void d() {
        hsa hsaVar = this.I;
        if (hsaVar != null) {
            hsaVar.d();
            this.I = null;
        }
        this.H = 0.0f;
        c();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        uuc pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.R && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.R = false;
            this.Q = true;
            RectF a = lxc.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.a0(a.centerX(), a.centerY(), 1.5f);
        }
        bxc bxcVar = this.J;
        bxcVar.c(canvas);
        if (bxcVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.G;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.K;
            int i = pqb.Fi;
            kqb kqbVar = this.b;
            int v0 = pqb.v0(i, kqbVar);
            Paint paint = this.y;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(pqb.v0(pqb.d6, kqbVar));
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
            float g = dp1.g(width, 2.0f, getWidth(), f3, -width);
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
        if (this.G > 0.0f && (view == this.e || view == this.d)) {
            int save = canvas.save();
            this.E.rewind();
            this.E.addCircle(gl.M(52.0f), gl.M(51.0f), gl.M(10.0f) * this.G, Path.Direction.CW);
            canvas.clipPath(this.E, Region.Op.DIFFERENCE);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restoreToCount(save);
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(gl.M(52.0f), gl.M(51.0f), (((float) Math.cos(radians)) * f2) + gl.M(52.0f), (((float) Math.sin(radians)) * f2) + gl.M(51.0f), this.y);
    }

    public final void f(boolean z) {
        float f;
        this.P = z;
        sxc sxcVar = this.x;
        sxcVar.f = z;
        sxcVar.a();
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

    public uuc getPendingDiamond() {
        return this.x.c;
    }

    public final void h(org.telegram.tgnet.tl.TL_wallet.walletTransaction r28, defpackage.b5c r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c5c.h(org.telegram.tgnet.tl.TL_wallet$walletTransaction, b5c, boolean):void");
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
        sxc sxcVar = this.x;
        sxcVar.f = false;
        sxcVar.a();
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.b0 && this.G < 1.0f) {
            Paint.Style style = Paint.Style.FILL;
            Paint paint = this.y;
            paint.setStyle(style);
            paint.setColor(pqb.j0.getColor());
            paint.setAlpha(Math.round((1.0f - this.G) * pqb.j0.getAlpha()));
            if (sc6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(71.0f);
            }
            float f = M;
            float height = getHeight() - 1;
            int width = getWidth();
            if (sc6.a0) {
                i = gl.M(71.0f);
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
            sxc sxcVar = this.x;
            if (sxcVar.getVisibility() == 0) {
                sxcVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE), 0);
                i3 = -(gl.M(8.0f) + sxcVar.getMeasuredWidth());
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
        int i = pqb.d6;
        kqb kqbVar = this.b;
        this.F.setColor(pqb.p1(this.G, pqb.v0(i, kqbVar)));
        int i2 = pqb.G6;
        this.f.setTextColor(pqb.v0(i2, kqbVar));
        this.h.setTextColor(pqb.v0(i2, kqbVar));
        int i3 = pqb.z6;
        this.n.setTextColor(pqb.v0(i3, kqbVar));
        if (this.c0 && !this.O) {
            v0 = pqb.v0(i3, kqbVar);
        } else if (this.d0) {
            v0 = pqb.v0(pqb.lk, kqbVar);
        } else {
            v0 = pqb.v0(i2, kqbVar);
        }
        this.x.a.setTextColor(v0);
        this.w.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        int v02 = pqb.v0(pqb.a7, kqbVar);
        LinearLayout linearLayout = this.T;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != v02) {
                shapeDrawable.getPaint().setColor(v02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(pqb.b0(gl.M(10.0f), v02));
        }
        this.W.setTextColor(pqb.v0(i2, kqbVar));
        if (!this.g0) {
            i2 = i3;
        }
        this.a0.setTextColor(pqb.v0(i2, kqbVar));
    }
}
