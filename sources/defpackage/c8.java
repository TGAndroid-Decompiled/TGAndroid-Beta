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
public class c8 extends FrameLayout implements tue {
    public int H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public PorterDuffColorFilter M;
    public rq9 N;
    public int O;
    public boolean P;
    public boolean Q;
    public int R;
    public final wue S;
    public Runnable T;
    public int U;
    public int V;
    public boolean W;
    public final on a;
    public ValueAnimator a0;
    public TextView b;
    public boolean b0;
    public final d79 c;
    public int c0;
    public boolean d;
    public float d0;
    public xg2 e;
    public ImageView f;
    public wf0 h;
    public int n;
    public int r;
    public PorterDuff.Mode s;
    public int w;
    public int x;
    public int y;

    public c8(int i, wue wueVar, Context context, boolean z, boolean z2) {
        super(context);
        int i2;
        int i3 = ave.y8;
        this.x = i3;
        int i4 = ave.z8;
        this.y = i4;
        int i5 = ave.C5;
        this.H = i5;
        this.O = 12;
        this.R = 48;
        this.d0 = 1.0f;
        this.S = wueVar;
        this.P = z;
        this.Q = z2;
        this.n = ave.u0(i3, wueVar);
        this.r = ave.u0(i4, wueVar);
        this.s = PorterDuff.Mode.MULTIPLY;
        int u0 = ave.u0(i5, wueVar);
        this.w = u0;
        this.I = this.n;
        this.J = this.r;
        this.K = u0;
        m();
        setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.r, PorterDuff.Mode.SRC_IN);
        this.M = porterDuffColorFilter;
        imageView.setColorFilter(porterDuffColorFilter);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView((View) imageView, g2i.e(-2, 40, i2 | 16));
        on onVar = new on(context);
        this.a = onVar;
        onVar.setLines(1);
        onVar.setSingleLine(true);
        onVar.setGravity(3);
        onVar.setEllipsize(TextUtils.TruncateAt.END);
        onVar.setTextColor(this.n);
        onVar.setTextSize(1, 16.0f);
        addView(onVar, g2i.e(-2, -2, (rf6.a0 ? 5 : 3) | 16));
        this.d = rf6.a0;
        a(i);
    }

    public final void a(int i) {
        int i2;
        int M;
        int i3;
        int M2;
        if (i > 0) {
            xg2 xg2Var = new xg2(26, this.S, getContext());
            this.e = xg2Var;
            xg2Var.setDrawUnchecked(false);
            this.e.b(-1, -1, ave.y8);
            this.e.setDrawBackgroundAsArc(-1);
            on onVar = this.a;
            int i4 = 3;
            if (i == 1) {
                boolean z = rf6.a0;
                this.d = !z;
                xg2 xg2Var2 = this.e;
                if (z) {
                    i4 = 5;
                }
                addView(xg2Var2, g2i.e(26, -1, i4 | 16));
                if (!rf6.a0) {
                    i3 = pm.M(34.0f);
                } else {
                    i3 = 0;
                }
                if (!rf6.a0) {
                    M2 = 0;
                } else {
                    M2 = pm.M(34.0f);
                }
                onVar.setPadding(i3, 0, M2, 0);
                return;
            }
            xg2 xg2Var3 = this.e;
            if (!rf6.a0) {
                i4 = 5;
            }
            addView(xg2Var3, g2i.e(26, -1, i4 | 16));
            if (rf6.a0) {
                i2 = pm.M(34.0f);
            } else {
                i2 = 0;
            }
            if (rf6.a0) {
                M = 0;
            } else {
                M = pm.M(34.0f);
            }
            onVar.setPadding(i2, 0, M, 0);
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
        int i3 = this.H;
        if (i3 >= 0) {
            hashSet.add(Integer.valueOf(i3));
        }
    }

    public final void b() {
        Runnable runnable = this.T;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void c(int i, int i2) {
        wue wueVar = this.S;
        d(ave.u0(i, wueVar), ave.u0(i2, wueVar));
        this.x = i;
        this.y = i2;
        this.I = this.n;
        this.J = this.r;
    }

    public final void d(int i, int i2) {
        setTextColor(i);
        setIconColor(i2);
    }

    public final void e(int i, int i2) {
        if (this.U == i && this.V == i2) {
            return;
        }
        int paddingTop = getPaddingTop() - this.U;
        int paddingBottom = getPaddingBottom() - this.V;
        this.U = i;
        this.V = i2;
        super.setPadding(getPaddingLeft(), paddingTop + i, getPaddingRight(), paddingBottom + i2);
        requestLayout();
    }

    public final void f(final int i, final int i2, final int i3, boolean z) {
        float f;
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = 0.0f;
        if (this.b0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        this.a0 = ofFloat;
        this.b0 = z;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                int i4 = i;
                int i5 = i3;
                int f3 = en2.f(floatValue, i4, i5);
                c8 c8Var = c8.this;
                c8Var.setTextColor(f3);
                c8Var.setIconColor(en2.f(floatValue, i2, i5));
            }
        });
        this.a0.addListener(new b8(this, z, i, i3, i2));
        this.a0.setInterpolator(t43.h);
        this.a0.start();
    }

    public final void g(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = 0.0f;
        if (this.b0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        this.a0 = ofFloat;
        this.b0 = z;
        ofFloat.addUpdateListener(new f0(this, (byte) 2));
        this.a0.addListener(new a8(this, z, (byte) 0));
        this.a0.setInterpolator(t43.h);
        this.a0.start();
    }

    public xg2 getCheckView() {
        return this.e;
    }

    public int getIconResId() {
        return this.c0;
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

    public on getTextView() {
        return this.a;
    }

    public final void h(int i, PorterDuff.Mode mode) {
        if (this.r == i && this.s == mode) {
            return;
        }
        this.r = i;
        this.s = mode;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        this.M = porterDuffColorFilter;
        this.c.setColorFilter(porterDuffColorFilter);
        this.L = true;
    }

    public final void i(float f, int i) {
        this.d0 = f;
        setSelectorColor(ave.q1(f, ave.u0(i, this.S)));
        this.H = i;
        this.K = this.w;
    }

    public final void j(int i, CharSequence charSequence) {
        k(charSequence, i, null);
    }

    public final void k(CharSequence charSequence, int i, Drawable drawable) {
        float f;
        int M;
        int i2;
        on onVar = this.a;
        onVar.setText(charSequence);
        d79 d79Var = this.c;
        if (i == 0 && drawable == null && this.e == null) {
            this.c0 = 0;
            d79Var.setVisibility(4);
            onVar.setPadding(0, 0, 0, 0);
            return;
        }
        if (drawable != null) {
            this.c0 = 0;
            d79Var.setImageDrawable(drawable);
        } else {
            this.c0 = i;
            d79Var.setImageResource(i);
        }
        d79Var.setVisibility(0);
        float f2 = 0.0f;
        if (this.d) {
            if (this.e != null) {
                M = pm.M(43.0f);
            } else {
                M = 0;
            }
        } else {
            if (i == 0 && drawable == null) {
                f = 0.0f;
            } else {
                f = 43.0f;
            }
            M = pm.M(f);
        }
        if (this.d) {
            if (i != 0 || drawable != null) {
                f2 = 43.0f;
            }
            i2 = pm.M(f2);
        } else if (this.e != null) {
            i2 = pm.M(43.0f);
        } else {
            i2 = 0;
        }
        onVar.setPadding(M, 0, i2, 0);
    }

    public final void l(CharSequence charSequence, tq5 tq5Var, String str, ijb ijbVar, mkb mkbVar) {
        int M;
        int M2;
        int i;
        on onVar = this.a;
        onVar.setText(charSequence);
        if (this.d && this.e == null) {
            M = 0;
        } else {
            M = pm.M(43.0f);
        }
        if (this.d || this.e != null) {
            M2 = pm.M(43.0f);
        } else {
            M2 = 0;
        }
        onVar.setPadding(M, 0, M2, 0);
        if (this.h == null) {
            wf0 wf0Var = new wf0(getContext());
            this.h = wf0Var;
            wf0Var.setRoundRadius(pm.M(5.0f));
            wf0 wf0Var2 = this.h;
            if (rf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            addView(wf0Var2, g2i.e(28, 28, i | 16));
        }
        this.c.setVisibility(4);
        this.h.n(tq5Var, str, ijbVar, mkbVar);
    }

    public void m() {
        int i;
        int i2 = this.w;
        int i3 = 0;
        if (this.P) {
            i = this.O;
        } else {
            i = 0;
        }
        if (this.Q) {
            i3 = this.O;
        }
        rq9 W = ave.W(i2, i, i3);
        this.N = W;
        setBackground(W);
    }

    public final void n(int i, boolean z, boolean z2) {
        if (this.P == z && this.Q == z2 && this.O == i) {
            return;
        }
        this.P = z;
        this.Q = z2;
        this.O = i;
        m();
    }

    public final void o(boolean z, boolean z2) {
        if (this.P == z && this.Q == z2) {
            return;
        }
        this.P = z;
        this.Q = z2;
        m();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(isEnabled());
        xg2 xg2Var = this.e;
        if (xg2Var != null && xg2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.e.a.q);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        int i3 = this.U + this.V;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(this.R) + i3, 1073741824));
        if (this.W && this.a.getLayout().getLineCount() > 1) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(this.R + 8) + i3, 1073741824));
        }
    }

    public void setAnimatedIcon(int i) {
        this.c0 = 0;
        this.c.f(i, 24, 24, null);
    }

    public void setCheckColor(int i) {
        this.e.b(-1, -1, i);
    }

    public void setChecked(boolean z) {
        xg2 xg2Var = this.e;
        if (xg2Var == null) {
            return;
        }
        xg2Var.a(z, true);
    }

    public void setEmojiCacheType(int i) {
        this.a.setCacheType(i);
    }

    public void setIcon(Drawable drawable) {
        this.c0 = 0;
        this.c.setImageDrawable(drawable);
    }

    public void setIconColor(int i) {
        h(i, PorterDuff.Mode.SRC_IN);
    }

    public void setIconColorImage(int i) {
        wf0 wf0Var = this.h;
        if (wf0Var != null) {
            wf0Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
    }

    public void setItemHeight(int i) {
        this.R = i;
    }

    public void setMultiline(boolean z) {
        on onVar = this.a;
        onVar.setLines(2);
        if (z) {
            onVar.setTextSize(1, 14.0f);
        } else {
            this.W = true;
        }
        onVar.setSingleLine(false);
        onVar.setGravity(16);
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2 + this.U, i3, i4 + this.V);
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
            if (rf6.a0) {
                this.f.setScaleX(-1.0f);
            }
            ImageView imageView2 = this.f;
            if (rf6.a0) {
                i4 = 3;
            } else {
                i4 = 5;
            }
            addView(imageView2, g2i.e(24, -1, i4 | 16));
        }
        on onVar = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) onVar.getLayoutParams();
        boolean z = rf6.a0;
        ImageView imageView3 = this.f;
        if (z) {
            if (imageView3 != null) {
                i3 = pm.M(32.0f);
            } else {
                i3 = 0;
            }
            layoutParams.leftMargin = i3;
        } else {
            if (imageView3 != null) {
                i2 = pm.M(32.0f);
            } else {
                i2 = 0;
            }
            layoutParams.rightMargin = i2;
        }
        onVar.setLayoutParams(layoutParams);
        float f2 = 18.0f;
        if (rf6.a0) {
            f = 8.0f;
        } else {
            f = 18.0f;
        }
        int M = pm.M(f);
        if (!rf6.a0) {
            f2 = 8.0f;
        }
        setPadding(M, 0, pm.M(f2), 0);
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
            if (this.N != null) {
                Drawable background = getBackground();
                rq9 rq9Var = this.N;
                if (background == rq9Var) {
                    ave.G1(rq9Var, i, true);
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
            bwe.X(this.b, ave.Ji, this.S);
            this.b.setVisibility(8);
            this.b.setTextSize(1, 13.0f);
            TextView textView2 = this.b;
            if (rf6.a0) {
                M = 0;
            } else {
                M = pm.M(43.0f);
            }
            if (rf6.a0) {
                i = pm.M(43.0f);
            } else {
                i = 0;
            }
            textView2.setPadding(M, 0, i, 0);
            TextView textView3 = this.b;
            if (rf6.a0) {
                i4 = 5;
            }
            addView(textView3, g2i.d(-2, -2.0f, i4 | 16, 0.0f, 10.0f, 0.0f, 0.0f));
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
            on onVar = this.a;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) onVar.getLayoutParams();
            if (!isEmpty) {
                i3 = pm.M(10.0f);
            }
            layoutParams.bottomMargin = i3;
            onVar.setLayoutParams(layoutParams);
        }
        this.b.setText(charSequence);
    }

    public void setSubtextColor(int i) {
        TextView textView = this.b;
        if (textView != null) {
            bwe.q(textView);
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
        d79 d79Var;
        PorterDuff.Mode mode;
        on onVar;
        try {
            int i = this.x;
            wue wueVar = this.S;
            if (i >= 0 && this.n == this.I && (onVar = this.a) != null && onVar.getCurrentTextColor() == this.n) {
                int u0 = ave.u0(this.x, wueVar);
                setTextColor(u0);
                this.I = u0;
            }
            if (this.y >= 0 && this.r == this.J && (d79Var = this.c) != null && d79Var.getColorFilter() == this.M) {
                int u02 = ave.u0(this.y, wueVar);
                if (u02 != this.r) {
                    this.r = u02;
                    if (!this.L || (mode = this.s) == null) {
                        mode = PorterDuff.Mode.SRC_IN;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, mode);
                    this.M = porterDuffColorFilter;
                    d79Var.setColorFilter(porterDuffColorFilter);
                    ImageView imageView = this.f;
                    if (imageView != null) {
                        imageView.setColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                    }
                }
                this.J = u02;
            }
            int i2 = this.H;
            if (i2 >= 0 && this.w == this.K) {
                int q1 = ave.q1(this.d0, ave.u0(i2, wueVar));
                if (q1 != this.w) {
                    this.w = q1;
                    Drawable background = getBackground();
                    if (background == this.N && (background instanceof RippleDrawable)) {
                        ((RippleDrawable) background).setColor(ColorStateList.valueOf(q1));
                    }
                }
                this.K = q1;
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public void setIcon(int i) {
        this.c0 = i;
        this.c.setImageResource(i);
    }

    public c8(wue wueVar, Context context, boolean z, boolean z2) {
        this(0, wueVar, context, z, z2);
    }

    public c8(Context context, boolean z, boolean z2) {
        this(0, null, context, z, z2);
    }
}
