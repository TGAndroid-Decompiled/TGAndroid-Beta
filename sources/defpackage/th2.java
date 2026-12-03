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
public final class th2 extends lz0 {
    public static final int b2 = -2;
    public final TL_account.TL_connectedBot O1;
    public final TLRPC.User P1;
    public final s51 Q1;
    public final LinearLayout R1;
    public final FrameLayout S1;
    public final a61 T1;
    public final a61 U1;
    public kfc V1;
    public boolean W1;
    public Boolean X1;
    public int Y1;
    public int Z1;
    public int a2;

    public th2(Activity activity, TL_account.TL_connectedBot tL_connectedBot, mi7 mi7Var, rtb rtbVar) {
        super(2, rtbVar, (Context) activity, false);
        this.O1 = tL_connectedBot;
        TLRPC.User X1 = yg7.s1(this.a).X1(Long.valueOf(tL_connectedBot.bot_id));
        this.P1 = X1;
        this.A1 = ol.M(36.0f);
        this.q1 = 0.15f;
        s51 s51Var = new s51(activity, this.a, new be2(this, (byte) 4), rtbVar);
        this.Q1 = s51Var;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = tL_connectedBot.recipients;
        this.W1 = tL_businessBotRecipients.exclude_selected;
        s51Var.i(tL_businessBotRecipients);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
        oc0 oc0Var = new oc0((rtb) null);
        af0 af0Var = new af0(activity);
        af0Var.setRoundRadius(ol.M(40.0f));
        oc0Var.q(X1);
        af0Var.g(X1, oc0Var);
        linearLayout.addView(af0Var, sye.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        uub.X(textView, wtb.G6, rtbVar);
        textView.setGravity(17);
        textView.setTypeface(ol.o());
        textView.setText(lhc.r(X1));
        linearLayout.addView(textView, sye.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.k1.setTitle(lhc.r(X1));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, wtb.y6, rtbVar);
        cn9.q(textView2, 17, null, 2131745275);
        linearLayout.addView(textView2, sye.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = lhc.p(X1);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            uub.X(textView3, wtb.Xc, rtbVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, sye.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = wtb.a7;
        o0(wtb.v0(i, this.H0));
        I(i);
        this.Y1 = this.F0;
        lc9 lc9Var = this.j1;
        int i2 = this.s0;
        lc9Var.setPadding(i2, 0, i2, ol.M(72.0f));
        this.j1.y1();
        this.j1.setOnItemClickListener(new u(this, (byte) 13));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        frameLayout.setPadding(ol.M(12.0f), ol.M(6.0f), ol.M(12.0f), ol.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{wtb.p1(0.0f, wtb.v0(i, this.H0)), wtb.v0(i, this.H0), wtb.v0(i, this.H0)}));
        a61 a61Var = new a61(rtbVar, activity, true);
        a61Var.setRoundRadius(24);
        this.T1 = a61Var;
        int v0 = wtb.v0(wtb.nk, this.H0);
        this.a2 = v0;
        a61Var.setColor(v0);
        a61Var.setText(of6.M0(2131743844, null));
        a61Var.setOnClickListener(new c0(this, tL_connectedBot, mi7Var, (byte) 23));
        frameLayout.addView(a61Var, sye.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        a61 a61Var2 = new a61(rtbVar, activity, true);
        a61Var2.setRoundRadius(24);
        this.U1 = a61Var2;
        a61Var2.setText(of6.M0(2131752758, null));
        a61Var2.setOnClickListener(new rc1(this, tL_connectedBot, (byte) 21));
        frameLayout.addView(a61Var2, sye.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        T0(false);
        FrameLayout.LayoutParams e = sye.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.s0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        kfc kfcVar = this.V1;
        if (kfcVar != null) {
            kfcVar.O(false);
        }
    }

    @Override
    public final boolean A() {
        s51 s51Var = this.Q1;
        if (s51Var != null && s51Var.g()) {
            return false;
        }
        return this.c0;
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(lc9Var, getContext(), this.a, 0, true, new ba2(this, (byte) 4), this.H0);
        this.V1 = kfcVar;
        kfcVar.r = false;
        return kfcVar;
    }

    @Override
    public final CharSequence E0() {
        return null;
    }

    @Override
    public final void G0(float f) {
        tra titleTextView = this.k1.getTitleTextView();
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
        s51 s51Var = this.Q1;
        if (s51Var != null && s51Var.g()) {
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
        a61 a61Var = this.U1;
        a61 a61Var2 = this.T1;
        float f10 = 0.8f;
        if (!z) {
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            a61Var.setVisibility(i);
            a61Var.animate().cancel();
            if (z2) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            a61Var.setAlpha(f5);
            if (z2) {
                f6 = 1.0f;
            } else {
                f6 = 0.8f;
            }
            a61Var.setScaleX(f6);
            if (z2) {
                f7 = 1.0f;
            } else {
                f7 = 0.8f;
            }
            a61Var.setScaleY(f7);
            if (z2) {
                i2 = 8;
            }
            a61Var2.setVisibility(i2);
            a61Var2.animate().cancel();
            if (!z2) {
                f9 = 1.0f;
            }
            a61Var2.setAlpha(f9);
            if (!z2) {
                f8 = 1.0f;
            } else {
                f8 = 0.8f;
            }
            a61Var2.setScaleX(f8);
            if (!z2) {
                f10 = 1.0f;
            }
            a61Var2.setScaleY(f10);
            return;
        }
        a61Var.setVisibility(0);
        ViewPropertyAnimator animate = a61Var.animate();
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
        j63 j63Var = j63.h;
        duration.setInterpolator(j63Var).withEndAction(new Runnable(this) {
            public final th2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                th2 th2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            th2Var.U1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            th2Var.T1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
        a61Var2.setVisibility(0);
        ViewPropertyAnimator animate2 = a61Var2.animate();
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
        scaleX2.scaleY(f10).setDuration(320L).setInterpolator(j63Var).withEndAction(new Runnable(this) {
            public final th2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                th2 th2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            th2Var.U1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            th2Var.T1.setVisibility(8);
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
            a61 a61Var = this.T1;
            if (a61Var != null && v02 != this.a2) {
                this.a2 = v02;
                a61Var.setColor(v02);
            }
            int v03 = wtb.v0(i2, this.H0);
            if (this.E0 < 0 && (i = this.F0) == this.Y1 && v03 != i) {
                this.F0 = v03;
                this.Y1 = v03;
                t0(v03);
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        s51 s51Var = this.Q1;
        if (s51Var != null) {
            s51Var.g();
        }
        return false;
    }
}
