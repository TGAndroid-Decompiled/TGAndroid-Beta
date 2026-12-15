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
public final class jy5 extends e implements ov7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public iy5 J;
    public long K;
    public boolean L;
    public fi6 M;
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
    public psc d;
    public hy0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public n7a s;
    public eb9 w;
    public int x;
    public boolean y;

    public jy5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = glc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new ex3(this, (byte) 16);
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy5.a0():void");
    }

    public final void b0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = eyb.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(eyb.yi)});
        this.F.setColorFilter(eyb.p1(0.9f, getThemedColor(eyb.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = eyb.X5;
        view.setBackgroundColor(eyb.v0(null, i2, false));
        this.f.setTextColor(eyb.v0(null, eyb.k6, false));
        this.n.setTextColor(eyb.v0(null, eyb.Bi, false));
        w8 w8Var = this.n;
        int M = bm.M(24.0f);
        int v0 = eyb.v0(null, eyb.zi, false);
        w8Var.setBackground(eyb.g0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(eyb.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = eyb.v0(null, i2, false);
        if (z) {
            iy5 iy5Var = this.J;
            if (iy5Var != null) {
                iy5Var.postRunnable(new xb5(this, (byte) 21));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = eyb.A6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(eyb.v0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(eyb.v0(null, i4, false));
            }
            return;
        }
        Intro.a(eyb.v0(null, i2, false));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = o40.e(context, 2131232809);
        this.F = e;
        e.setBounds(0, bm.M(8.666f), bm.M(115.0f), bm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131747390, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, j3f.e(28, 28, 17));
        n7a n7aVar = new n7a(this, context, frameLayout, (byte) 20);
        this.s = n7aVar;
        scrollView.addView(n7aVar, j3f.x(-1, -2, 51));
        eb9 eb9Var = new eb9(2131624237, bm.M(28.0f), bm.M(28.0f), true, null);
        this.w = eb9Var;
        eb9Var.h = true;
        eb9Var.a0 = true;
        eb9Var.j();
        eb9 eb9Var2 = this.w;
        if (eyb.A0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        eb9Var2.L(i);
        eb9 eb9Var3 = this.w;
        if (eyb.A0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        eb9Var3.J(i2, false, false);
        if (eyb.A0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(ii6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new fy5(this, imageView, (byte) 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, j3f.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, j3f.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new hy5(this, (byte) 0));
        psc pscVar = new psc(context);
        this.d = pscVar;
        pscVar.setAdapter(new rh5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, j3f.c(-1.0f, -1));
        this.d.b(new iw(this, (byte) 1));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        t9f.b(w8Var, 0.02f, 1.2f);
        this.n.setText(ii6.M0(2131744471, null));
        this.n.setGravity(17);
        this.n.setTypeface(bm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.s.addView(this.n, j3f.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final jy5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                jy5 jy5Var = this.b;
                switch (b) {
                    case 0:
                        if (!jy5Var.E) {
                            jy5Var.E = true;
                            jy5Var.presentFragment(new lo6(), true);
                            jy5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!jy5Var.E && jy5Var.M != null) {
                            jy5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            sv7.e().a(new xv0(jy5Var, deVar, (byte) 1), 280);
                            ii6.D0().d(jy5Var.M, true, false, jy5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        hy0 hy0Var = new hy0(context, this.d, 6);
        this.e = hy0Var;
        this.s.addView(hy0Var, j3f.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, j3f.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final jy5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                jy5 jy5Var = this.b;
                switch (b) {
                    case 0:
                        if (!jy5Var.E) {
                            jy5Var.E = true;
                            jy5Var.presentFragment(new lo6(), true);
                            jy5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!jy5Var.E && jy5Var.M != null) {
                            jy5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            sv7.e().a(new xv0(jy5Var, deVar, (byte) 1), 280);
                            ii6.D0().d(jy5Var.M, true, false, jy5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, j3f.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        sv7.e().b(this, sv7.D4);
        int i4 = this.c;
        sv7.f(i4).b(this, sv7.K2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        ii6.D0().V0(i4, true);
        a0();
        this.y = true;
        b0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != sv7.D4 && i != sv7.K2) {
            return;
        }
        a0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return laf.a(new b20(this, (byte) 8), eyb.X5, eyb.k6, eyb.J9, eyb.K9, eyb.Bi, eyb.A6);
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hp2.h(eyb.v0(null, eyb.X5, true)) > 0.699999988079071d) {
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
        mj7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, ii6.M0(2131747388, null), ii6.M0(2131747386, null), ii6.M0(2131747382, null), ii6.M0(2131747384, null), ii6.M0(2131747380, null)};
        this.H = new String[]{ii6.M0(2131747391, null), ii6.M0(2131747389, null), ii6.M0(2131747387, null), ii6.M0(2131747383, null), ii6.M0(2131747385, null), ii6.M0(2131747381, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        bm.r(this.Q);
        sv7.e().n(this, sv7.D4);
        sv7.f(this.c).n(this, sv7.K2);
        mj7.e1().edit().putLong("intro_crashed_time", 0L).apply();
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
            boolean z = ii6.a0;
            psc pscVar = this.d;
            if (z) {
                pscVar.setCurrentItem(6);
                this.x = 6;
            } else {
                pscVar.setCurrentItem(0);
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
                int i = eyb.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(eyb.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = eyb.p1(0.9f, getThemedColor(eyb.u8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(eyb.v0(null, eyb.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(eyb.v0(null, eyb.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(eyb.v0(null, eyb.Bi, false));
                    eyb.F1(this.n.getBackground(), eyb.v0(null, eyb.zi, false), true);
                }
                int v0 = eyb.v0(null, i, false);
                eb9 eb9Var = this.w;
                if (eb9Var != null && v0 != this.U) {
                    this.U = v0;
                    eb9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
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
                            textView2.setTextColor(eyb.v0(null, eyb.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(eyb.v0(null, eyb.A6, false));
                        }
                    }
                }
                if (this.J != null && this.P != eyb.v0(null, eyb.X5, false)) {
                    bm.r(ex3Var);
                    bm.g3(ex3Var, 100L);
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
