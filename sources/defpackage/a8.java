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
public class a8 extends FrameLayout implements ptb {
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public PorterDuffColorFilter J;
    public eg0 K;
    public int L;
    public boolean M;
    public boolean N;
    public int O;
    public final stb P;
    public Runnable Q;
    public boolean R;
    public ValueAnimator S;
    public boolean T;
    public int U;
    public float V;
    public final nm a;
    public TextView b;
    public final o79 c;
    public boolean d;
    public di2 e;
    public ImageView f;
    public af0 h;
    public int n;
    public int r;
    public PorterDuff.Mode s;
    public int w;
    public int x;
    public int y;

    public a8(int i, stb stbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i2;
        int i3 = xtb.E8;
        this.x = i3;
        int i4 = xtb.F8;
        this.y = i4;
        int i5 = xtb.I5;
        this.E = i5;
        this.L = 12;
        this.O = 48;
        this.V = 1.0f;
        this.P = stbVar;
        this.M = z;
        this.N = z2;
        this.n = xtb.v0(i3, stbVar);
        this.r = xtb.v0(i4, stbVar);
        this.s = PorterDuff.Mode.MULTIPLY;
        int v0 = xtb.v0(i5, stbVar);
        this.w = v0;
        this.F = this.n;
        this.G = this.r;
        this.H = v0;
        l();
        setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.r, PorterDuff.Mode.SRC_IN);
        this.J = porterDuffColorFilter;
        imageView.setColorFilter(porterDuffColorFilter);
        if (pf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView((View) imageView, tye.e(-2, 40, i2 | 16));
        nm nmVar = new nm(context);
        this.a = nmVar;
        nmVar.setLines(1);
        nmVar.setSingleLine(true);
        nmVar.setGravity(3);
        nmVar.setEllipsize(TextUtils.TruncateAt.END);
        nmVar.setTextColor(this.n);
        nmVar.setTextSize(1, 16.0f);
        addView(nmVar, tye.e(-2, -2, (pf6.a0 ? 5 : 3) | 16));
        this.d = pf6.a0;
        a(i);
    }

    public final void a(int i) {
        int i2;
        int M;
        int i3;
        int M2;
        if (i > 0) {
            di2 di2Var = new di2(26, this.P, getContext());
            this.e = di2Var;
            di2Var.setDrawUnchecked(false);
            this.e.b(-1, -1, xtb.E8);
            this.e.setDrawBackgroundAsArc(-1);
            nm nmVar = this.a;
            int i4 = 3;
            if (i == 1) {
                boolean z = pf6.a0;
                this.d = !z;
                di2 di2Var2 = this.e;
                if (z) {
                    i4 = 5;
                }
                addView(di2Var2, tye.e(26, -1, i4 | 16));
                if (!pf6.a0) {
                    i3 = ol.M(34.0f);
                } else {
                    i3 = 0;
                }
                if (!pf6.a0) {
                    M2 = 0;
                } else {
                    M2 = ol.M(34.0f);
                }
                nmVar.setPadding(i3, 0, M2, 0);
                return;
            }
            di2 di2Var3 = this.e;
            if (!pf6.a0) {
                i4 = 5;
            }
            addView(di2Var3, tye.e(26, -1, i4 | 16));
            if (pf6.a0) {
                i2 = ol.M(34.0f);
            } else {
                i2 = 0;
            }
            if (pf6.a0) {
                M = 0;
            } else {
                M = ol.M(34.0f);
            }
            nmVar.setPadding(i2, 0, M, 0);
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
        stb stbVar = this.P;
        d(xtb.v0(i, stbVar), xtb.v0(i2, stbVar));
        this.x = i;
        this.y = i2;
        this.F = this.n;
        this.G = this.r;
    }

    public final void d(int i, int i2) {
        setTextColor(i);
        setIconColor(i2);
    }

    public final void e(final int i, final int i2, final int i3, boolean z) {
        float f;
        ValueAnimator valueAnimator = this.S;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = 0.0f;
        if (this.T) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        this.S = ofFloat;
        this.T = z;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                int i4 = i;
                int i5 = i3;
                int f3 = lo2.f(floatValue, i4, i5);
                a8 a8Var = a8.this;
                a8Var.setTextColor(f3);
                a8Var.setIconColor(lo2.f(floatValue, i2, i5));
            }
        });
        this.S.addListener(new z7(this, z, i, i3, i2));
        this.S.setInterpolator(j63.h);
        this.S.start();
    }

    public final void f(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.S;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = 0.0f;
        if (this.T) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        this.S = ofFloat;
        this.T = z;
        ofFloat.addUpdateListener(new g0(this, (byte) 2));
        this.S.addListener(new y7((byte) 0, this, z));
        this.S.setInterpolator(j63.h);
        this.S.start();
    }

    public final void g(int i, PorterDuff.Mode mode) {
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

    public di2 getCheckView() {
        return this.e;
    }

    public int getIconResId() {
        return this.U;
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

    public nm getTextView() {
        return this.a;
    }

    public final void h(float f, int i) {
        this.V = f;
        setSelectorColor(xtb.p1(f, xtb.v0(i, this.P)));
        this.E = i;
        this.H = this.w;
    }

    public final void i(int i, CharSequence charSequence) {
        j(charSequence, i, null);
    }

    public final void j(CharSequence charSequence, int i, Drawable drawable) {
        float f;
        int M;
        int i2;
        nm nmVar = this.a;
        nmVar.setText(charSequence);
        o79 o79Var = this.c;
        if (i == 0 && drawable == null && this.e == null) {
            this.U = 0;
            o79Var.setVisibility(4);
            nmVar.setPadding(0, 0, 0, 0);
            return;
        }
        if (drawable != null) {
            this.U = 0;
            o79Var.setImageDrawable(drawable);
        } else {
            this.U = i;
            o79Var.setImageResource(i);
        }
        o79Var.setVisibility(0);
        float f2 = 0.0f;
        if (this.d) {
            if (this.e != null) {
                M = ol.M(43.0f);
            } else {
                M = 0;
            }
        } else {
            if (i == 0 && drawable == null) {
                f = 0.0f;
            } else {
                f = 43.0f;
            }
            M = ol.M(f);
        }
        if (this.d) {
            if (i != 0 || drawable != null) {
                f2 = 43.0f;
            }
            i2 = ol.M(f2);
        } else if (this.e != null) {
            i2 = ol.M(43.0f);
        } else {
            i2 = 0;
        }
        nmVar.setPadding(M, 0, i2, 0);
    }

    public final void k(CharSequence charSequence, dr5 dr5Var, String str, cmb cmbVar, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        int M;
        int M2;
        int i;
        nm nmVar = this.a;
        nmVar.setText(charSequence);
        if (this.d && this.e == null) {
            M = 0;
        } else {
            M = ol.M(43.0f);
        }
        if (this.d || this.e != null) {
            M2 = ol.M(43.0f);
        } else {
            M2 = 0;
        }
        nmVar.setPadding(M, 0, M2, 0);
        if (this.h == null) {
            af0 af0Var = new af0(getContext());
            this.h = af0Var;
            af0Var.setRoundRadius(ol.M(5.0f));
            af0 af0Var2 = this.h;
            if (pf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            addView(af0Var2, tye.e(28, 28, i | 16));
        }
        this.c.setVisibility(4);
        this.h.n(dr5Var, str, cmbVar, tL_attachMenuBot);
    }

    public void l() {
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
        eg0 Y = xtb.Y(i2, i, i3);
        this.K = Y;
        setBackground(Y);
    }

    public final void m(int i, boolean z, boolean z2) {
        if (this.M == z && this.N == z2 && this.L == i) {
            return;
        }
        this.M = z;
        this.N = z2;
        this.L = i;
        l();
    }

    public final void n(boolean z, boolean z2) {
        if (this.M == z && this.N == z2) {
            return;
        }
        this.M = z;
        this.N = z2;
        l();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(isEnabled());
        di2 di2Var = this.e;
        if (di2Var != null && di2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.e.a.q);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(this.O), 1073741824));
        if (this.R && this.a.getLayout().getLineCount() > 1) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(this.O + 8), 1073741824));
        }
    }

    public void setAnimatedIcon(int i) {
        this.U = 0;
        this.c.f(i, 24, 24, null);
    }

    public void setCheckColor(int i) {
        this.e.b(-1, -1, i);
    }

    public void setChecked(boolean z) {
        di2 di2Var = this.e;
        if (di2Var == null) {
            return;
        }
        di2Var.a(z, true);
    }

    public void setEmojiCacheType(int i) {
        this.a.setCacheType(i);
    }

    public void setIcon(Drawable drawable) {
        this.U = 0;
        this.c.setImageDrawable(drawable);
    }

    public void setIconColor(int i) {
        g(i, PorterDuff.Mode.SRC_IN);
    }

    public void setIconColorImage(int i) {
        af0 af0Var = this.h;
        if (af0Var != null) {
            af0Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
    }

    public void setItemHeight(int i) {
        this.O = i;
    }

    public void setMultiline(boolean z) {
        nm nmVar = this.a;
        nmVar.setLines(2);
        if (z) {
            nmVar.setTextSize(1, 14.0f);
        } else {
            this.R = true;
        }
        nmVar.setSingleLine(false);
        nmVar.setGravity(16);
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
            if (pf6.a0) {
                this.f.setScaleX(-1.0f);
            }
            ImageView imageView2 = this.f;
            if (pf6.a0) {
                i4 = 3;
            } else {
                i4 = 5;
            }
            addView(imageView2, tye.e(24, -1, i4 | 16));
        }
        nm nmVar = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nmVar.getLayoutParams();
        boolean z = pf6.a0;
        ImageView imageView3 = this.f;
        if (z) {
            if (imageView3 != null) {
                i3 = ol.M(32.0f);
            } else {
                i3 = 0;
            }
            layoutParams.leftMargin = i3;
        } else {
            if (imageView3 != null) {
                i2 = ol.M(32.0f);
            } else {
                i2 = 0;
            }
            layoutParams.rightMargin = i2;
        }
        nmVar.setLayoutParams(layoutParams);
        float f2 = 18.0f;
        if (pf6.a0) {
            f = 8.0f;
        } else {
            f = 18.0f;
        }
        int M = ol.M(f);
        if (!pf6.a0) {
            f2 = 8.0f;
        }
        setPadding(M, 0, ol.M(f2), 0);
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
                eg0 eg0Var = this.K;
                if (background == eg0Var) {
                    xtb.F1(eg0Var, i, true);
                    return;
                }
            }
            l();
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
            vub.X(this.b, xtb.Ri, this.P);
            this.b.setVisibility(8);
            this.b.setTextSize(1, 13.0f);
            TextView textView2 = this.b;
            if (pf6.a0) {
                M = 0;
            } else {
                M = ol.M(43.0f);
            }
            if (pf6.a0) {
                i = ol.M(43.0f);
            } else {
                i = 0;
            }
            textView2.setPadding(M, 0, i, 0);
            TextView textView3 = this.b;
            if (pf6.a0) {
                i4 = 5;
            }
            addView(textView3, tye.d(-2, -2.0f, i4 | 16, 0.0f, 10.0f, 0.0f, 0.0f));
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
            nm nmVar = this.a;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nmVar.getLayoutParams();
            if (!isEmpty) {
                i3 = ol.M(10.0f);
            }
            layoutParams.bottomMargin = i3;
            nmVar.setLayoutParams(layoutParams);
        }
        this.b.setText(charSequence);
    }

    public void setSubtextColor(int i) {
        TextView textView = this.b;
        if (textView != null) {
            vub.q(textView);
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
        o79 o79Var;
        PorterDuff.Mode mode;
        nm nmVar;
        try {
            int i = this.x;
            stb stbVar = this.P;
            if (i >= 0 && this.n == this.F && (nmVar = this.a) != null && nmVar.getCurrentTextColor() == this.n) {
                int v0 = xtb.v0(this.x, stbVar);
                setTextColor(v0);
                this.F = v0;
            }
            if (this.y >= 0 && this.r == this.G && (o79Var = this.c) != null && o79Var.getColorFilter() == this.J) {
                int v02 = xtb.v0(this.y, stbVar);
                if (v02 != this.r) {
                    this.r = v02;
                    if (!this.I || (mode = this.s) == null) {
                        mode = PorterDuff.Mode.SRC_IN;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, mode);
                    this.J = porterDuffColorFilter;
                    o79Var.setColorFilter(porterDuffColorFilter);
                    ImageView imageView = this.f;
                    if (imageView != null) {
                        imageView.setColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                    }
                }
                this.G = v02;
            }
            int i2 = this.E;
            if (i2 >= 0 && this.w == this.H) {
                int p1 = xtb.p1(this.V, xtb.v0(i2, stbVar));
                if (p1 != this.w) {
                    this.w = p1;
                    Drawable background = getBackground();
                    if (background == this.K && (background instanceof RippleDrawable)) {
                        ((RippleDrawable) background).setColor(ColorStateList.valueOf(p1));
                    }
                }
                this.H = p1;
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public void setIcon(int i) {
        this.U = i;
        this.c.setImageResource(i);
    }

    public a8(stb stbVar, Context context, boolean z, boolean z2) {
        this(0, stbVar, context, z, z2);
    }

    public a8(Context context, boolean z, boolean z2) {
        this(0, null, context, z, z2);
    }
}
