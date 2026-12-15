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
public final class iy5 extends e implements nv7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public hy5 J;
    public long K;
    public boolean L;
    public ei6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final dx3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public nsc d;
    public hy0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public m7a s;
    public db9 w;
    public int x;
    public boolean y;

    public iy5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = dlc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new dx3(this, (byte) 16);
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy5.a0():void");
    }

    public final void b0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = cyb.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(cyb.yi)});
        this.F.setColorFilter(cyb.p1(0.9f, getThemedColor(cyb.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = cyb.X5;
        view.setBackgroundColor(cyb.v0(null, i2, false));
        this.f.setTextColor(cyb.v0(null, cyb.k6, false));
        this.n.setTextColor(cyb.v0(null, cyb.Bi, false));
        w8 w8Var = this.n;
        int M = bm.M(24.0f);
        int v0 = cyb.v0(null, cyb.zi, false);
        w8Var.setBackground(cyb.g0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(cyb.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = cyb.v0(null, i2, false);
        if (z) {
            hy5 hy5Var = this.J;
            if (hy5Var != null) {
                hy5Var.postRunnable(new wb5(this, (byte) 21));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = cyb.A6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(cyb.v0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(cyb.v0(null, i4, false));
            }
            return;
        }
        Intro.a(cyb.v0(null, i2, false));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = o40.e(context, 2131232809);
        this.F = e;
        e.setBounds(0, bm.M(8.666f), bm.M(115.0f), bm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131747390, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, h3f.e(28, 28, 17));
        m7a m7aVar = new m7a(this, context, frameLayout, (byte) 20);
        this.s = m7aVar;
        scrollView.addView(m7aVar, h3f.x(-1, -2, 51));
        db9 db9Var = new db9(2131624237, bm.M(28.0f), bm.M(28.0f), true, null);
        this.w = db9Var;
        db9Var.h = true;
        db9Var.a0 = true;
        db9Var.j();
        db9 db9Var2 = this.w;
        if (cyb.A0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        db9Var2.L(i);
        db9 db9Var3 = this.w;
        if (cyb.A0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        db9Var3.J(i2, false, false);
        if (cyb.A0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(hi6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new ey5(this, imageView, (byte) 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, h3f.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, h3f.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new gy5(this, (byte) 0));
        nsc nscVar = new nsc(context);
        this.d = nscVar;
        nscVar.setAdapter(new qh5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, h3f.c(-1.0f, -1));
        this.d.b(new iw(this, (byte) 1));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        r9f.b(w8Var, 0.02f, 1.2f);
        this.n.setText(hi6.M0(2131744471, null));
        this.n.setGravity(17);
        this.n.setTypeface(bm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.s.addView(this.n, h3f.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final iy5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                iy5 iy5Var = this.b;
                switch (b) {
                    case 0:
                        if (!iy5Var.E) {
                            iy5Var.E = true;
                            iy5Var.presentFragment(new ko6(), true);
                            iy5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!iy5Var.E && iy5Var.M != null) {
                            iy5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            rv7.e().a(new xv0(iy5Var, deVar, (byte) 1), 280);
                            hi6.D0().d(iy5Var.M, true, false, iy5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        hy0 hy0Var = new hy0(context, this.d, 6);
        this.e = hy0Var;
        this.s.addView(hy0Var, h3f.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, h3f.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final iy5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                iy5 iy5Var = this.b;
                switch (b) {
                    case 0:
                        if (!iy5Var.E) {
                            iy5Var.E = true;
                            iy5Var.presentFragment(new ko6(), true);
                            iy5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!iy5Var.E && iy5Var.M != null) {
                            iy5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            rv7.e().a(new xv0(iy5Var, deVar, (byte) 1), 280);
                            hi6.D0().d(iy5Var.M, true, false, iy5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, h3f.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        rv7.e().b(this, rv7.D4);
        int i4 = this.c;
        rv7.f(i4).b(this, rv7.K2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        hi6.D0().V0(i4, true);
        a0();
        this.y = true;
        b0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != rv7.D4 && i != rv7.K2) {
            return;
        }
        a0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return jaf.a(new b20(this, (byte) 8), cyb.X5, cyb.k6, cyb.J9, cyb.K9, cyb.Bi, cyb.A6);
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hp2.h(cyb.v0(null, cyb.X5, true)) > 0.699999988079071d) {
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
        lj7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, hi6.M0(2131747388, null), hi6.M0(2131747386, null), hi6.M0(2131747382, null), hi6.M0(2131747384, null), hi6.M0(2131747380, null)};
        this.H = new String[]{hi6.M0(2131747391, null), hi6.M0(2131747389, null), hi6.M0(2131747387, null), hi6.M0(2131747383, null), hi6.M0(2131747385, null), hi6.M0(2131747381, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        bm.r(this.Q);
        rv7.e().n(this, rv7.D4);
        rv7.f(this.c).n(this, rv7.K2);
        lj7.e1().edit().putLong("intro_crashed_time", 0L).apply();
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
            boolean z = hi6.a0;
            nsc nscVar = this.d;
            if (z) {
                nscVar.setCurrentItem(6);
                this.x = 6;
            } else {
                nscVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        bm.h2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        dx3 dx3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = cyb.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(cyb.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = cyb.p1(0.9f, getThemedColor(cyb.u8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(cyb.v0(null, cyb.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(cyb.v0(null, cyb.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(cyb.v0(null, cyb.Bi, false));
                    cyb.F1(this.n.getBackground(), cyb.v0(null, cyb.zi, false), true);
                }
                int v0 = cyb.v0(null, i, false);
                db9 db9Var = this.w;
                if (db9Var != null && v0 != this.U) {
                    this.U = v0;
                    db9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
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
                            textView2.setTextColor(cyb.v0(null, cyb.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(cyb.v0(null, cyb.A6, false));
                        }
                    }
                }
                if (this.J != null && this.P != cyb.v0(null, cyb.X5, false)) {
                    bm.r(dx3Var);
                    bm.g3(dx3Var, 100L);
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
