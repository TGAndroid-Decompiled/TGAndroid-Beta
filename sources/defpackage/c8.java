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
public class c8 extends FrameLayout implements e8c {
    public int H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public PorterDuffColorFilter M;
    public l4a N;
    public int O;
    public boolean P;
    public boolean Q;
    public int R;
    public final h8c S;
    public Runnable T;
    public int U;
    public int V;
    public boolean W;
    public final bo a;
    public ValueAnimator a0;
    public TextView b;
    public boolean b0;
    public final yj9 c;
    public int c0;
    public boolean d;
    public float d0;
    public fl2 e;
    public ImageView f;
    public yg0 h;
    public int n;
    public int r;
    public PorterDuff.Mode s;
    public int w;
    public int x;
    public int y;

    public c8(int i, h8c h8cVar, Context context, boolean z, boolean z2) {
        super(context);
        int i2;
        int i3 = l8c.y8;
        this.x = i3;
        int i4 = l8c.z8;
        this.y = i4;
        int i5 = l8c.C5;
        this.H = i5;
        this.O = 12;
        this.R = 48;
        this.d0 = 1.0f;
        this.S = h8cVar;
        this.P = z;
        this.Q = z2;
        this.n = l8c.u0(i3, h8cVar);
        this.r = l8c.u0(i4, h8cVar);
        this.s = PorterDuff.Mode.MULTIPLY;
        int u0 = l8c.u0(i5, h8cVar);
        this.w = u0;
        this.I = this.n;
        this.J = this.r;
        this.K = u0;
        m();
        setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.r, PorterDuff.Mode.SRC_IN);
        this.M = porterDuffColorFilter;
        imageView.setColorFilter(porterDuffColorFilter);
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView((View) imageView, mgf.e(-2, 40, i2 | 16));
        bo boVar = new bo(context);
        this.a = boVar;
        boVar.setLines(1);
        boVar.setSingleLine(true);
        boVar.setGravity(3);
        boVar.setEllipsize(TextUtils.TruncateAt.END);
        boVar.setTextColor(this.n);
        boVar.setTextSize(1, 16.0f);
        addView(boVar, mgf.e(-2, -2, (xo6.a0 ? 5 : 3) | 16));
        this.d = xo6.a0;
        a(i);
    }

    public final void a(int i) {
        int i2;
        int M;
        int i3;
        int M2;
        if (i > 0) {
            fl2 fl2Var = new fl2(26, this.S, getContext());
            this.e = fl2Var;
            fl2Var.setDrawUnchecked(false);
            this.e.b(-1, -1, l8c.y8);
            this.e.setDrawBackgroundAsArc(-1);
            bo boVar = this.a;
            int i4 = 3;
            if (i == 1) {
                boolean z = xo6.a0;
                this.d = !z;
                fl2 fl2Var2 = this.e;
                if (z) {
                    i4 = 5;
                }
                addView(fl2Var2, mgf.e(26, -1, i4 | 16));
                if (!xo6.a0) {
                    i3 = cn.M(34.0f);
                } else {
                    i3 = 0;
                }
                if (!xo6.a0) {
                    M2 = 0;
                } else {
                    M2 = cn.M(34.0f);
                }
                boVar.setPadding(i3, 0, M2, 0);
                return;
            }
            fl2 fl2Var3 = this.e;
            if (!xo6.a0) {
                i4 = 5;
            }
            addView(fl2Var3, mgf.e(26, -1, i4 | 16));
            if (xo6.a0) {
                i2 = cn.M(34.0f);
            } else {
                i2 = 0;
            }
            if (xo6.a0) {
                M = 0;
            } else {
                M = cn.M(34.0f);
            }
            boVar.setPadding(i2, 0, M, 0);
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
        h8c h8cVar = this.S;
        d(l8c.u0(i, h8cVar), l8c.u0(i2, h8cVar));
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
                int f3 = or2.f(floatValue, i4, i5);
                c8 c8Var = c8.this;
                c8Var.setTextColor(f3);
                c8Var.setIconColor(or2.f(floatValue, i2, i5));
            }
        });
        this.a0.addListener(new b8(this, z, i, i3, i2));
        this.a0.setInterpolator(m93.h);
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
        this.a0.addListener(new a8((byte) 0, this, z));
        this.a0.setInterpolator(m93.h);
        this.a0.start();
    }

    public fl2 getCheckView() {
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

    public bo getTextView() {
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
        setSelectorColor(l8c.q1(f, l8c.u0(i, this.S)));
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
        bo boVar = this.a;
        boVar.setText(charSequence);
        yj9 yj9Var = this.c;
        if (i == 0 && drawable == null && this.e == null) {
            this.c0 = 0;
            yj9Var.setVisibility(4);
            boVar.setPadding(0, 0, 0, 0);
            return;
        }
        if (drawable != null) {
            this.c0 = 0;
            yj9Var.setImageDrawable(drawable);
        } else {
            this.c0 = i;
            yj9Var.setImageResource(i);
        }
        yj9Var.setVisibility(0);
        float f2 = 0.0f;
        if (this.d) {
            if (this.e != null) {
                M = cn.M(43.0f);
            } else {
                M = 0;
            }
        } else {
            if (i == 0 && drawable == null) {
                f = 0.0f;
            } else {
                f = 43.0f;
            }
            M = cn.M(f);
        }
        if (this.d) {
            if (i != 0 || drawable != null) {
                f2 = 43.0f;
            }
            i2 = cn.M(f2);
        } else if (this.e != null) {
            i2 = cn.M(43.0f);
        } else {
            i2 = 0;
        }
        boVar.setPadding(M, 0, i2, 0);
    }

    public final void l(CharSequence charSequence, xz5 xz5Var, String str, q0c q0cVar, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        int M;
        int M2;
        int i;
        bo boVar = this.a;
        boVar.setText(charSequence);
        if (this.d && this.e == null) {
            M = 0;
        } else {
            M = cn.M(43.0f);
        }
        if (this.d || this.e != null) {
            M2 = cn.M(43.0f);
        } else {
            M2 = 0;
        }
        boVar.setPadding(M, 0, M2, 0);
        if (this.h == null) {
            yg0 yg0Var = new yg0(getContext());
            this.h = yg0Var;
            yg0Var.setRoundRadius(cn.M(5.0f));
            yg0 yg0Var2 = this.h;
            if (xo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            addView(yg0Var2, mgf.e(28, 28, i | 16));
        }
        this.c.setVisibility(4);
        this.h.m(xz5Var, str, q0cVar, tL_attachMenuBot);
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
        l4a W = l8c.W(i2, i, i3);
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
        fl2 fl2Var = this.e;
        if (fl2Var != null && fl2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.e.a.q);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        int i3 = this.U + this.V;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(this.R) + i3, 1073741824));
        if (this.W && this.a.getLayout().getLineCount() > 1) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(this.R + 8) + i3, 1073741824));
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
        fl2 fl2Var = this.e;
        if (fl2Var == null) {
            return;
        }
        fl2Var.a(z, true);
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
        yg0 yg0Var = this.h;
        if (yg0Var != null) {
            yg0Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
    }

    public void setItemHeight(int i) {
        this.R = i;
    }

    public void setMultiline(boolean z) {
        bo boVar = this.a;
        boVar.setLines(2);
        if (z) {
            boVar.setTextSize(1, 14.0f);
        } else {
            this.W = true;
        }
        boVar.setSingleLine(false);
        boVar.setGravity(16);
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
            if (xo6.a0) {
                this.f.setScaleX(-1.0f);
            }
            ImageView imageView2 = this.f;
            if (xo6.a0) {
                i4 = 3;
            } else {
                i4 = 5;
            }
            addView(imageView2, mgf.e(24, -1, i4 | 16));
        }
        bo boVar = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) boVar.getLayoutParams();
        boolean z = xo6.a0;
        ImageView imageView3 = this.f;
        if (z) {
            if (imageView3 != null) {
                i3 = cn.M(32.0f);
            } else {
                i3 = 0;
            }
            layoutParams.leftMargin = i3;
        } else {
            if (imageView3 != null) {
                i2 = cn.M(32.0f);
            } else {
                i2 = 0;
            }
            layoutParams.rightMargin = i2;
        }
        boVar.setLayoutParams(layoutParams);
        float f2 = 18.0f;
        if (xo6.a0) {
            f = 8.0f;
        } else {
            f = 18.0f;
        }
        int M = cn.M(f);
        if (!xo6.a0) {
            f2 = 8.0f;
        }
        setPadding(M, 0, cn.M(f2), 0);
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
                l4a l4aVar = this.N;
                if (background == l4aVar) {
                    l8c.G1(l4aVar, i, true);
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
            n9c.X(this.b, l8c.Ji, this.S);
            this.b.setVisibility(8);
            this.b.setTextSize(1, 13.0f);
            TextView textView2 = this.b;
            if (xo6.a0) {
                M = 0;
            } else {
                M = cn.M(43.0f);
            }
            if (xo6.a0) {
                i = cn.M(43.0f);
            } else {
                i = 0;
            }
            textView2.setPadding(M, 0, i, 0);
            TextView textView3 = this.b;
            if (xo6.a0) {
                i4 = 5;
            }
            addView(textView3, mgf.d(-2, -2.0f, i4 | 16, 0.0f, 10.0f, 0.0f, 0.0f));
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
            bo boVar = this.a;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) boVar.getLayoutParams();
            if (!isEmpty) {
                i3 = cn.M(10.0f);
            }
            layoutParams.bottomMargin = i3;
            boVar.setLayoutParams(layoutParams);
        }
        this.b.setText(charSequence);
    }

    public void setSubtextColor(int i) {
        TextView textView = this.b;
        if (textView != null) {
            n9c.q(textView);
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
        yj9 yj9Var;
        PorterDuff.Mode mode;
        bo boVar;
        try {
            int i = this.x;
            h8c h8cVar = this.S;
            if (i >= 0 && this.n == this.I && (boVar = this.a) != null && boVar.getCurrentTextColor() == this.n) {
                int u0 = l8c.u0(this.x, h8cVar);
                setTextColor(u0);
                this.I = u0;
            }
            if (this.y >= 0 && this.r == this.J && (yj9Var = this.c) != null && yj9Var.getColorFilter() == this.M) {
                int u02 = l8c.u0(this.y, h8cVar);
                if (u02 != this.r) {
                    this.r = u02;
                    if (!this.L || (mode = this.s) == null) {
                        mode = PorterDuff.Mode.SRC_IN;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, mode);
                    this.M = porterDuffColorFilter;
                    yj9Var.setColorFilter(porterDuffColorFilter);
                    ImageView imageView = this.f;
                    if (imageView != null) {
                        imageView.setColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                    }
                }
                this.J = u02;
            }
            int i2 = this.H;
            if (i2 >= 0 && this.w == this.K) {
                int q1 = l8c.q1(this.d0, l8c.u0(i2, h8cVar));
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
            tk4.g(e, true);
        }
    }

    public void setIcon(int i) {
        this.c0 = i;
        this.c.setImageResource(i);
    }

    public c8(h8c h8cVar, Context context, boolean z, boolean z2) {
        this(0, h8cVar, context, z, z2);
    }

    public c8(Context context, boolean z, boolean z2) {
        this(0, null, context, z, z2);
    }
}
