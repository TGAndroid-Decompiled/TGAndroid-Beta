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
public final class t46 extends e implements r28 {
    public boolean H;
    public Drawable I;
    public CharSequence[] J;
    public String[] K;
    public int L;
    public s46 M;
    public long N;
    public boolean O;
    public ro6 P;
    public boolean Q;
    public boolean R;
    public int S;
    public final x04 T;
    public int U;
    public int V;
    public int W;
    public int X;
    public final Object a;
    public final Object b;
    public final int c;
    public y3d d;
    public tz0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public xfa s;
    public vi9 w;
    public int x;
    public boolean y;

    public t46() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = yuc.w0;
        this.x = 0;
        this.y = false;
        this.H = false;
        this.T = new x04(this, (byte) 16);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = y50.e(context, 2131232814);
        this.I = e;
        e.setBounds(0, cn.M(8.666f), cn.M(115.0f), cn.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131747313, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.I), 0, spannableStringBuilder.length(), 33);
        this.J[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, eff.e(28, 28, 17));
        xfa xfaVar = new xfa(this, context, frameLayout, (byte) 20);
        this.s = xfaVar;
        scrollView.addView(xfaVar, eff.x(-1, -2, 51));
        vi9 vi9Var = new vi9(2131624251, cn.M(28.0f), cn.M(28.0f), true, null);
        this.w = vi9Var;
        vi9Var.h = true;
        vi9Var.d0 = true;
        vi9Var.j();
        vi9 vi9Var2 = this.w;
        if (d7c.B0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        vi9Var2.L(i);
        vi9 vi9Var3 = this.w;
        if (d7c.B0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        vi9Var3.J(i2, false, false);
        if (d7c.B0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(uo6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new o46(this, imageView, (byte) 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, eff.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, eff.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new r46(this, (byte) 0));
        y3d y3dVar = new y3d(context);
        this.d = y3dVar;
        y3dVar.setAdapter(new pn5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, eff.c(-1.0f, -1));
        this.d.b(new kx(this, (byte) 1));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        slf.b(w8Var, 0.02f, 1.2f);
        this.n.setText(uo6.M0(2131744364, null));
        this.n.setGravity(17);
        this.n.setTypeface(cn.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        this.s.addView(this.n, eff.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final t46 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                t46 t46Var = this.b;
                switch (b) {
                    case 0:
                        if (!t46Var.H) {
                            t46Var.H = true;
                            t46Var.presentFragment(new bv6(), true);
                            t46Var.Q = true;
                            return;
                        }
                        return;
                    default:
                        if (!t46Var.H && t46Var.P != null) {
                            t46Var.H = true;
                            ef efVar = new ef(3, null, view.getContext());
                            efVar.m0 = false;
                            efVar.r(1000L);
                            v28.e().a(new jx0(t46Var, efVar, (byte) 1), 284);
                            uo6.D0().d(t46Var.P, true, false, t46Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        tz0 tz0Var = new tz0(context, this.d, 6);
        this.e = tz0Var;
        this.s.addView(tz0Var, eff.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, eff.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final t46 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                t46 t46Var = this.b;
                switch (b) {
                    case 0:
                        if (!t46Var.H) {
                            t46Var.H = true;
                            t46Var.presentFragment(new bv6(), true);
                            t46Var.Q = true;
                            return;
                        }
                        return;
                    default:
                        if (!t46Var.H && t46Var.P != null) {
                            t46Var.H = true;
                            ef efVar = new ef(3, null, view.getContext());
                            efVar.m0 = false;
                            efVar.r(1000L);
                            v28.e().a(new jx0(t46Var, efVar, (byte) 1), 284);
                            uo6.D0().d(t46Var.P, true, false, t46Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, eff.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        v28.e().b(this, v28.H4);
        int i4 = this.c;
        v28.f(i4).b(this, v28.K2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        uo6.D0().V0(i4, true);
        g0();
        this.y = true;
        h0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v28.H4 && i != v28.K2) {
            return;
        }
        g0();
    }

    public final void g0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t46.g0():void");
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return jmf.a(new m30(this, (byte) 8), d7c.X5, d7c.k6, d7c.J9, d7c.K9, d7c.Bi, d7c.A6);
    }

    public final void h0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = d7c.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(d7c.yi)});
        this.I.setColorFilter(d7c.q1(0.9f, getThemedColor(d7c.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = d7c.X5;
        view.setBackgroundColor(d7c.v0(null, i2, false));
        this.f.setTextColor(d7c.v0(null, d7c.k6, false));
        this.n.setTextColor(d7c.v0(null, d7c.Bi, false));
        w8 w8Var = this.n;
        int M = cn.M(24.0f);
        int v0 = d7c.v0(null, d7c.zi, false);
        w8Var.setBackground(d7c.h0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(d7c.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.S = d7c.v0(null, i2, false);
        if (z) {
            s46 s46Var = this.M;
            if (s46Var != null) {
                s46Var.postRunnable(new w85(this, (byte) 29));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = d7c.A6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(d7c.v0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(d7c.v0(null, i4, false));
            }
            return;
        }
        Intro.a(d7c.v0(null, i2, false));
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (mr2.h(d7c.v0(null, d7c.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (this.R) {
            AnimatorSet duration = new AnimatorSet().setDuration(50L);
            duration.playTogether(ValueAnimator.ofFloat(new float[0]));
            return duration;
        }
        return null;
    }

    @Override
    public final boolean onFragmentCreate() {
        cq7.g1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.J = new CharSequence[]{null, uo6.M0(2131747311, null), uo6.M0(2131747309, null), uo6.M0(2131747305, null), uo6.M0(2131747307, null), uo6.M0(2131747303, null)};
        this.K = new String[]{uo6.M0(2131747314, null), uo6.M0(2131747312, null), uo6.M0(2131747310, null), uo6.M0(2131747306, null), uo6.M0(2131747308, null), uo6.M0(2131747304, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = true;
        cn.r(this.T);
        v28.e().n(this, v28.H4);
        v28.f(this.c).n(this, v28.K2);
        cq7.g1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override
    public final void onPause() {
        super.onPause();
        cn.O3(getParentActivity());
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = uo6.a0;
            y3d y3dVar = this.d;
            if (z) {
                y3dVar.setCurrentItem(6);
                this.x = 6;
            } else {
                y3dVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        cn.i2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        x04 x04Var = this.T;
        try {
            if (this.fragmentView != null) {
                int i = d7c.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(d7c.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.U || themedColor2 != this.V)) {
                    this.U = themedColor;
                    this.V = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int q1 = d7c.q1(0.9f, getThemedColor(d7c.u8));
                Drawable drawable = this.I;
                if (drawable != null && q1 != this.W) {
                    this.W = q1;
                    drawable.setColorFilter(q1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(d7c.v0(null, d7c.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(d7c.v0(null, d7c.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(d7c.v0(null, d7c.Bi, false));
                    d7c.G1(this.n.getBackground(), d7c.v0(null, d7c.zi, false), true);
                }
                int v0 = d7c.v0(null, i, false);
                vi9 vi9Var = this.w;
                if (vi9Var != null && v0 != this.X) {
                    this.X = v0;
                    vi9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                tz0 tz0Var = this.e;
                if (tz0Var != null) {
                    tz0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(d7c.v0(null, d7c.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(d7c.v0(null, d7c.A6, false));
                        }
                    }
                }
                if (this.M != null && this.S != d7c.v0(null, d7c.X5, false)) {
                    cn.r(x04Var);
                    cn.h3(x04Var, 100L);
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
