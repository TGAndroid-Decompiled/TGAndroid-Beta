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
public final class tt5 extends e implements kp7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public st5 J;
    public long K;
    public boolean L;
    public ld6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final e14 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public hlc d;
    public yx0 e;
    public TextView f;
    public GradientDrawable h;
    public t8 n;
    public FrameLayout r;
    public su s;
    public q49 w;
    public int x;
    public boolean y;

    public tt5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = aec.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new e14(this, (byte) 14);
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt5.Z():void");
    }

    public final void a0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = brb.Fi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(brb.Gi)});
        this.F.setColorFilter(brb.p1(0.9f, getThemedColor(brb.A8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = brb.d6;
        view.setBackgroundColor(brb.w0(null, i2, false));
        this.f.setTextColor(brb.w0(null, brb.q6, false));
        this.n.setTextColor(brb.w0(null, brb.Ji, false));
        t8 t8Var = this.n;
        int L = hm.L(24.0f);
        int w0 = brb.w0(null, brb.Hi, false);
        t8Var.setBackground(brb.i0(L, L, L, L, 0, w0, w0));
        this.w.setColorFilter(new PorterDuffColorFilter(brb.w0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = brb.w0(null, i2, false);
        if (z) {
            st5 st5Var = this.J;
            if (st5Var != null) {
                st5Var.postRunnable(new na5(this, (byte) 18));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = brb.G6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(brb.w0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(brb.w0(null, i4, false));
            }
            return;
        }
        Intro.a(brb.w0(null, i2, false));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = b10.e(context, 2131232799);
        this.F = e;
        e.setBounds(0, hm.L(8.666f), hm.L(115.0f), hm.L(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131747443, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, dve.e(28, 28, 17));
        su suVar = new su(this, context, frameLayout, (byte) 19);
        this.s = suVar;
        scrollView.addView(suVar, dve.x(-1, -2, 51));
        q49 q49Var = new q49(2131624234, hm.L(28.0f), hm.L(28.0f), true, null);
        this.w = q49Var;
        q49Var.h = true;
        q49Var.a0 = true;
        q49Var.j();
        q49 q49Var2 = this.w;
        if (brb.B0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        q49Var2.K(i);
        q49 q49Var3 = this.w;
        if (brb.B0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        q49Var3.I(i2, false, false);
        if (brb.B0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(nd6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new sf3(this, imageView, (byte) 27));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, dve.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, dve.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new rt5(this, (byte) 0));
        hlc hlcVar = new hlc(context);
        this.d = hlcVar;
        hlcVar.setAdapter(new ad5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, dve.c(-1.0f, -1));
        this.d.b(new lw(this, (byte) 1));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        t8 t8Var = new t8(this, context);
        this.n = t8Var;
        s1f.b(t8Var, 0.02f, 1.2f);
        this.n.setText(nd6.M0(2131744536, null));
        this.n.setGravity(17);
        this.n.setTypeface(hm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
        this.s.addView(this.n, dve.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final tt5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                tt5 tt5Var = this.b;
                switch (b) {
                    case 0:
                        if (!tt5Var.E) {
                            tt5Var.E = true;
                            tt5Var.presentFragment(new rj6(), true);
                            tt5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!tt5Var.E && tt5Var.M != null) {
                            tt5Var.E = true;
                            ie ieVar = new ie(3, null, view.getContext());
                            ieVar.j0 = false;
                            ieVar.q(1000L);
                            op7.e().a(new ov0(tt5Var, ieVar, (byte) 1), 278);
                            nd6.D0().d(tt5Var.M, true, false, tt5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        yx0 yx0Var = new yx0(context, this.d, 6);
        this.e = yx0Var;
        this.s.addView(yx0Var, dve.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, dve.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final tt5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                tt5 tt5Var = this.b;
                switch (b) {
                    case 0:
                        if (!tt5Var.E) {
                            tt5Var.E = true;
                            tt5Var.presentFragment(new rj6(), true);
                            tt5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!tt5Var.E && tt5Var.M != null) {
                            tt5Var.E = true;
                            ie ieVar = new ie(3, null, view.getContext());
                            ieVar.j0 = false;
                            ieVar.q(1000L);
                            op7.e().a(new ov0(tt5Var, ieVar, (byte) 1), 278);
                            nd6.D0().d(tt5Var.M, true, false, tt5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, dve.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        op7.e().b(this, op7.B4);
        int i4 = this.c;
        op7.f(i4).b(this, op7.I2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        nd6.D0().V0(i4, true);
        Z();
        this.y = true;
        a0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != op7.B4 && i != op7.I2) {
            return;
        }
        Z();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return j2f.a(new t10(this, (byte) 8), brb.d6, brb.q6, brb.P9, brb.Q9, brb.Ji, brb.G6);
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (co2.h(brb.w0(null, brb.d6, true)) > 0.699999988079071d) {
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
        ye7.f1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, nd6.M0(2131747441, null), nd6.M0(2131747439, null), nd6.M0(2131747435, null), nd6.M0(2131747437, null), nd6.M0(2131747433, null)};
        this.H = new String[]{nd6.M0(2131747444, null), nd6.M0(2131747442, null), nd6.M0(2131747440, null), nd6.M0(2131747436, null), nd6.M0(2131747438, null), nd6.M0(2131747434, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        hm.r(this.Q);
        op7.e().n(this, op7.B4);
        op7.f(this.c).n(this, op7.I2);
        ye7.f1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override
    public final void onPause() {
        super.onPause();
        hm.K3(getParentActivity());
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = nd6.a0;
            hlc hlcVar = this.d;
            if (z) {
                hlcVar.setCurrentItem(6);
                this.x = 6;
            } else {
                hlcVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        hm.e2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        e14 e14Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = brb.Fi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(brb.Gi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = brb.p1(0.9f, getThemedColor(brb.A8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(brb.w0(null, brb.d6, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(brb.w0(null, brb.q6, false));
                }
                t8 t8Var = this.n;
                if (t8Var != null) {
                    t8Var.setTextColor(brb.w0(null, brb.Ji, false));
                    brb.F1(this.n.getBackground(), brb.w0(null, brb.Hi, false), true);
                }
                int w0 = brb.w0(null, i, false);
                q49 q49Var = this.w;
                if (q49Var != null && w0 != this.U) {
                    this.U = w0;
                    q49Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                }
                yx0 yx0Var = this.e;
                if (yx0Var != null) {
                    yx0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(brb.w0(null, brb.G6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(brb.w0(null, brb.G6, false));
                        }
                    }
                }
                if (this.J != null && this.P != brb.w0(null, brb.d6, false)) {
                    hm.r(e14Var);
                    hm.d3(e14Var, 100L);
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
