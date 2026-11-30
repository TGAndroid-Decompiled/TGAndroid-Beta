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
public final class ng2 extends oy0 {
    public static final int f2 = -2;
    public final TL_account.TL_connectedBot S1;
    public final TLRPC.User T1;
    public final v41 U1;
    public final LinearLayout V1;
    public final FrameLayout W1;
    public final d51 X1;
    public final d51 Y1;
    public jdc Z1;
    public boolean a2;
    public Boolean b2;
    public int c2;
    public int d2;
    public int e2;

    public ng2(Activity activity, TL_account.TL_connectedBot tL_connectedBot, yg7 yg7Var, trb trbVar) {
        super(2, trbVar, (Context) activity, false);
        this.S1 = tL_connectedBot;
        TLRPC.User X1 = ef7.s1(this.a).X1(Long.valueOf(tL_connectedBot.bot_id));
        this.T1 = X1;
        this.E1 = hl.M(36.0f);
        this.u1 = 0.15f;
        v41 v41Var = new v41(activity, this.a, new fe2(this, (byte) 2), trbVar);
        this.U1 = v41Var;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = tL_connectedBot.recipients;
        this.a2 = tL_businessBotRecipients.exclude_selected;
        v41Var.i(tL_businessBotRecipients);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.V1 = linearLayout;
        linearLayout.setOrientation(1);
        rb0 rb0Var = new rb0((trb) null);
        de0 de0Var = new de0(activity);
        de0Var.setRoundRadius(hl.M(40.0f));
        rb0Var.q(X1);
        de0Var.g(X1, rb0Var);
        linearLayout.addView(de0Var, rwe.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        vsb.X(textView, xrb.G6, trbVar);
        textView.setGravity(17);
        textView.setTypeface(hl.o());
        textView.setText(jfc.r(X1));
        linearLayout.addView(textView, rwe.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.o1.setTitle(jfc.r(X1));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        vsb.X(textView2, xrb.y6, trbVar);
        jl9.p(textView2, 17, null, 2131745280);
        linearLayout.addView(textView2, rwe.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = jfc.p(X1);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            vsb.X(textView3, xrb.Xc, trbVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, rwe.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = xrb.a7;
        t0(xrb.v0(i, this.J0));
        L(i);
        this.c2 = this.H0;
        ra9 ra9Var = this.n1;
        int i2 = this.u0;
        ra9Var.setPadding(i2, 0, i2, hl.M(72.0f));
        this.n1.u1();
        this.n1.setOnItemClickListener(new u(this, (byte) 13));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.W1 = frameLayout;
        frameLayout.setPadding(hl.M(12.0f), hl.M(6.0f), hl.M(12.0f), hl.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xrb.p1(0.0f, xrb.v0(i, this.J0)), xrb.v0(i, this.J0), xrb.v0(i, this.J0)}));
        d51 d51Var = new d51(trbVar, activity, true);
        d51Var.setRoundRadius(24);
        this.X1 = d51Var;
        int v0 = xrb.v0(xrb.nk, this.J0);
        this.e2 = v0;
        d51Var.setColor(v0);
        d51Var.setText(xd6.M0(2131743850, null));
        d51Var.setOnClickListener(new c0(this, tL_connectedBot, yg7Var, (byte) 23));
        frameLayout.addView(d51Var, rwe.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        d51 d51Var2 = new d51(trbVar, activity, true);
        d51Var2.setRoundRadius(24);
        this.Y1 = d51Var2;
        d51Var2.setText(xd6.M0(2131752758, null));
        d51Var2.setOnClickListener(new ub1(this, tL_connectedBot, (byte) 21));
        frameLayout.addView(d51Var2, rwe.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        Z0(false);
        FrameLayout.LayoutParams e = rwe.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.u0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        this.n1.setItemAnimator(lc3Var);
        jdc jdcVar = this.Z1;
        if (jdcVar != null) {
            jdcVar.O(false);
        }
    }

    @Override
    public final boolean D() {
        v41 v41Var = this.U1;
        if (v41Var != null) {
            v41Var.g();
        }
        return false;
    }

    @Override
    public final boolean E() {
        v41 v41Var = this.U1;
        if (v41Var != null && v41Var.g()) {
            return false;
        }
        return this.d0;
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(ra9Var, getContext(), this.a, 0, true, new u82(this, (byte) 4), this.J0);
        this.Z1 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        return null;
    }

    @Override
    public final void M0(float f) {
        xpa titleTextView = this.o1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void Z0(boolean z) {
        final boolean z2;
        float f;
        float f3;
        float f4;
        float f5;
        int i;
        float f6;
        float f7;
        float f8;
        float f9;
        int i2 = 0;
        v41 v41Var = this.U1;
        if (v41Var != null && v41Var.g()) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean bool = this.b2;
        if (bool != null && bool.booleanValue() == z2) {
            return;
        }
        this.b2 = Boolean.valueOf(z2);
        float f10 = 0.0f;
        d51 d51Var = this.Y1;
        d51 d51Var2 = this.X1;
        float f11 = 0.8f;
        if (!z) {
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            d51Var.setVisibility(i);
            d51Var.animate().cancel();
            if (z2) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            d51Var.setAlpha(f6);
            if (z2) {
                f7 = 1.0f;
            } else {
                f7 = 0.8f;
            }
            d51Var.setScaleX(f7);
            if (z2) {
                f8 = 1.0f;
            } else {
                f8 = 0.8f;
            }
            d51Var.setScaleY(f8);
            if (z2) {
                i2 = 8;
            }
            d51Var2.setVisibility(i2);
            d51Var2.animate().cancel();
            if (!z2) {
                f10 = 1.0f;
            }
            d51Var2.setAlpha(f10);
            if (!z2) {
                f9 = 1.0f;
            } else {
                f9 = 0.8f;
            }
            d51Var2.setScaleX(f9);
            if (!z2) {
                f11 = 1.0f;
            }
            d51Var2.setScaleY(f11);
            return;
        }
        d51Var.setVisibility(0);
        ViewPropertyAnimator animate = d51Var.animate();
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z2) {
            f3 = 1.0f;
        } else {
            f3 = 0.8f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f3);
        if (z2) {
            f4 = 1.0f;
        } else {
            f4 = 0.8f;
        }
        ViewPropertyAnimator duration = scaleX.scaleY(f4).setDuration(320L);
        v43 v43Var = v43.h;
        duration.setInterpolator(v43Var).withEndAction(new Runnable(this) {
            public final ng2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                ng2 ng2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            ng2Var.Y1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            ng2Var.X1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
        d51Var2.setVisibility(0);
        ViewPropertyAnimator animate2 = d51Var2.animate();
        if (!z2) {
            f10 = 1.0f;
        }
        ViewPropertyAnimator alpha2 = animate2.alpha(f10);
        if (!z2) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        ViewPropertyAnimator scaleX2 = alpha2.scaleX(f5);
        if (!z2) {
            f11 = 1.0f;
        }
        scaleX2.scaleY(f11).setDuration(320L).setInterpolator(v43Var).withEndAction(new Runnable(this) {
            public final ng2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                ng2 ng2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            ng2Var.Y1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            ng2Var.X1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
    }

    @Override
    public final void q0() {
        int i;
        try {
            super.q0();
            int i2 = xrb.a7;
            int v0 = xrb.v0(i2, this.J0);
            if (v0 != this.d2) {
                this.d2 = v0;
                t0(v0);
                FrameLayout frameLayout = this.W1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xrb.p1(0.0f, v0), v0, v0}));
                }
            }
            int v02 = xrb.v0(xrb.nk, this.J0);
            d51 d51Var = this.X1;
            if (d51Var != null && v02 != this.e2) {
                this.e2 = v02;
                d51Var.setColor(v02);
            }
            int v03 = xrb.v0(i2, this.J0);
            if (this.G0 < 0 && (i = this.H0) == this.c2 && v03 != i) {
                this.H0 = v03;
                this.c2 = v03;
                y0(v03);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
