package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class c8 extends FrameLayout implements fwb {
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public PorterDuffColorFilter J;
    public pg0 K;
    public int L;
    public boolean M;
    public boolean N;
    public int O;
    public final iwb P;
    public Runnable Q;
    public int R;
    public int S;
    public boolean T;
    public ValueAnimator U;
    public boolean V;
    public int W;
    public final an a;
    public float a0;
    public TextView b;
    public final la9 c;
    public boolean d;
    public mi2 e;
    public ImageView f;
    public lf0 h;
    public int n;
    public int r;
    public PorterDuff.Mode s;
    public int w;
    public int x;
    public int y;

    public c8(int i, iwb iwbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i2;
        int i3 = nwb.E8;
        this.x = i3;
        int i4 = nwb.F8;
        this.y = i4;
        int i5 = nwb.I5;
        this.E = i5;
        this.L = 12;
        this.O = 48;
        this.a0 = 1.0f;
        iwb b1 = nwb.b1(iwbVar);
        this.P = b1;
        this.M = z;
        this.N = z2;
        this.n = nwb.w0(i3, b1);
        this.r = nwb.w0(i4, b1);
        this.s = PorterDuff.Mode.MULTIPLY;
        int w0 = nwb.w0(i5, b1);
        this.w = w0;
        this.F = this.n;
        this.G = this.r;
        this.H = w0;
        m();
        setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.r, PorterDuff.Mode.SRC_IN);
        this.J = porterDuffColorFilter;
        imageView.setColorFilter(porterDuffColorFilter);
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView((View) imageView, k1f.e(-2, 40, i2 | 16));
        an anVar = new an(context);
        this.a = anVar;
        anVar.setLines(1);
        anVar.setSingleLine(true);
        anVar.setGravity(3);
        anVar.setEllipsize(TextUtils.TruncateAt.END);
        anVar.setTextColor(this.n);
        anVar.setTextSize(1, 16.0f);
        addView(anVar, k1f.e(-2, -2, (kh6.a0 ? 5 : 3) | 16));
        this.d = kh6.a0;
        a(i);
    }

    public final void a(int i) {
        int i2;
        int M;
        int i3;
        int M2;
        if (i > 0) {
            mi2 mi2Var = new mi2(26, this.P, getContext());
            this.e = mi2Var;
            mi2Var.setDrawUnchecked(false);
            this.e.b(-1, -1, nwb.E8);
            this.e.setDrawBackgroundAsArc(-1);
            an anVar = this.a;
            int i4 = 3;
            if (i == 1) {
                boolean z = kh6.a0;
                this.d = !z;
                mi2 mi2Var2 = this.e;
                if (z) {
                    i4 = 5;
                }
                addView(mi2Var2, k1f.e(26, -1, i4 | 16));
                if (!kh6.a0) {
                    i3 = bm.M(34.0f);
                } else {
                    i3 = 0;
                }
                if (!kh6.a0) {
                    M2 = 0;
                } else {
                    M2 = bm.M(34.0f);
                }
                anVar.setPadding(i3, 0, M2, 0);
                return;
            }
            mi2 mi2Var3 = this.e;
            if (!kh6.a0) {
                i4 = 5;
            }
            addView(mi2Var3, k1f.e(26, -1, i4 | 16));
            if (kh6.a0) {
                i2 = bm.M(34.0f);
            } else {
                i2 = 0;
            }
            if (kh6.a0) {
                M = 0;
            } else {
                M = bm.M(34.0f);
            }
            anVar.setPadding(i2, 0, M, 0);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        int i = this.x;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
        int i2 = this.y;
        if (i2 >= 0) {
            hashSet.add(Integer.valueOf(i2));
        }
        int i3 = this.E;
        if (i3 >= 0) {
            hashSet.add(Integer.valueOf(i3));
        }
    }

    public final void b() {
        Runnable runnable = this.Q;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void c(int i, int i2) {
        iwb iwbVar = this.P;
        d(nwb.w0(i, iwbVar), nwb.w0(i2, iwbVar));
        this.x = i;
        this.y = i2;
        this.F = this.n;
        this.G = this.r;
    }

    public final void d(int i, int i2) {
        setTextColor(i);
        setIconColor(i2);
    }

    public final void e(int i, int i2) {
        if (this.R == i && this.S == i2) {
            return;
        }
        int paddingTop = getPaddingTop() - this.R;
        int paddingBottom = getPaddingBottom() - this.S;
        this.R = i;
        this.S = i2;
        super.setPadding(getPaddingLeft(), paddingTop + i, getPaddingRight(), paddingBottom + i2);
        requestLayout();
    }

    public final void f(final int i, final int i2, final int i3, boolean z) {
        float f;
        ValueAnimator valueAnimator = this.U;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = 0.0f;
        if (this.V) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        this.U = ofFloat;
        this.V = z;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                int i4 = i;
                int i5 = i3;
                int f3 = vo2.f(floatValue, i4, i5);
                c8 c8Var = c8.this;
                c8Var.setTextColor(f3);
                c8Var.setIconColor(vo2.f(floatValue, i2, i5));
            }
        });
        this.U.addListener(new b8(this, z, i, i3, i2));
        this.U.setInterpolator(t63.h);
        this.U.start();
    }

    public final void g(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.U;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = 0.0f;
        if (this.V) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        this.U = ofFloat;
        this.V = z;
        ofFloat.addUpdateListener(new g0(this, (byte) 2));
        this.U.addListener(new a8((byte) 0, this, z));
        this.U.setInterpolator(t63.h);
        this.U.start();
    }

    public mi2 getCheckView() {
        return this.e;
    }

    public int getIconResId() {
        return this.W;
    }

    public ImageView getImageView() {
        return this.c;
    }

    public ImageView getRightIcon() {
        return this.f;
    }

    public TextView getSubtextView() {
        return this.b;
    }

    public an getTextView() {
        return this.a;
    }

    public final void h(int i, PorterDuff.Mode mode) {
        if (this.r == i && this.s == mode) {
            return;
        }
        this.r = i;
        this.s = mode;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        this.J = porterDuffColorFilter;
        this.c.setColorFilter(porterDuffColorFilter);
        this.I = true;
    }

    public final void i(float f, int i) {
        this.a0 = f;
        setSelectorColor(nwb.r1(f, nwb.w0(i, this.P)));
        this.E = i;
        this.H = this.w;
    }

    public final void j(int i, CharSequence charSequence) {
        k(charSequence, i, null);
    }

    public final void k(CharSequence charSequence, int i, Drawable drawable) {
        float f;
        int M;
        int i2;
        an anVar = this.a;
        anVar.setText(charSequence);
        la9 la9Var = this.c;
        if (i == 0 && drawable == null && this.e == null) {
            this.W = 0;
            la9Var.setVisibility(4);
            anVar.setPadding(0, 0, 0, 0);
            return;
        }
        if (drawable != null) {
            this.W = 0;
            la9Var.setImageDrawable(drawable);
        } else {
            this.W = i;
            la9Var.setImageResource(i);
        }
        la9Var.setVisibility(0);
        float f2 = 0.0f;
        if (this.d) {
            if (this.e != null) {
                M = bm.M(43.0f);
            } else {
                M = 0;
            }
        } else {
            if (i == 0 && drawable == null) {
                f = 0.0f;
            } else {
                f = 43.0f;
            }
            M = bm.M(f);
        }
        if (this.d) {
            if (i != 0 || drawable != null) {
                f2 = 43.0f;
            }
            i2 = bm.M(f2);
        } else if (this.e != null) {
            i2 = bm.M(43.0f);
        } else {
            i2 = 0;
        }
        anVar.setPadding(M, 0, i2, 0);
    }

    public final void l(CharSequence charSequence, ws5 ws5Var, String str, tob tobVar, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        int M;
        int M2;
        int i;
        an anVar = this.a;
        anVar.setText(charSequence);
        if (this.d && this.e == null) {
            M = 0;
        } else {
            M = bm.M(43.0f);
        }
        if (this.d || this.e != null) {
            M2 = bm.M(43.0f);
        } else {
            M2 = 0;
        }
        anVar.setPadding(M, 0, M2, 0);
        if (this.h == null) {
            lf0 lf0Var = new lf0(getContext());
            this.h = lf0Var;
            lf0Var.setRoundRadius(bm.M(5.0f));
            lf0 lf0Var2 = this.h;
            if (kh6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            addView(lf0Var2, k1f.e(28, 28, i | 16));
        }
        this.c.setVisibility(4);
        this.h.n(ws5Var, str, tobVar, tL_attachMenuBot);
    }

    public void m() {
        int i;
        int i2 = this.w;
        int i3 = 0;
        if (this.M) {
            i = this.L;
        } else {
            i = 0;
        }
        if (this.N) {
            i3 = this.L;
        }
        pg0 Y = nwb.Y(i2, i, i3);
        this.K = Y;
        setBackground(Y);
    }

    public final void n(int i, boolean z, boolean z2) {
        if (this.M == z && this.N == z2 && this.L == i) {
            return;
        }
        this.M = z;
        this.N = z2;
        this.L = i;
        m();
    }

    public final void o(boolean z, boolean z2) {
        if (this.M == z && this.N == z2) {
            return;
        }
        this.M = z;
        this.N = z2;
        m();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(isEnabled());
        mi2 mi2Var = this.e;
        if (mi2Var != null && mi2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.e.a.q);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        int i3 = this.R + this.S;
        super.onMeasure(i, js8.B(this.O, i3, 1073741824));
        if (this.T && this.a.getLayout().getLineCount() > 1) {
            super.onMeasure(i, js8.B(this.O + 8, i3, 1073741824));
        }
    }

    public void setAnimatedIcon(int i) {
        this.W = 0;
        this.c.f(i, 24, 24, null);
    }

    public void setCheckColor(int i) {
        this.e.b(-1, -1, i);
    }

    public void setChecked(boolean z) {
        mi2 mi2Var = this.e;
        if (mi2Var == null) {
            return;
        }
        mi2Var.a(z, true);
    }

    public void setEmojiCacheType(int i) {
        this.a.setCacheType(i);
    }

    public void setIcon(Drawable drawable) {
        this.W = 0;
        this.c.setImageDrawable(drawable);
    }

    public void setIconColor(int i) {
        h(i, PorterDuff.Mode.SRC_IN);
    }

    public void setIconColorImage(int i) {
        lf0 lf0Var = this.h;
        if (lf0Var != null) {
            lf0Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
    }

    public void setItemHeight(int i) {
        this.O = i;
    }

    public void setMultiline(boolean z) {
        an anVar = this.a;
        anVar.setLines(2);
        if (z) {
            anVar.setTextSize(1, 14.0f);
        } else {
            this.T = true;
        }
        anVar.setSingleLine(false);
        anVar.setGravity(16);
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2 + this.R, i3, i4 + this.S);
    }

    public void setRightIcon(int i) {
        int i2;
        float f;
        int i3;
        int i4;
        if (this.f == null) {
            ImageView imageView = new ImageView(getContext());
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.f.setColorFilter(this.r, PorterDuff.Mode.MULTIPLY);
            if (kh6.a0) {
                this.f.setScaleX(-1.0f);
            }
            ImageView imageView2 = this.f;
            if (kh6.a0) {
                i4 = 3;
            } else {
                i4 = 5;
            }
            addView(imageView2, k1f.e(24, -1, i4 | 16));
        }
        an anVar = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) anVar.getLayoutParams();
        boolean z = kh6.a0;
        ImageView imageView3 = this.f;
        if (z) {
            if (imageView3 != null) {
                i3 = bm.M(32.0f);
            } else {
                i3 = 0;
            }
            layoutParams.leftMargin = i3;
        } else {
            if (imageView3 != null) {
                i2 = bm.M(32.0f);
            } else {
                i2 = 0;
            }
            layoutParams.rightMargin = i2;
        }
        anVar.setLayoutParams(layoutParams);
        float f2 = 18.0f;
        if (kh6.a0) {
            f = 8.0f;
        } else {
            f = 18.0f;
        }
        int M = bm.M(f);
        if (!kh6.a0) {
            f2 = 8.0f;
        }
        setPadding(M, 0, bm.M(f2), 0);
        ImageView imageView4 = this.f;
        if (i == 0) {
            imageView4.setVisibility(8);
            return;
        }
        imageView4.setVisibility(0);
        this.f.setImageResource(i);
    }

    public void setSelectorColor(int i) {
        if (this.w != i) {
            this.w = i;
            if (this.K != null) {
                Drawable background = getBackground();
                pg0 pg0Var = this.K;
                if (background == pg0Var) {
                    nwb.H1(pg0Var, i, true);
                    return;
                }
            }
            m();
        }
    }

    public void setSubtext(CharSequence charSequence) {
        int M;
        int i;
        int i2 = 8;
        boolean z = true;
        int i3 = 0;
        if (this.b == null) {
            TextView textView = new TextView(getContext());
            this.b = textView;
            textView.setLines(1);
            this.b.setSingleLine(true);
            int i4 = 3;
            this.b.setGravity(3);
            this.b.setEllipsize(TextUtils.TruncateAt.END);
            lxb.X(this.b, nwb.Pi, this.P);
            this.b.setVisibility(8);
            this.b.setTextSize(1, 13.0f);
            TextView textView2 = this.b;
            if (kh6.a0) {
                M = 0;
            } else {
                M = bm.M(43.0f);
            }
            if (kh6.a0) {
                i = bm.M(43.0f);
            } else {
                i = 0;
            }
            textView2.setPadding(M, 0, i, 0);
            TextView textView3 = this.b;
            if (kh6.a0) {
                i4 = 5;
            }
            addView(textView3, k1f.d(-2, -2.0f, i4 | 16, 0.0f, 10.0f, 0.0f, 0.0f));
        }
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        if (this.b.getVisibility() != 0) {
            z = false;
        }
        if (z2 != z) {
            TextView textView4 = this.b;
            if (!isEmpty) {
                i2 = 0;
            }
            textView4.setVisibility(i2);
            an anVar = this.a;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) anVar.getLayoutParams();
            if (!isEmpty) {
                i3 = bm.M(10.0f);
            }
            layoutParams.bottomMargin = i3;
            anVar.setLayoutParams(layoutParams);
        }
        this.b.setText(charSequence);
    }

    public void setSubtextColor(int i) {
        TextView textView = this.b;
        if (textView != null) {
            lxb.q(textView);
            this.b.setTextColor(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public void setTextColor(int i) {
        if (this.n != i) {
            this.n = i;
            this.a.setTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        la9 la9Var;
        PorterDuff.Mode mode;
        an anVar;
        try {
            int i = this.x;
            iwb iwbVar = this.P;
            if (i >= 0 && this.n == this.F && (anVar = this.a) != null && anVar.getCurrentTextColor() == this.n) {
                int w0 = nwb.w0(this.x, iwbVar);
                setTextColor(w0);
                this.F = w0;
            }
            if (this.y >= 0 && this.r == this.G && (la9Var = this.c) != null && la9Var.getColorFilter() == this.J) {
                int w02 = nwb.w0(this.y, iwbVar);
                if (w02 != this.r) {
                    this.r = w02;
                    if (!this.I || (mode = this.s) == null) {
                        mode = PorterDuff.Mode.SRC_IN;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(w02, mode);
                    this.J = porterDuffColorFilter;
                    la9Var.setColorFilter(porterDuffColorFilter);
                    ImageView imageView = this.f;
                    if (imageView != null) {
                        imageView.setColorFilter(w02, PorterDuff.Mode.MULTIPLY);
                    }
                }
                this.G = w02;
            }
            int i2 = this.E;
            if (i2 >= 0 && this.w == this.H) {
                int r1 = nwb.r1(this.a0, nwb.w0(i2, iwbVar));
                if (r1 != this.w) {
                    this.w = r1;
                    Drawable background = getBackground();
                    if (background == this.K && (background instanceof RippleDrawable)) {
                        ((RippleDrawable) background).setColor(ColorStateList.valueOf(r1));
                    }
                }
                this.H = r1;
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public void setIcon(int i) {
        this.W = i;
        this.c.setImageResource(i);
    }

    public c8(iwb iwbVar, Context context, boolean z, boolean z2) {
        this(0, iwbVar, context, z, z2);
    }

    public c8(Context context, boolean z, boolean z2) {
        this(0, null, context, z, z2);
    }
}
