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
public final class mx5 extends e implements zu7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public lx5 J;
    public long K;
    public boolean L;
    public hh6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final qw3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public wqc d;
    public hy0 e;
    public TextView f;
    public GradientDrawable h;
    public v8 n;
    public FrameLayout r;
    public pu s;
    public ia9 w;
    public int x;
    public boolean y;

    public mx5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = njc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new qw3(this, (byte) 16);
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mx5.Z():void");
    }

    public final void a0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = nwb.Di;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(nwb.Ei)});
        this.F.setColorFilter(nwb.r1(0.9f, getThemedColor(nwb.A8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = nwb.d6;
        view.setBackgroundColor(nwb.x0(null, i2, false));
        this.f.setTextColor(nwb.x0(null, nwb.q6, false));
        this.n.setTextColor(nwb.x0(null, nwb.Hi, false));
        v8 v8Var = this.n;
        int M = bm.M(24.0f);
        int x0 = nwb.x0(null, nwb.Fi, false);
        v8Var.setBackground(nwb.i0(M, M, M, M, 0, x0, x0));
        this.w.setColorFilter(new PorterDuffColorFilter(nwb.x0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = nwb.x0(null, i2, false);
        if (z) {
            lx5 lx5Var = this.J;
            if (lx5Var != null) {
                lx5Var.postRunnable(new k75(this, (byte) 22));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = nwb.G6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(nwb.x0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(nwb.x0(null, i4, false));
            }
            return;
        }
        Intro.a(nwb.x0(null, i2, false));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = k10.e(context, 2131232809);
        this.F = e;
        e.setBounds(0, bm.M(8.666f), bm.M(115.0f), bm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131747414, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, k1f.e(28, 28, 17));
        pu puVar = new pu(this, context, frameLayout, (byte) 19);
        this.s = puVar;
        scrollView.addView(puVar, k1f.x(-1, -2, 51));
        ia9 ia9Var = new ia9(2131624237, bm.M(28.0f), bm.M(28.0f), true, null);
        this.w = ia9Var;
        ia9Var.h = true;
        ia9Var.a0 = true;
        ia9Var.j();
        ia9 ia9Var2 = this.w;
        if (nwb.C0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        ia9Var2.L(i);
        ia9 ia9Var3 = this.w;
        if (nwb.C0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        ia9Var3.J(i2, false, false);
        if (nwb.C0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(kh6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new ix5(this, imageView, (byte) 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, k1f.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, k1f.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new kx5(this, (byte) 0));
        wqc wqcVar = new wqc(context);
        this.d = wqcVar;
        wqcVar.setAdapter(new tg5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, k1f.c(-1.0f, -1));
        this.d.b(new iw(this, (byte) 1));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        v8 v8Var = new v8(this, context);
        this.n = v8Var;
        w7f.b(v8Var, 0.02f, 1.2f);
        this.n.setText(kh6.M0(2131744501, null));
        this.n.setGravity(17);
        this.n.setTypeface(bm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.s.addView(this.n, k1f.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final mx5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                mx5 mx5Var = this.b;
                switch (b) {
                    case 0:
                        if (!mx5Var.E) {
                            mx5Var.E = true;
                            mx5Var.presentFragment(new nn6(), true);
                            mx5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!mx5Var.E && mx5Var.M != null) {
                            mx5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            dv7.e().a(new xv0(mx5Var, deVar, (byte) 1), 280);
                            kh6.D0().d(mx5Var.M, true, false, mx5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        hy0 hy0Var = new hy0(context, this.d, 6);
        this.e = hy0Var;
        this.s.addView(hy0Var, k1f.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, k1f.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final mx5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                mx5 mx5Var = this.b;
                switch (b) {
                    case 0:
                        if (!mx5Var.E) {
                            mx5Var.E = true;
                            mx5Var.presentFragment(new nn6(), true);
                            mx5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!mx5Var.E && mx5Var.M != null) {
                            mx5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            dv7.e().a(new xv0(mx5Var, deVar, (byte) 1), 280);
                            kh6.D0().d(mx5Var.M, true, false, mx5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, k1f.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        dv7.e().b(this, dv7.D4);
        int i4 = this.c;
        dv7.f(i4).b(this, dv7.K2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        kh6.D0().V0(i4, true);
        Z();
        this.y = true;
        a0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != dv7.D4 && i != dv7.K2) {
            return;
        }
        Z();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return o8f.a(new c20(this, (byte) 8), nwb.d6, nwb.q6, nwb.P9, nwb.Q9, nwb.Hi, nwb.G6);
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (vo2.h(nwb.x0(null, nwb.d6, true)) > 0.699999988079071d) {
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
        xi7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, kh6.M0(2131747412, null), kh6.M0(2131747410, null), kh6.M0(2131747406, null), kh6.M0(2131747408, null), kh6.M0(2131747404, null)};
        this.H = new String[]{kh6.M0(2131747415, null), kh6.M0(2131747413, null), kh6.M0(2131747411, null), kh6.M0(2131747407, null), kh6.M0(2131747409, null), kh6.M0(2131747405, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        bm.r(this.Q);
        dv7.e().n(this, dv7.D4);
        dv7.f(this.c).n(this, dv7.K2);
        xi7.e1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override
    public final void onPause() {
        super.onPause();
        bm.N3(getParentActivity());
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = kh6.a0;
            wqc wqcVar = this.d;
            if (z) {
                wqcVar.setCurrentItem(6);
                this.x = 6;
            } else {
                wqcVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        bm.h2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        qw3 qw3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = nwb.Di;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(nwb.Ei);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int r1 = nwb.r1(0.9f, getThemedColor(nwb.A8));
                Drawable drawable = this.F;
                if (drawable != null && r1 != this.T) {
                    this.T = r1;
                    drawable.setColorFilter(r1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(nwb.x0(null, nwb.d6, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(nwb.x0(null, nwb.q6, false));
                }
                v8 v8Var = this.n;
                if (v8Var != null) {
                    v8Var.setTextColor(nwb.x0(null, nwb.Hi, false));
                    nwb.H1(this.n.getBackground(), nwb.x0(null, nwb.Fi, false), true);
                }
                int x0 = nwb.x0(null, i, false);
                ia9 ia9Var = this.w;
                if (ia9Var != null && x0 != this.U) {
                    this.U = x0;
                    ia9Var.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
                }
                hy0 hy0Var = this.e;
                if (hy0Var != null) {
                    hy0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(nwb.x0(null, nwb.G6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(nwb.x0(null, nwb.G6, false));
                        }
                    }
                }
                if (this.J != null && this.P != nwb.x0(null, nwb.d6, false)) {
                    bm.r(qw3Var);
                    bm.g3(qw3Var, 100L);
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
