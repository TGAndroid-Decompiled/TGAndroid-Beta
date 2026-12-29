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
public final class bz5 extends e implements ax7 {
    public boolean H;
    public Drawable I;
    public CharSequence[] J;
    public String[] K;
    public int L;
    public az5 M;
    public long N;
    public boolean O;
    public cj6 P;
    public boolean Q;
    public boolean R;
    public int S;
    public final ru3 T;
    public int U;
    public int V;
    public int W;
    public int X;
    public final Object a;
    public final Object b;
    public final int c;
    public ajf d;
    public py0 e;
    public TextView f;
    public GradientDrawable h;
    public u8 n;
    public FrameLayout r;
    public p8a s;
    public ic9 w;
    public int x;
    public boolean y;

    public bz5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = t9f.w0;
        this.x = 0;
        this.y = false;
        this.H = false;
        this.T = new ru3(this, (byte) 19);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = h50.e(context, 2131232814);
        this.I = e;
        e.setBounds(0, nm.M(8.666f), nm.M(115.0f), nm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131747280, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.I), 0, spannableStringBuilder.length(), 33);
        this.J[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, euh.e(28, 28, 17));
        p8a p8aVar = new p8a(this, context, frameLayout, (byte) 22);
        this.s = p8aVar;
        scrollView.addView(p8aVar, euh.x(-1, -2, 51));
        ic9 ic9Var = new ic9(2131624251, nm.M(28.0f), nm.M(28.0f), true, null);
        this.w = ic9Var;
        ic9Var.h = true;
        ic9Var.d0 = true;
        ic9Var.j();
        ic9 ic9Var2 = this.w;
        if (yle.B0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        ic9Var2.L(i);
        ic9 ic9Var3 = this.w;
        if (yle.B0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        ic9Var3.J(i2, false, false);
        if (yle.B0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(fj6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new wy5(this, imageView, (byte) 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, euh.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, euh.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new zy5(this, (byte) 0));
        ajf ajfVar = new ajf(context);
        this.d = ajfVar;
        ajfVar.setAdapter(new ci5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, euh.c(-1.0f, -1));
        this.d.b(new uw(this, (byte) 3));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        u8 u8Var = new u8(this, context);
        this.n = u8Var;
        u0i.b(u8Var, 0.02f, 1.2f);
        this.n.setText(fj6.M0(2131744331, null));
        this.n.setGravity(17);
        this.n.setTypeface(nm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        this.s.addView(this.n, euh.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final bz5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bz5 bz5Var = this.b;
                switch (b) {
                    case 0:
                        if (!bz5Var.H) {
                            bz5Var.H = true;
                            bz5Var.presentFragment(new kp6(), true);
                            bz5Var.Q = true;
                            return;
                        }
                        return;
                    default:
                        if (!bz5Var.H && bz5Var.P != null) {
                            bz5Var.H = true;
                            ze zeVar = new ze(3, null, view.getContext());
                            zeVar.m0 = false;
                            zeVar.r(1000L);
                            ex7.e().a(new fw0(bz5Var, zeVar, (byte) 1), 284);
                            fj6.D0().d(bz5Var.P, true, false, bz5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        py0 py0Var = new py0(context, this.d, 6);
        this.e = py0Var;
        this.s.addView(py0Var, euh.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, euh.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final bz5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bz5 bz5Var = this.b;
                switch (b) {
                    case 0:
                        if (!bz5Var.H) {
                            bz5Var.H = true;
                            bz5Var.presentFragment(new kp6(), true);
                            bz5Var.Q = true;
                            return;
                        }
                        return;
                    default:
                        if (!bz5Var.H && bz5Var.P != null) {
                            bz5Var.H = true;
                            ze zeVar = new ze(3, null, view.getContext());
                            zeVar.m0 = false;
                            zeVar.r(1000L);
                            ex7.e().a(new fw0(bz5Var, zeVar, (byte) 1), 284);
                            fj6.D0().d(bz5Var.P, true, false, bz5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, euh.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        ex7.e().b(this, ex7.H4);
        int i4 = this.c;
        ex7.f(i4).b(this, ex7.K2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        fj6.D0().V0(i4, true);
        h0();
        this.y = true;
        i0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ex7.H4 && i != ex7.K2) {
            return;
        }
        h0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return i1i.a(new v20(this, (byte) 8), yle.X5, yle.k6, yle.J9, yle.K9, yle.Bi, yle.A6);
    }

    public final void h0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz5.h0():void");
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    public final void i0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = yle.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(yle.yi)});
        this.I.setColorFilter(yle.q1(0.9f, getThemedColor(yle.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = yle.X5;
        view.setBackgroundColor(yle.v0(null, i2, false));
        this.f.setTextColor(yle.v0(null, yle.k6, false));
        this.n.setTextColor(yle.v0(null, yle.Bi, false));
        u8 u8Var = this.n;
        int M = nm.M(24.0f);
        int v0 = yle.v0(null, yle.zi, false);
        u8Var.setBackground(yle.h0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(yle.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.S = yle.v0(null, i2, false);
        if (z) {
            az5 az5Var = this.M;
            if (az5Var != null) {
                az5Var.postRunnable(new s45(this, (byte) 29));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = yle.A6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(yle.v0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(yle.v0(null, i4, false));
            }
            return;
        }
        Intro.a(yle.v0(null, i2, false));
    }

    @Override
    public final boolean isLightStatusBar() {
        if (so2.h(yle.v0(null, yle.X5, true)) > 0.699999988079071d) {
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
        mk7.g1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.J = new CharSequence[]{null, fj6.M0(2131747278, null), fj6.M0(2131747276, null), fj6.M0(2131747272, null), fj6.M0(2131747274, null), fj6.M0(2131747270, null)};
        this.K = new String[]{fj6.M0(2131747281, null), fj6.M0(2131747279, null), fj6.M0(2131747277, null), fj6.M0(2131747273, null), fj6.M0(2131747275, null), fj6.M0(2131747271, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = true;
        nm.r(this.T);
        ex7.e().n(this, ex7.H4);
        ex7.f(this.c).n(this, ex7.K2);
        mk7.g1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override
    public final void onPause() {
        super.onPause();
        nm.P3(getParentActivity());
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = fj6.a0;
            ajf ajfVar = this.d;
            if (z) {
                ajfVar.setCurrentItem(6);
                this.x = 6;
            } else {
                ajfVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        nm.i2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        ru3 ru3Var = this.T;
        try {
            if (this.fragmentView != null) {
                int i = yle.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(yle.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.U || themedColor2 != this.V)) {
                    this.U = themedColor;
                    this.V = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int q1 = yle.q1(0.9f, getThemedColor(yle.u8));
                Drawable drawable = this.I;
                if (drawable != null && q1 != this.W) {
                    this.W = q1;
                    drawable.setColorFilter(q1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(yle.v0(null, yle.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(yle.v0(null, yle.k6, false));
                }
                u8 u8Var = this.n;
                if (u8Var != null) {
                    u8Var.setTextColor(yle.v0(null, yle.Bi, false));
                    yle.G1(this.n.getBackground(), yle.v0(null, yle.zi, false), true);
                }
                int v0 = yle.v0(null, i, false);
                ic9 ic9Var = this.w;
                if (ic9Var != null && v0 != this.X) {
                    this.X = v0;
                    ic9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                py0 py0Var = this.e;
                if (py0Var != null) {
                    py0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(yle.v0(null, yle.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(yle.v0(null, yle.A6, false));
                        }
                    }
                }
                if (this.M != null && this.S != yle.v0(null, yle.X5, false)) {
                    nm.r(ru3Var);
                    nm.i3(ru3Var, 100L);
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
