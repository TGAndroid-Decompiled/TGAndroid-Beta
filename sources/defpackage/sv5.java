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
public final class sv5 extends e implements zr7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public rv5 J;
    public long K;
    public boolean L;
    public lf6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final fw3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public foc d;
    public wx0 e;
    public TextView f;
    public GradientDrawable h;
    public t8 n;
    public FrameLayout r;
    public eu s;
    public k79 w;
    public int x;
    public boolean y;

    public sv5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = xgc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new fw3(this, (byte) 16);
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sv5.Z():void");
    }

    public final void a0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = wtb.Fi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(wtb.Gi)});
        this.F.setColorFilter(wtb.p1(0.9f, getThemedColor(wtb.A8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = wtb.d6;
        view.setBackgroundColor(wtb.w0(null, i2, false));
        this.f.setTextColor(wtb.w0(null, wtb.q6, false));
        this.n.setTextColor(wtb.w0(null, wtb.Ji, false));
        t8 t8Var = this.n;
        int M = ol.M(24.0f);
        int w0 = wtb.w0(null, wtb.Hi, false);
        t8Var.setBackground(wtb.i0(M, M, M, M, 0, w0, w0));
        this.w.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = wtb.w0(null, i2, false);
        if (z) {
            rv5 rv5Var = this.J;
            if (rv5Var != null) {
                rv5Var.postRunnable(new qc5(this, (byte) 17));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = wtb.G6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(wtb.w0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(wtb.w0(null, i4, false));
            }
            return;
        }
        Intro.a(wtb.w0(null, i2, false));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = z00.e(context, 2131232802);
        this.F = e;
        e.setBounds(0, ol.M(8.666f), ol.M(115.0f), ol.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131747462, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, sye.e(28, 28, 17));
        eu euVar = new eu(this, context, frameLayout, (byte) 19);
        this.s = euVar;
        scrollView.addView(euVar, sye.x(-1, -2, 51));
        k79 k79Var = new k79(2131624236, ol.M(28.0f), ol.M(28.0f), true, null);
        this.w = k79Var;
        k79Var.h = true;
        k79Var.a0 = true;
        k79Var.j();
        k79 k79Var2 = this.w;
        if (wtb.B0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        k79Var2.L(i);
        k79 k79Var3 = this.w;
        if (wtb.B0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        k79Var3.J(i2, false, false);
        if (wtb.B0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(of6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new ig3(this, imageView, (byte) 27));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, sye.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, sye.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new qv5(this, (byte) 0));
        foc focVar = new foc(context);
        this.d = focVar;
        focVar.setAdapter(new af5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, sye.c(-1.0f, -1));
        this.d.b(new xv(this, (byte) 1));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        t8 t8Var = new t8(this, context);
        this.n = t8Var;
        d5f.b(t8Var, 0.02f, 1.2f);
        this.n.setText(of6.M0(2131744554, null));
        this.n.setGravity(17);
        this.n.setTypeface(ol.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        this.s.addView(this.n, sye.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final sv5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                sv5 sv5Var = this.b;
                switch (b) {
                    case 0:
                        if (!sv5Var.E) {
                            sv5Var.E = true;
                            sv5Var.presentFragment(new rl6(), true);
                            sv5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!sv5Var.E && sv5Var.M != null) {
                            sv5Var.E = true;
                            pd pdVar = new pd(3, null, view.getContext());
                            pdVar.j0 = false;
                            pdVar.q(1000L);
                            ds7.e().a(new mv0(sv5Var, pdVar, (byte) 1), 278);
                            of6.D0().d(sv5Var.M, true, false, sv5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        wx0 wx0Var = new wx0(context, this.d, 6);
        this.e = wx0Var;
        this.s.addView(wx0Var, sye.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, sye.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final sv5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                sv5 sv5Var = this.b;
                switch (b) {
                    case 0:
                        if (!sv5Var.E) {
                            sv5Var.E = true;
                            sv5Var.presentFragment(new rl6(), true);
                            sv5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!sv5Var.E && sv5Var.M != null) {
                            sv5Var.E = true;
                            pd pdVar = new pd(3, null, view.getContext());
                            pdVar.j0 = false;
                            pdVar.q(1000L);
                            ds7.e().a(new mv0(sv5Var, pdVar, (byte) 1), 278);
                            of6.D0().d(sv5Var.M, true, false, sv5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, sye.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        ds7.e().b(this, ds7.B4);
        int i4 = this.c;
        ds7.f(i4).b(this, ds7.I2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        of6.D0().V0(i4, true);
        Z();
        this.y = true;
        a0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ds7.B4 && i != ds7.I2) {
            return;
        }
        Z();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return u5f.a(new r10(this, (byte) 8), wtb.d6, wtb.q6, wtb.P9, wtb.Q9, wtb.Ji, wtb.G6);
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (lo2.h(wtb.w0(null, wtb.d6, true)) > 0.699999988079071d) {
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
        yg7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, of6.M0(2131747460, null), of6.M0(2131747458, null), of6.M0(2131747454, null), of6.M0(2131747456, null), of6.M0(2131747452, null)};
        this.H = new String[]{of6.M0(2131747463, null), of6.M0(2131747461, null), of6.M0(2131747459, null), of6.M0(2131747455, null), of6.M0(2131747457, null), of6.M0(2131747453, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        ol.r(this.Q);
        ds7.e().n(this, ds7.B4);
        ds7.f(this.c).n(this, ds7.I2);
        yg7.e1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ol.L3(getParentActivity());
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = of6.a0;
            foc focVar = this.d;
            if (z) {
                focVar.setCurrentItem(6);
                this.x = 6;
            } else {
                focVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        ol.f2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        fw3 fw3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = wtb.Fi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(wtb.Gi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = wtb.p1(0.9f, getThemedColor(wtb.A8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(wtb.w0(null, wtb.d6, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(wtb.w0(null, wtb.q6, false));
                }
                t8 t8Var = this.n;
                if (t8Var != null) {
                    t8Var.setTextColor(wtb.w0(null, wtb.Ji, false));
                    wtb.F1(this.n.getBackground(), wtb.w0(null, wtb.Hi, false), true);
                }
                int w0 = wtb.w0(null, i, false);
                k79 k79Var = this.w;
                if (k79Var != null && w0 != this.U) {
                    this.U = w0;
                    k79Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                }
                wx0 wx0Var = this.e;
                if (wx0Var != null) {
                    wx0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(wtb.w0(null, wtb.G6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(wtb.w0(null, wtb.G6, false));
                        }
                    }
                }
                if (this.J != null && this.P != wtb.w0(null, wtb.d6, false)) {
                    ol.r(fw3Var);
                    ol.e3(fw3Var, 100L);
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
