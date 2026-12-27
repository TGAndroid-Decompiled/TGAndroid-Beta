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
public final class o46 extends e implements a38 {
    public boolean H;
    public Drawable I;
    public CharSequence[] J;
    public String[] K;
    public int L;
    public n46 M;
    public long N;
    public boolean O;
    public no6 P;
    public boolean Q;
    public boolean R;
    public int S;
    public final u04 T;
    public int U;
    public int V;
    public int W;
    public int X;
    public final Object a;
    public final Object b;
    public final int c;
    public poe d;
    public pz0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public pga s;
    public qj9 w;
    public int x;
    public boolean y;

    public o46() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = mfe.w0;
        this.x = 0;
        this.y = false;
        this.H = false;
        this.T = new u04(this, (byte) 16);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = w50.e(context, 2131232814);
        this.I = e;
        e.setBounds(0, an.M(8.666f), an.M(115.0f), an.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131747313, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.I), 0, spannableStringBuilder.length(), 33);
        this.J[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, tzg.e(28, 28, 17));
        pga pgaVar = new pga(this, context, frameLayout, (byte) 20);
        this.s = pgaVar;
        scrollView.addView(pgaVar, tzg.x(-1, -2, 51));
        qj9 qj9Var = new qj9(2131624251, an.M(28.0f), an.M(28.0f), true, null);
        this.w = qj9Var;
        qj9Var.h = true;
        qj9Var.d0 = true;
        qj9Var.j();
        qj9 qj9Var2 = this.w;
        if (ord.B0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        qj9Var2.L(i);
        qj9 qj9Var3 = this.w;
        if (ord.B0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        qj9Var3.J(i2, false, false);
        if (ord.B0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(qo6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new j46(this, imageView, (byte) 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, tzg.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, tzg.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new l46(this, (byte) 0));
        poe poeVar = new poe(context);
        this.d = poeVar;
        poeVar.setAdapter(new kn5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, tzg.c(-1.0f, -1));
        this.d.b(new ix(this, (byte) 1));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        m6h.b(w8Var, 0.02f, 1.2f);
        this.n.setText(qo6.M0(2131744364, null));
        this.n.setGravity(17);
        this.n.setTypeface(an.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        this.s.addView(this.n, tzg.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final o46 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                o46 o46Var = this.b;
                switch (b) {
                    case 0:
                        if (!o46Var.H) {
                            o46Var.H = true;
                            o46Var.presentFragment(new xu6(), true);
                            o46Var.Q = true;
                            return;
                        }
                        return;
                    default:
                        if (!o46Var.H && o46Var.P != null) {
                            o46Var.H = true;
                            df dfVar = new df(3, null, view.getContext());
                            dfVar.m0 = false;
                            dfVar.r(1000L);
                            e38.e().a(new fx0(o46Var, dfVar, (byte) 1), 284);
                            qo6.D0().d(o46Var.P, true, false, o46Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        pz0 pz0Var = new pz0(context, this.d, 6);
        this.e = pz0Var;
        this.s.addView(pz0Var, tzg.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, tzg.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final o46 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                o46 o46Var = this.b;
                switch (b) {
                    case 0:
                        if (!o46Var.H) {
                            o46Var.H = true;
                            o46Var.presentFragment(new xu6(), true);
                            o46Var.Q = true;
                            return;
                        }
                        return;
                    default:
                        if (!o46Var.H && o46Var.P != null) {
                            o46Var.H = true;
                            df dfVar = new df(3, null, view.getContext());
                            dfVar.m0 = false;
                            dfVar.r(1000L);
                            e38.e().a(new fx0(o46Var, dfVar, (byte) 1), 284);
                            qo6.D0().d(o46Var.P, true, false, o46Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, tzg.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        e38.e().b(this, e38.H4);
        int i4 = this.c;
        e38.f(i4).b(this, e38.K2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        qo6.D0().V0(i4, true);
        h0();
        this.y = true;
        i0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != e38.H4 && i != e38.K2) {
            return;
        }
        h0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return c7h.a(new k30(this, (byte) 8), ord.X5, ord.k6, ord.J9, ord.K9, ord.Bi, ord.A6);
    }

    public final void h0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o46.h0():void");
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    public final void i0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = ord.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(ord.yi)});
        this.I.setColorFilter(ord.q1(0.9f, getThemedColor(ord.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = ord.X5;
        view.setBackgroundColor(ord.v0(null, i2, false));
        this.f.setTextColor(ord.v0(null, ord.k6, false));
        this.n.setTextColor(ord.v0(null, ord.Bi, false));
        w8 w8Var = this.n;
        int M = an.M(24.0f);
        int v0 = ord.v0(null, ord.zi, false);
        w8Var.setBackground(ord.h0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(ord.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.S = ord.v0(null, i2, false);
        if (z) {
            n46 n46Var = this.M;
            if (n46Var != null) {
                n46Var.postRunnable(new lb5(this, (byte) 27));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = ord.A6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(ord.v0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(ord.v0(null, i4, false));
            }
            return;
        }
        Intro.a(ord.v0(null, i2, false));
    }

    @Override
    public final boolean isLightStatusBar() {
        if (gr2.h(ord.v0(null, ord.X5, true)) > 0.699999988079071d) {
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
        kq7.g1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.J = new CharSequence[]{null, qo6.M0(2131747311, null), qo6.M0(2131747309, null), qo6.M0(2131747305, null), qo6.M0(2131747307, null), qo6.M0(2131747303, null)};
        this.K = new String[]{qo6.M0(2131747314, null), qo6.M0(2131747312, null), qo6.M0(2131747310, null), qo6.M0(2131747306, null), qo6.M0(2131747308, null), qo6.M0(2131747304, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = true;
        an.r(this.T);
        e38.e().n(this, e38.H4);
        e38.f(this.c).n(this, e38.K2);
        kq7.g1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override
    public final void onPause() {
        super.onPause();
        an.P3(getParentActivity());
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = qo6.a0;
            poe poeVar = this.d;
            if (z) {
                poeVar.setCurrentItem(6);
                this.x = 6;
            } else {
                poeVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        an.i2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        u04 u04Var = this.T;
        try {
            if (this.fragmentView != null) {
                int i = ord.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(ord.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.U || themedColor2 != this.V)) {
                    this.U = themedColor;
                    this.V = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int q1 = ord.q1(0.9f, getThemedColor(ord.u8));
                Drawable drawable = this.I;
                if (drawable != null && q1 != this.W) {
                    this.W = q1;
                    drawable.setColorFilter(q1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(ord.v0(null, ord.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(ord.v0(null, ord.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(ord.v0(null, ord.Bi, false));
                    ord.G1(this.n.getBackground(), ord.v0(null, ord.zi, false), true);
                }
                int v0 = ord.v0(null, i, false);
                qj9 qj9Var = this.w;
                if (qj9Var != null && v0 != this.X) {
                    this.X = v0;
                    qj9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                pz0 pz0Var = this.e;
                if (pz0Var != null) {
                    pz0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(ord.v0(null, ord.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(ord.v0(null, ord.A6, false));
                        }
                    }
                }
                if (this.M != null && this.S != ord.v0(null, ord.X5, false)) {
                    an.r(u04Var);
                    an.i3(u04Var, 100L);
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
