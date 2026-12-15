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
public final class ly5 extends e implements qv7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public ky5 J;
    public long K;
    public boolean L;
    public hi6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final ex3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public rsc d;
    public hy0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public p7a s;
    public gb9 w;
    public int x;
    public boolean y;

    public ly5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = ilc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new ex3(this, (byte) 16);
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly5.a0():void");
    }

    public final void b0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = gyb.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(gyb.yi)});
        this.F.setColorFilter(gyb.p1(0.9f, getThemedColor(gyb.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = gyb.X5;
        view.setBackgroundColor(gyb.v0(null, i2, false));
        this.f.setTextColor(gyb.v0(null, gyb.k6, false));
        this.n.setTextColor(gyb.v0(null, gyb.Bi, false));
        w8 w8Var = this.n;
        int M = bm.M(24.0f);
        int v0 = gyb.v0(null, gyb.zi, false);
        w8Var.setBackground(gyb.g0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(gyb.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = gyb.v0(null, i2, false);
        if (z) {
            ky5 ky5Var = this.J;
            if (ky5Var != null) {
                ky5Var.postRunnable(new ra5(this, (byte) 22));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = gyb.A6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(gyb.v0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(gyb.v0(null, i4, false));
            }
            return;
        }
        Intro.a(gyb.v0(null, i2, false));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = o40.e(context, 2131232809);
        this.F = e;
        e.setBounds(0, bm.M(8.666f), bm.M(115.0f), bm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131747390, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, l3f.e(28, 28, 17));
        p7a p7aVar = new p7a(this, context, frameLayout, (byte) 20);
        this.s = p7aVar;
        scrollView.addView(p7aVar, l3f.x(-1, -2, 51));
        gb9 gb9Var = new gb9(2131624237, bm.M(28.0f), bm.M(28.0f), true, null);
        this.w = gb9Var;
        gb9Var.h = true;
        gb9Var.a0 = true;
        gb9Var.j();
        gb9 gb9Var2 = this.w;
        if (gyb.A0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        gb9Var2.L(i);
        gb9 gb9Var3 = this.w;
        if (gyb.A0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        gb9Var3.J(i2, false, false);
        if (gyb.A0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(ki6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new hy5(this, imageView, (byte) 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, l3f.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, l3f.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new jy5(this, (byte) 0));
        rsc rscVar = new rsc(context);
        this.d = rscVar;
        rscVar.setAdapter(new th5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, l3f.c(-1.0f, -1));
        this.d.b(new iw(this, (byte) 1));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        v9f.b(w8Var, 0.02f, 1.2f);
        this.n.setText(ki6.M0(2131744471, null));
        this.n.setGravity(17);
        this.n.setTypeface(bm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.s.addView(this.n, l3f.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final ly5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ly5 ly5Var = this.b;
                switch (b) {
                    case 0:
                        if (!ly5Var.E) {
                            ly5Var.E = true;
                            ly5Var.presentFragment(new no6(), true);
                            ly5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!ly5Var.E && ly5Var.M != null) {
                            ly5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            uv7.e().a(new xv0(ly5Var, deVar, (byte) 1), 280);
                            ki6.D0().d(ly5Var.M, true, false, ly5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        hy0 hy0Var = new hy0(context, this.d, 6);
        this.e = hy0Var;
        this.s.addView(hy0Var, l3f.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, l3f.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final ly5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ly5 ly5Var = this.b;
                switch (b) {
                    case 0:
                        if (!ly5Var.E) {
                            ly5Var.E = true;
                            ly5Var.presentFragment(new no6(), true);
                            ly5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!ly5Var.E && ly5Var.M != null) {
                            ly5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            uv7.e().a(new xv0(ly5Var, deVar, (byte) 1), 280);
                            ki6.D0().d(ly5Var.M, true, false, ly5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, l3f.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        uv7.e().b(this, uv7.D4);
        int i4 = this.c;
        uv7.f(i4).b(this, uv7.K2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        ki6.D0().V0(i4, true);
        a0();
        this.y = true;
        b0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != uv7.D4 && i != uv7.K2) {
            return;
        }
        a0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return naf.a(new b20(this, (byte) 8), gyb.X5, gyb.k6, gyb.J9, gyb.K9, gyb.Bi, gyb.A6);
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hp2.h(gyb.v0(null, gyb.X5, true)) > 0.699999988079071d) {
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
        oj7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, ki6.M0(2131747388, null), ki6.M0(2131747386, null), ki6.M0(2131747382, null), ki6.M0(2131747384, null), ki6.M0(2131747380, null)};
        this.H = new String[]{ki6.M0(2131747391, null), ki6.M0(2131747389, null), ki6.M0(2131747387, null), ki6.M0(2131747383, null), ki6.M0(2131747385, null), ki6.M0(2131747381, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        bm.r(this.Q);
        uv7.e().n(this, uv7.D4);
        uv7.f(this.c).n(this, uv7.K2);
        oj7.e1().edit().putLong("intro_crashed_time", 0L).apply();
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
            boolean z = ki6.a0;
            rsc rscVar = this.d;
            if (z) {
                rscVar.setCurrentItem(6);
                this.x = 6;
            } else {
                rscVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        bm.h2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        ex3 ex3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = gyb.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(gyb.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = gyb.p1(0.9f, getThemedColor(gyb.u8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(gyb.v0(null, gyb.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(gyb.v0(null, gyb.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(gyb.v0(null, gyb.Bi, false));
                    gyb.F1(this.n.getBackground(), gyb.v0(null, gyb.zi, false), true);
                }
                int v0 = gyb.v0(null, i, false);
                gb9 gb9Var = this.w;
                if (gb9Var != null && v0 != this.U) {
                    this.U = v0;
                    gb9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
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
                            textView2.setTextColor(gyb.v0(null, gyb.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(gyb.v0(null, gyb.A6, false));
                        }
                    }
                }
                if (this.J != null && this.P != gyb.v0(null, gyb.X5, false)) {
                    bm.r(ex3Var);
                    bm.g3(ex3Var, 100L);
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
