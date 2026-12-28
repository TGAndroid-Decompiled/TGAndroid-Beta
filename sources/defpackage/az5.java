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
public final class az5 extends e implements uv7 {
    public boolean H;
    public Drawable I;
    public CharSequence[] J;
    public String[] K;
    public int L;
    public zy5 M;
    public long N;
    public boolean O;
    public hi6 P;
    public boolean Q;
    public boolean R;
    public int S;
    public final qu3 T;
    public int U;
    public int V;
    public int W;
    public int X;
    public final Object a;
    public final Object b;
    public final int c;
    public dff d;
    public py0 e;
    public TextView f;
    public GradientDrawable h;
    public u8 n;
    public FrameLayout r;
    public u6a s;
    public pa9 w;
    public int x;
    public boolean y;

    public az5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = b6f.w0;
        this.x = 0;
        this.y = false;
        this.H = false;
        this.T = new qu3(this, (byte) 19);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = h50.e(context, 2131232814);
        this.I = e;
        e.setBounds(0, nm.M(8.666f), nm.M(115.0f), nm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131747313, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.I), 0, spannableStringBuilder.length(), 33);
        this.J[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, nqh.e(28, 28, 17));
        u6a u6aVar = new u6a(this, context, frameLayout, (byte) 22);
        this.s = u6aVar;
        scrollView.addView(u6aVar, nqh.x(-1, -2, 51));
        pa9 pa9Var = new pa9(2131624251, nm.M(28.0f), nm.M(28.0f), true, null);
        this.w = pa9Var;
        pa9Var.h = true;
        pa9Var.d0 = true;
        pa9Var.j();
        pa9 pa9Var2 = this.w;
        if (aje.B0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        pa9Var2.L(i);
        pa9 pa9Var3 = this.w;
        if (aje.B0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        pa9Var3.J(i2, false, false);
        if (aje.B0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(ki6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new vy5(this, imageView, (byte) 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, nqh.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, nqh.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new yy5(this, (byte) 0));
        dff dffVar = new dff(context);
        this.d = dffVar;
        dffVar.setAdapter(new ai5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, nqh.c(-1.0f, -1));
        this.d.b(new uw(this, (byte) 3));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        u8 u8Var = new u8(this, context);
        this.n = u8Var;
        cxh.b(u8Var, 0.02f, 1.2f);
        this.n.setText(ki6.M0(2131744364, null));
        this.n.setGravity(17);
        this.n.setTypeface(nm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        this.s.addView(this.n, nqh.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final az5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                az5 az5Var = this.b;
                switch (b) {
                    case 0:
                        if (!az5Var.H) {
                            az5Var.H = true;
                            az5Var.presentFragment(new po6(), true);
                            az5Var.Q = true;
                            return;
                        }
                        return;
                    default:
                        if (!az5Var.H && az5Var.P != null) {
                            az5Var.H = true;
                            ze zeVar = new ze(3, null, view.getContext());
                            zeVar.m0 = false;
                            zeVar.r(1000L);
                            yv7.e().a(new fw0(az5Var, zeVar, (byte) 1), 284);
                            ki6.D0().d(az5Var.P, true, false, az5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        py0 py0Var = new py0(context, this.d, 6);
        this.e = py0Var;
        this.s.addView(py0Var, nqh.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, nqh.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final az5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                az5 az5Var = this.b;
                switch (b) {
                    case 0:
                        if (!az5Var.H) {
                            az5Var.H = true;
                            az5Var.presentFragment(new po6(), true);
                            az5Var.Q = true;
                            return;
                        }
                        return;
                    default:
                        if (!az5Var.H && az5Var.P != null) {
                            az5Var.H = true;
                            ze zeVar = new ze(3, null, view.getContext());
                            zeVar.m0 = false;
                            zeVar.r(1000L);
                            yv7.e().a(new fw0(az5Var, zeVar, (byte) 1), 284);
                            ki6.D0().d(az5Var.P, true, false, az5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, nqh.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        yv7.e().b(this, yv7.H4);
        int i4 = this.c;
        yv7.f(i4).b(this, yv7.K2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        ki6.D0().V0(i4, true);
        h0();
        this.y = true;
        i0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yv7.H4 && i != yv7.K2) {
            return;
        }
        h0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return sxh.a(new v20(this, (byte) 8), aje.X5, aje.k6, aje.J9, aje.K9, aje.Bi, aje.A6);
    }

    public final void h0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az5.h0():void");
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    public final void i0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = aje.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(aje.yi)});
        this.I.setColorFilter(aje.q1(0.9f, getThemedColor(aje.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = aje.X5;
        view.setBackgroundColor(aje.v0(null, i2, false));
        this.f.setTextColor(aje.v0(null, aje.k6, false));
        this.n.setTextColor(aje.v0(null, aje.Bi, false));
        u8 u8Var = this.n;
        int M = nm.M(24.0f);
        int v0 = aje.v0(null, aje.zi, false);
        u8Var.setBackground(aje.h0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(aje.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.S = aje.v0(null, i2, false);
        if (z) {
            zy5 zy5Var = this.M;
            if (zy5Var != null) {
                zy5Var.postRunnable(new r45(this, (byte) 29));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = aje.A6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(aje.v0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(aje.v0(null, i4, false));
            }
            return;
        }
        Intro.a(aje.v0(null, i2, false));
    }

    @Override
    public final boolean isLightStatusBar() {
        if (ro2.h(aje.v0(null, aje.X5, true)) > 0.699999988079071d) {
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
        gj7.g1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.J = new CharSequence[]{null, ki6.M0(2131747311, null), ki6.M0(2131747309, null), ki6.M0(2131747305, null), ki6.M0(2131747307, null), ki6.M0(2131747303, null)};
        this.K = new String[]{ki6.M0(2131747314, null), ki6.M0(2131747312, null), ki6.M0(2131747310, null), ki6.M0(2131747306, null), ki6.M0(2131747308, null), ki6.M0(2131747304, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = true;
        nm.r(this.T);
        yv7.e().n(this, yv7.H4);
        yv7.f(this.c).n(this, yv7.K2);
        gj7.g1().edit().putLong("intro_crashed_time", 0L).apply();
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
            boolean z = ki6.a0;
            dff dffVar = this.d;
            if (z) {
                dffVar.setCurrentItem(6);
                this.x = 6;
            } else {
                dffVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        nm.i2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        qu3 qu3Var = this.T;
        try {
            if (this.fragmentView != null) {
                int i = aje.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(aje.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.U || themedColor2 != this.V)) {
                    this.U = themedColor;
                    this.V = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int q1 = aje.q1(0.9f, getThemedColor(aje.u8));
                Drawable drawable = this.I;
                if (drawable != null && q1 != this.W) {
                    this.W = q1;
                    drawable.setColorFilter(q1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(aje.v0(null, aje.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(aje.v0(null, aje.k6, false));
                }
                u8 u8Var = this.n;
                if (u8Var != null) {
                    u8Var.setTextColor(aje.v0(null, aje.Bi, false));
                    aje.G1(this.n.getBackground(), aje.v0(null, aje.zi, false), true);
                }
                int v0 = aje.v0(null, i, false);
                pa9 pa9Var = this.w;
                if (pa9Var != null && v0 != this.X) {
                    this.X = v0;
                    pa9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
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
                            textView2.setTextColor(aje.v0(null, aje.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(aje.v0(null, aje.A6, false));
                        }
                    }
                }
                if (this.M != null && this.S != aje.v0(null, aje.X5, false)) {
                    nm.r(qu3Var);
                    nm.i3(qu3Var, 100L);
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
