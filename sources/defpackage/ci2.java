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
public final class ci2 extends wz0 {
    public static final int b2 = -2;
    public final TL_account.TL_connectedBot O1;
    public final TLRPC.User P1;
    public final d61 Q1;
    public final LinearLayout R1;
    public final FrameLayout S1;
    public final l61 T1;
    public final l61 U1;
    public bic V1;
    public boolean W1;
    public Boolean X1;
    public int Y1;
    public int Z1;
    public int a2;

    public ci2(Activity activity, TL_account.TL_connectedBot tL_connectedBot, xh7 xh7Var, iwb iwbVar) {
        super(2, iwbVar, (Context) activity, false);
        this.O1 = tL_connectedBot;
        TLRPC.User X1 = xi7.s1(this.a).X1(Long.valueOf(tL_connectedBot.bot_id));
        this.P1 = X1;
        this.A1 = bm.M(36.0f);
        this.q1 = 0.15f;
        d61 d61Var = new d61(activity, this.a, new ab2(this, (byte) 6), iwbVar);
        this.Q1 = d61Var;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = tL_connectedBot.recipients;
        this.W1 = tL_businessBotRecipients.exclude_selected;
        d61Var.i(tL_businessBotRecipients);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
        zc0 zc0Var = new zc0((iwb) null);
        lf0 lf0Var = new lf0(activity);
        lf0Var.setRoundRadius(bm.M(40.0f));
        zc0Var.q(X1);
        lf0Var.g(X1, zc0Var);
        linearLayout.addView(lf0Var, k1f.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        lxb.X(textView, nwb.G6, iwbVar);
        textView.setGravity(17);
        textView.setTypeface(bm.o());
        textView.setText(bkc.r(X1));
        linearLayout.addView(textView, k1f.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.k1.setTitle(bkc.r(X1));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        lxb.X(textView2, nwb.y6, iwbVar);
        op9.q(textView2, 17, null, 2131745224);
        linearLayout.addView(textView2, k1f.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = bkc.p(X1);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            lxb.X(textView3, nwb.Xc, iwbVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, k1f.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = nwb.a7;
        o0(nwb.w0(i, this.H0));
        I(i);
        this.Y1 = this.F0;
        hf9 hf9Var = this.j1;
        int i2 = this.s0;
        hf9Var.setPadding(i2, 0, i2, bm.M(72.0f));
        this.j1.y1();
        this.j1.setOnItemClickListener(new u(this, (byte) 13));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        frameLayout.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{nwb.r1(0.0f, nwb.w0(i, this.H0)), nwb.w0(i, this.H0), nwb.w0(i, this.H0)}));
        l61 l61Var = new l61(iwbVar, activity, true);
        l61Var.setRoundRadius(24);
        this.T1 = l61Var;
        int w0 = nwb.w0(nwb.lk, this.H0);
        this.a2 = w0;
        l61Var.setColor(w0);
        l61Var.setText(kh6.M0(2131743791, null));
        l61Var.setOnClickListener(new c0(this, tL_connectedBot, xh7Var, (byte) 23));
        frameLayout.addView(l61Var, k1f.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        l61 l61Var2 = new l61(iwbVar, activity, true);
        l61Var2.setRoundRadius(24);
        this.U1 = l61Var2;
        l61Var2.setText(kh6.M0(2131752759, null));
        l61Var2.setOnClickListener(new cd1(this, tL_connectedBot, (byte) 21));
        frameLayout.addView(l61Var2, k1f.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        T0(false);
        FrameLayout.LayoutParams e = k1f.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.s0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63.h);
        je3Var.n(350L);
        this.j1.setItemAnimator(je3Var);
        bic bicVar = this.V1;
        if (bicVar != null) {
            bicVar.O(false);
        }
    }

    @Override
    public final boolean A() {
        d61 d61Var = this.Q1;
        if (d61Var != null) {
            d61Var.g();
        }
        return false;
    }

    @Override
    public final boolean B() {
        d61 d61Var = this.Q1;
        if (d61Var != null && d61Var.g()) {
            return false;
        }
        return this.c0;
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, 0, true, new ka2(this, (byte) 4), this.H0);
        this.V1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        return null;
    }

    @Override
    public final void G0(float f) {
        qua titleTextView = this.k1.getTitleTextView();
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
        d61 d61Var = this.Q1;
        if (d61Var != null && d61Var.g()) {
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
        t63 t63Var = t63.h;
        duration.setInterpolator(t63Var).withEndAction(new Runnable(this) {
            public final ci2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                ci2 ci2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            ci2Var.U1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            ci2Var.T1.setVisibility(8);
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
        scaleX2.scaleY(f10).setDuration(320L).setInterpolator(t63Var).withEndAction(new Runnable(this) {
            public final ci2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                ci2 ci2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            ci2Var.U1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            ci2Var.T1.setVisibility(8);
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
            int i2 = nwb.a7;
            int w0 = nwb.w0(i2, this.H0);
            if (w0 != this.Z1) {
                this.Z1 = w0;
                o0(w0);
                FrameLayout frameLayout = this.S1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{nwb.r1(0.0f, w0), w0, w0}));
                }
            }
            int w02 = nwb.w0(nwb.lk, this.H0);
            l61 l61Var = this.T1;
            if (l61Var != null && w02 != this.a2) {
                this.a2 = w02;
                l61Var.setColor(w02);
            }
            int w03 = nwb.w0(i2, this.H0);
            if (this.E0 < 0 && (i = this.F0) == this.Y1 && w03 != i) {
                this.F0 = w03;
                this.Y1 = w03;
                t0(w03);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
