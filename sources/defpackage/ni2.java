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
public final class ni2 extends wz0 {
    public static final int b2 = -2;
    public final TL_account.TL_connectedBot O1;
    public final TLRPC.User P1;
    public final d61 Q1;
    public final LinearLayout R1;
    public final FrameLayout S1;
    public final o61 T1;
    public final o61 U1;
    public vjc V1;
    public boolean W1;
    public Boolean X1;
    public int Y1;
    public int Z1;
    public int a2;

    public ni2(Activity activity, TL_account.TL_connectedBot tL_connectedBot, mi7 mi7Var, cyb cybVar) {
        super(2, cybVar, (Context) activity, false);
        this.O1 = tL_connectedBot;
        TLRPC.User X1 = oj7.s1(this.a).X1(Long.valueOf(tL_connectedBot.bot_id));
        this.P1 = X1;
        this.A1 = bm.M(36.0f);
        this.q1 = 0.15f;
        d61 d61Var = new d61(activity, this.a, new pe2(this, (byte) 4), cybVar);
        this.Q1 = d61Var;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = tL_connectedBot.recipients;
        this.W1 = tL_businessBotRecipients.exclude_selected;
        d61Var.i(tL_businessBotRecipients);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
        ad0 ad0Var = new ad0((cyb) null);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(40.0f));
        ad0Var.q(X1);
        mf0Var.g(X1, ad0Var);
        linearLayout.addView(mf0Var, l3f.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        izb.X(textView, gyb.A6, cybVar);
        textView.setGravity(17);
        textView.setTypeface(bm.o());
        textView.setText(wlc.r(X1));
        linearLayout.addView(textView, l3f.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.k1.setTitle(wlc.r(X1));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        izb.X(textView2, gyb.s6, cybVar);
        ss9.p(textView2, 17, null, 2131745194);
        linearLayout.addView(textView2, l3f.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = wlc.p(X1);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            izb.X(textView3, gyb.Rc, cybVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, l3f.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = gyb.U6;
        o0(gyb.u0(i, this.H0));
        I(i);
        this.Y1 = this.F0;
        gg9 gg9Var = this.j1;
        int i2 = this.s0;
        gg9Var.setPadding(i2, 0, i2, bm.M(72.0f));
        this.j1.y1();
        this.j1.setOnItemClickListener(new u(this, (byte) 13));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        frameLayout.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{gyb.p1(0.0f, gyb.u0(i, this.H0)), gyb.u0(i, this.H0), gyb.u0(i, this.H0)}));
        o61 o61Var = new o61(cybVar, activity, true);
        o61Var.setRoundRadius(24);
        this.T1 = o61Var;
        int u0 = gyb.u0(gyb.fk, this.H0);
        this.a2 = u0;
        o61Var.setColor(u0);
        o61Var.setText(ki6.M0(2131743761, null));
        o61Var.setOnClickListener(new c0(this, tL_connectedBot, mi7Var, (byte) 23));
        frameLayout.addView(o61Var, l3f.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        o61 o61Var2 = new o61(cybVar, activity, true);
        o61Var2.setRoundRadius(24);
        this.U1 = o61Var2;
        o61Var2.setText(ki6.M0(2131752760, null));
        o61Var2.setOnClickListener(new fd1(this, tL_connectedBot, (byte) 21));
        frameLayout.addView(o61Var2, l3f.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        T0(false);
        FrameLayout.LayoutParams e = l3f.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.s0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        vjc vjcVar = this.V1;
        if (vjcVar != null) {
            vjcVar.O(false);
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
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(gg9Var, getContext(), this.a, 0, true, new la2(this, (byte) 4), this.H0);
        this.V1 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override
    public final CharSequence E0() {
        return null;
    }

    @Override
    public final void G0(float f) {
        yva titleTextView = this.k1.getTitleTextView();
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
        o61 o61Var = this.U1;
        o61 o61Var2 = this.T1;
        float f10 = 0.8f;
        if (!z) {
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            o61Var.setVisibility(i);
            o61Var.animate().cancel();
            if (z2) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            o61Var.setAlpha(f5);
            if (z2) {
                f6 = 1.0f;
            } else {
                f6 = 0.8f;
            }
            o61Var.setScaleX(f6);
            if (z2) {
                f7 = 1.0f;
            } else {
                f7 = 0.8f;
            }
            o61Var.setScaleY(f7);
            if (z2) {
                i2 = 8;
            }
            o61Var2.setVisibility(i2);
            o61Var2.animate().cancel();
            if (!z2) {
                f9 = 1.0f;
            }
            o61Var2.setAlpha(f9);
            if (!z2) {
                f8 = 1.0f;
            } else {
                f8 = 0.8f;
            }
            o61Var2.setScaleX(f8);
            if (!z2) {
                f10 = 1.0f;
            }
            o61Var2.setScaleY(f10);
            return;
        }
        o61Var.setVisibility(0);
        ViewPropertyAnimator animate = o61Var.animate();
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
        f73 f73Var = f73.h;
        duration.setInterpolator(f73Var).withEndAction(new Runnable(this) {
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
        o61Var2.setVisibility(0);
        ViewPropertyAnimator animate2 = o61Var2.animate();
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
        scaleX2.scaleY(f10).setDuration(320L).setInterpolator(f73Var).withEndAction(new Runnable(this) {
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
            int i2 = gyb.U6;
            int u0 = gyb.u0(i2, this.H0);
            if (u0 != this.Z1) {
                this.Z1 = u0;
                o0(u0);
                FrameLayout frameLayout = this.S1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{gyb.p1(0.0f, u0), u0, u0}));
                }
            }
            int u02 = gyb.u0(gyb.fk, this.H0);
            o61 o61Var = this.T1;
            if (o61Var != null && u02 != this.a2) {
                this.a2 = u02;
                o61Var.setColor(u02);
            }
            int u03 = gyb.u0(i2, this.H0);
            if (this.E0 < 0 && (i = this.F0) == this.Y1 && u03 != i) {
                this.F0 = u03;
                this.Y1 = u03;
                t0(u03);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
