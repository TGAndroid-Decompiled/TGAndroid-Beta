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
public final class kx5 extends e implements nu7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public jx5 J;
    public long K;
    public boolean L;
    public gh6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final ow3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public mqc d;
    public hy0 e;
    public TextView f;
    public GradientDrawable h;
    public v8 n;
    public FrameLayout r;
    public f6a s;
    public z99 w;
    public int x;
    public boolean y;

    public kx5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = djc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new ow3(this, (byte) 16);
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kx5.a0():void");
    }

    public final void b0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = jwb.Di;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(jwb.Ei)});
        this.F.setColorFilter(jwb.r1(0.9f, getThemedColor(jwb.A8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = jwb.d6;
        view.setBackgroundColor(jwb.x0(null, i2, false));
        this.f.setTextColor(jwb.x0(null, jwb.q6, false));
        this.n.setTextColor(jwb.x0(null, jwb.Hi, false));
        v8 v8Var = this.n;
        int M = am.M(24.0f);
        int x0 = jwb.x0(null, jwb.Fi, false);
        v8Var.setBackground(jwb.i0(M, M, M, M, 0, x0, x0));
        this.w.setColorFilter(new PorterDuffColorFilter(jwb.x0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = jwb.x0(null, i2, false);
        if (z) {
            jx5 jx5Var = this.J;
            if (jx5Var != null) {
                jx5Var.postRunnable(new cb5(this, (byte) 20));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = jwb.G6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(jwb.x0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(jwb.x0(null, i4, false));
            }
            return;
        }
        Intro.a(jwb.x0(null, i2, false));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = j10.e(context, 2131232809);
        this.F = e;
        e.setBounds(0, am.M(8.666f), am.M(115.0f), am.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131747406, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, b1f.e(28, 28, 17));
        f6a f6aVar = new f6a(this, context, frameLayout, (byte) 20);
        this.s = f6aVar;
        scrollView.addView(f6aVar, b1f.x(-1, -2, 51));
        z99 z99Var = new z99(2131624237, am.M(28.0f), am.M(28.0f), true, null);
        this.w = z99Var;
        z99Var.h = true;
        z99Var.a0 = true;
        z99Var.j();
        z99 z99Var2 = this.w;
        if (jwb.C0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        z99Var2.L(i);
        z99 z99Var3 = this.w;
        if (jwb.C0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        z99Var3.J(i2, false, false);
        if (jwb.C0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(jh6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new gx5(this, imageView, (byte) 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, b1f.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, b1f.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new ix5(this, (byte) 0));
        mqc mqcVar = new mqc(context);
        this.d = mqcVar;
        mqcVar.setAdapter(new tg5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, b1f.c(-1.0f, -1));
        this.d.b(new hw(this, (byte) 1));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        v8 v8Var = new v8(this, context);
        this.n = v8Var;
        n7f.b(v8Var, 0.02f, 1.2f);
        this.n.setText(jh6.M0(2131744487, null));
        this.n.setGravity(17);
        this.n.setTypeface(am.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        this.s.addView(this.n, b1f.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final kx5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                kx5 kx5Var = this.b;
                switch (b) {
                    case 0:
                        if (!kx5Var.E) {
                            kx5Var.E = true;
                            kx5Var.presentFragment(new nn6(), true);
                            kx5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!kx5Var.E && kx5Var.M != null) {
                            kx5Var.E = true;
                            ce ceVar = new ce(3, null, view.getContext());
                            ceVar.j0 = false;
                            ceVar.r(1000L);
                            ru7.e().a(new xv0(kx5Var, ceVar, (byte) 1), 280);
                            jh6.D0().d(kx5Var.M, true, false, kx5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        hy0 hy0Var = new hy0(context, this.d, 6);
        this.e = hy0Var;
        this.s.addView(hy0Var, b1f.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, b1f.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final kx5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                kx5 kx5Var = this.b;
                switch (b) {
                    case 0:
                        if (!kx5Var.E) {
                            kx5Var.E = true;
                            kx5Var.presentFragment(new nn6(), true);
                            kx5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!kx5Var.E && kx5Var.M != null) {
                            kx5Var.E = true;
                            ce ceVar = new ce(3, null, view.getContext());
                            ceVar.j0 = false;
                            ceVar.r(1000L);
                            ru7.e().a(new xv0(kx5Var, ceVar, (byte) 1), 280);
                            jh6.D0().d(kx5Var.M, true, false, kx5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, b1f.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        ru7.e().b(this, ru7.D4);
        int i4 = this.c;
        ru7.f(i4).b(this, ru7.K2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        jh6.D0().V0(i4, true);
        a0();
        this.y = true;
        b0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ru7.D4 && i != ru7.K2) {
            return;
        }
        a0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return f8f.a(new b20(this, (byte) 8), jwb.d6, jwb.q6, jwb.P9, jwb.Q9, jwb.Hi, jwb.G6);
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (vo2.h(jwb.x0(null, jwb.d6, true)) > 0.699999988079071d) {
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
        li7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, jh6.M0(2131747404, null), jh6.M0(2131747402, null), jh6.M0(2131747398, null), jh6.M0(2131747400, null), jh6.M0(2131747396, null)};
        this.H = new String[]{jh6.M0(2131747407, null), jh6.M0(2131747405, null), jh6.M0(2131747403, null), jh6.M0(2131747399, null), jh6.M0(2131747401, null), jh6.M0(2131747397, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        am.r(this.Q);
        ru7.e().n(this, ru7.D4);
        ru7.f(this.c).n(this, ru7.K2);
        li7.e1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override
    public final void onPause() {
        super.onPause();
        am.N3(getParentActivity());
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = jh6.a0;
            mqc mqcVar = this.d;
            if (z) {
                mqcVar.setCurrentItem(6);
                this.x = 6;
            } else {
                mqcVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        am.h2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        ow3 ow3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = jwb.Di;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(jwb.Ei);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int r1 = jwb.r1(0.9f, getThemedColor(jwb.A8));
                Drawable drawable = this.F;
                if (drawable != null && r1 != this.T) {
                    this.T = r1;
                    drawable.setColorFilter(r1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(jwb.x0(null, jwb.d6, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(jwb.x0(null, jwb.q6, false));
                }
                v8 v8Var = this.n;
                if (v8Var != null) {
                    v8Var.setTextColor(jwb.x0(null, jwb.Hi, false));
                    jwb.H1(this.n.getBackground(), jwb.x0(null, jwb.Fi, false), true);
                }
                int x0 = jwb.x0(null, i, false);
                z99 z99Var = this.w;
                if (z99Var != null && x0 != this.U) {
                    this.U = x0;
                    z99Var.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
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
                            textView2.setTextColor(jwb.x0(null, jwb.G6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(jwb.x0(null, jwb.G6, false));
                        }
                    }
                }
                if (this.J != null && this.P != jwb.x0(null, jwb.d6, false)) {
                    am.r(ow3Var);
                    am.g3(ow3Var, 100L);
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
