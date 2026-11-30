package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Intro;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
public final class bu5 extends e implements hq7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public au5 J;
    public long K;
    public boolean L;
    public ud6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final l04 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public emc d;
    public zw0 e;
    public TextView f;
    public GradientDrawable h;
    public t8 n;
    public FrameLayout r;
    public st s;
    public p59 w;
    public int x;
    public boolean y;

    public bu5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = wec.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new l04(this, (byte) 14);
    }

    public final void Y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bu5.Y():void");
    }

    public final void Z(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = xrb.Fi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(xrb.Gi)});
        this.F.setColorFilter(xrb.p1(0.9f, getThemedColor(xrb.A8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = xrb.d6;
        view.setBackgroundColor(xrb.w0(null, i2, false));
        this.f.setTextColor(xrb.w0(null, xrb.q6, false));
        this.n.setTextColor(xrb.w0(null, xrb.Ji, false));
        t8 t8Var = this.n;
        int M = hl.M(24.0f);
        int w0 = xrb.w0(null, xrb.Hi, false);
        t8Var.setBackground(xrb.i0(M, M, M, M, 0, w0, w0));
        this.w.setColorFilter(new PorterDuffColorFilter(xrb.w0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = xrb.w0(null, i2, false);
        if (z) {
            au5 au5Var = this.J;
            if (au5Var != null) {
                au5Var.postRunnable(new ub5(this, (byte) 15));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = xrb.G6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(xrb.w0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(xrb.w0(null, i4, false));
            }
            return;
        }
        Intro.a(xrb.w0(null, i2, false));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = b00.e(context, 2131232801);
        this.F = e;
        e.setBounds(0, hl.M(8.666f), hl.M(115.0f), hl.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131747467, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, rwe.e(28, 28, 17));
        st stVar = new st(this, context, frameLayout, (byte) 19);
        this.s = stVar;
        scrollView.addView(stVar, rwe.x(-1, -2, 51));
        p59 p59Var = new p59(2131624236, hl.M(28.0f), hl.M(28.0f), true, null);
        this.w = p59Var;
        p59Var.h = true;
        p59Var.a0 = true;
        p59Var.j();
        p59 p59Var2 = this.w;
        if (xrb.B0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        p59Var2.K(i);
        p59 p59Var3 = this.w;
        if (xrb.B0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        p59Var3.I(i2, false, false);
        if (xrb.B0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(xd6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new ve3(this, imageView, (byte) 27));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, rwe.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, rwe.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new zt5(this, (byte) 0));
        emc emcVar = new emc(context);
        this.d = emcVar;
        emcVar.setAdapter(new id5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, rwe.c(-1.0f, -1));
        this.d.b(new lv(this, (byte) 1));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        t8 t8Var = new t8(this, context);
        this.n = t8Var;
        c3f.b(t8Var, 0.02f, 1.2f);
        this.n.setText(xd6.M0(2131744560, null));
        this.n.setGravity(17);
        this.n.setTypeface(hl.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
        this.s.addView(this.n, rwe.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final bu5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bu5 bu5Var = this.b;
                switch (b) {
                    case 0:
                        if (!bu5Var.E) {
                            bu5Var.E = true;
                            bu5Var.presentFragment(new ak6(), true);
                            bu5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!bu5Var.E && bu5Var.M != null) {
                            bu5Var.E = true;
                            id idVar = new id(3, null, view.getContext());
                            idVar.j0 = false;
                            idVar.q(1000L);
                            lq7.e().a(new ou0(bu5Var, idVar, (byte) 1), 278);
                            xd6.D0().d(bu5Var.M, true, false, bu5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        zw0 zw0Var = new zw0(context, this.d, 6);
        this.e = zw0Var;
        this.s.addView(zw0Var, rwe.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, rwe.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final bu5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bu5 bu5Var = this.b;
                switch (b) {
                    case 0:
                        if (!bu5Var.E) {
                            bu5Var.E = true;
                            bu5Var.presentFragment(new ak6(), true);
                            bu5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!bu5Var.E && bu5Var.M != null) {
                            bu5Var.E = true;
                            id idVar = new id(3, null, view.getContext());
                            idVar.j0 = false;
                            idVar.q(1000L);
                            lq7.e().a(new ou0(bu5Var, idVar, (byte) 1), 278);
                            xd6.D0().d(bu5Var.M, true, false, bu5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, rwe.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        lq7.e().b(this, lq7.B4);
        int i4 = this.c;
        lq7.f(i4).b(this, lq7.I2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        xd6.D0().V0(i4, true);
        Y();
        this.y = true;
        Z(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != lq7.B4 && i != lq7.I2) {
            return;
        }
        Y();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return s3f.a(new t00(this, (byte) 8), xrb.d6, xrb.q6, xrb.P9, xrb.Q9, xrb.Ji, xrb.G6);
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (fn2.h(xrb.w0(null, xrb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (this.O) {
            AnimatorSet duration = new AnimatorSet().setDuration(50L);
            duration.playTogether(ValueAnimator.ofFloat(new float[0]));
            return duration;
        }
        return null;
    }

    @Override
    public final boolean onFragmentCreate() {
        ef7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, xd6.M0(2131747465, null), xd6.M0(2131747463, null), xd6.M0(2131747459, null), xd6.M0(2131747461, null), xd6.M0(2131747457, null)};
        this.H = new String[]{xd6.M0(2131747468, null), xd6.M0(2131747466, null), xd6.M0(2131747464, null), xd6.M0(2131747460, null), xd6.M0(2131747462, null), xd6.M0(2131747458, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        hl.r(this.Q);
        lq7.e().n(this, lq7.B4);
        lq7.f(this.c).n(this, lq7.I2);
        ef7.e1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override
    public final void onPause() {
        super.onPause();
        hl.L3(getParentActivity());
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = xd6.a0;
            emc emcVar = this.d;
            if (z) {
                emcVar.setCurrentItem(6);
                this.x = 6;
            } else {
                emcVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        hl.f2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        l04 l04Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = xrb.Fi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(xrb.Gi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = xrb.p1(0.9f, getThemedColor(xrb.A8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(xrb.w0(null, xrb.d6, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(xrb.w0(null, xrb.q6, false));
                }
                t8 t8Var = this.n;
                if (t8Var != null) {
                    t8Var.setTextColor(xrb.w0(null, xrb.Ji, false));
                    xrb.F1(this.n.getBackground(), xrb.w0(null, xrb.Hi, false), true);
                }
                int w0 = xrb.w0(null, i, false);
                p59 p59Var = this.w;
                if (p59Var != null && w0 != this.U) {
                    this.U = w0;
                    p59Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                }
                zw0 zw0Var = this.e;
                if (zw0Var != null) {
                    zw0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(xrb.w0(null, xrb.G6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(xrb.w0(null, xrb.G6, false));
                        }
                    }
                }
                if (this.J != null && this.P != xrb.w0(null, xrb.d6, false)) {
                    hl.r(l04Var);
                    hl.e3(l04Var, 100L);
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
