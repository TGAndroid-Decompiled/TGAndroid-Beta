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
public final class uh2 extends mz0 {
    public static final int b2 = -2;
    public final TL_account.TL_connectedBot O1;
    public final TLRPC.User P1;
    public final t51 Q1;
    public final LinearLayout R1;
    public final FrameLayout S1;
    public final b61 T1;
    public final b61 U1;
    public lfc V1;
    public boolean W1;
    public Boolean X1;
    public int Y1;
    public int Z1;
    public int a2;

    public uh2(Activity activity, TL_account.TL_connectedBot tL_connectedBot, oi7 oi7Var, stb stbVar) {
        super(2, stbVar, (Context) activity, false);
        this.O1 = tL_connectedBot;
        TLRPC.User X1 = ah7.s1(this.a).X1(Long.valueOf(tL_connectedBot.bot_id));
        this.P1 = X1;
        this.A1 = pl.M(36.0f);
        this.q1 = 0.15f;
        t51 t51Var = new t51(activity, this.a, new ce2(this, (byte) 4), stbVar);
        this.Q1 = t51Var;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = tL_connectedBot.recipients;
        this.W1 = tL_businessBotRecipients.exclude_selected;
        t51Var.i(tL_businessBotRecipients);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
        pc0 pc0Var = new pc0((stb) null);
        bf0 bf0Var = new bf0(activity);
        bf0Var.setRoundRadius(pl.M(40.0f));
        pc0Var.q(X1);
        bf0Var.g(X1, pc0Var);
        linearLayout.addView(bf0Var, sye.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        uub.X(textView, wtb.G6, stbVar);
        textView.setGravity(17);
        textView.setTypeface(pl.o());
        textView.setText(mhc.r(X1));
        linearLayout.addView(textView, sye.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.k1.setTitle(mhc.r(X1));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, wtb.y6, stbVar);
        ep9.p(textView2, 17, null, 2131745272);
        linearLayout.addView(textView2, sye.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = mhc.p(X1);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            uub.X(textView3, wtb.Xc, stbVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, sye.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = wtb.a7;
        o0(wtb.v0(i, this.H0));
        I(i);
        this.Y1 = this.F0;
        mc9 mc9Var = this.j1;
        int i2 = this.s0;
        mc9Var.setPadding(i2, 0, i2, pl.M(72.0f));
        this.j1.y1();
        this.j1.setOnItemClickListener(new u(this, (byte) 13));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        frameLayout.setPadding(pl.M(12.0f), pl.M(6.0f), pl.M(12.0f), pl.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{wtb.p1(0.0f, wtb.v0(i, this.H0)), wtb.v0(i, this.H0), wtb.v0(i, this.H0)}));
        b61 b61Var = new b61(stbVar, activity, true);
        b61Var.setRoundRadius(24);
        this.T1 = b61Var;
        int v0 = wtb.v0(wtb.nk, this.H0);
        this.a2 = v0;
        b61Var.setColor(v0);
        b61Var.setText(qf6.M0(2131743841, null));
        b61Var.setOnClickListener(new c0(this, tL_connectedBot, oi7Var, (byte) 23));
        frameLayout.addView(b61Var, sye.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        b61 b61Var2 = new b61(stbVar, activity, true);
        b61Var2.setRoundRadius(24);
        this.U1 = b61Var2;
        b61Var2.setText(qf6.M0(2131752758, null));
        b61Var2.setOnClickListener(new sc1(this, tL_connectedBot, (byte) 21));
        frameLayout.addView(b61Var2, sye.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        T0(false);
        FrameLayout.LayoutParams e = sye.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.s0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        zd3 zd3Var = new zd3();
        zd3Var.m = false;
        zd3Var.C = false;
        zd3Var.o(k63.h);
        zd3Var.n(350L);
        this.j1.setItemAnimator(zd3Var);
        lfc lfcVar = this.V1;
        if (lfcVar != null) {
            lfcVar.O(false);
        }
    }

    @Override
    public final boolean A() {
        t51 t51Var = this.Q1;
        if (t51Var != null && t51Var.g()) {
            return false;
        }
        return this.c0;
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, true, new ca2(this, (byte) 4), this.H0);
        this.V1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final CharSequence E0() {
        return null;
    }

    @Override
    public final void G0(float f) {
        ura titleTextView = this.k1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void T0(boolean z) {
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
        t51 t51Var = this.Q1;
        if (t51Var != null && t51Var.g()) {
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
        b61 b61Var = this.U1;
        b61 b61Var2 = this.T1;
        float f10 = 0.8f;
        if (!z) {
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            b61Var.setVisibility(i);
            b61Var.animate().cancel();
            if (z2) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            b61Var.setAlpha(f5);
            if (z2) {
                f6 = 1.0f;
            } else {
                f6 = 0.8f;
            }
            b61Var.setScaleX(f6);
            if (z2) {
                f7 = 1.0f;
            } else {
                f7 = 0.8f;
            }
            b61Var.setScaleY(f7);
            if (z2) {
                i2 = 8;
            }
            b61Var2.setVisibility(i2);
            b61Var2.animate().cancel();
            if (!z2) {
                f9 = 1.0f;
            }
            b61Var2.setAlpha(f9);
            if (!z2) {
                f8 = 1.0f;
            } else {
                f8 = 0.8f;
            }
            b61Var2.setScaleX(f8);
            if (!z2) {
                f10 = 1.0f;
            }
            b61Var2.setScaleY(f10);
            return;
        }
        b61Var.setVisibility(0);
        ViewPropertyAnimator animate = b61Var.animate();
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
        k63 k63Var = k63.h;
        duration.setInterpolator(k63Var).withEndAction(new Runnable(this) {
            public final uh2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                uh2 uh2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            uh2Var.U1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            uh2Var.T1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
        b61Var2.setVisibility(0);
        ViewPropertyAnimator animate2 = b61Var2.animate();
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
        scaleX2.scaleY(f10).setDuration(320L).setInterpolator(k63Var).withEndAction(new Runnable(this) {
            public final uh2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                uh2 uh2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            uh2Var.U1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            uh2Var.T1.setVisibility(8);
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
            int i2 = wtb.a7;
            int v0 = wtb.v0(i2, this.H0);
            if (v0 != this.Z1) {
                this.Z1 = v0;
                o0(v0);
                FrameLayout frameLayout = this.S1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{wtb.p1(0.0f, v0), v0, v0}));
                }
            }
            int v02 = wtb.v0(wtb.nk, this.H0);
            b61 b61Var = this.T1;
            if (b61Var != null && v02 != this.a2) {
                this.a2 = v02;
                b61Var.setColor(v02);
            }
            int v03 = wtb.v0(i2, this.H0);
            if (this.E0 < 0 && (i = this.F0) == this.Y1 && v03 != i) {
                this.F0 = v03;
                this.Y1 = v03;
                t0(v03);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        t51 t51Var = this.Q1;
        if (t51Var != null) {
            t51Var.g();
        }
        return false;
    }
}
