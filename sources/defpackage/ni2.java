package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class ni2 extends sz0 {
    public static final int b2 = -2;
    public final TL_account.TL_connectedBot O1;
    public final TLRPC.User P1;
    public final a61 Q1;
    public final LinearLayout R1;
    public final FrameLayout S1;
    public final l61 T1;
    public final l61 U1;
    public jmc V1;
    public boolean W1;
    public Boolean X1;
    public int Y1;
    public int Z1;
    public int a2;

    public ni2(Activity activity, TL_account.TL_connectedBot tL_connectedBot, cm7 cm7Var, k0c k0cVar) {
        super(2, k0cVar, (Context) activity, false);
        this.O1 = tL_connectedBot;
        TLRPC.User Z1 = pk7.u1(this.a).Z1(Long.valueOf(tL_connectedBot.bot_id));
        this.P1 = Z1;
        this.A1 = bm.M(36.0f);
        this.q1 = 0.15f;
        a61 a61Var = new a61(activity, this.a, new pe2(this, (byte) 4), k0cVar);
        this.Q1 = a61Var;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = tL_connectedBot.recipients;
        this.W1 = tL_businessBotRecipients.exclude_selected;
        a61Var.i(tL_businessBotRecipients);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
        ad0 ad0Var = new ad0((k0c) null);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(40.0f));
        ad0Var.q(Z1);
        mf0Var.g(Z1, ad0Var);
        linearLayout.addView(mf0Var, o6f.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        r1c.X(textView, p0c.A6, k0cVar);
        textView.setGravity(17);
        textView.setTypeface(bm.o());
        textView.setText(moc.r(Z1));
        linearLayout.addView(textView, o6f.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.k1.setTitle(moc.r(Z1));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        r1c.X(textView2, p0c.s6, k0cVar);
        nu9.q(textView2, 17, null, 2131745144);
        linearLayout.addView(textView2, o6f.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = moc.p(Z1);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            r1c.X(textView3, p0c.Rc, k0cVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, o6f.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = p0c.U6;
        p0(p0c.u0(i, this.H0));
        H(i);
        this.Y1 = this.F0;
        bi9 bi9Var = this.j1;
        int i2 = this.s0;
        bi9Var.setPadding(i2, 0, i2, bm.M(72.0f));
        this.j1.z1();
        this.j1.setOnItemClickListener(new u(this, (byte) 13));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        frameLayout.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.p1(0.0f, p0c.u0(i, this.H0)), p0c.u0(i, this.H0), p0c.u0(i, this.H0)}));
        l61 l61Var = new l61(k0cVar, activity, true);
        l61Var.setRoundRadius(24);
        this.T1 = l61Var;
        int u0 = p0c.u0(p0c.fk, this.H0);
        this.a2 = u0;
        l61Var.setColor(u0);
        l61Var.setText(wi6.M0(2131743682, null));
        l61Var.setOnClickListener(new c0(this, tL_connectedBot, cm7Var, (byte) 23));
        frameLayout.addView(l61Var, o6f.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        l61 l61Var2 = new l61(k0cVar, activity, true);
        l61Var2.setRoundRadius(24);
        this.U1 = l61Var2;
        l61Var2.setText(wi6.M0(2131752760, null));
        l61Var2.setOnClickListener(new cd1(this, tL_connectedBot, (byte) 21));
        frameLayout.addView(l61Var2, o6f.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        U0(false);
        FrameLayout.LayoutParams e = o6f.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.s0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        this.j1.setItemAnimator(qe3Var);
        jmc jmcVar = this.V1;
        if (jmcVar != null) {
            jmcVar.O(false);
        }
    }

    @Override
    public final boolean A() {
        a61 a61Var = this.Q1;
        if (a61Var != null) {
            a61Var.g();
        }
        return false;
    }

    @Override
    public final boolean B() {
        a61 a61Var = this.Q1;
        if (a61Var != null && a61Var.g()) {
            return false;
        }
        return this.c0;
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, true, new ka2(this, (byte) 4), this.H0);
        this.V1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        return null;
    }

    @Override
    public final void H0(float f) {
        xxa titleTextView = this.k1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void U0(boolean z) {
        final boolean z2;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        float f8;
        int i2 = 0;
        a61 a61Var = this.Q1;
        if (a61Var != null && a61Var.g()) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean bool = this.X1;
        if (bool != null && bool.booleanValue() == z2) {
            return;
        }
        this.X1 = Boolean.valueOf(z2);
        float f9 = 0.0f;
        l61 l61Var = this.U1;
        l61 l61Var2 = this.T1;
        float f10 = 0.8f;
        if (!z) {
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            l61Var.setVisibility(i);
            l61Var.animate().cancel();
            if (z2) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            l61Var.setAlpha(f5);
            if (z2) {
                f6 = 1.0f;
            } else {
                f6 = 0.8f;
            }
            l61Var.setScaleX(f6);
            if (z2) {
                f7 = 1.0f;
            } else {
                f7 = 0.8f;
            }
            l61Var.setScaleY(f7);
            if (z2) {
                i2 = 8;
            }
            l61Var2.setVisibility(i2);
            l61Var2.animate().cancel();
            if (!z2) {
                f9 = 1.0f;
            }
            l61Var2.setAlpha(f9);
            if (!z2) {
                f8 = 1.0f;
            } else {
                f8 = 0.8f;
            }
            l61Var2.setScaleX(f8);
            if (!z2) {
                f10 = 1.0f;
            }
            l61Var2.setScaleY(f10);
            return;
        }
        l61Var.setVisibility(0);
        ViewPropertyAnimator animate = l61Var.animate();
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z2) {
            f2 = 1.0f;
        } else {
            f2 = 0.8f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (z2) {
            f3 = 1.0f;
        } else {
            f3 = 0.8f;
        }
        ViewPropertyAnimator duration = scaleX.scaleY(f3).setDuration(320L);
        a73 a73Var = a73.h;
        duration.setInterpolator(a73Var).withEndAction(new Runnable(this) {
            public final ni2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                ni2 ni2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            ni2Var.U1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            ni2Var.T1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
        l61Var2.setVisibility(0);
        ViewPropertyAnimator animate2 = l61Var2.animate();
        if (!z2) {
            f9 = 1.0f;
        }
        ViewPropertyAnimator alpha2 = animate2.alpha(f9);
        if (!z2) {
            f4 = 1.0f;
        } else {
            f4 = 0.8f;
        }
        ViewPropertyAnimator scaleX2 = alpha2.scaleX(f4);
        if (!z2) {
            f10 = 1.0f;
        }
        scaleX2.scaleY(f10).setDuration(320L).setInterpolator(a73Var).withEndAction(new Runnable(this) {
            public final ni2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                ni2 ni2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            ni2Var.U1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            ni2Var.T1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
    }

    @Override
    public final void l0() {
        int i;
        try {
            super.l0();
            int i2 = p0c.U6;
            int u0 = p0c.u0(i2, this.H0);
            if (u0 != this.Z1) {
                this.Z1 = u0;
                p0(u0);
                FrameLayout frameLayout = this.S1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.p1(0.0f, u0), u0, u0}));
                }
            }
            int u02 = p0c.u0(p0c.fk, this.H0);
            l61 l61Var = this.T1;
            if (l61Var != null && u02 != this.a2) {
                this.a2 = u02;
                l61Var.setColor(u02);
            }
            int u03 = p0c.u0(i2, this.H0);
            if (this.E0 < 0 && (i = this.F0) == this.Y1 && u03 != i) {
                this.F0 = u03;
                this.Y1 = u03;
                u0(u03);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
