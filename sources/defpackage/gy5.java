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
public final class gy5 extends e implements kv7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public fy5 J;
    public long K;
    public boolean L;
    public ci6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final bx3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public fsc d;
    public hy0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public j7a s;
    public ab9 w;
    public int x;
    public boolean y;

    public gy5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = wkc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new bx3(this, (byte) 16);
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gy5.a0():void");
    }

    public final void b0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = vxb.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(vxb.yi)});
        this.F.setColorFilter(vxb.p1(0.9f, getThemedColor(vxb.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = vxb.X5;
        view.setBackgroundColor(vxb.v0(null, i2, false));
        this.f.setTextColor(vxb.v0(null, vxb.k6, false));
        this.n.setTextColor(vxb.v0(null, vxb.Bi, false));
        w8 w8Var = this.n;
        int M = bm.M(24.0f);
        int v0 = vxb.v0(null, vxb.zi, false);
        w8Var.setBackground(vxb.g0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(vxb.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = vxb.v0(null, i2, false);
        if (z) {
            fy5 fy5Var = this.J;
            if (fy5Var != null) {
                fy5Var.postRunnable(new ub5(this, (byte) 21));
            }
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = vxb.A6;
                ((TextView) childAt.findViewWithTag(this.a)).setTextColor(vxb.v0(null, i4, false));
                ((TextView) childAt.findViewWithTag(this.b)).setTextColor(vxb.v0(null, i4, false));
            }
            return;
        }
        Intro.a(vxb.v0(null, i2, false));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Drawable e = o40.e(context, 2131232809);
        this.F = e;
        e.setBounds(0, bm.M(8.666f), bm.M(115.0f), bm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.M0(2131747390, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        ?? imageView = new ImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView((View) imageView, x2f.e(28, 28, 17));
        j7a j7aVar = new j7a(this, context, frameLayout, (byte) 20);
        this.s = j7aVar;
        scrollView.addView(j7aVar, x2f.x(-1, -2, 51));
        ab9 ab9Var = new ab9(2131624237, bm.M(28.0f), bm.M(28.0f), true, null);
        this.w = ab9Var;
        ab9Var.h = true;
        ab9Var.a0 = true;
        ab9Var.j();
        ab9 ab9Var2 = this.w;
        if (vxb.A0().o()) {
            i = this.w.e[0] - 1;
        } else {
            i = 0;
        }
        ab9Var2.L(i);
        ab9 ab9Var3 = this.w;
        if (vxb.A0().o()) {
            i2 = this.w.e[0] - 1;
        } else {
            i2 = 0;
        }
        ab9Var3.J(i2, false, false);
        if (vxb.A0().o()) {
            i3 = 2131754746;
        } else {
            i3 = 2131754745;
        }
        imageView.setContentDescription(fi6.M0(i3, null));
        imageView.setAnimation(this.w);
        frameLayout.setOnClickListener(new cy5(this, imageView, (byte) 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, x2f.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, x2f.e(200, 150, 17));
        textureView.setSurfaceTextureListener(new ey5(this, (byte) 0));
        fsc fscVar = new fsc(context);
        this.d = fscVar;
        fscVar.setAdapter(new oh5(this, (byte) 1));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, x2f.c(-1.0f, -1));
        this.d.b(new iw(this, (byte) 1));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        h9f.b(w8Var, 0.02f, 1.2f);
        this.n.setText(fi6.M0(2131744471, null));
        this.n.setGravity(17);
        this.n.setTypeface(bm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.s.addView(this.n, x2f.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final gy5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gy5 gy5Var = this.b;
                switch (b) {
                    case 0:
                        if (!gy5Var.E) {
                            gy5Var.E = true;
                            gy5Var.presentFragment(new io6(), true);
                            gy5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!gy5Var.E && gy5Var.M != null) {
                            gy5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            ov7.e().a(new xv0(gy5Var, deVar, (byte) 1), 280);
                            fi6.D0().d(gy5Var.M, true, false, gy5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        hy0 hy0Var = new hy0(context, this.d, 6);
        this.e = hy0Var;
        this.s.addView(hy0Var, x2f.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, x2f.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final gy5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gy5 gy5Var = this.b;
                switch (b) {
                    case 0:
                        if (!gy5Var.E) {
                            gy5Var.E = true;
                            gy5Var.presentFragment(new io6(), true);
                            gy5Var.N = true;
                            return;
                        }
                        return;
                    default:
                        if (!gy5Var.E && gy5Var.M != null) {
                            gy5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            ov7.e().a(new xv0(gy5Var, deVar, (byte) 1), 280);
                            fi6.D0().d(gy5Var.M, true, false, gy5Var.c);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(frameLayout, x2f.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        ov7.e().b(this, ov7.D4);
        int i4 = this.c;
        ov7.f(i4).b(this, ov7.K2);
        ConnectionsManager.getInstance(i4).updateDcSettings();
        fi6.D0().V0(i4, true);
        a0();
        this.y = true;
        b0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ov7.D4 && i != ov7.K2) {
            return;
        }
        a0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return z9f.a(new b20(this, (byte) 8), vxb.X5, vxb.k6, vxb.J9, vxb.K9, vxb.Bi, vxb.A6);
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hp2.h(vxb.v0(null, vxb.X5, true)) > 0.699999988079071d) {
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
        ij7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, fi6.M0(2131747388, null), fi6.M0(2131747386, null), fi6.M0(2131747382, null), fi6.M0(2131747384, null), fi6.M0(2131747380, null)};
        this.H = new String[]{fi6.M0(2131747391, null), fi6.M0(2131747389, null), fi6.M0(2131747387, null), fi6.M0(2131747383, null), fi6.M0(2131747385, null), fi6.M0(2131747381, null)};
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        bm.r(this.Q);
        ov7.e().n(this, ov7.D4);
        ov7.f(this.c).n(this, ov7.K2);
        ij7.e1().edit().putLong("intro_crashed_time", 0L).apply();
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
            boolean z = fi6.a0;
            fsc fscVar = this.d;
            if (z) {
                fscVar.setCurrentItem(6);
                this.x = 6;
            } else {
                fscVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        bm.h2(getParentActivity());
    }

    @Override
    public final void onThemeColorsChanged() {
        bx3 bx3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = vxb.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(vxb.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = vxb.p1(0.9f, getThemedColor(vxb.u8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(vxb.v0(null, vxb.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(vxb.v0(null, vxb.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(vxb.v0(null, vxb.Bi, false));
                    vxb.F1(this.n.getBackground(), vxb.v0(null, vxb.zi, false), true);
                }
                int v0 = vxb.v0(null, i, false);
                ab9 ab9Var = this.w;
                if (ab9Var != null && v0 != this.U) {
                    this.U = v0;
                    ab9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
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
                            textView2.setTextColor(vxb.v0(null, vxb.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(vxb.v0(null, vxb.A6, false));
                        }
                    }
                }
                if (this.J != null && this.P != vxb.v0(null, vxb.X5, false)) {
                    bm.r(bx3Var);
                    bm.g3(bx3Var, 100L);
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
