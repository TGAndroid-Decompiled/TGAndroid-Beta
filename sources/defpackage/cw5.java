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
public final class cw5 extends e implements nt7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public bw5 J;
    public long K;
    public boolean L;
    public xf6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final hw3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public vpc d;
    public xx0 e;
    public TextView f;
    public GradientDrawable h;
    public u8 n;
    public FrameLayout r;
    public fu s;
    public u89 w;
    public int x;
    public boolean y;

    public cw5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = nic.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new hw3(this, (byte) 16);
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw5.Z():void");
    }

    public final void a0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = lvb.Fi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(lvb.Gi)});
        this.F.setColorFilter(lvb.p1(0.9f, getThemedColor(lvb.A8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = lvb.d6;
        view.setBackgroundColor(lvb.w0(null, i2, false));
        this.f.setTextColor(lvb.w0(null, lvb.q6, false));
        this.n.setTextColor(lvb.w0(null, lvb.Ji, false));
        u8 u8Var = this.n;
        int M = pl.M(24.0f);
        int w0 = lvb.w0(null, lvb.Hi, false);
        u8Var.setBackground(lvb.i0(M, M, M, M, 0, w0, w0));
        this.w.setColorFilter(new PorterDuffColorFilter(lvb.w0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = lvb.w0(null, i2, false);
        if (z) {
            bw5 bw5Var = this.J;
            if (bw5Var != null) {
                bw5Var.postRunnable(new xc5(this, (byte) 18));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = lvb.G6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(lvb.w0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(lvb.w0(null, i4, false));
            }
            return;
        }
        Intro.a(lvb.w0(null, i2, false));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = a10.e(context, 2131232806);
        this.F = e;
        e.setBounds(0, pl.M(8.666f), pl.M(115.0f), pl.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131747422, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, j0f.e(28, 28, 17));
        fu fuVar = new fu(this, context, frameLayout, (byte) 19);
        this.s = fuVar;
        scrollView.addView(fuVar, j0f.x(-1, -2, 51));
        u89 u89Var = new u89(2131624236, pl.M(28.0f), pl.M(28.0f), true, null);
        this.w = u89Var;
        u89Var.h = true;
        u89Var.a0 = true;
        u89Var.j();
        u89 u89Var2 = this.w;
        if (lvb.B0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        u89Var2.L(i);
        u89 u89Var3 = this.w;
        if (lvb.B0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        u89Var3.J(i2, false, false);
        if (lvb.B0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(ag6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new ig3(this, imageView, (byte) 28));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, j0f.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, j0f.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new aw5(this, (byte) 0));
        vpc vpcVar = new vpc(context);
        this.d = vpcVar;
        vpcVar.setAdapter(new jf5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, j0f.c(-1.0f, -1));
        this.d.b(new yv(this, (byte) 1));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        u8 u8Var = new u8(this, context);
        this.n = u8Var;
        x6f.b(u8Var, 0.02f, 1.2f);
        this.n.setText(ag6.M0(2131744509, null));
        this.n.setGravity(17);
        this.n.setTypeface(pl.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        this.s.addView(this.n, j0f.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final cw5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                cw5 cw5Var = this.b;
                switch (b) {
                    case 0:
                        if (!cw5Var.E) {
                            cw5Var.E = true;
                            cw5Var.presentFragment(new dm6(), true);
                            cw5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!cw5Var.E && cw5Var.M != null) {
                            cw5Var.E = true;
                            qd qdVar = new qd(3, null, view.getContext());
                            qdVar.j0 = false;
                            qdVar.q(1000L);
                            rt7.e().a(new nv0(cw5Var, qdVar, (byte) 1), 280);
                            ag6.D0().d(cw5Var.M, true, false, cw5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        xx0 xx0Var = new xx0(context, this.d, 6);
        this.e = xx0Var;
        this.s.addView(xx0Var, j0f.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, j0f.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final cw5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                cw5 cw5Var = this.b;
                switch (b) {
                    case 0:
                        if (!cw5Var.E) {
                            cw5Var.E = true;
                            cw5Var.presentFragment(new dm6(), true);
                            cw5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!cw5Var.E && cw5Var.M != null) {
                            cw5Var.E = true;
                            qd qdVar = new qd(3, null, view.getContext());
                            qdVar.j0 = false;
                            qdVar.q(1000L);
                            rt7.e().a(new nv0(cw5Var, qdVar, (byte) 1), 280);
                            ag6.D0().d(cw5Var.M, true, false, cw5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, j0f.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        rt7.e().b(this, rt7.D4);
        int i4 = this.c;
        rt7.f(i4).b(this, rt7.K2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        ag6.D0().V0(i4, true);
        Z();
        this.y = true;
        a0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != rt7.D4 && i != rt7.K2) {
            return;
        }
        Z();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return m7f.a(new s10(this, (byte) 8), lvb.d6, lvb.q6, lvb.P9, lvb.Q9, lvb.Ji, lvb.G6);
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (mo2.h(lvb.w0(null, lvb.d6, true)) > 0.699999988079071d) {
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
        kh7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, ag6.M0(2131747420, null), ag6.M0(2131747418, null), ag6.M0(2131747414, null), ag6.M0(2131747416, null), ag6.M0(2131747412, null)};
        this.H = new String[]{ag6.M0(2131747423, null), ag6.M0(2131747421, null), ag6.M0(2131747419, null), ag6.M0(2131747415, null), ag6.M0(2131747417, null), ag6.M0(2131747413, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        pl.r(this.Q);
        rt7.e().n(this, rt7.D4);
        rt7.f(this.c).n(this, rt7.K2);
        kh7.e1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override
    public final void onPause() {
        super.onPause();
        pl.M3(getParentActivity());
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = ag6.a0;
            vpc vpcVar = this.d;
            if (z) {
                vpcVar.setCurrentItem(6);
                this.x = 6;
            } else {
                vpcVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        pl.g2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        hw3 hw3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = lvb.Fi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(lvb.Gi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = lvb.p1(0.9f, getThemedColor(lvb.A8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(lvb.w0(null, lvb.d6, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(lvb.w0(null, lvb.q6, false));
                }
                u8 u8Var = this.n;
                if (u8Var != null) {
                    u8Var.setTextColor(lvb.w0(null, lvb.Ji, false));
                    lvb.F1(this.n.getBackground(), lvb.w0(null, lvb.Hi, false), true);
                }
                int w0 = lvb.w0(null, i, false);
                u89 u89Var = this.w;
                if (u89Var != null && w0 != this.U) {
                    this.U = w0;
                    u89Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                }
                xx0 xx0Var = this.e;
                if (xx0Var != null) {
                    xx0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(lvb.w0(null, lvb.G6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(lvb.w0(null, lvb.G6, false));
                        }
                    }
                }
                if (this.J != null && this.P != lvb.w0(null, lvb.d6, false)) {
                    pl.r(hw3Var);
                    pl.f3(hw3Var, 100L);
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
