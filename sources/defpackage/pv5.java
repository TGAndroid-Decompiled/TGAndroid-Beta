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
public final class pv5 extends e implements ss7 {
    public boolean H;
    public Drawable I;
    public CharSequence[] J;
    public String[] K;
    public int L;
    public ov5 M;
    public long N;
    public boolean O;
    public of6 P;
    public boolean Q;
    public boolean R;
    public int S;
    public final bt3 T;
    public int U;
    public int V;
    public int W;
    public int X;
    public final Object a;
    public final Object b;
    public final int c;
    public erf d;
    public ey0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public o2a s;
    public a79 w;
    public int x;
    public boolean y;

    public pv5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = zhf.w0;
        this.x = 0;
        this.y = false;
        this.H = false;
        this.T = new bt3(this, (byte) 19);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = c50.e(context, 2131232814);
        this.I = e;
        e.setBounds(0, pm.M(8.666f), pm.M(115.0f), pm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131747280, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.I), 0, spannableStringBuilder.length(), 33);
        this.J[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, g2i.e(28, 28, 17));
        o2a o2aVar = new o2a(this, context, frameLayout, (byte) 22);
        this.s = o2aVar;
        scrollView.addView(o2aVar, g2i.x(-1, -2, 51));
        a79 a79Var = new a79(2131624251, pm.M(28.0f), pm.M(28.0f), true, null);
        this.w = a79Var;
        a79Var.h = true;
        a79Var.d0 = true;
        a79Var.j();
        a79 a79Var2 = this.w;
        if (ave.B0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        a79Var2.L(i);
        a79 a79Var3 = this.w;
        if (ave.B0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        a79Var3.J(i2, false, false);
        if (ave.B0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(rf6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new ug3(this, imageView, (byte) 29));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, g2i.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, g2i.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new nv5(this, (byte) 0));
        erf erfVar = new erf(context);
        this.d = erfVar;
        erfVar.setAdapter(new uw(this, (byte) 2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, g2i.c(-1.0f, -1));
        this.d.b(new sw(this, (byte) 3));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        u8i.b(w8Var, 0.02f, 1.2f);
        this.n.setText(rf6.M0(2131744329, null));
        this.n.setGravity(17);
        this.n.setTypeface(pm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        this.s.addView(this.n, g2i.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final pv5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pv5 pv5Var = this.b;
                switch (b) {
                    case 0:
                        if (!pv5Var.H) {
                            pv5Var.H = true;
                            pv5Var.presentFragment(new tl6(), true);
                            pv5Var.Q = true;
                            return;
                        }
                        return;
                    default:
                        if (!pv5Var.H && pv5Var.P != null) {
                            pv5Var.H = true;
                            bf bfVar = new bf(3, null, view.getContext());
                            bfVar.m0 = false;
                            bfVar.r(1000L);
                            ws7.e().a(new uv0(pv5Var, bfVar, (byte) 1), 284);
                            rf6.D0().d(pv5Var.P, true, false, pv5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        ey0 ey0Var = new ey0(context, this.d, 6);
        this.e = ey0Var;
        this.s.addView(ey0Var, g2i.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, g2i.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final pv5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pv5 pv5Var = this.b;
                switch (b) {
                    case 0:
                        if (!pv5Var.H) {
                            pv5Var.H = true;
                            pv5Var.presentFragment(new tl6(), true);
                            pv5Var.Q = true;
                            return;
                        }
                        return;
                    default:
                        if (!pv5Var.H && pv5Var.P != null) {
                            pv5Var.H = true;
                            bf bfVar = new bf(3, null, view.getContext());
                            bfVar.m0 = false;
                            bfVar.r(1000L);
                            ws7.e().a(new uv0(pv5Var, bfVar, (byte) 1), 284);
                            rf6.D0().d(pv5Var.P, true, false, pv5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, g2i.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        ws7.e().b(this, ws7.H4);
        int i4 = this.c;
        ws7.f(i4).b(this, ws7.K2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        rf6.D0().V0(i4, true);
        e0();
        this.y = true;
        f0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ws7.H4 && i != ws7.K2) {
            return;
        }
        e0();
    }

    public final void e0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pv5.e0():void");
    }

    public final void f0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = ave.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(ave.yi)});
        this.I.setColorFilter(ave.q1(0.9f, getThemedColor(ave.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = ave.X5;
        view.setBackgroundColor(ave.v0(null, i2, false));
        this.f.setTextColor(ave.v0(null, ave.k6, false));
        this.n.setTextColor(ave.v0(null, ave.Bi, false));
        w8 w8Var = this.n;
        int M = pm.M(24.0f);
        int v0 = ave.v0(null, ave.zi, false);
        w8Var.setBackground(ave.h0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(ave.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.S = ave.v0(null, i2, false);
        if (z) {
            ov5 ov5Var = this.M;
            if (ov5Var != null) {
                ov5Var.postRunnable(new u65(this, (byte) 26));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = ave.A6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(ave.v0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(ave.v0(null, i4, false));
            }
            return;
        }
        Intro.a(ave.v0(null, i2, false));
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return eai.a(new q20(this, (byte) 8), ave.X5, ave.k6, ave.J9, ave.K9, ave.Bi, ave.A6);
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (en2.h(ave.v0(null, ave.X5, true)) > 0.699999988079071d) {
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
        gg7.g1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.J = new CharSequence[]{null, rf6.M0(2131747278, null), rf6.M0(2131747276, null), rf6.M0(2131747272, null), rf6.M0(2131747274, null), rf6.M0(2131747270, null)};
        this.K = new String[]{rf6.M0(2131747281, null), rf6.M0(2131747279, null), rf6.M0(2131747277, null), rf6.M0(2131747273, null), rf6.M0(2131747275, null), rf6.M0(2131747271, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = true;
        pm.r(this.T);
        ws7.e().n(this, ws7.H4);
        ws7.f(this.c).n(this, ws7.K2);
        gg7.g1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override
    public final void onPause() {
        super.onPause();
        pm.P3(getParentActivity());
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = rf6.a0;
            erf erfVar = this.d;
            if (z) {
                erfVar.setCurrentItem(6);
                this.x = 6;
            } else {
                erfVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        pm.i2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        bt3 bt3Var = this.T;
        try {
            if (this.fragmentView != null) {
                int i = ave.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(ave.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.U || themedColor2 != this.V)) {
                    this.U = themedColor;
                    this.V = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int q1 = ave.q1(0.9f, getThemedColor(ave.u8));
                Drawable drawable = this.I;
                if (drawable != null && q1 != this.W) {
                    this.W = q1;
                    drawable.setColorFilter(q1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(ave.v0(null, ave.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(ave.v0(null, ave.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(ave.v0(null, ave.Bi, false));
                    ave.G1(this.n.getBackground(), ave.v0(null, ave.zi, false), true);
                }
                int v0 = ave.v0(null, i, false);
                a79 a79Var = this.w;
                if (a79Var != null && v0 != this.X) {
                    this.X = v0;
                    a79Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                ey0 ey0Var = this.e;
                if (ey0Var != null) {
                    ey0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(ave.v0(null, ave.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(ave.v0(null, ave.A6, false));
                        }
                    }
                }
                if (this.M != null && this.S != ave.v0(null, ave.X5, false)) {
                    pm.r(bt3Var);
                    pm.i3(bt3Var, 100L);
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
